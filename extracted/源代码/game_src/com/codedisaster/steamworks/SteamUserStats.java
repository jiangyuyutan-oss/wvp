// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamUserStats extends SteamInterface
{
    public SteamUserStats(final SteamUserStatsCallback callback) {
        super(SteamAPI.getSteamUserStatsPointer(), createCallback(new SteamUserStatsCallbackAdapter(callback)));
    }
    
    public boolean requestCurrentStats() {
        return requestCurrentStats(this.pointer);
    }
    
    public int getStatI(final String name, final int defaultValue) {
        final int[] values = { 0 };
        if (getStat(this.pointer, name, values)) {
            return values[0];
        }
        return defaultValue;
    }
    
    public boolean setStatI(final String name, final int value) {
        return setStat(this.pointer, name, value);
    }
    
    public float getStatF(final String name, final float defaultValue) {
        final float[] values = { 0.0f };
        if (getStat(this.pointer, name, values)) {
            return values[0];
        }
        return defaultValue;
    }
    
    public boolean setStatF(final String name, final float value) {
        return setStat(this.pointer, name, value);
    }
    
    public boolean isAchieved(final String name, final boolean defaultValue) {
        final boolean[] achieved = { false };
        if (getAchievement(this.pointer, name, achieved)) {
            return achieved[0];
        }
        return defaultValue;
    }
    
    public boolean setAchievement(final String name) {
        return setAchievement(this.pointer, name);
    }
    
    public boolean clearAchievement(final String name) {
        return clearAchievement(this.pointer, name);
    }
    
    public boolean storeStats() {
        return storeStats(this.pointer);
    }
    
    public boolean indicateAchievementProgress(final String name, final int curProgress, final int maxProgress) {
        return indicateAchievementProgress(this.pointer, name, curProgress, maxProgress);
    }
    
    public int getNumAchievements() {
        return getNumAchievements(this.pointer);
    }
    
    public String getAchievementName(final int index) {
        return getAchievementName(this.pointer, index);
    }
    
    public boolean resetAllStats(final boolean achievementsToo) {
        return resetAllStats(this.pointer, achievementsToo);
    }
    
    public SteamAPICall findOrCreateLeaderboard(final String leaderboardName, final LeaderboardSortMethod leaderboardSortMethod, final LeaderboardDisplayType leaderboardDisplayType) {
        return new SteamAPICall(findOrCreateLeaderboard(this.pointer, this.callback, leaderboardName, leaderboardSortMethod.ordinal(), leaderboardDisplayType.ordinal()));
    }
    
    public SteamAPICall findLeaderboard(final String leaderboardName) {
        return new SteamAPICall(findLeaderboard(this.pointer, this.callback, leaderboardName));
    }
    
    public String getLeaderboardName(final SteamLeaderboardHandle leaderboard) {
        return getLeaderboardName(this.pointer, leaderboard.handle);
    }
    
    public int getLeaderboardEntryCount(final SteamLeaderboardHandle leaderboard) {
        return getLeaderboardEntryCount(this.pointer, leaderboard.handle);
    }
    
    public LeaderboardSortMethod getLeaderboardSortMethod(final SteamLeaderboardHandle leaderboard) {
        return LeaderboardSortMethod.values()[getLeaderboardSortMethod(this.pointer, leaderboard.handle)];
    }
    
    public LeaderboardDisplayType getLeaderboardDisplayType(final SteamLeaderboardHandle leaderboard) {
        return LeaderboardDisplayType.values()[getLeaderboardDisplayType(this.pointer, leaderboard.handle)];
    }
    
    public SteamAPICall downloadLeaderboardEntries(final SteamLeaderboardHandle leaderboard, final LeaderboardDataRequest leaderboardDataRequest, final int rangeStart, final int rangeEnd) {
        return new SteamAPICall(downloadLeaderboardEntries(this.pointer, this.callback, leaderboard.handle, leaderboardDataRequest.ordinal(), rangeStart, rangeEnd));
    }
    
    public SteamAPICall downloadLeaderboardEntriesForUsers(final SteamLeaderboardHandle leaderboard, final SteamID[] users) {
        final int count = users.length;
        final long[] handles = new long[count];
        for (int i = 0; i < count; ++i) {
            handles[i] = users[i].handle;
        }
        return new SteamAPICall(downloadLeaderboardEntriesForUsers(this.pointer, this.callback, leaderboard.handle, handles, count));
    }
    
    public boolean getDownloadedLeaderboardEntry(final SteamLeaderboardEntriesHandle leaderboardEntries, final int index, final SteamLeaderboardEntry entry, final int[] details) {
        return (details == null) ? getDownloadedLeaderboardEntry(this.pointer, leaderboardEntries.handle, index, entry) : getDownloadedLeaderboardEntry(this.pointer, leaderboardEntries.handle, index, entry, details, details.length);
    }
    
    public SteamAPICall uploadLeaderboardScore(final SteamLeaderboardHandle leaderboard, final LeaderboardUploadScoreMethod method, final int score, final int[] scoreDetails) {
        return new SteamAPICall((scoreDetails == null) ? uploadLeaderboardScore(this.pointer, this.callback, leaderboard.handle, method.ordinal(), score) : uploadLeaderboardScore(this.pointer, this.callback, leaderboard.handle, method.ordinal(), score, scoreDetails, scoreDetails.length));
    }
    
    public SteamAPICall requestGlobalStats(final int historyDays) {
        return new SteamAPICall(requestGlobalStats(this.pointer, this.callback, historyDays));
    }
    
    public long getGlobalStat(final String name, final long defaultValue) {
        final long[] values = { 0L };
        if (getGlobalStat(this.pointer, name, values)) {
            return values[0];
        }
        return defaultValue;
    }
    
    public double getGlobalStat(final String name, final double defaultValue) {
        final double[] values = { 0.0 };
        if (getGlobalStat(this.pointer, name, values)) {
            return values[0];
        }
        return defaultValue;
    }
    
    public int getGlobalStatHistory(final String name, final long[] data) {
        return getGlobalStatHistory(this.pointer, name, data, data.length);
    }
    
    public int getGlobalStatHistory(final String name, final double[] data) {
        return getGlobalStatHistory(this.pointer, name, data, data.length);
    }
    
    private static native long createCallback(final SteamUserStatsCallbackAdapter p0);
    
    private static native boolean requestCurrentStats(final long p0);
    
    private static native boolean getStat(final long p0, final String p1, final int[] p2);
    
    private static native boolean setStat(final long p0, final String p1, final int p2);
    
    private static native boolean getStat(final long p0, final String p1, final float[] p2);
    
    private static native boolean setStat(final long p0, final String p1, final float p2);
    
    private static native boolean getAchievement(final long p0, final String p1, final boolean[] p2);
    
    private static native boolean setAchievement(final long p0, final String p1);
    
    private static native boolean clearAchievement(final long p0, final String p1);
    
    private static native boolean storeStats(final long p0);
    
    private static native boolean indicateAchievementProgress(final long p0, final String p1, final int p2, final int p3);
    
    private static native int getNumAchievements(final long p0);
    
    private static native String getAchievementName(final long p0, final int p1);
    
    private static native boolean resetAllStats(final long p0, final boolean p1);
    
    private static native long findOrCreateLeaderboard(final long p0, final long p1, final String p2, final int p3, final int p4);
    
    private static native long findLeaderboard(final long p0, final long p1, final String p2);
    
    private static native String getLeaderboardName(final long p0, final long p1);
    
    private static native int getLeaderboardEntryCount(final long p0, final long p1);
    
    private static native int getLeaderboardSortMethod(final long p0, final long p1);
    
    private static native int getLeaderboardDisplayType(final long p0, final long p1);
    
    private static native long downloadLeaderboardEntries(final long p0, final long p1, final long p2, final int p3, final int p4, final int p5);
    
    private static native long downloadLeaderboardEntriesForUsers(final long p0, final long p1, final long p2, final long[] p3, final int p4);
    
    private static native boolean getDownloadedLeaderboardEntry(final long p0, final long p1, final int p2, final SteamLeaderboardEntry p3, final int[] p4, final int p5);
    
    private static native boolean getDownloadedLeaderboardEntry(final long p0, final long p1, final int p2, final SteamLeaderboardEntry p3);
    
    private static native long uploadLeaderboardScore(final long p0, final long p1, final long p2, final int p3, final int p4, final int[] p5, final int p6);
    
    private static native long uploadLeaderboardScore(final long p0, final long p1, final long p2, final int p3, final int p4);
    
    private static native long requestGlobalStats(final long p0, final long p1, final int p2);
    
    private static native boolean getGlobalStat(final long p0, final String p1, final long[] p2);
    
    private static native boolean getGlobalStat(final long p0, final String p1, final double[] p2);
    
    private static native int getGlobalStatHistory(final long p0, final String p1, final long[] p2, final int p3);
    
    private static native int getGlobalStatHistory(final long p0, final String p1, final double[] p2, final int p3);
    
    public enum LeaderboardDataRequest
    {
        Global, 
        GlobalAroundUser, 
        Friends, 
        Users;
    }
    
    public enum LeaderboardDisplayType
    {
        None, 
        Numeric, 
        TimeSeconds, 
        TimeMilliSeconds;
    }
    
    public enum LeaderboardSortMethod
    {
        None, 
        Ascending, 
        Descending;
    }
    
    public enum LeaderboardUploadScoreMethod
    {
        None, 
        KeepBest, 
        ForceUpdate;
    }
}
