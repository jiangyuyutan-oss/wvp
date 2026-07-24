// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public abstract class SteamNativeIntHandle
{
    int handle;
    
    SteamNativeIntHandle(final int handle) {
        this.handle = handle;
    }
    
    public static <T extends SteamNativeIntHandle> int getNativeHandle(final T handle) {
        return handle.handle;
    }
    
    @Override
    public int hashCode() {
        return Integer.valueOf(this.handle).hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof SteamNativeIntHandle && this.handle == ((SteamNativeIntHandle)other).handle;
    }
    
    @Override
    public String toString() {
        return Integer.toHexString(this.handle);
    }
}
