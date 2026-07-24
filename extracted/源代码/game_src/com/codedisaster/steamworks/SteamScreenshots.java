// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

public class SteamScreenshots extends SteamInterface
{
    public SteamScreenshots(final SteamScreenshotsCallback callback) {
        super(SteamAPI.getSteamScreenshotsPointer(), createCallback(new SteamScreenshotsCallbackAdapter(callback)));
    }
    
    public SteamScreenshotHandle writeScreenshot(final ByteBuffer rgb, final int width, final int height) {
        return new SteamScreenshotHandle(writeScreenshot(this.pointer, rgb, rgb.remaining(), width, height));
    }
    
    public SteamScreenshotHandle addScreenshotToLibrary(final String file, final String thumbnail, final int width, final int height) {
        return new SteamScreenshotHandle(addScreenshotToLibrary(this.pointer, file, thumbnail, width, height));
    }
    
    public void triggerScreenshot() {
        triggerScreenshot(this.pointer);
    }
    
    public void hookScreenshots(final boolean hook) {
        hookScreenshots(this.pointer, hook);
    }
    
    public boolean setLocation(final SteamScreenshotHandle screenshot, final String location) {
        return setLocation(this.pointer, screenshot.handle, location);
    }
    
    public boolean tagUser(final SteamScreenshotHandle screenshot, final SteamID steamID) {
        return tagUser(this.pointer, screenshot.handle, steamID.handle);
    }
    
    public boolean tagPublishedFile(final SteamScreenshotHandle screenshot, final SteamPublishedFileID publishedFileID) {
        return tagPublishedFile(this.pointer, screenshot.handle, publishedFileID.handle);
    }
    
    public boolean isScreenshotsHooked() {
        return isScreenshotsHooked(this.pointer);
    }
    
    private static native long createCallback(final SteamScreenshotsCallbackAdapter p0);
    
    private static native int writeScreenshot(final long p0, final ByteBuffer p1, final int p2, final int p3, final int p4);
    
    private static native int addScreenshotToLibrary(final long p0, final String p1, final String p2, final int p3, final int p4);
    
    private static native void triggerScreenshot(final long p0);
    
    private static native void hookScreenshots(final long p0, final boolean p1);
    
    private static native boolean setLocation(final long p0, final int p1, final String p2);
    
    private static native boolean tagUser(final long p0, final int p1, final long p2);
    
    private static native boolean tagPublishedFile(final long p0, final int p1, final long p2);
    
    private static native boolean isScreenshotsHooked(final long p0);
}
