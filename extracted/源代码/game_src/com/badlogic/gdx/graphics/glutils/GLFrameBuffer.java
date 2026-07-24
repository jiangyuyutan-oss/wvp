// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.glutils;

import java.util.HashMap;
import java.util.Iterator;
import java.nio.IntBuffer;
import com.badlogic.gdx.graphics.GL20;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.Application;
import java.util.Map;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.graphics.GLTexture;

public abstract class GLFrameBuffer<T extends GLTexture> implements Disposable
{
    protected static final Map<Application, Array<GLFrameBuffer>> buffers;
    protected static final int GL_DEPTH24_STENCIL8_OES = 35056;
    protected T colorTexture;
    protected static int defaultFramebufferHandle;
    protected static boolean defaultFramebufferHandleInitialized;
    protected int framebufferHandle;
    protected int depthbufferHandle;
    protected int stencilbufferHandle;
    protected int depthStencilPackedBufferHandle;
    protected final int width;
    protected final int height;
    protected final boolean hasDepth;
    protected final boolean hasStencil;
    protected boolean hasDepthStencilPackedBuffer;
    protected final Pixmap.Format format;
    
    public GLFrameBuffer(final Pixmap.Format format, final int width, final int height, final boolean hasDepth) {
        this(format, width, height, hasDepth, false);
    }
    
    public GLFrameBuffer(final Pixmap.Format format, final int width, final int height, final boolean hasDepth, final boolean hasStencil) {
        this.width = width;
        this.height = height;
        this.format = format;
        this.hasDepth = hasDepth;
        this.hasStencil = hasStencil;
        this.build();
        addManagedFrameBuffer(Gdx.app, this);
    }
    
    protected abstract T createColorTexture();
    
    protected abstract void disposeColorTexture(final T p0);
    
    protected abstract void attachFrameBufferColorTexture();
    
    protected void build() {
        final GL20 gl = Gdx.gl20;
        if (!GLFrameBuffer.defaultFramebufferHandleInitialized) {
            GLFrameBuffer.defaultFramebufferHandleInitialized = true;
            if (Gdx.app.getType() == Application.ApplicationType.iOS) {
                final IntBuffer intbuf = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asIntBuffer();
                gl.glGetIntegerv(36006, intbuf);
                GLFrameBuffer.defaultFramebufferHandle = intbuf.get(0);
            }
            else {
                GLFrameBuffer.defaultFramebufferHandle = 0;
            }
        }
        this.colorTexture = this.createColorTexture();
        this.framebufferHandle = gl.glGenFramebuffer();
        if (this.hasDepth) {
            this.depthbufferHandle = gl.glGenRenderbuffer();
        }
        if (this.hasStencil) {
            this.stencilbufferHandle = gl.glGenRenderbuffer();
        }
        gl.glBindTexture(this.colorTexture.glTarget, this.colorTexture.getTextureObjectHandle());
        if (this.hasDepth) {
            gl.glBindRenderbuffer(36161, this.depthbufferHandle);
            gl.glRenderbufferStorage(36161, 33189, this.colorTexture.getWidth(), this.colorTexture.getHeight());
        }
        if (this.hasStencil) {
            gl.glBindRenderbuffer(36161, this.stencilbufferHandle);
            gl.glRenderbufferStorage(36161, 36168, this.colorTexture.getWidth(), this.colorTexture.getHeight());
        }
        gl.glBindFramebuffer(36160, this.framebufferHandle);
        this.attachFrameBufferColorTexture();
        if (this.hasDepth) {
            gl.glFramebufferRenderbuffer(36160, 36096, 36161, this.depthbufferHandle);
        }
        if (this.hasStencil) {
            gl.glFramebufferRenderbuffer(36160, 36128, 36161, this.stencilbufferHandle);
        }
        gl.glBindRenderbuffer(36161, 0);
        gl.glBindTexture(this.colorTexture.glTarget, 0);
        int result = gl.glCheckFramebufferStatus(36160);
        if (result == 36061 && this.hasDepth && this.hasStencil && (Gdx.graphics.supportsExtension("GL_OES_packed_depth_stencil") || Gdx.graphics.supportsExtension("GL_EXT_packed_depth_stencil"))) {
            if (this.hasDepth) {
                gl.glDeleteRenderbuffer(this.depthbufferHandle);
                this.depthbufferHandle = 0;
            }
            if (this.hasStencil) {
                gl.glDeleteRenderbuffer(this.stencilbufferHandle);
                this.stencilbufferHandle = 0;
            }
            this.depthStencilPackedBufferHandle = gl.glGenRenderbuffer();
            this.hasDepthStencilPackedBuffer = true;
            gl.glBindRenderbuffer(36161, this.depthStencilPackedBufferHandle);
            gl.glRenderbufferStorage(36161, 35056, this.colorTexture.getWidth(), this.colorTexture.getHeight());
            gl.glBindRenderbuffer(36161, 0);
            gl.glFramebufferRenderbuffer(36160, 36096, 36161, this.depthStencilPackedBufferHandle);
            gl.glFramebufferRenderbuffer(36160, 36128, 36161, this.depthStencilPackedBufferHandle);
            result = gl.glCheckFramebufferStatus(36160);
        }
        gl.glBindFramebuffer(36160, GLFrameBuffer.defaultFramebufferHandle);
        if (result == 36053) {
            return;
        }
        this.disposeColorTexture(this.colorTexture);
        if (this.hasDepthStencilPackedBuffer) {
            gl.glDeleteBuffer(this.depthStencilPackedBufferHandle);
        }
        else {
            if (this.hasDepth) {
                gl.glDeleteRenderbuffer(this.depthbufferHandle);
            }
            if (this.hasStencil) {
                gl.glDeleteRenderbuffer(this.stencilbufferHandle);
            }
        }
        gl.glDeleteFramebuffer(this.framebufferHandle);
        if (result == 36054) {
            throw new IllegalStateException("frame buffer couldn't be constructed: incomplete attachment");
        }
        if (result == 36057) {
            throw new IllegalStateException("frame buffer couldn't be constructed: incomplete dimensions");
        }
        if (result == 36055) {
            throw new IllegalStateException("frame buffer couldn't be constructed: missing attachment");
        }
        if (result == 36061) {
            throw new IllegalStateException("frame buffer couldn't be constructed: unsupported combination of formats");
        }
        throw new IllegalStateException("frame buffer couldn't be constructed: unknown error " + result);
    }
    
