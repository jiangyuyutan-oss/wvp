// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import org.lwjgl.openal.AL10;
import org.lwjgl.BufferUtils;
import com.badlogic.gdx.files.FileHandle;
import java.nio.IntBuffer;
import java.nio.ByteBuffer;
import com.badlogic.gdx.audio.Music;

public abstract class OpenALMusic implements Music
{
    private static final int bufferSize = 40960;
    private static final int bufferCount = 3;
    private static final int bytesPerSample = 2;
    private static final byte[] tempBytes;
    private static final ByteBuffer tempBuffer;
    private final OpenALAudio audio;
    private IntBuffer buffers;
    private int sourceID;
    private int format;
    private int sampleRate;
    private boolean isLooping;
    private boolean isPlaying;
    private float volume;
    private float pan;
    private float renderedSeconds;
    private float secondsPerBuffer;
    protected final FileHandle file;
    protected int bufferOverhead;
    private OnCompletionListener onCompletionListener;
    
    public OpenALMusic(final OpenALAudio audio, final FileHandle file) {
        this.sourceID = -1;
        this.volume = 1.0f;
        this.pan = 0.0f;
        this.bufferOverhead = 0;
        this.audio = audio;
        this.file = file;
        this.onCompletionListener = null;
    }
    
    protected void setup(final int channels, final int sampleRate) {
        this.format = ((channels > 1) ? 4355 : 4353);
        this.sampleRate = sampleRate;
        this.secondsPerBuffer = (40960 - this.bufferOverhead) / (float)(2 * channels * sampleRate);
    }
    
