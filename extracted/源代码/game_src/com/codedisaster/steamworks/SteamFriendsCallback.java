// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamFriendsCallback
{
    void onSetPersonaNameResponse(final boolean p0, final boolean p1, final SteamResult p2);
    
    void onPersonaStateChange(final SteamID p0, final SteamFriends.PersonaChange p1);
    
    void onGameOverlayActivated(final boolean p0);
    
    void onGameLobbyJoinRequested(final SteamID p0, final SteamID p1);
    
    void onAvatarImageLoaded(final SteamID p0, final int p1, final int p2, final int p3);
    
    void onFriendRichPresenceUpdate(final SteamID p0, final int p1);
    
    void onGameRichPresenceJoinRequested(final SteamID p0, final String p1);
    
    void onGameServerChangeRequested(final String p0, final String p1);
}
