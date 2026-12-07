package com.yunke.home.model.db.dao;
public final class InteractionMaterialVoiceDao_Impl implements com.yunke.home.model.db.dao.InteractionMaterialVoiceDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByGroupId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByMId;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfInteractionMaterialVoiceEntity;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfInteractionMaterialVoiceEntity;

    public InteractionMaterialVoiceDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__updateAdapterOfInteractionMaterialVoiceEntity = new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteById = new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl$2(this, p4);
        this.__preparedStmtOfDeleteByGroupId = new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl$3(this, p4);
        this.__preparedStmtOfDeleteByMId = new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl$4(this, p4);
        this.__upsertionAdapterOfInteractionMaterialVoiceEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl$5(this, p4), new com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl$6(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.InteractionMaterialVoiceDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void deleteByGroupId(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByGroupId.acquire();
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
            this = this.__preparedStmtOfDeleteByGroupId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_4) {
            this.__preparedStmtOfDeleteByGroupId.release(v0_2);
            throw v5_4;
        }
    }

    public void deleteById(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteById.acquire();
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
            this = this.__preparedStmtOfDeleteById;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_4) {
            this.__preparedStmtOfDeleteById.release(v0_2);
            throw v5_4;
        }
    }

    public void deleteByMId(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteByMId.acquire();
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
            this = this.__preparedStmtOfDeleteByMId;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfDeleteByMId.release(v0_2);
            throw v3_4;
        }
    }

    public java.util.List getListByGroupId(int p29)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_MATERIAL_VOICE_TABLE WHERE groupId =? ", 1);
        v1_1.bindLong(1, ((long) p29));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "interactionMid");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "duration");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "url");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "size");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "fileName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "type");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_1) {
            v2_1.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_1.moveToNext()) {
            String v25;
            int v16 = v2_1.getInt(v3_2);
            int v17 = v2_1.getInt(v5_1);
            long v18 = v2_1.getLong(v6_1);
            long v20 = v2_1.getLong(v7_1);
            String v22 = v2_1.getString(v8_1);
            long v23 = v2_1.getLong(v9_1);
            if (!v2_1.isNull(v10_1)) {
                v25 = v2_1.getString(v10_1);
            } else {
                v25 = 0;
            }
            Long v14_6;
            if (!v2_1.isNull(v11_1)) {
                v14_6 = Long.valueOf(v2_1.getLong(v11_1));
            } else {
                v14_6 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity(v16, v17, v18, v20, v22, v23, v25, this.__converters.fromTimestamp(v14_6), v2_1.getInt(v12_1)));
        }
        v2_1.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List getListByMId(long p29)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_MATERIAL_VOICE_TABLE WHERE interactionMid =? ORDER BY `createTime` Asc", 1);
        v1_1.bindLong(1, p29);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "interactionMid");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "duration");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "url");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "size");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "fileName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "createTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_0, "type");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_0.getCount());
        } catch (Throwable v0_1) {
            v2_0.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_0.moveToNext()) {
            String v25;
            int v16 = v2_0.getInt(v3_2);
            int v17 = v2_0.getInt(v5_1);
            long v18 = v2_0.getLong(v6_1);
            long v20 = v2_0.getLong(v7_1);
            String v22 = v2_0.getString(v8_1);
            long v23 = v2_0.getLong(v9_1);
            if (!v2_0.isNull(v10_1)) {
                v25 = v2_0.getString(v10_1);
            } else {
                v25 = 0;
            }
            Long v14_6;
            if (!v2_0.isNull(v11_1)) {
                v14_6 = Long.valueOf(v2_0.getLong(v11_1));
            } else {
                v14_6 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.InteractionMaterialVoiceEntity(v16, v17, v18, v20, v22, v23, v25, this.__converters.fromTimestamp(v14_6), v2_0.getInt(v12_1)));
        }
        v2_0.close();
        v1_1.release();
        return v13_1;
    }

    public Integer hasFileByGroupId(String p4, int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id from INTERACTION_MATERIAL_VOICE_TABLE where url=? and groupId != ? limit 1", 2);
        v0_1.bindString(1, p4);
        v0_1.bindLong(2, ((long) p5));
        this.__db.assertNotSuspendingTransaction();
        Integer v5_1 = 0;
        android.database.Cursor v3_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_2.moveToFirst()) {
                if (!v3_2.isNull(0)) {
                    v5_1 = Integer.valueOf(v3_2.getInt(0));
                } else {
                }
            }
        } catch (int v4_3) {
            v3_2.close();
            v0_1.release();
            throw v4_3;
        }
        v3_2.close();
        v0_1.release();
        return v5_1;
    }

    public Integer hasFileByMId(String p4, long p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id from INTERACTION_MATERIAL_VOICE_TABLE where url=? and interactionMid != ? limit 1", 2);
        v0_1.bindString(1, p4);
        v0_1.bindLong(2, p5);
        this.__db.assertNotSuspendingTransaction();
        Integer v5_1 = 0;
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v3_1.moveToFirst()) {
                if (!v3_1.isNull(0)) {
                    v5_1 = Integer.valueOf(v3_1.getInt(0));
                } else {
                }
            }
        } catch (int v4_3) {
            v3_1.close();
            v0_1.release();
            throw v4_3;
        }
        v3_1.close();
        v0_1.release();
        return v5_1;
    }

    public void insert(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfInteractionMaterialVoiceEntity.upsert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void update(com.yunke.home.model.db.table.InteractionMaterialVoiceEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfInteractionMaterialVoiceEntity.handle(p2);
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
