package com.yunke.repository.db.dao;
public final class TokerTiktokAvatarDao_Impl implements com.yunke.repository.db.dao.TokerTiktokAvatarDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfTokerTiktokAvatarModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfTokerTiktokAvatarModel;

    public TokerTiktokAvatarDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfTokerTiktokAvatarModel = new com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl$1(this, p2);
        this.__updateAdapterOfTokerTiktokAvatarModel = new com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl$2(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl$3(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.TokerTiktokAvatarDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public void delAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfDelAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfDelAll.release(v0_2);
            throw v1_2;
        }
    }

    public void insertAvatar(com.yunke.repository.db.table.TokerTiktokAvatarModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfTokerTiktokAvatarModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public com.yunke.repository.db.table.TokerTiktokAvatarModel queryAvatarByImgPath(String p14)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM toker_tiktok_avatar_table  where  imgPath=?", 1);
        if (p14 != null) {
            v2.bindString(1, p14);
        } else {
            v2.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TokerTiktokAvatarModel v1_1 = 0;
        android.database.Cursor v14_1 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            com.yunke.repository.db.DataConverters v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "tiktokId");
            com.yunke.repository.db.DataConverters v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "imgPath");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "url");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "createTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "uploadTime");
        } catch (com.yunke.repository.db.DataConverters v0_13) {
            v14_1.close();
            v2.release();
            throw v0_13;
        }
        if (v14_1.moveToFirst()) {
            String v8;
            if (!v14_1.isNull(v0_3)) {
                v8 = v14_1.getString(v0_3);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v14_1.isNull(v3_1)) {
                v9 = v14_1.getString(v3_1);
            } else {
                v9 = 0;
            }
            String v10;
            if (!v14_1.isNull(v4_1)) {
                v10 = v14_1.getString(v4_1);
            } else {
                v10 = 0;
            }
            com.yunke.repository.db.DataConverters v0_10;
            if (!v14_1.isNull(v5_1)) {
                v0_10 = Long.valueOf(v14_1.getLong(v5_1));
            } else {
                v0_10 = 0;
            }
            java.util.Date v11 = this.__dataConverters.fromTimestamp(v0_10);
            if (!v14_1.isNull(v6_1)) {
                v1_1 = Long.valueOf(v14_1.getLong(v6_1));
            } else {
            }
            v1_1 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(v8, v9, v10, v11, this.__dataConverters.fromTimestamp(v1_1));
        }
        v14_1.close();
        v2.release();
        return v1_1;
    }

    public com.yunke.repository.db.table.TokerTiktokAvatarModel queryAvatarPathByTiktokId(String p14)
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM toker_tiktok_avatar_table  where  tiktokId=? ", 1);
        if (p14 != null) {
            v2.bindString(1, p14);
        } else {
            v2.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        com.yunke.repository.db.table.TokerTiktokAvatarModel v1_1 = 0;
        android.database.Cursor v14_1 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            com.yunke.repository.db.DataConverters v0_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "tiktokId");
            com.yunke.repository.db.DataConverters v3_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "imgPath");
            int v4_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "url");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "createTime");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v14_1, "uploadTime");
        } catch (com.yunke.repository.db.DataConverters v0_13) {
            v14_1.close();
            v2.release();
            throw v0_13;
        }
        if (v14_1.moveToFirst()) {
            String v8;
            if (!v14_1.isNull(v0_3)) {
                v8 = v14_1.getString(v0_3);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v14_1.isNull(v3_1)) {
                v9 = v14_1.getString(v3_1);
            } else {
                v9 = 0;
            }
            String v10;
            if (!v14_1.isNull(v4_1)) {
                v10 = v14_1.getString(v4_1);
            } else {
                v10 = 0;
            }
            com.yunke.repository.db.DataConverters v0_10;
            if (!v14_1.isNull(v5_1)) {
                v0_10 = Long.valueOf(v14_1.getLong(v5_1));
            } else {
                v0_10 = 0;
            }
            java.util.Date v11 = this.__dataConverters.fromTimestamp(v0_10);
            if (!v14_1.isNull(v6_1)) {
                v1_1 = Long.valueOf(v14_1.getLong(v6_1));
            } else {
            }
            v1_1 = new com.yunke.repository.db.table.TokerTiktokAvatarModel(v8, v9, v10, v11, this.__dataConverters.fromTimestamp(v1_1));
        }
        v14_1.close();
        v2.release();
        return v1_1;
    }

    public java.util.List queryAvatarPathByTiktokId()
    {
        androidx.room.RoomSQLiteQuery v2 = androidx.room.RoomSQLiteQuery.acquire("SELECT `toker_tiktok_avatar_table`.`tiktokId` AS `tiktokId`, `toker_tiktok_avatar_table`.`imgPath` AS `imgPath`, `toker_tiktok_avatar_table`.`url` AS `url`, `toker_tiktok_avatar_table`.`createTime` AS `createTime`, `toker_tiktok_avatar_table`.`uploadTime` AS `uploadTime` FROM toker_tiktok_avatar_table", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4 = androidx.room.util.DBUtil.query(this.__db, v2, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v4.getCount());
        } catch (Throwable v0_5) {
            v4.close();
            v2.release();
            throw v0_5;
        }
        while (v4.moveToNext()) {
            String v7;
            if (!v4.isNull(0)) {
                v7 = v4.getString(0);
            } else {
                v7 = 0;
            }
            String v8;
            if (!v4.isNull(1)) {
                v8 = v4.getString(1);
            } else {
                v8 = 0;
            }
            String v9;
            if (!v4.isNull(2)) {
                v9 = v4.getString(2);
            } else {
                v9 = 0;
            }
            Long v5_10;
            if (!v4.isNull(3)) {
                v5_10 = Long.valueOf(v4.getLong(3));
            } else {
                v5_10 = 0;
            }
            Long v5_13;
            java.util.Date v10 = this.__dataConverters.fromTimestamp(v5_10);
            if (!v4.isNull(4)) {
                v5_13 = Long.valueOf(v4.getLong(4));
            } else {
                v5_13 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.TokerTiktokAvatarModel(v7, v8, v9, v10, this.__dataConverters.fromTimestamp(v5_13)));
        }
        v4.close();
        v2.release();
        return v0_2;
    }

    public void updateAvatar(com.yunke.repository.db.table.TokerTiktokAvatarModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfTokerTiktokAvatarModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
