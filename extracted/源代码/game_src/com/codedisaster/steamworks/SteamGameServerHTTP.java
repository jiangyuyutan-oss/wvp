// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamGameServerHTTP extends SteamHTTP
{
    public SteamGameServerHTTP(final SteamHTTPCallback callback) {
        super(SteamGameServerAPINative.getSteamGameServerHTTPPointer(), SteamGameServerHTTPNative.createCallback(new SteamHTTPCallbackAdapter(callback)));
    }
}
