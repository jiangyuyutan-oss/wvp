// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Colors;
import com.badlogic.gdx.utils.FloatArray;
import com.badlogic.gdx.utils.Pools;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;

public class GlyphLayout implements Pool.Poolable
{
    public final Array<GlyphRun> runs;
    public float width;
    public float height;
    private final Array<Color> colorStack;
    
    public GlyphLayout() {
        this.runs = new Array<GlyphRun>();
        this.colorStack = new Array<Color>(4);
    }
    
    public GlyphLayout(final BitmapFont font, final CharSequence str) {
        this.runs = new Array<GlyphRun>();
        this.colorStack = new Array<Color>(4);
        this.setText(font, str);
    }
    
    public GlyphLayout(final BitmapFont font, final CharSequence str, final Color color, final float targetWidth, final int halign, final boolean wrap) {
        this.runs = new Array<GlyphRun>();
        this.colorStack = new Array<Color>(4);
        this.setText(font, str, color, targetWidth, halign, wrap);
    }
    
    public GlyphLayout(final BitmapFont font, final CharSequence str, final int start, final int end, final Color color, final float targetWidth, final int halign, final boolean wrap, final String truncate) {
        this.runs = new Array<GlyphRun>();
        this.colorStack = new Array<Color>(4);
        this.setText(font, str, start, end, color, targetWidth, halign, wrap, truncate);
    }
    
    public void setText(final BitmapFont font, final CharSequence str) {
        this.setText(font, str, 0, str.length(), font.getColor(), 0.0f, 8, false, null);
    }
    
    public void setText(final BitmapFont font, final CharSequence str, final Color color, final float targetWidth, final int halign, final boolean wrap) {
        this.setText(font, str, 0, str.length(), color, targetWidth, halign, wrap, null);
    }
    
    public void setText(final BitmapFont font, final CharSequence str, int start, final int end, Color color, final float targetWidth, final int halign, boolean wrap, final String truncate) {
        if (truncate != null) {
            wrap = true;
        }
        else if (targetWidth <= font.data.spaceWidth) {
            wrap = false;
        }
        final BitmapFont.BitmapFontData fontData = font.data;
        final boolean markupEnabled = fontData.markupEnabled;
        final Pool<GlyphRun> glyphRunPool = Pools.get(GlyphRun.class);
        final Array<GlyphRun> runs = this.runs;
        glyphRunPool.freeAll(runs);
        runs.clear();
        float x = 0.0f;
        float y = 0.0f;
        float width = 0.0f;
        int lines = 0;
        int blankLines = 0;
        final Array<Color> colorStack = this.colorStack;
        Color nextColor = color;
        colorStack.add(color);
        final Pool<Color> colorPool = Pools.get(Color.class);
        int runStart = start;
    Label_0744:
        while (true) {
            int runEnd = -1;
            boolean newline = false;
            boolean colorRun = false;
            if (start == end) {
                if (runStart == end) {
                    break;
                }
                runEnd = end;
            }
            else {
                switch (str.charAt(start++)) {
                    case '\n': {
                        runEnd = start - 1;
                        newline = true;
                        break;
                    }
                    case '[': {
                        if (!markupEnabled) {
                            break;
                        }
                        final int length = this.parseColorMarkup(str, start, end, colorPool);
                        if (length >= 0) {
                            runEnd = start - 1;
                            start += length + 1;
                            nextColor = colorStack.peek();
                            colorRun = true;
                            break;
                        }
                        if (length == -2) {
                            ++start;
                            continue;
                        }
                        break;
                    }
                }
            }
            if (runEnd != -1) {
                if (runEnd != runStart) {
                    GlyphRun run = glyphRunPool.obtain();
                    run.color.set(color);
                    run.x = x;
                    run.y = y;
                    fontData.getGlyphs(run, str, runStart, runEnd, colorRun);
                    if (run.glyphs.size == 0) {
                        glyphRunPool.free(run);
                    }
                    else {
                        runs.add(run);
                        float[] xAdvances = run.xAdvances.items;
                        for (int i = 0, n = run.xAdvances.size; i < n; ++i) {
                            final float xAdvance = xAdvances[i];
                            x += xAdvance;
                            if (wrap && x > targetWidth && i > 1 && x - xAdvance + (run.glyphs.get(i - 1).xoffset + run.glyphs.get(i - 1).width) * fontData.scaleX - 1.0E-4f > targetWidth) {
                                if (truncate != null) {
                                    this.truncate(fontData, run, targetWidth, truncate, i, glyphRunPool);
                                    x = run.x + run.width;
                                    break Label_0744;
                                }
                                int wrapIndex = fontData.getWrapIndex(run.glyphs, i);
                                if ((run.x == 0.0f && wrapIndex == 0) || wrapIndex >= run.glyphs.size) {
                                    wrapIndex = i - 1;
                                }
                                GlyphRun next;
                                if (wrapIndex == 0) {
                                    next = run;
                                }
                                else {
                                    next = this.wrap(fontData, run, glyphRunPool, wrapIndex, i);
                                    runs.add(next);
                                }
                                width = Math.max(width, run.x + run.width);
                                x = 0.0f;
                                y += fontData.down;
                                ++lines;
                                next.x = 0.0f;
                                next.y = y;
                                i = -1;
                                n = next.xAdvances.size;
                                xAdvances = next.xAdvances.items;
                                run = next;
                            }
                            else {
                                final GlyphRun glyphRun = run;
                                glyphRun.width += xAdvance;
                            }
                        }
                    }
                }
                if (newline) {
                    width = Math.max(width, x);
                    x = 0.0f;
                    float down = fontData.down;
                    if (runEnd == runStart) {
                        down *= fontData.blankLineScale;
                        ++blankLines;
                    }
                    else {
                        ++lines;
                    }
                    y += down;
                }
                runStart = start;
                color = nextColor;
            }
        }
        width = Math.max(width, x);
        for (int j = 1, n2 = colorStack.size; j < n2; ++j) {
            colorPool.free(colorStack.get(j));
        }
        colorStack.clear();
        if ((halign & 0x8) == 0x0) {
            final boolean center = (halign & 0x1) != 0x0;
            float lineWidth = 0.0f;
            float lineY = -2.14748365E9f;
            int lineStart = 0;
            final int n3 = runs.size;
            for (int i = 0; i < n3; ++i) {
                final GlyphRun run2 = runs.get(i);
                if (run2.y != lineY) {
                    lineY = run2.y;
                    float shift = targetWidth - lineWidth;
                    if (center) {
                        shift /= 2.0f;
                    }
                    while (lineStart < i) {
                        final GlyphRun glyphRun2 = runs.get(lineStart++);
                        glyphRun2.x += shift;
                    }
                    lineWidth = 0.0f;
                }
                lineWidth += run2.width;
            }
            float shift2 = targetWidth - lineWidth;
            if (center) {
                shift2 /= 2.0f;
            }
            while (lineStart < n3) {
                final GlyphRun glyphRun3 = runs.get(lineStart++);
                glyphRun3.x += shift2;
            }
        }
        this.width = width;
        this.height = fontData.capHeight + lines * fontData.lineHeight + blankLines * fontData.lineHeight * fontData.blankLineScale;
    }
    
