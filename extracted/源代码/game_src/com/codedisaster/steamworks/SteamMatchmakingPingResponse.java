// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public abstract class SteamMatchmakingPingResponse extends SteamInterface
{
    protected SteamMatchmakingPingResponse() {
        super(-1L);
        this.callback = createProxy(this);
    }
    
    public abstract void serverResponded(final SteamMatchmakingGameServerItem p0);
    
    public abstract void serverFailedToRespond();
    
    private static native long createProxy(final SteamMatchmakingPingResponse p0);
}
