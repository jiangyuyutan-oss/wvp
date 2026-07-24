// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import java.nio.ByteOrder;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.ShortBuffer;
import java.nio.DoubleBuffer;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL13;
import java.nio.Buffer;
import com.badlogic.gdx.utils.BufferUtils;
import java.nio.IntBuffer;
import java.nio.FloatBuffer;
import java.nio.ByteBuffer;
import com.badlogic.gdx.graphics.GL20;

class LwjglGL20 implements GL20
{
    private ByteBuffer buffer;
    private FloatBuffer floatBuffer;
    private IntBuffer intBuffer;
    
    LwjglGL20() {
        this.buffer = null;
        this.floatBuffer = null;
        this.intBuffer = null;
    }
    
    private void ensureBufferCapacity(final int numBytes) {
        if (this.buffer == null || this.buffer.capacity() < numBytes) {
            this.buffer = BufferUtils.newByteBuffer(numBytes);
            this.floatBuffer = this.buffer.asFloatBuffer();
            this.intBuffer = this.buffer.asIntBuffer();
        }
    }
    
    private FloatBuffer toFloatBuffer(final float[] v, final int offset, final int count) {
        this.ensureBufferCapacity(count << 2);
        this.floatBuffer.clear();
        BufferUtils.copy(v, this.floatBuffer, count, offset);
        return this.floatBuffer;
    }
    
    private IntBuffer toIntBuffer(final int[] v, final int offset, final int count) {
        this.ensureBufferCapacity(count << 2);
        this.intBuffer.clear();
        BufferUtils.copy(v, count, offset, this.intBuffer);
        return this.intBuffer;
    }
    
    @Override
    public void glActiveTexture(final int texture) {
        GL13.glActiveTexture(texture);
    }
    
    @Override
    public void glAttachShader(final int program, final int shader) {
        org.lwjgl.opengl.GL20.glAttachShader(program, shader);
    }
    
    @Override
    public void glBindAttribLocation(final int program, final int index, final String name) {
        org.lwjgl.opengl.GL20.glBindAttribLocation(program, index, name);
    }
    
    @Override
    public void glBindBuffer(final int target, final int buffer) {
        GL15.glBindBuffer(target, buffer);
    }
    
    @Override
    public void glBindFramebuffer(final int target, final int framebuffer) {
        EXTFramebufferObject.glBindFramebufferEXT(target, framebuffer);
    }
    
    @Override
    public void glBindRenderbuffer(final int target, final int renderbuffer) {
        EXTFramebufferObject.glBindRenderbufferEXT(target, renderbuffer);
    }
    
    @Override
    public void glBindTexture(final int target, final int texture) {
        GL11.glBindTexture(target, texture);
    }
    
    @Override
    public void glBlendColor(final float red, final float green, final float blue, final float alpha) {
        GL14.glBlendColor(red, green, blue, alpha);
    }
    
    @Override
    public void glBlendEquation(final int mode) {
        GL14.glBlendEquation(mode);
    }
    
    @Override
    public void glBlendEquationSeparate(final int modeRGB, final int modeAlpha) {
        org.lwjgl.opengl.GL20.glBlendEquationSeparate(modeRGB, modeAlpha);
    }
    
    @Override
    public void glBlendFunc(final int sfactor, final int dfactor) {
        GL11.glBlendFunc(sfactor, dfactor);
    }
    
    @Override
    public void glBlendFuncSeparate(final int srcRGB, final int dstRGB, final int srcAlpha, final int dstAlpha) {
        GL14.glBlendFuncSeparate(srcRGB, dstRGB, srcAlpha, dstAlpha);
    }
    
    @Override
    public void glBufferData(final int target, final int size, final Buffer data, final int usage) {
        if (data == null) {
            GL15.glBufferData(target, size, usage);
        }
        else if (data instanceof ByteBuffer) {
            GL15.glBufferData(target, (ByteBuffer)data, usage);
        }
        else if (data instanceof IntBuffer) {
            GL15.glBufferData(target, (IntBuffer)data, usage);
        }
        else if (data instanceof FloatBuffer) {
            GL15.glBufferData(target, (FloatBuffer)data, usage);
        }
        else if (data instanceof DoubleBuffer) {
            GL15.glBufferData(target, (DoubleBuffer)data, usage);
        }
        else if (data instanceof ShortBuffer) {
            GL15.glBufferData(target, (ShortBuffer)data, usage);
        }
    }
    
