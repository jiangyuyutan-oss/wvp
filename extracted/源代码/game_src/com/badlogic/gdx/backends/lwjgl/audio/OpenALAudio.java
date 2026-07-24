// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.AudioRecorder;
import com.badlogic.gdx.audio.AudioDevice;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.files.FileHandle;
import org.lwjgl.BufferUtils;
import java.nio.FloatBuffer;
import org.lwjgl.openal.AL10;
import org.lwjgl.LWJGLException;
import org.lwjgl.openal.AL;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.LongMap;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.Audio;

public class OpenALAudio implements Audio
{
    private final int deviceBufferSize;
    private final int deviceBufferCount;
    private IntArray idleSources;
    private IntArray allSources;
    private LongMap<Integer> soundIdToSource;
    private IntMap<Long> sourceToSoundId;
    private long nextSoundId;
    private ObjectMap<String, Class<? extends OpenALSound>> extensionToSoundClass;
    private ObjectMap<String, Class<? extends OpenALMusic>> extensionToMusicClass;
    private OpenALSound[] recentSounds;
    private int mostRecetSound;
    Array<OpenALMusic> music;
    boolean noDevice;
    
    public OpenALAudio() {
        this(16, 9, 512);
    }
    
    public OpenALAudio(final int simultaneousSources, final int deviceBufferCount, final int deviceBufferSize) {
        this.nextSoundId = 0L;
        this.extensionToSoundClass = new ObjectMap<String, Class<? extends OpenALSound>>();
        this.extensionToMusicClass = new ObjectMap<String, Class<? extends OpenALMusic>>();
        this.mostRecetSound = -1;
        this.music = new Array<OpenALMusic>(false, 1, OpenALMusic.class);
        this.noDevice = false;
        this.deviceBufferSize = deviceBufferSize;
        this.deviceBufferCount = deviceBufferCount;
        this.registerSound("ogg", Ogg.Sound.class);
        this.registerMusic("ogg", Ogg.Music.class);
        this.registerSound("wav", Wav.Sound.class);
        this.registerMusic("wav", Wav.Music.class);
        this.registerSound("mp3", Mp3.Sound.class);
        this.registerMusic("mp3", Mp3.Music.class);
        try {
            AL.create();
        }
        catch (LWJGLException ex) {
            this.noDevice = true;
            ex.printStackTrace();
            return;
        }
        this.allSources = new IntArray(false, simultaneousSources);
        for (int i = 0; i < simultaneousSources; ++i) {
            final int sourceID = AL10.alGenSources();
            if (AL10.alGetError() != 0) {
                break;
            }
            this.allSources.add(sourceID);
        }
        this.idleSources = new IntArray(this.allSources);
        this.soundIdToSource = new LongMap<Integer>();
        this.sourceToSoundId = new IntMap<Long>();
        final FloatBuffer orientation = (FloatBuffer)BufferUtils.createFloatBuffer(6).put(new float[] { 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f }).flip();
        AL10.alListener(4111, orientation);
        final FloatBuffer velocity = (FloatBuffer)BufferUtils.createFloatBuffer(3).put(new float[] { 0.0f, 0.0f, 0.0f }).flip();
        AL10.alListener(4102, velocity);
        final FloatBuffer position = (FloatBuffer)BufferUtils.createFloatBuffer(3).put(new float[] { 0.0f, 0.0f, 0.0f }).flip();
        AL10.alListener(4100, position);
        this.recentSounds = new OpenALSound[simultaneousSources];
    }
    
    public void registerSound(final String extension, final Class<? extends OpenALSound> soundClass) {
        if (extension == null) {
            throw new IllegalArgumentException("extension cannot be null.");
        }
        if (soundClass == null) {
            throw new IllegalArgumentException("soundClass cannot be null.");
        }
        this.extensionToSoundClass.put(extension, soundClass);
    }
    
    public void registerMusic(final String extension, final Class<? extends OpenALMusic> musicClass) {
        if (extension == null) {
            throw new IllegalArgumentException("extension cannot be null.");
        }
        if (musicClass == null) {
            throw new IllegalArgumentException("musicClass cannot be null.");
        }
        this.extensionToMusicClass.put(extension, musicClass);
    }
    
