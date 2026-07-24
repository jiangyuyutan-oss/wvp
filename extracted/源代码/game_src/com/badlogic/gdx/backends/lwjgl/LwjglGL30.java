// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GL41;
import org.lwjgl.opengl.GL40;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL32;
import java.nio.LongBuffer;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL21;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL15;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import org.lwjgl.opengl.GL12;
import java.nio.ByteBuffer;
import java.nio.Buffer;
import org.lwjgl.opengl.GL11;
import com.badlogic.gdx.graphics.GL30;

class LwjglGL30 extends LwjglGL20 implements GL30
{
    @Override
    public void glReadBuffer(final int mode) {
        GL11.glReadBuffer(mode);
    }
    
    @Override
    public void glDrawRangeElements(final int mode, final int start, final int end, final int count, final int type, final Buffer indices) {
        if (indices instanceof ByteBuffer) {
            GL12.glDrawRangeElements(mode, start, end, (ByteBuffer)indices);
        }
        else if (indices instanceof ShortBuffer) {
            GL12.glDrawRangeElements(mode, start, end, (ShortBuffer)indices);
        }
        else {
            if (!(indices instanceof IntBuffer)) {
                throw new GdxRuntimeException("indices must be byte, short or int buffer");
            }
            GL12.glDrawRangeElements(mode, start, end, (IntBuffer)indices);
        }
    }
    
    @Override
    public void glDrawRangeElements(final int mode, final int start, final int end, final int count, final int type, final int offset) {
        GL12.glDrawRangeElements(mode, start, end, count, type, offset);
    }
    