    @Override
    public void glBufferSubData(final int target, final int offset, final int size, final Buffer data) {
        if (data == null) {
            throw new GdxRuntimeException("Using null for the data not possible, blame LWJGL");
        }
        if (data instanceof ByteBuffer) {
            GL15.glBufferSubData(target, offset, (ByteBuffer)data);
        }
        else if (data instanceof IntBuffer) {
            GL15.glBufferSubData(target, offset, (IntBuffer)data);
        }
        else if (data instanceof FloatBuffer) {
            GL15.glBufferSubData(target, offset, (FloatBuffer)data);
        }
        else if (data instanceof DoubleBuffer) {
            GL15.glBufferSubData(target, offset, (DoubleBuffer)data);
        }
        else if (data instanceof ShortBuffer) {
            GL15.glBufferSubData(target, offset, (ShortBuffer)data);
        }
    }
    
    @Override
    public int glCheckFramebufferStatus(final int target) {
        return EXTFramebufferObject.glCheckFramebufferStatusEXT(target);
    }
    
    @Override
    public void glClear(final int mask) {
        GL11.glClear(mask);
    }
    
    @Override
    public void glClearColor(final float red, final float green, final float blue, final float alpha) {
        GL11.glClearColor(red, green, blue, alpha);
    }
    
    @Override
    public void glClearDepthf(final float depth) {
        GL11.glClearDepth(depth);
    }
    
    @Override
    public void glClearStencil(final int s) {
        GL11.glClearStencil(s);
    }
    
    @Override
    public void glColorMask(final boolean red, final boolean green, final boolean blue, final boolean alpha) {
        GL11.glColorMask(red, green, blue, alpha);
    }
    
    @Override
    public void glCompileShader(final int shader) {
        org.lwjgl.opengl.GL20.glCompileShader(shader);
    }
    
    @Override
    public void glCompressedTexImage2D(final int target, final int level, final int internalformat, final int width, final int height, final int border, final int imageSize, final Buffer data) {
        if (data instanceof ByteBuffer) {
            GL13.glCompressedTexImage2D(target, level, internalformat, width, height, border, (ByteBuffer)data);
            return;
        }
        throw new GdxRuntimeException("Can't use " + data.getClass().getName() + " with this method. Use ByteBuffer instead.");
    }
    
    @Override
    public void glCompressedTexSubImage2D(final int target, final int level, final int xoffset, final int yoffset, final int width, final int height, final int format, final int imageSize, final Buffer data) {
        throw new GdxRuntimeException("not implemented");
    }
    
    @Override
    public void glCopyTexImage2D(final int target, final int level, final int internalformat, final int x, final int y, final int width, final int height, final int border) {
        GL11.glCopyTexImage2D(target, level, internalformat, x, y, width, height, border);
    }
    
    @Override
    public void glCopyTexSubImage2D(final int target, final int level, final int xoffset, final int yoffset, final int x, final int y, final int width, final int height) {
        GL11.glCopyTexSubImage2D(target, level, xoffset, yoffset, x, y, width, height);
    }
    
    @Override
    public int glCreateProgram() {
        return org.lwjgl.opengl.GL20.glCreateProgram();
    }
    
    @Override
    public int glCreateShader(final int type) {
        return org.lwjgl.opengl.GL20.glCreateShader(type);
    }
    
    @Override
    public void glCullFace(final int mode) {
        GL11.glCullFace(mode);
    }
    
    @Override
    public void glDeleteBuffers(final int n, final IntBuffer buffers) {
        GL15.glDeleteBuffers(buffers);
    }
    
    @Override
    public void glDeleteBuffer(final int buffer) {
        GL15.glDeleteBuffers(buffer);
    }
    
    @Override
    public void glDeleteFramebuffers(final int n, final IntBuffer framebuffers) {
        EXTFramebufferObject.glDeleteFramebuffersEXT(framebuffers);
    }
    
    @Override
    public void glDeleteFramebuffer(final int framebuffer) {
        EXTFramebufferObject.glDeleteFramebuffersEXT(framebuffer);
    }
    
    @Override
    public void glDeleteProgram(final int program) {
        org.lwjgl.opengl.GL20.glDeleteProgram(program);
    }
    
