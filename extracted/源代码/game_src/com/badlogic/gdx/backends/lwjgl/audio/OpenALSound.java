// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import org.lwjgl.openal.AL10;
import java.nio.ByteOrder;
import java.nio.ByteBuffer;
import com.badlogic.gdx.audio.Sound;

public class OpenALSound implements Sound
{
    private int bufferID;
    private final OpenALAudio audio;
    private float duration;
    
    public OpenALSound(final OpenALAudio audio) {
        this.bufferID = -1;
        this.audio = audio;
    }
    
    void setup(final byte[] pcm, final int channels, final int sampleRate) {
        final int bytes = pcm.length - pcm.length % ((channels > 1) ? 4 : 2);
        final int samples = bytes / (2 * channels);
        this.duration = samples / (float)sampleRate;
        final ByteBuffer buffer = ByteBuffer.allocateDirect(bytes);
        buffer.order(ByteOrder.nativeOrder());
        buffer.put(pcm, 0, bytes);
        buffer.flip();
        if (this.bufferID == -1) {
            AL10.alBufferData(this.bufferID = AL10.alGenBuffers(), (channels > 1) ? 4355 : 4353, buffer.asShortBuffer(), sampleRate);
        }
    }
    
    @Override
    public long play() {
        return this.play(1.0f);
    }
    
    @Override
    public long play(final float volume) {
        if (this.audio.noDevice) {
            return 0L;
        }
        int sourceID = this.audio.obtainSource(false);
        if (sourceID == -1) {
            this.audio.retain(this, true);
            sourceID = this.audio.obtainSource(false);
        }
        else {
            this.audio.retain(this, false);
        }
        if (sourceID == -1) {
            return -1L;
        }
        final long soundId = this.audio.getSoundId(sourceID);
        AL10.alSourcei(sourceID, 4105, this.bufferID);
        AL10.alSourcei(sourceID, 4103, 0);
        AL10.alSourcef(sourceID, 4106, volume);
        AL10.alSourcePlay(sourceID);
        return soundId;
    }
    
    @Override
    public long loop() {
        return this.loop(1.0f);
    }
    
    @Override
    public long loop(final float volume) {
        if (this.audio.noDevice) {
            return 0L;
        }
        final int sourceID = this.audio.obtainSource(false);
        if (sourceID == -1) {
            return -1L;
        }
        final long soundId = this.audio.getSoundId(sourceID);
        AL10.alSourcei(sourceID, 4105, this.bufferID);
        AL10.alSourcei(sourceID, 4103, 1);
        AL10.alSourcef(sourceID, 4106, volume);
        AL10.alSourcePlay(sourceID);
        return soundId;
    }
    
    @Override
    public void stop() {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.stopSourcesWithBuffer(this.bufferID);
    }
    
    @Override
    public void dispose() {
        if (this.audio.noDevice) {
            return;
        }
        if (this.bufferID == -1) {
            return;
        }
        this.audio.freeBuffer(this.bufferID);
        AL10.alDeleteBuffers(this.bufferID);
        this.bufferID = -1;
        this.audio.forget(this);
    }
    
    @Override
    public void stop(final long soundId) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.stopSound(soundId);
    }
    
    @Override
    public void pause() {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.pauseSourcesWithBuffer(this.bufferID);
    }
    
    @Override
    public void pause(final long soundId) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.pauseSound(soundId);
    }
    
    @Override
    public void resume() {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.resumeSourcesWithBuffer(this.bufferID);
    }
    
    @Override
    public void resume(final long soundId) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.resumeSound(soundId);
    }
    
    @Override
    public void setPitch(final long soundId, final float pitch) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.setSoundPitch(soundId, pitch);
    }
    
    @Override
    public void setVolume(final long soundId, final float volume) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.setSoundGain(soundId, volume);
    }
    
    @Override
    public void setLooping(final long soundId, final boolean looping) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.setSoundLooping(soundId, looping);
    }
    
    @Override
    public void setPan(final long soundId, final float pan, final float volume) {
        if (this.audio.noDevice) {
            return;
        }
        this.audio.setSoundPan(soundId, pan, volume);
    }
    
    @Override
    public long play(final float volume, final float pitch, final float pan) {
        final long id = this.play();
        this.setPitch(id, pitch);
        this.setPan(id, pan, volume);
        return id;
    }
    
    @Override
    public long loop(final float volume, final float pitch, final float pan) {
        final long id = this.loop();
        this.setPitch(id, pitch);
        this.setPan(id, pan, volume);
        return id;
    }
    
    public float duration() {
        return this.duration;
    }
}
