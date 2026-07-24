// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

class SteamGameServerNative
{
    static native long createCallback(final Object p0);
    
    static native void setProduct(final long p0, final String p1);
    
    static native void setGameDescription(final long p0, final String p1);
    
    static native void setModDir(final long p0, final String p1);
    
    static native void setDedicatedServer(final long p0, final boolean p1);
    
    static native void logOn(final long p0, final String p1);
    
    static native void logOnAnonymous(final long p0);
    
    static native void logOff(final long p0);
    
    static native boolean isLoggedOn(final long p0);
    
    static native boolean isSecure(final long p0);
    
    static native long getSteamID(final long p0);
    
    static native boolean wasRestartRequested(final long p0);
    
    static native void setMaxPlayerCount(final long p0, final int p1);
    
    static native void setBotPlayerCount(final long p0, final int p1);
    
    static native void setServerName(final long p0, final String p1);
    
    static native void setMapName(final long p0, final String p1);
    
    static native void setPasswordProtected(final long p0, final boolean p1);
    
    static native void setSpectatorPort(final long p0, final short p1);
    
    static native void setSpectatorServerName(final long p0, final String p1);
    
    static native void clearAllKeyValues(final long p0);
    
    static native void setKeyValue(final long p0, final String p1, final String p2);
    
    static native void setGameTags(final long p0, final String p1);
    
    static native void setGameData(final long p0, final String p1);
    
    static native void setRegion(final long p0, final String p1);
    
    static native boolean sendUserConnectAndAuthenticate(final long p0, final int p1, final ByteBuffer p2, final int p3, final int p4, final long[] p5);
    
    static native long createUnauthenticatedUserConnection(final long p0);
    
    static native void sendUserDisconnect(final long p0, final long p1);
    
    static native boolean updateUserData(final long p0, final long p1, final String p2, final int p3);
    
    static native int getAuthSessionTicket(final long p0, final ByteBuffer p1, final int p2, final int p3, final int[] p4);
    
    static native int beginAuthSession(final long p0, final ByteBuffer p1, final int p2, final int p3, final long p4);
    
    static native void endAuthSession(final long p0, final long p1);
    
    static native void cancelAuthTicket(final long p0, final int p1);
    
    static native int userHasLicenseForApp(final long p0, final long p1, final int p2);
    
    static native boolean requestUserGroupStatus(final long p0, final long p1, final long p2);
    
    static native int getPublicIP(final long p0);
    
    static native boolean handleIncomingPacket(final long p0, final ByteBuffer p1, final int p2, final int p3, final int p4, final short p5);
    
    static native int getNextOutgoingPacket(final long p0, final ByteBuffer p1, final int p2, final int p3, final int[] p4, final short[] p5);
    
    static native void enableHeartbeats(final long p0, final boolean p1);
    
    static native void setHeartbeatInterval(final long p0, final int p1);
    
    static native void forceHeartbeat(final long p0);
    
    static native long associateWithClan(final long p0, final long p1);
    
    static native long computeNewPlayerCompatibility(final long p0, final long p1);
}
