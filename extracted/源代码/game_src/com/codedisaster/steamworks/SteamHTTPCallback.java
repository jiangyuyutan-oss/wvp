// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamHTTPCallback
{
    void onHTTPRequestCompleted(final SteamHTTPRequestHandle p0, final long p1, final boolean p2, final SteamHTTP.HTTPStatusCode p3, final int p4);
    
    void onHTTPRequestHeadersReceived(final SteamHTTPRequestHandle p0, final long p1);
    
    void onHTTPRequestDataReceived(final SteamHTTPRequestHandle p0, final long p1, final int p2, final int p3);
}
