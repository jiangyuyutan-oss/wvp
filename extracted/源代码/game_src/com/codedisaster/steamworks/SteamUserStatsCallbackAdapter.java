// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamUserStatsCallbackAdapter extends SteamCallbackAdapter<SteamUserStatsCallback>
{
    SteamUserStatsCallbackAdapter(final SteamUserStatsCallback callback) {
        super(callback);
    }
    
    void onUserStatsReceived(final long gameId, final long steamIDUser, final int result) {
        ((SteamUserStatsCallback)this.callback).onUserStatsReceived(gameId, new SteamID(steamIDUser), SteamResult.byValue(result));
    }
    
    void onUserStatsStored(final long gameId, final int result) {
        ((SteamUserStatsCallback)this.callback).onUserStatsStored(gameId, SteamResult.byValue(result));
    }
    
    void onUserStatsUnloaded(final long steamIDUser) {
        ((SteamUserStatsCallback)this.callback).onUserStatsUnloaded(new SteamID(steamIDUser));
    }
    
    void onUserAchievementStored(final long gameId, final boolean isGroupAchievement, final String achievementName, final int curProgress, final int maxProgress) {
        ((SteamUserStatsCallback)this.callback).onUserAchievementStored(gameId, isGroupAchievement, achievementName, curProgress, maxProgress);
    }
    
    void onLeaderboardFindResult(final long handle, final boolean found) {
        ((SteamUserStatsCallback)this.callback).onLeaderboardFindResult(new SteamLeaderboardHandle(handle), found);
    }
    
    void onLeaderboardScoresDownloaded(final long handle, final long entries, final int numEntries) {
        ((SteamUserStatsCallback)this.callback).onLeaderboardScoresDownloaded(new SteamLeaderboardHandle(handle), new SteamLeaderboardEntriesHandle(entries), numEntries);
    }
    
    void onLeaderboardScoreUploaded(final boolean success, final long handle, final int score, final boolean changed, final int globalRankNew, final int globalRankPrevious) {
        ((SteamUserStatsCallback)this.callback).onLeaderboardScoreUploaded(success, new SteamLeaderboardHandle(handle), score, changed, globalRankNew, globalRankPrevious);
    }
    
    void onGlobalStatsReceived(final long gameId, final int result) {
        ((SteamUserStatsCallback)this.callback).onGlobalStatsReceived(gameId, SteamResult.byValue(result));
    }
}
