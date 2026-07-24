// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamMatchmakingServers extends SteamInterface
{
    public SteamMatchmakingServers() {
        super(SteamAPI.getSteamMatchmakingServersPointer());
    }
    
    public SteamServerListRequest requestInternetServerList(final int appID, final SteamMatchmakingKeyValuePair[] filters, final SteamMatchmakingServerListResponse requestServersResponse) {
        return new SteamServerListRequest(requestInternetServerList(this.pointer, appID, filters, filters.length, requestServersResponse.callback));
    }
    
    public SteamServerListRequest requestLANServerList(final int appID, final SteamMatchmakingServerListResponse requestServersResponse) {
        return new SteamServerListRequest(requestLANServerList(this.pointer, appID, requestServersResponse.callback));
    }
    
    public SteamServerListRequest requestFriendsServerList(final int appID, final SteamMatchmakingKeyValuePair[] filters, final SteamMatchmakingServerListResponse requestServersResponse) {
        return new SteamServerListRequest(requestFriendsServerList(this.pointer, appID, filters, filters.length, requestServersResponse.callback));
    }
    
    public SteamServerListRequest requestFavoritesServerList(final int appID, final SteamMatchmakingKeyValuePair[] filters, final SteamMatchmakingServerListResponse requestServersResponse) {
        return new SteamServerListRequest(requestFavoritesServerList(this.pointer, appID, filters, filters.length, requestServersResponse.callback));
    }
    
    public SteamServerListRequest requestHistoryServerList(final int appID, final SteamMatchmakingKeyValuePair[] filters, final SteamMatchmakingServerListResponse requestServersResponse) {
        return new SteamServerListRequest(requestHistoryServerList(this.pointer, appID, filters, filters.length, requestServersResponse.callback));
    }
    
    public SteamServerListRequest requestSpectatorServerList(final int appID, final SteamMatchmakingKeyValuePair[] filters, final SteamMatchmakingServerListResponse requestServersResponse) {
        return new SteamServerListRequest(requestSpectatorServerList(this.pointer, appID, filters, filters.length, requestServersResponse.callback));
    }
    
    public void releaseRequest(final SteamServerListRequest request) {
        releaseRequest(this.pointer, request.handle);
    }
    
    public boolean getServerDetails(final SteamServerListRequest request, final int server, final SteamMatchmakingGameServerItem details) {
        return getServerDetails(this.pointer, request.handle, server, details);
    }
    
    public void cancelQuery(final SteamServerListRequest request) {
        cancelQuery(this.pointer, request.handle);
    }
    
    public void refreshQuery(final SteamServerListRequest request) {
        refreshQuery(this.pointer, request.handle);
    }
    
    public boolean isRefreshing(final SteamServerListRequest request) {
        return isRefreshing(this.pointer, request.handle);
    }
    
    public int getServerCount(final SteamServerListRequest request) {
        return getServerCount(this.pointer, request.handle);
    }
    
    public void refreshServer(final SteamServerListRequest request, final int server) {
        refreshServer(this.pointer, request.handle, server);
    }
    
    public SteamServerQuery pingServer(final int ip, final short port, final SteamMatchmakingPingResponse requestServersResponse) {
        return new SteamServerQuery(pingServer(this.pointer, ip, port, requestServersResponse.callback));
    }
    
    public SteamServerQuery playerDetails(final int ip, final short port, final SteamMatchmakingPlayersResponse requestServersResponse) {
        return new SteamServerQuery(playerDetails(this.pointer, ip, port, requestServersResponse.callback));
    }
    
    public SteamServerQuery serverRules(final int ip, final short port, final SteamMatchmakingRulesResponse requestServersResponse) {
        return new SteamServerQuery(serverRules(this.pointer, ip, port, requestServersResponse.callback));
    }
    
    public void cancelServerQuery(final SteamServerQuery serverQuery) {
        cancelServerQuery(this.pointer, serverQuery.handle);
    }
    
    private static native long requestInternetServerList(final long p0, final int p1, final SteamMatchmakingKeyValuePair[] p2, final int p3, final long p4);
    
    private static native long requestLANServerList(final long p0, final int p1, final long p2);
    
    private static native long requestFriendsServerList(final long p0, final int p1, final SteamMatchmakingKeyValuePair[] p2, final int p3, final long p4);
    
    private static native long requestFavoritesServerList(final long p0, final int p1, final SteamMatchmakingKeyValuePair[] p2, final int p3, final long p4);
    
    private static native long requestHistoryServerList(final long p0, final int p1, final SteamMatchmakingKeyValuePair[] p2, final int p3, final long p4);
    
    private static native long requestSpectatorServerList(final long p0, final int p1, final SteamMatchmakingKeyValuePair[] p2, final int p3, final long p4);
    
    private static native void releaseRequest(final long p0, final long p1);
    
    private static native boolean getServerDetails(final long p0, final long p1, final int p2, final SteamMatchmakingGameServerItem p3);
    
    private static native void cancelQuery(final long p0, final long p1);
    
    private static native void refreshQuery(final long p0, final long p1);
    
    private static native boolean isRefreshing(final long p0, final long p1);
    
    private static native int getServerCount(final long p0, final long p1);
    
    private static native void refreshServer(final long p0, final long p1, final int p2);
    
    private static native int pingServer(final long p0, final int p1, final short p2, final long p3);
    
    private static native int playerDetails(final long p0, final int p1, final short p2, final long p3);
    
    private static native int serverRules(final long p0, final int p1, final short p2, final long p3);
    
    private static native void cancelServerQuery(final long p0, final int p1);
}
