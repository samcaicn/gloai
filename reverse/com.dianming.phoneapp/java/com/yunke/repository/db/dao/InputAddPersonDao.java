package com.yunke.repository.db.dao;
public interface InputAddPersonDao {

    public abstract void inputAddPersonInsert(com.yunke.repository.db.table.InputAddPersonModel p0);

    public abstract void inputAddPersonInsertAll(java.util.List p0);

    public abstract java.util.List inputAddPersonQueryAddedState(String p0, int p1, int p2);

    public abstract int inputAddPersonQueryDelete(String p0, java.util.List p1);

    public abstract com.yunke.repository.db.table.InputAddPersonModel inputAddPersonQueryFriend(String p0, String p1);

    public abstract java.util.List inputAddPersonQueryFriendAll(String p0);

    public abstract java.util.List inputAddPersonQueryNotAddedState(String p0, int p1, int p2);

    public abstract int inputAddPersonQueryState(int p0, java.util.Date p1, String p2, String p3);
}
