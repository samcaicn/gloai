package com.yunke.repository.db.dao;
public interface TaskTiktokAddFriendsDao {

    public abstract long taskTiktokAddFriendInsert(com.yunke.repository.db.table.TaskTiktokAddFriendsModel p0);

    public abstract com.yunke.repository.db.table.TaskTiktokAddFriendsModel taskTiktokAddFriendPushState();

    public abstract void taskTiktokDelete(String p0);
}
