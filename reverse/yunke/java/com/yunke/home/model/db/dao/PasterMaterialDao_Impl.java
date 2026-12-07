package com.yunke.home.model.db.dao;
public final class PasterMaterialDao_Impl implements com.yunke.home.model.db.dao.PasterMaterialDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfChangeVoiceMaterialName;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVoiceByGroupId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVoiceMaterial;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateOrder;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfPasterMaterialEntity;

    public PasterMaterialDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__preparedStmtOfChangeVoiceMaterialName = new com.yunke.home.model.db.dao.PasterMaterialDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteVoiceMaterial = new com.yunke.home.model.db.dao.PasterMaterialDao_Impl$2(this, p4);
        this.__preparedStmtOfDeleteVoiceByGroupId = new com.yunke.home.model.db.dao.PasterMaterialDao_Impl$3(this, p4);
        this.__preparedStmtOfUpdateOrder = new com.yunke.home.model.db.dao.PasterMaterialDao_Impl$4(this, p4);
        this.__upsertionAdapterOfPasterMaterialEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.PasterMaterialDao_Impl$5(this, p4), new com.yunke.home.model.db.dao.PasterMaterialDao_Impl$6(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.PasterMaterialDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long addVoiceMaterial(com.yunke.home.model.db.table.PasterMaterialEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfPasterMaterialEntity.upsertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void changeVoiceMaterialName(String p3, long p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfChangeVoiceMaterialName.acquire();
        v0_2.bindString(1, p3);
        v0_2.bindLong(2, p4);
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
            this = this.__preparedStmtOfChangeVoiceMaterialName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfChangeVoiceMaterialName.release(v0_2);
            throw v3_4;
        }
    }

    public void deleteVoiceByGroupId(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVoiceByGroupId.acquire();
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
            this = this.__preparedStmtOfDeleteVoiceByGroupId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteVoiceByGroupId.release(v0_2);
            throw v3_4;
        }
    }

    public void deleteVoiceMaterial(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVoiceMaterial.acquire();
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
            this = this.__preparedStmtOfDeleteVoiceMaterial;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteVoiceMaterial.release(v0_2);
            throw v3_4;
        }
    }

    public java.util.List getAll()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select`paster_material_table`.`id` AS `id`, `paster_material_table`.`groupId` AS `groupId`, `paster_material_table`.`pasterName` AS `pasterName`, `paster_material_table`.`endShowFilePath` AS `endShowFilePath`, `paster_material_table`.`endShowFileName` AS `endShowFileName`, `paster_material_table`.`fileName` AS `fileName`, `paster_material_table`.`filePath` AS `filePath`, `paster_material_table`.`fileContentName` AS `fileContentName`, `paster_material_table`.`fileContentPath` AS `fileContentPath`, `paster_material_table`.`fileContentJson` AS `fileContentJson`, `paster_material_table`.`fileBgName` AS `fileBgName`, `paster_material_table`.`fileBgPath` AS `fileBgPath`, `paster_material_table`.`createTime` AS `createTime`, `paster_material_table`.`updateTime` AS `updateTime`, `paster_material_table`.`materialPasterCount` AS `materialPasterCount`, `paster_material_table`.`materialJson` AS `materialJson`, `paster_material_table`.`order` AS `order`, `paster_material_table`.`changeId` AS `changeId`  from paster_material_table  order by `order` asc", 0);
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
            int v6_15;
            long v8 = v3_0.getLong(0);
            long v10 = v3_0.getLong(1);
            String v12 = v3_0.getString(2);
            String v13 = v3_0.getString(3);
            String v14 = v3_0.getString(4);
            String v15 = v3_0.getString(5);
            String v16 = v3_0.getString(6);
            String v17 = v3_0.getString(7);
            String v18 = v3_0.getString(8);
            String v19 = v3_0.getString(9);
            String v20 = v3_0.getString(10);
            String v21 = v3_0.getString(11);
            if (!v3_0.isNull(12)) {
                v6_15 = Long.valueOf(v3_0.getLong(12));
            } else {
                v6_15 = 0;
            }
            int v6_18;
            java.util.Date v22 = this.__converters.fromTimestamp(v6_15);
            if (!v3_0.isNull(13)) {
                v6_18 = Long.valueOf(v3_0.getLong(13));
            } else {
                v6_18 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.PasterMaterialEntity(v8, v10, v12, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22, this.__converters.fromTimestamp(v6_18), v3_0.getInt(14), v3_0.getString(15), v3_0.getInt(16), v3_0.getInt(17)));
        }
        v3_0.close();
        v1_1.release();
        return v5_1;
    }

    public java.util.List getVoiceMaterial(long p43, int p45, int p46)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from paster_material_table where groupId=? order by updateTime desc, `order` asc limit ? offset ?", 3);
        v1_1.bindLong(1, p43);
        v1_1.bindLong(2, ((long) p45));
        v1_1.bindLong(3, ((long) p46));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "pasterName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "endShowFilePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "endShowFileName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "filePath");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileContentName");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileContentPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileContentJson");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileBgName");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileBgPath");
            int v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v44 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
                int v45_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "materialPasterCount");
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "materialJson");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "changeId");
                java.util.ArrayList v1_13 = new java.util.ArrayList(v2_3.getCount());
            } catch (com.yunke.home.model.db.table.PasterMaterialEntity v0_4) {
                v2_3.close();
                v16.release();
                throw v0_4;
            }
            while (v2_3.moveToNext()) {
                com.yunke.home.model.db.table.PasterMaterialEntity v0_2;
                long v20 = v2_3.getLong(v3_3);
                long v22 = v2_3.getLong(v5_1);
                String v24 = v2_3.getString(v6_1);
                String v25 = v2_3.getString(v7_1);
                String v26 = v2_3.getString(v8_1);
                String v27 = v2_3.getString(v9_1);
                String v28 = v2_3.getString(v10_1);
                String v29 = v2_3.getString(v11_1);
                String v30 = v2_3.getString(v12_1);
                String v31 = v2_3.getString(v13_1);
                String v32 = v2_3.getString(v14_1);
                String v33 = v2_3.getString(v15_1);
                if (!v2_3.isNull(v4_5)) {
                    v0_2 = Long.valueOf(v2_3.getLong(v4_5));
                } else {
                    v0_2 = 0;
                }
                int v40 = v3_3;
                int v41 = v4_5;
                int v4_3;
                java.util.Date v34_1 = this.__converters.fromTimestamp(v0_2);
                com.yunke.home.model.db.table.PasterMaterialEntity v0_3 = v44;
                if (!v2_3.isNull(v0_3)) {
                    v4_3 = Long.valueOf(v2_3.getLong(v0_3));
                } else {
                    v4_3 = 0;
                }
                v44 = v0_3;
                com.yunke.home.model.db.table.PasterMaterialEntity v0_6 = v45_1;
                int v4_4 = v46_1;
                v45_1 = v0_6;
                com.yunke.home.model.db.table.PasterMaterialEntity v0_7 = v17;
                v17 = v0_7;
                com.yunke.home.model.db.table.PasterMaterialEntity v0_8 = v18;
                v18 = v0_8;
                v1_13.add(new com.yunke.home.model.db.table.PasterMaterialEntity(v20, v22, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34_1, this.__converters.fromTimestamp(v4_3), v2_3.getInt(v0_6), v2_3.getString(v4_4), v2_3.getInt(v0_7), v2_3.getInt(v0_8)));
                v46_1 = v4_4;
                v3_3 = v40;
                v4_5 = v41;
            }
            v2_3.close();
            v16.release();
            return v1_13;
        } catch (com.yunke.home.model.db.table.PasterMaterialEntity v0_4) {
            v16 = v1_1;
        }
    }

    public java.util.List getVoiceMaterialByGroupId(long p45)
    {
        java.util.ArrayList v1_1 = androidx.room.RoomSQLiteQuery.acquire("select*  from paster_material_table where groupId=? order by `order` asc", 1);
        v1_1.bindLong(1, p45);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "pasterName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "endShowFilePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "endShowFileName");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "filePath");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileContentName");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileContentPath");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileContentJson");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileBgName");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileBgPath");
            int v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "createTime");
            androidx.room.RoomSQLiteQuery v16 = v1_1;
            try {
                int v46 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "updateTime");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "materialPasterCount");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "materialJson");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "order");
                int v20 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "changeId");
                java.util.ArrayList v1_13 = new java.util.ArrayList(v2_0.getCount());
            } catch (com.yunke.home.model.db.table.PasterMaterialEntity v0_4) {
                v2_0.close();
                v16.release();
                throw v0_4;
            }
            while (v2_0.moveToNext()) {
                com.yunke.home.model.db.table.PasterMaterialEntity v0_2;
                long v22 = v2_0.getLong(v3_3);
                long v24 = v2_0.getLong(v5_1);
                String v26 = v2_0.getString(v6_1);
                String v27 = v2_0.getString(v7_1);
                String v28 = v2_0.getString(v8_1);
                String v29 = v2_0.getString(v9_1);
                String v30 = v2_0.getString(v10_1);
                String v31 = v2_0.getString(v11_1);
                String v32 = v2_0.getString(v12_1);
                String v33 = v2_0.getString(v13_1);
                String v34 = v2_0.getString(v14_1);
                String v35 = v2_0.getString(v15_1);
                if (!v2_0.isNull(v4_5)) {
                    v0_2 = Long.valueOf(v2_0.getLong(v4_5));
                } else {
                    v0_2 = 0;
                }
                int v42 = v3_3;
                int v43 = v4_5;
                int v4_3;
                java.util.Date v36_1 = this.__converters.fromTimestamp(v0_2);
                com.yunke.home.model.db.table.PasterMaterialEntity v0_3 = v46;
                if (!v2_0.isNull(v0_3)) {
                    v4_3 = Long.valueOf(v2_0.getLong(v0_3));
                } else {
                    v4_3 = 0;
                }
                v46 = v0_3;
                com.yunke.home.model.db.table.PasterMaterialEntity v0_6 = v17;
                int v4_4 = v18;
                v17 = v0_6;
                com.yunke.home.model.db.table.PasterMaterialEntity v0_7 = v19;
                v19 = v0_7;
                com.yunke.home.model.db.table.PasterMaterialEntity v0_8 = v20;
                v20 = v0_8;
                v1_13.add(new com.yunke.home.model.db.table.PasterMaterialEntity(v22, v24, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36_1, this.__converters.fromTimestamp(v4_3), v2_0.getInt(v0_6), v2_0.getString(v4_4), v2_0.getInt(v0_7), v2_0.getInt(v0_8)));
                v18 = v4_4;
                v3_3 = v42;
                v4_5 = v43;
            }
            v2_0.close();
            v16.release();
            return v1_13;
        } catch (com.yunke.home.model.db.table.PasterMaterialEntity v0_4) {
            v16 = v1_1;
        }
    }

    public Long isExist(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from paster_material_table where id=?", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        Long v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                if (!v2_1.isNull(0)) {
                    v4 = Long.valueOf(v2_1.getLong(0));
                } else {
                }
            }
        } catch (long v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public void updateOrder(long p5, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateOrder.acquire();
        v0_2.bindLong(1, ((long) p7));
        v0_2.bindLong(2, p5);
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v5_3) {
                this.__db.endTransaction();
                throw v5_3;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfUpdateOrder;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_5) {
            this.__preparedStmtOfUpdateOrder.release(v0_2);
            throw v5_5;
        }
    }
}
