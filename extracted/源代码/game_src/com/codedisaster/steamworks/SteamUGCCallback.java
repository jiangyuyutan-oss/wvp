// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamUGCCallback
{
    void onUGCQueryCompleted(final SteamUGCQuery p0, final int p1, final int p2, final boolean p3, final SteamResult p4);
    
    void onSubscribeItem(final SteamPublishedFileID p0, final SteamResult p1);
    
    void onUnsubscribeItem(final SteamPublishedFileID p0, final SteamResult p1);
    
    void onRequestUGCDetails(final SteamUGCDetails p0, final SteamResult p1);
    
    void onCreateItem(final SteamPublishedFileID p0, final boolean p1, final SteamResult p2);
    
    void onSubmitItemUpdate(final SteamPublishedFileID p0, final boolean p1, final SteamResult p2);
    
    void onDownloadItemResult(final int p0, final SteamPublishedFileID p1, final SteamResult p2);
    
    void onUserFavoriteItemsListChanged(final SteamPublishedFileID p0, final boolean p1, final SteamResult p2);
    
    void onSetUserItemVote(final SteamPublishedFileID p0, final boolean p1, final SteamResult p2);
    
    void onGetUserItemVote(final SteamPublishedFileID p0, final boolean p1, final boolean p2, final boolean p3, final SteamResult p4);
    
    void onStartPlaytimeTracking(final SteamResult p0);
    
    void onStopPlaytimeTracking(final SteamResult p0);
    
    void onStopPlaytimeTrackingForAllItems(final SteamResult p0);
    
    void onDeleteItem(final SteamPublishedFileID p0, final SteamResult p1);
}