    private void truncate(final BitmapFont.BitmapFontData fontData, final GlyphRun run, float targetWidth, final String truncate, final int widthIndex, final Pool<GlyphRun> glyphRunPool) {
        final GlyphRun truncateRun = glyphRunPool.obtain();
        fontData.getGlyphs(truncateRun, truncate, 0, truncate.length(), true);
        float truncateWidth = 0.0f;
        for (int i = 1, n = truncateRun.xAdvances.size; i < n; ++i) {
            truncateWidth += truncateRun.xAdvances.get(i);
        }
        targetWidth -= truncateWidth;
        int count = 0;
        float width = run.x;
        while (count < run.xAdvances.size) {
            final float xAdvance = run.xAdvances.get(count);
            width += xAdvance;
            if (width > targetWidth) {
                run.width = width - run.x - xAdvance;
                break;
            }
            ++count;
        }
        if (count > 1) {
            run.glyphs.truncate(count - 1);
            run.xAdvances.truncate(count);
            this.adjustLastGlyph(fontData, run);
            if (truncateRun.xAdvances.size > 0) {
                run.xAdvances.addAll(truncateRun.xAdvances, 1, truncateRun.xAdvances.size - 1);
            }
        }
        else {
            run.glyphs.clear();
            run.xAdvances.clear();
            run.xAdvances.addAll(truncateRun.xAdvances);
            if (truncateRun.xAdvances.size > 0) {
                run.width += truncateRun.xAdvances.get(0);
            }
        }
        run.glyphs.addAll(truncateRun.glyphs);
        run.width += truncateWidth;
        glyphRunPool.free(truncateRun);
    }
    
    private GlyphRun wrap(final BitmapFont.BitmapFontData fontData, final GlyphRun first, final Pool<GlyphRun> glyphRunPool, final int wrapIndex, int widthIndex) {
        final GlyphRun second = glyphRunPool.obtain();
        second.color.set(first.color);
        final int glyphCount = first.glyphs.size;
        while (widthIndex < wrapIndex) {
            first.width += first.xAdvances.get(widthIndex++);
        }
        while (widthIndex > wrapIndex + 1) {
            first.width -= first.xAdvances.get(--widthIndex);
        }
        if (wrapIndex < glyphCount) {
            final Array<BitmapFont.Glyph> glyphs1 = second.glyphs;
            final Array<BitmapFont.Glyph> glyphs2 = first.glyphs;
            glyphs1.addAll(glyphs2, 0, wrapIndex);
            glyphs2.removeRange(0, wrapIndex - 1);
            first.glyphs = glyphs1;
            second.glyphs = glyphs2;
            final FloatArray xAdvances1 = second.xAdvances;
            final FloatArray xAdvances2 = first.xAdvances;
            xAdvances1.addAll(xAdvances2, 0, wrapIndex + 1);
            xAdvances2.removeRange(1, wrapIndex);
            xAdvances2.set(0, -glyphs2.first().xoffset * fontData.scaleX - fontData.padLeft);
            first.xAdvances = xAdvances1;
            second.xAdvances = xAdvances2;
        }
        if (wrapIndex == 0) {
            glyphRunPool.free(first);
            this.runs.pop();
        }
        else {
            this.adjustLastGlyph(fontData, first);
        }
        return second;
    }
    
