// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamUGCUpdateHandle extends SteamNativeHandle
{
    SteamUGCUpdateHandle(final long handle) {
        super(handle);
    }
    
    public boolean isValid() {
        return this.handle != -1L;
    }
}
