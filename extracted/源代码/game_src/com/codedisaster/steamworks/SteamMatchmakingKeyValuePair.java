// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamMatchmakingKeyValuePair
{
    private String key;
    private String value;
    
    public SteamMatchmakingKeyValuePair() {
    }
    
    public SteamMatchmakingKeyValuePair(final String key, final String value) {
        this.key = key;
        this.value = value;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public String getValue() {
        return this.value;
    }
}
