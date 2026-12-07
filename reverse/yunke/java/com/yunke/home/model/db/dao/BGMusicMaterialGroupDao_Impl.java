package com.yunke.home.model.db.dao;
public final class BGMusicMaterialGroupDao_Impl implements com.yunke.home.model.db.dao.BGMusicMaterialGroupDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfBGMusicMaterialEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateVoiceMaterialGroupName;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfBGMusicMaterialGroupEntity;

    public BGMusicMaterialGroupDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__insertionAdapterOfBGMusicMaterialEntity = new com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteGroup = new com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl$2(this, p4);
        this.__preparedStmtOfUpdateVoiceMaterialGroupName = new com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl$3(this, p4);
        this.__upsertionAdapterOfBGMusicMaterialGroupEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl$4(this, p4), new com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl$5(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.BGMusicMaterialGroupDao_Impl p0)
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

    public java.util.List getAll()
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT `bgmusic_material_group_table`.`id` AS `id`, `bgmusic_material_group_table`.`groupName` AS `groupName`, `bgmusic_material_group_table`.`createTime` AS `createTime`, `bgmusic_material_group_table`.`updateTime` AS `updateTime`, `bgmusic_material_group_table`.`materialCount` AS `materialCount`, `bgmusic_material_group_table`.`voiceDuration` AS `voiceDuration` FROM bgmusic_material_group_table ORDER BY updateTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v4.getCount());
        } catch (Throwable v0_4) {
            Throwable v15_1 = v0_4;
            v4.close();
            v2.release();
            throw v15_1;
        }
        while (v4.moveToNext()) {
            int v5_5;
            long v7 = v4.getLong(0);
            String v9 = v4.getString(1);
            if (!v4.isNull(2)) {
                v5_5 = Long.valueOf(v4.getLong(2));
            } else {
                v5_5 = 0;
            }
            int v5_8;
            java.util.Date v10 = this.__converters.fromTimestamp(v5_5);
            if (!v4.isNull(3)) {
                v5_8 = Long.valueOf(v4.getLong(3));
            } else {
                v5_8 = 0;
            }
            v0_2.add(new com.yunke.home.model.db.table.BGMusicMaterialGroupEntity(v7, v9, v10, this.__converters.fromTimestamp(v5_8), v4.getInt(4), v4.getLong(5)));
        }
        v4.close();
        v2.release();
        return v0_2;
    }

    public Integer getByGroupName(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from bgmusic_material_group_table where groupName=?", 1);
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

    public java.util.List getVoiceMaterialGroups(int p22, int p23)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM bgmusic_material_group_table ORDER BY updateTime DESC LIMIT ? OFFSET ?", 2);
        v1_1.bindLong(1, ((long) p22));
        v1_1.bindLong(2, ((long) p23));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "materialCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "voiceDuration");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            Long v11_4;
            long v13 = v2_2.getLong(v3_3);
            String v15 = v2_2.getString(v5_1);
            if (!v2_2.isNull(v6_1)) {
                v11_4 = Long.valueOf(v2_2.getLong(v6_1));
            } else {
                v11_4 = 0;
            }
            Long v11_7;
            java.util.Date v16 = this.__converters.fromTimestamp(v11_4);
            if (!v2_2.isNull(v7_1)) {
                v11_7 = Long.valueOf(v2_2.getLong(v7_1));
            } else {
                v11_7 = 0;
            }
            v10_1.add(new com.yunke.home.model.db.table.BGMusicMaterialGroupEntity(v13, v15, v16, this.__converters.fromTimestamp(v11_7), v2_2.getInt(v8_1), v2_2.getLong(v9_1)));
        }
        v2_2.close();
        v1_1.release();
        return v10_1;
    }

    public long insertVoiceMaterialGroup(com.yunke.home.model.db.table.BGMusicMaterialGroupEntity p2, java.util.List p3)
    {
        this.__db.beginTransaction();
        try {
            Throwable v2_1 = com.yunke.home.model.db.dao.BGMusicMaterialGroupDao$DefaultImpls.insertVoiceMaterialGroup(this, p2, p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return v2_1;
        } catch (Throwable v2_2) {
            v1_2.__db.endTransaction();
            throw v2_2;
        }
    }

    public void insertVoiceMaterials(java.util.List p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBGMusicMaterialEntity.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void updateVoiceMaterialGroupName(String p3, long p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateVoiceMaterialGroupName.acquire();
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
            this = this.__preparedStmtOfUpdateVoiceMaterialGroupName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfUpdateVoiceMaterialGroupName.release(v0_2);
            throw v3_4;
        }
    }

    public long upsertVoiceMaterialGroup(com.yunke.home.model.db.table.BGMusicMaterialGroupEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfBGMusicMaterialGroupEntity.upsertAndReturnId(p3);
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