    @Override
    public OpenALSound newSound(final FileHandle file) {
        if (file == null) {
            throw new IllegalArgumentException("file cannot be null.");
        }
        final Class<? extends OpenALSound> soundClass = this.extensionToSoundClass.get(file.extension().toLowerCase());
        if (soundClass == null) {
            throw new GdxRuntimeException("Unknown file extension for sound: " + file);
        }
        try {
            return (OpenALSound)soundClass.getConstructor(OpenALAudio.class, FileHandle.class).newInstance(this, file);
        }
        catch (Exception ex) {
            throw new GdxRuntimeException("Error creating sound " + soundClass.getName() + " for file: " + file, ex);
        }
    }
    
    @Override
    public OpenALMusic newMusic(final FileHandle file) {
        if (file == null) {
            throw new IllegalArgumentException("file cannot be null.");
        }
        final Class<? extends OpenALMusic> musicClass = this.extensionToMusicClass.get(file.extension().toLowerCase());
        if (musicClass == null) {
            throw new GdxRuntimeException("Unknown file extension for music: " + file);
        }
        try {
            return (OpenALMusic)musicClass.getConstructor(OpenALAudio.class, FileHandle.class).newInstance(this, file);
        }
        catch (Exception ex) {
            throw new GdxRuntimeException("Error creating music " + musicClass.getName() + " for file: " + file, ex);
        }
    }
    
    int obtainSource(final boolean isMusic) {
        if (this.noDevice) {
            return 0;
        }
        for (int i = 0, n = this.idleSources.size; i < n; ++i) {
            final int sourceId = this.idleSources.get(i);
            final int state = AL10.alGetSourcei(sourceId, 4112);
            if (state != 4114 && state != 4115) {
                if (isMusic) {
                    this.idleSources.removeIndex(i);
                }
                else {
                    if (this.sourceToSoundId.containsKey(sourceId)) {
                        final long soundId = this.sourceToSoundId.get(sourceId);
                        this.sourceToSoundId.remove(sourceId);
                        this.soundIdToSource.remove(soundId);
                    }
                    final long soundId = this.nextSoundId++;
                    this.sourceToSoundId.put(sourceId, soundId);
                    this.soundIdToSource.put(soundId, sourceId);
                }
                AL10.alSourceStop(sourceId);
                AL10.alSourcei(sourceId, 4105, 0);
                AL10.alSourcef(sourceId, 4106, 1.0f);
                AL10.alSourcef(sourceId, 4099, 1.0f);
                AL10.alSource3f(sourceId, 4100, 0.0f, 0.0f, 1.0f);
                return sourceId;
            }
        }
        return -1;
    }
    
    void freeSource(final int sourceID) {
        if (this.noDevice) {
            return;
        }
        AL10.alSourceStop(sourceID);
        AL10.alSourcei(sourceID, 4105, 0);
        if (this.sourceToSoundId.containsKey(sourceID)) {
            final long soundId = this.sourceToSoundId.remove(sourceID);
            this.soundIdToSource.remove(soundId);
        }
        this.idleSources.add(sourceID);
    }
    
    void freeBuffer(final int bufferID) {
        if (this.noDevice) {
            return;
        }
        for (int i = 0, n = this.idleSources.size; i < n; ++i) {
            final int sourceID = this.idleSources.get(i);
            if (AL10.alGetSourcei(sourceID, 4105) == bufferID) {
                if (this.sourceToSoundId.containsKey(sourceID)) {
                    final long soundId = this.sourceToSoundId.remove(sourceID);
                    this.soundIdToSource.remove(soundId);
                }
                AL10.alSourceStop(sourceID);
                AL10.alSourcei(sourceID, 4105, 0);
            }
        }
    }
    
    void stopSourcesWithBuffer(final int bufferID) {
        if (this.noDevice) {
            return;
        }
        for (int i = 0, n = this.idleSources.size; i < n; ++i) {
            final int sourceID = this.idleSources.get(i);
            if (AL10.alGetSourcei(sourceID, 4105) == bufferID) {
                if (this.sourceToSoundId.containsKey(sourceID)) {
                    final long soundId = this.sourceToSoundId.remove(sourceID);
                    this.soundIdToSource.remove(soundId);
                }
                AL10.alSourceStop(sourceID);
            }
        }
    }
    
    void pauseSourcesWithBuffer(final int bufferID) {
        if (this.noDevice) {
            return;
        }
        for (int i = 0, n = this.idleSources.size; i < n; ++i) {
            final int sourceID = this.idleSources.get(i);
            if (AL10.alGetSourcei(sourceID, 4105) == bufferID) {
                AL10.alSourcePause(sourceID);
            }
        }
    }
    
