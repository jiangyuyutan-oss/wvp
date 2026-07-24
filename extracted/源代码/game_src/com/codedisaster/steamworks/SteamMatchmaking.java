// 
// Decompiled by Procyon v0.6-prerelease
// 

package com.codedisaster.steamworks;

import java.nio.ByteBuffer;

public class SteamMatchmaking extends SteamInterface
{
    public SteamMatchmaking(final SteamMatchmakingCallback callback) {
        super(SteamAPI.getSteamMatchmakingPointer(), createCallback(new SteamMatchmakingCallbackAdapter(callback)));
    }
    
    public int getFavoriteGameCount() {
        return getFavoriteGameCount(this.pointer);
    }
    
    public boolean getFavoriteGame(final int game, final int[] appID, final int[] ip, final short[] connPort, final short[] queryPort, final int[] flags, final int[] lastPlayedOnServer) {
        return getFavoriteGame(this.pointer, game, appID, ip, connPort, queryPort, flags, lastPlayedOnServer);
    }
    
    public int addFavoriteGame(final int appID, final int ip, final short connPort, final short queryPort, final int flags, final int lastPlayedOnServer) {
        return addFavoriteGame(this.pointer, appID, ip, connPort, queryPort, flags, lastPlayedOnServer);
    }
    
    public boolean removeFavoriteGame(final int appID, final int ip, final short connPort, final short queryPort, final int flags) {
        return removeFavoriteGame(this.pointer, appID, ip, connPort, queryPort, flags);
    }
    
    public SteamAPICall requestLobbyList() {
        return new SteamAPICall(requestLobbyList(this.pointer, this.callback));
    }
    
    public void addRequestLobbyListStringFilter(final String keyToMatch, final String valueToMatch, final LobbyComparison comparisonType) {
        addRequestLobbyListStringFilter(this.pointer, keyToMatch, valueToMatch, comparisonType.value);
    }
    
    public void addRequestLobbyListNumericalFilter(final String keyToMatch, final int valueToMatch, final LobbyComparison comparisonType) {
        addRequestLobbyListNumericalFilter(this.pointer, keyToMatch, valueToMatch, comparisonType.value);
    }
    
    public void addRequestLobbyListNearValueFilter(final String keyToMatch, final int valueToBeCloseTo) {
        addRequestLobbyListNearValueFilter(this.pointer, keyToMatch, valueToBeCloseTo);
    }
    
    public void addRequestLobbyListFilterSlotsAvailable(final int slotsAvailable) {
        addRequestLobbyListFilterSlotsAvailable(this.pointer, slotsAvailable);
    }
    
    public void addRequestLobbyListDistanceFilter(final LobbyDistanceFilter lobbyDistanceFilter) {
        addRequestLobbyListDistanceFilter(this.pointer, lobbyDistanceFilter.ordinal());
    }
    
    public void addRequestLobbyListResultCountFilter(final int maxResults) {
        addRequestLobbyListResultCountFilter(this.pointer, maxResults);
    }
    
    public void addRequestLobbyListCompatibleMembersFilter(final SteamID steamIDLobby) {
        addRequestLobbyListCompatibleMembersFilter(this.pointer, steamIDLobby.handle);
    }
    
    public SteamID getLobbyByIndex(final int lobby) {
        return new SteamID(getLobbyByIndex(this.pointer, lobby));
    }
    
    public SteamAPICall createLobby(final LobbyType lobbyType, final int maxMembers) {
        return new SteamAPICall(createLobby(this.pointer, this.callback, lobbyType.ordinal(), maxMembers));
    }
    
    public SteamAPICall joinLobby(final SteamID steamIDLobby) {
        return new SteamAPICall(joinLobby(this.pointer, this.callback, steamIDLobby.handle));
    }
    
    public void leaveLobby(final SteamID steamIDLobby) {
        leaveLobby(this.pointer, steamIDLobby.handle);
    }
    
    public boolean inviteUserToLobby(final SteamID steamIDLobby, final SteamID steamIDInvitee) {
        return inviteUserToLobby(this.pointer, steamIDLobby.handle, steamIDInvitee.handle);
    }
    
