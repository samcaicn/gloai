package com.yunke.repository.db.dao;
public interface AddressBookFriendDao {

    public abstract void addressBookFriendDelete();

    public abstract void addressBookFriendDelete(String p0, String p1);

    public abstract long addressBookFriendInsert(com.yunke.repository.db.table.AddressBookFriendModel p0);

    public abstract varargs void addressBookFriendInsert(com.yunke.repository.db.table.AddressBookFriendModel[] p0);

    public abstract com.yunke.repository.db.table.AddressBookFriendModel addressBookFriendQuery(String p0, String p1);

    public abstract androidx.lifecycle.LiveData addressBookFriendQueryAll();

    public abstract com.yunke.repository.db.table.AddressBookFriendModel addressBookInfoQuery(String p0, String p1);

    public abstract int addressBookUpdateInfo(String p0, String p1, String p2);
}
