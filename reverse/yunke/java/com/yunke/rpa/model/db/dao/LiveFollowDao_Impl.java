package com.yunke.rpa.model.db.dao;
public final class LiveFollowDao_Impl implements com.yunke.rpa.model.db.dao.LiveFollowDao {
    private final com.yunke.rpa.model.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfFollowEntity;

    public LiveFollowDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__dataConverters = new com.yunke.rpa.model.db.DataConverters();
        this.__db = p4;
        this.__upsertionAdapterOfFollowEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.rpa.model.db.dao.LiveFollowDao_Impl$1(this, p4), new com.yunke.rpa.model.db.dao.LiveFollowDao_Impl$2(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.rpa.model.db.DataConverters a(com.yunke.rpa.model.db.dao.LiveFollowDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public java.util.List findUnUploadList(long p24, int p26, int p27)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from live_follow_table where taskId=? and isUpload = 0  order by recordTime asc limit ? offset ?", 3);
        v1_1.bindLong(1, p24);
        v1_1.bindLong(2, ((long) p27));
        v1_1.bindLong(3, ((long) p26));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        int v6_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "taskId");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "nickname");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "total");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "recordTime");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "isUpload");
        java.util.ArrayList v12_1 = new java.util.ArrayList(v2_3.getCount());
        while (v2_3.moveToNext()) {
            int v13_4;
            int v15 = v2_3.getInt(v6_2);
            long v16 = v2_3.getLong(v7_1);
            String v18 = v2_3.getString(v8_1);
            long v19 = v2_3.getLong(v9_1);
            if (!v2_3.isNull(v10_1)) {
                v13_4 = Long.valueOf(v2_3.getLong(v10_1));
            } else {
                v13_4 = 0;
            }
            java.util.Date v21 = this.__dataConverters.fromTimestamp(v13_4);
            if (v21 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v22;
                if (v2_3.getInt(v11_1) == 0) {
                    v22 = 0;
                } else {
                    v22 = 1;
                }
                v12_1.add(new com.yunke.rpa.model.db.FollowEntity(v15, v16, v18, v19, v21, v22));
            }
        }
        v2_3.close();
        v1_1.release();
        return v12_1;
    }

    public int getTotalCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select total from live_follow_table where taskId=? order by recordTime desc limit 1", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        int v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                v4 = v2_1.getInt(0);
            }
        } catch (Throwable v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public int getUnUploadCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select count(id) from live_follow_table where taskId=? and isUpload = 0", 1);
        v0_1.bindLong(1, p3);
        this.__db.assertNotSuspendingTransaction();
        int v4 = 0;
        android.database.Cursor v2_1 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            if (v2_1.moveToFirst()) {
                v4 = v2_1.getInt(0);
            }
        } catch (Throwable v3_2) {
            v2_1.close();
            v0_1.release();
            throw v3_2;
        }
        v2_1.close();
        v0_1.release();
        return v4;
    }

    public void updateUploadState(long p5, java.util.List p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("update live_follow_table set isUpload = 1 where taskId=");
        v0_3.append("?");
        v0_3.append(" and isUpload = 0 and id in (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p7.size());
        v0_3.append(")");
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__db.compileStatement(v0_3.toString());
        v0_2.bindLong(1, p5);
        Throwable v5_1 = p7.iterator();
        int v6 = 2;
        while (v5_1.hasNext()) {
            v0_2.bindLong(v6, ((long) ((Integer) v5_1.next()).intValue()));
            v6++;
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            androidx.room.RoomDatabase v4_1 = this.__db;
            v4_1.endTransaction();
            return;
        } catch (Throwable v5_4) {
            v4_1.__db.endTransaction();
            throw v5_4;
        }
    }

    public void upsert(com.yunke.rpa.model.db.FollowEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfFollowEntity.upsert(p2);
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
