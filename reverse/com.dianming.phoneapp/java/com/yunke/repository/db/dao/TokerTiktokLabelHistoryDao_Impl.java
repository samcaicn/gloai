package com.yunke.repository.db.dao;
public final class TokerTiktokLabelHistoryDao_Impl implements com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfTokerTiktokLabelModel;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTokerTiktokLabelModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelTypeList;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfTokerTiktokLabelModel;

    public TokerTiktokLabelHistoryDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfTokerTiktokLabelModel = new com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl$1(this, p2);
        this.__deletionAdapterOfTokerTiktokLabelModel = new com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl$2(this, p2);
        this.__updateAdapterOfTokerTiktokLabelModel = new com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl$3(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl$4(this, p2);
        this.__preparedStmtOfDelTypeList = new com.yunke.repository.db.dao.TokerTiktokLabelHistoryDao_Impl$5(this, p2);
        return;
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

    public void delTypeList(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelTypeList.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDelTypeList.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelTypeList.release(v0_2);
            throw v3_4;
        }
    }

    public void delete(com.yunke.repository.db.table.TokerTiktokLabelModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfTokerTiktokLabelModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List getAllLookHistory()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `toker_tiktok_label_history_table`.`id` AS `id`, `toker_tiktok_label_history_table`.`name` AS `name`, `toker_tiktok_label_history_table`.`isAuth` AS `isAuth`, `toker_tiktok_label_history_table`.`isDefault` AS `isDefault`, `toker_tiktok_label_history_table`.`type` AS `type`, `toker_tiktok_label_history_table`.`isDelete` AS `isDelete`, `toker_tiktok_label_history_table`.`isSort` AS `isSort`, `toker_tiktok_label_history_table`.`materialCount` AS `materialCount`, `toker_tiktok_label_history_table`.`isChoose` AS `isChoose`, `toker_tiktok_label_history_table`.`chooseType` AS `chooseType` FROM toker_tiktok_label_history_table", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_4) {
            v5.close();
            v3.release();
            throw v0_4;
        }
        while (v5.moveToNext()) {
            String v9;
            int v8 = v5.getInt(0);
            if (!v5.isNull(1)) {
                v9 = v5.getString(1);
            } else {
                v9 = 0;
            }
            int v16;
            int v10 = v5.getInt(2);
            int v11 = v5.getInt(3);
            int v12 = v5.getInt(4);
            int v13 = v5.getInt(5);
            int v14 = v5.getInt(6);
            int v15 = v5.getInt(7);
            if (v5.getInt(8) == 0) {
                v16 = 0;
            } else {
                v16 = 1;
            }
            String v17;
            if (!v5.isNull(9)) {
                v17 = v5.getString(9);
            } else {
                v17 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.TokerTiktokLabelModel(v8, v9, v10, v11, v12, v13, v14, v15, v16, v17));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public void insertAll(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTokerTiktokLabelModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public void insertHistory(com.yunke.repository.db.table.TokerTiktokLabelModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTokerTiktokLabelModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.TokerTiktokLabelModel queryLookHistoryBean(String p29)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM toker_tiktok_label_history_table  where  `name`=?", 1);
        if (p29 != null) {
            v2_1.bindString(1, p29);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TokerTiktokLabelModel v5 = 0;
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            boolean v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isAuth");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isDefault");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isDelete");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isSort");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "materialCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isChoose");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chooseType");
        } catch (boolean v0_8) {
            v6.close();
            v2_1.release();
            throw v0_8;
        }
        if (v6.moveToFirst()) {
            String v19;
            int v18 = v6.getInt(v0_3);
            if (!v6.isNull(v7_1)) {
                v19 = v6.getString(v7_1);
            } else {
                v19 = 0;
            }
            int v26;
            int v20 = v6.getInt(v8_1);
            int v21 = v6.getInt(v9_1);
            int v22 = v6.getInt(v10_1);
            int v23 = v6.getInt(v11_1);
            int v24 = v6.getInt(v12_1);
            int v25 = v6.getInt(v13_1);
            if (v6.getInt(v14_1) == 0) {
                v26 = 0;
            } else {
                v26 = 1;
            }
            if (!v6.isNull(v15_1)) {
                v5 = v6.getString(v15_1);
            }
            v5 = new com.yunke.repository.db.table.TokerTiktokLabelModel(v18, v19, v20, v21, v22, v23, v24, v25, v26, v5);
        }
        v6.close();
        v2_1.release();
        return v5;
    }

    public java.util.List queryLookHistoryBeanList(boolean p28, String p29)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM toker_tiktok_label_history_table  where  `isChoose`=? and  `chooseType`=?", 2);
        v2_1.bindLong(1, ((long) p28));
        if (p29 != null) {
            v2_1.bindString(2, p29);
        } else {
            v2_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            Throwable v0_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isAuth");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isDefault");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "type");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isDelete");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isSort");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "materialCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "isChoose");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v5, "chooseType");
            java.util.ArrayList v3_3 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_5) {
            v5.close();
            v2_1.release();
            throw v0_5;
        }
        while (v5.moveToNext()) {
            String v18;
            int v17 = v5.getInt(v0_4);
            if (!v5.isNull(v7_1)) {
                v18 = v5.getString(v7_1);
            } else {
                v18 = 0;
            }
            int v25;
            int v19 = v5.getInt(v8_1);
            int v20 = v5.getInt(v9_1);
            int v21 = v5.getInt(v10_1);
            int v22 = v5.getInt(v11_1);
            int v23 = v5.getInt(v12_1);
            int v24 = v5.getInt(v13_1);
            if (v5.getInt(v14_1) == 0) {
                v25 = 0;
            } else {
                v25 = 1;
            }
            String v26;
            if (!v5.isNull(v15_1)) {
                v26 = v5.getString(v15_1);
            } else {
                v26 = 0;
            }
            v3_3.add(new com.yunke.repository.db.table.TokerTiktokLabelModel(v17, v18, v19, v20, v21, v22, v23, v24, v25, v26));
        }
        v5.close();
        v2_1.release();
        return v3_3;
    }

    public void updateLookHistory(com.yunke.repository.db.table.TokerTiktokLabelModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTokerTiktokLabelModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
