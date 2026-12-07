package com.yunke.home.model.db.dao;
public final class PasterLayerConfigDao_Impl implements com.yunke.home.model.db.dao.PasterLayerConfigDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfPasterLayerConfigEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByGroupId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRename;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfPasterLayerConfigEntity;

    public PasterLayerConfigDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p2;
        this.__insertionAdapterOfPasterLayerConfigEntity = new com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl$1(this, p2);
        this.__updateAdapterOfPasterLayerConfigEntity = new com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteByGroupId = new com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl$3(this, p2);
        this.__preparedStmtOfDeleteById = new com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl$4(this, p2);
        this.__preparedStmtOfRename = new com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl$5(this, p2);
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.PasterLayerConfigDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteByGroupId(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByGroupId.acquire();
        v0_2.bindLong(1, p3);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfDeleteByGroupId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteByGroupId.release(v0_2);
            throw v3_4;
        }
    }

    public void deleteById(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteById.acquire();
        v0_2.bindLong(1, p3);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfDeleteById;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteById.release(v0_2);
            throw v3_4;
        }
    }

    public java.util.List getAllConfigs()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `paster_layer_config_table`.`id` AS `id`, `paster_layer_config_table`.`pasterName` AS `pasterName`, `paster_layer_config_table`.`groupId` AS `groupId`, `paster_layer_config_table`.`configJson` AS `configJson`, `paster_layer_config_table`.`layerCount` AS `layerCount`, `paster_layer_config_table`.`canvasWidth` AS `canvasWidth`, `paster_layer_config_table`.`canvasHeight` AS `canvasHeight`, `paster_layer_config_table`.`ratioType` AS `ratioType`, `paster_layer_config_table`.`thumbnailPath` AS `thumbnailPath`, `paster_layer_config_table`.`createTime` AS `createTime`, `paster_layer_config_table`.`updateTime` AS `updateTime` FROM paster_layer_config_table ORDER BY updateTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            java.util.ArrayList v5_1 = new java.util.ArrayList(v3_0.getCount());
        } catch (Throwable v0_1) {
            v3_0.close();
            v1_1.release();
            throw v0_1;
        }
        while (v3_0.moveToNext()) {
            Long v6_12;
            long v8 = v3_0.getLong(0);
            String v10 = v3_0.getString(1);
            long v11 = v3_0.getLong(2);
            String v13 = v3_0.getString(3);
            int v14 = v3_0.getInt(4);
            int v15 = v3_0.getInt(5);
            int v16 = v3_0.getInt(6);
            int v17 = v3_0.getInt(7);
            String v18 = v3_0.getString(8);
            if (!v3_0.isNull(9)) {
                v6_12 = Long.valueOf(v3_0.getLong(9));
            } else {
                v6_12 = 0;
            }
            Long v6_15;
            java.util.Date v19 = this.__converters.fromTimestamp(v6_12);
            if (!v3_0.isNull(10)) {
                v6_15 = Long.valueOf(v3_0.getLong(10));
            } else {
                v6_15 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.PasterLayerConfigEntity(v8, v10, v11, v13, v14, v15, v16, v17, v18, v19, this.__converters.fromTimestamp(v6_15)));
        }
        v3_0.close();
        v1_1.release();
        return v5_1;
    }

    public com.yunke.home.model.db.table.PasterLayerConfigEntity getConfigById(long p31)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM paster_layer_config_table WHERE id = ? LIMIT 1", 1);
        v1_1.bindLong(1, p31);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.table.PasterLayerConfigEntity v4 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            long v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "id");
            com.yunke.home.model.db.Converters v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "pasterName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "groupId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "configJson");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "layerCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "canvasWidth");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "canvasHeight");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "ratioType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "thumbnailPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "createTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "updateTime");
        } catch (com.yunke.home.model.db.Converters v0_1) {
            v2_0.close();
            v1_1.release();
            throw v0_1;
        }
        if (v2_0.moveToFirst()) {
            long v3_5;
            long v17 = v2_0.getLong(v3_2);
            String v19 = v2_0.getString(v5_1);
            long v20 = v2_0.getLong(v6_1);
            String v22 = v2_0.getString(v7_1);
            int v23 = v2_0.getInt(v8_1);
            int v24 = v2_0.getInt(v9_1);
            int v25 = v2_0.getInt(v10_1);
            int v26 = v2_0.getInt(v11_1);
            String v27 = v2_0.getString(v12_1);
            if (!v2_0.isNull(v13_1)) {
                v3_5 = Long.valueOf(v2_0.getLong(v13_1));
            } else {
                v3_5 = 0;
            }
            java.util.Date v28 = this.__converters.fromTimestamp(v3_5);
            if (!v2_0.isNull(v14_1)) {
                v4 = Long.valueOf(v2_0.getLong(v14_1));
            } else {
            }
            v4 = new com.yunke.home.model.db.table.PasterLayerConfigEntity(v17, v19, v20, v22, v23, v24, v25, v26, v27, v28, this.__converters.fromTimestamp(v4));
        }
        v2_0.close();
        v1_1.release();
        return v4;
    }

    public com.yunke.home.model.db.table.PasterLayerConfigEntity getConfigByName(String p31)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM paster_layer_config_table WHERE pasterName = ? LIMIT 1", 1);
        v1_1.bindString(1, p31);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.table.PasterLayerConfigEntity v4 = 0;
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            long v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "id");
            com.yunke.home.model.db.Converters v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "pasterName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "groupId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "configJson");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "layerCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "canvasWidth");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "canvasHeight");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "ratioType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "thumbnailPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "createTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "updateTime");
        } catch (com.yunke.home.model.db.Converters v0_1) {
            v2_0.close();
            v1_1.release();
            throw v0_1;
        }
        if (v2_0.moveToFirst()) {
            long v3_5;
            long v17 = v2_0.getLong(v3_2);
            String v19 = v2_0.getString(v5_1);
            long v20 = v2_0.getLong(v6_1);
            String v22 = v2_0.getString(v7_1);
            int v23 = v2_0.getInt(v8_1);
            int v24 = v2_0.getInt(v9_1);
            int v25 = v2_0.getInt(v10_1);
            int v26 = v2_0.getInt(v11_1);
            String v27 = v2_0.getString(v12_1);
            if (!v2_0.isNull(v13_1)) {
                v3_5 = Long.valueOf(v2_0.getLong(v13_1));
            } else {
                v3_5 = 0;
            }
            java.util.Date v28 = this.__converters.fromTimestamp(v3_5);
            if (!v2_0.isNull(v14_1)) {
                v4 = Long.valueOf(v2_0.getLong(v14_1));
            } else {
            }
            v4 = new com.yunke.home.model.db.table.PasterLayerConfigEntity(v17, v19, v20, v22, v23, v24, v25, v26, v27, v28, this.__converters.fromTimestamp(v4));
        }
        v2_0.close();
        v1_1.release();
        return v4;
    }

    public java.util.List getConfigsByGroupId(long p34)
    {
        androidx.room.RoomSQLiteQuery v1_2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM paster_layer_config_table WHERE groupId = ? ORDER BY updateTime DESC", 1);
        v1_2.bindLong(1, p34);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_2, 0, 0);
        try {
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "pasterName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "groupId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "configJson");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "layerCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "canvasWidth");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "canvasHeight");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "ratioType");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "thumbnailPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "createTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "updateTime");
            java.util.ArrayList v15_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_1) {
            androidx.room.RoomSQLiteQuery v30_1 = v1_2;
            v2_0.close();
            v30_1.release();
            throw v0_1;
        }
        while (v2_0.moveToNext()) {
            com.yunke.home.model.db.Converters v4_5;
            long v17 = v2_0.getLong(v3_2);
            String v19 = v2_0.getString(v5_1);
            long v20 = v2_0.getLong(v6_1);
            String v22 = v2_0.getString(v7_1);
            int v23 = v2_0.getInt(v8_1);
            int v24 = v2_0.getInt(v9_1);
            int v25 = v2_0.getInt(v10_1);
            int v26 = v2_0.getInt(v11_1);
            String v27 = v2_0.getString(v12_1);
            if (!v2_0.isNull(v13_1)) {
                v4_5 = Long.valueOf(v2_0.getLong(v13_1));
            } else {
                v4_5 = 0;
            }
            v30_1 = v1_2;
            try {
                androidx.room.RoomSQLiteQuery v1_5;
                java.util.Date v28_1 = this.__converters.fromTimestamp(v4_5);
            } catch (Throwable v0_1) {
            }
            if (!v2_0.isNull(v14_1)) {
                v1_5 = Long.valueOf(v2_0.getLong(v14_1));
            } else {
                v1_5 = 0;
            }
            v15_1.add(new com.yunke.home.model.db.table.PasterLayerConfigEntity(v17, v19, v20, v22, v23, v24, v25, v26, v27, v28_1, this.__converters.fromTimestamp(v1_5)));
            v1_2 = v30_1;
        }
        androidx.room.RoomSQLiteQuery v30_0 = v1_2;
        v2_0.close();
        v30_0.release();
        return v15_1;
    }

    public int hasConfigByName(String p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM paster_layer_config_table WHERE pasterName = ?", 1);
        v0_1.bindString(1, p3);
        this.__db.assertNotSuspendingTransaction();
        int v1_1 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                v1_1 = v2_1.getInt(0);
            }
        } catch (Throwable v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v1_1;
    }

    public long insertOrUpdate(com.yunke.home.model.db.table.PasterLayerConfigEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfPasterLayerConfigEntity.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public int rename(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRename.acquire();
        v0_2.bindString(1, p5);
        v0_2.bindLong(2, p3);
        try {
            this.__db.beginTransaction();
            try {
                Throwable v3_1 = v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (Throwable v3_2) {
                this.__db.endTransaction();
                throw v3_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfRename;
            this.release(v0_2);
            return v3_1;
        } catch (Throwable v3_3) {
            this.__preparedStmtOfRename.release(v0_2);
            throw v3_3;
        }
    }

    public void update(com.yunke.home.model.db.table.PasterLayerConfigEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfPasterLayerConfigEntity.handle(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }
}
