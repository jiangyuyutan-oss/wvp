// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

public class SteamGameServer extends SteamInterface
{
    public SteamGameServer(final SteamGameServerCallback callback) {
        super(SteamGameServerAPINative.getSteamGameServerPointer(), SteamGameServerNative.createCallback(new SteamGameServerCallbackAdapter(callback)));
    }
    
    public void setProduct(final String product) {
        SteamGameServerNative.setProduct(this.pointer, product);
    }
    
    public void setGameDescription(final String gameDescription) {
        SteamGameServerNative.setGameDescription(this.pointer, gameDescription);
    }
    
    public void setModDir(final String modDir) {
        SteamGameServerNative.setModDir(this.pointer, modDir);
    }
    
    public void setDedicatedServer(final boolean dedicated) {
        SteamGameServerNative.setDedicatedServer(this.pointer, dedicated);
    }
    
    public void logOn(final String token) {
        SteamGameServerNative.logOn(this.pointer, token);
    }
    
    public void logOnAnonymous() {
        SteamGameServerNative.logOnAnonymous(this.pointer);
    }
    
    public void logOff() {
        SteamGameServerNative.logOff(this.pointer);
    }
    
    public boolean isLoggedOn() {
        return SteamGameServerNative.isLoggedOn(this.pointer);
    }
    
    public boolean isSecure() {
        return SteamGameServerNative.isSecure(this.pointer);
    }
    
    public SteamID getSteamID() {
        return new SteamID(SteamGameServerNative.getSteamID(this.pointer));
    }
    
    public boolean wasRestartRequested() {
        return SteamGameServerNative.wasRestartRequested(this.pointer);
    }
    
    public void setMaxPlayerCount(final int playersMax) {
        SteamGameServerNative.setMaxPlayerCount(this.pointer, playersMax);
    }
    
    public void setBotPlayerCount(final int botplayers) {
        SteamGameServerNative.setBotPlayerCount(this.pointer, botplayers);
    }
    
    public void setServerName(final String serverName) {
        SteamGameServerNative.setServerName(this.pointer, serverName);
    }
    
    public void setMapName(final String mapName) {
        SteamGameServerNative.setMapName(this.pointer, mapName);
    }
    
    public void setPasswordProtected(final boolean passwordProtected) {
        SteamGameServerNative.setPasswordProtected(this.pointer, passwordProtected);
    }
    
    public void setSpectatorPort(final short spectatorPort) {
        SteamGameServerNative.setSpectatorPort(this.pointer, spectatorPort);
    }
    
    public void setSpectatorServerName(final String spectatorServerName) {
        SteamGameServerNative.setSpectatorServerName(this.pointer, spectatorServerName);
    }
    
    public void clearAllKeyValues() {
        SteamGameServerNative.clearAllKeyValues(this.pointer);
    }
    
    public void setKeyValue(final String key, final String value) {
        SteamGameServerNative.setKeyValue(this.pointer, key, value);
    }
    
    public void setGameTags(final String gameTags) {
        SteamGameServerNative.setGameTags(this.pointer, gameTags);
    }
    
    public void setGameData(final String gameData) {
        SteamGameServerNative.setGameData(this.pointer, gameData);
    }
    
    public void setRegion(final String region) {
        SteamGameServerNative.setRegion(this.pointer, region);
    }
    
    public boolean sendUserConnectAndAuthenticate(final int clientIP, final ByteBuffer authBlob, final SteamID steamIDUser) {
        final long[] ids = { 0L };
        if (SteamGameServerNative.sendUserConnectAndAuthenticate(this.pointer, clientIP, authBlob, authBlob.position(), authBlob.remaining(), ids)) {
            steamIDUser.handle = ids[0];
            return true;
        }
        return false;
    }
    
    public SteamID createUnauthenticatedUserConnection() {
        return new SteamID(SteamGameServerNative.createUnauthenticatedUserConnection(this.pointer));
    }
    
    public void sendUserDisconnect(final SteamID steamIDUser) {
        SteamGameServerNative.sendUserDisconnect(this.pointer, steamIDUser.handle);
    }
    
