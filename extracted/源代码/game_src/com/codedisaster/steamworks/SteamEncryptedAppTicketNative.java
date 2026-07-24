// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

class SteamEncryptedAppTicketNative
{
    static native boolean decryptTicket(final ByteBuffer p0, final int p1, final int p2, final ByteBuffer p3, final int p4, final int p5, final byte[] p6, final int p7, final int[] p8);
    
    static native boolean isTicketForApp(final ByteBuffer p0, final int p1, final int p2, final int p3);
    
    static native int getTicketIssueTime(final ByteBuffer p0, final int p1, final int p2);
    
    static native long getTicketSteamID(final ByteBuffer p0, final int p1, final int p2);
    
    static native int getTicketAppID(final ByteBuffer p0, final int p1, final int p2);
    
    static native boolean userOwnsAppInTicket(final ByteBuffer p0, final int p1, final int p2, final int p3);
    
    static native boolean userIsVacBanned(final ByteBuffer p0, final int p1, final int p2);
    
    static native int getUserVariableData(final ByteBuffer p0, final int p1, final int p2, final ByteBuffer p3, final int p4, final int p5);
}
