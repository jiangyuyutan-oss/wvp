// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamException extends Exception
{
    public SteamException() {
    }
    
    public SteamException(final String message) {
        super(message);
    }
    
    public SteamException(final String message, final Throwable throwable) {
        super(message, throwable);
    }
    
    public SteamException(final Throwable throwable) {
        super(throwable);
    }
}
