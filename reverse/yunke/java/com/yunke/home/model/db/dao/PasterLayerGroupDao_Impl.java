package com.yunke.home.model.db.dao;
public final class PasterLayerGroupDao_Impl implements com.yunke.home.model.db.dao.PasterLayerGroupDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityDeletionOrUpdateAdapter __deletionAdapterOfPasterLayerGroupEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateGroupName;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfPasterLayerGroupEntity;

    public PasterLayerGroupDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__deletionAdapterOfPasterLayerGroupEntity = new com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteGroup = new com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl$2(this, p4);
        this.__preparedStmtOfUpdateGroupName = new com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl$3(this, p4);
        this.__upsertionAdapterOfPasterLayerGroupEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl$4(this, p4), new com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl$5(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.PasterLayerGroupDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteGroup(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteGroup.acquire();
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
            this = this.__preparedStmtOfDeleteGroup;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteGroup.release(v0_2);
            throw v3_4;
        }
    }

    public void deleteGroup(com.yunke.home.model.db.table.PasterLayerGroupEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfPasterLayerGroupEntity.handle(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List getAll()
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT `paster_layer_group_table`.`id` AS `id`, `paster_layer_group_table`.`groupName` AS `groupName`, `paster_layer_group_table`.`createTime` AS `createTime`, `paster_layer_group_table`.`updateTime` AS `updateTime`  FROM paster_layer_group_table ", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v4.getCount());
        } catch (Throwable v0_4) {
            Throwable v12_1 = v0_4;
            v4.close();
            v2.release();
            throw v12_1;
        }
        while (v4.moveToNext()) {
            Long v5_5;
            long v7 = v4.getLong(0);
            String v9 = v4.getString(1);
            if (!v4.isNull(2)) {
                v5_5 = Long.valueOf(v4.getLong(2));
            } else {
                v5_5 = 0;
            }
            Long v5_8;
            java.util.Date v10 = this.__converters.fromTimestamp(v5_5);
            if (!v4.isNull(3)) {
                v5_8 = Long.valueOf(v4.getLong(3));
            } else {
                v5_8 = 0;
            }
            v0_2.add(new com.yunke.home.model.db.table.PasterLayerGroupEntity(v7, v9, v10, this.__converters.fromTimestamp(v5_8)));
        }
        v4.close();
        v2.release();
        return v0_2;
    }

    public com.yunke.home.model.db.table.PasterLayerGroupEntity getGroup(long p13)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT *  FROM paster_layer_group_table WHERE id=?", 1);
        v2.bindLong(1, p13);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.table.PasterLayerGroupEntity v0_2 = 0;
        android.database.Cursor v13_1 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            boolean v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "id");
            com.yunke.home.model.db.Converters v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "groupName");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "createTime");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_1, "updateTime");
        } catch (com.yunke.home.model.db.table.PasterLayerGroupEntity v0_3) {
            com.yunke.home.model.db.Converters v12_1 = v0_3;
            v13_1.close();
            v2.release();
            throw v12_1;
        }
        if (v13_1.moveToFirst()) {
            boolean v14_3;
            long v7 = v13_1.getLong(v14_1);
            String v9 = v13_1.getString(v1_2);
            if (!v13_1.isNull(v3_1)) {
                v14_3 = Long.valueOf(v13_1.getLong(v3_1));
            } else {
                v14_3 = 0;
            }
            java.util.Date v10 = this.__converters.fromTimestamp(v14_3);
            if (!v13_1.isNull(v4_1)) {
                v0_2 = Long.valueOf(v13_1.getLong(v4_1));
            } else {
            }
            v0_2 = new com.yunke.home.model.db.table.PasterLayerGroupEntity(v7, v9, v10, this.__converters.fromTimestamp(v0_2));
        }
        v13_1.close();
        v2.release();
        return v0_2;
    }

    public Integer getGroupFromName(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from paster_layer_group_table where groupName=?", 1);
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

    public Integer getGroupIdFromName(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from paster_layer_group_table where groupName=?", 1);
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

    public java.util.List getGroups(int p14, int p15)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM paster_layer_group_table ORDER BY updateTime DESC LIMIT ? OFFSET ?", 2);
        v2.bindLong(1, ((long) p14));
        v2.bindLong(2, ((long) p15));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v14_2 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            int v15_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "id");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "groupName");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "createTime");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_2, "updateTime");
            java.util.ArrayList v5_1 = new java.util.ArrayList(v14_2.getCount());
        } catch (Throwable v0_3) {
            Throwable v13_1 = v0_3;
            v14_2.close();
            v2.release();
            throw v13_1;
        }
        while (v14_2.moveToNext()) {
            Long v6_4;
            long v8 = v14_2.getLong(v15_3);
            String v10 = v14_2.getString(v1_2);
            if (!v14_2.isNull(v3_1)) {
                v6_4 = Long.valueOf(v14_2.getLong(v3_1));
            } else {
                v6_4 = 0;
            }
            Long v6_7;
            java.util.Date v11 = this.__converters.fromTimestamp(v6_4);
            if (!v14_2.isNull(v4_1)) {
                v6_7 = Long.valueOf(v14_2.getLong(v4_1));
            } else {
                v6_7 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.PasterLayerGroupEntity(v8, v10, v11, this.__converters.fromTimestamp(v6_7)));
        }
        v14_2.close();
        v2.release();
        return v5_1;
    }

    public java.util.List searchMaterialGroup(String p13, int p14, int p15)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM paster_layer_group_table WHERE groupName like ? ORDER BY updateTime DESC LIMIT ? OFFSET ?", 3);
        v2.bindString(1, p13);
        v2.bindLong(2, ((long) p14));
        v2.bindLong(3, ((long) p15));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v13_3 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            int v14_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "id");
            Throwable v0_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "groupName");
            int v1_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "createTime");
            int v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v13_3, "updateTime");
            java.util.ArrayList v4_1 = new java.util.ArrayList(v13_3.getCount());
        } catch (Throwable v0_4) {
            Throwable v12_1 = v0_4;
            v13_3.close();
            v2.release();
            throw v12_1;
        }
        while (v13_3.moveToNext()) {
            Long v5_4;
            long v7 = v13_3.getLong(v14_3);
            String v9 = v13_3.getString(v0_2);
            if (!v13_3.isNull(v1_2)) {
                v5_4 = Long.valueOf(v13_3.getLong(v1_2));
            } else {
                v5_4 = 0;
            }
            Long v5_7;
            java.util.Date v10 = this.__converters.fromTimestamp(v5_4);
            if (!v13_3.isNull(v3_1)) {
                v5_7 = Long.valueOf(v13_3.getLong(v3_1));
            } else {
                v5_7 = 0;
            }
            v4_1.add(new com.yunke.home.model.db.table.PasterLayerGroupEntity(v7, v9, v10, this.__converters.fromTimestamp(v5_7)));
        }
        v13_3.close();
        v2.release();
        return v4_1;
    }

    public void updateGroupName(String p3, long p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateGroupName.acquire();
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
            this = this.__preparedStmtOfUpdateGroupName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfUpdateGroupName.release(v0_2);
            throw v3_4;
        }
    }

    public long upsertGroup(com.yunke.home.model.db.table.PasterLayerGroupEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfPasterLayerGroupEntity.upsertAndReturnId(p3);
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
