package com.yunke.repository.db.dao;
public interface PhoneAddressBookDao {

    public abstract java.util.List getAllPhones();

    public abstract long phoneAddressBookInsert(com.yunke.repository.db.table.PhoneAddressBookModel p0);

    public abstract void phoneAddressBookInsertBatch(java.util.List p0);

    public abstract int phoneAddressBookQueryDelete(String p0);

    public abstract java.util.List phoneAddressBookQueryIsAdd(int p0, int p1);

    public abstract java.util.List phoneAddressBookQueryNotAdd(int p0, int p1);

    public abstract com.yunke.repository.db.table.PhoneAddressBookModel phoneAddressBookQueryPhone(String p0);

    public abstract void phoneAddressBookQueryUpdate(int p0, String p1, java.util.Date p2);
}
