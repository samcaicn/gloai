package com.yunke.repository.db.dao;
public final class TokerTiktokSendPrivateHistoryDao_Impl implements com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTokerTiktokSendPrivateHistoryModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfTokerTiktokSendPrivateHistoryModel;

    public TokerTiktokSendPrivateHistoryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTokerTiktokSendPrivateHistoryModel = new com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl$1(this, p2);
        this.__updateAdapterOfTokerTiktokSendPrivateHistoryModel = new com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl$2(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl$3(this, p2);
        return;
    }

    static bridge synthetic androidx.room.RoomDatabase a(com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl p0)
    {
        return p0.__insertionAdapterOfTokerTiktokSendPrivateHistoryModel;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            throw v1_2;
        }
    }

    public java.util.List getAllLookHistory()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `toker_tiktok_send_private_history_table`.`id` AS `id`, `toker_tiktok_send_private_history_table`.`uid` AS `uid`, `toker_tiktok_send_private_history_table`.`key` AS `key`, `toker_tiktok_send_private_history_table`.`name` AS `name` FROM toker_tiktok_send_private_history_table", 0);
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
            String v6_1;
            int v5_2 = v2_2.getInt(0);
            if (!v2_2.isNull(1)) {
                v6_1 = v2_2.getString(1);
            } else {
                v6_1 = 0;
            }
            String v7_2;
            if (!v2_2.isNull(2)) {
                v7_2 = v2_2.getString(2);
            } else {
                v7_2 = 0;
            }
            String v8_2;
            if (!v2_2.isNull(3)) {
                v8_2 = v2_2.getString(3);
            } else {
                v8_2 = 0;
            }
            v4_1.add(new com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel(v5_2, v6_1, v7_2, v8_2));
        }
        v2_2.close();
        v0_1.release();
        return v4_1;
    }

    public Object insertAll(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.TokerTiktokSendPrivateHistoryDao_Impl$4(this, p3), p4);
    }

    public void insertHistory(com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTokerTiktokSendPrivateHistoryModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel queryLookHistoryBean(String p8)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM toker_tiktok_send_private_history_table  where  `key`=?", 1);
        if (p8 != null) {
            v0_1.bindString(1, p8);
        } else {
            v0_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel v2 = 0;
        android.database.Cursor v8_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            int v1_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "id");
            String v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "uid");
            String v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "key");
            com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v8_1, "name");
        } catch (int v1_5) {
            v8_1.close();
            v0_1.release();
            throw v1_5;
        }
        if (v8_1.moveToFirst()) {
            String v3_2;
            int v1_4 = v8_1.getInt(v1_3);
            if (!v8_1.isNull(v3_1)) {
                v3_2 = v8_1.getString(v3_1);
            } else {
                v3_2 = 0;
            }
            String v4_2;
            if (!v8_1.isNull(v4_1)) {
                v4_2 = v8_1.getString(v4_1);
            } else {
                v4_2 = 0;
            }
            if (!v8_1.isNull(v5_1)) {
                v2 = v8_1.getString(v5_1);
            } else {
            }
            v2 = new com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel(v1_4, v3_2, v4_2, v2);
        }
        v8_1.close();
        v0_1.release();
        return v2;
    }

    public void updateLookHistory(com.yunke.repository.db.table.TokerTiktokSendPrivateHistoryModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTokerTiktokSendPrivateHistoryModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
