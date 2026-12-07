package com.yunke.repository.db.dao;
public final class PhoneAddressBookDao_Impl implements com.yunke.repository.db.dao.PhoneAddressBookDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfPhoneAddressBookModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfPhoneAddressBookQueryDelete;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfPhoneAddressBookQueryUpdate;

    public PhoneAddressBookDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfPhoneAddressBookModel = new com.yunke.repository.db.dao.PhoneAddressBookDao_Impl$1(this, p2);
        this.__preparedStmtOfPhoneAddressBookQueryDelete = new com.yunke.repository.db.dao.PhoneAddressBookDao_Impl$2(this, p2);
        this.__preparedStmtOfPhoneAddressBookQueryUpdate = new com.yunke.repository.db.dao.PhoneAddressBookDao_Impl$3(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.PhoneAddressBookDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public java.util.List getAllPhones()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT phone FROM phone_address_book_table", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v1_1) {
            v2_2.close();
            v0_1.release();
            throw v1_1;
        }
        while (v2_2.moveToNext()) {
            String v5_3;
            if (!v2_2.isNull(0)) {
                v5_3 = v2_2.getString(0);
            } else {
                v5_3 = 0;
            }
            v4_1.add(v5_3);
        }
        v2_2.close();
        v0_1.release();
        return v4_1;
    }

    public long phoneAddressBookInsert(com.yunke.repository.db.table.PhoneAddressBookModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfPhoneAddressBookModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public void phoneAddressBookInsertBatch(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPhoneAddressBookModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int phoneAddressBookQueryDelete(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfPhoneAddressBookQueryDelete.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfPhoneAddressBookQueryDelete.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfPhoneAddressBookQueryDelete.release(v0_2);
            throw v3_2;
        }
    }

    public java.util.List phoneAddressBookQueryIsAdd(int p10, int p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from phone_address_book_table where state!=0  order by createTime desc  limit ? offset ?", 2);
        v0_1.bindLong(1, ((long) p10));
        v0_1.bindLong(2, ((long) p11));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v10_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v11_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "phone");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "name");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "state");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "createTime");
            java.util.ArrayList v5_1 = new java.util.ArrayList(v10_2.getCount());
        } catch (Throwable v11_4) {
            v10_2.close();
            v0_1.release();
            throw v11_4;
        }
        while (v10_2.moveToNext()) {
            java.util.Date v7_1;
            com.yunke.repository.db.table.PhoneAddressBookModel v6_3 = new com.yunke.repository.db.table.PhoneAddressBookModel();
            if (!v10_2.isNull(v11_3)) {
                v7_1 = v10_2.getString(v11_3);
            } else {
                v7_1 = 0;
            }
            java.util.Date v7_3;
            v6_3.setPhone(v7_1);
            if (!v10_2.isNull(v2_1)) {
                v7_3 = v10_2.getString(v2_1);
            } else {
                v7_3 = 0;
            }
            java.util.Date v7_7;
            v6_3.setName(v7_3);
            v6_3.setState(v10_2.getInt(v3_1));
            if (!v10_2.isNull(v4_1)) {
                v7_7 = Long.valueOf(v10_2.getLong(v4_1));
            } else {
                v7_7 = 0;
            }
            v6_3.setCreateTime(this.__dataConverters.fromTimestamp(v7_7));
            v5_1.add(v6_3);
        }
        v10_2.close();
        v0_1.release();
        return v5_1;
    }

    public java.util.List phoneAddressBookQueryNotAdd(int p10, int p11)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from phone_address_book_table where state=0  order by createTime desc  limit ? offset ?", 2);
        v0_1.bindLong(1, ((long) p10));
        v0_1.bindLong(2, ((long) p11));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v10_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v11_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "phone");
            int v2_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "name");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "state");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v10_2, "createTime");
            java.util.ArrayList v5_1 = new java.util.ArrayList(v10_2.getCount());
        } catch (Throwable v11_4) {
            v10_2.close();
            v0_1.release();
            throw v11_4;
        }
        while (v10_2.moveToNext()) {
            java.util.Date v7_1;
            com.yunke.repository.db.table.PhoneAddressBookModel v6_3 = new com.yunke.repository.db.table.PhoneAddressBookModel();
            if (!v10_2.isNull(v11_3)) {
                v7_1 = v10_2.getString(v11_3);
            } else {
                v7_1 = 0;
            }
            java.util.Date v7_3;
            v6_3.setPhone(v7_1);
            if (!v10_2.isNull(v2_1)) {
                v7_3 = v10_2.getString(v2_1);
            } else {
                v7_3 = 0;
            }
            java.util.Date v7_7;
            v6_3.setName(v7_3);
            v6_3.setState(v10_2.getInt(v3_1));
            if (!v10_2.isNull(v4_1)) {
                v7_7 = Long.valueOf(v10_2.getLong(v4_1));
            } else {
                v7_7 = 0;
            }
            v6_3.setCreateTime(this.__dataConverters.fromTimestamp(v7_7));
            v5_1.add(v6_3);
        }
        v10_2.close();
        v0_1.release();
        return v5_1;
    }

    public com.yunke.repository.db.table.PhoneAddressBookModel phoneAddressBookQueryPhone(String p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select * from phone_address_book_table where phone=?", 1);
        if (p9 != null) {
            v0_1.bindString(1, p9);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.PhoneAddressBookModel v2 = 0;
        android.database.Cursor v9_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.Date v1_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "phone");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "name");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "state");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "createTime");
        } catch (java.util.Date v1_10) {
            v9_1.close();
            v0_1.release();
            throw v1_10;
        }
        if (v9_1.moveToFirst()) {
            java.util.Date v1_4;
            com.yunke.repository.db.table.PhoneAddressBookModel v6_2 = new com.yunke.repository.db.table.PhoneAddressBookModel();
            if (!v9_1.isNull(v1_3)) {
                v1_4 = v9_1.getString(v1_3);
            } else {
                v1_4 = 0;
            }
            java.util.Date v1_6;
            v6_2.setPhone(v1_4);
            if (!v9_1.isNull(v3_1)) {
                v1_6 = v9_1.getString(v3_1);
            } else {
                v1_6 = 0;
            }
            v6_2.setName(v1_6);
            v6_2.setState(v9_1.getInt(v4_1));
            if (!v9_1.isNull(v5_1)) {
                v2 = Long.valueOf(v9_1.getLong(v5_1));
            } else {
            }
            v6_2.setCreateTime(this.__dataConverters.fromTimestamp(v2));
            v2 = v6_2;
        }
        v9_1.close();
        v0_1.release();
        return v2;
    }

    public void phoneAddressBookQueryUpdate(int p5, String p6, java.util.Date p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfPhoneAddressBookQueryUpdate.acquire();
        v0_2.bindLong(1, ((long) p5));
        Throwable v5_1 = this.__dataConverters.dateToTimestamp(p7);
        if (v5_1 != null) {
            v0_2.bindLong(2, v5_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfPhoneAddressBookQueryUpdate.release(v0_2);
            return;
        } catch (Throwable v5_7) {
            this.__db.endTransaction();
            this.__preparedStmtOfPhoneAddressBookQueryUpdate.release(v0_2);
            throw v5_7;
        }
    }
}
