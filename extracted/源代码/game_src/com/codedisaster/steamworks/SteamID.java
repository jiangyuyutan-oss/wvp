// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamID extends SteamNativeHandle
{
    private static final long InvalidSteamID;
    
    public SteamID() {
        super(SteamID.InvalidSteamID);
    }
    
    public SteamID(final SteamID steamID) {
        super(steamID.handle);
    }
    
    SteamID(final long id) {
        super(id);
    }
    
    public boolean isValid() {
        return isValid(this.handle);
    }
    
    public int getAccountID() {
        return (int)(this.handle % 4294967296L);
    }
    
    public static SteamID createFromNativeHandle(final long id) {
        return new SteamID(id);
    }
    
    private static native boolean isValid(final long p0);
    
    private static native long getInvalidSteamID();
    
    static {
        InvalidSteamID = getInvalidSteamID();
    }
}
