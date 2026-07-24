// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamApps extends SteamInterface
{
    public SteamApps() {
        super(SteamAPI.getSteamAppsPointer());
    }
    
    public boolean isSubscribed() {
        return isSubscribed(this.pointer);
    }
    
    public boolean isLowViolence() {
        return isLowViolence(this.pointer);
    }
    
    public boolean isCybercafe() {
        return isCybercafe(this.pointer);
    }
    
    public boolean isVACBanned() {
        return isVACBanned(this.pointer);
    }
    
    public String getCurrentGameLanguage() {
        return getCurrentGameLanguage(this.pointer);
    }
    
    public String getAvailableGameLanguages() {
        return getAvailableGameLanguages(this.pointer);
    }
    
    public boolean isSubscribedApp(final int appID) {
        return isSubscribedApp(this.pointer, appID);
    }
    
    public boolean isDlcInstalled(final int appID) {
        return isDlcInstalled(this.pointer, appID);
    }
    
    public int getEarliestPurchaseUnixTime(final int appID) {
        return getEarliestPurchaseUnixTime(this.pointer, appID);
    }
    
    public boolean isSubscribedFromFreeWeekend() {
        return isSubscribedFromFreeWeekend(this.pointer);
    }
    
    public int getDLCCount() {
        return getDLCCount(this.pointer);
    }
    
    public void installDLC(final int appID) {
        installDLC(this.pointer, appID);
    }
    
    public void uninstallDLC(final int appID) {
        uninstallDLC(this.pointer, appID);
    }
    
    public SteamID getAppOwner() {
        return new SteamID(getAppOwner(this.pointer));
    }
    
    public int getAppBuildId() {
        return getAppBuildId(this.pointer);
    }
    
    private static native boolean isSubscribed(final long p0);
    
    private static native boolean isLowViolence(final long p0);
    
    private static native boolean isCybercafe(final long p0);
    
    private static native boolean isVACBanned(final long p0);
    
    private static native String getCurrentGameLanguage(final long p0);
    
    private static native String getAvailableGameLanguages(final long p0);
    
    private static native boolean isSubscribedApp(final long p0, final int p1);
    
    private static native boolean isDlcInstalled(final long p0, final int p1);
    
    private static native int getEarliestPurchaseUnixTime(final long p0, final int p1);
    
    private static native boolean isSubscribedFromFreeWeekend(final long p0);
    
    private static native int getDLCCount(final long p0);
    
    private static native void installDLC(final long p0, final int p1);
    
    private static native void uninstallDLC(final long p0, final int p1);
    
    private static native long getAppOwner(final long p0);
    
    private static native int getAppBuildId(final long p0);
}
