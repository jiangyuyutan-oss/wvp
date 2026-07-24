// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import com.badlogic.gdx.utils.StreamUtils;
import com.badlogic.gdx.files.FileHandle;

public class Ogg
{
    public static class Music extends OpenALMusic
    {
        private OggInputStream input;
        private OggInputStream previousInput;
        
        public Music(final OpenALAudio audio, final FileHandle file) {
            super(audio, file);
            if (audio.noDevice) {
                return;
            }
            this.input = new OggInputStream(file.read());
            this.setup(this.input.getChannels(), this.input.getSampleRate());
        }
        
        @Override
        public int read(final byte[] buffer) {
            if (this.input == null) {
                this.input = new OggInputStream(this.file.read(), this.previousInput);
                this.setup(this.input.getChannels(), this.input.getSampleRate());
                this.previousInput = null;
            }
            return this.input.read(buffer);
        }
        
        @Override
        public void reset() {
            StreamUtils.closeQuietly(this.input);
            this.previousInput = null;
            this.input = null;
        }
        
        @Override
        protected void loop() {
            StreamUtils.closeQuietly(this.input);
            this.previousInput = this.input;
            this.input = null;
        }
    }
    
    public static class Sound extends OpenALSound
    {
        public Sound(final OpenALAudio audio, final FileHandle file) {
            super(audio);
            if (audio.noDevice) {
                return;
            }
            OggInputStream input = null;
            try {
                input = new OggInputStream(file.read());
                final ByteArrayOutputStream output = new ByteArrayOutputStream(4096);
                final byte[] buffer = new byte[2048];
                while (!input.atEnd()) {
                    final int length = input.read(buffer);
                    if (length == -1) {
                        break;
                    }
                    output.write(buffer, 0, length);
                }
                this.setup(output.toByteArray(), input.getChannels(), input.getSampleRate());
            }
            finally {
                StreamUtils.closeQuietly(input);
            }
        }
    }
}
