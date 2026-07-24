// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Collection;

public class SteamUGC extends SteamInterface
{
    public SteamUGC(final SteamUGCCallback callback) {
        super(SteamAPI.getSteamUGCPointer(), createCallback(new SteamUGCCallbackAdapter(callback)));
    }
    
    public SteamUGCQuery createQueryUserUGCRequest(final int accountID, final UserUGCList listType, final MatchingUGCType matchingType, final UserUGCListSortOrder sortOrder, final int creatorAppID, final int consumerAppID, final int page) {
        return new SteamUGCQuery(createQueryUserUGCRequest(this.pointer, accountID, listType.ordinal(), matchingType.value, sortOrder.ordinal(), creatorAppID, consumerAppID, page));
    }
    
    public SteamUGCQuery createQueryAllUGCRequest(final UGCQueryType queryType, final MatchingUGCType matchingType, final int creatorAppID, final int consumerAppID, final int page) {
        return new SteamUGCQuery(createQueryAllUGCRequest(this.pointer, queryType.ordinal(), matchingType.value, creatorAppID, consumerAppID, page));
    }
    
    public SteamUGCQuery createQueryUGCDetailsRequest(final SteamPublishedFileID publishedFileID) {
        final long[] fileIDs = { publishedFileID.handle };
        return new SteamUGCQuery(createQueryUGCDetailsRequest(this.pointer, fileIDs, 1));
    }
    
    public SteamUGCQuery createQueryUGCDetailsRequest(final Collection<SteamPublishedFileID> publishedFileIDs) {
        final int size = publishedFileIDs.size();
        final long[] fileIDs = new long[size];
        int index = 0;
        for (final SteamPublishedFileID fileID : publishedFileIDs) {
            fileIDs[index++] = fileID.handle;
        }
        return new SteamUGCQuery(createQueryUGCDetailsRequest(this.pointer, fileIDs, size));
    }
    
    public SteamAPICall sendQueryUGCRequest(final SteamUGCQuery query) {
        return new SteamAPICall(sendQueryUGCRequest(this.pointer, this.callback, query.handle));
    }
    
    public boolean getQueryUGCResult(final SteamUGCQuery query, final int index, final SteamUGCDetails details) {
        return getQueryUGCResult(this.pointer, query.handle, index, details);
    }
    
    public String getQueryUGCPreviewURL(final SteamUGCQuery query, final int index) {
        return getQueryUGCPreviewURL(this.pointer, query.handle, index);
    }
    
    public String getQueryUGCMetadata(final SteamUGCQuery query, final int index) {
        return getQueryUGCMetadata(this.pointer, query.handle, index);
    }
    
    public long getQueryUGCStatistic(final SteamUGCQuery query, final int index, final ItemStatistic statType) {
        return getQueryUGCStatistic(this.pointer, query.handle, index, statType.ordinal());
    }
    
    public int getQueryUGCNumAdditionalPreviews(final SteamUGCQuery query, final int index) {
        return getQueryUGCNumAdditionalPreviews(this.pointer, query.handle, index);
    }
    
    public boolean getQueryUGCAdditionalPreview(final SteamUGCQuery query, final int index, final int previewIndex, final ItemAdditionalPreview previewInfo) {
        return getQueryUGCAdditionalPreview(this.pointer, query.handle, index, previewIndex, previewInfo);
    }
    
    public int getQueryUGCNumKeyValueTags(final SteamUGCQuery query, final int index) {
        return getQueryUGCNumKeyValueTags(this.pointer, query.handle, index);
    }
    
    public boolean getQueryUGCKeyValueTag(final SteamUGCQuery query, final int index, final int keyValueTagIndex, final String[] keyAndValue) {
        return getQueryUGCKeyValueTag(this.pointer, query.handle, index, keyValueTagIndex, keyAndValue);
    }
    
    public boolean releaseQueryUserUGCRequest(final SteamUGCQuery query) {
        return releaseQueryUserUGCRequest(this.pointer, query.handle);
    }
    
    public boolean addRequiredTag(final SteamUGCQuery query, final String tagName) {
        return addRequiredTag(this.pointer, query.handle, tagName);
    }
    
    public boolean addExcludedTag(final SteamUGCQuery query, final String tagName) {
        return addExcludedTag(this.pointer, query.handle, tagName);
    }
    
