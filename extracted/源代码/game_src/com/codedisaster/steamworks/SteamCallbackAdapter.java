// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

abstract class SteamCallbackAdapter<T>
{
    protected final T callback;
    
    SteamCallbackAdapter(final T callback) {
        this.callback = callback;
    }
}
