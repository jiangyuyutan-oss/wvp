// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public abstract class SteamMatchmakingRulesResponse extends SteamInterface
{
    protected SteamMatchmakingRulesResponse() {
        super(-1L);
        this.callback = createProxy(this);
    }
    
    public abstract void rulesResponded(final String p0, final String p1);
    
    public abstract void rulesFailedToRespond();
    
    public abstract void rulesRefreshComplete();
    
    private static native long createProxy(final SteamMatchmakingRulesResponse p0);
}