    private void adjustLastGlyph(final BitmapFont.BitmapFontData fontData, final GlyphRun run) {
        final BitmapFont.Glyph last = run.glyphs.peek();
        if (fontData.isWhitespace((char)last.id)) {
            return;
        }
        final float width = (last.xoffset + last.width) * fontData.scaleX - fontData.padRight;
        run.width += width - run.xAdvances.peek();
        run.xAdvances.set(run.xAdvances.size - 1, width);
    }
    
    private int parseColorMarkup(final CharSequence str, final int start, final int end, final Pool<Color> colorPool) {
        if (start == end) {
            return -1;
        }
        switch (str.charAt(start)) {
            case '#': {
                int colorInt = 0;
                int i = start + 1;
                while (i < end) {
                    final char ch = str.charAt(i);
                    if (ch == ']') {
                        if (i < start + 2) {
                            break;
                        }
                        if (i > start + 9) {
                            break;
                        }
                        if (i - start <= 7) {
                            for (int ii = 0, nn = 9 - (i - start); ii < nn; ++ii) {
                                colorInt <<= 4;
                            }
                            colorInt |= 0xFF;
                        }
                        final Color color = colorPool.obtain();
                        this.colorStack.add(color);
                        Color.rgba8888ToColor(color, colorInt);
                        return i - start;
                    }
                    else {
                        if (ch >= '0' && ch <= '9') {
                            colorInt = colorInt * 16 + (ch - '0');
                        }
                        else if (ch >= 'a' && ch <= 'f') {
                            colorInt = colorInt * 16 + (ch - 'W');
                        }
                        else {
                            if (ch < 'A' || ch > 'F') {
                                break;
                            }
                            colorInt = colorInt * 16 + (ch - '7');
                        }
                        ++i;
                    }
                }
                return -1;
            }
            case '[': {
                return -2;
            }
            case ']': {
                if (this.colorStack.size > 1) {
                    colorPool.free(this.colorStack.pop());
                }
                return 0;
            }
            default: {
                final int colorStart = start;
                int i = start + 1;
                while (i < end) {
                    final char ch = str.charAt(i);
                    if (ch != ']') {
                        ++i;
                    }
                    else {
                        final Color namedColor = Colors.get(str.subSequence(colorStart, i).toString());
                        if (namedColor == null) {
                            return -1;
                        }
                        final Color color2 = colorPool.obtain();
                        this.colorStack.add(color2);
                        color2.set(namedColor);
                        return i - start;
                    }
                }
                return -1;
            }
        }
    }
    
    @Override
    public void reset() {
        Pools.get(GlyphRun.class).freeAll(this.runs);
        this.runs.clear();
        this.width = 0.0f;
        this.height = 0.0f;
    }
    
    @Override
    public String toString() {
        if (this.runs.size == 0) {
            return "";
        }
        final StringBuilder buffer = new StringBuilder(128);
        buffer.append(this.width);
        buffer.append('x');
        buffer.append(this.height);
        buffer.append('\n');
        for (int i = 0, n = this.runs.size; i < n; ++i) {
            buffer.append(this.runs.get(i).toString());
            buffer.append('\n');
        }
        buffer.setLength(buffer.length() - 1);
        return buffer.toString();
    }
    
    public static class GlyphRun implements Pool.Poolable
    {
        public Array<BitmapFont.Glyph> glyphs;
        public FloatArray xAdvances;
        public float x;
        public float y;
        public float width;
        public final Color color;
        
        public GlyphRun() {
            this.glyphs = new Array<BitmapFont.Glyph>();
            this.xAdvances = new FloatArray();
            this.color = new Color();
        }
        
        @Override
        public void reset() {
            this.glyphs.clear();
            this.xAdvances.clear();
            this.width = 0.0f;
        }
        
        @Override
        public String toString() {
            final StringBuilder buffer = new StringBuilder(this.glyphs.size);
            final Array<BitmapFont.Glyph> glyphs = this.glyphs;
            for (int i = 0, n = glyphs.size; i < n; ++i) {
                final BitmapFont.Glyph g = glyphs.get(i);
                buffer.append((char)g.id);
            }
            buffer.append(", #");
            buffer.append(this.color);
            buffer.append(", ");
            buffer.append(this.x);
            buffer.append(", ");
            buffer.append(this.y);
            buffer.append(", ");
            buffer.append(this.width);
            return buffer.toString();
        }
    }
}