    public boolean setReturnOnlyIDs(final SteamUGCQuery query, final boolean returnOnlyIDs) {
        return setReturnOnlyIDs(this.pointer, query.handle, returnOnlyIDs);
    }
    
    public boolean setReturnKeyValueTags(final SteamUGCQuery query, final boolean returnKeyValueTags) {
        return setReturnKeyValueTags(this.pointer, query.handle, returnKeyValueTags);
    }
    
    public boolean setReturnLongDescription(final SteamUGCQuery query, final boolean returnLongDescription) {
        return setReturnLongDescription(this.pointer, query.handle, returnLongDescription);
    }
    
    public boolean setReturnMetadata(final SteamUGCQuery query, final boolean returnMetadata) {
        return setReturnMetadata(this.pointer, query.handle, returnMetadata);
    }
    
    public boolean setReturnChildren(final SteamUGCQuery query, final boolean returnChildren) {
        return setReturnChildren(this.pointer, query.handle, returnChildren);
    }
    
    public boolean setReturnAdditionalPreviews(final SteamUGCQuery query, final boolean returnAdditionalPreviews) {
        return setReturnAdditionalPreviews(this.pointer, query.handle, returnAdditionalPreviews);
    }
    
    public boolean setReturnTotalOnly(final SteamUGCQuery query, final boolean returnTotalOnly) {
        return setReturnTotalOnly(this.pointer, query.handle, returnTotalOnly);
    }
    
    public boolean setReturnPlaytimeStats(final SteamUGCQuery query, final int days) {
        return setReturnPlaytimeStats(this.pointer, query.handle, days);
    }
    
    public boolean setLanguage(final SteamUGCQuery query, final String language) {
        return setLanguage(this.pointer, query.handle, language);
    }
    
    public boolean setAllowCachedResponse(final SteamUGCQuery query, final int maxAgeSeconds) {
        return setAllowCachedResponse(this.pointer, query.handle, maxAgeSeconds);
    }
    
    public boolean setCloudFileNameFilter(final SteamUGCQuery query, final String matchCloudFileName) {
        return setCloudFileNameFilter(this.pointer, query.handle, matchCloudFileName);
    }
    
    public boolean setMatchAnyTag(final SteamUGCQuery query, final boolean matchAnyTag) {
        return setMatchAnyTag(this.pointer, query.handle, matchAnyTag);
    }
    
    public boolean setSearchText(final SteamUGCQuery query, final String searchText) {
        return setSearchText(this.pointer, query.handle, searchText);
    }
    
    public boolean setRankedByTrendDays(final SteamUGCQuery query, final int days) {
        return setRankedByTrendDays(this.pointer, query.handle, days);
    }
    
    public boolean addRequiredKeyValueTag(final SteamUGCQuery query, final String key, final String value) {
        return addRequiredKeyValueTag(this.pointer, query.handle, key, value);
    }
    
    @Deprecated
    public SteamAPICall requestUGCDetails(final SteamPublishedFileID publishedFileID, final int maxAgeSeconds) {
        return new SteamAPICall(requestUGCDetails(this.pointer, this.callback, publishedFileID.handle, maxAgeSeconds));
    }
    
    public SteamAPICall createItem(final int consumerAppID, final SteamRemoteStorage.WorkshopFileType fileType) {
        return new SteamAPICall(createItem(this.pointer, this.callback, consumerAppID, fileType.ordinal()));
    }
    
    public SteamUGCUpdateHandle startItemUpdate(final int consumerAppID, final SteamPublishedFileID publishedFileID) {
        return new SteamUGCUpdateHandle(startItemUpdate(this.pointer, consumerAppID, publishedFileID.handle));
    }
    
    public boolean setItemTitle(final SteamUGCUpdateHandle update, final String title) {
        return setItemTitle(this.pointer, update.handle, title);
    }
    
    public boolean setItemDescription(final SteamUGCUpdateHandle update, final String description) {
        return setItemDescription(this.pointer, update.handle, description);
    }
    
    public boolean setItemUpdateLanguage(final SteamUGCUpdateHandle update, final String language) {
        return setItemUpdateLanguage(this.pointer, update.handle, language);
    }
    
    public boolean setItemMetadata(final SteamUGCUpdateHandle update, final String metaData) {
        return setItemMetadata(this.pointer, update.handle, metaData);
    }
    
