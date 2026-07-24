// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamHTTPCallbackAdapter extends SteamCallbackAdapter<SteamHTTPCallback>
{
    SteamHTTPCallbackAdapter(final SteamHTTPCallback callback) {
        super(callback);
    }
    
    void onHTTPRequestCompleted(final long request, final long contextValue, final boolean requestSuccessful, final int statusCode, final int bodySize) {
        ((SteamHTTPCallback)this.callback).onHTTPRequestCompleted(new SteamHTTPRequestHandle(request), contextValue, requestSuccessful, SteamHTTP.HTTPStatusCode.byValue(statusCode), bodySize);
    }
    
    void onHTTPRequestHeadersReceived(final long request, final long contextValue) {
        ((SteamHTTPCallback)this.callback).onHTTPRequestHeadersReceived(new SteamHTTPRequestHandle(request), contextValue);
    }
    
    void onHTTPRequestDataReceived(final long request, final long contextValue, final int offset, final int bytesReceived) {
        ((SteamHTTPCallback)this.callback).onHTTPRequestDataReceived(new SteamHTTPRequestHandle(request), contextValue, offset, bytesReceived);
    }
}
