// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamScreenshotsCallbackAdapter extends SteamCallbackAdapter<SteamScreenshotsCallback>
{
    SteamScreenshotsCallbackAdapter(final SteamScreenshotsCallback callback) {
        super(callback);
    }
    
    void onScreenshotReady(final int local, final int result) {
        ((SteamScreenshotsCallback)this.callback).onScreenshotReady(new SteamScreenshotHandle(local), SteamResult.byValue(result));
    }
    
    void onScreenshotRequested() {
        ((SteamScreenshotsCallback)this.callback).onScreenshotRequested();
    }
}
