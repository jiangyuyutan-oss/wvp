// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamServerQuery extends SteamNativeIntHandle
{
    public static final SteamServerQuery INVALID;
    
    SteamServerQuery(final int handle) {
        super(handle);
    }
    
    static {
        INVALID = new SteamServerQuery(-1);
    }
}
