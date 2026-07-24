// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamGameServerStats extends SteamInterface
{
    public SteamGameServerStats(final SteamGameServerStatsCallback callback) {
        super(SteamGameServerAPINative.getSteamGameServerStatsPointer(), SteamGameServerStatsNative.createCallback(new SteamGameServerStatsCallbackAdapter(callback)));
    }
    
    public SteamAPICall requestUserStats(final SteamID steamIDUser) {
        return new SteamAPICall(SteamGameServerStatsNative.requestUserStats(this.pointer, steamIDUser.handle));
    }
    
    public int getUserStatI(final SteamID steamIDUser, final String name, final int defaultValue) {
        final int[] values = { 0 };
        if (SteamGameServerStatsNative.getUserStat(this.pointer, steamIDUser.handle, name, values)) {
            return values[0];
        }
        return defaultValue;
    }
    
    public float getUserStatF(final SteamID steamIDUser, final String name, final float defaultValue) {
        final float[] values = { 0.0f };
        if (SteamGameServerStatsNative.getUserStat(this.pointer, steamIDUser.handle, name, values)) {
            return values[0];
        }
        return defaultValue;
    }
    
    public boolean getUserAchievement(final SteamID steamIDUser, final String name, final boolean defaultValue) {
        final boolean[] achieved = { false };
        if (SteamGameServerStatsNative.getUserAchievement(this.pointer, steamIDUser.handle, name, achieved)) {
            return achieved[0];
        }
        return defaultValue;
    }
    
    public boolean setUserStatI(final SteamID steamIDUser, final String name, final int value) {
        return SteamGameServerStatsNative.setUserStat(this.pointer, steamIDUser.handle, name, value);
    }
    
    public boolean setUserStatF(final SteamID steamIDUser, final String name, final float value) {
        return SteamGameServerStatsNative.setUserStat(this.pointer, steamIDUser.handle, name, value);
    }
    
    public boolean updateUserAvgRateStat(final SteamID steamIDUser, final String name, final float countThisSession, final double sessionLength) {
        return SteamGameServerStatsNative.updateUserAvgRateStat(this.pointer, steamIDUser.handle, name, countThisSession, sessionLength);
    }
    
    public boolean setUserAchievement(final SteamID steamIDUser, final String name) {
        return SteamGameServerStatsNative.setUserAchievement(this.pointer, steamIDUser.handle, name);
    }
    
    public boolean clearUserAchievement(final SteamID steamIDUser, final String name) {
        return SteamGameServerStatsNative.clearUserAchievement(this.pointer, steamIDUser.handle, name);
    }
    
    public SteamAPICall storeUserStats(final SteamID steamIDUser) {
        return new SteamAPICall(SteamGameServerStatsNative.storeUserStats(this.pointer, steamIDUser.handle));
    }
}
