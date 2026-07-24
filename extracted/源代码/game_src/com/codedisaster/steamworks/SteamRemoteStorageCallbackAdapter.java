// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamRemoteStorageCallbackAdapter extends SteamCallbackAdapter<SteamRemoteStorageCallback>
{
    SteamRemoteStorageCallbackAdapter(final SteamRemoteStorageCallback callback) {
        super(callback);
    }
    
    void onFileShareResult(final long fileHandle, final String fileName, final int result) {
        ((SteamRemoteStorageCallback)this.callback).onFileShareResult(new SteamUGCHandle(fileHandle), fileName, SteamResult.byValue(result));
    }
    
    void onDownloadUGCResult(final long fileHandle, final int result) {
        ((SteamRemoteStorageCallback)this.callback).onDownloadUGCResult(new SteamUGCHandle(fileHandle), SteamResult.byValue(result));
    }
    
    void onPublishFileResult(final long publishedFileID, final boolean needsToAcceptWLA, final int result) {
        ((SteamRemoteStorageCallback)this.callback).onPublishFileResult(new SteamPublishedFileID(publishedFileID), needsToAcceptWLA, SteamResult.byValue(result));
    }
    
    void onUpdatePublishedFileResult(final long publishedFileID, final boolean needsToAcceptWLA, final int result) {
        ((SteamRemoteStorageCallback)this.callback).onUpdatePublishedFileResult(new SteamPublishedFileID(publishedFileID), needsToAcceptWLA, SteamResult.byValue(result));
    }
    
    void onPublishedFileSubscribed(final long publishedFileID, final int appID) {
        ((SteamRemoteStorageCallback)this.callback).onPublishedFileSubscribed(new SteamPublishedFileID(publishedFileID), appID);
    }
    
    void onPublishedFileUnsubscribed(final long publishedFileID, final int appID) {
        ((SteamRemoteStorageCallback)this.callback).onPublishedFileUnsubscribed(new SteamPublishedFileID(publishedFileID), appID);
    }
    
    void onPublishedFileDeleted(final long publishedFileID, final int appID) {
        ((SteamRemoteStorageCallback)this.callback).onPublishedFileDeleted(new SteamPublishedFileID(publishedFileID), appID);
    }
    
    void onFileWriteAsyncComplete(final int result) {
        ((SteamRemoteStorageCallback)this.callback).onFileWriteAsyncComplete(SteamResult.byValue(result));
    }
    
    void onFileReadAsyncComplete(final long fileReadAsync, final int result, final int offset, final int read) {
        ((SteamRemoteStorageCallback)this.callback).onFileReadAsyncComplete(new SteamAPICall(fileReadAsync), SteamResult.byValue(result), offset, read);
    }
}
