// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamNetworkingCallbackAdapter extends SteamCallbackAdapter<SteamNetworkingCallback>
{
    SteamNetworkingCallbackAdapter(final SteamNetworkingCallback callback) {
        super(callback);
    }
    
    void onP2PSessionConnectFail(final long steamIDRemote, final int sessionError) {
        final SteamID id = new SteamID(steamIDRemote);
        ((SteamNetworkingCallback)this.callback).onP2PSessionConnectFail(id, SteamNetworking.P2PSessionError.byOrdinal(sessionError));
    }
    
    void onP2PSessionRequest(final long steamIDRemote) {
        final SteamID id = new SteamID(steamIDRemote);
        ((SteamNetworkingCallback)this.callback).onP2PSessionRequest(id);
    }
}
