package com.yunke.repository.db.dao;
public final class AddressBookFriendDao_Impl implements com.yunke.repository.db.dao.AddressBookFriendDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAddressBookFriendModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAddressBookFriendModel_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAddressBookFriendDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAddressBookFriendDelete_1;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAddressBookUpdateInfo;

    public AddressBookFriendDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfAddressBookFriendModel = new com.yunke.repository.db.dao.AddressBookFriendDao_Impl$1(this, p2);
        this.__insertionAdapterOfAddressBookFriendModel_1 = new com.yunke.repository.db.dao.AddressBookFriendDao_Impl$2(this, p2);
        this.__preparedStmtOfAddressBookFriendDelete = new com.yunke.repository.db.dao.AddressBookFriendDao_Impl$3(this, p2);
        this.__preparedStmtOfAddressBookFriendDelete_1 = new com.yunke.repository.db.dao.AddressBookFriendDao_Impl$4(this, p2);
        this.__preparedStmtOfAddressBookUpdateInfo = new com.yunke.repository.db.dao.AddressBookFriendDao_Impl$5(this, p2);
        return;
    }

    static bridge synthetic androidx.room.RoomDatabase a(com.yunke.repository.db.dao.AddressBookFriendDao_Impl p0)
    {
        return p0.__db;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void addressBookFriendDelete()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAddressBookFriendDelete_1.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAddressBookFriendDelete_1.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfAddressBookFriendDelete_1.release(v0_2);
            throw v1_2;
        }
    }

    public void addressBookFriendDelete(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAddressBookFriendDelete.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAddressBookFriendDelete.release(v0_2);
            return;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfAddressBookFriendDelete.release(v0_2);
            throw v3_5;
        }
    }

    public long addressBookFriendInsert(com.yunke.repository.db.table.AddressBookFriendModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAddressBookFriendModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public varargs void addressBookFriendInsert(com.yunke.repository.db.table.AddressBookFriendModel[] p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAddressBookFriendModel_1.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.AddressBookFriendModel addressBookFriendQuery(String p10, String p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from address_book_friend_table where friendNickName=? and friendPhoneRemark=?", 2);
        if (p10 != null) {
            v0_1.bindString(1, p10);
        } else {
            v0_1.bindNull(1);
        }
        if (p11) {
            v0_1.bindString(2, p11);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.AddressBookFriendModel v1_1 = 0;
        android.database.Cursor v10_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            boolean v11_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "id");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendNickName");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendArea");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendRemark");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendSex");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendPhoneRemark");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "avatarLocalPath");
        } catch (boolean v11_15) {
            v10_3.close();
            v0_1.release();
            throw v11_15;
        }
        if (v10_3.moveToFirst()) {
            boolean v11_6;
            com.yunke.repository.db.table.AddressBookFriendModel v8_2 = new com.yunke.repository.db.table.AddressBookFriendModel();
            v8_2.setId(v10_3.getInt(v11_3));
            if (!v10_3.isNull(v2_1)) {
                v11_6 = v10_3.getString(v2_1);
            } else {
                v11_6 = 0;
            }
            boolean v11_8;
            v8_2.setFriendNickName(v11_6);
            if (!v10_3.isNull(v3_1)) {
                v11_8 = v10_3.getString(v3_1);
            } else {
                v11_8 = 0;
            }
            boolean v11_10;
            v8_2.setFriendArea(v11_8);
            if (!v10_3.isNull(v4_1)) {
                v11_10 = v10_3.getString(v4_1);
            } else {
                v11_10 = 0;
            }
            boolean v11_13;
            v8_2.setFriendRemark(v11_10);
            v8_2.setFriendSex(v10_3.getInt(v5_1));
            if (!v10_3.isNull(v6_1)) {
                v11_13 = v10_3.getString(v6_1);
            } else {
                v11_13 = 0;
            }
            v8_2.setFriendPhoneRemark(v11_13);
            if (!v10_3.isNull(v7_1)) {
                v1_1 = v10_3.getString(v7_1);
            } else {
            }
            v8_2.setAvatarLocalPath(v1_1);
            v1_1 = v8_2;
        }
        v10_3.close();
        v0_1.release();
        return v1_1;
    }

    public androidx.lifecycle.LiveData addressBookFriendQueryAll()
    {
        return this.__db.getInvalidationTracker().createLiveData(new String[] {"address_book_friend_table"}), 0, new com.yunke.repository.db.dao.AddressBookFriendDao_Impl$6(this, androidx.room.RoomSQLiteQuery.acquire("select `address_book_friend_table`.`id` AS `id`, `address_book_friend_table`.`friendNickName` AS `friendNickName`, `address_book_friend_table`.`friendArea` AS `friendArea`, `address_book_friend_table`.`friendRemark` AS `friendRemark`, `address_book_friend_table`.`friendSex` AS `friendSex`, `address_book_friend_table`.`friendPhoneRemark` AS `friendPhoneRemark`, `address_book_friend_table`.`avatarLocalPath` AS `avatarLocalPath` from address_book_friend_table", 0)));
    }

    public com.yunke.repository.db.table.AddressBookFriendModel addressBookInfoQuery(String p10, String p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from address_book_friend_table where friendPhoneRemark=? and friendNickName=?", 2);
        if (p10 != null) {
            v0_1.bindString(1, p10);
        } else {
            v0_1.bindNull(1);
        }
        if (p11) {
            v0_1.bindString(2, p11);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.AddressBookFriendModel v1_1 = 0;
        android.database.Cursor v10_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            boolean v11_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "id");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendNickName");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendArea");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendRemark");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendSex");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "friendPhoneRemark");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_3, "avatarLocalPath");
        } catch (boolean v11_15) {
            v10_3.close();
            v0_1.release();
            throw v11_15;
        }
        if (v10_3.moveToFirst()) {
            boolean v11_6;
            com.yunke.repository.db.table.AddressBookFriendModel v8_2 = new com.yunke.repository.db.table.AddressBookFriendModel();
            v8_2.setId(v10_3.getInt(v11_3));
            if (!v10_3.isNull(v2_1)) {
                v11_6 = v10_3.getString(v2_1);
            } else {
                v11_6 = 0;
            }
            boolean v11_8;
            v8_2.setFriendNickName(v11_6);
            if (!v10_3.isNull(v3_1)) {
                v11_8 = v10_3.getString(v3_1);
            } else {
                v11_8 = 0;
            }
            boolean v11_10;
            v8_2.setFriendArea(v11_8);
            if (!v10_3.isNull(v4_1)) {
                v11_10 = v10_3.getString(v4_1);
            } else {
                v11_10 = 0;
            }
            boolean v11_13;
            v8_2.setFriendRemark(v11_10);
            v8_2.setFriendSex(v10_3.getInt(v5_1));
            if (!v10_3.isNull(v6_1)) {
                v11_13 = v10_3.getString(v6_1);
            } else {
                v11_13 = 0;
            }
            v8_2.setFriendPhoneRemark(v11_13);
            if (!v10_3.isNull(v7_1)) {
                v1_1 = v10_3.getString(v7_1);
            } else {
            }
            v8_2.setAvatarLocalPath(v1_1);
            v1_1 = v8_2;
        }
        v10_3.close();
        v0_1.release();
        return v1_1;
    }

    public int addressBookUpdateInfo(String p3, String p4, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAddressBookUpdateInfo.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        if (p5 != null) {
            v0_2.bindString(3, p5);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAddressBookUpdateInfo.release(v0_2);
            return v3_3;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfAddressBookUpdateInfo.release(v0_2);
            throw v3_4;
        }
    }
}