    public int getNumLobbyMembers(final SteamID steamIDLobby) {
        return getNumLobbyMembers(this.pointer, steamIDLobby.handle);
    }
    
    public SteamID getLobbyMemberByIndex(final SteamID steamIDLobby, final int memberIndex) {
        return new SteamID(getLobbyMemberByIndex(this.pointer, steamIDLobby.handle, memberIndex));
    }
    
    public String getLobbyData(final SteamID steamIDLobby, final String key) {
        return getLobbyData(this.pointer, steamIDLobby.handle, key);
    }
    
    public boolean setLobbyData(final SteamID steamIDLobby, final String key, final String value) {
        return setLobbyData(this.pointer, steamIDLobby.handle, key, value);
    }
    
    public boolean setLobbyData(final SteamID steamIDLobby, final SteamMatchmakingKeyValuePair keyValuePair) {
        return setLobbyData(this.pointer, steamIDLobby.handle, keyValuePair.getKey(), keyValuePair.getValue());
    }
    
    public String getLobbyMemberData(final SteamID steamIDLobby, final SteamID steamIDUser, final String key) {
        return getLobbyMemberData(this.pointer, steamIDLobby.handle, steamIDUser.handle, key);
    }
    
    public void setLobbyMemberData(final SteamID steamIDLobby, final String key, final String value) {
        setLobbyMemberData(this.pointer, steamIDLobby.handle, key, value);
    }
    
    public void setLobbyMemberData(final SteamID steamIDLobby, final SteamMatchmakingKeyValuePair keyValuePair) {
        setLobbyMemberData(this.pointer, steamIDLobby.handle, keyValuePair.getKey(), keyValuePair.getValue());
    }
    
    public int getLobbyDataCount(final SteamID steamIDLobby) {
        return getLobbyDataCount(this.pointer, steamIDLobby.handle);
    }
    
    public boolean getLobbyDataByIndex(final SteamID steamIDLobby, final int lobbyDataIndex, final SteamMatchmakingKeyValuePair keyValuePair) {
        return getLobbyDataByIndex(this.pointer, steamIDLobby.handle, lobbyDataIndex, keyValuePair);
    }
    
    public boolean deleteLobbyData(final SteamID steamIDLobby, final String key) {
        return deleteLobbyData(this.pointer, steamIDLobby.handle, key);
    }
    