    @Override
    public void play() {
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID == -1) {
            this.sourceID = this.audio.obtainSource(true);
            if (this.sourceID == -1) {
                return;
            }
            this.audio.music.add(this);
            if (this.buffers == null) {
                AL10.alGenBuffers(this.buffers = BufferUtils.createIntBuffer(3));
                final int errorCode = AL10.alGetError();
                if (errorCode != 0) {
                    throw new GdxRuntimeException("Unable to allocate audio buffers. AL Error: " + errorCode);
                }
            }
            AL10.alSourcei(this.sourceID, 4103, 0);
            this.setPan(this.pan, this.volume);
            boolean filled = false;
            for (int i = 0; i < 3; ++i) {
                final int bufferID = this.buffers.get(i);
                if (!this.fill(bufferID)) {
                    break;
                }
                filled = true;
                AL10.alSourceQueueBuffers(this.sourceID, bufferID);
            }
            if (!filled && this.onCompletionListener != null) {
                this.onCompletionListener.onCompletion(this);
            }
            if (AL10.alGetError() != 0) {
                this.stop();
                return;
            }
        }
        if (!this.isPlaying) {
            AL10.alSourcePlay(this.sourceID);
            this.isPlaying = true;
        }
    }
    
    @Override
    public void stop() {
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID == -1) {
            return;
        }
        this.audio.music.removeValue(this, true);
        this.reset();
        this.audio.freeSource(this.sourceID);
        this.sourceID = -1;
        this.renderedSeconds = 0.0f;
        this.isPlaying = false;
    }
    
    @Override
    public void pause() {
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID != -1) {
            AL10.alSourcePause(this.sourceID);
        }
        this.isPlaying = false;
    }
    
    @Override
    public boolean isPlaying() {
        return !this.audio.noDevice && this.sourceID != -1 && this.isPlaying;
    }
    
    @Override
    public void setLooping(final boolean isLooping) {
        this.isLooping = isLooping;
    }
    
    @Override
    public boolean isLooping() {
        return this.isLooping;
    }
    
    @Override
    public void setVolume(final float volume) {
        this.volume = volume;
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID != -1) {
            AL10.alSourcef(this.sourceID, 4106, volume);
        }
    }
    
    @Override
    public float getVolume() {
        return this.volume;
    }
    
    @Override
    public void setPan(final float pan, final float volume) {
        this.volume = volume;
        this.pan = pan;
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID == -1) {
            return;
        }
        AL10.alSource3f(this.sourceID, 4100, MathUtils.cos((pan - 1.0f) * 3.1415927f / 2.0f), 0.0f, MathUtils.sin((pan + 1.0f) * 3.1415927f / 2.0f));
        AL10.alSourcef(this.sourceID, 4106, volume);
    }
    
    @Override
    public void setPosition(final float position) {
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID == -1) {
            return;
        }
        final boolean wasPlaying = this.isPlaying;
        this.isPlaying = false;
        AL10.alSourceStop(this.sourceID);
        AL10.alSourceUnqueueBuffers(this.sourceID, this.buffers);
        this.renderedSeconds += this.secondsPerBuffer * 3.0f;
        if (position <= this.renderedSeconds) {
            this.reset();
            this.renderedSeconds = 0.0f;
        }
        while (this.renderedSeconds < position - this.secondsPerBuffer && this.read(OpenALMusic.tempBytes) > 0) {
            this.renderedSeconds += this.secondsPerBuffer;
        }
        boolean filled = false;
        for (int i = 0; i < 3; ++i) {
            final int bufferID = this.buffers.get(i);
            if (!this.fill(bufferID)) {
                break;
            }
            filled = true;
            AL10.alSourceQueueBuffers(this.sourceID, bufferID);
        }
        if (!filled) {
            this.stop();
            if (this.onCompletionListener != null) {
                this.onCompletionListener.onCompletion(this);
            }
        }
        AL10.alSourcef(this.sourceID, 4132, position - this.renderedSeconds);
        if (wasPlaying) {
            AL10.alSourcePlay(this.sourceID);
            this.isPlaying = true;
        }
    }
    
    @Override
    public float getPosition() {
        if (this.audio.noDevice) {
            return 0.0f;
        }
        if (this.sourceID == -1) {
            return 0.0f;
        }
        return this.renderedSeconds + AL10.alGetSourcef(this.sourceID, 4132);
    }
    
    public abstract int read(final byte[] p0);
    
    public abstract void reset();
    
    protected void loop() {
        this.reset();
    }
    
    public int getChannels() {
        return (this.format == 4355) ? 2 : 1;
    }
    
    public int getRate() {
        return this.sampleRate;
    }
    
    public void update() {
        if (this.audio.noDevice) {
            return;
        }
        if (this.sourceID == -1) {
            return;
        }
        boolean end = false;
        int buffers = AL10.alGetSourcei(this.sourceID, 4118);
        while (buffers-- > 0) {
            final int bufferID = AL10.alSourceUnqueueBuffers(this.sourceID);
            if (bufferID == 40963) {
                break;
            }
            this.renderedSeconds += this.secondsPerBuffer;
            if (end) {
                continue;
            }
            if (this.fill(bufferID)) {
                AL10.alSourceQueueBuffers(this.sourceID, bufferID);
            }
            else {
                end = true;
            }
        }
        if (end && AL10.alGetSourcei(this.sourceID, 4117) == 0) {
            this.stop();
            if (this.onCompletionListener != null) {
                this.onCompletionListener.onCompletion(this);
            }
        }
        if (this.isPlaying && AL10.alGetSourcei(this.sourceID, 4112) != 4114) {
            AL10.alSourcePlay(this.sourceID);
        }
    }
    
    private boolean fill(final int bufferID) {
        OpenALMusic.tempBuffer.clear();
        int length = this.read(OpenALMusic.tempBytes);
        if (length <= 0) {
            if (!this.isLooping) {
                return false;
            }
            this.loop();
            this.renderedSeconds = 0.0f;
            length = this.read(OpenALMusic.tempBytes);
            if (length <= 0) {
                return false;
            }
        }
        OpenALMusic.tempBuffer.put(OpenALMusic.tempBytes, 0, length).flip();
        AL10.alBufferData(bufferID, this.format, OpenALMusic.tempBuffer, this.sampleRate);
        return true;
    }
    
    @Override
    public void dispose() {
        this.stop();
        if (this.audio.noDevice) {
            return;
        }
        if (this.buffers == null) {
            return;
        }
        AL10.alDeleteBuffers(this.buffers);
        this.buffers = null;
        this.onCompletionListener = null;
    }
    
    @Override
    public void setOnCompletionListener(final OnCompletionListener listener) {
        this.onCompletionListener = listener;
    }
    
    public int getSourceId() {
        return this.sourceID;
    }
    
    static {
        tempBytes = new byte[40960];
        tempBuffer = BufferUtils.createByteBuffer(40960);
    }
}
