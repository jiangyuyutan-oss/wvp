// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamGameServerStatsCallbackAdapter extends SteamCallbackAdapter<SteamGameServerStatsCallback>
{
    SteamGameServerStatsCallbackAdapter(final SteamGameServerStatsCallback callback) {
        super(callback);
    }
    
    void onStatsReceived(final int result, final long steamIDUser) {
        ((SteamGameServerStatsCallback)this.callback).onStatsReceived(SteamResult.byValue(result), new SteamID(steamIDUser));
    }
    
    void onStatsStored(final int result, final long steamIDUser) {
        ((SteamGameServerStatsCallback)this.callback).onStatsStored(SteamResult.byValue(result), new SteamID(steamIDUser));
    }
    
    void onStatsUnloaded(final long steamIDUser) {
        ((SteamGameServerStatsCallback)this.callback).onStatsUnloaded(new SteamID(steamIDUser));
    }
}
