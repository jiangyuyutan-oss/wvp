// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public interface SteamUserStatsCallback
{
    void onUserStatsReceived(final long p0, final SteamID p1, final SteamResult p2);
    
    void onUserStatsStored(final long p0, final SteamResult p1);
    
    void onUserStatsUnloaded(final SteamID p0);
    
    void onUserAchievementStored(final long p0, final boolean p1, final String p2, final int p3, final int p4);
    
    void onLeaderboardFindResult(final SteamLeaderboardHandle p0, final boolean p1);
    
    void onLeaderboardScoresDownloaded(final SteamLeaderboardHandle p0, final SteamLeaderboardEntriesHandle p1, final int p2);
    
    void onLeaderboardScoreUploaded(final boolean p0, final SteamLeaderboardHandle p1, final int p2, final boolean p3, final int p4, final int p5);
    
    void onGlobalStatsReceived(final long p0, final SteamResult p1);
}
