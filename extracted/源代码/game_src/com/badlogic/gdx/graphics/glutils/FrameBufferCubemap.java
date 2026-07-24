// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.GLTexture;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Cubemap;

public class FrameBufferCubemap extends GLFrameBuffer<Cubemap>
{
    private int currentSide;
    
    public FrameBufferCubemap(final Pixmap.Format format, final int width, final int height, final boolean hasDepth) {
        this(format, width, height, hasDepth, false);
    }
    
    public FrameBufferCubemap(final Pixmap.Format format, final int width, final int height, final boolean hasDepth, final boolean hasStencil) {
        super(format, width, height, hasDepth, hasStencil);
    }
    
    @Override
    protected Cubemap createColorTexture() {
        final int glFormat = Pixmap.Format.toGlFormat(this.format);
        final int glType = Pixmap.Format.toGlType(this.format);
        final GLOnlyTextureData data = new GLOnlyTextureData(this.width, this.height, 0, glFormat, glFormat, glType);
        final Cubemap result = new Cubemap(data, data, data, data, data, data);
        result.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        result.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
        return result;
    }
    
    @Override
    protected void disposeColorTexture(final Cubemap colorTexture) {
        colorTexture.dispose();
    }
    
    @Override
    protected void attachFrameBufferColorTexture() {
        final GL20 gl = Gdx.gl20;
        final int glHandle = this.colorTexture.getTextureObjectHandle();
        final Cubemap.CubemapSide[] values;
        final Cubemap.CubemapSide[] sides = values = Cubemap.CubemapSide.values();
        for (final Cubemap.CubemapSide side : values) {
            gl.glFramebufferTexture2D(36160, 36064, side.glEnum, glHandle, 0);
        }
    }
    
    @Override
    public void bind() {
        this.currentSide = -1;
        super.bind();
    }
    
    public boolean nextSide() {
        if (this.currentSide > 5) {
            throw new GdxRuntimeException("No remaining sides.");
        }
        if (this.currentSide == 5) {
            return false;
        }
        ++this.currentSide;
        this.bindSide(this.getSide());
        return true;
    }
    
    protected void bindSide(final Cubemap.CubemapSide side) {
        Gdx.gl20.glFramebufferTexture2D(36160, 36064, side.glEnum, this.colorTexture.getTextureObjectHandle(), 0);
    }
    
    public Cubemap.CubemapSide getSide() {
        return (this.currentSide < 0) ? null : Cubemap.CubemapSide.values()[this.currentSide];
    }
}
