package com.yunke.home.model.db.dao;
public final class InteractionMaterialDao_Impl implements com.yunke.home.model.db.dao.InteractionMaterialDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteByGroupId;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRename;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfInteractionMaterialEntity;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfInteractionMaterialEntity;

    public InteractionMaterialDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p4;
        this.__updateAdapterOfInteractionMaterialEntity = new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl$1(this, p4);
        this.__preparedStmtOfDeleteById = new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl$2(this, p4);
        this.__preparedStmtOfDeleteByGroupId = new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl$3(this, p4);
        this.__preparedStmtOfRename = new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl$4(this, p4);
        this.__upsertionAdapterOfInteractionMaterialEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl$5(this, p4), new com.yunke.home.model.db.dao.InteractionMaterialDao_Impl$6(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.InteractionMaterialDao_Impl p0)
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

    public java.util.List getByType(int p29, int p30, int p31)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE type=? ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 3);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p30));
        v1_1.bindLong(3, ((long) p31));
        this.__db.assertNotSuspendingTransaction();
        int v4_5 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_4);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_5;
            }
            int v4_10;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_10 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_10 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_10);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_5 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getByType(int p29, int p30, int p31, int p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE livePlatform=? and type=? ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 4);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p30));
        v1_1.bindLong(3, ((long) p31));
        v1_1.bindLong(4, ((long) p32));
        this.__db.assertNotSuspendingTransaction();
        int v4_6 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_5);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_6;
            }
            int v4_13;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_13 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_13 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_13);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_6 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getByTypeAndGroupId(int p29, int p30, int p31, int p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE type=? AND groupId =? ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 4);
        v1_1.bindLong(1, ((long) p30));
        v1_1.bindLong(2, ((long) p29));
        v1_1.bindLong(3, ((long) p31));
        v1_1.bindLong(4, ((long) p32));
        this.__db.assertNotSuspendingTransaction();
        int v4_6 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_5);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_6;
            }
            int v4_13;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_13 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_13 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_13);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_6 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getByTypeAndGroupId(int p29, int p30, int p31, int p32, int p33)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE livePlatform=? and type=? AND groupId =? ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 5);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p31));
        v1_1.bindLong(3, ((long) p30));
        v1_1.bindLong(4, ((long) p32));
        v1_1.bindLong(5, ((long) p33));
        this.__db.assertNotSuspendingTransaction();
        int v4_7 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_6);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_7;
            }
            int v4_16;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_16 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_16 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_16);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_7 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getList(int p29, int p30, int p31, boolean p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE livePlatform=? AND (? = 0 OR type IN (3, 4)) ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 4);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p32));
        v1_1.bindLong(3, ((long) p30));
        v1_1.bindLong(4, ((long) p31));
        this.__db.assertNotSuspendingTransaction();
        int v4_6 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_5);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_6;
            }
            int v4_13;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_13 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_13 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_13);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_6 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getList(int p29, int p30, boolean p31)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE (? = 0 OR type IN (3, 4)) ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 3);
        v1_1.bindLong(1, ((long) p31));
        v1_1.bindLong(2, ((long) p29));
        v1_1.bindLong(3, ((long) p30));
        this.__db.assertNotSuspendingTransaction();
        int v4_5 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_4);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_5;
            }
            int v4_10;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_10 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_10 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_10);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_5 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getListByGroupId(int p29, int p30, int p31, int p32, boolean p33)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE groupId =? and livePlatform=? AND (? = 0 OR type IN (3, 4)) ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 5);
        v1_1.bindLong(1, ((long) p30));
        v1_1.bindLong(2, ((long) p29));
        v1_1.bindLong(3, ((long) p33));
        v1_1.bindLong(4, ((long) p31));
        v1_1.bindLong(5, ((long) p32));
        this.__db.assertNotSuspendingTransaction();
        int v4_7 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_6);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_7;
            }
            int v4_16;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_16 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_16 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_16);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_7 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getListByGroupId(int p29, int p30, int p31, boolean p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE groupId =? AND (? = 0 OR type IN (3, 4)) ORDER BY `order` Asc,updateTime DESC LIMIT ? OFFSET ?", 4);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p32));
        v1_1.bindLong(3, ((long) p30));
        v1_1.bindLong(4, ((long) p31));
        this.__db.assertNotSuspendingTransaction();
        int v4_6 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_5);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_6;
            }
            int v4_13;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_13 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_13 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_13);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_6 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getListByGroupId(int p29, boolean p30)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE groupId =? AND (? = 0 OR type IN (3, 4)) ORDER BY `order` Asc,updateTime DESC ", 2);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p30));
        this.__db.assertNotSuspendingTransaction();
        int v4_2 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_2.getLong(v3_3);
            int v19 = v2_2.getInt(v5_1);
            int v20 = v2_2.getInt(v6_1);
            String v21 = v2_2.getString(v7_1);
            if (!v2_2.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_2.getLong(v8_1));
            } else {
                v15_4 = v4_2;
            }
            int v4_7;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_2.isNull(v9_1)) {
                v4_7 = Long.valueOf(v2_2.getLong(v9_1));
            } else {
                v4_7 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_7);
            if (!v2_2.isNull(v10_1)) {
                v24 = v2_2.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_2.getInt(v11_1);
            if (!v2_2.isNull(v12_1)) {
                v26 = v2_2.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_2.getInt(v13_1)));
            v4_2 = 0;
        }
        v2_2.close();
        v1_1.release();
        return v14_1;
    }

    public java.util.List getListByGroupIdAndLivePlatform(int p29, int p30, boolean p31)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM INTERACTION_TABLE WHERE groupId =? and livePlatform=? AND (? = 0 OR type IN (3, 4)) ORDER BY `order` Asc,updateTime DESC ", 3);
        v1_1.bindLong(1, ((long) p29));
        v1_1.bindLong(2, ((long) p30));
        v1_1.bindLong(3, ((long) p31));
        this.__db.assertNotSuspendingTransaction();
        int v4_5 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "type");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "reply");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "livePlatform");
            java.util.ArrayList v14_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            com.yunke.home.model.db.Converters v15_4;
            long v17 = v2_3.getLong(v3_4);
            int v19 = v2_3.getInt(v5_1);
            int v20 = v2_3.getInt(v6_1);
            String v21 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v15_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v15_4 = v4_5;
            }
            int v4_10;
            java.util.Date v22 = this.__converters.fromTimestamp(v15_4);
            if (!v2_3.isNull(v9_1)) {
                v4_10 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v4_10 = 0;
            }
            String v24;
            java.util.Date v23 = this.__converters.fromTimestamp(v4_10);
            if (!v2_3.isNull(v10_1)) {
                v24 = v2_3.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v26;
            int v25 = v2_3.getInt(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v26 = v2_3.getString(v12_1);
            } else {
                v26 = 0;
            }
            v14_1.add(new com.yunke.home.model.db.table.InteractionMaterialEntity(v17, v19, v20, v21, v22, v23, v24, v25, v26, v2_3.getInt(v13_1)));
            v4_5 = 0;
        }
        v2_3.close();
        v1_1.release();
        return v14_1;
    }

    public Integer getMaxOrder()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT max(`order`) FROM INTERACTION_TABLE ", 0);
        this.__db.assertNotSuspendingTransaction();
        Integer v2_0 = 0;
        android.database.Cursor v4_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_2.moveToFirst()) {
                if (!v4_2.isNull(0)) {
                    v2_0 = Integer.valueOf(v4_2.getInt(0));
                } else {
                }
            }
        } catch (int v1_2) {
            v4_2.close();
            v0_1.release();
            throw v1_2;
        }
        v4_2.close();
        v0_1.release();
        return v2_0;
    }

    public java.util.List getTypeGroup()
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT type FROM INTERACTION_TABLE GROUP BY type", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_2 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v2_1 = new java.util.ArrayList(v4_2.getCount());
        } catch (Throwable v1_1) {
            v4_2.close();
            v0_1.release();
            throw v1_1;
        }
        while (v4_2.moveToNext()) {
            v2_1.add(Integer.valueOf(v4_2.getInt(0)));
        }
        v4_2.close();
        v0_1.release();
        return v2_1;
    }

    public java.util.List getTypeGroup(int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT type FROM INTERACTION_TABLE WHERE groupId=? GROUP BY type", 1);
        v0_1.bindLong(1, ((long) p5));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            Throwable v5_2 = new java.util.ArrayList(v4_1.getCount());
        } catch (Throwable v5_3) {
            v4_1.close();
            v0_1.release();
            throw v5_3;
        }
        while (v4_1.moveToNext()) {
            v5_2.add(Integer.valueOf(v4_1.getInt(0)));
        }
        v4_1.close();
        v0_1.release();
        return v5_2;
    }

    public long insert(com.yunke.home.model.db.table.InteractionMaterialEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfInteractionMaterialEntity.upsertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void rename(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRename.acquire();
        v0_2.bindString(1, p5);
        v0_2.bindLong(2, p3);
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
            this = this.__preparedStmtOfRename;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfRename.release(v0_2);
            throw v3_4;
        }
    }

    public void update(com.yunke.home.model.db.table.InteractionMaterialEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfInteractionMaterialEntity.handle(p2);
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
