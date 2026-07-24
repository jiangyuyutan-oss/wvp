// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.backends.lwjgl;

import java.io.File;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.Files;

public final class LwjglFiles implements Files
{
    public static final String externalPath;
    public static final String localPath;
    
    @Override
    public FileHandle getFileHandle(final String fileName, final FileType type) {
        return new LwjglFileHandle(fileName, type);
    }
    
    @Override
    public FileHandle classpath(final String path) {
        return new LwjglFileHandle(path, FileType.Classpath);
    }
    
    @Override
    public FileHandle internal(final String path) {
        return new LwjglFileHandle(path, FileType.Internal);
    }
    
    @Override
    public FileHandle external(final String path) {
        return new LwjglFileHandle(path, FileType.External);
    }
    
    @Override
    public FileHandle absolute(final String path) {
        return new LwjglFileHandle(path, FileType.Absolute);
    }
    
    @Override
    public FileHandle local(final String path) {
        return new LwjglFileHandle(path, FileType.Local);
    }
    
    @Override
    public String getExternalStoragePath() {
        return LwjglFiles.externalPath;
    }
    
    @Override
    public boolean isExternalStorageAvailable() {
        return true;
    }
    
    @Override
    public String getLocalStoragePath() {
        return LwjglFiles.localPath;
    }
    
    @Override
    public boolean isLocalStorageAvailable() {
        return true;
    }
    
    static {
        externalPath = System.getProperty("user.home") + File.separator;
        localPath = new File("").getAbsolutePath() + File.separator;
    }
}