    public boolean setItemVisibility(final SteamUGCUpdateHandle update, final SteamRemoteStorage.PublishedFileVisibility visibility) {
        return setItemVisibility(this.pointer, update.handle, visibility.ordinal());
    }
    
    public boolean setItemTags(final SteamUGCUpdateHandle update, final String[] tags) {
        return setItemTags(this.pointer, update.handle, tags, tags.length);
    }
    
    public boolean setItemContent(final SteamUGCUpdateHandle update, final String contentFolder) {
        return setItemContent(this.pointer, update.handle, contentFolder);
    }
    
    public boolean setItemPreview(final SteamUGCUpdateHandle update, final String previewFile) {
        return setItemPreview(this.pointer, update.handle, previewFile);
    }
    
    public boolean removeItemKeyValueTags(final SteamUGCUpdateHandle update, final String key) {
        return removeItemKeyValueTags(this.pointer, update.handle, key);
    }
    
    public boolean addItemKeyValueTag(final SteamUGCUpdateHandle update, final String key, final String value) {
        return addItemKeyValueTag(this.pointer, update.handle, key, value);
    }
    
    public SteamAPICall submitItemUpdate(final SteamUGCUpdateHandle update, final String changeNote) {
        return new SteamAPICall(submitItemUpdate(this.pointer, this.callback, update.handle, changeNote));
    }
    
    public ItemUpdateStatus getItemUpdateProgress(final SteamUGCUpdateHandle update, final ItemUpdateInfo updateInfo) {
        final long[] values = new long[2];
        final ItemUpdateStatus status = ItemUpdateStatus.byOrdinal(getItemUpdateProgress(this.pointer, update.handle, values));
        updateInfo.bytesProcessed = values[0];
        updateInfo.bytesTotal = values[1];
        return status;
    }
    
    public SteamAPICall setUserItemVote(final SteamPublishedFileID publishedFileID, final boolean voteUp) {
        return new SteamAPICall(setUserItemVote(this.pointer, this.callback, publishedFileID.handle, voteUp));
    }
    
    public SteamAPICall getUserItemVote(final SteamPublishedFileID publishedFileID) {
        return new SteamAPICall(getUserItemVote(this.pointer, this.callback, publishedFileID.handle));
    }
    
    public SteamAPICall addItemToFavorites(final int appID, final SteamPublishedFileID publishedFileID) {
        return new SteamAPICall(addItemToFavorites(this.pointer, this.callback, appID, publishedFileID.handle));
    }
    
    public SteamAPICall removeItemFromFavorites(final int appID, final SteamPublishedFileID publishedFileID) {
        return new SteamAPICall(removeItemFromFavorites(this.pointer, this.callback, appID, publishedFileID.handle));
    }
    
    public SteamAPICall subscribeItem(final SteamPublishedFileID publishedFileID) {
        return new SteamAPICall(subscribeItem(this.pointer, this.callback, publishedFileID.handle));
    }
    
    public SteamAPICall unsubscribeItem(final SteamPublishedFileID publishedFileID) {
        return new SteamAPICall(unsubscribeItem(this.pointer, this.callback, publishedFileID.handle));
    }
    
    public int getNumSubscribedItems() {
        return getNumSubscribedItems(this.pointer);
    }
    
    public int getSubscribedItems(final SteamPublishedFileID[] publishedFileIds) {
        final long[] ids = new long[publishedFileIds.length];
        final int nb = getSubscribedItems(this.pointer, ids, publishedFileIds.length);
        for (int i = 0; i < nb; ++i) {
            publishedFileIds[i] = new SteamPublishedFileID(ids[i]);
        }
        return nb;
    }
    
    public Collection<ItemState> getItemState(final SteamPublishedFileID publishedFileID) {
        return ItemState.fromBits(getItemState(this.pointer, publishedFileID.handle));
    }
    
    public boolean getItemInstallInfo(final SteamPublishedFileID publishedFileID, final ItemInstallInfo installInfo) {
        return getItemInstallInfo(this.pointer, publishedFileID.handle, installInfo);
    }
    
    public boolean getItemDownloadInfo(final SteamPublishedFileID publishedFileID, final ItemDownloadInfo downloadInfo) {
        final long[] values = new long[2];
        if (getItemDownloadInfo(this.pointer, publishedFileID.handle, values)) {
            downloadInfo.bytesDownloaded = values[0];
            downloadInfo.bytesTotal = values[1];
            return true;
        }
        return false;
    }
    
