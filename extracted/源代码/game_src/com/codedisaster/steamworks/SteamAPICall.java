// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamAPICall extends SteamNativeHandle
{
    SteamAPICall(final long handle) {
        super(handle);
    }
    
    public boolean isValid() {
        return this.handle != 0L;
    }
}