    @Override
    public void glDeleteRenderbuffers(final int n, final IntBuffer renderbuffers) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT(renderbuffers);
    }
    
    @Override
    public void glDeleteRenderbuffer(final int renderbuffer) {
        EXTFramebufferObject.glDeleteRenderbuffersEXT(renderbuffer);
    }
    
    @Override
    public void glDeleteShader(final int shader) {
        org.lwjgl.opengl.GL20.glDeleteShader(shader);
    }
    
    @Override
    public void glDeleteTextures(final int n, final IntBuffer textures) {
        GL11.glDeleteTextures(textures);
    }
    
    @Override
    public void glDeleteTexture(final int texture) {
        GL11.glDeleteTextures(texture);
    }
    
    @Override
    public void glDepthFunc(final int func) {
        GL11.glDepthFunc(func);
    }
    
    @Override
    public void glDepthMask(final boolean flag) {
        GL11.glDepthMask(flag);
    }
    
    @Override
    public void glDepthRangef(final float zNear, final float zFar) {
        GL11.glDepthRange(zNear, zFar);
    }
    
    @Override
    public void glDetachShader(final int program, final int shader) {
        org.lwjgl.opengl.GL20.glDetachShader(program, shader);
    }
    
    @Override
    public void glDisable(final int cap) {
        GL11.glDisable(cap);
    }
    
    @Override
    public void glDisableVertexAttribArray(final int index) {
        org.lwjgl.opengl.GL20.glDisableVertexAttribArray(index);
    }
    
    @Override
    public void glDrawArrays(final int mode, final int first, final int count) {
        GL11.glDrawArrays(mode, first, count);
    }
    
    @Override
    public void glDrawElements(final int mode, final int count, final int type, final Buffer indices) {
        if (indices instanceof ShortBuffer && type == 5123) {
            GL11.glDrawElements(mode, (ShortBuffer)indices);
        }
        else if (indices instanceof ByteBuffer && type == 5123) {
            GL11.glDrawElements(mode, ((ByteBuffer)indices).asShortBuffer());
        }
        else {
            if (!(indices instanceof ByteBuffer) || type != 5121) {
                throw new GdxRuntimeException("Can't use " + indices.getClass().getName() + " with this method. Use ShortBuffer or ByteBuffer instead. Blame LWJGL");
            }
            GL11.glDrawElements(mode, (ByteBuffer)indices);
        }
    }
    
    @Override
    public void glEnable(final int cap) {
        GL11.glEnable(cap);
    }
    
    @Override
    public void glEnableVertexAttribArray(final int index) {
        org.lwjgl.opengl.GL20.glEnableVertexAttribArray(index);
    }
    
    @Override
    public void glFinish() {
        GL11.glFinish();
    }
    
    @Override
    public void glFlush() {
        GL11.glFlush();
    }
    
    @Override
    public void glFramebufferRenderbuffer(final int target, final int attachment, final int renderbuffertarget, final int renderbuffer) {
        EXTFramebufferObject.glFramebufferRenderbufferEXT(target, attachment, renderbuffertarget, renderbuffer);
    }
    
    @Override
    public void glFramebufferTexture2D(final int target, final int attachment, final int textarget, final int texture, final int level) {
        EXTFramebufferObject.glFramebufferTexture2DEXT(target, attachment, textarget, texture, level);
    }
    
    @Override
    public void glFrontFace(final int mode) {
        GL11.glFrontFace(mode);
    }
    
    @Override
    public void glGenBuffers(final int n, final IntBuffer buffers) {
        GL15.glGenBuffers(buffers);
    }
    
    @Override
    public int glGenBuffer() {
        return GL15.glGenBuffers();
    }
    
    @Override
    public void glGenFramebuffers(final int n, final IntBuffer framebuffers) {
        EXTFramebufferObject.glGenFramebuffersEXT(framebuffers);
    }
    
    @Override
    public int glGenFramebuffer() {
        return EXTFramebufferObject.glGenFramebuffersEXT();
    }
    
    @Override
    public void glGenRenderbuffers(final int n, final IntBuffer renderbuffers) {
        EXTFramebufferObject.glGenRenderbuffersEXT(renderbuffers);
    }
    
    @Override
    public int glGenRenderbuffer() {
        return EXTFramebufferObject.glGenRenderbuffersEXT();
    }
    
    @Override
    public void glGenTextures(final int n, final IntBuffer textures) {
        GL11.glGenTextures(textures);
    }
    
    @Override
    public int glGenTexture() {
        return GL11.glGenTextures();
    }
    
    @Override
    public void glGenerateMipmap(final int target) {
        EXTFramebufferObject.glGenerateMipmapEXT(target);
    }
    
    @Override
    public String glGetActiveAttrib(final int program, final int index, final IntBuffer size, final Buffer type) {
        final IntBuffer typeTmp = org.lwjgl.BufferUtils.createIntBuffer(2);
        final String name = org.lwjgl.opengl.GL20.glGetActiveAttrib(program, index, 256, typeTmp);
        size.put(typeTmp.get(0));
        if (type instanceof IntBuffer) {
            ((IntBuffer)type).put(typeTmp.get(1));
        }
        return name;
    }
    
    @Override
    public String glGetActiveUniform(final int program, final int index, final IntBuffer size, final Buffer type) {
        final IntBuffer typeTmp = org.lwjgl.BufferUtils.createIntBuffer(2);
        final String name = org.lwjgl.opengl.GL20.glGetActiveUniform(program, index, 256, typeTmp);
        size.put(typeTmp.get(0));
        if (type instanceof IntBuffer) {
            ((IntBuffer)type).put(typeTmp.get(1));
        }
        return name;
    }
    
    @Override
    public void glGetAttachedShaders(final int program, final int maxcount, final Buffer count, final IntBuffer shaders) {
        org.lwjgl.opengl.GL20.glGetAttachedShaders(program, (IntBuffer)count, shaders);
    }
    
    @Override
    public int glGetAttribLocation(final int program, final String name) {
        return org.lwjgl.opengl.GL20.glGetAttribLocation(program, name);
    }
    
    @Override
    public void glGetBooleanv(final int pname, final Buffer params) {
        GL11.glGetBoolean(pname, (ByteBuffer)params);
    }
    
    @Override
    public void glGetBufferParameteriv(final int target, final int pname, final IntBuffer params) {
        GL15.glGetBufferParameter(target, pname, params);
    }
    
    @Override
    public int glGetError() {
        return GL11.glGetError();
    }
    
    @Override
    public void glGetFloatv(final int pname, final FloatBuffer params) {
        GL11.glGetFloat(pname, params);
    }
    
    @Override
    public void glGetFramebufferAttachmentParameteriv(final int target, final int attachment, final int pname, final IntBuffer params) {
        EXTFramebufferObject.glGetFramebufferAttachmentParameterEXT(target, attachment, pname, params);
    }
    
    @Override
    public void glGetIntegerv(final int pname, final IntBuffer params) {
        GL11.glGetInteger(pname, params);
    }
    
    @Override
    public String glGetProgramInfoLog(final int program) {
        final ByteBuffer buffer = ByteBuffer.allocateDirect(10240);
        buffer.order(ByteOrder.nativeOrder());
        final ByteBuffer tmp = ByteBuffer.allocateDirect(4);
        tmp.order(ByteOrder.nativeOrder());
        final IntBuffer intBuffer = tmp.asIntBuffer();
        org.lwjgl.opengl.GL20.glGetProgramInfoLog(program, intBuffer, buffer);
        final int numBytes = intBuffer.get(0);
        final byte[] bytes = new byte[numBytes];
        buffer.get(bytes);
        return new String(bytes);
    }
    
    @Override
    public void glGetProgramiv(final int program, final int pname, final IntBuffer params) {
        org.lwjgl.opengl.GL20.glGetProgram(program, pname, params);
    }
    
    @Override
    public void glGetRenderbufferParameteriv(final int target, final int pname, final IntBuffer params) {
        EXTFramebufferObject.glGetRenderbufferParameterEXT(target, pname, params);
    }
    
    @Override
    public String glGetShaderInfoLog(final int shader) {
        final ByteBuffer buffer = ByteBuffer.allocateDirect(10240);
        buffer.order(ByteOrder.nativeOrder());
        final ByteBuffer tmp = ByteBuffer.allocateDirect(4);
        tmp.order(ByteOrder.nativeOrder());
        final IntBuffer intBuffer = tmp.asIntBuffer();
        org.lwjgl.opengl.GL20.glGetShaderInfoLog(shader, intBuffer, buffer);
        final int numBytes = intBuffer.get(0);
        final byte[] bytes = new byte[numBytes];
        buffer.get(bytes);
        return new String(bytes);
    }
    
    @Override
    public void glGetShaderPrecisionFormat(final int shadertype, final int precisiontype, final IntBuffer range, final IntBuffer precision) {
        throw new UnsupportedOperationException("unsupported, won't implement");
    }
    
    @Override
    public void glGetShaderiv(final int shader, final int pname, final IntBuffer params) {
        org.lwjgl.opengl.GL20.glGetShader(shader, pname, params);
    }
    
    @Override
    public String glGetString(final int name) {
        return GL11.glGetString(name);
    }
    
    @Override
    public void glGetTexParameterfv(final int target, final int pname, final FloatBuffer params) {
        GL11.glGetTexParameter(target, pname, params);
    }
    
    @Override
    public void glGetTexParameteriv(final int target, final int pname, final IntBuffer params) {
        GL11.glGetTexParameter(target, pname, params);
    }
    
    @Override
    public int glGetUniformLocation(final int program, final String name) {
        return org.lwjgl.opengl.GL20.glGetUniformLocation(program, name);
    }
    
    @Override
    public void glGetUniformfv(final int program, final int location, final FloatBuffer params) {
        org.lwjgl.opengl.GL20.glGetUniform(program, location, params);
    }
    
    @Override
    public void glGetUniformiv(final int program, final int location, final IntBuffer params) {
        org.lwjgl.opengl.GL20.glGetUniform(program, location, params);
    }
    
    @Override
    public void glGetVertexAttribPointerv(final int index, final int pname, final Buffer pointer) {
        throw new UnsupportedOperationException("unsupported, won't implement");
    }
    
    @Override
    public void glGetVertexAttribfv(final int index, final int pname, final FloatBuffer params) {
        org.lwjgl.opengl.GL20.glGetVertexAttrib(index, pname, params);
    }
    
    @Override
    public void glGetVertexAttribiv(final int index, final int pname, final IntBuffer params) {
        org.lwjgl.opengl.GL20.glGetVertexAttrib(index, pname, params);
    }
    
    @Override
    public void glHint(final int target, final int mode) {
        GL11.glHint(target, mode);
    }
    
    @Override
    public boolean glIsBuffer(final int buffer) {
        return GL15.glIsBuffer(buffer);
    }
    
    @Override
    public boolean glIsEnabled(final int cap) {
        return GL11.glIsEnabled(cap);
    }
    
    @Override
    public boolean glIsFramebuffer(final int framebuffer) {
        return EXTFramebufferObject.glIsFramebufferEXT(framebuffer);
    }
    
    @Override
    public boolean glIsProgram(final int program) {
        return org.lwjgl.opengl.GL20.glIsProgram(program);
    }
    
    @Override
    public boolean glIsRenderbuffer(final int renderbuffer) {
        return EXTFramebufferObject.glIsRenderbufferEXT(renderbuffer);
    }
    
    @Override
    public boolean glIsShader(final int shader) {
        return org.lwjgl.opengl.GL20.glIsShader(shader);
    }
    
    @Override
    public boolean glIsTexture(final int texture) {
        return GL11.glIsTexture(texture);
    }
    
    @Override
    public void glLineWidth(final float width) {
        GL11.glLineWidth(width);
    }
    
    @Override
    public void glLinkProgram(final int program) {
        org.lwjgl.opengl.GL20.glLinkProgram(program);
    }
    
    @Override
    public void glPixelStorei(final int pname, final int param) {
        GL11.glPixelStorei(pname, param);
    }
    
    @Override
    public void glPolygonOffset(final float factor, final float units) {
        GL11.glPolygonOffset(factor, units);
    }
    
    @Override
    public void glReadPixels(final int x, final int y, final int width, final int height, final int format, final int type, final Buffer pixels) {
        if (pixels instanceof ByteBuffer) {
            GL11.glReadPixels(x, y, width, height, format, type, (ByteBuffer)pixels);
        }
        else if (pixels instanceof ShortBuffer) {
            GL11.glReadPixels(x, y, width, height, format, type, (ShortBuffer)pixels);
        }
        else if (pixels instanceof IntBuffer) {
            GL11.glReadPixels(x, y, width, height, format, type, (IntBuffer)pixels);
        }
        else {
            if (!(pixels instanceof FloatBuffer)) {
                throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer or FloatBuffer instead. Blame LWJGL");
            }
            GL11.glReadPixels(x, y, width, height, format, type, (FloatBuffer)pixels);
        }
    }
    
    @Override
    public void glReleaseShaderCompiler() {
    }
    
    @Override
    public void glRenderbufferStorage(final int target, final int internalformat, final int width, final int height) {
        EXTFramebufferObject.glRenderbufferStorageEXT(target, internalformat, width, height);
    }
    
    @Override
    public void glSampleCoverage(final float value, final boolean invert) {
        GL13.glSampleCoverage(value, invert);
    }
    
    @Override
    public void glScissor(final int x, final int y, final int width, final int height) {
        GL11.glScissor(x, y, width, height);
    }
    
    @Override
    public void glShaderBinary(final int n, final IntBuffer shaders, final int binaryformat, final Buffer binary, final int length) {
        throw new UnsupportedOperationException("unsupported, won't implement");
    }
    
    @Override
    public void glShaderSource(final int shader, final String string) {
        org.lwjgl.opengl.GL20.glShaderSource(shader, string);
    }
    
    @Override
    public void glStencilFunc(final int func, final int ref, final int mask) {
        GL11.glStencilFunc(func, ref, mask);
    }
    
    @Override
    public void glStencilFuncSeparate(final int face, final int func, final int ref, final int mask) {
        org.lwjgl.opengl.GL20.glStencilFuncSeparate(face, func, ref, mask);
    }
    
    @Override
    public void glStencilMask(final int mask) {
        GL11.glStencilMask(mask);
    }
    
    @Override
    public void glStencilMaskSeparate(final int face, final int mask) {
        org.lwjgl.opengl.GL20.glStencilMaskSeparate(face, mask);
    }
    
    @Override
    public void glStencilOp(final int fail, final int zfail, final int zpass) {
        GL11.glStencilOp(fail, zfail, zpass);
    }
    
    @Override
    public void glStencilOpSeparate(final int face, final int fail, final int zfail, final int zpass) {
        org.lwjgl.opengl.GL20.glStencilOpSeparate(face, fail, zfail, zpass);
    }
    
    @Override
    public void glTexImage2D(final int target, final int level, final int internalformat, final int width, final int height, final int border, final int format, final int type, final Buffer pixels) {
        if (pixels == null) {
            GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ByteBuffer)null);
        }
        else if (pixels instanceof ByteBuffer) {
            GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ByteBuffer)pixels);
        }
        else if (pixels instanceof ShortBuffer) {
            GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (ShortBuffer)pixels);
        }
        else if (pixels instanceof IntBuffer) {
            GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (IntBuffer)pixels);
        }
        else if (pixels instanceof FloatBuffer) {
            GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (FloatBuffer)pixels);
        }
        else {
            if (!(pixels instanceof DoubleBuffer)) {
                throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer, FloatBuffer or DoubleBuffer instead. Blame LWJGL");
            }
            GL11.glTexImage2D(target, level, internalformat, width, height, border, format, type, (DoubleBuffer)pixels);
        }
    }
    
    @Override
    public void glTexParameterf(final int target, final int pname, final float param) {
        GL11.glTexParameterf(target, pname, param);
    }
    
    @Override
    public void glTexParameterfv(final int target, final int pname, final FloatBuffer params) {
        GL11.glTexParameter(target, pname, params);
    }
    
    @Override
    public void glTexParameteri(final int target, final int pname, final int param) {
        GL11.glTexParameteri(target, pname, param);
    }
    
    @Override
    public void glTexParameteriv(final int target, final int pname, final IntBuffer params) {
        GL11.glTexParameter(target, pname, params);
    }
    
    @Override
    public void glTexSubImage2D(final int target, final int level, final int xoffset, final int yoffset, final int width, final int height, final int format, final int type, final Buffer pixels) {
        if (pixels instanceof ByteBuffer) {
            GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (ByteBuffer)pixels);
        }
        else if (pixels instanceof ShortBuffer) {
            GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (ShortBuffer)pixels);
        }
        else if (pixels instanceof IntBuffer) {
            GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (IntBuffer)pixels);
        }
        else if (pixels instanceof FloatBuffer) {
            GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (FloatBuffer)pixels);
        }
        else {
            if (!(pixels instanceof DoubleBuffer)) {
                throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer, FloatBuffer or DoubleBuffer instead. Blame LWJGL");
            }
            GL11.glTexSubImage2D(target, level, xoffset, yoffset, width, height, format, type, (DoubleBuffer)pixels);
        }
    }
    
    @Override
    public void glUniform1f(final int location, final float x) {
        org.lwjgl.opengl.GL20.glUniform1f(location, x);
    }
    
    @Override
    public void glUniform1fv(final int location, final int count, final FloatBuffer v) {
        org.lwjgl.opengl.GL20.glUniform1(location, v);
    }
    
    @Override
    public void glUniform1fv(final int location, final int count, final float[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform1(location, this.toFloatBuffer(v, offset, count));
    }
    
    @Override
    public void glUniform1i(final int location, final int x) {
        org.lwjgl.opengl.GL20.glUniform1i(location, x);
    }
    
    @Override
    public void glUniform1iv(final int location, final int count, final IntBuffer v) {
        org.lwjgl.opengl.GL20.glUniform1(location, v);
    }
    
    @Override
    public void glUniform1iv(final int location, final int count, final int[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform1(location, this.toIntBuffer(v, offset, count));
    }
    
    @Override
    public void glUniform2f(final int location, final float x, final float y) {
        org.lwjgl.opengl.GL20.glUniform2f(location, x, y);
    }
    
    @Override
    public void glUniform2fv(final int location, final int count, final FloatBuffer v) {
        org.lwjgl.opengl.GL20.glUniform2(location, v);
    }
    
    @Override
    public void glUniform2fv(final int location, final int count, final float[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform2(location, this.toFloatBuffer(v, offset, count << 1));
    }
    
    @Override
    public void glUniform2i(final int location, final int x, final int y) {
        org.lwjgl.opengl.GL20.glUniform2i(location, x, y);
    }
    
    @Override
    public void glUniform2iv(final int location, final int count, final IntBuffer v) {
        org.lwjgl.opengl.GL20.glUniform2(location, v);
    }
    
    @Override
    public void glUniform2iv(final int location, final int count, final int[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform2(location, this.toIntBuffer(v, offset, count << 1));
    }
    
    @Override
    public void glUniform3f(final int location, final float x, final float y, final float z) {
        org.lwjgl.opengl.GL20.glUniform3f(location, x, y, z);
    }
    
    @Override
    public void glUniform3fv(final int location, final int count, final FloatBuffer v) {
        org.lwjgl.opengl.GL20.glUniform3(location, v);
    }
    
    @Override
    public void glUniform3fv(final int location, final int count, final float[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform3(location, this.toFloatBuffer(v, offset, count * 3));
    }
    
    @Override
    public void glUniform3i(final int location, final int x, final int y, final int z) {
        org.lwjgl.opengl.GL20.glUniform3i(location, x, y, z);
    }
    
    @Override
    public void glUniform3iv(final int location, final int count, final IntBuffer v) {
        org.lwjgl.opengl.GL20.glUniform3(location, v);
    }
    
    @Override
    public void glUniform3iv(final int location, final int count, final int[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform3(location, this.toIntBuffer(v, offset, count * 3));
    }
    
    @Override
    public void glUniform4f(final int location, final float x, final float y, final float z, final float w) {
        org.lwjgl.opengl.GL20.glUniform4f(location, x, y, z, w);
    }
    
    @Override
    public void glUniform4fv(final int location, final int count, final FloatBuffer v) {
        org.lwjgl.opengl.GL20.glUniform4(location, v);
    }
    
    @Override
    public void glUniform4fv(final int location, final int count, final float[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform4(location, this.toFloatBuffer(v, offset, count << 2));
    }
    
    @Override
    public void glUniform4i(final int location, final int x, final int y, final int z, final int w) {
        org.lwjgl.opengl.GL20.glUniform4i(location, x, y, z, w);
    }
    
    @Override
    public void glUniform4iv(final int location, final int count, final IntBuffer v) {
        org.lwjgl.opengl.GL20.glUniform4(location, v);
    }
    
    @Override
    public void glUniform4iv(final int location, final int count, final int[] v, final int offset) {
        org.lwjgl.opengl.GL20.glUniform4(location, this.toIntBuffer(v, offset, count << 2));
    }
    
    @Override
    public void glUniformMatrix2fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        org.lwjgl.opengl.GL20.glUniformMatrix2(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix2fv(final int location, final int count, final boolean transpose, final float[] value, final int offset) {
        org.lwjgl.opengl.GL20.glUniformMatrix2(location, transpose, this.toFloatBuffer(value, offset, count << 2));
    }
    
    @Override
    public void glUniformMatrix3fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        org.lwjgl.opengl.GL20.glUniformMatrix3(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix3fv(final int location, final int count, final boolean transpose, final float[] value, final int offset) {
        org.lwjgl.opengl.GL20.glUniformMatrix3(location, transpose, this.toFloatBuffer(value, offset, count * 9));
    }
    
    @Override
    public void glUniformMatrix4fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        org.lwjgl.opengl.GL20.glUniformMatrix4(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix4fv(final int location, final int count, final boolean transpose, final float[] value, final int offset) {
        org.lwjgl.opengl.GL20.glUniformMatrix4(location, transpose, this.toFloatBuffer(value, offset, count << 4));
    }
    
    @Override
    public void glUseProgram(final int program) {
        org.lwjgl.opengl.GL20.glUseProgram(program);
    }
    
    @Override
    public void glValidateProgram(final int program) {
        org.lwjgl.opengl.GL20.glValidateProgram(program);
    }
    
    @Override
    public void glVertexAttrib1f(final int indx, final float x) {
        org.lwjgl.opengl.GL20.glVertexAttrib1f(indx, x);
    }
    
    @Override
    public void glVertexAttrib1fv(final int indx, final FloatBuffer values) {
        org.lwjgl.opengl.GL20.glVertexAttrib1f(indx, values.get());
    }
    
    @Override
    public void glVertexAttrib2f(final int indx, final float x, final float y) {
        org.lwjgl.opengl.GL20.glVertexAttrib2f(indx, x, y);
    }
    
    @Override
    public void glVertexAttrib2fv(final int indx, final FloatBuffer values) {
        org.lwjgl.opengl.GL20.glVertexAttrib2f(indx, values.get(), values.get());
    }
    
    @Override
    public void glVertexAttrib3f(final int indx, final float x, final float y, final float z) {
        org.lwjgl.opengl.GL20.glVertexAttrib3f(indx, x, y, z);
    }
    
    @Override
    public void glVertexAttrib3fv(final int indx, final FloatBuffer values) {
        org.lwjgl.opengl.GL20.glVertexAttrib3f(indx, values.get(), values.get(), values.get());
    }
    
    @Override
    public void glVertexAttrib4f(final int indx, final float x, final float y, final float z, final float w) {
        org.lwjgl.opengl.GL20.glVertexAttrib4f(indx, x, y, z, w);
    }
    
    @Override
    public void glVertexAttrib4fv(final int indx, final FloatBuffer values) {
        org.lwjgl.opengl.GL20.glVertexAttrib4f(indx, values.get(), values.get(), values.get(), values.get());
    }
    
    @Override
    public void glVertexAttribPointer(final int indx, final int size, final int type, final boolean normalized, final int stride, final Buffer buffer) {
        if (buffer instanceof ByteBuffer) {
            if (type == 5120) {
                org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, false, normalized, stride, (ByteBuffer)buffer);
            }
            else if (type == 5121) {
                org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, true, normalized, stride, (ByteBuffer)buffer);
            }
            else if (type == 5122) {
                org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, false, normalized, stride, ((ByteBuffer)buffer).asShortBuffer());
            }
            else if (type == 5123) {
                org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, true, normalized, stride, ((ByteBuffer)buffer).asShortBuffer());
            }
            else {
                if (type != 5126) {
                    throw new GdxRuntimeException("Can't use " + buffer.getClass().getName() + " with type " + type + " with this method. Use ByteBuffer and one of GL_BYTE, GL_UNSIGNED_BYTE, GL_SHORT, GL_UNSIGNED_SHORT or GL_FLOAT for type. Blame LWJGL");
                }
                org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, normalized, stride, ((ByteBuffer)buffer).asFloatBuffer());
            }
        }
        else {
            if (!(buffer instanceof FloatBuffer)) {
                throw new GdxRuntimeException("Can't use " + buffer.getClass().getName() + " with this method. Use ByteBuffer instead. Blame LWJGL");
            }
            if (type != 5126) {
                throw new GdxRuntimeException("Can't use " + buffer.getClass().getName() + " with type " + type + " with this method.");
            }
            org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, normalized, stride, (FloatBuffer)buffer);
        }
    }
    
    @Override
    public void glViewport(final int x, final int y, final int width, final int height) {
        GL11.glViewport(x, y, width, height);
    }
    
    @Override
    public void glDrawElements(final int mode, final int count, final int type, final int indices) {
        GL11.glDrawElements(mode, count, type, indices);
    }
    
    @Override
    public void glVertexAttribPointer(final int indx, final int size, final int type, final boolean normalized, final int stride, final int ptr) {
        org.lwjgl.opengl.GL20.glVertexAttribPointer(indx, size, type, normalized, stride, ptr);
    }
}