    void resumeSourcesWithBuffer(final int bufferID) {
        if (this.noDevice) {
            return;
        }
        for (int i = 0, n = this.idleSources.size; i < n; ++i) {
            final int sourceID = this.idleSources.get(i);
            if (AL10.alGetSourcei(sourceID, 4105) == bufferID && AL10.alGetSourcei(sourceID, 4112) == 4115) {
                AL10.alSourcePlay(sourceID);
            }
        }
    }
    
    public void update() {
        if (this.noDevice) {
            return;
        }
        for (int i = 0; i < this.music.size; ++i) {
            this.music.items[i].update();
        }
    }
    
    public long getSoundId(final int sourceId) {
        if (!this.sourceToSoundId.containsKey(sourceId)) {
            return -1L;
        }
        return this.sourceToSoundId.get(sourceId);
    }
    
    public void stopSound(final long soundId) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        AL10.alSourceStop(sourceId);
    }
    
    public void pauseSound(final long soundId) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        AL10.alSourcePause(sourceId);
    }
    
    public void resumeSound(final long soundId) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        if (AL10.alGetSourcei(sourceId, 4112) == 4115) {
            AL10.alSourcePlay(sourceId);
        }
    }
    
    public void setSoundGain(final long soundId, final float volume) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        AL10.alSourcef(sourceId, 4106, volume);
    }
    
    public void setSoundLooping(final long soundId, final boolean looping) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        AL10.alSourcei(sourceId, 4103, looping ? 1 : 0);
    }
    
    public void setSoundPitch(final long soundId, final float pitch) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        AL10.alSourcef(sourceId, 4099, pitch);
    }
    
    public void setSoundPan(final long soundId, final float pan, final float volume) {
        if (!this.soundIdToSource.containsKey(soundId)) {
            return;
        }
        final int sourceId = this.soundIdToSource.get(soundId);
        AL10.alSource3f(sourceId, 4100, MathUtils.cos((pan - 1.0f) * 3.1415927f / 2.0f), 0.0f, MathUtils.sin((pan + 1.0f) * 3.1415927f / 2.0f));
        AL10.alSourcef(sourceId, 4106, volume);
    }
    
    public void dispose() {
        if (this.noDevice) {
            return;
        }
        for (int i = 0, n = this.allSources.size; i < n; ++i) {
            final int sourceID = this.allSources.get(i);
            final int state = AL10.alGetSourcei(sourceID, 4112);
            if (state != 4116) {
                AL10.alSourceStop(sourceID);
            }
            AL10.alDeleteSources(sourceID);
        }
        this.sourceToSoundId.clear();
        this.soundIdToSource.clear();
        AL.destroy();
        while (AL.isCreated()) {
            try {
                Thread.sleep(10L);
            }
            catch (InterruptedException ex) {}
        }
    }
    
    @Override
    public AudioDevice newAudioDevice(final int sampleRate, final boolean isMono) {
        if (this.noDevice) {
            return new AudioDevice() {
                @Override
                public void writeSamples(final float[] samples, final int offset, final int numSamples) {
                }
                
                @Override
                public void writeSamples(final short[] samples, final int offset, final int numSamples) {
                }
                
                @Override
                public void setVolume(final float volume) {
                }
                
                @Override
                public boolean isMono() {
                    return isMono;
                }
                
                @Override
                public int getLatency() {
                    return 0;
                }
                
                @Override
                public void dispose() {
                }
            };
        }
        return new OpenALAudioDevice(this, sampleRate, isMono, this.deviceBufferSize, this.deviceBufferCount);
    }
    
    @Override
    public AudioRecorder newAudioRecorder(final int samplingRate, final boolean isMono) {
        if (this.noDevice) {
            return new AudioRecorder() {
                @Override
                public void read(final short[] samples, final int offset, final int numSamples) {
                }
                
                @Override
                public void dispose() {
                }
            };
        }
        return new JavaSoundAudioRecorder(samplingRate, isMono);
    }
    
    protected void retain(final OpenALSound sound, final boolean stop) {
        ++this.mostRecetSound;
        this.mostRecetSound %= this.recentSounds.length;
        if (stop && this.recentSounds[this.mostRecetSound] != null) {
            this.recentSounds[this.mostRecetSound].stop();
        }
        this.recentSounds[this.mostRecetSound] = sound;
    }
    
    public void forget(final OpenALSound sound) {
        for (int i = 0; i < this.recentSounds.length; ++i) {
            if (this.recentSounds[i] == sound) {
                this.recentSounds[i] = null;
            }
        }
    }
}
