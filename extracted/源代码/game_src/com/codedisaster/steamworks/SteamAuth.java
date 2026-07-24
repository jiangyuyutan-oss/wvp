// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

public class SteamAuth
{
    public enum BeginAuthSessionResult
    {
        OK, 
        InvalidTicket, 
        DuplicateRequest, 
        InvalidVersion, 
        GameMismatch, 
        ExpiredTicket;
        
        private static final BeginAuthSessionResult[] values;
        
        static BeginAuthSessionResult byOrdinal(final int authSessionResponse) {
            return BeginAuthSessionResult.values[authSessionResponse];
        }
        
        static {
            values = values();
        }
    }
    
    public enum AuthSessionResponse
    {
        OK, 
        UserNotConnectedToSteam, 
        NoLicenseOrExpired, 
        VACBanned, 
        LoggedInElseWhere, 
        VACCheckTimedOut, 
        AuthTicketCanceled, 
        AuthTicketInvalidAlreadyUsed, 
        AuthTicketInvalid, 
        PublisherIssuedBan;
        
        private static final AuthSessionResponse[] values;
        
        static AuthSessionResponse byOrdinal(final int authSessionResponse) {
            return AuthSessionResponse.values[authSessionResponse];
        }
        
        static {
            values = values();
        }
    }
    
    public enum UserHasLicenseForAppResult
    {
        HasLicense, 
        DoesNotHaveLicense, 
        NoAuth;
        
        private static final UserHasLicenseForAppResult[] values;
        
        static UserHasLicenseForAppResult byOrdinal(final int result) {
            return UserHasLicenseForAppResult.values[result];
        }
        
        static {
            values = values();
        }
    }
}
