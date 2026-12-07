package com.yunke.rpa.model.db.dao;
public final class LiveBarrageDao_Impl implements com.yunke.rpa.model.db.dao.LiveBarrageDao {
    private final com.yunke.rpa.model.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateCloudUuid;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateMessageKey;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfBarrageEntity;

    public LiveBarrageDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__dataConverters = new com.yunke.rpa.model.db.DataConverters();
        this.__db = p4;
        this.__preparedStmtOfUpdateMessageKey = new com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl$1(this, p4);
        this.__preparedStmtOfUpdateCloudUuid = new com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl$2(this, p4);
        this.__upsertionAdapterOfBarrageEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl$3(this, p4), new com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl$4(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.rpa.model.db.DataConverters a(com.yunke.rpa.model.db.dao.LiveBarrageDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public com.yunke.rpa.model.db.BarrageEntity findBarrage(long p32, String p34, int p35)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM live_barrage_table \n    WHERE taskId = ? \n    AND msg = ? \n    AND msgType = ? \n    AND (strftime(\'%s\', CURRENT_TIMESTAMP) * 1000 - recordTime) < 3000\n", 3);
        v1_1.bindLong(1, p32);
        v1_1.bindString(2, p34);
        v1_1.bindLong(3, ((long) p35));
        this.__db.assertNotSuspendingTransaction();
        com.yunke.rpa.model.db.BarrageEntity v5_0 = 0;
        android.database.Cursor v2_3 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        Long v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "taskId");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "nickname");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "uid");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "hideNickName");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "msg");
        int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "recordTime");
        int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "isUpload");
        int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "msgKey");
        int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "msgType");
        String v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_3, "cloudUuid");
        if (v2_3.moveToFirst()) {
            String v23;
            long v18 = v2_3.getLong(v6_1);
            long v20 = v2_3.getLong(v7_1);
            String v22 = v2_3.getString(v8_1);
            if (!v2_3.isNull(v9_1)) {
                v23 = v2_3.getString(v9_1);
            } else {
                v23 = 0;
            }
            int v24;
            if (v2_3.getInt(v10_1) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            Long v6_7;
            String v25 = v2_3.getString(v11_1);
            if (!v2_3.isNull(v12_1)) {
                v6_7 = Long.valueOf(v2_3.getLong(v12_1));
            } else {
                v6_7 = 0;
            }
            java.util.Date v26 = this.__dataConverters.fromTimestamp(v6_7);
            if (v26 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v27;
                if (v2_3.getInt(v13_1) == 0) {
                    v27 = 0;
                } else {
                    v27 = 1;
                }
                String v28;
                if (!v2_3.isNull(v14_1)) {
                    v28 = v2_3.getString(v14_1);
                } else {
                    v28 = 0;
                }
                Integer v29;
                if (!v2_3.isNull(v15_1)) {
                    v29 = Integer.valueOf(v2_3.getInt(v15_1));
                } else {
                    v29 = 0;
                }
                if (!v2_3.isNull(v3_2)) {
                    v5_0 = v2_3.getString(v3_2);
                }
                v5_0 = new com.yunke.rpa.model.db.BarrageEntity(v18, v20, v22, v23, v24, v25, v26, v27, v28, v29, v5_0);
            }
        }
        v2_3.close();
        v1_1.release();
        return v5_0;
    }

    public java.util.List findUnUploadBarrageList(long p32)
    {
        androidx.room.RoomSQLiteQuery v1_9 = androidx.room.RoomSQLiteQuery.acquire("select * from live_barrage_table where taskId=? and isUpload = 0 order by recordTime asc limit 100", 1);
        v1_9.bindLong(1, p32);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_9, 0, 0);
        try {
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "taskId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "nickname");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "uid");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "hideNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msg");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "recordTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "isUpload");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgType");
            int v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "cloudUuid");
            java.util.ArrayList v4_2 = new java.util.ArrayList(v3_0.getCount());
        } catch (IllegalStateException v0_1) {
            androidx.room.RoomSQLiteQuery v30_1 = v1_9;
            v3_0.close();
            v30_1.release();
            throw v0_1;
        }
        while (v3_0.moveToNext()) {
            String v22;
            long v17 = v3_0.getLong(v6_1);
            long v19 = v3_0.getLong(v7_1);
            String v21 = v3_0.getString(v8_1);
            if (!v3_0.isNull(v9_1)) {
                v22 = v3_0.getString(v9_1);
            } else {
                v22 = 0;
            }
            int v23;
            if (v3_0.getInt(v10_1) == 0) {
                v23 = 0;
            } else {
                v23 = 1;
            }
            Long v5_7;
            String v24 = v3_0.getString(v11_1);
            if (!v3_0.isNull(v12_1)) {
                v5_7 = Long.valueOf(v3_0.getLong(v12_1));
            } else {
                v5_7 = 0;
            }
            v30_1 = v1_9;
            java.util.Date v25_1 = this.__dataConverters.fromTimestamp(v5_7);
            if (v25_1 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v26;
                if (v3_0.getInt(v13_1) == 0) {
                    v26 = 0;
                } else {
                    v26 = 1;
                }
                String v27;
                if (!v3_0.isNull(v14_1)) {
                    v27 = v3_0.getString(v14_1);
                } else {
                    v27 = 0;
                }
                Integer v28;
                if (!v3_0.isNull(v15_1)) {
                    v28 = Integer.valueOf(v3_0.getInt(v15_1));
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v3_0.isNull(v2_2)) {
                    v29 = v3_0.getString(v2_2);
                } else {
                    v29 = 0;
                }
                v4_2.add(new com.yunke.rpa.model.db.BarrageEntity(v17, v19, v21, v22, v23, v24, v25_1, v26, v27, v28, v29));
                v1_9 = v30_1;
            }
        }
        androidx.room.RoomSQLiteQuery v30_0 = v1_9;
        v3_0.close();
        v30_0.release();
        return v4_2;
    }

    public int getTotalCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT count(id) FROM LIVE_BARRAGE_TABLE WHERE taskId=?", 1);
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

    public int getTotalUserCount(long p3)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM (SELECT uid FROM LIVE_BARRAGE_TABLE WHERE taskId=? GROUP BY uid)", 1);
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
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select count(id) from live_barrage_table where taskId=? and isUpload = 0", 1);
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

    public java.util.List queryAllBarrage(long p32, int p34)
    {
        androidx.room.RoomSQLiteQuery v1_10 = androidx.room.RoomSQLiteQuery.acquire("select * from live_barrage_table where taskId=? and msgType = 0 and msgKey = \'\' order by recordTime desc limit ?", 2);
        v1_10.bindLong(1, p32);
        v1_10.bindLong(2, ((long) p34));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_10, 0, 0);
        try {
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "id");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "nickname");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "uid");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "hideNickName");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msg");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "recordTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isUpload");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgKey");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "msgType");
            int v3_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "cloudUuid");
            java.util.ArrayList v4_2 = new java.util.ArrayList(v2_2.getCount());
        } catch (IllegalStateException v0_1) {
            androidx.room.RoomSQLiteQuery v30_1 = v1_10;
            v2_2.close();
            v30_1.release();
            throw v0_1;
        }
        while (v2_2.moveToNext()) {
            String v22;
            long v17 = v2_2.getLong(v6_1);
            long v19 = v2_2.getLong(v7_1);
            String v21 = v2_2.getString(v8_1);
            if (!v2_2.isNull(v9_1)) {
                v22 = v2_2.getString(v9_1);
            } else {
                v22 = 0;
            }
            int v23;
            if (v2_2.getInt(v10_1) == 0) {
                v23 = 0;
            } else {
                v23 = 1;
            }
            Long v5_7;
            String v24 = v2_2.getString(v11_1);
            if (!v2_2.isNull(v12_1)) {
                v5_7 = Long.valueOf(v2_2.getLong(v12_1));
            } else {
                v5_7 = 0;
            }
            v30_1 = v1_10;
            java.util.Date v25_1 = this.__dataConverters.fromTimestamp(v5_7);
            if (v25_1 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v26;
                if (v2_2.getInt(v13_1) == 0) {
                    v26 = 0;
                } else {
                    v26 = 1;
                }
                String v27;
                if (!v2_2.isNull(v14_1)) {
                    v27 = v2_2.getString(v14_1);
                } else {
                    v27 = 0;
                }
                Integer v28;
                if (!v2_2.isNull(v15_1)) {
                    v28 = Integer.valueOf(v2_2.getInt(v15_1));
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_2.isNull(v3_2)) {
                    v29 = v2_2.getString(v3_2);
                } else {
                    v29 = 0;
                }
                v4_2.add(new com.yunke.rpa.model.db.BarrageEntity(v17, v19, v21, v22, v23, v24, v25_1, v26, v27, v28, v29));
                v1_10 = v30_1;
            }
        }
        androidx.room.RoomSQLiteQuery v30_0 = v1_10;
        v2_2.close();
        v30_0.release();
        return v4_2;
    }

    public com.yunke.rpa.model.db.BarrageEntity queryById(long p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("select * from live_barrage_table where id = ? limit 1", 1);
        v1_1.bindLong(1, p32);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.rpa.model.db.BarrageEntity v5 = 0;
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        Long v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "taskId");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "nickname");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "uid");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "hideNickName");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msg");
        int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "recordTime");
        int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "isUpload");
        int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgKey");
        int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgType");
        String v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "cloudUuid");
        if (v3_0.moveToFirst()) {
            String v23;
            long v18 = v3_0.getLong(v6_1);
            long v20 = v3_0.getLong(v7_1);
            String v22 = v3_0.getString(v8_1);
            if (!v3_0.isNull(v9_1)) {
                v23 = v3_0.getString(v9_1);
            } else {
                v23 = 0;
            }
            int v24;
            if (v3_0.getInt(v10_1) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            Long v6_7;
            String v25 = v3_0.getString(v11_1);
            if (!v3_0.isNull(v12_1)) {
                v6_7 = Long.valueOf(v3_0.getLong(v12_1));
            } else {
                v6_7 = 0;
            }
            java.util.Date v26 = this.__dataConverters.fromTimestamp(v6_7);
            if (v26 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v27;
                if (v3_0.getInt(v13_1) == 0) {
                    v27 = 0;
                } else {
                    v27 = 1;
                }
                String v28;
                if (!v3_0.isNull(v14_1)) {
                    v28 = v3_0.getString(v14_1);
                } else {
                    v28 = 0;
                }
                Integer v29;
                if (!v3_0.isNull(v15_1)) {
                    v29 = Integer.valueOf(v3_0.getInt(v15_1));
                } else {
                    v29 = 0;
                }
                if (!v3_0.isNull(v2_2)) {
                    v5 = v3_0.getString(v2_2);
                }
                v5 = new com.yunke.rpa.model.db.BarrageEntity(v18, v20, v22, v23, v24, v25, v26, v27, v28, v29, v5);
            }
        }
        v3_0.close();
        v1_1.release();
        return v5;
    }

    public com.yunke.rpa.model.db.BarrageEntity queryLastBarrage(long p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_barrage_table Where taskId=? order by recordTime desc limit 1", 1);
        v1_1.bindLong(1, p32);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.rpa.model.db.BarrageEntity v5 = 0;
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        Long v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "taskId");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "nickname");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "uid");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "hideNickName");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msg");
        int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "recordTime");
        int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "isUpload");
        int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgKey");
        int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgType");
        String v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "cloudUuid");
        if (v3_0.moveToFirst()) {
            String v23;
            long v18 = v3_0.getLong(v6_1);
            long v20 = v3_0.getLong(v7_1);
            String v22 = v3_0.getString(v8_1);
            if (!v3_0.isNull(v9_1)) {
                v23 = v3_0.getString(v9_1);
            } else {
                v23 = 0;
            }
            int v24;
            if (v3_0.getInt(v10_1) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            Long v6_7;
            String v25 = v3_0.getString(v11_1);
            if (!v3_0.isNull(v12_1)) {
                v6_7 = Long.valueOf(v3_0.getLong(v12_1));
            } else {
                v6_7 = 0;
            }
            java.util.Date v26 = this.__dataConverters.fromTimestamp(v6_7);
            if (v26 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v27;
                if (v3_0.getInt(v13_1) == 0) {
                    v27 = 0;
                } else {
                    v27 = 1;
                }
                String v28;
                if (!v3_0.isNull(v14_1)) {
                    v28 = v3_0.getString(v14_1);
                } else {
                    v28 = 0;
                }
                Integer v29;
                if (!v3_0.isNull(v15_1)) {
                    v29 = Integer.valueOf(v3_0.getInt(v15_1));
                } else {
                    v29 = 0;
                }
                if (!v3_0.isNull(v2_2)) {
                    v5 = v3_0.getString(v2_2);
                }
                v5 = new com.yunke.rpa.model.db.BarrageEntity(v18, v20, v22, v23, v24, v25, v26, v27, v28, v29, v5);
            }
        }
        v3_0.close();
        v1_1.release();
        return v5;
    }

    public com.yunke.rpa.model.db.BarrageEntity queryMyLastBarrage(long p32)
    {
        androidx.room.RoomSQLiteQuery v1_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM live_barrage_table Where taskId=? and msgType = 0  order by recordTime desc limit 1", 1);
        v1_1.bindLong(1, p32);
        this.__db.assertNotSuspendingTransaction();
        com.yunke.rpa.model.db.BarrageEntity v5 = 0;
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_1, 0, 0);
        Long v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "id");
        int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "taskId");
        int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "nickname");
        int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "uid");
        int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "hideNickName");
        int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msg");
        int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "recordTime");
        int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "isUpload");
        int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgKey");
        int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "msgType");
        String v2_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "cloudUuid");
        if (v3_0.moveToFirst()) {
            String v23;
            long v18 = v3_0.getLong(v6_1);
            long v20 = v3_0.getLong(v7_1);
            String v22 = v3_0.getString(v8_1);
            if (!v3_0.isNull(v9_1)) {
                v23 = v3_0.getString(v9_1);
            } else {
                v23 = 0;
            }
            int v24;
            if (v3_0.getInt(v10_1) == 0) {
                v24 = 0;
            } else {
                v24 = 1;
            }
            Long v6_7;
            String v25 = v3_0.getString(v11_1);
            if (!v3_0.isNull(v12_1)) {
                v6_7 = Long.valueOf(v3_0.getLong(v12_1));
            } else {
                v6_7 = 0;
            }
            java.util.Date v26 = this.__dataConverters.fromTimestamp(v6_7);
            if (v26 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                int v27;
                if (v3_0.getInt(v13_1) == 0) {
                    v27 = 0;
                } else {
                    v27 = 1;
                }
                String v28;
                if (!v3_0.isNull(v14_1)) {
                    v28 = v3_0.getString(v14_1);
                } else {
                    v28 = 0;
                }
                Integer v29;
                if (!v3_0.isNull(v15_1)) {
                    v29 = Integer.valueOf(v3_0.getInt(v15_1));
                } else {
                    v29 = 0;
                }
                if (!v3_0.isNull(v2_2)) {
                    v5 = v3_0.getString(v2_2);
                }
                v5 = new com.yunke.rpa.model.db.BarrageEntity(v18, v20, v22, v23, v24, v25, v26, v27, v28, v29, v5);
            }
        }
        v3_0.close();
        v1_1.release();
        return v5;
    }

    public void updateCloudUuid(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateCloudUuid.acquire();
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
            this = this.__preparedStmtOfUpdateCloudUuid;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfUpdateCloudUuid.release(v0_2);
            throw v3_4;
        }
    }

    public void updateMessageKey(long p3, String p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateMessageKey.acquire();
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
            this = this.__preparedStmtOfUpdateMessageKey;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfUpdateMessageKey.release(v0_2);
            throw v3_4;
        }
    }

    public void updateUploadState(long p5, java.util.List p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("update live_barrage_table set isUpload = 1 where taskId=");
        v0_3.append("?");
        v0_3.append(" and isUpload = 0 and id in (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p7.size());
        v0_3.append(")");
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__db.compileStatement(v0_3.toString());
        v0_2.bindLong(1, p5);
        Throwable v5_1 = p7.iterator();
        int v6 = 2;
        while (v5_1.hasNext()) {
            v0_2.bindLong(v6, ((Long) v5_1.next()).longValue());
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

    public long upsert(com.yunke.rpa.model.db.BarrageEntity p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long v0_3 = this.__upsertionAdapterOfBarrageEntity.upsertAndReturnId(p3);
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
