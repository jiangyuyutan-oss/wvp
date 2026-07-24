// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d;

import java.util.Comparator;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.glutils.PixmapTextureData;
import com.badlogic.gdx.utils.OrderedMap;
import com.badlogic.gdx.graphics.Texture;
import java.util.Iterator;
import java.nio.Buffer;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.Disposable;

public class PixmapPacker implements Disposable
{
    boolean packToTexture;
    boolean disposed;
    int pageWidth;
    int pageHeight;
    Pixmap.Format pageFormat;
    int padding;
    boolean duplicateBorder;
    Color transparentColor;
    final Array<Page> pages;
    PackStrategy packStrategy;
    
    public PixmapPacker(final int pageWidth, final int pageHeight, final Pixmap.Format pageFormat, final int padding, final boolean duplicateBorder) {
        this(pageWidth, pageHeight, pageFormat, padding, duplicateBorder, new GuillotineStrategy());
    }
    
    public PixmapPacker(final int pageWidth, final int pageHeight, final Pixmap.Format pageFormat, final int padding, final boolean duplicateBorder, final PackStrategy packStrategy) {
        this.transparentColor = new Color(0.0f, 0.0f, 0.0f, 0.0f);
        this.pages = new Array<Page>();
        this.pageWidth = pageWidth;
        this.pageHeight = pageHeight;
        this.pageFormat = pageFormat;
        this.padding = padding;
        this.duplicateBorder = duplicateBorder;
        this.packStrategy = packStrategy;
    }
    
    public void sort(final Array<Pixmap> images) {
        this.packStrategy.sort(images);
    }
    
    public synchronized Rectangle pack(final Pixmap image) {
        return this.pack(null, image);
    }
    
    public synchronized Rectangle pack(final String name, final Pixmap image) {
        if (this.disposed) {
            return null;
        }
        if (name != null && this.getRect(name) != null) {
            throw new GdxRuntimeException("Pixmap has already been packed with name: " + name);
        }
        final Rectangle rect = new Rectangle(0.0f, 0.0f, (float)image.getWidth(), (float)image.getHeight());
        if (rect.getWidth() <= this.pageWidth && rect.getHeight() <= this.pageHeight) {
            final Page page = this.packStrategy.pack(this, name, rect);
            if (name != null) {
                page.rects.put(name, rect);
                page.addedRects.add(name);
            }
            final int rectX = (int)rect.x;
            final int rectY = (int)rect.y;
            final int rectWidth = (int)rect.width;
            final int rectHeight = (int)rect.height;
            if (this.packToTexture && !this.duplicateBorder && page.texture != null && !page.dirty) {
                page.texture.bind();
                Gdx.gl.glTexSubImage2D(page.texture.glTarget, 0, rectX, rectY, rectWidth, rectHeight, image.getGLFormat(), image.getGLType(), image.getPixels());
            }
            else {
                page.dirty = true;
            }
            page.image.setBlending(Pixmap.Blending.None);
            page.image.drawPixmap(image, rectX, rectY);
            if (this.duplicateBorder) {
                final int imageWidth = image.getWidth();
                final int imageHeight = image.getHeight();
                page.image.drawPixmap(image, 0, 0, 1, 1, rectX - 1, rectY - 1, 1, 1);
                page.image.drawPixmap(image, imageWidth - 1, 0, 1, 1, rectX + rectWidth, rectY - 1, 1, 1);
                page.image.drawPixmap(image, 0, imageHeight - 1, 1, 1, rectX - 1, rectY + rectHeight, 1, 1);
                page.image.drawPixmap(image, imageWidth - 1, imageHeight - 1, 1, 1, rectX + rectWidth, rectY + rectHeight, 1, 1);
                page.image.drawPixmap(image, 0, 0, imageWidth, 1, rectX, rectY - 1, rectWidth, 1);
                page.image.drawPixmap(image, 0, imageHeight - 1, imageWidth, 1, rectX, rectY + rectHeight, rectWidth, 1);
                page.image.drawPixmap(image, 0, 0, 1, imageHeight, rectX - 1, rectY, 1, rectHeight);
                page.image.drawPixmap(image, imageWidth - 1, 0, 1, imageHeight, rectX + rectWidth, rectY, 1, rectHeight);
            }
            return rect;
        }
        if (name == null) {
            throw new GdxRuntimeException("Page size too small for pixmap.");
        }
        throw new GdxRuntimeException("Page size too small for pixmap: " + name);
    }
    
