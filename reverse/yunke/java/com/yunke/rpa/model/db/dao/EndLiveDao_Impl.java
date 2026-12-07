package com.yunke.rpa.model.db.dao;
public final class EndLiveDao_Impl implements com.yunke.rpa.model.db.dao.EndLiveDao {
    private final com.yunke.rpa.model.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateUploadState;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfEndLiveEntity;

    public EndLiveDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__dataConverters = new com.yunke.rpa.model.db.DataConverters();
        this.__db = p4;
        this.__preparedStmtOfUpdateUploadState = new com.yunke.rpa.model.db.dao.EndLiveDao_Impl$1(this, p4);
        this.__upsertionAdapterOfEndLiveEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.rpa.model.db.dao.EndLiveDao_Impl$2(this, p4), new com.yunke.rpa.model.db.dao.EndLiveDao_Impl$3(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.rpa.model.db.DataConverters a(com.yunke.rpa.model.db.dao.EndLiveDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public com.yunke.rpa.model.db.EndLiveEntity findUnUpload(long p35)
    {
        String v1_3 = androidx.room.RoomSQLiteQuery.acquire("select * from live_end_table where isUpload = 0  AND taskId = ?", 1);
        v1_3.bindLong(1, p35);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_3, 0, 0);
        try {
            boolean v6_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "taskId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "liveTaskId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "followCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "viewDuration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "giftGivers");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "virtualGifts");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "audienceCount");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "likeCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "dealOrderCount");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "transactionAmount");
            boolean v2_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "productExposure");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "conversionRate");
            com.yunke.rpa.model.db.EndLiveEntity v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "isUpload");
            androidx.room.RoomSQLiteQuery v16 = v1_3;
        } catch (IllegalStateException v0_4) {
            v16 = v1_3;
            v3_0.close();
            v16.release();
            throw v0_4;
        }
        com.yunke.rpa.model.db.EndLiveEntity v5_2;
        String v1_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "recordTime");
        if (!v3_0.moveToFirst()) {
            v5_2 = 0;
        } else {
            String v22;
            long v19 = v3_0.getLong(v6_8);
            String v21 = v3_0.getString(v7_1);
            if (!v3_0.isNull(v8_1)) {
                v22 = v3_0.getString(v8_1);
            } else {
                v22 = 0;
            }
            String v23;
            if (!v3_0.isNull(v9_1)) {
                v23 = v3_0.getString(v9_1);
            } else {
                v23 = 0;
            }
            String v24;
            if (!v3_0.isNull(v10_1)) {
                v24 = v3_0.getString(v10_1);
            } else {
                v24 = 0;
            }
            String v25;
            if (!v3_0.isNull(v11_1)) {
                v25 = v3_0.getString(v11_1);
            } else {
                v25 = 0;
            }
            String v26;
            if (!v3_0.isNull(v12_1)) {
                v26 = v3_0.getString(v12_1);
            } else {
                v26 = 0;
            }
            String v27;
            if (!v3_0.isNull(v13_1)) {
                v27 = v3_0.getString(v13_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v3_0.isNull(v14_1)) {
                v28 = v3_0.getString(v14_1);
            } else {
                v28 = 0;
            }
            String v29;
            if (!v3_0.isNull(v15_1)) {
                v29 = v3_0.getString(v15_1);
            } else {
                v29 = 0;
            }
            String v30;
            if (!v3_0.isNull(v2_7)) {
                v30 = v3_0.getString(v2_7);
            } else {
                v30 = 0;
            }
            String v31;
            if (!v3_0.isNull(v4_2)) {
                v31 = v3_0.getString(v4_2);
            } else {
                v31 = 0;
            }
            int v32;
            if (v3_0.getInt(v5_4) == 0) {
                v32 = 0;
            } else {
                v32 = 1;
            }
            com.yunke.rpa.model.db.EndLiveEntity v5_1;
            if (!v3_0.isNull(v1_5)) {
                v5_1 = Long.valueOf(v3_0.getLong(v1_5));
            } else {
                v5_1 = 0;
            }
            java.util.Date v33 = this.__dataConverters.fromTimestamp(v5_1);
            if (v33 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                v5_2 = new com.yunke.rpa.model.db.EndLiveEntity(v19, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33);
            }
        }
        v3_0.close();
        v16.release();
        return v5_2;
    }

    public java.util.List findUnUploadList(int p37, int p38)
    {
        String v1_20 = androidx.room.RoomSQLiteQuery.acquire("select * from live_end_table where isUpload = 0 order by recordTime desc limit ? offset ?", 2);
        v1_20.bindLong(1, ((long) p38));
        v1_20.bindLong(2, ((long) p37));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_20, 0, 0);
        try {
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "liveTaskId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "followCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "viewDuration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "giftGivers");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "virtualGifts");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "audienceCount");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "likeCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "dealOrderCount");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "transactionAmount");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "productExposure");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "conversionRate");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isUpload");
            androidx.room.RoomSQLiteQuery v16 = v1_20;
            try {
                int v17_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "recordTime");
                IllegalStateException v0_5 = new java.util.ArrayList(v2_2.getCount());
            } catch (IllegalStateException v0_1) {
                v17_3 = v2_2;
                v17_3.close();
                v16.release();
                throw v0_1;
            }
            while (v2_2.moveToNext()) {
                String v22;
                long v19 = v2_2.getLong(v6_1);
                String v21 = v2_2.getString(v7_1);
                if (!v2_2.isNull(v8_1)) {
                    v22 = v2_2.getString(v8_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v2_2.isNull(v9_1)) {
                    v23 = v2_2.getString(v9_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v2_2.isNull(v10_1)) {
                    v24 = v2_2.getString(v10_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v2_2.isNull(v11_1)) {
                    v25 = v2_2.getString(v11_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v2_2.isNull(v12_1)) {
                    v26 = v2_2.getString(v12_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v2_2.isNull(v13_1)) {
                    v27 = v2_2.getString(v13_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v2_2.isNull(v14_1)) {
                    v28 = v2_2.getString(v14_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_2.isNull(v15_1)) {
                    v29 = v2_2.getString(v15_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_2.isNull(v3_3)) {
                    v30 = v2_2.getString(v3_3);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_2.isNull(v4_2)) {
                    v31 = v2_2.getString(v4_2);
                } else {
                    v31 = 0;
                }
                int v32;
                if (v2_2.getInt(v5_1) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                String v1_16 = v17_3;
                int v34;
                String v1_17;
                int v35;
                if (!v2_2.isNull(v1_16)) {
                    v34 = v1_16;
                    v1_17 = Long.valueOf(v2_2.getLong(v1_16));
                    v35 = v3_3;
                    v17_3 = v2_2;
                } else {
                    v34 = v1_16;
                    v1_17 = 0;
                    v17_3 = v2_2;
                    v35 = v3_3;
                }
                v2_2 = this;
                java.util.Date v33 = this.__dataConverters.fromTimestamp(v1_17);
                if (v33 == null) {
                    throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
                } else {
                    v0_5.add(new com.yunke.rpa.model.db.EndLiveEntity(v19, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33));
                    v2_2 = v17_3;
                    v17_3 = v34;
                    v3_3 = v35;
                }
            }
            v2_2.close();
            v16.release();
            return v0_5;
        } catch (IllegalStateException v0_1) {
            v16 = v1_20;
        }
    }

    public void updateUploadState(long p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateUploadState.acquire();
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
            this = this.__preparedStmtOfUpdateUploadState;
            this.release(v0_2);
            return;
        } catch (androidx.room.RoomDatabase v3_4) {
            this.__preparedStmtOfUpdateUploadState.release(v0_2);
            throw v3_4;
        }
    }

    public void upsert(com.yunke.rpa.model.db.EndLiveEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfEndLiveEntity.upsert(p2);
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
