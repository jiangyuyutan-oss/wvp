// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamAuthTicket extends SteamNativeHandle
{
    static final long AuthTicketInvalid = 0L;
    
    SteamAuthTicket(final long handle) {
        super(handle);
    }
    
    public boolean isValid() {
        return this.handle != 0L;
    }
}