    public SteamAPICall deleteItem(final SteamPublishedFileID publishedFileID) {
        return new SteamAPICall(deleteItem(this.pointer, this.callback, publishedFileID.handle));
    }
    
    public boolean downloadItem(final SteamPublishedFileID publishedFileID, final boolean highPriority) {
        return downloadItem(this.pointer, publishedFileID.handle, highPriority);
    }
    
    public boolean initWorkshopForGameServer(final int workshopDepotID, final String folder) {
        return initWorkshopForGameServer(this.pointer, workshopDepotID, folder);
    }
    
    public void suspendDownloads(final boolean suspend) {
        suspendDownloads(this.pointer, suspend);
    }
    
    public SteamAPICall startPlaytimeTracking(final SteamPublishedFileID[] publishedFileIDs) {
        final long[] ids = new long[publishedFileIDs.length];
        for (int i = 0; i < ids.length; ++i) {
            ids[i] = publishedFileIDs[i].handle;
        }
        return new SteamAPICall(startPlaytimeTracking(this.pointer, this.callback, ids, ids.length));
    }
    
    public SteamAPICall stopPlaytimeTracking(final SteamPublishedFileID[] publishedFileIDs) {
        final long[] ids = new long[publishedFileIDs.length];
        for (int i = 0; i < ids.length; ++i) {
            ids[i] = publishedFileIDs[i].handle;
        }
        return new SteamAPICall(stopPlaytimeTracking(this.pointer, this.callback, ids, ids.length));
    }
    
    public SteamAPICall stopPlaytimeTrackingForAllItems() {
        return new SteamAPICall(stopPlaytimeTrackingForAllItems(this.pointer, this.callback));
    }
    
    private static native long createCallback(final SteamUGCCallbackAdapter p0);
    
    private static native long createQueryUserUGCRequest(final long p0, final int p1, final int p2, final int p3, final int p4, final int p5, final int p6, final int p7);
    
    private static native long createQueryAllUGCRequest(final long p0, final int p1, final int p2, final int p3, final int p4, final int p5);
    
    private static native long createQueryUGCDetailsRequest(final long p0, final long[] p1, final int p2);
    
    private static native long sendQueryUGCRequest(final long p0, final long p1, final long p2);
    
    private static native boolean getQueryUGCResult(final long p0, final long p1, final int p2, final SteamUGCDetails p3);
    
    private static native String getQueryUGCPreviewURL(final long p0, final long p1, final int p2);
    
    private static native String getQueryUGCMetadata(final long p0, final long p1, final int p2);
    
    private static native long getQueryUGCStatistic(final long p0, final long p1, final int p2, final int p3);
    
    private static native int getQueryUGCNumAdditionalPreviews(final long p0, final long p1, final int p2);
    
    private static native boolean getQueryUGCAdditionalPreview(final long p0, final long p1, final int p2, final int p3, final ItemAdditionalPreview p4);
    
    private static native int getQueryUGCNumKeyValueTags(final long p0, final long p1, final int p2);
    
    private static native boolean getQueryUGCKeyValueTag(final long p0, final long p1, final int p2, final int p3, final String[] p4);
    
    private static native boolean releaseQueryUserUGCRequest(final long p0, final long p1);
    
    private static native boolean addRequiredTag(final long p0, final long p1, final String p2);
    
    private static native boolean addExcludedTag(final long p0, final long p1, final String p2);
    