    public Array<Page> getPages() {
        return this.pages;
    }
    
    public synchronized Rectangle getRect(final String name) {
        for (final Page page : this.pages) {
            final Rectangle rect = page.rects.get(name);
            if (rect != null) {
                return rect;
            }
        }
        return null;
    }
    
    public synchronized Page getPage(final String name) {
        for (final Page page : this.pages) {
            final Rectangle rect = page.rects.get(name);
            if (rect != null) {
                return page;
            }
        }
        return null;
    }
    
    public synchronized int getPageIndex(final String name) {
        for (int i = 0; i < this.pages.size; ++i) {
            final Rectangle rect = this.pages.get(i).rects.get(name);
            if (rect != null) {
                return i;
            }
        }
        return -1;
    }
    
    @Override
    public synchronized void dispose() {
        for (final Page page : this.pages) {
            if (page.texture == null) {
                page.image.dispose();
            }
        }
        this.disposed = true;
    }
    
    public synchronized TextureAtlas generateTextureAtlas(final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final boolean useMipMaps) {
        final TextureAtlas atlas = new TextureAtlas();
        this.updateTextureAtlas(atlas, minFilter, magFilter, useMipMaps);
        return atlas;
    }
    
    public synchronized void updateTextureAtlas(final TextureAtlas atlas, final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final boolean useMipMaps) {
        this.updatePageTextures(minFilter, magFilter, useMipMaps);
        for (final Page page : this.pages) {
            if (page.addedRects.size > 0) {
                for (final String name : page.addedRects) {
                    final Rectangle rect = page.rects.get(name);
                    final TextureRegion region = new TextureRegion(page.texture, (int)rect.x, (int)rect.y, (int)rect.width, (int)rect.height);
                    atlas.addRegion(name, region);
                }
                page.addedRects.clear();
                atlas.getTextures().add(page.texture);
            }
        }
    }
    
    public synchronized void updateTextureRegions(final Array<TextureRegion> regions, final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final boolean useMipMaps) {
        this.updatePageTextures(minFilter, magFilter, useMipMaps);
        while (regions.size < this.pages.size) {
            regions.add(new TextureRegion(this.pages.get(regions.size).texture));
        }
    }
    
    public synchronized void updatePageTextures(final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final boolean useMipMaps) {
        for (final Page page : this.pages) {
            page.updateTexture(minFilter, magFilter, useMipMaps);
        }
    }
    
    public int getPageWidth() {
        return this.pageWidth;
    }
    
    public void setPageWidth(final int pageWidth) {
        this.pageWidth = pageWidth;
    }
    
    public int getPageHeight() {
        return this.pageHeight;
    }
    
    public void setPageHeight(final int pageHeight) {
        this.pageHeight = pageHeight;
    }
    
    public Pixmap.Format getPageFormat() {
        return this.pageFormat;
    }
    
    public void setPageFormat(final Pixmap.Format pageFormat) {
        this.pageFormat = pageFormat;
    }
    
    public int getPadding() {
        return this.padding;
    }
    
    public void setPadding(final int padding) {
        this.padding = padding;
    }
    
    public boolean getDuplicateBorder() {
        return this.duplicateBorder;
    }
    
    public void setDuplicateBorder(final boolean duplicateBorder) {
        this.duplicateBorder = duplicateBorder;
    }
    
    public boolean getPackToTexture() {
        return this.packToTexture;
    }
    
    public void setPackToTexture(final boolean packToTexture) {
        this.packToTexture = packToTexture;
    }
    
    public Color getTransparentColor() {
        return this.transparentColor;
    }
    
    public void setTransparentColor(final Color color) {
        this.transparentColor.set(color);
    }
    
