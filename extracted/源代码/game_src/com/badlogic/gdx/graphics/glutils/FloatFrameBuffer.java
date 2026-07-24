// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.GLTexture;
import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Pixmap;

public class FloatFrameBuffer extends FrameBuffer
{
    public FloatFrameBuffer(final int width, final int height, final boolean hasDepth) {
        super(null, width, height, hasDepth);
    }
    
    @Override
    protected Texture createColorTexture() {
        final FloatTextureData data = new FloatTextureData(this.width, this.height);
        final Texture result = new Texture(data);
        if (Gdx.app.getType() == Application.ApplicationType.Desktop || Gdx.app.getType() == Application.ApplicationType.Applet) {
            result.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        }
        else {
            result.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        }
        result.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
        return result;
    }
    
    @Override
    protected void disposeColorTexture(final Texture colorTexture) {
        colorTexture.dispose();
    }
}
