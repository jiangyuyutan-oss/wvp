// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamGameServerAPI
{
    private static boolean isRunning;
    private static boolean isNativeAPILoaded;
    
    public static void loadLibraries() throws SteamException {
        loadLibraries(null);
    }
    
    public static void loadLibraries(final String libraryPath) throws SteamException {
        if (SteamGameServerAPI.isNativeAPILoaded) {
            return;
        }
        SteamAPI.loadLibraries(libraryPath);
        SteamSharedLibraryLoader.loadLibrary("steamworks4j-server", libraryPath);
        SteamGameServerAPI.isNativeAPILoaded = true;
    }
    
    public static boolean init(final int ip, final short steamPort, final short gamePort, final short queryPort, final ServerMode serverMode, final String versionString) throws SteamException {
        if (!SteamGameServerAPI.isNativeAPILoaded) {
            throw new SteamException("Native server libraries not loaded.\nEnsure to call SteamGameServerAPI.loadLibraries() first!");
        }
        return SteamGameServerAPI.isRunning = SteamGameServerAPINative.nativeInit(ip, steamPort, gamePort, queryPort, serverMode.ordinal(), versionString);
    }
    
    public static void shutdown() {
        SteamGameServerAPI.isRunning = false;
        SteamGameServerAPINative.nativeShutdown();
    }
    
    public static void runCallbacks() {
        SteamGameServerAPINative.runCallbacks();
    }
    
    public static boolean isSecure() {
        return SteamGameServerAPINative.isSecure();
    }
    
    public static SteamID getSteamID() {
        return new SteamID(SteamGameServerAPINative.nativeGetSteamID());
    }
    
    static {
        SteamGameServerAPI.isRunning = false;
        SteamGameServerAPI.isNativeAPILoaded = false;
    }
    
    public enum ServerMode
    {
        Invalid, 
        NoAuthentication, 
        Authentication, 
        AuthenticationAndSecure;
    }
}
