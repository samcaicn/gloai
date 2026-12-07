package com.yunke.home.model.db.dao;
public final class InteractionMaterialOldDao_Impl implements com.yunke.home.model.db.dao.InteractionMaterialOldDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfInteractionMaterialOldEntity;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfInteractionMaterialOldEntity;

    public InteractionMaterialOldDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__updateAdapterOfInteractionMaterialOldEntity = new com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteAll = new com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl$2(this, p4);
        this.__upsertionAdapterOfInteractionMaterialOldEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl$3(this, p4), new com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl$4(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.InteractionMaterialOldDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteAll.acquire();
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v1_0) {
                this.__db.endTransaction();
                throw v1_0;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfDeleteAll;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v1_2) {
            this.__preparedStmtOfDeleteAll.release(v0_2);
            throw v1_2;
        }
    }

    public java.util.List getList()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `INTERACTION_MATERIAL_TABLE`.`id` AS `id`, `INTERACTION_MATERIAL_TABLE`.`groupId` AS `groupId`, `INTERACTION_MATERIAL_TABLE`.`type` AS `type`, `INTERACTION_MATERIAL_TABLE`.`duration` AS `duration`, `INTERACTION_MATERIAL_TABLE`.`name` AS `name`, `INTERACTION_MATERIAL_TABLE`.`url` AS `url`, `INTERACTION_MATERIAL_TABLE`.`createTime` AS `createTime`, `INTERACTION_MATERIAL_TABLE`.`updateTime` AS `updateTime`, `INTERACTION_MATERIAL_TABLE`.`size` AS `size`, `INTERACTION_MATERIAL_TABLE`.`keyword` AS `keyword`, `INTERACTION_MATERIAL_TABLE`.`fileName` AS `fileName`, `INTERACTION_MATERIAL_TABLE`.`order` AS `order`, `INTERACTION_MATERIAL_TABLE`.`reply` AS `reply` FROM INTERACTION_MATERIAL_TABLE ORDER BY `order` Asc,updateTime ASC ", 0);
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
            String v6_9;
            int v8 = v3_0.getInt(0);
            int v9 = v3_0.getInt(1);
            int v10 = v3_0.getInt(2);
            int v11 = v3_0.getInt(3);
            String v12 = v3_0.getString(4);
            String v13 = v3_0.getString(5);
            if (!v3_0.isNull(6)) {
                v6_9 = Long.valueOf(v3_0.getLong(6));
            } else {
                v6_9 = 0;
            }
            String v6_12;
            java.util.Date v14 = this.__converters.fromTimestamp(v6_9);
            if (!v3_0.isNull(7)) {
                v6_12 = Long.valueOf(v3_0.getLong(7));
            } else {
                v6_12 = 0;
            }
            String v18;
            java.util.Date v15 = this.__converters.fromTimestamp(v6_12);
            long v16 = v3_0.getLong(8);
            if (!v3_0.isNull(9)) {
                v18 = v3_0.getString(9);
            } else {
                v18 = 0;
            }
            String v19;
            if (!v3_0.isNull(10)) {
                v19 = v3_0.getString(10);
            } else {
                v19 = 0;
            }
            String v21;
            int v20 = v3_0.getInt(11);
            if (!v3_0.isNull(12)) {
                v21 = v3_0.getString(12);
            } else {
                v21 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.InteractionMaterialOldEntity(v8, v9, v10, v11, v12, v13, v14, v15, v16, v18, v19, v20, v21));
        }
        v3_0.close();
        v1_1.release();
        return v5_1;
    }

    public long insert(com.yunke.home.model.db.table.InteractionMaterialOldEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfInteractionMaterialOldEntity.upsertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void update(com.yunke.home.model.db.table.InteractionMaterialOldEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfInteractionMaterialOldEntity.handle(p2);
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
