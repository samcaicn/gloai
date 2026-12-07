package com.yunke.home.model.db.dao;
public final class CommentMaterialDao_Impl implements com.yunke.home.model.db.dao.CommentMaterialDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfCommentMaterialEntity;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfInteractionMaterialEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRename;

    public CommentMaterialDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p2;
        this.__insertionAdapterOfCommentMaterialEntity = new com.yunke.home.model.db.dao.CommentMaterialDao_Impl$1(this, p2);
        this.__insertionAdapterOfInteractionMaterialEntity = new com.yunke.home.model.db.dao.CommentMaterialDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteById = new com.yunke.home.model.db.dao.CommentMaterialDao_Impl$3(this, p2);
        this.__preparedStmtOfRename = new com.yunke.home.model.db.dao.CommentMaterialDao_Impl$4(this, p2);
        this.__preparedStmtOfDeleteAll = new com.yunke.home.model.db.dao.CommentMaterialDao_Impl$5(this, p2);
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.CommentMaterialDao_Impl p0)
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

    public java.util.List getAll()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT `comment_material_table`.`id` AS `id`, `comment_material_table`.`name` AS `name`, `comment_material_table`.`fileName` AS `fileName`, `comment_material_table`.`url` AS `url`, `comment_material_table`.`keyword` AS `keyword`, `comment_material_table`.`duration` AS `duration`, `comment_material_table`.`size` AS `size`, `comment_material_table`.`createTime` AS `createTime`, `comment_material_table`.`updateTime` AS `updateTime` FROM comment_material_table ", 0);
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
            Long v6_10;
            int v8 = v3_0.getInt(0);
            String v9 = v3_0.getString(1);
            String v10 = v3_0.getString(2);
            String v11 = v3_0.getString(3);
            String v12 = v3_0.getString(4);
            long v13 = v3_0.getLong(5);
            long v15 = v3_0.getLong(6);
            if (!v3_0.isNull(7)) {
                v6_10 = Long.valueOf(v3_0.getLong(7));
            } else {
                v6_10 = 0;
            }
            Long v6_13;
            java.util.Date v17 = this.__converters.fromTimestamp(v6_10);
            if (!v3_0.isNull(8)) {
                v6_13 = Long.valueOf(v3_0.getLong(8));
            } else {
                v6_13 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.CommentMaterialEntity(v8, v9, v10, v11, v12, v13, v15, v17, this.__converters.fromTimestamp(v6_13)));
        }
        v3_0.close();
        v1_1.release();
        return v5_1;
    }

    public java.util.List getEntities(int p28, int p29)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM comment_material_table   ORDER BY updateTime DESC LIMIT ? OFFSET ?", 2);
        v1_1.bindLong(1, ((long) p28));
        v1_1.bindLong(2, ((long) p29));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "url");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "keyword");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "duration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "size");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            Long v14_4;
            int v16 = v2_2.getInt(v3_3);
            String v17 = v2_2.getString(v5_1);
            String v18 = v2_2.getString(v6_1);
            String v19 = v2_2.getString(v7_1);
            String v20 = v2_2.getString(v8_1);
            long v21 = v2_2.getLong(v9_1);
            long v23 = v2_2.getLong(v10_1);
            if (!v2_2.isNull(v11_1)) {
                v14_4 = Long.valueOf(v2_2.getLong(v11_1));
            } else {
                v14_4 = 0;
            }
            Long v14_7;
            java.util.Date v25 = this.__converters.fromTimestamp(v14_4);
            if (!v2_2.isNull(v12_1)) {
                v14_7 = Long.valueOf(v2_2.getLong(v12_1));
            } else {
                v14_7 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.CommentMaterialEntity(v16, v17, v18, v19, v20, v21, v23, v25, this.__converters.fromTimestamp(v14_7)));
        }
        v2_2.close();
        v1_1.release();
        return v13_1;
    }

    public void insert(com.yunke.home.model.db.table.CommentMaterialEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfCommentMaterialEntity.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void insertInteraction(com.yunke.home.model.db.table.InteractionMaterialEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfInteractionMaterialEntity.insert(p2);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v1_2 = this.__db;
            v1_2.endTransaction();
            return;
        } catch (Throwable v2_1) {
            v1_2.__db.endTransaction();
            throw v2_1;
        }
    }

    public void rename(int p4, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRename.acquire();
        v0_2.bindString(1, p5);
        v0_2.bindLong(2, ((long) p4));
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
            this = this.__preparedStmtOfRename;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v4_5) {
            this.__preparedStmtOfRename.release(v0_2);
            throw v4_5;
        }
    }

    public java.util.List search(String p28, int p29, int p30)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM comment_material_table WHERE name like ?  ORDER BY updateTime DESC LIMIT ? OFFSET ?", 3);
        v1_1.bindString(1, p28);
        v1_1.bindLong(2, ((long) p29));
        v1_1.bindLong(3, ((long) p30));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "name");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "url");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "keyword");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "duration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "size");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            Long v14_4;
            int v16 = v2_3.getInt(v3_4);
            String v17 = v2_3.getString(v5_1);
            String v18 = v2_3.getString(v6_1);
            String v19 = v2_3.getString(v7_1);
            String v20 = v2_3.getString(v8_1);
            long v21 = v2_3.getLong(v9_1);
            long v23 = v2_3.getLong(v10_1);
            if (!v2_3.isNull(v11_1)) {
                v14_4 = Long.valueOf(v2_3.getLong(v11_1));
            } else {
                v14_4 = 0;
            }
            Long v14_7;
            java.util.Date v25 = this.__converters.fromTimestamp(v14_4);
            if (!v2_3.isNull(v12_1)) {
                v14_7 = Long.valueOf(v2_3.getLong(v12_1));
            } else {
                v14_7 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.CommentMaterialEntity(v16, v17, v18, v19, v20, v21, v23, v25, this.__converters.fromTimestamp(v14_7)));
        }
        v2_3.close();
        v1_1.release();
        return v13_1;
    }
}
