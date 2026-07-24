// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

class SteamUserCallbackAdapter extends SteamCallbackAdapter<SteamUserCallback>
{
    SteamUserCallbackAdapter(final SteamUserCallback callback) {
        super(callback);
    }
    
    void onValidateAuthTicket(final long steamID, final int authSessionResponse, final long ownerSteamID) {
        ((SteamUserCallback)this.callback).onValidateAuthTicket(new SteamID(steamID), SteamAuth.AuthSessionResponse.byOrdinal(authSessionResponse), new SteamID(ownerSteamID));
    }
    
    void onMicroTxnAuthorization(final int appID, final long orderID, final boolean authorized) {
        ((SteamUserCallback)this.callback).onMicroTxnAuthorization(appID, orderID, authorized);
    }
    
    void onEncryptedAppTicket(final int result) {
        ((SteamUserCallback)this.callback).onEncryptedAppTicket(SteamResult.byValue(result));
    }
}
