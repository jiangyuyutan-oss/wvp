// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

public class SteamNetworking extends SteamInterface
{
    private final int[] tmpIntResult;
    private final long[] tmpLongResult;
    
    public SteamNetworking(final SteamNetworkingCallback callback) {
        this(SteamAPI.getSteamNetworkingPointer(), createCallback(new SteamNetworkingCallbackAdapter(callback)));
    }
    
    SteamNetworking(final long pointer, final long callback) {
        super(pointer, callback);
        this.tmpIntResult = new int[1];
        this.tmpLongResult = new long[1];
    }
    
    public boolean sendP2PPacket(final SteamID steamIDRemote, final ByteBuffer data, final P2PSend sendType, final int channel) throws SteamException {
        if (!data.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        return sendP2PPacket(this.pointer, steamIDRemote.handle, data, data.position(), data.remaining(), sendType.ordinal(), channel);
    }
    
    public int isP2PPacketAvailable(final int channel) {
        if (isP2PPacketAvailable(this.pointer, this.tmpIntResult, channel)) {
            return this.tmpIntResult[0];
        }
        return 0;
    }
    
    public int readP2PPacket(final SteamID steamIDRemote, final ByteBuffer dest, final int channel) throws SteamException {
        if (!dest.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        if (readP2PPacket(this.pointer, dest, dest.position(), dest.remaining(), this.tmpIntResult, this.tmpLongResult, channel)) {
            steamIDRemote.handle = this.tmpLongResult[0];
            return this.tmpIntResult[0];
        }
        return 0;
    }
    
    public boolean acceptP2PSessionWithUser(final SteamID steamIDRemote) {
        return acceptP2PSessionWithUser(this.pointer, steamIDRemote.handle);
    }
    
    public boolean closeP2PSessionWithUser(final SteamID steamIDRemote) {
        return closeP2PSessionWithUser(this.pointer, steamIDRemote.handle);
    }
    
    public boolean closeP2PChannelWithUser(final SteamID steamIDRemote, final int channel) {
        return closeP2PChannelWithUser(this.pointer, steamIDRemote.handle, channel);
    }
    
    public boolean getP2PSessionState(final SteamID steamIDRemote, final P2PSessionState connectionState) {
        return getP2PSessionState(this.pointer, steamIDRemote.handle, connectionState);
    }
    
    public boolean allowP2PPacketRelay(final boolean allow) {
        return allowP2PPacketRelay(this.pointer, allow);
    }
    
    private static native long createCallback(final SteamNetworkingCallbackAdapter p0);
    
    private static native boolean sendP2PPacket(final long p0, final long p1, final ByteBuffer p2, final int p3, final int p4, final int p5, final int p6);
    
    private static native boolean isP2PPacketAvailable(final long p0, final int[] p1, final int p2);
    
    private static native boolean readP2PPacket(final long p0, final ByteBuffer p1, final int p2, final int p3, final int[] p4, final long[] p5, final int p6);
    
    private static native boolean acceptP2PSessionWithUser(final long p0, final long p1);
    
    private static native boolean closeP2PSessionWithUser(final long p0, final long p1);
    
    private static native boolean closeP2PChannelWithUser(final long p0, final long p1, final int p2);
    
    private static native boolean getP2PSessionState(final long p0, final long p1, final P2PSessionState p2);
    
    private static native boolean allowP2PPacketRelay(final long p0, final boolean p1);
    
    public enum P2PSend
    {
        Unreliable, 
        UnreliableNoDelay, 
        Reliable, 
        ReliableWithBuffering;
    }
    
    public enum P2PSessionError
    {
        None, 
        NotRunningApp, 
        NoRightsToApp, 
        DestinationNotLoggedIn, 
        Timeout;
        
        private static final P2PSessionError[] values;
        
        public static P2PSessionError byOrdinal(final int sessionError) {
            return P2PSessionError.values[sessionError];
        }
        
        static {
            values = values();
        }
    }
    
    public static class P2PSessionState
    {
        byte connectionActive;
        byte connecting;
        byte sessionError;
        byte usingRelay;
        int bytesQueuedForSend;
        int packetsQueuedForSend;
        int remoteIP;
        short remotePort;
        
        public boolean isConnectionActive() {
            return this.connectionActive != 0;
        }
        
        public boolean isConnecting() {
            return this.connecting != 0;
        }
        
        public P2PSessionError getLastSessionError() {
            return P2PSessionError.byOrdinal(this.sessionError);
        }
        
        public boolean isUsingRelay() {
            return this.usingRelay != 0;
        }
        
        public int getBytesQueuedForSend() {
            return this.bytesQueuedForSend;
        }
        
        public int getPacketsQueuedForSend() {
            return this.packetsQueuedForSend;
        }
        
        public int getRemoteIP() {
            return this.remoteIP;
        }
        
        public short getRemotePort() {
            return this.remotePort;
        }
    }
}
