// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamGameServerAPINative
{
    static native boolean nativeInit(final int p0, final short p1, final short p2, final short p3, final int p4, final String p5);
    
    static native void nativeShutdown();
    
    static native void runCallbacks();
    
    static native boolean isSecure();
    
    static native long nativeGetSteamID();
    
    static native long getSteamGameServerPointer();
    
    static native long getSteamGameServerNetworkingPointer();
    
    static native long getSteamGameServerStatsPointer();
    
    static native long getSteamGameServerHTTPPointer();
}
