package com.yunke.repository.db.dao;
public final class TokerTiktokLocalityLookHistoryDao_Impl implements com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTokerTiktokLocalityLookHistoryModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfTokerTiktokLocalityLookHistoryModel;

    public TokerTiktokLocalityLookHistoryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTokerTiktokLocalityLookHistoryModel = new com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl$1(this, p2);
        this.__updateAdapterOfTokerTiktokLocalityLookHistoryModel = new com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl$2(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl$3(this, p2);
        return;
    }

    static bridge synthetic androidx.room.RoomDatabase a(com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl p0)
    {
        return p0.__db;
    }

    static bridge synthetic androidx.room.EntityInsertionAdapter b(com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl p0)
    {
        return p0.__insertionAdapterOfTokerTiktokLocalityLookHistoryModel;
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
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `toker_tiktok_locality_look_history_table`.`id` AS `id`, `toker_tiktok_locality_look_history_table`.`uid` AS `uid`, `toker_tiktok_locality_look_history_table`.`key` AS `key`, `toker_tiktok_locality_look_history_table`.`name` AS `name`, `toker_tiktok_locality_look_history_table`.`comment` AS `comment`, `toker_tiktok_locality_look_history_table`.`time` AS `time`, `toker_tiktok_locality_look_history_table`.`likeNumber` AS `likeNumber`, `toker_tiktok_locality_look_history_table`.`collectNumber` AS `collectNumber`, `toker_tiktok_locality_look_history_table`.`commentNumber` AS `commentNumber`, `toker_tiktok_locality_look_history_table`.`shareNumber` AS `shareNumber` FROM toker_tiktok_locality_look_history_table", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_5) {
            v5.close();
            v3.release();
            throw v0_5;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            String v10;
            if (!v5.isNull(2)) {
                v10 = v5.getString(2);
            } else {
                v10 = 0;
            }
            String v11;
            if (!v5.isNull(3)) {
                v11 = v5.getString(3);
            } else {
                v11 = 0;
            }
            String v12;
            if (!v5.isNull(4)) {
                v12 = v5.getString(4);
            } else {
                v12 = 0;
            }
            String v13;
            if (!v5.isNull(5)) {
                v13 = v5.getString(5);
            } else {
                v13 = 0;
            }
            String v14;
            if (!v5.isNull(6)) {
                v14 = v5.getString(6);
            } else {
                v14 = 0;
            }
            String v15;
            if (!v5.isNull(7)) {
                v15 = v5.getString(7);
            } else {
                v15 = 0;
            }
            String v16;
            if (!v5.isNull(8)) {
                v16 = v5.getString(8);
            } else {
                v16 = 0;
            }
            String v17;
            if (!v5.isNull(9)) {
                v17 = v5.getString(9);
            } else {
                v17 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(v8, v9, v10, v11, v12, v13, v14, v15, v16, v17));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public Object insertAll(java.util.List p3, kotlin.coroutines.Continuation p4)
    {
        return androidx.room.CoroutinesRoom.execute(this.__db, 1, new com.yunke.repository.db.dao.TokerTiktokLocalityLookHistoryDao_Impl$4(this, p3), p4);
    }

    public void insertLookHistory(com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTokerTiktokLocalityLookHistoryModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel queryLookHistoryBean(String p27)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM toker_tiktok_locality_look_history_table  where  `key`=?", 1);
        if (p27 != null) {
            v2_1.bindString(1, p27);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel v4 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            boolean v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uid");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "key");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "comment");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "time");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "likeNumber");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "collectNumber");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "commentNumber");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "shareNumber");
        } catch (boolean v0_5) {
            v3_1.close();
            v2_1.release();
            throw v0_5;
        }
        if (v3_1.moveToFirst()) {
            String v17;
            int v16 = v3_1.getInt(v0_7);
            if (!v3_1.isNull(v5_1)) {
                v17 = v3_1.getString(v5_1);
            } else {
                v17 = 0;
            }
            String v18;
            if (!v3_1.isNull(v6_1)) {
                v18 = v3_1.getString(v6_1);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v3_1.isNull(v7_1)) {
                v19 = v3_1.getString(v7_1);
            } else {
                v19 = 0;
            }
            String v20;
            if (!v3_1.isNull(v8_1)) {
                v20 = v3_1.getString(v8_1);
            } else {
                v20 = 0;
            }
            String v21;
            if (!v3_1.isNull(v9_1)) {
                v21 = v3_1.getString(v9_1);
            } else {
                v21 = 0;
            }
            String v22;
            if (!v3_1.isNull(v10_1)) {
                v22 = v3_1.getString(v10_1);
            } else {
                v22 = 0;
            }
            String v23;
            if (!v3_1.isNull(v11_1)) {
                v23 = v3_1.getString(v11_1);
            } else {
                v23 = 0;
            }
            String v24;
            if (!v3_1.isNull(v12_1)) {
                v24 = v3_1.getString(v12_1);
            } else {
                v24 = 0;
            }
            if (!v3_1.isNull(v13_1)) {
                v4 = v3_1.getString(v13_1);
            }
            v4 = new com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel(v16, v17, v18, v19, v20, v21, v22, v23, v24, v4);
        }
        v3_1.close();
        v2_1.release();
        return v4;
    }

    public void updateLookHistory(com.yunke.repository.db.table.TokerTiktokLocalityLookHistoryModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTokerTiktokLocalityLookHistoryModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
