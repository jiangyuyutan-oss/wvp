// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamScreenshotsCallback
{
    void onScreenshotReady(final SteamScreenshotHandle p0, final SteamResult p1);
    
    void onScreenshotRequested();
}