    public static class Page
    {
        OrderedMap<String, Rectangle> rects;
        Pixmap image;
        Texture texture;
        final Array<String> addedRects;
        boolean dirty;
        
        public Page(final PixmapPacker packer) {
            this.rects = new OrderedMap<String, Rectangle>();
            this.addedRects = new Array<String>();
            this.image = new Pixmap(packer.pageWidth, packer.pageHeight, packer.pageFormat);
            final Color transparentColor = packer.getTransparentColor();
            this.image.setColor(transparentColor);
            this.image.fill();
        }
        
        public Pixmap getPixmap() {
            return this.image;
        }
        
        public OrderedMap<String, Rectangle> getRects() {
            return this.rects;
        }
        
        public Texture getTexture() {
            return this.texture;
        }
        
        public boolean updateTexture(final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final boolean useMipMaps) {
            if (this.texture != null) {
                if (!this.dirty) {
                    return false;
                }
                this.texture.load(this.texture.getTextureData());
            }
            else {
                (this.texture = new Texture(new PixmapTextureData(this.image, this.image.getFormat(), useMipMaps, false, true)) {
                    @Override
                    public void dispose() {
                        super.dispose();
                        Page.this.image.dispose();
                    }
                }).setFilter(minFilter, magFilter);
            }
            this.dirty = false;
            return true;
        }
    }
    
    public static class GuillotineStrategy implements PackStrategy
    {
        Comparator<Pixmap> comparator;
        
        @Override
        public void sort(final Array<Pixmap> pixmaps) {
            if (this.comparator == null) {
                this.comparator = new Comparator<Pixmap>() {
                    @Override
                    public int compare(final Pixmap o1, final Pixmap o2) {
                        return Math.max(o1.getWidth(), o1.getHeight()) - Math.max(o2.getWidth(), o2.getHeight());
                    }
                };
            }
            pixmaps.sort(this.comparator);
        }
        
        @Override
        public Page pack(final PixmapPacker packer, final String name, final Rectangle rect) {
            GuillotinePage page;
            if (packer.pages.size == 0) {
                page = new GuillotinePage(packer);
                packer.pages.add(page);
            }
            else {
                page = packer.pages.peek();
            }
            final int padding = packer.padding;
            rect.width += padding;
            rect.height += padding;
            Node node = this.insert(page.root, rect);
            if (node == null) {
                page = new GuillotinePage(packer);
                packer.pages.add(page);
                node = this.insert(page.root, rect);
            }
            node.full = true;
            rect.set(node.rect.x, node.rect.y, node.rect.width - padding, node.rect.height - padding);
            return page;
        }
        
        private Node insert(final Node node, final Rectangle rect) {
            if (!node.full && node.leftChild != null && node.rightChild != null) {
                Node newNode = this.insert(node.leftChild, rect);
                if (newNode == null) {
                    newNode = this.insert(node.rightChild, rect);
                }
                return newNode;
            }
            if (node.full) {
                return null;
            }
            if (node.rect.width == rect.width && node.rect.height == rect.height) {
                return node;
            }
            if (node.rect.width < rect.width || node.rect.height < rect.height) {
                return null;
            }
            node.leftChild = new Node();
            node.rightChild = new Node();
            final int deltaWidth = (int)node.rect.width - (int)rect.width;
            final int deltaHeight = (int)node.rect.height - (int)rect.height;
            if (deltaWidth > deltaHeight) {
                node.leftChild.rect.x = node.rect.x;
                node.leftChild.rect.y = node.rect.y;
                node.leftChild.rect.width = rect.width;
                node.leftChild.rect.height = node.rect.height;
                node.rightChild.rect.x = node.rect.x + rect.width;
                node.rightChild.rect.y = node.rect.y;
                node.rightChild.rect.width = node.rect.width - rect.width;
                node.rightChild.rect.height = node.rect.height;
            }
            else {
                node.leftChild.rect.x = node.rect.x;
                node.leftChild.rect.y = node.rect.y;
                node.leftChild.rect.width = node.rect.width;
                node.leftChild.rect.height = rect.height;
                node.rightChild.rect.x = node.rect.x;
                node.rightChild.rect.y = node.rect.y + rect.height;
                node.rightChild.rect.width = node.rect.width;
                node.rightChild.rect.height = node.rect.height - rect.height;
            }
            return this.insert(node.leftChild, rect);
        }
        
