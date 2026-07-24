// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamScreenshotHandle extends SteamNativeIntHandle
{
    public static final SteamScreenshotHandle INVALID;
    
    SteamScreenshotHandle(final int handle) {
        super(handle);
    }
    
    static {
        INVALID = new SteamScreenshotHandle(0);
    }
}
