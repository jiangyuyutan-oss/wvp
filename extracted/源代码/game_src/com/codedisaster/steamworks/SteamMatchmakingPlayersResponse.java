// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public abstract class SteamMatchmakingPlayersResponse extends SteamInterface
{
    protected SteamMatchmakingPlayersResponse() {
        super(-1L);
        this.callback = createProxy(this);
    }
    
    public abstract void addPlayerToList(final String p0, final int p1, final float p2);
    
    public abstract void playersFailedToRespond();
    
    public abstract void playersRefreshComplete();
    
    private static native long createProxy(final SteamMatchmakingPlayersResponse p0);
}