    public boolean sendLobbyChatMsg(final SteamID steamIDLobby, final ByteBuffer data) throws SteamException {
        if (!data.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        return sendLobbyChatMsg(this.pointer, steamIDLobby.handle, data, data.position(), data.remaining());
    }
    
    public boolean sendLobbyChatMsg(final SteamID steamIDLobby, final String data) {
        return sendLobbyChatMsg(this.pointer, steamIDLobby.handle, data);
    }
    
    public int getLobbyChatEntry(final SteamID steamIDLobby, final int chatID, final ChatEntry chatEntry, final ByteBuffer dest) throws SteamException {
        if (!dest.isDirect()) {
            throw new SteamException("Direct buffer required!");
        }
        return getLobbyChatEntry(this.pointer, steamIDLobby.handle, chatID, chatEntry, dest, dest.position(), dest.remaining());
    }
    
    public boolean requestLobbyData(final SteamID steamIDLobby) {
        return requestLobbyData(this.pointer, steamIDLobby.handle);
    }
    
    public void setLobbyGameServer(final SteamID steamIDLobby, final int gameServerIP, final short gameServerPort, final SteamID steamIDGameServer) {
        setLobbyGameServer(this.pointer, steamIDLobby.handle, gameServerIP, gameServerPort, steamIDGameServer.handle);
    }
    
    public boolean getLobbyGameServer(final SteamID steamIDLobby, final int[] gameServerIP, final short[] gameServerPort, final SteamID steamIDGameServer) {
        final long[] id = { 0L };
        if (getLobbyGameServer(this.pointer, steamIDLobby.handle, gameServerIP, gameServerPort, id)) {
            steamIDGameServer.handle = id[0];
            return true;
        }
        return false;
    }
    
    public boolean setLobbyMemberLimit(final SteamID steamIDLobby, final int maxMembers) {
        return setLobbyMemberLimit(this.pointer, steamIDLobby.handle, maxMembers);
    }
    
    public int getLobbyMemberLimit(final SteamID steamIDLobby) {
        return getLobbyMemberLimit(this.pointer, steamIDLobby.handle);
    }
    
    public boolean setLobbyType(final SteamID steamIDLobby, final LobbyType lobbyType) {
        return setLobbyType(this.pointer, steamIDLobby.handle, lobbyType.ordinal());
    }
    
    public boolean setLobbyJoinable(final SteamID steamIDLobby, final boolean joinable) {
        return setLobbyJoinable(this.pointer, steamIDLobby.handle, joinable);
    }
    
    public SteamID getLobbyOwner(final SteamID steamIDLobby) {
        return new SteamID(getLobbyOwner(this.pointer, steamIDLobby.handle));
    }
    
    public boolean setLobbyOwner(final SteamID steamIDLobby, final SteamID steamIDNewOwner) {
        return setLobbyOwner(this.pointer, steamIDLobby.handle, steamIDNewOwner.handle);
    }
    
    public boolean setLinkedLobby(final SteamID steamIDLobby, final SteamID steamIDLobbyDependent) {
        return setLinkedLobby(this.pointer, steamIDLobby.handle, steamIDLobbyDependent.handle);
    }
    
    private static native long createCallback(final SteamMatchmakingCallbackAdapter p0);
    
    private static native int getFavoriteGameCount(final long p0);
    
    private static native boolean getFavoriteGame(final long p0, final int p1, final int[] p2, final int[] p3, final short[] p4, final short[] p5, final int[] p6, final int[] p7);
    
    private static native int addFavoriteGame(final long p0, final int p1, final int p2, final short p3, final short p4, final int p5, final int p6);
    
    private static native boolean removeFavoriteGame(final long p0, final int p1, final int p2, final short p3, final short p4, final int p5);
    
    private static native long requestLobbyList(final long p0, final long p1);
    
    private static native void addRequestLobbyListStringFilter(final long p0, final String p1, final String p2, final int p3);
    
    private static native void addRequestLobbyListNumericalFilter(final long p0, final String p1, final int p2, final int p3);
    
    private static native void addRequestLobbyListNearValueFilter(final long p0, final String p1, final int p2);
    
    private static native void addRequestLobbyListFilterSlotsAvailable(final long p0, final int p1);
    
    private static native void addRequestLobbyListDistanceFilter(final long p0, final int p1);
    
    private static native void addRequestLobbyListResultCountFilter(final long p0, final int p1);
    
    private static native void addRequestLobbyListCompatibleMembersFilter(final long p0, final long p1);
    
    private static native long getLobbyByIndex(final long p0, final int p1);
    
    private static native long createLobby(final long p0, final long p1, final int p2, final int p3);
    
    private static native long joinLobby(final long p0, final long p1, final long p2);
    
    private static native void leaveLobby(final long p0, final long p1);
    
    private static native boolean inviteUserToLobby(final long p0, final long p1, final long p2);
    
    private static native int getNumLobbyMembers(final long p0, final long p1);
    
    private static native long getLobbyMemberByIndex(final long p0, final long p1, final int p2);
    
    private static native String getLobbyData(final long p0, final long p1, final String p2);
    
    private static native boolean setLobbyData(final long p0, final long p1, final String p2, final String p3);
    
    private static native String getLobbyMemberData(final long p0, final long p1, final long p2, final String p3);
    
    private static native void setLobbyMemberData(final long p0, final long p1, final String p2, final String p3);
    
    private static native int getLobbyDataCount(final long p0, final long p1);
    
    private static native boolean getLobbyDataByIndex(final long p0, final long p1, final int p2, final SteamMatchmakingKeyValuePair p3);
    
    private static native boolean deleteLobbyData(final long p0, final long p1, final String p2);
    
    private static native boolean sendLobbyChatMsg(final long p0, final long p1, final ByteBuffer p2, final int p3, final int p4);
    
    private static native boolean sendLobbyChatMsg(final long p0, final long p1, final String p2);
    
    private static native int getLobbyChatEntry(final long p0, final long p1, final int p2, final ChatEntry p3, final ByteBuffer p4, final int p5, final int p6);
    
    private static native boolean requestLobbyData(final long p0, final long p1);
    
    private static native void setLobbyGameServer(final long p0, final long p1, final int p2, final short p3, final long p4);
    
    private static native boolean getLobbyGameServer(final long p0, final long p1, final int[] p2, final short[] p3, final long[] p4);
    
    private static native boolean setLobbyMemberLimit(final long p0, final long p1, final int p2);
    
    private static native int getLobbyMemberLimit(final long p0, final long p1);
    
    private static native boolean setLobbyType(final long p0, final long p1, final int p2);
    
    private static native boolean setLobbyJoinable(final long p0, final long p1, final boolean p2);
    
    private static native long getLobbyOwner(final long p0, final long p1);
    
    private static native boolean setLobbyOwner(final long p0, final long p1, final long p2);
    
    private static native boolean setLinkedLobby(final long p0, final long p1, final long p2);
    
    public enum LobbyType
    {
        Private, 
        FriendsOnly, 
        Public, 
        Invisible;
    }
    
    public enum LobbyComparison
    {
        EqualToOrLessThan(-2), 
        LessThan(-1), 
        Equal(0), 
        GreaterThan(1), 
        EqualToOrGreaterThan(2), 
        NotEqual(3);
        
        private final int value;
        
        private LobbyComparison(final int value) {
            this.value = value;
        }
    }
    
    public enum LobbyDistanceFilter
    {
        Close, 
        Default, 
        Far, 
        Worldwide;
    }
    
    public enum ChatRoomEnterResponse
    {
        Success(1), 
        DoesntExist(2), 
        NotAllowed(3), 
        Full(4), 
        Error(5), 
        Banned(6), 
        Limited(7), 
        ClanDisabled(8), 
        CommunityBan(9), 
        MemberBlockedYou(10), 
        YouBlockedMember(11), 
        RatelimitExceeded(15);
        
        private final int code;
        private static final ChatRoomEnterResponse[] values;
        
        private ChatRoomEnterResponse(final int code) {
            this.code = code;
        }
        
        static ChatRoomEnterResponse byCode(final int code) {
            for (final ChatRoomEnterResponse value : ChatRoomEnterResponse.values) {
                if (value.code == code) {
                    return value;
                }
            }
            return ChatRoomEnterResponse.Error;
        }
        
        static {
            values = values();
        }
    }
    
    public enum ChatMemberStateChange
    {
        Entered(1), 
        Left(2), 
        Disconnected(4), 
        Kicked(8), 
        Banned(16);
        
        private final int bits;
        
        private ChatMemberStateChange(final int bits) {
            this.bits = bits;
        }
        
        static boolean isSet(final ChatMemberStateChange value, final int bitMask) {
            return (value.bits & bitMask) == value.bits;
        }
    }
    
    public enum ChatEntryType
    {
        Invalid(0), 
        ChatMsg(1), 
        Typing(2), 
        InviteGame(3), 
        Emote(4), 
        LeftConversation(6), 
        Entered(7), 
        WasKicked(8), 
        WasBanned(9), 
        Disconnected(10), 
        HistoricalChat(11), 
        Reserved1(12), 
        Reserved2(13), 
        LinkBlocked(14);
        
        private final int code;
        private static final ChatEntryType[] values;
        
        private ChatEntryType(final int code) {
            this.code = code;
        }
        
        static ChatEntryType byCode(final int code) {
            for (final ChatEntryType value : ChatEntryType.values) {
                if (value.code == code) {
                    return value;
                }
            }
            return ChatEntryType.Invalid;
        }
        
        static {
            values = values();
        }
    }
    
    public static class ChatEntry
    {
        private long steamIDUser;
        private int chatEntryType;
        
        public SteamID getSteamIDUser() {
            return new SteamID(this.steamIDUser);
        }
        
        public ChatEntryType getChatEntryType() {
            return ChatEntryType.byCode(this.chatEntryType);
        }
    }
}
