// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.NumberUtils;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.Color;

public class Sprite extends TextureRegion
{
    static final int VERTEX_SIZE = 5;
    static final int SPRITE_SIZE = 20;
    final float[] vertices;
    private final Color color;
    private float x;
    private float y;
    float width;
    float height;
    private float originX;
    private float originY;
    private float rotation;
    private float scaleX;
    private float scaleY;
    private boolean dirty;
    private Rectangle bounds;
    
    public Sprite() {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        this.setColor(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public Sprite(final Texture texture) {
        this(texture, 0, 0, texture.getWidth(), texture.getHeight());
    }
    
    public Sprite(final Texture texture, final int srcWidth, final int srcHeight) {
        this(texture, 0, 0, srcWidth, srcHeight);
    }
    
    public Sprite(final Texture texture, final int srcX, final int srcY, final int srcWidth, final int srcHeight) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        if (texture == null) {
            throw new IllegalArgumentException("texture cannot be null.");
        }
        this.texture = texture;
        this.setRegion(srcX, srcY, srcWidth, srcHeight);
        this.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.setSize((float)Math.abs(srcWidth), (float)Math.abs(srcHeight));
        this.setOrigin(this.width / 2.0f, this.height / 2.0f);
    }
    
    public Sprite(final TextureRegion region) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        this.setRegion(region);
        this.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.setSize((float)region.getRegionWidth(), (float)region.getRegionHeight());
        this.setOrigin(this.width / 2.0f, this.height / 2.0f);
    }
    
