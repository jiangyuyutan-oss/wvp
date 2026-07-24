// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.badlogic.gdx.utils;

public class GdxNativesLoader
{
    public static boolean disableNativesLoading;
    private static boolean nativesLoaded;
    
    public static synchronized void load() {
        if (GdxNativesLoader.nativesLoaded) {
            return;
        }
        GdxNativesLoader.nativesLoaded = true;
        if (GdxNativesLoader.disableNativesLoading) {
            return;
        }
        new SharedLibraryLoader().load("gdx");
    }
    
    static {
        GdxNativesLoader.disableNativesLoading = false;
    }
}