    @Override
    public void dispose() {
        final GL20 gl = Gdx.gl20;
        this.disposeColorTexture(this.colorTexture);
        if (this.hasDepthStencilPackedBuffer) {
            gl.glDeleteRenderbuffer(this.depthStencilPackedBufferHandle);
        }
        else {
            if (this.hasDepth) {
                gl.glDeleteRenderbuffer(this.depthbufferHandle);
            }
            if (this.hasStencil) {
                gl.glDeleteRenderbuffer(this.stencilbufferHandle);
            }
        }
        gl.glDeleteFramebuffer(this.framebufferHandle);
        if (GLFrameBuffer.buffers.get(Gdx.app) != null) {
            GLFrameBuffer.buffers.get(Gdx.app).removeValue(this, true);
        }
    }
    
    public void bind() {
        Gdx.gl20.glBindFramebuffer(36160, this.framebufferHandle);
    }
    
    public static void unbind() {
        Gdx.gl20.glBindFramebuffer(36160, GLFrameBuffer.defaultFramebufferHandle);
    }
    
    public void begin() {
        this.bind();
        this.setFrameBufferViewport();
    }
    
    protected void setFrameBufferViewport() {
        Gdx.gl20.glViewport(0, 0, this.colorTexture.getWidth(), this.colorTexture.getHeight());
    }
    
    public void end() {
        this.end(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
    }
    
    public void end(final int x, final int y, final int width, final int height) {
        unbind();
        Gdx.gl20.glViewport(x, y, width, height);
    }
    
    public T getColorBufferTexture() {
        return this.colorTexture;
    }
    
    public int getFramebufferHandle() {
        return this.framebufferHandle;
    }
    
    public int getDepthBufferHandle() {
        return this.depthbufferHandle;
    }
    
    public int getStencilBufferHandle() {
        return this.stencilbufferHandle;
    }
    
    protected int getDepthStencilPackedBuffer() {
        return this.depthStencilPackedBufferHandle;
    }
    
    public int getHeight() {
        return this.colorTexture.getHeight();
    }
    
    public int getWidth() {
        return this.colorTexture.getWidth();
    }
    
    public int getDepth() {
        return this.colorTexture.getDepth();
    }
    
    private static void addManagedFrameBuffer(final Application app, final GLFrameBuffer frameBuffer) {
        Array<GLFrameBuffer> managedResources = GLFrameBuffer.buffers.get(app);
        if (managedResources == null) {
            managedResources = new Array<GLFrameBuffer>();
        }
        managedResources.add(frameBuffer);
        GLFrameBuffer.buffers.put(app, managedResources);
    }
    
    public static void invalidateAllFrameBuffers(final Application app) {
        if (Gdx.gl20 == null) {
            return;
        }
        final Array<GLFrameBuffer> bufferArray = GLFrameBuffer.buffers.get(app);
        if (bufferArray == null) {
            return;
        }
        for (int i = 0; i < bufferArray.size; ++i) {
            bufferArray.get(i).build();
        }
    }
    
    public static void clearAllFrameBuffers(final Application app) {
        GLFrameBuffer.buffers.remove(app);
    }
    
    public static StringBuilder getManagedStatus(final StringBuilder builder) {
        builder.append("Managed buffers/app: { ");
        for (final Application app : GLFrameBuffer.buffers.keySet()) {
            builder.append(GLFrameBuffer.buffers.get(app).size);
            builder.append(" ");
        }
        builder.append("}");
        return builder;
    }
    
    public static String getManagedStatus() {
        return getManagedStatus(new StringBuilder()).toString();
    }
    
    static {
        buffers = new HashMap<Application, Array<GLFrameBuffer>>();
        GLFrameBuffer.defaultFramebufferHandleInitialized = false;
    }
}
