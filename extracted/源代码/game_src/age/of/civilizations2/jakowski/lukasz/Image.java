// 
// Decompiled by Procyon v0.6-prerelease
// 

package age.of.civilizations2.jakowski.lukasz;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.Texture;

class Image
{
    private Texture texture;
    private int iWidth;
    private int iHeight;
    
    protected Image(final Texture texture) {
        this.init(texture, Texture.TextureFilter.Linear, Texture.TextureFilter.Linear, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
    }
    
    protected Image(final Texture texture, final Texture.TextureFilter nTextureFilter) {
        this.init(texture, nTextureFilter, nTextureFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
    }
    
    protected Image(final Texture texture, final Texture.TextureFilter nTextureFilter, final Texture.TextureWrap nTextureWrap) {
        this.init(texture, nTextureFilter, nTextureFilter, nTextureWrap, nTextureWrap);
    }
    
    protected Image(final Texture texture, final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter) {
        this.init(texture, minFilter, magFilter, Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
    }
    
    protected Image(final Texture texture, final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final Texture.TextureWrap wrapU, final Texture.TextureWrap wrapV) {
        this.init(texture, minFilter, magFilter, wrapU, wrapV);
    }
    
    protected final void init(final Texture texture, final Texture.TextureFilter minFilter, final Texture.TextureFilter magFilter, final Texture.TextureWrap wrapU, final Texture.TextureWrap wrapV) {
        (this.texture = texture).setFilter(minFilter, magFilter);
        this.texture.setWrap(wrapU, wrapV);
        this.iWidth = texture.getWidth();
        this.iHeight = texture.getHeight();
    }
    
    protected final void draw(final SpriteBatch oSB) {
        this.draw(oSB, 0, 0, 0, 0, this.iWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY) {
        this.draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final boolean flipX) {
        this.draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, flipX, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final boolean flipX, final boolean flipY) {
        this.draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, flipX, flipY);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final float scale) {
        this.draw(oSB, nPosX, nPosY, 0, 0, this.iWidth, this.iHeight, scale, scale, 0.0f, 0, 0, this.iWidth, this.iHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth) {
        this.draw(oSB, nPosX, nPosY, 0, 0, nWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, nWidth, this.iHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final boolean flipY) {
        this.draw(oSB, nPosX, nPosY, 0, 0, nWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, nWidth, this.iHeight, false, flipY);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final boolean flipX, final boolean flipY) {
        this.draw(oSB, nPosX, nPosY, 0, 0, nWidth, this.iHeight, 1.0f, 1.0f, 0.0f, 0, 0, nWidth, this.iHeight, flipX, flipY);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final boolean flipX, final boolean flipY) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, flipX, flipY);
    }
    
    protected final void draw2(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, 0, 0, nWidth, nHeight, false, false);
    }
    
    protected final void draw2(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int srcX, final int srcY) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, srcX, srcY, nWidth, nHeight, false, false);
    }
    
    protected final void draw2(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int srcX, final int srcY, final float fRotate) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, fRotate, srcX, srcY, nWidth, nHeight, false, false);
    }
    
    protected final void draw2(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final int srcX, final int srcY, final float fRotate, final boolean flipX, final boolean flipY) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, fRotate, srcX, srcY, nWidth, nHeight, flipX, flipY);
    }
    
    protected final void draw2(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final boolean flipX) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, 0, 0, nWidth, nHeight, flipX, false);
    }
    
    protected final void draw2(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final boolean flipX, final boolean flipY) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, 0, 0, nWidth, nHeight, flipX, flipY);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final float rotation) {
        this.draw(oSB, nPosX, nPosY, 0, 0, nWidth, -nHeight, 1.0f, 1.0f, rotation, 0, 0, nWidth, nHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final float rotation, final int srcX) {
        this.draw(oSB, nPosX, nPosY, 0, 0, nWidth, -nHeight, 1.0f, 1.0f, rotation, srcX, 0, nWidth, nHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight, final float rotation, final int srcX, final boolean flipX) {
        this.draw(oSB, nPosX, nPosY, 0, 0, nWidth, -nHeight, 1.0f, 1.0f, rotation, srcX, 0, nWidth, nHeight, flipX, false);
    }
    
    protected final void draw3(final SpriteBatch oSB, final int nPosX, final int nPosY, final int nWidth, final int nHeight) {
        this.draw(oSB, nPosX, nPosY + nHeight, 0, 0, nWidth, nHeight, 1.0f, 1.0f, 0.0f, 0, 0, this.iWidth, this.iHeight, false, false);
    }
    
    protected final void draw(final SpriteBatch oSB, final int nPosX, final int nPosY, final int originX, final int originY, final int nWidth, final int nHeight, final float scaleX, final float scaleY, final float rotation, final int srcX, final int srcY, final int srcWidth, final int srcHeight, final boolean flipX, final boolean flipY) {
        oSB.draw(this.texture, (float)nPosX, (float)(-nPosY - this.iHeight), (float)originX, (float)originY, (float)nWidth, (float)nHeight, scaleX, scaleY, rotation, srcX, srcY, srcWidth, srcHeight, flipX, flipY);
    }
    
    protected final Texture getTexture() {
        return this.texture;
    }
    
    protected final void setTexture(final Texture texture) {
        this.texture = texture;
    }
    
    protected final int getWidth() {
        return this.iWidth;
    }
    
    protected final int getHeight() {
        return this.iHeight;
    }
    
    protected final void dispose() {
        if (this.texture != null) {
            this.texture.dispose();
        }
        this.texture = null;
    }
}
