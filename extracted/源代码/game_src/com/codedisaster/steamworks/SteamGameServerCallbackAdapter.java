// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamGameServerCallbackAdapter extends SteamCallbackAdapter<SteamGameServerCallback>
{
    SteamGameServerCallbackAdapter(final SteamGameServerCallback callback) {
        super(callback);
    }
    
    void onValidateAuthTicketResponse(final long steamID, final int authSessionResponse, final long ownerSteamID) {
        ((SteamGameServerCallback)this.callback).onValidateAuthTicketResponse(new SteamID(steamID), SteamAuth.AuthSessionResponse.byOrdinal(authSessionResponse), new SteamID(ownerSteamID));
    }
    
    void onSteamServersConnected() {
        ((SteamGameServerCallback)this.callback).onSteamServersConnected();
    }
    
    void onSteamServerConnectFailure(final int result, final boolean stillRetrying) {
        ((SteamGameServerCallback)this.callback).onSteamServerConnectFailure(SteamResult.byValue(result), stillRetrying);
    }
    
    void onSteamServersDisconnected(final int result) {
        ((SteamGameServerCallback)this.callback).onSteamServersDisconnected(SteamResult.byValue(result));
    }
    
    void onClientApprove(final long steamID, final long ownerSteamID) {
        ((SteamGameServerCallback)this.callback).onClientApprove(new SteamID(steamID), new SteamID(ownerSteamID));
    }
    
    void onClientDeny(final long steamID, final int denyReason, final String optionalText) {
        ((SteamGameServerCallback)this.callback).onClientDeny(new SteamID(steamID), SteamGameServer.DenyReason.byOrdinal(denyReason), optionalText);
    }
    
    void onClientKick(final long steamID, final int denyReason) {
        ((SteamGameServerCallback)this.callback).onClientKick(new SteamID(steamID), SteamGameServer.DenyReason.byOrdinal(denyReason));
    }
    
    void onClientGroupStatus(final long steamID, final long steamIDGroup, final boolean isMember, final boolean isOfficer) {
        ((SteamGameServerCallback)this.callback).onClientGroupStatus(new SteamID(steamID), new SteamID(steamIDGroup), isMember, isOfficer);
    }
    
    void onAssociateWithClanResult(final int result) {
        ((SteamGameServerCallback)this.callback).onAssociateWithClanResult(SteamResult.byValue(result));
    }
    
    void onComputeNewPlayerCompatibilityResult(final int result, final int playersThatDontLikeCandidate, final int playersThatCandidateDoesntLike, final int clanPlayersThatDontLikeCandidate, final long steamIDCandidate) {
        ((SteamGameServerCallback)this.callback).onComputeNewPlayerCompatibilityResult(SteamResult.byValue(result), playersThatDontLikeCandidate, playersThatCandidateDoesntLike, clanPlayersThatDontLikeCandidate, new SteamID(steamIDCandidate));
    }
}
