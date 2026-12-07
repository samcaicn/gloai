package com.yunke.home.model.db.dao;
public final class VideoMaterialDao_Impl implements com.yunke.home.model.db.dao.VideoMaterialDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfVideoMaterialEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfChangeVideoMaterialName;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVideoMaterial;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVideoMaterialFromGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateFilePath;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateOrder;

    public VideoMaterialDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p2;
        this.__insertionAdapterOfVideoMaterialEntity = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl$1(this, p2);
        this.__preparedStmtOfDeleteVideoMaterial = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteVideoMaterialFromGroup = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl$3(this, p2);
        this.__preparedStmtOfChangeVideoMaterialName = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateFilePath = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl$5(this, p2);
        this.__preparedStmtOfUpdateOrder = new com.yunke.home.model.db.dao.VideoMaterialDao_Impl$6(this, p2);
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.VideoMaterialDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long addVideoMaterial(com.yunke.home.model.db.table.VideoMaterialEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfVideoMaterialEntity.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void changeVideoMaterialName(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfChangeVideoMaterialName.acquire();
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
            this = this.__preparedStmtOfChangeVideoMaterialName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v4_5) {
            this.__preparedStmtOfChangeVideoMaterialName.release(v0_2);
            throw v4_5;
        }
    }

    public void deleteVideoMaterial(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVideoMaterial.acquire();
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
            this = this.__preparedStmtOfDeleteVideoMaterial;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_4) {
            this.__preparedStmtOfDeleteVideoMaterial.release(v0_2);
            throw v5_4;
        }
    }

    public void deleteVideoMaterialFromGroup(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVideoMaterialFromGroup.acquire();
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
            this = this.__preparedStmtOfDeleteVideoMaterialFromGroup;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_4) {
            this.__preparedStmtOfDeleteVideoMaterialFromGroup.release(v0_2);
            throw v5_4;
        }
    }

    public com.yunke.home.model.db.table.VideoMaterialEntity findVideoMaterial(int p26, String p27)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from video_material_table where id=? and fileAliasing=?", 2);
        v1_1.bindLong(1, ((long) p26));
        v1_1.bindString(2, p27);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.table.VideoMaterialEntity v4_0 = 0;
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            long v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            com.yunke.home.model.db.Converters v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "filePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "videoDuration");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "fileAliasing");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "order");
        } catch (com.yunke.home.model.db.Converters v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        if (v2_2.moveToFirst()) {
            long v3_5;
            int v15 = v2_2.getInt(v3_2);
            int v16 = v2_2.getInt(v5_1);
            String v17 = v2_2.getString(v6_1);
            String v18 = v2_2.getString(v7_1);
            if (!v2_2.isNull(v8_1)) {
                v3_5 = Long.valueOf(v2_2.getLong(v8_1));
            } else {
                v3_5 = 0;
            }
            java.util.Date v19 = this.__converters.fromTimestamp(v3_5);
            if (!v2_2.isNull(v9_1)) {
                v4_0 = Long.valueOf(v2_2.getLong(v9_1));
            } else {
            }
            v4_0 = new com.yunke.home.model.db.table.VideoMaterialEntity(v15, v16, v17, v18, v19, this.__converters.fromTimestamp(v4_0), v2_2.getLong(v10_1), v2_2.getString(v11_1), v2_2.getInt(v12_1));
        }
        v2_2.close();
        v1_1.release();
        return v4_0;
    }

    public java.util.List getVideoMaterial(int p27, int p28, int p29)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from video_material_table where groupId=?  ORDER BY `order` asc LIMIT ? OFFSET ?", 3);
        v1_1.bindLong(1, ((long) p27));
        v1_1.bindLong(2, ((long) p28));
        v1_1.bindLong(3, ((long) p29));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "filePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "videoDuration");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileAliasing");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            Long v14_4;
            int v16 = v2_3.getInt(v3_4);
            int v17 = v2_3.getInt(v5_1);
            String v18 = v2_3.getString(v6_1);
            String v19 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v14_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v14_4 = 0;
            }
            Long v14_7;
            java.util.Date v20 = this.__converters.fromTimestamp(v14_4);
            if (!v2_3.isNull(v9_1)) {
                v14_7 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v14_7 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.VideoMaterialEntity(v16, v17, v18, v19, v20, this.__converters.fromTimestamp(v14_7), v2_3.getLong(v10_1), v2_3.getString(v11_1), v2_3.getInt(v12_1)));
        }
        v2_3.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List getVideoMaterial(java.util.List p27)
    {
        androidx.room.RoomSQLiteQuery v1_2 = androidx.room.util.StringUtil.newStringBuilder();
        v1_2.append("select * from video_material_table where groupId in (");
        android.database.Cursor v2_5 = p27.size();
        androidx.room.util.StringUtil.appendPlaceholders(v1_2, v2_5);
        v1_2.append(")  ORDER BY `order` asc");
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire(v1_2.toString(), v2_5);
        android.database.Cursor v2_0 = p27.iterator();
        int v4_0 = 1;
        while (v2_0.hasNext()) {
            v1_1.bindLong(v4_0, ((long) ((Integer) v2_0.next()).intValue()));
            v4_0++;
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "filePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "videoDuration");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileAliasing");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "order");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            Long v14_4;
            int v16 = v2_3.getInt(v3_3);
            int v17 = v2_3.getInt(v5_6);
            String v18 = v2_3.getString(v6_1);
            String v19 = v2_3.getString(v7_1);
            if (!v2_3.isNull(v8_1)) {
                v14_4 = Long.valueOf(v2_3.getLong(v8_1));
            } else {
                v14_4 = 0;
            }
            Long v14_7;
            java.util.Date v20 = this.__converters.fromTimestamp(v14_4);
            if (!v2_3.isNull(v9_1)) {
                v14_7 = Long.valueOf(v2_3.getLong(v9_1));
            } else {
                v14_7 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.VideoMaterialEntity(v16, v17, v18, v19, v20, this.__converters.fromTimestamp(v14_7), v2_3.getLong(v10_1), v2_3.getString(v11_1), v2_3.getInt(v12_1)));
        }
        v2_3.close();
        v1_1.release();
        return v13_1;
    }

    public java.util.List getVideoMaterialList()
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select `video_material_table`.`id` AS `id`, `video_material_table`.`groupId` AS `groupId`, `video_material_table`.`fileName` AS `fileName`, `video_material_table`.`filePath` AS `filePath`, `video_material_table`.`createTime` AS `createTime`, `video_material_table`.`updateTime` AS `updateTime`, `video_material_table`.`videoDuration` AS `videoDuration`, `video_material_table`.`fileAliasing` AS `fileAliasing`, `video_material_table`.`order` AS `order` from video_material_table  ORDER BY `order` asc ", 0);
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
            int v6_7;
            int v8 = v3_0.getInt(0);
            int v9 = v3_0.getInt(1);
            String v10 = v3_0.getString(2);
            String v11 = v3_0.getString(3);
            if (!v3_0.isNull(4)) {
                v6_7 = Long.valueOf(v3_0.getLong(4));
            } else {
                v6_7 = 0;
            }
            int v6_10;
            java.util.Date v12 = this.__converters.fromTimestamp(v6_7);
            if (!v3_0.isNull(5)) {
                v6_10 = Long.valueOf(v3_0.getLong(5));
            } else {
                v6_10 = 0;
            }
            v5_1.add(new com.yunke.home.model.db.table.VideoMaterialEntity(v8, v9, v10, v11, v12, this.__converters.fromTimestamp(v6_10), v3_0.getLong(6), v3_0.getString(7), v3_0.getInt(8)));
        }
        v3_0.close();
        v1_1.release();
        return v5_1;
    }

    public java.util.List getVideoMaterialListByGroup(int p27)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from video_material_table where groupId=?  ORDER BY `order` asc ", 1);
        v1_1.bindLong(1, ((long) p27));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "groupId");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "fileName");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "filePath");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "updateTime");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "videoDuration");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "fileAliasing");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "order");
            java.util.ArrayList v13_1 = new java.util.ArrayList(v2_1.getCount());
        } catch (Throwable v0_1) {
            v2_1.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_1.moveToNext()) {
            Long v14_4;
            int v16 = v2_1.getInt(v3_2);
            int v17 = v2_1.getInt(v5_1);
            String v18 = v2_1.getString(v6_1);
            String v19 = v2_1.getString(v7_1);
            if (!v2_1.isNull(v8_1)) {
                v14_4 = Long.valueOf(v2_1.getLong(v8_1));
            } else {
                v14_4 = 0;
            }
            Long v14_7;
            java.util.Date v20 = this.__converters.fromTimestamp(v14_4);
            if (!v2_1.isNull(v9_1)) {
                v14_7 = Long.valueOf(v2_1.getLong(v9_1));
            } else {
                v14_7 = 0;
            }
            v13_1.add(new com.yunke.home.model.db.table.VideoMaterialEntity(v16, v17, v18, v19, v20, this.__converters.fromTimestamp(v14_7), v2_1.getLong(v10_1), v2_1.getString(v11_1), v2_1.getInt(v12_1)));
        }
        v2_1.close();
        v1_1.release();
        return v13_1;
    }

    public Integer hasFile(String p4, int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id from video_material_table where filePath=? and id != ? limit 1", 2);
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

    public Integer hasFileByGroupId(String p4, int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT id from video_material_table where filePath=? and groupId != ? limit 1", 2);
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

    public Integer isExist(int p5)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from video_material_table where id=?", 1);
        v0_1.bindLong(1, ((long) p5));
        this.__db.assertNotSuspendingTransaction();
        Integer v1_1 = 0;
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v4_1.moveToFirst()) {
                if (!v4_1.isNull(0)) {
                    v1_1 = Integer.valueOf(v4_1.getInt(0));
                } else {
                }
            }
        } catch (int v5_2) {
            v4_1.close();
            v0_1.release();
            throw v5_2;
        }
        v4_1.close();
        v0_1.release();
        return v1_1;
    }

    public void updateFilePath(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateFilePath.acquire();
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
            this = this.__preparedStmtOfUpdateFilePath;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v4_5) {
            this.__preparedStmtOfUpdateFilePath.release(v0_2);
            throw v4_5;
        }
    }

    public void updateOrder(int p5, int p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateOrder.acquire();
        v0_2.bindLong(1, ((long) p6));
        v0_2.bindLong(2, ((long) p5));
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
