package com.yunke.repository.db.dao;
public final class AutoReplyKeysDao_Impl implements com.yunke.repository.db.dao.AutoReplyKeysDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfAutoReplyKeysModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAutoReplyKeysDelete;

    public AutoReplyKeysDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfAutoReplyKeysModel = new com.yunke.repository.db.dao.AutoReplyKeysDao_Impl$1(this, p2);
        this.__preparedStmtOfAutoReplyKeysDelete = new com.yunke.repository.db.dao.AutoReplyKeysDao_Impl$2(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.AutoReplyKeysDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public java.util.List autoReplyKeys(String p20, String p21, long p22, String p24)
    {
        androidx.room.RoomSQLiteQuery v6_1 = androidx.room.RoomSQLiteQuery.acquire("select g.id,g.pid,k.matchModel,k.`key`,g.suffix,GROUP_CONCAT(m.message) as message from auto_reply_keys_table k  LEFT JOIN auto_reply_group_table g on k.groupId = g.id LEFT JOIN auto_reply_message_table m on m.groupId = g.id where k.userId=?  and ((k.matchModel = 2 and k.`key` =?) or (k.matchModel = 1 AND ? LIKE \'%\' || k.`key` || \'%\'))and ((g.startTime<=0 and g.endTime<=0)or ( ? >= startTime or ? <=endTime) or (startTime > endTime AND (? >= startTime OR? <= endTime))) and g.messageSwitch and ( (g.source IS NULL AND ? = \'1\') OR (g.source IS NOT NULL AND g.source LIKE \'%\' || ? || \'%\') )group by g.id order by k.groupId desc", 9);
        if (p20 != null) {
            v6_1.bindString(1, p20);
        } else {
            v6_1.bindNull(1);
        }
        if (p21 != null) {
            v6_1.bindString(2, p21);
        } else {
            v6_1.bindNull(2);
        }
        if (p21 != null) {
            v6_1.bindString(3, p21);
        } else {
            v6_1.bindNull(3);
        }
        v6_1.bindLong(4, p22);
        v6_1.bindLong(5, p22);
        v6_1.bindLong(6, p22);
        v6_1.bindLong(7, p22);
        if (p24 != null) {
            v6_1.bindString(8, p24);
        } else {
            v6_1.bindNull(8);
        }
        if (p24 != null) {
            v6_1.bindString(9, p24);
        } else {
            v6_1.bindNull(9);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_4 = androidx.room.util.DBUtil.query(this.__db, v6_1, 0, 0);
        try {
            java.util.ArrayList v7_1 = new java.util.ArrayList(v3_4.getCount());
        } catch (Throwable v0_2) {
            v3_4.close();
            v6_1.release();
            throw v0_2;
        }
        while (v3_4.moveToNext()) {
            String v16;
            int v13 = v3_4.getInt(0);
            if (!v3_4.isNull(1)) {
                v16 = v3_4.getString(1);
            } else {
                v16 = 0;
            }
            String v15;
            int v14 = v3_4.getInt(2);
            if (!v3_4.isNull(3)) {
                v15 = v3_4.getString(3);
            } else {
                v15 = 0;
            }
            String v17;
            if (!v3_4.isNull(4)) {
                v17 = v3_4.getString(4);
            } else {
                v17 = 0;
            }
            String v18;
            if (!v3_4.isNull(5)) {
                v18 = v3_4.getString(5);
            } else {
                v18 = 0;
            }
            v7_1.add(new com.yunke.repository.db.table.AutoReplyReplyContentModel(v13, v14, v15, v16, v17, v18));
        }
        v3_4.close();
        v6_1.release();
        return v7_1;
    }

    public void autoReplyKeysDelete(int p5, String p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAutoReplyKeysDelete.acquire();
        v0_2.bindLong(1, ((long) p5));
        if (p6 != null) {
            v0_2.bindString(2, p6);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyKeysDelete.release(v0_2);
            return;
        } catch (Throwable v5_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfAutoReplyKeysDelete.release(v0_2);
            throw v5_5;
        }
    }

    public long autoReplyKeysInsert(com.yunke.repository.db.table.AutoReplyKeysModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfAutoReplyKeysModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public java.util.List autoReplyQueryKeys(int p6, String p7, int p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select `key` from auto_reply_keys_table where  groupId=? and userId=? and matchModel=?", 3);
        v0_1.bindLong(1, ((long) p6));
        if (p7 != null) {
            v0_1.bindString(2, p7);
        } else {
            v0_1.bindNull(2);
        }
        v0_1.bindLong(3, ((long) p8));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_4 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v1_2 = new java.util.ArrayList(v6_4.getCount());
        } catch (Throwable v7_2) {
            v6_4.close();
            v0_1.release();
            throw v7_2;
        }
        while (v6_4.moveToNext()) {
            String v2_3;
            if (!v6_4.isNull(0)) {
                v2_3 = v6_4.getString(0);
            } else {
                v2_3 = 0;
            }
            v1_2.add(v2_3);
        }
        v6_4.close();
        v0_1.release();
        return v1_2;
    }
}
