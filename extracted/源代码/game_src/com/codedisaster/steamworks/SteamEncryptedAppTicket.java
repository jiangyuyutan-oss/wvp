// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.Buffer;
import java.nio.ByteBuffer;

public class SteamEncryptedAppTicket extends SteamInterface
{
    public static final int SymmetricKeyLen = 32;
    
    public static void loadLibraries() throws SteamException {
        loadLibraries(null);
    }
    
    public static void loadLibraries(final String libraryPath) throws SteamException {
        if (libraryPath == null && SteamSharedLibraryLoader.DEBUG) {
            final String sdkPath = SteamSharedLibraryLoader.getSdkLibraryPath();
            SteamSharedLibraryLoader.loadLibrary("sdkencryptedappticket", sdkPath);
        }
        else {
            SteamSharedLibraryLoader.loadLibrary("sdkencryptedappticket", libraryPath);
        }
        SteamSharedLibraryLoader.loadLibrary("steamworks4j-encryptedappticket", libraryPath);
    }
    
    public SteamEncryptedAppTicket() {
        super(-1L);
    }
    
    public boolean decryptTicket(final ByteBuffer ticketEncrypted, final ByteBuffer ticketDecrypted, final byte[] key, final int[] ticketDecryptedOutputSize) throws SteamException {
        this.checkBuffer(ticketEncrypted);
        this.checkBuffer(ticketDecrypted);
        this.checkArray(key, 32);
        return SteamEncryptedAppTicketNative.decryptTicket(ticketEncrypted, ticketEncrypted.position(), ticketEncrypted.remaining(), ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining(), key, 32, ticketDecryptedOutputSize);
    }
    
    public boolean isTicketForApp(final ByteBuffer ticketDecrypted, final int appID) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        return SteamEncryptedAppTicketNative.isTicketForApp(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining(), appID);
    }
    
    public int getTicketIssueTime(final ByteBuffer ticketDecrypted) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        return SteamEncryptedAppTicketNative.getTicketIssueTime(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining());
    }
    
    public SteamID getTicketSteamID(final ByteBuffer ticketDecrypted) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        return new SteamID(SteamEncryptedAppTicketNative.getTicketSteamID(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining()));
    }
    
    public int getTicketAppID(final ByteBuffer ticketDecrypted) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        return SteamEncryptedAppTicketNative.getTicketAppID(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining());
    }
    
    public boolean userOwnsAppInTicket(final ByteBuffer ticketDecrypted, final int appID) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        return SteamEncryptedAppTicketNative.userOwnsAppInTicket(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining(), appID);
    }
    
    public boolean userIsVacBanned(final ByteBuffer ticketDecrypted) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        return SteamEncryptedAppTicketNative.userIsVacBanned(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining());
    }
    
    public int getUserVariableData(final ByteBuffer ticketDecrypted, final ByteBuffer userData) throws SteamException {
        this.checkBuffer(ticketDecrypted);
        this.checkBuffer(userData);
        return SteamEncryptedAppTicketNative.getUserVariableData(ticketDecrypted, ticketDecrypted.position(), ticketDecrypted.remaining(), userData, userData.position(), userData.remaining());
    }
}
