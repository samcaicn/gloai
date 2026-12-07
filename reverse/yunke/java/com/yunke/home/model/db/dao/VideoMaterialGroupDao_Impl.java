package com.yunke.home.model.db.dao;
public final class VideoMaterialGroupDao_Impl implements com.yunke.home.model.db.dao.VideoMaterialGroupDao {
    private final com.yunke.home.model.db.Converters __converters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfVideoMaterialGroupEntity;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDeleteVideoMaterialGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateGroup;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateVideoMaterialGroupName;

    public VideoMaterialGroupDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__converters = new com.yunke.home.model.db.Converters();
        this.__db = p2;
        this.__insertionAdapterOfVideoMaterialGroupEntity = new com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl$1(this, p2);
        this.__preparedStmtOfUpdateGroup = new com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl$2(this, p2);
        this.__preparedStmtOfDeleteVideoMaterialGroup = new com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateVideoMaterialGroupName = new com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl$4(this, p2);
        return;
    }

    public static bridge synthetic com.yunke.home.model.db.Converters a(com.yunke.home.model.db.dao.VideoMaterialGroupDao_Impl p0)
    {
        return p0.__converters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public long addVideoMaterialGroup(com.yunke.home.model.db.table.VideoMaterialGroupEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__insertionAdapterOfVideoMaterialGroupEntity.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v2_2 = this.__db;
            v2_2.endTransaction();
            return v0_3;
        } catch (Throwable v3_1) {
            v2_2.__db.endTransaction();
            throw v3_1;
        }
    }

    public void deleteVideoMaterialGroup(int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDeleteVideoMaterialGroup.acquire();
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
            this = this.__preparedStmtOfDeleteVideoMaterialGroup;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_4) {
            this.__preparedStmtOfDeleteVideoMaterialGroup.release(v0_2);
            throw v5_4;
        }
    }

    public java.util.List getAll()
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT `video_material_group_table`.`id` AS `id`, `video_material_group_table`.`groupName` AS `groupName`, `video_material_group_table`.`createTime` AS `createTime`, `video_material_group_table`.`updateTime` AS `updateTime`, `video_material_group_table`.`allVideoDuration` AS `allVideoDuration`, `video_material_group_table`.`fileCount` AS `fileCount` FROM video_material_group_table ORDER BY updateTime DESC", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v4.getCount());
        } catch (Throwable v0_4) {
            Throwable v14_1 = v0_4;
            v4.close();
            v2.release();
            throw v14_1;
        }
        while (v4.moveToNext()) {
            int v5_5;
            int v7 = v4.getInt(0);
            String v8 = v4.getString(1);
            if (!v4.isNull(2)) {
                v5_5 = Long.valueOf(v4.getLong(2));
            } else {
                v5_5 = 0;
            }
            int v5_8;
            java.util.Date v9 = this.__converters.fromTimestamp(v5_5);
            if (!v4.isNull(3)) {
                v5_8 = Long.valueOf(v4.getLong(3));
            } else {
                v5_8 = 0;
            }
            v0_2.add(new com.yunke.home.model.db.table.VideoMaterialGroupEntity(v7, v8, v9, this.__converters.fromTimestamp(v5_8), v4.getLong(4), v4.getInt(5)));
        }
        v4.close();
        v2.release();
        return v0_2;
    }

    public java.util.List getAllVideoMaterialGroup(int p21, int p22)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM video_material_group_table ORDER BY updateTime DESC LIMIT ? OFFSET ?", 2);
        v1_1.bindLong(1, ((long) p21));
        v1_1.bindLong(2, ((long) p22));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "groupName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "createTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "updateTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "allVideoDuration");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "fileCount");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_2.getCount());
        } catch (Throwable v0_1) {
            v2_2.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            Long v11_4;
            int v13 = v2_2.getInt(v3_3);
            String v14 = v2_2.getString(v5_1);
            if (!v2_2.isNull(v6_1)) {
                v11_4 = Long.valueOf(v2_2.getLong(v6_1));
            } else {
                v11_4 = 0;
            }
            Long v11_7;
            java.util.Date v15 = this.__converters.fromTimestamp(v11_4);
            if (!v2_2.isNull(v7_1)) {
                v11_7 = Long.valueOf(v2_2.getLong(v7_1));
            } else {
                v11_7 = 0;
            }
            v10_1.add(new com.yunke.home.model.db.table.VideoMaterialGroupEntity(v13, v14, v15, this.__converters.fromTimestamp(v11_7), v2_2.getLong(v8_1), v2_2.getInt(v9_1)));
        }
        v2_2.close();
        v1_1.release();
        return v10_1;
    }

    public com.yunke.home.model.db.table.VideoMaterialGroupEntity getVideoMaterialGroup(int p20)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from video_material_group_table where id=?", 1);
        v1_1.bindLong(1, ((long) p20));
        this.__db.assertNotSuspendingTransaction();
        com.yunke.home.model.db.table.VideoMaterialGroupEntity v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            long v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "id");
            com.yunke.home.model.db.Converters v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "groupName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "createTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "updateTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "allVideoDuration");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_1, "fileCount");
        } catch (com.yunke.home.model.db.Converters v0_1) {
            v2_1.close();
            v1_1.release();
            throw v0_1;
        }
        if (v2_1.moveToFirst()) {
            long v3_4;
            int v12 = v2_1.getInt(v3_2);
            String v13 = v2_1.getString(v5_1);
            if (!v2_1.isNull(v6_1)) {
                v3_4 = Long.valueOf(v2_1.getLong(v6_1));
            } else {
                v3_4 = 0;
            }
            java.util.Date v14 = this.__converters.fromTimestamp(v3_4);
            if (!v2_1.isNull(v7_1)) {
                v4 = Long.valueOf(v2_1.getLong(v7_1));
            } else {
            }
            v4 = new com.yunke.home.model.db.table.VideoMaterialGroupEntity(v12, v13, v14, this.__converters.fromTimestamp(v4), v2_1.getLong(v8_1), v2_1.getInt(v9_1));
        }
        v2_1.close();
        v1_1.release();
        return v4;
    }

    public Integer getVideoMaterialGroupFromName(String p4)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select id from video_material_group_table where groupName=?", 1);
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

    public java.util.List searchVideoMaterialGroup(String p21, int p22, int p23)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM video_material_group_table WHERE groupName like ? ORDER BY updateTime DESC LIMIT ? OFFSET ?", 3);
        v1_1.bindString(1, p21);
        v1_1.bindLong(2, ((long) p22));
        v1_1.bindLong(3, ((long) p23));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        try {
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "groupName");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "createTime");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "updateTime");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "allVideoDuration");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "fileCount");
            java.util.ArrayList v10_1 = new java.util.ArrayList(v2_3.getCount());
        } catch (Throwable v0_1) {
            v2_3.close();
            v1_1.release();
            throw v0_1;
        }
        while (v2_3.moveToNext()) {
            Long v11_4;
            int v13 = v2_3.getInt(v3_4);
            String v14 = v2_3.getString(v5_1);
            if (!v2_3.isNull(v6_1)) {
                v11_4 = Long.valueOf(v2_3.getLong(v6_1));
            } else {
                v11_4 = 0;
            }
            Long v11_7;
            java.util.Date v15 = this.__converters.fromTimestamp(v11_4);
            if (!v2_3.isNull(v7_1)) {
                v11_7 = Long.valueOf(v2_3.getLong(v7_1));
            } else {
                v11_7 = 0;
            }
            v10_1.add(new com.yunke.home.model.db.table.VideoMaterialGroupEntity(v13, v14, v15, this.__converters.fromTimestamp(v11_7), v2_3.getLong(v8_1), v2_3.getInt(v9_1)));
        }
        v2_3.close();
        v1_1.release();
        return v10_1;
    }

    public void updateGroup(int p5, int p6, long p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateGroup.acquire();
        v0_2.bindLong(1, ((long) p6));
        v0_2.bindLong(2, p7);
        v0_2.bindLong(3, ((long) p5));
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
            this = this.__preparedStmtOfUpdateGroup;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v5_5) {
            this.__preparedStmtOfUpdateGroup.release(v0_2);
            throw v5_5;
        }
    }

    public void updateVideoMaterialGroupName(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateVideoMaterialGroupName.acquire();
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
            this = this.__preparedStmtOfUpdateVideoMaterialGroupName;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v4_5) {
            this.__preparedStmtOfUpdateVideoMaterialGroupName.release(v0_2);
            throw v4_5;
        }
    }
}
