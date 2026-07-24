// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamRemoteStorageCallback
{
    void onFileShareResult(final SteamUGCHandle p0, final String p1, final SteamResult p2);
    
    void onDownloadUGCResult(final SteamUGCHandle p0, final SteamResult p1);
    
    void onPublishFileResult(final SteamPublishedFileID p0, final boolean p1, final SteamResult p2);
    
    void onUpdatePublishedFileResult(final SteamPublishedFileID p0, final boolean p1, final SteamResult p2);
    
    void onPublishedFileSubscribed(final SteamPublishedFileID p0, final int p1);
    
    void onPublishedFileUnsubscribed(final SteamPublishedFileID p0, final int p1);
    
    void onPublishedFileDeleted(final SteamPublishedFileID p0, final int p1);
    
    void onFileWriteAsyncComplete(final SteamResult p0);
    
    void onFileReadAsyncComplete(final SteamAPICall p0, final SteamResult p1, final int p2, final int p3);
}