    public boolean updateUserData(final SteamID steamIDUser, final String playerName, final int score) {
        return SteamGameServerNative.updateUserData(this.pointer, steamIDUser.handle, playerName, score);
    }
    
    public SteamAuthTicket getAuthSessionTicket(final ByteBuffer authTicket, final int[] sizeInBytes) throws SteamException {
        if (!authTicket.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        final int ticket = SteamGameServerNative.getAuthSessionTicket(this.pointer, authTicket, authTicket.position(), authTicket.remaining(), sizeInBytes);
        if (ticket != 0L) {
            authTicket.limit(authTicket.position() + sizeInBytes[0]);
        }
        return new SteamAuthTicket(ticket);
    }
    
    public SteamAuth.BeginAuthSessionResult beginAuthSession(final ByteBuffer authTicket, final SteamID steamID) throws SteamException {
        if (!authTicket.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        final int result = SteamGameServerNative.beginAuthSession(this.pointer, authTicket, authTicket.position(), authTicket.remaining(), steamID.handle);
        return SteamAuth.BeginAuthSessionResult.byOrdinal(result);
    }
    
    public void endAuthSession(final SteamID steamID) {
        SteamGameServerNative.endAuthSession(this.pointer, steamID.handle);
    }
    
    public void cancelAuthTicket(final SteamAuthTicket authTicket) {
        SteamGameServerNative.cancelAuthTicket(this.pointer, (int)authTicket.handle);
    }
    
    public SteamAuth.UserHasLicenseForAppResult userHasLicenseForApp(final SteamID steamID, final int appID) {
        return SteamAuth.UserHasLicenseForAppResult.byOrdinal(SteamGameServerNative.userHasLicenseForApp(this.pointer, steamID.handle, appID));
    }
    
    public boolean requestUserGroupStatus(final SteamID steamIDUser, final SteamID steamIDGroup) {
        return SteamGameServerNative.requestUserGroupStatus(this.pointer, steamIDUser.handle, steamIDGroup.handle);
    }
    
    public int getPublicIP() {
        return SteamGameServerNative.getPublicIP(this.pointer);
    }
    
    public boolean handleIncomingPacket(final ByteBuffer data, final int srcIP, final short srcPort) {
        return SteamGameServerNative.handleIncomingPacket(this.pointer, data, data.position(), data.remaining(), srcIP, srcPort);
    }
    
    public int getNextOutgoingPacket(final ByteBuffer out, final int[] netAdr, final short[] port) {
        return SteamGameServerNative.getNextOutgoingPacket(this.pointer, out, out.position(), out.remaining(), netAdr, port);
    }
    
    public void enableHeartbeats(final boolean active) {
        SteamGameServerNative.enableHeartbeats(this.pointer, active);
    }
    
    public void setHeartbeatInterval(final int heartbeatInterval) {
        SteamGameServerNative.setHeartbeatInterval(this.pointer, heartbeatInterval);
    }
    
    public void forceHeartbeat() {
        SteamGameServerNative.forceHeartbeat(this.pointer);
    }
    
    public SteamAPICall associateWithClan(final SteamID steamIDClan) {
        return new SteamAPICall(SteamGameServerNative.associateWithClan(this.pointer, steamIDClan.handle));
    }
    
    public SteamAPICall computeNewPlayerCompatibility(final SteamID steamIDNewPlayer) {
        return new SteamAPICall(SteamGameServerNative.computeNewPlayerCompatibility(this.pointer, steamIDNewPlayer.handle));
    }
    
    public enum DenyReason
    {
        Invalid, 
        InvalidVersion, 
        Generic, 
        NotLoggedOn, 
        NoLicense, 
        Cheater, 
        LoggedInElseWhere, 
        UnknownText, 
        IncompatibleAnticheat, 
        MemoryCorruption, 
        IncompatibleSoftware, 
        SteamConnectionLost, 
        SteamConnectionError, 
        SteamResponseTimedOut, 
        SteamValidationStalled, 
        SteamOwnerLeftGuestUser;
        
        private static final DenyReason[] values;
        
        static DenyReason byOrdinal(final int denyReason) {
            return DenyReason.values[denyReason];
        }
        
        static {
            values = values();
        }
    }
}