    private static native boolean setReturnOnlyIDs(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnKeyValueTags(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnLongDescription(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnMetadata(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnChildren(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnAdditionalPreviews(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnTotalOnly(final long p0, final long p1, final boolean p2);
    
    private static native boolean setReturnPlaytimeStats(final long p0, final long p1, final int p2);
    
    private static native boolean setLanguage(final long p0, final long p1, final String p2);
    
    private static native boolean setAllowCachedResponse(final long p0, final long p1, final int p2);
    
    private static native boolean setCloudFileNameFilter(final long p0, final long p1, final String p2);
    
    private static native boolean setMatchAnyTag(final long p0, final long p1, final boolean p2);
    
    private static native boolean setSearchText(final long p0, final long p1, final String p2);
    
    private static native boolean setRankedByTrendDays(final long p0, final long p1, final int p2);
    
    private static native boolean addRequiredKeyValueTag(final long p0, final long p1, final String p2, final String p3);
    
    private static native long requestUGCDetails(final long p0, final long p1, final long p2, final int p3);
    
    private static native long createItem(final long p0, final long p1, final int p2, final int p3);
    
    private static native long startItemUpdate(final long p0, final int p1, final long p2);
    
    private static native boolean setItemTitle(final long p0, final long p1, final String p2);
    
    private static native boolean setItemDescription(final long p0, final long p1, final String p2);
    
    private static native boolean setItemUpdateLanguage(final long p0, final long p1, final String p2);
    
    private static native boolean setItemMetadata(final long p0, final long p1, final String p2);
    
    private static native boolean setItemVisibility(final long p0, final long p1, final int p2);
    
    private static native boolean setItemTags(final long p0, final long p1, final String[] p2, final int p3);
    
    private static native boolean setItemContent(final long p0, final long p1, final String p2);
    
    private static native boolean setItemPreview(final long p0, final long p1, final String p2);
    
    private static native boolean removeItemKeyValueTags(final long p0, final long p1, final String p2);
    
    private static native boolean addItemKeyValueTag(final long p0, final long p1, final String p2, final String p3);
    
    private static native long submitItemUpdate(final long p0, final long p1, final long p2, final String p3);
    
    private static native int getItemUpdateProgress(final long p0, final long p1, final long[] p2);
    
    private static native long setUserItemVote(final long p0, final long p1, final long p2, final boolean p3);
    
    private static native long getUserItemVote(final long p0, final long p1, final long p2);
    
    private static native long addItemToFavorites(final long p0, final long p1, final int p2, final long p3);
    
    private static native long removeItemFromFavorites(final long p0, final long p1, final int p2, final long p3);
    
    private static native long subscribeItem(final long p0, final long p1, final long p2);
    
    private static native long unsubscribeItem(final long p0, final long p1, final long p2);
    
    private static native int getNumSubscribedItems(final long p0);
    
    private static native int getSubscribedItems(final long p0, final long[] p1, final int p2);
    
    private static native int getItemState(final long p0, final long p1);
    
    private static native boolean getItemInstallInfo(final long p0, final long p1, final ItemInstallInfo p2);
    
    private static native boolean getItemDownloadInfo(final long p0, final long p1, final long[] p2);
    
    private static native long deleteItem(final long p0, final long p1, final long p2);
    
    private static native boolean downloadItem(final long p0, final long p1, final boolean p2);
    
    private static native boolean initWorkshopForGameServer(final long p0, final int p1, final String p2);
    
    private static native void suspendDownloads(final long p0, final boolean p1);
    
    private static native long startPlaytimeTracking(final long p0, final long p1, final long[] p2, final int p3);
    
    private static native long stopPlaytimeTracking(final long p0, final long p1, final long[] p2, final int p3);
    
    private static native long stopPlaytimeTrackingForAllItems(final long p0, final long p1);
    
    public enum UserUGCList
    {
        Published, 
        VotedOn, 
        VotedUp, 
        VotedDown, 
        WillVoteLater, 
        Favorited, 
        Subscribed, 
        UsedOrPlayed, 
        Followed;
    }
    
    public enum MatchingUGCType
    {
        Items(0), 
        ItemsMtx(1), 
        ItemsReadyToUse(2), 
        Collections(3), 
        Artwork(4), 
        Videos(5), 
        Screenshots(6), 
        AllGuides(7), 
        WebGuides(8), 
        IntegratedGuides(9), 
        UsableInGame(10), 
        ControllerBindings(11), 
        GameManagedItems(12), 
        All(-1);
        
        private final int value;
        
        private MatchingUGCType(final int value) {
            this.value = value;
        }
    }
    
    public enum UserUGCListSortOrder
    {
        CreationOrderDesc, 
        CreationOrderAsc, 
        TitleAsc, 
        LastUpdatedDesc, 
        SubscriptionDateDesc, 
        VoteScoreDesc, 
        ForModeration;
    }
    
    public enum UGCQueryType
    {
        RankedByVote, 
        RankedByPublicationDate, 
        AcceptedForGameRankedByAcceptanceDate, 
        RankedByTrend, 
        FavoritedByFriendsRankedByPublicationDate, 
        CreatedByFriendsRankedByPublicationDate, 
        RankedByNumTimesReported, 
        CreatedByFollowedUsersRankedByPublicationDate, 
        NotYetRated, 
        RankedByTotalVotesAsc, 
        RankedByVotesUp, 
        RankedByTextSearch, 
        RankedByTotalUniqueSubscriptions, 
        RankedByPlaytimeTrend, 
        RankedByTotalPlaytime, 
        RankedByAveragePlaytimeTrend, 
        RankedByLifetimeAveragePlaytime, 
        RankedByPlaytimeSessionsTrend, 
        RankedByLifetimePlaytimeSessions;
    }
    
    public enum ItemUpdateStatus
    {
        Invalid, 
        PreparingConfig, 
        PreparingContent, 
        UploadingContent, 
        UploadingPreviewFile, 
        CommittingChanges;
        
        private static final ItemUpdateStatus[] values;
        
        static ItemUpdateStatus byOrdinal(final int value) {
            return ItemUpdateStatus.values[value];
        }
        
        static {
            values = values();
        }
    }
    
    public static class ItemUpdateInfo
    {
        long bytesProcessed;
        long bytesTotal;
        
        public long getBytesProcessed() {
            return this.bytesProcessed;
        }
        
        public long getBytesTotal() {
            return this.bytesTotal;
        }
    }
    
    public enum ItemState
    {
        None(0), 
        Subscribed(1), 
        LegacyItem(2), 
        Installed(4), 
        NeedsUpdate(8), 
        Downloading(16), 
        DownloadPending(32);
        
        private final int bits;
        private static final ItemState[] values;
        
        private ItemState(final int bits) {
            this.bits = bits;
        }
        
        static Collection<ItemState> fromBits(final int bits) {
            final EnumSet<ItemState> itemStates = EnumSet.noneOf(ItemState.class);
            for (final ItemState itemState : ItemState.values) {
                if ((bits & itemState.bits) == itemState.bits) {
                    itemStates.add(itemState);
                }
            }
            return itemStates;
        }
        
        static {
            values = values();
        }
    }
    
    public enum ItemStatistic
    {
        NumSubscriptions, 
        NumFavorites, 
        NumFollowers, 
        NumUniqueSubscriptions, 
        NumUniqueFavorites, 
        NumUniqueFollowers, 
        NumUniqueWebsiteViews, 
        ReportScore, 
        NumSecondsPlayed, 
        NumPlaytimeSessions, 
        NumComments, 
        NumSecondsPlayedDuringTimePeriod, 
        NumPlaytimeSessionsDuringTimePeriod;
    }
    
    public enum ItemPreviewType
    {
        Image(0), 
        YouTubeVideo(1), 
        Sketchfab(2), 
        EnvironmentMap_HorizontalCross(3), 
        EnvironmentMap_LatLong(4), 
        ReservedMax(255), 
        UnknownPreviewType_NotImplementedByAPI(-1);
        
        private final int value;
        private static final ItemPreviewType[] values;
        
        private ItemPreviewType(final int value) {
            this.value = value;
        }
        
        static ItemPreviewType byValue(final int value) {
            for (final ItemPreviewType type : ItemPreviewType.values) {
                if (type.value == value) {
                    return type;
                }
            }
            return ItemPreviewType.UnknownPreviewType_NotImplementedByAPI;
        }
        
        static {
            values = values();
        }
    }
    
    public static class ItemInstallInfo
    {
        private String folder;
        private int sizeOnDisk;
        
        public String getFolder() {
            return this.folder;
        }
        
        public int getSizeOnDisk() {
            return this.sizeOnDisk;
        }
    }
    
    public static class ItemDownloadInfo
    {
        long bytesDownloaded;
        long bytesTotal;
        
        public long getBytesDownloaded() {
            return this.bytesDownloaded;
        }
        
        public long getBytesTotal() {
            return this.bytesTotal;
        }
    }
    
    public static class ItemAdditionalPreview
    {
        private String urlOrVideoID;
        private String originalFileName;
        private int previewType;
        
        public String getUrlOrVideoID() {
            return this.urlOrVideoID;
        }
        
        public String getOriginalFileName() {
            return this.originalFileName;
        }
        
        public ItemPreviewType getPreviewType() {
            return ItemPreviewType.byValue(this.previewType);
        }
    }
}
