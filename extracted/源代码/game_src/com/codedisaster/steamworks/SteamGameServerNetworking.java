// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamGameServerNetworking extends SteamNetworking
{
    public SteamGameServerNetworking(final SteamNetworkingCallback callback) {
        super(SteamGameServerAPINative.getSteamGameServerNetworkingPointer(), SteamGameServerNetworkingNative.createCallback(new SteamNetworkingCallbackAdapter(callback)));
    }
}
