// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import com.badlogic.gdx.utils.GdxRuntimeException;
import org.lwjgl.openal.AL10;
import com.badlogic.gdx.math.MathUtils;
import org.lwjgl.BufferUtils;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import com.badlogic.gdx.audio.AudioDevice;

public class OpenALAudioDevice implements AudioDevice
{
    private static final int bytesPerSample = 2;
    private final OpenALAudio audio;
    private final int channels;
    private IntBuffer buffers;
    private int sourceID;
    private int format;
    private int sampleRate;
    private boolean isPlaying;
    private float volume;
    private float renderedSeconds;
    private float secondsPerBuffer;
    private byte[] bytes;
    private final int bufferSize;
    private final int bufferCount;
    private final ByteBuffer tempBuffer;
    
    public OpenALAudioDevice(final OpenALAudio audio, final int sampleRate, final boolean isMono, final int bufferSize, final int bufferCount) {
        this.sourceID = -1;
        this.volume = 1.0f;
        this.audio = audio;
        this.channels = (isMono ? 1 : 2);
        this.bufferSize = bufferSize;
        this.bufferCount = bufferCount;
        this.format = ((this.channels > 1) ? 4355 : 4353);
        this.sampleRate = sampleRate;
        this.secondsPerBuffer = bufferSize / 2.0f / this.channels / sampleRate;
        this.tempBuffer = BufferUtils.createByteBuffer(bufferSize);
    }
    
    @Override
    public void writeSamples(final short[] samples, final int offset, final int numSamples) {
        if (this.bytes == null || this.bytes.length < numSamples * 2) {
            this.bytes = new byte[numSamples * 2];
        }
        final int end = Math.min(offset + numSamples, samples.length);
        int i = offset;
        int ii = 0;
        while (i < end) {
            final short sample = samples[i];
            this.bytes[ii++] = (byte)(sample & 0xFF);
            this.bytes[ii++] = (byte)(sample >> 8 & 0xFF);
            ++i;
        }
        this.writeSamples(this.bytes, 0, numSamples * 2);
    }
    
    @Override
    public void writeSamples(final float[] samples, final int offset, final int numSamples) {
        if (this.bytes == null || this.bytes.length < numSamples * 2) {
            this.bytes = new byte[numSamples * 2];
        }
        final int end = Math.min(offset + numSamples, samples.length);
        int i = offset;
        int ii = 0;
        while (i < end) {
            float floatSample = samples[i];
            floatSample = MathUtils.clamp(floatSample, -1.0f, 1.0f);
            final int intSample = (int)(floatSample * 32767.0f);
            this.bytes[ii++] = (byte)(intSample & 0xFF);
            this.bytes[ii++] = (byte)(intSample >> 8 & 0xFF);
            ++i;
        }
        this.writeSamples(this.bytes, 0, numSamples * 2);
    }
    
    public void writeSamples(final byte[] data, int offset, int length) {
        if (length < 0) {
            throw new IllegalArgumentException("length cannot be < 0.");
        }
        if (this.sourceID == -1) {
            this.sourceID = this.audio.obtainSource(true);
            if (this.sourceID == -1) {
                return;
            }
            if (this.buffers == null) {
                AL10.alGenBuffers(this.buffers = BufferUtils.createIntBuffer(this.bufferCount));
                if (AL10.alGetError() != 0) {
                    throw new GdxRuntimeException("Unabe to allocate audio buffers.");
                }
            }
            AL10.alSourcei(this.sourceID, 4103, 0);
            AL10.alSourcef(this.sourceID, 4106, this.volume);
            int queuedBuffers = 0;
            for (int i = 0; i < this.bufferCount; ++i) {
                final int bufferID = this.buffers.get(i);
                final int written = Math.min(this.bufferSize, length);
                this.tempBuffer.clear();
                this.tempBuffer.put(data, offset, written).flip();
                AL10.alBufferData(bufferID, this.format, this.tempBuffer, this.sampleRate);
                AL10.alSourceQueueBuffers(this.sourceID, bufferID);
                length -= written;
                offset += written;
                ++queuedBuffers;
            }
            this.tempBuffer.clear().flip();
            for (int i = queuedBuffers; i < this.bufferCount; ++i) {
                final int bufferID = this.buffers.get(i);
                AL10.alBufferData(bufferID, this.format, this.tempBuffer, this.sampleRate);
                AL10.alSourceQueueBuffers(this.sourceID, bufferID);
            }
            AL10.alSourcePlay(this.sourceID);
            this.isPlaying = true;
        }
        while (length > 0) {
            final int written2 = this.fillBuffer(data, offset, length);
            length -= written2;
            offset += written2;
        }
    }
    
    private int fillBuffer(final byte[] data, final int offset, final int length) {
        final int written = Math.min(this.bufferSize, length);
        int bufferID;
        while (true) {
            int buffers = AL10.alGetSourcei(this.sourceID, 4118);
            if (buffers-- > 0) {
                bufferID = AL10.alSourceUnqueueBuffers(this.sourceID);
                if (bufferID != 40963) {
                    break;
                }
            }
            try {
                Thread.sleep((long)(1000.0f * this.secondsPerBuffer));
            }
            catch (InterruptedException ex) {}
        }
        this.renderedSeconds += this.secondsPerBuffer;
        this.tempBuffer.clear();
        this.tempBuffer.put(data, offset, written).flip();
        AL10.alBufferData(bufferID, this.format, this.tempBuffer, this.sampleRate);
        AL10.alSourceQueueBuffers(this.sourceID, bufferID);
        if (!this.isPlaying || AL10.alGetSourcei(this.sourceID, 4112) != 4114) {
            AL10.alSourcePlay(this.sourceID);
            this.isPlaying = true;
        }
        return written;
    }
    
    public void stop() {
        if (this.sourceID == -1) {
            return;
        }
        this.audio.freeSource(this.sourceID);
        this.sourceID = -1;
        this.renderedSeconds = 0.0f;
        this.isPlaying = false;
    }
    
    public boolean isPlaying() {
        return this.sourceID != -1 && this.isPlaying;
    }
    
    @Override
    public void setVolume(final float volume) {
        this.volume = volume;
        if (this.sourceID != -1) {
            AL10.alSourcef(this.sourceID, 4106, volume);
        }
    }
    
    public float getPosition() {
        if (this.sourceID == -1) {
            return 0.0f;
        }
        return this.renderedSeconds + AL10.alGetSourcef(this.sourceID, 4132);
    }
    
    public void setPosition(final float position) {
        this.renderedSeconds = position;
    }
    
    public int getChannels() {
        return (this.format == 4355) ? 2 : 1;
    }
    
    public int getRate() {
        return this.sampleRate;
    }
    
    @Override
    public void dispose() {
        if (this.buffers == null) {
            return;
        }
        if (this.sourceID != -1) {
            this.audio.freeSource(this.sourceID);
            this.sourceID = -1;
        }
        AL10.alDeleteBuffers(this.buffers);
        this.buffers = null;
    }
    
    @Override
    public boolean isMono() {
        return this.channels == 1;
    }
    
    @Override
    public int getLatency() {
        return (int)(this.secondsPerBuffer * this.bufferCount * 1000.0f);
    }
}
