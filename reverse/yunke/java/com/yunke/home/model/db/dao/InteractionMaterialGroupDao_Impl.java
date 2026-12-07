package com.yunke.home.model.db.dao;
public final class InteractionMaterialGroupDao_Impl implements com.yunke.home.model.db.dao.InteractionMaterialGroupDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateGroupName;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfInteractionMaterialGroupEntity;

    public InteractionMaterialGroupDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__preparedStmtOfUpdateGroupName = new com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteGroup = new com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl$2(this, p4);
        this.__upsertionAdapterOfInteractionMaterialGroupEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl$3(this, p4), new com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl$4(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.InteractionMaterialGroupDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteGroup(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteGroup.acquire();
        v0_2.bindLong(1, ((long) p5));
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v5_2) {
                this.__db.endTransaction();
                throw v5_2;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfDeleteGroup;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_4) {
            this.__preparedStmtOfDeleteGroup.release(v0_2);
            throw v5_4;
        }
    }

    public java.util.List getAllGroup()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `interaction_material_group_table`.`id` AS `id`, `interaction_material_group_table`.`groupName` AS `groupName`, `interaction_material_group_table`.`createTime` AS `createTime`, `interaction_material_group_table`.`updateTime` AS `updateTime` FROM interaction_material_group_table ORDER BY updateTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v4_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v10_1) {
            v2_2.close();
            v0_1.release();
            throw v10_1;
        }
        while (v2_2.moveToNext()) {
            java.util.Date v7_2;
            int v5_2 = v2_2.getInt(0);
            String v6_1 = v2_2.getString(1);
            if (!v2_2.isNull(2)) {
                v7_2 = Long.valueOf(v2_2.getLong(2));
            } else {
                v7_2 = 0;
            }
            java.util.Date v8_4;
            java.util.Date v7_3 = this.__converters.fromTimestamp(v7_2);
            if (!v2_2.isNull(3)) {
                v8_4 = Long.valueOf(v2_2.getLong(3));
            } else {
                v8_4 = 0;
            }
            v4_1.add(new com.yunke.home.model.db.table.InteractionMaterialGroupEntity(v5_2, v6_1, v7_3, this.__converters.fromTimestamp(v8_4)));
        }
        v2_2.close();
        v0_1.release();
        return v4_1;
    }

    public com.yunke.home.model.db.table.InteractionMaterialGroupEntity getGroupById(int p9)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM interaction_material_group_table WHERE id=?", 1);
        v0_1.bindLong(1, ((long) p9));
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.table.InteractionMaterialGroupEntity v2_0 = 0;
        android.database.Cursor v9_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "id");
            String v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "groupName");
            java.util.Date v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "createTime");
            long v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v9_1, "updateTime");
        } catch (java.util.Date v8_1) {
            v9_1.close();
            v0_1.release();
            throw v8_1;
        }
        if (v9_1.moveToFirst()) {
            java.util.Date v4_2;
            int v1_3 = v9_1.getInt(v1_2);
            String v3_2 = v9_1.getString(v3_1);
            if (!v9_1.isNull(v4_1)) {
                v4_2 = Long.valueOf(v9_1.getLong(v4_1));
            } else {
                v4_2 = 0;
            }
            java.util.Date v4_3 = this.__converters.fromTimestamp(v4_2);
            if (!v9_1.isNull(v5_1)) {
                v2_0 = Long.valueOf(v9_1.getLong(v5_1));
            } else {
            }
            v2_0 = new com.yunke.home.model.db.table.InteractionMaterialGroupEntity(v1_3, v3_2, v4_3, this.__converters.fromTimestamp(v2_0));
        }
        v9_1.close();
        v0_1.release();
        return v2_0;
    }

    public Integer getGroupByName(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id FROM interaction_material_group_table WHERE groupName=?", 1);
        v0_1.bindString(1, p4);
        this.__db.assertNotSuspendingTransaction();
        Integer v1_1 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_1.moveToFirst()) {
                if (!v3_1.isNull(0)) {
                    v1_1 = Integer.valueOf(v3_1.getInt(0));
                } else {
                }
            }
        } catch (int v4_2) {
            v3_1.close();
            v0_1.release();
            throw v4_2;
        }
        v3_1.close();
        v0_1.release();
        return v1_1;
    }

    public void updateGroupName(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateGroupName.acquire();
        v0_2.bindString(1, p4);
        v0_2.bindLong(2, ((long) p5));
        try {
            this.__db.beginTransaction();
            try {
                v0_2.executeUpdateDelete();
                this.__db.setTransactionSuccessful();
            } catch (androidx.room.RoomDatabase v4_3) {
                this.__db.endTransaction();
                throw v4_3;
            }
            this.__db.endTransaction();
            this = this.__preparedStmtOfUpdateGroupName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v4_5) {
            this.__preparedStmtOfUpdateGroupName.release(v0_2);
            throw v4_5;
        }
    }

    public long upsertGroup(com.yunke.home.model.db.table.InteractionMaterialGroupEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfInteractionMaterialGroupEntity.upsertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }
}
