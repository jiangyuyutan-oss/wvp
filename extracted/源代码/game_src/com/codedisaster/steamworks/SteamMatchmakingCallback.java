// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamMatchmakingCallback
{
    void onFavoritesListChanged(final int p0, final int p1, final int p2, final int p3, final int p4, final boolean p5, final int p6);
    
    void onLobbyInvite(final SteamID p0, final SteamID p1, final long p2);
    
    void onLobbyEnter(final SteamID p0, final int p1, final boolean p2, final SteamMatchmaking.ChatRoomEnterResponse p3);
    
    void onLobbyDataUpdate(final SteamID p0, final SteamID p1, final boolean p2);
    
    void onLobbyChatUpdate(final SteamID p0, final SteamID p1, final SteamID p2, final SteamMatchmaking.ChatMemberStateChange p3);
    
    void onLobbyChatMessage(final SteamID p0, final SteamID p1, final SteamMatchmaking.ChatEntryType p2, final int p3);
    
    void onLobbyGameCreated(final SteamID p0, final SteamID p1, final int p2, final short p3);
    
    void onLobbyMatchList(final int p0);
    
    void onLobbyKicked(final SteamID p0, final SteamID p1, final boolean p2);
    
    void onLobbyCreated(final SteamResult p0, final SteamID p1);
    
    void onFavoritesListAccountsUpdated(final SteamResult p0);
}
