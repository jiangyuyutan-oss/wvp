// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl.audio;

import java.io.ByteArrayOutputStream;
import javazoom.jl.decoder.Header;
import javazoom.jl.decoder.BitstreamException;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.files.FileHandle;
import javazoom.jl.decoder.MP3Decoder;
import javazoom.jl.decoder.OutputBuffer;
import javazoom.jl.decoder.Bitstream;

public class Mp3
{
    public static class Music extends OpenALMusic
    {
        private Bitstream bitstream;
        private OutputBuffer outputBuffer;
        private MP3Decoder decoder;
        
        public Music(final OpenALAudio audio, final FileHandle file) {
            super(audio, file);
            if (audio.noDevice) {
                return;
            }
            this.bitstream = new Bitstream(file.read());
            this.decoder = new MP3Decoder();
            this.bufferOverhead = 4096;
            try {
                final Header header = this.bitstream.readFrame();
                if (header == null) {
                    throw new GdxRuntimeException("Empty MP3");
                }
                final int channels = (header.mode() == 3) ? 1 : 2;
                this.outputBuffer = new OutputBuffer(channels, false);
                this.decoder.setOutputBuffer(this.outputBuffer);
                this.setup(channels, header.getSampleRate());
            }
            catch (BitstreamException e) {
                throw new GdxRuntimeException("error while preloading mp3", e);
            }
        }
        
        @Override
        public int read(final byte[] buffer) {
            try {
                boolean setup = this.bitstream == null;
                if (setup) {
                    this.bitstream = new Bitstream(this.file.read());
                    this.decoder = new MP3Decoder();
                }
                int totalLength = 0;
                int length;
                for (int minRequiredLength = buffer.length - 4608; totalLength <= minRequiredLength; totalLength += length) {
                    final Header header = this.bitstream.readFrame();
                    if (header == null) {
                        break;
                    }
                    if (setup) {
                        final int channels = (header.mode() == 3) ? 1 : 2;
                        this.outputBuffer = new OutputBuffer(channels, false);
                        this.decoder.setOutputBuffer(this.outputBuffer);
                        this.setup(channels, header.getSampleRate());
                        setup = false;
                    }
                    try {
                        this.decoder.decodeFrame(header, this.bitstream);
                    }
                    catch (Exception ex2) {}
                    this.bitstream.closeFrame();
                    length = this.outputBuffer.reset();
                    System.arraycopy(this.outputBuffer.getBuffer(), 0, buffer, totalLength, length);
                }
                return totalLength;
            }
            catch (Throwable ex) {
                this.reset();
                throw new GdxRuntimeException("Error reading audio data.", ex);
            }
        }
        
        @Override
        public void reset() {
            if (this.bitstream == null) {
                return;
            }
            try {
                this.bitstream.close();
            }
            catch (BitstreamException ex) {}
            this.bitstream = null;
        }
    }
    
    public static class Sound extends OpenALSound
    {
        public Sound(final OpenALAudio audio, final FileHandle file) {
            super(audio);
            if (audio.noDevice) {
                return;
            }
            final ByteArrayOutputStream output = new ByteArrayOutputStream(4096);
            final Bitstream bitstream = new Bitstream(file.read());
            final MP3Decoder decoder = new MP3Decoder();
            try {
                OutputBuffer outputBuffer = null;
                int sampleRate = -1;
                int channels = -1;
                while (true) {
                    final Header header = bitstream.readFrame();
                    if (header == null) {
                        break;
                    }
                    if (outputBuffer == null) {
                        channels = ((header.mode() == 3) ? 1 : 2);
                        outputBuffer = new OutputBuffer(channels, false);
                        decoder.setOutputBuffer(outputBuffer);
                        sampleRate = header.getSampleRate();
                    }
                    try {
                        decoder.decodeFrame(header, bitstream);
                    }
                    catch (Exception ex2) {}
                    bitstream.closeFrame();
                    output.write(outputBuffer.getBuffer(), 0, outputBuffer.reset());
                }
                bitstream.close();
                this.setup(output.toByteArray(), channels, sampleRate);
            }
            catch (Throwable ex) {
                throw new GdxRuntimeException("Error reading audio data.", ex);
            }
        }
    }
}
