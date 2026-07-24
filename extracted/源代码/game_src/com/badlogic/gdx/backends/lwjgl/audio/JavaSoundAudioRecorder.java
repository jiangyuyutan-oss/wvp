// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import com.badlogic.gdx.utils.GdxRuntimeException;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.TargetDataLine;
import com.badlogic.gdx.audio.AudioRecorder;

public class JavaSoundAudioRecorder implements AudioRecorder
{
    private TargetDataLine line;
    private byte[] buffer;
    
    public JavaSoundAudioRecorder(final int samplingRate, final boolean isMono) {
        this.buffer = new byte[4096];
        try {
            final AudioFormat format = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, (float)samplingRate, 16, isMono ? 1 : 2, isMono ? 2 : 4, (float)samplingRate, false);
            (this.line = AudioSystem.getTargetDataLine(format)).open(format, this.buffer.length);
            this.line.start();
        }
        catch (Exception ex) {
            throw new GdxRuntimeException("Error creating JavaSoundAudioRecorder.", ex);
        }
    }
    
    @Override
    public void read(final short[] samples, final int offset, final int numSamples) {
        if (this.buffer.length < numSamples * 2) {
            this.buffer = new byte[numSamples * 2];
        }
        for (int toRead = numSamples * 2, read = 0; read != toRead; read += this.line.read(this.buffer, read, toRead - read)) {}
        for (int i = 0, j = 0; i < numSamples * 2; i += 2, ++j) {
            samples[offset + j] = (short)(this.buffer[i + 1] << 8 | (this.buffer[i] & 0xFF));
        }
    }
    
    @Override
    public void dispose() {
        this.line.close();
    }
}
