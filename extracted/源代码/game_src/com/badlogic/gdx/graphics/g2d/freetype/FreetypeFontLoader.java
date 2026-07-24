// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.graphics.g2d.freetype;

import com.badlogic.gdx.assets.AssetLoaderParameters;
import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader;

public class FreetypeFontLoader extends AsynchronousAssetLoader<BitmapFont, FreeTypeFontLoaderParameter>
{
    public FreetypeFontLoader(final FileHandleResolver resolver) {
        super(resolver);
    }
    
    @Override
    public void loadAsync(final AssetManager manager, final String fileName, final FileHandle file, final FreeTypeFontLoaderParameter parameter) {
        if (parameter == null) {
            throw new RuntimeException("FreetypeFontParameter must be set in AssetManager#load to point at a TTF file!");
        }
    }
    
    @Override
    public BitmapFont loadSync(final AssetManager manager, final String fileName, final FileHandle file, final FreeTypeFontLoaderParameter parameter) {
        if (parameter == null) {
            throw new RuntimeException("FreetypeFontParameter must be set in AssetManager#load to point at a TTF file!");
        }
        final FreeTypeFontGenerator generator = manager.get(parameter.fontFileName + ".gen", FreeTypeFontGenerator.class);
        final BitmapFont font = generator.generateFont(parameter.fontParameters);
        return font;
    }
    
    @Override
    public Array<AssetDescriptor> getDependencies(final String fileName, final FileHandle file, final FreeTypeFontLoaderParameter parameter) {
        final Array<AssetDescriptor> deps = new Array<AssetDescriptor>();
        deps.add(new AssetDescriptor(parameter.fontFileName + ".gen", FreeTypeFontGenerator.class));
        return deps;
    }
    
    public static class FreeTypeFontLoaderParameter extends AssetLoaderParameters<BitmapFont>
    {
        public String fontFileName;
        public FreeTypeFontGenerator.FreeTypeFontParameter fontParameters;
        
        public FreeTypeFontLoaderParameter() {
            this.fontParameters = new FreeTypeFontGenerator.FreeTypeFontParameter();
        }
    }
}