    public Sprite(final TextureRegion region, final int srcX, final int srcY, final int srcWidth, final int srcHeight) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        this.setRegion(region, srcX, srcY, srcWidth, srcHeight);
        this.setColor(1.0f, 1.0f, 1.0f, 1.0f);
        this.setSize((float)Math.abs(srcWidth), (float)Math.abs(srcHeight));
        this.setOrigin(this.width / 2.0f, this.height / 2.0f);
    }
    
    public Sprite(final Sprite sprite) {
        this.vertices = new float[20];
        this.color = new Color(1.0f, 1.0f, 1.0f, 1.0f);
        this.scaleX = 1.0f;
        this.scaleY = 1.0f;
        this.dirty = true;
        this.set(sprite);
    }
    
    public void set(final Sprite sprite) {
        if (sprite == null) {
            throw new IllegalArgumentException("sprite cannot be null.");
        }
        System.arraycopy(sprite.vertices, 0, this.vertices, 0, 20);
        this.texture = sprite.texture;
        this.u = sprite.u;
        this.v = sprite.v;
        this.u2 = sprite.u2;
        this.v2 = sprite.v2;
        this.x = sprite.x;
        this.y = sprite.y;
        this.width = sprite.width;
        this.height = sprite.height;
        this.regionWidth = sprite.regionWidth;
        this.regionHeight = sprite.regionHeight;
        this.originX = sprite.originX;
        this.originY = sprite.originY;
        this.rotation = sprite.rotation;
        this.scaleX = sprite.scaleX;
        this.scaleY = sprite.scaleY;
        this.color.set(sprite.color);
        this.dirty = sprite.dirty;
    }
    
    public void setBounds(final float x, final float y, final float width, final float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        if (this.dirty) {
            return;
        }
        final float x2 = x + width;
        final float y2 = y + height;
        final float[] vertices = this.vertices;
        vertices[0] = x;
        vertices[1] = y;
        vertices[5] = x;
        vertices[6] = y2;
        vertices[10] = x2;
        vertices[11] = y2;
        vertices[15] = x2;
        vertices[16] = y;
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
        }
    }
    
    public void setSize(final float width, final float height) {
        this.width = width;
        this.height = height;
        if (this.dirty) {
            return;
        }
        final float x2 = this.x + width;
        final float y2 = this.y + height;
        final float[] vertices = this.vertices;
        vertices[0] = this.x;
        vertices[1] = this.y;
        vertices[5] = this.x;
        vertices[6] = y2;
        vertices[10] = x2;
        vertices[11] = y2;
        vertices[15] = x2;
        vertices[16] = this.y;
        if (this.rotation != 0.0f || this.scaleX != 1.0f || this.scaleY != 1.0f) {
            this.dirty = true;
        }
    }
    
    public void setPosition(final float x, final float y) {
        this.translate(x - this.x, y - this.y);
    }
    
    public void setX(final float x) {
        this.translateX(x - this.x);
    }
    
    public void setY(final float y) {
        this.translateY(y - this.y);
    }
    
    public void setCenterX(final float x) {
        this.setX(x - this.width / 2.0f);
    }
    
    public void setCenterY(final float y) {
        this.setY(y - this.height / 2.0f);
    }
    
    public void setCenter(final float x, final float y) {
        this.setCenterX(x);
        this.setCenterY(y);
    }
    
    public void translateX(final float xAmount) {
        this.x += xAmount;
        if (this.dirty) {
            return;
        }
        final float[] vertices2;
        final float[] vertices = vertices2 = this.vertices;
        final int n = 0;
        vertices2[n] += xAmount;
        final float[] array = vertices;
        final int n2 = 5;
        array[n2] += xAmount;
        final float[] array2 = vertices;
        final int n3 = 10;
        array2[n3] += xAmount;
        final float[] array3 = vertices;
        final int n4 = 15;
        array3[n4] += xAmount;
    }
    
    public void translateY(final float yAmount) {
        this.y += yAmount;
        if (this.dirty) {
            return;
        }
        final float[] vertices2;
        final float[] vertices = vertices2 = this.vertices;
        final int n = 1;
        vertices2[n] += yAmount;
        final float[] array = vertices;
        final int n2 = 6;
        array[n2] += yAmount;
        final float[] array2 = vertices;
        final int n3 = 11;
        array2[n3] += yAmount;
        final float[] array3 = vertices;
        final int n4 = 16;
        array3[n4] += yAmount;
    }
    
    public void translate(final float xAmount, final float yAmount) {
        this.x += xAmount;
        this.y += yAmount;
        if (this.dirty) {
            return;
        }
        final float[] vertices2;
        final float[] vertices = vertices2 = this.vertices;
        final int n = 0;
        vertices2[n] += xAmount;
        final float[] array = vertices;
        final int n2 = 1;
        array[n2] += yAmount;
        final float[] array2 = vertices;
        final int n3 = 5;
        array2[n3] += xAmount;
        final float[] array3 = vertices;
        final int n4 = 6;
        array3[n4] += yAmount;
        final float[] array4 = vertices;
        final int n5 = 10;
        array4[n5] += xAmount;
        final float[] array5 = vertices;
        final int n6 = 11;
        array5[n6] += yAmount;
        final float[] array6 = vertices;
        final int n7 = 15;
        array6[n7] += xAmount;
        final float[] array7 = vertices;
        final int n8 = 16;
        array7[n8] += yAmount;
    }
    
    public void setColor(final Color tint) {
        final float color = tint.toFloatBits();
        final float[] vertices = this.vertices;
        vertices[7] = (vertices[2] = color);
        vertices[17] = (vertices[12] = color);
    }
    
    public void setAlpha(final float a) {
        int intBits = NumberUtils.floatToIntColor(this.vertices[2]);
        final int alphaBits = (int)(255.0f * a) << 24;
        intBits &= 0xFFFFFF;
        intBits |= alphaBits;
        final float color = NumberUtils.intToFloatColor(intBits);
        this.vertices[2] = color;
        this.vertices[7] = color;
        this.vertices[12] = color;
        this.vertices[17] = color;
    }
    
    public void setColor(final float r, final float g, final float b, final float a) {
        final int intBits = (int)(255.0f * a) << 24 | (int)(255.0f * b) << 16 | (int)(255.0f * g) << 8 | (int)(255.0f * r);
        final float color = NumberUtils.intToFloatColor(intBits);
        final float[] vertices = this.vertices;
        vertices[7] = (vertices[2] = color);
        vertices[17] = (vertices[12] = color);
    }
    
    public void setColor(final float color) {
        final float[] vertices = this.vertices;
        vertices[7] = (vertices[2] = color);
        vertices[17] = (vertices[12] = color);
    }
    
    public void setOrigin(final float originX, final float originY) {
        this.originX = originX;
        this.originY = originY;
        this.dirty = true;
    }
    
    public void setOriginCenter() {
        this.originX = this.width / 2.0f;
        this.originY = this.height / 2.0f;
        this.dirty = true;
    }
    
    public void setRotation(final float degrees) {
        this.rotation = degrees;
        this.dirty = true;
    }
    
    public float getRotation() {
        return this.rotation;
    }
    
    public void rotate(final float degrees) {
        if (degrees == 0.0f) {
            return;
        }
        this.rotation += degrees;
        this.dirty = true;
    }
    
    public void rotate90(final boolean clockwise) {
        final float[] vertices = this.vertices;
        if (clockwise) {
            float temp = vertices[4];
            vertices[4] = vertices[19];
            vertices[19] = vertices[14];
            vertices[14] = vertices[9];
            vertices[9] = temp;
            temp = vertices[3];
            vertices[3] = vertices[18];
            vertices[18] = vertices[13];
            vertices[13] = vertices[8];
            vertices[8] = temp;
        }
        else {
            float temp = vertices[4];
            vertices[4] = vertices[9];
            vertices[9] = vertices[14];
            vertices[14] = vertices[19];
            vertices[19] = temp;
            temp = vertices[3];
            vertices[3] = vertices[8];
            vertices[8] = vertices[13];
            vertices[13] = vertices[18];
            vertices[18] = temp;
        }
    }
    
    public void setScale(final float scaleXY) {
        this.scaleX = scaleXY;
        this.scaleY = scaleXY;
        this.dirty = true;
    }
    
    public void setScale(final float scaleX, final float scaleY) {
        this.scaleX = scaleX;
        this.scaleY = scaleY;
        this.dirty = true;
    }
    
    public void scale(final float amount) {
        this.scaleX += amount;
        this.scaleY += amount;
        this.dirty = true;
    }
    
    public float[] getVertices() {
        if (this.dirty) {
            this.dirty = false;
            final float[] vertices = this.vertices;
            float localX = -this.originX;
            float localY = -this.originY;
            float localX2 = localX + this.width;
            float localY2 = localY + this.height;
            final float worldOriginX = this.x - localX;
            final float worldOriginY = this.y - localY;
            if (this.scaleX != 1.0f || this.scaleY != 1.0f) {
                localX *= this.scaleX;
                localY *= this.scaleY;
                localX2 *= this.scaleX;
                localY2 *= this.scaleY;
            }
            if (this.rotation != 0.0f) {
                final float cos = MathUtils.cosDeg(this.rotation);
                final float sin = MathUtils.sinDeg(this.rotation);
                final float localXCos = localX * cos;
                final float localXSin = localX * sin;
                final float localYCos = localY * cos;
                final float localYSin = localY * sin;
                final float localX2Cos = localX2 * cos;
                final float localX2Sin = localX2 * sin;
                final float localY2Cos = localY2 * cos;
                final float localY2Sin = localY2 * sin;
                final float x1 = localXCos - localYSin + worldOriginX;
                final float y1 = localYCos + localXSin + worldOriginY;
                vertices[0] = x1;
                vertices[1] = y1;
                final float x2 = localXCos - localY2Sin + worldOriginX;
                final float y2 = localY2Cos + localXSin + worldOriginY;
                vertices[5] = x2;
                vertices[6] = y2;
                final float x3 = localX2Cos - localY2Sin + worldOriginX;
                final float y3 = localY2Cos + localX2Sin + worldOriginY;
                vertices[10] = x3;
                vertices[11] = y3;
                vertices[15] = x1 + (x3 - x2);
                vertices[16] = y3 - (y2 - y1);
            }
            else {
                final float x4 = localX + worldOriginX;
                final float y4 = localY + worldOriginY;
                final float x5 = localX2 + worldOriginX;
                final float y5 = localY2 + worldOriginY;
                vertices[0] = x4;
                vertices[1] = y4;
                vertices[5] = x4;
                vertices[6] = y5;
                vertices[10] = x5;
                vertices[11] = y5;
                vertices[15] = x5;
                vertices[16] = y4;
            }
        }
        return this.vertices;
    }
    
    public Rectangle getBoundingRectangle() {
        final float[] vertices = this.getVertices();
        float minx = vertices[0];
        float miny = vertices[1];
        float maxx = vertices[0];
        float maxy = vertices[1];
        minx = ((minx > vertices[5]) ? vertices[5] : minx);
        minx = ((minx > vertices[10]) ? vertices[10] : minx);
        minx = ((minx > vertices[15]) ? vertices[15] : minx);
        maxx = ((maxx < vertices[5]) ? vertices[5] : maxx);
        maxx = ((maxx < vertices[10]) ? vertices[10] : maxx);
        maxx = ((maxx < vertices[15]) ? vertices[15] : maxx);
        miny = ((miny > vertices[6]) ? vertices[6] : miny);
        miny = ((miny > vertices[11]) ? vertices[11] : miny);
        miny = ((miny > vertices[16]) ? vertices[16] : miny);
        maxy = ((maxy < vertices[6]) ? vertices[6] : maxy);
        maxy = ((maxy < vertices[11]) ? vertices[11] : maxy);
        maxy = ((maxy < vertices[16]) ? vertices[16] : maxy);
        if (this.bounds == null) {
            this.bounds = new Rectangle();
        }
        this.bounds.x = minx;
        this.bounds.y = miny;
        this.bounds.width = maxx - minx;
        this.bounds.height = maxy - miny;
        return this.bounds;
    }
    
    public void draw(final Batch batch) {
        batch.draw(this.texture, this.getVertices(), 0, 20);
    }
    
    public void draw(final Batch batch, final float alphaModulation) {
        final float oldAlpha = this.getColor().a;
        this.setAlpha(oldAlpha * alphaModulation);
        this.draw(batch);
        this.setAlpha(oldAlpha);
    }
    
    public float getX() {
        return this.x;
    }
    
    public float getY() {
        return this.y;
    }
    
    public float getWidth() {
        return this.width;
    }
    
    public float getHeight() {
        return this.height;
    }
    
    public float getOriginX() {
        return this.originX;
    }
    
    public float getOriginY() {
        return this.originY;
    }
    
    public float getScaleX() {
        return this.scaleX;
    }
    
    public float getScaleY() {
        return this.scaleY;
    }
    
    public Color getColor() {
        final int intBits = NumberUtils.floatToIntColor(this.vertices[2]);
        final Color color = this.color;
        color.r = (intBits & 0xFF) / 255.0f;
        color.g = (intBits >>> 8 & 0xFF) / 255.0f;
        color.b = (intBits >>> 16 & 0xFF) / 255.0f;
        color.a = (intBits >>> 24 & 0xFF) / 255.0f;
        return color;
    }
    
    @Override
    public void setRegion(final float u, final float v, final float u2, final float v2) {
        super.setRegion(u, v, u2, v2);
        final float[] vertices = this.vertices;
        vertices[3] = u;
        vertices[4] = v2;
        vertices[8] = u;
        vertices[9] = v;
        vertices[13] = u2;
        vertices[14] = v;
        vertices[18] = u2;
        vertices[19] = v2;
    }
    
    @Override
    public void setU(final float u) {
        super.setU(u);
        this.vertices[3] = u;
        this.vertices[8] = u;
    }
    
    @Override
    public void setV(final float v) {
        super.setV(v);
        this.vertices[9] = v;
        this.vertices[14] = v;
    }
    
    @Override
    public void setU2(final float u2) {
        super.setU2(u2);
        this.vertices[13] = u2;
        this.vertices[18] = u2;
    }
    
    @Override
    public void setV2(final float v2) {
        super.setV2(v2);
        this.vertices[4] = v2;
        this.vertices[19] = v2;
    }
    
    public void setFlip(final boolean x, final boolean y) {
        boolean performX = false;
        boolean performY = false;
        if (this.isFlipX() != x) {
            performX = true;
        }
        if (this.isFlipY() != y) {
            performY = true;
        }
        this.flip(performX, performY);
    }
    
    @Override
    public void flip(final boolean x, final boolean y) {
        super.flip(x, y);
        final float[] vertices = this.vertices;
        if (x) {
            float temp = vertices[3];
            vertices[3] = vertices[13];
            vertices[13] = temp;
            temp = vertices[8];
            vertices[8] = vertices[18];
            vertices[18] = temp;
        }
        if (y) {
            float temp = vertices[4];
            vertices[4] = vertices[14];
            vertices[14] = temp;
            temp = vertices[9];
            vertices[9] = vertices[19];
            vertices[19] = temp;
        }
    }
    
    @Override
    public void scroll(final float xAmount, final float yAmount) {
        final float[] vertices = this.vertices;
        if (xAmount != 0.0f) {
            final float u = (vertices[3] + xAmount) % 1.0f;
            final float u2 = u + this.width / this.texture.getWidth();
            this.u = u;
            this.u2 = u2;
            vertices[8] = (vertices[3] = u);
            vertices[18] = (vertices[13] = u2);
        }
        if (yAmount != 0.0f) {
            final float v = (vertices[9] + yAmount) % 1.0f;
            final float v2 = v + this.height / this.texture.getHeight();
            this.v = v;
            vertices[4] = (this.v2 = v2);
            vertices[14] = (vertices[9] = v);
            vertices[19] = v2;
        }
    }
}
