// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx;

import com.badlogic.gdx.files.FileHandle;

public interface Files
{
    FileHandle getFileHandle(final String p0, final FileType p1);
    
    FileHandle classpath(final String p0);
    
    FileHandle internal(final String p0);
    
    FileHandle external(final String p0);
    
    FileHandle absolute(final String p0);
    
    FileHandle local(final String p0);
    
    String getExternalStoragePath();
    
    boolean isExternalStorageAvailable();
    
    String getLocalStoragePath();
    
    boolean isLocalStorageAvailable();
    
    public enum FileType
    {
        Classpath, 
        Internal, 
        External, 
        Absolute, 
        Local;
    }
}