    @Override
    public void glTexImage3D(final int target, final int level, final int internalformat, final int width, final int height, final int depth, final int border, final int format, final int type, final Buffer pixels) {
        if (pixels == null) {
            GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, (ByteBuffer)null);
        }
        else if (pixels instanceof ByteBuffer) {
            GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, (ByteBuffer)pixels);
        }
        else if (pixels instanceof ShortBuffer) {
            GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, (ShortBuffer)pixels);
        }
        else if (pixels instanceof IntBuffer) {
            GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, (IntBuffer)pixels);
        }
        else if (pixels instanceof FloatBuffer) {
            GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, (FloatBuffer)pixels);
        }
        else {
            if (!(pixels instanceof DoubleBuffer)) {
                throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer, FloatBuffer or DoubleBuffer instead. Blame LWJGL");
            }
            GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, (DoubleBuffer)pixels);
        }
    }
    
    @Override
    public void glTexImage3D(final int target, final int level, final int internalformat, final int width, final int height, final int depth, final int border, final int format, final int type, final int offset) {
        GL12.glTexImage3D(target, level, internalformat, width, height, depth, border, format, type, offset);
    }
    
    @Override
    public void glTexSubImage3D(final int target, final int level, final int xoffset, final int yoffset, final int zoffset, final int width, final int height, final int depth, final int format, final int type, final Buffer pixels) {
        if (pixels instanceof ByteBuffer) {
            GL12.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, (ByteBuffer)pixels);
        }
        else if (pixels instanceof ShortBuffer) {
            GL12.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, (ShortBuffer)pixels);
        }
        else if (pixels instanceof IntBuffer) {
            GL12.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, (IntBuffer)pixels);
        }
        else if (pixels instanceof FloatBuffer) {
            GL12.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, (FloatBuffer)pixels);
        }
        else {
            if (!(pixels instanceof DoubleBuffer)) {
                throw new GdxRuntimeException("Can't use " + pixels.getClass().getName() + " with this method. Use ByteBuffer, ShortBuffer, IntBuffer, FloatBuffer or DoubleBuffer instead. Blame LWJGL");
            }
            GL12.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, (DoubleBuffer)pixels);
        }
    }
    
    @Override
    public void glTexSubImage3D(final int target, final int level, final int xoffset, final int yoffset, final int zoffset, final int width, final int height, final int depth, final int format, final int type, final int offset) {
        GL12.glTexSubImage3D(target, level, xoffset, yoffset, zoffset, width, height, depth, format, type, offset);
    }
    
    @Override
    public void glCopyTexSubImage3D(final int target, final int level, final int xoffset, final int yoffset, final int zoffset, final int x, final int y, final int width, final int height) {
        GL12.glCopyTexSubImage3D(target, level, xoffset, yoffset, zoffset, x, y, width, height);
    }
    
    @Override
    public void glGenQueries(final int n, final int[] ids, final int offset) {
        for (int i = offset; i < offset + n; ++i) {
            ids[i] = GL15.glGenQueries();
        }
    }
    
    @Override
    public void glGenQueries(final int n, final IntBuffer ids) {
        for (int i = 0; i < n; ++i) {
            ids.put(GL15.glGenQueries());
        }
    }
    
    @Override
    public void glDeleteQueries(final int n, final int[] ids, final int offset) {
        for (int i = offset; i < offset + n; ++i) {
            GL15.glDeleteQueries(ids[i]);
        }
    }
    
    @Override
    public void glDeleteQueries(final int n, final IntBuffer ids) {
        for (int i = 0; i < n; ++i) {
            GL15.glDeleteQueries(ids.get());
        }
    }
    
    @Override
    public boolean glIsQuery(final int id) {
        return GL15.glIsQuery(id);
    }
    
    @Override
    public void glBeginQuery(final int target, final int id) {
        GL15.glBeginQuery(target, id);
    }
    
    @Override
    public void glEndQuery(final int target) {
        GL15.glEndQuery(target);
    }
    
    @Override
    public void glGetQueryiv(final int target, final int pname, final IntBuffer params) {
        GL15.glGetQuery(target, pname, params);
    }
    
    @Override
    public void glGetQueryObjectuiv(final int id, final int pname, final IntBuffer params) {
        GL15.glGetQueryObjectu(id, pname, params);
    }
    
    @Override
    public boolean glUnmapBuffer(final int target) {
        return GL15.glUnmapBuffer(target);
    }
    
    @Override
    public Buffer glGetBufferPointerv(final int target, final int pname) {
        return GL15.glGetBufferPointer(target, pname);
    }
    
    @Override
    public void glDrawBuffers(final int n, final IntBuffer bufs) {
        org.lwjgl.opengl.GL20.glDrawBuffers(bufs);
    }
    
    @Override
    public void glUniformMatrix2x3fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        GL21.glUniformMatrix2x3(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix3x2fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        GL21.glUniformMatrix3x2(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix2x4fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        GL21.glUniformMatrix2x4(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix4x2fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        GL21.glUniformMatrix4x2(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix3x4fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        GL21.glUniformMatrix3x4(location, transpose, value);
    }
    
    @Override
    public void glUniformMatrix4x3fv(final int location, final int count, final boolean transpose, final FloatBuffer value) {
        GL21.glUniformMatrix4x3(location, transpose, value);
    }
    
    @Override
    public void glBlitFramebuffer(final int srcX0, final int srcY0, final int srcX1, final int srcY1, final int dstX0, final int dstY0, final int dstX1, final int dstY1, final int mask, final int filter) {
        org.lwjgl.opengl.GL30.glBlitFramebuffer(srcX0, srcY0, srcX1, srcY1, dstX0, dstY0, dstX1, dstY1, mask, filter);
    }
    
    @Override
    public void glBindFramebuffer(final int target, final int framebuffer) {
        org.lwjgl.opengl.GL30.glBindFramebuffer(target, framebuffer);
    }
    
    @Override
    public void glBindRenderbuffer(final int target, final int renderbuffer) {
        org.lwjgl.opengl.GL30.glBindRenderbuffer(target, renderbuffer);
    }
    
    @Override
    public int glCheckFramebufferStatus(final int target) {
        return org.lwjgl.opengl.GL30.glCheckFramebufferStatus(target);
    }
    
    @Override
    public void glDeleteFramebuffers(final int n, final IntBuffer framebuffers) {
        org.lwjgl.opengl.GL30.glDeleteFramebuffers(framebuffers);
    }
    
    @Override
    public void glDeleteFramebuffer(final int framebuffer) {
        org.lwjgl.opengl.GL30.glDeleteFramebuffers(framebuffer);
    }
    
    @Override
    public void glDeleteRenderbuffers(final int n, final IntBuffer renderbuffers) {
        org.lwjgl.opengl.GL30.glDeleteRenderbuffers(renderbuffers);
    }
    
    @Override
    public void glDeleteRenderbuffer(final int renderbuffer) {
        org.lwjgl.opengl.GL30.glDeleteRenderbuffers(renderbuffer);
    }
    
    @Override
    public void glGenerateMipmap(final int target) {
        org.lwjgl.opengl.GL30.glGenerateMipmap(target);
    }
    
    @Override
    public void glGenFramebuffers(final int n, final IntBuffer framebuffers) {
        org.lwjgl.opengl.GL30.glGenFramebuffers(framebuffers);
    }
    
    @Override
    public int glGenFramebuffer() {
        return org.lwjgl.opengl.GL30.glGenFramebuffers();
    }
    
    @Override
    public void glGenRenderbuffers(final int n, final IntBuffer renderbuffers) {
        org.lwjgl.opengl.GL30.glGenRenderbuffers(renderbuffers);
    }
    
    @Override
    public int glGenRenderbuffer() {
        return org.lwjgl.opengl.GL30.glGenRenderbuffers();
    }
    
    @Override
    public void glGetRenderbufferParameteriv(final int target, final int pname, final IntBuffer params) {
        org.lwjgl.opengl.GL30.glGetRenderbufferParameter(target, pname, params);
    }
    
    @Override
    public boolean glIsFramebuffer(final int framebuffer) {
        return org.lwjgl.opengl.GL30.glIsFramebuffer(framebuffer);
    }
    
    @Override
    public boolean glIsRenderbuffer(final int renderbuffer) {
        return org.lwjgl.opengl.GL30.glIsRenderbuffer(renderbuffer);
    }
    
    @Override
    public void glRenderbufferStorage(final int target, final int internalformat, final int width, final int height) {
        org.lwjgl.opengl.GL30.glRenderbufferStorage(target, internalformat, width, height);
    }
    
    @Override
    public void glRenderbufferStorageMultisample(final int target, final int samples, final int internalformat, final int width, final int height) {
        org.lwjgl.opengl.GL30.glRenderbufferStorageMultisample(target, samples, internalformat, width, height);
    }
    
    @Override
    public void glFramebufferTexture2D(final int target, final int attachment, final int textarget, final int texture, final int level) {
        org.lwjgl.opengl.GL30.glFramebufferTexture2D(target, attachment, textarget, texture, level);
    }
    
    @Override
    public void glFramebufferRenderbuffer(final int target, final int attachment, final int renderbuffertarget, final int renderbuffer) {
        org.lwjgl.opengl.GL30.glFramebufferRenderbuffer(target, attachment, renderbuffertarget, renderbuffer);
    }
    
    @Override
    public void glFramebufferTextureLayer(final int target, final int attachment, final int texture, final int level, final int layer) {
        org.lwjgl.opengl.GL30.glFramebufferTextureLayer(target, attachment, texture, level, layer);
    }
    
    @Override
    public void glFlushMappedBufferRange(final int target, final int offset, final int length) {
        org.lwjgl.opengl.GL30.glFlushMappedBufferRange(target, offset, length);
    }
    
    @Override
    public void glBindVertexArray(final int array) {
        org.lwjgl.opengl.GL30.glBindVertexArray(array);
    }
    
    @Override
    public void glDeleteVertexArrays(final int n, final int[] arrays, final int offset) {
        for (int i = offset; i < offset + n; ++i) {
            org.lwjgl.opengl.GL30.glDeleteVertexArrays(arrays[i]);
        }
    }
    
    @Override
    public void glDeleteVertexArrays(final int n, final IntBuffer arrays) {
        org.lwjgl.opengl.GL30.glDeleteVertexArrays(arrays);
    }
    
    @Override
    public void glGenVertexArrays(final int n, final int[] arrays, final int offset) {
        for (int i = offset; i < offset + n; ++i) {
            arrays[i] = org.lwjgl.opengl.GL30.glGenVertexArrays();
        }
    }
    
    @Override
    public void glGenVertexArrays(final int n, final IntBuffer arrays) {
        org.lwjgl.opengl.GL30.glGenVertexArrays(arrays);
    }
    
    @Override
    public boolean glIsVertexArray(final int array) {
        return org.lwjgl.opengl.GL30.glIsVertexArray(array);
    }
    
    @Override
    public void glBeginTransformFeedback(final int primitiveMode) {
        org.lwjgl.opengl.GL30.glBeginTransformFeedback(primitiveMode);
    }
    
    @Override
    public void glEndTransformFeedback() {
        org.lwjgl.opengl.GL30.glEndTransformFeedback();
    }
    
    @Override
    public void glBindBufferRange(final int target, final int index, final int buffer, final int offset, final int size) {
        org.lwjgl.opengl.GL30.glBindBufferRange(target, index, buffer, offset, size);
    }
    
    @Override
    public void glBindBufferBase(final int target, final int index, final int buffer) {
        org.lwjgl.opengl.GL30.glBindBufferBase(target, index, buffer);
    }
    
    @Override
    public void glTransformFeedbackVaryings(final int program, final String[] varyings, final int bufferMode) {
        org.lwjgl.opengl.GL30.glTransformFeedbackVaryings(program, varyings, bufferMode);
    }
    
    @Override
    public void glVertexAttribIPointer(final int index, final int size, final int type, final int stride, final int offset) {
        org.lwjgl.opengl.GL30.glVertexAttribIPointer(index, size, type, stride, offset);
    }
    
    @Override
    public void glGetVertexAttribIiv(final int index, final int pname, final IntBuffer params) {
        org.lwjgl.opengl.GL30.glGetVertexAttribI(index, pname, params);
    }
    
    @Override
    public void glGetVertexAttribIuiv(final int index, final int pname, final IntBuffer params) {
        org.lwjgl.opengl.GL30.glGetVertexAttribIu(index, pname, params);
    }
    
    @Override
    public void glVertexAttribI4i(final int index, final int x, final int y, final int z, final int w) {
        org.lwjgl.opengl.GL30.glVertexAttribI4i(index, x, y, z, w);
    }
    
    @Override
    public void glVertexAttribI4ui(final int index, final int x, final int y, final int z, final int w) {
        org.lwjgl.opengl.GL30.glVertexAttribI4ui(index, x, y, z, w);
    }
    
    @Override
    public void glGetUniformuiv(final int program, final int location, final IntBuffer params) {
        org.lwjgl.opengl.GL30.glGetUniformu(program, location, params);
    }
    
    @Override
    public int glGetFragDataLocation(final int program, final String name) {
        return org.lwjgl.opengl.GL30.glGetFragDataLocation(program, name);
    }
    
    @Override
    public void glUniform1uiv(final int location, final int count, final IntBuffer value) {
        org.lwjgl.opengl.GL30.glUniform1u(location, value);
    }
    
    @Override
    public void glUniform3uiv(final int location, final int count, final IntBuffer value) {
        org.lwjgl.opengl.GL30.glUniform3u(location, value);
    }
    
    @Override
    public void glUniform4uiv(final int location, final int count, final IntBuffer value) {
        org.lwjgl.opengl.GL30.glUniform4u(location, value);
    }
    
    @Override
    public void glClearBufferiv(final int buffer, final int drawbuffer, final IntBuffer value) {
        org.lwjgl.opengl.GL30.glClearBuffer(buffer, drawbuffer, value);
    }
    
    @Override
    public void glClearBufferuiv(final int buffer, final int drawbuffer, final IntBuffer value) {
        org.lwjgl.opengl.GL30.glClearBufferu(buffer, drawbuffer, value);
    }
    
    @Override
    public void glClearBufferfv(final int buffer, final int drawbuffer, final FloatBuffer value) {
        org.lwjgl.opengl.GL30.glClearBuffer(buffer, drawbuffer, value);
    }
    
    @Override
    public void glClearBufferfi(final int buffer, final int drawbuffer, final float depth, final int stencil) {
        org.lwjgl.opengl.GL30.glClearBufferfi(buffer, drawbuffer, depth, stencil);
    }
    
    @Override
    public String glGetStringi(final int name, final int index) {
        return org.lwjgl.opengl.GL30.glGetStringi(name, index);
    }
    
    @Override
    public void glCopyBufferSubData(final int readTarget, final int writeTarget, final int readOffset, final int writeOffset, final int size) {
        GL31.glCopyBufferSubData(readTarget, writeTarget, readOffset, writeOffset, size);
    }
    
    @Override
    public void glGetUniformIndices(final int program, final String[] uniformNames, final IntBuffer uniformIndices) {
        GL31.glGetUniformIndices(program, uniformNames, uniformIndices);
    }
    
    @Override
    public void glGetActiveUniformsiv(final int program, final int uniformCount, final IntBuffer uniformIndices, final int pname, final IntBuffer params) {
        GL31.glGetActiveUniforms(program, uniformIndices, pname, params);
    }
    
    @Override
    public int glGetUniformBlockIndex(final int program, final String uniformBlockName) {
        return GL31.glGetUniformBlockIndex(program, uniformBlockName);
    }
    
    @Override
    public void glGetActiveUniformBlockiv(final int program, final int uniformBlockIndex, final int pname, final IntBuffer params) {
        params.put(GL31.glGetActiveUniformBlocki(program, uniformBlockIndex, pname));
    }
    
    @Override
    public void glGetActiveUniformBlockName(final int program, final int uniformBlockIndex, final Buffer length, final Buffer uniformBlockName) {
        GL31.glGetActiveUniformBlockName(program, uniformBlockIndex, (IntBuffer)length, (ByteBuffer)uniformBlockName);
    }
    
    @Override
    public String glGetActiveUniformBlockName(final int program, final int uniformBlockIndex) {
        return GL31.glGetActiveUniformBlockName(program, uniformBlockIndex, 1024);
    }
    
    @Override
    public void glUniformBlockBinding(final int program, final int uniformBlockIndex, final int uniformBlockBinding) {
        GL31.glUniformBlockBinding(program, uniformBlockIndex, uniformBlockBinding);
    }
    
    @Override
    public void glDrawArraysInstanced(final int mode, final int first, final int count, final int instanceCount) {
        GL31.glDrawArraysInstanced(mode, first, count, instanceCount);
    }
    
    @Override
    public void glDrawElementsInstanced(final int mode, final int count, final int type, final int indicesOffset, final int instanceCount) {
        GL31.glDrawElementsInstanced(mode, count, type, indicesOffset, instanceCount);
    }
    
    @Override
    public void glGetInteger64v(final int pname, final LongBuffer params) {
        GL32.glGetInteger64(pname, params);
    }
    
    @Override
    public void glGetBufferParameteri64v(final int target, final int pname, final LongBuffer params) {
        params.put(GL32.glGetBufferParameteri64(target, pname));
    }
    
    @Override
    public void glGenSamplers(final int count, final int[] samplers, final int offset) {
        for (int i = offset; i < offset + count; ++i) {
            samplers[i] = GL33.glGenSamplers();
        }
    }
    
    @Override
    public void glGenSamplers(final int count, final IntBuffer samplers) {
        GL33.glGenSamplers(samplers);
    }
    
    @Override
    public void glDeleteSamplers(final int count, final int[] samplers, final int offset) {
        for (int i = offset; i < offset + count; ++i) {
            GL33.glDeleteSamplers(samplers[i]);
        }
    }
    
    @Override
    public void glDeleteSamplers(final int count, final IntBuffer samplers) {
        GL33.glDeleteSamplers(samplers);
    }
    
    @Override
    public boolean glIsSampler(final int sampler) {
        return GL33.glIsSampler(sampler);
    }
    
    @Override
    public void glBindSampler(final int unit, final int sampler) {
        GL33.glBindSampler(unit, sampler);
    }
    
    @Override
    public void glSamplerParameteri(final int sampler, final int pname, final int param) {
        GL33.glSamplerParameteri(sampler, pname, param);
    }
    
    @Override
    public void glSamplerParameteriv(final int sampler, final int pname, final IntBuffer param) {
        GL33.glSamplerParameter(sampler, pname, param);
    }
    
    @Override
    public void glSamplerParameterf(final int sampler, final int pname, final float param) {
        GL33.glSamplerParameterf(sampler, pname, param);
    }
    
    @Override
    public void glSamplerParameterfv(final int sampler, final int pname, final FloatBuffer param) {
        GL33.glSamplerParameter(sampler, pname, param);
    }
    
    @Override
    public void glGetSamplerParameteriv(final int sampler, final int pname, final IntBuffer params) {
        GL33.glGetSamplerParameterI(sampler, pname, params);
    }
    
    @Override
    public void glGetSamplerParameterfv(final int sampler, final int pname, final FloatBuffer params) {
        GL33.glGetSamplerParameter(sampler, pname, params);
    }
    
    @Override
    public void glVertexAttribDivisor(final int index, final int divisor) {
        GL33.glVertexAttribDivisor(index, divisor);
    }
    
    @Override
    public void glBindTransformFeedback(final int target, final int id) {
        GL40.glBindTransformFeedback(target, id);
    }
    
    @Override
    public void glDeleteTransformFeedbacks(final int n, final int[] ids, final int offset) {
        for (int i = offset; i < offset + n; ++i) {
            GL40.glDeleteTransformFeedbacks(ids[i]);
        }
    }
    
    @Override
    public void glDeleteTransformFeedbacks(final int n, final IntBuffer ids) {
        GL40.glDeleteTransformFeedbacks(ids);
    }
    
    @Override
    public void glGenTransformFeedbacks(final int n, final int[] ids, final int offset) {
        for (int i = offset; i < offset + n; ++i) {
            ids[i] = GL40.glGenTransformFeedbacks();
        }
    }
    
    @Override
    public void glGenTransformFeedbacks(final int n, final IntBuffer ids) {
        GL40.glGenTransformFeedbacks(ids);
    }
    
    @Override
    public boolean glIsTransformFeedback(final int id) {
        return GL40.glIsTransformFeedback(id);
    }
    
    @Override
    public void glPauseTransformFeedback() {
        GL40.glPauseTransformFeedback();
    }
    
    @Override
    public void glResumeTransformFeedback() {
        GL40.glResumeTransformFeedback();
    }
    
    @Override
    public void glProgramParameteri(final int program, final int pname, final int value) {
        GL41.glProgramParameteri(program, pname, value);
    }
    
    @Override
    public void glInvalidateFramebuffer(final int target, final int numAttachments, final IntBuffer attachments) {
        GL43.glInvalidateFramebuffer(target, attachments);
    }
    
    @Override
    public void glInvalidateSubFramebuffer(final int target, final int numAttachments, final IntBuffer attachments, final int x, final int y, final int width, final int height) {
        GL43.glInvalidateSubFramebuffer(target, attachments, x, y, width, height);
    }
}
