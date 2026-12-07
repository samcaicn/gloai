package com.yunke.repository.db.dao;
public interface AutoSendFriendsDao {

    public abstract long autoSendFriendsInsert(com.yunke.repository.db.table.AutoSendFriendsModel p0);

    public abstract com.yunke.repository.db.table.AutoSendFriendsModel autoSendFriendsQueryFriend(String p0, String p1);

    public abstract int autoSendFriendsUpdateFriend(String p0, java.util.Date p1, String p2);
}
