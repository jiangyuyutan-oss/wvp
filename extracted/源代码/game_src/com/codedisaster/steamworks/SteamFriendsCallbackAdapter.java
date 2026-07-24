// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamFriendsCallbackAdapter extends SteamCallbackAdapter<SteamFriendsCallback>
{
    private static final SteamFriends.PersonaChange[] personaChangeValues;
    
    SteamFriendsCallbackAdapter(final SteamFriendsCallback callback) {
        super(callback);
    }
    
    void onSetPersonaNameResponse(final boolean success, final boolean localSuccess, final int result) {
        ((SteamFriendsCallback)this.callback).onSetPersonaNameResponse(success, localSuccess, SteamResult.byValue(result));
    }
    
    void onPersonaStateChange(final long steamID, final int changeFlags) {
        final SteamID id = new SteamID(steamID);
        for (final SteamFriends.PersonaChange value : SteamFriendsCallbackAdapter.personaChangeValues) {
            if (SteamFriends.PersonaChange.isSet(value, changeFlags)) {
                ((SteamFriendsCallback)this.callback).onPersonaStateChange(id, value);
            }
        }
    }
    
    void onGameOverlayActivated(final boolean active) {
        ((SteamFriendsCallback)this.callback).onGameOverlayActivated(active);
    }
    
    void onGameLobbyJoinRequested(final long steamIDLobby, final long steamIDFriend) {
        ((SteamFriendsCallback)this.callback).onGameLobbyJoinRequested(new SteamID(steamIDLobby), new SteamID(steamIDFriend));
    }
    
    void onAvatarImageLoaded(final long steamID, final int image, final int width, final int height) {
        ((SteamFriendsCallback)this.callback).onAvatarImageLoaded(new SteamID(steamID), image, width, height);
    }
    
    void onFriendRichPresenceUpdate(final long steamIDFriend, final int appID) {
        ((SteamFriendsCallback)this.callback).onFriendRichPresenceUpdate(new SteamID(steamIDFriend), appID);
    }
    
    void onGameRichPresenceJoinRequested(final long steamIDFriend, final String connect) {
        ((SteamFriendsCallback)this.callback).onGameRichPresenceJoinRequested(new SteamID(steamIDFriend), connect);
    }
    
    void onGameServerChangeRequested(final String server, final String password) {
        ((SteamFriendsCallback)this.callback).onGameServerChangeRequested(server, password);
    }
    
    static {
        personaChangeValues = SteamFriends.PersonaChange.values();
    }
}
