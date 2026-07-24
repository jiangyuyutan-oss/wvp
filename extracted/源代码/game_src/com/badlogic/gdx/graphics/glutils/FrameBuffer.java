// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.GLTexture;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;

public class FrameBuffer extends GLFrameBuffer<Texture>
{
    public FrameBuffer(final Pixmap.Format format, final int width, final int height, final boolean hasDepth) {
        this(format, width, height, hasDepth, false);
    }
    
    public FrameBuffer(final Pixmap.Format format, final int width, final int height, final boolean hasDepth, final boolean hasStencil) {
        super(format, width, height, hasDepth, hasStencil);
    }
    
    @Override
    protected Texture createColorTexture() {
        final int glFormat = Pixmap.Format.toGlFormat(this.format);
        final int glType = Pixmap.Format.toGlType(this.format);
        final GLOnlyTextureData data = new GLOnlyTextureData(this.width, this.height, 0, glFormat, glFormat, glType);
        final Texture result = new Texture(data);
        result.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        result.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
        return result;
    }
    
    @Override
    protected void disposeColorTexture(final Texture colorTexture) {
        colorTexture.dispose();
    }
    
    @Override
    protected void attachFrameBufferColorTexture() {
        Gdx.gl20.glFramebufferTexture2D(36160, 36064, 3553, this.colorTexture.getTextureObjectHandle(), 0);
    }
    
    public static void unbind() {
        GLFrameBuffer.unbind();
    }
}
