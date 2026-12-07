package com.yunke.repository.db.dao;
public interface AssociateFriendsDao {

    public abstract void associateFriendsDelete(com.yunke.repository.db.table.AssociateFriendsModel p0);

    public abstract void associateFriendsDeleteByPushComplete();

    public abstract long associateFriendsInsert(com.yunke.repository.db.table.AssociateFriendsModel p0);

    public abstract varargs void associateFriendsInsert(com.yunke.repository.db.table.AssociateFriendsModel[] p0);

    public abstract com.yunke.repository.db.table.AssociateFriendsModel associateFriendsQueryNotPush();
}
