// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamGameServerStatsNative
{
    static native long createCallback(final Object p0);
    
    static native long requestUserStats(final long p0, final long p1);
    
    static native boolean getUserStat(final long p0, final long p1, final String p2, final int[] p3);
    
    static native boolean getUserStat(final long p0, final long p1, final String p2, final float[] p3);
    
    static native boolean getUserAchievement(final long p0, final long p1, final String p2, final boolean[] p3);
    
    static native boolean setUserStat(final long p0, final long p1, final String p2, final int p3);
    
    static native boolean setUserStat(final long p0, final long p1, final String p2, final float p3);
    
    static native boolean updateUserAvgRateStat(final long p0, final long p1, final String p2, final float p3, final double p4);
    
    static native boolean setUserAchievement(final long p0, final long p1, final String p2);
    
    static native boolean clearUserAchievement(final long p0, final long p1, final String p2);
    
    static native long storeUserStats(final long p0, final long p1);
}
