// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamGameServerCallback
{
    void onValidateAuthTicketResponse(final SteamID p0, final SteamAuth.AuthSessionResponse p1, final SteamID p2);
    
    void onSteamServersConnected();
    
    void onSteamServerConnectFailure(final SteamResult p0, final boolean p1);
    
    void onSteamServersDisconnected(final SteamResult p0);
    
    void onClientApprove(final SteamID p0, final SteamID p1);
    
    void onClientDeny(final SteamID p0, final SteamGameServer.DenyReason p1, final String p2);
    
    void onClientKick(final SteamID p0, final SteamGameServer.DenyReason p1);
    
    void onClientGroupStatus(final SteamID p0, final SteamID p1, final boolean p2, final boolean p3);
    
    void onAssociateWithClanResult(final SteamResult p0);
    
    void onComputeNewPlayerCompatibilityResult(final SteamResult p0, final int p1, final int p2, final int p3, final SteamID p4);
}