        static final class Node
        {
            public Node leftChild;
            public Node rightChild;
            public final Rectangle rect;
            public boolean full;
            
            Node() {
                this.rect = new Rectangle();
            }
        }
        
        static class GuillotinePage extends Page
        {
            Node root;
            
            public GuillotinePage(final PixmapPacker packer) {
                super(packer);
                this.root = new Node();
                this.root.rect.x = (float)packer.padding;
                this.root.rect.y = (float)packer.padding;
                this.root.rect.width = (float)(packer.pageWidth - packer.padding * 2);
                this.root.rect.height = (float)(packer.pageHeight - packer.padding * 2);
            }
        }
    }
    
    public static class SkylineStrategy implements PackStrategy
    {
        Comparator<Pixmap> comparator;
        
        @Override
        public void sort(final Array<Pixmap> images) {
            if (this.comparator == null) {
                this.comparator = new Comparator<Pixmap>() {
                    @Override
                    public int compare(final Pixmap o1, final Pixmap o2) {
                        return o1.getHeight() - o2.getHeight();
                    }
                };
            }
            images.sort(this.comparator);
        }
        
        @Override
        public Page pack(final PixmapPacker packer, final String name, final Rectangle rect) {
            final int padding = packer.padding;
            final int pageWidth = packer.pageWidth - padding * 2;
            final int pageHeight = packer.pageHeight - padding * 2;
            final int rectWidth = (int)rect.width + padding;
            final int rectHeight = (int)rect.height + padding;
            for (int i = 0, n = packer.pages.size; i < n; ++i) {
                final SkylinePage page = packer.pages.get(i);
                SkylinePage.Row bestRow = null;
                for (int ii = 0, nn = page.rows.size - 1; ii < nn; ++ii) {
                    final SkylinePage.Row row = page.rows.get(ii);
                    if (row.x + rectWidth < pageWidth) {
                        if (row.y + rectHeight < pageHeight) {
                            if (rectHeight <= row.height) {
                                if (bestRow == null || row.height < bestRow.height) {
                                    bestRow = row;
                                }
                            }
                        }
                    }
                }
                if (bestRow == null) {
                    final SkylinePage.Row row2 = page.rows.peek();
                    if (row2.y + rectHeight >= pageHeight) {
                        continue;
                    }
                    if (row2.x + rectWidth < pageWidth) {
                        row2.height = Math.max(row2.height, rectHeight);
                        bestRow = row2;
                    }
                    else {
                        bestRow = new SkylinePage.Row();
                        bestRow.y = row2.y + row2.height;
                        bestRow.height = rectHeight;
                        page.rows.add(bestRow);
                    }
                }
                if (bestRow != null) {
                    rect.x = (float)bestRow.x;
                    rect.y = (float)bestRow.y;
                    final SkylinePage.Row row4 = bestRow;
                    row4.x += rectWidth;
                    return page;
                }
            }
            final SkylinePage page2 = new SkylinePage(packer);
            packer.pages.add(page2);
            final SkylinePage.Row row3 = new SkylinePage.Row();
            row3.x = padding + rectWidth;
            row3.y = padding;
            row3.height = rectHeight;
            page2.rows.add(row3);
            rect.x = (float)padding;
            rect.y = (float)padding;
            return page2;
        }
        
        static class SkylinePage extends Page
        {
            Array<Row> rows;
            
            public SkylinePage(final PixmapPacker packer) {
                super(packer);
                this.rows = new Array<Row>();
            }
            
            static class Row
            {
                int x;
                int y;
                int height;
            }
        }
    }
    
    public interface PackStrategy
    {
        void sort(final Array<Pixmap> p0);
        
        Page pack(final PixmapPacker p0, final String p1, final Rectangle p2);
    }
}
