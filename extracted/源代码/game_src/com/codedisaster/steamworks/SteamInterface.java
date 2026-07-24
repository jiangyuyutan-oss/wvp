// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.Buffer;

abstract class SteamInterface
{
    protected final long pointer;
    protected long callback;
    
    SteamInterface(final long pointer) {
        this(pointer, 0L);
    }
    
    SteamInterface(final long pointer, final long callback) {
        if (pointer == 0L) {
            throw new RuntimeException("Steam interface created with null pointer. Always check result of SteamAPI.init(), or with SteamAPI.isSteamRunning()!");
        }
        this.pointer = pointer;
        this.callback = callback;
    }
    
    void setCallback(final long callback) {
        this.callback = callback;
    }
    
    public void dispose() {
        deleteCallback(this.callback);
    }
    
    void checkBuffer(final Buffer buffer) throws SteamException {
        if (!buffer.isDirect()) {
            throw new SteamException("Direct buffer required.");
        }
    }
    
    void checkArray(final byte[] array, final int length) throws SteamException {
        if (array.length < length) {
            throw new SteamException("Array too small, " + array.length + " found but " + length + " expected.");
        }
    }
    
    protected static native void deleteCallback(final long p0);
}
