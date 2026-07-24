// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamGameServerStatsCallback
{
    void onStatsReceived(final SteamResult p0, final SteamID p1);
    
    void onStatsStored(final SteamResult p0, final SteamID p1);
    
    void onStatsUnloaded(final SteamID p0);
}
