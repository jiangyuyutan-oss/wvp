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
import com.badlogic.gdx.assets.loaders.SynchronousAssetLoader;

public class FreeTypeFontGeneratorLoader extends SynchronousAssetLoader<FreeTypeFontGenerator, FreeTypeFontGeneratorParameters>
{
    public FreeTypeFontGeneratorLoader(final FileHandleResolver resolver) {
        super(resolver);
    }
    
    @Override
    public FreeTypeFontGenerator load(final AssetManager assetManager, final String fileName, final FileHandle file, final FreeTypeFontGeneratorParameters parameter) {
        FreeTypeFontGenerator generator = null;
        if (file.extension().equals("gen")) {
            generator = new FreeTypeFontGenerator(file.sibling(file.nameWithoutExtension()));
        }
        else {
            generator = new FreeTypeFontGenerator(file);
        }
        return generator;
    }
    
    @Override
    public Array<AssetDescriptor> getDependencies(final String fileName, final FileHandle file, final FreeTypeFontGeneratorParameters parameter) {
        return null;
    }
    
    public static class FreeTypeFontGeneratorParameters extends AssetLoaderParameters<FreeTypeFontGenerator>
    {
    }
}
