// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ObjectMap;
import java.util.Iterator;
import java.io.Writer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.PixmapIO;
import java.io.IOException;
import com.badlogic.gdx.files.FileHandle;

public class PixmapPackerIO
{
    public void save(final FileHandle file, final PixmapPacker packer) throws IOException {
        this.save(file, packer, new SaveParameters());
    }
    
    public void save(final FileHandle file, final PixmapPacker packer, final SaveParameters parameters) throws IOException {
        final Writer writer = file.writer(false);
        int index = 0;
        for (final PixmapPacker.Page page : packer.pages) {
            if (page.rects.size > 0) {
                final FileHandle pageFile = file.sibling(file.nameWithoutExtension() + "_" + ++index + parameters.format.getExtension());
                switch (parameters.format) {
                    case CIM: {
                        PixmapIO.writeCIM(pageFile, page.image);
                        break;
                    }
                    case PNG: {
                        PixmapIO.writePNG(pageFile, page.image);
                        break;
                    }
                }
                writer.write("\n");
                writer.write(pageFile.name() + "\n");
                writer.write("size: " + page.image.getWidth() + "," + page.image.getHeight() + "\n");
                writer.write("format: " + packer.pageFormat.name() + "\n");
                writer.write("filter: " + parameters.minFilter.name() + "," + parameters.magFilter.name() + "\n");
                writer.write("repeat: none\n");
                for (final String name : page.rects.keys()) {
                    writer.write(name + "\n");
                    final Rectangle rect = page.rects.get(name);
                    writer.write("rotate: false\n");
                    writer.write("xy: " + (int)rect.x + "," + (int)rect.y + "\n");
                    writer.write("size: " + (int)rect.width + "," + (int)rect.height + "\n");
                    writer.write("orig: " + (int)rect.width + "," + (int)rect.height + "\n");
                    writer.write("offset: 0, 0\n");
                    writer.write("index: -1\n");
                }
            }
        }
        writer.close();
    }
    
    public enum ImageFormat
    {
        CIM(".cim"), 
        PNG(".png");
        
        private final String extension;
        
        public String getExtension() {
            return this.extension;
        }
        
        private ImageFormat(final String extension) {
            this.extension = extension;
        }
    }
    
    public static class SaveParameters
    {
        public ImageFormat format;
        public Texture.TextureFilter minFilter;
        public Texture.TextureFilter magFilter;
        
        public SaveParameters() {
            this.format = ImageFormat.PNG;
            this.minFilter = Texture.TextureFilter.Nearest;
            this.magFilter = Texture.TextureFilter.Nearest;
        }
    }
}
