package com.yunke.rpa.model.db.dao;
public final class LiveSingleDataDao_Impl implements com.yunke.rpa.model.db.dao.LiveSingleDataDao {
    private final com.yunke.rpa.model.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateUploadState;
    private final androidx.room.EntityUpsertionAdapter __upsertionAdapterOfLiveSingleDataEntity;

    public LiveSingleDataDao_Impl(androidx.room.RoomDatabase p4)
    {
        this.__dataConverters = new com.yunke.rpa.model.db.DataConverters();
        this.__db = p4;
        this.__preparedStmtOfUpdateUploadState = new com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl$1(this, p4);
        this.__upsertionAdapterOfLiveSingleDataEntity = new androidx.room.EntityUpsertionAdapter(new com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl$2(this, p4), new com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl$3(this, p4));
        return;
    }

    public static bridge synthetic com.yunke.rpa.model.db.DataConverters a(com.yunke.rpa.model.db.dao.LiveSingleDataDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public com.yunke.rpa.model.db.LiveSingleDataEntity findByTaskId(long p42)
    {
        String v1_10 = androidx.room.RoomSQLiteQuery.acquire("select * from live_single_data_table where taskId = ?", 1);
        v1_10.bindLong(1, p42);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_0 = androidx.room.util.DBUtil.query(this.__db, v1_10, 0, 0);
        try {
            boolean v6_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "taskId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "anchorName");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "startTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "liveDuration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "virtualGifts");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "giftGivers");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "estimatedIncome");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "exposureCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "audienceCount");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "enterRoomRate");
            boolean v2_10 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "commentCount");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "commentRate");
            com.yunke.rpa.model.db.LiveSingleDataEntity v5_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "likeCount");
            androidx.room.RoomSQLiteQuery v16 = v1_10;
        } catch (IllegalStateException v0_6) {
            v16 = v1_10;
            v3_0.close();
            v16.release();
            throw v0_6;
        }
        com.yunke.rpa.model.db.LiveSingleDataEntity v5_2;
        String v1_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "likeRate");
        int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "averageStayTime");
        int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "followCount");
        int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "isUpload");
        IllegalStateException v0_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_0, "recordTime");
        if (!v3_0.moveToFirst()) {
            v5_2 = 0;
        } else {
            String v24;
            long v22 = v3_0.getLong(v6_14);
            if (!v3_0.isNull(v7_1)) {
                v24 = v3_0.getString(v7_1);
            } else {
                v24 = 0;
            }
            String v25;
            if (!v3_0.isNull(v8_1)) {
                v25 = v3_0.getString(v8_1);
            } else {
                v25 = 0;
            }
            String v26;
            if (!v3_0.isNull(v9_1)) {
                v26 = v3_0.getString(v9_1);
            } else {
                v26 = 0;
            }
            String v27;
            if (!v3_0.isNull(v10_1)) {
                v27 = v3_0.getString(v10_1);
            } else {
                v27 = 0;
            }
            String v28;
            if (!v3_0.isNull(v11_1)) {
                v28 = v3_0.getString(v11_1);
            } else {
                v28 = 0;
            }
            String v29;
            if (!v3_0.isNull(v12_1)) {
                v29 = v3_0.getString(v12_1);
            } else {
                v29 = 0;
            }
            String v30;
            if (!v3_0.isNull(v13_1)) {
                v30 = v3_0.getString(v13_1);
            } else {
                v30 = 0;
            }
            String v31;
            if (!v3_0.isNull(v14_1)) {
                v31 = v3_0.getString(v14_1);
            } else {
                v31 = 0;
            }
            String v32;
            if (!v3_0.isNull(v15_1)) {
                v32 = v3_0.getString(v15_1);
            } else {
                v32 = 0;
            }
            String v33;
            if (!v3_0.isNull(v2_10)) {
                v33 = v3_0.getString(v2_10);
            } else {
                v33 = 0;
            }
            String v34;
            if (!v3_0.isNull(v4_2)) {
                v34 = v3_0.getString(v4_2);
            } else {
                v34 = 0;
            }
            String v35;
            if (!v3_0.isNull(v5_4)) {
                v35 = v3_0.getString(v5_4);
            } else {
                v35 = 0;
            }
            String v36;
            if (!v3_0.isNull(v1_12)) {
                v36 = v3_0.getString(v1_12);
            } else {
                v36 = 0;
            }
            String v1_2 = v17;
            String v37;
            if (!v3_0.isNull(v1_2)) {
                v37 = v3_0.getString(v1_2);
            } else {
                v37 = 0;
            }
            String v1_4 = v18;
            String v38;
            if (!v3_0.isNull(v1_4)) {
                v38 = v3_0.getString(v1_4);
            } else {
                v38 = 0;
            }
            int v39;
            if (v3_0.getInt(v19) == 0) {
                v39 = 0;
            } else {
                v39 = 1;
            }
            com.yunke.rpa.model.db.LiveSingleDataEntity v5_1;
            if (!v3_0.isNull(v0_14)) {
                v5_1 = Long.valueOf(v3_0.getLong(v0_14));
            } else {
                v5_1 = 0;
            }
            java.util.Date v40 = this.__dataConverters.fromTimestamp(v5_1);
            if (v40 == null) {
                throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
            } else {
                v5_2 = new com.yunke.rpa.model.db.LiveSingleDataEntity(v22, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40);
            }
        }
        v3_0.close();
        v16.release();
        return v5_2;
    }

    public java.util.List findUnUploadList(int p45, int p46)
    {
        String v1_31 = androidx.room.RoomSQLiteQuery.acquire("select * from live_single_data_table where isUpload = 0 order by recordTime desc limit ? offset ?", 2);
        v1_31.bindLong(1, ((long) p46));
        v1_31.bindLong(2, ((long) p45));
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v2_2 = androidx.room.util.DBUtil.query(this.__db, v1_31, 0, 0);
        try {
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "taskId");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "anchorName");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "startTime");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "liveDuration");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "virtualGifts");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "giftGivers");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "estimatedIncome");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "exposureCount");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "audienceCount");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "enterRoomRate");
            int v3_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "commentCount");
            int v4_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "commentRate");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "likeCount");
            androidx.room.RoomSQLiteQuery v16 = v1_31;
            try {
                int v17_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "averageStayTime");
                int v18_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "followCount");
                int v19_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "isUpload");
                int v20_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "recordTime");
                int v21_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v2_2, "likeRate");
                IllegalStateException v0_13 = new java.util.ArrayList(v2_2.getCount());
            } catch (IllegalStateException v0_1) {
                v20_2 = v2_2;
                v20_2.close();
                v16.release();
                throw v0_1;
            }
            while (v2_2.moveToNext()) {
                String v25;
                long v23 = v2_2.getLong(v6_1);
                if (!v2_2.isNull(v7_1)) {
                    v25 = v2_2.getString(v7_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v2_2.isNull(v8_1)) {
                    v26 = v2_2.getString(v8_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v2_2.isNull(v9_1)) {
                    v27 = v2_2.getString(v9_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v2_2.isNull(v10_1)) {
                    v28 = v2_2.getString(v10_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v2_2.isNull(v11_1)) {
                    v29 = v2_2.getString(v11_1);
                } else {
                    v29 = 0;
                }
                String v30;
                if (!v2_2.isNull(v12_1)) {
                    v30 = v2_2.getString(v12_1);
                } else {
                    v30 = 0;
                }
                String v31;
                if (!v2_2.isNull(v13_1)) {
                    v31 = v2_2.getString(v13_1);
                } else {
                    v31 = 0;
                }
                String v32;
                if (!v2_2.isNull(v14_1)) {
                    v32 = v2_2.getString(v14_1);
                } else {
                    v32 = 0;
                }
                String v33;
                if (!v2_2.isNull(v15_1)) {
                    v33 = v2_2.getString(v15_1);
                } else {
                    v33 = 0;
                }
                String v34;
                if (!v2_2.isNull(v3_3)) {
                    v34 = v2_2.getString(v3_3);
                } else {
                    v34 = 0;
                }
                String v35;
                if (!v2_2.isNull(v4_2)) {
                    v35 = v2_2.getString(v4_2);
                } else {
                    v35 = 0;
                }
                String v36;
                if (!v2_2.isNull(v5_1)) {
                    v36 = v2_2.getString(v5_1);
                } else {
                    v36 = 0;
                }
                String v1_23 = v21_2;
                String v37;
                if (!v2_2.isNull(v1_23)) {
                    v37 = v2_2.getString(v1_23);
                } else {
                    v37 = 0;
                }
                v21_2 = v1_23;
                String v1_24 = v17_2;
                String v38;
                if (!v2_2.isNull(v1_24)) {
                    v38 = v2_2.getString(v1_24);
                } else {
                    v38 = 0;
                }
                v17_2 = v1_24;
                String v1_25 = v18_2;
                String v39;
                if (!v2_2.isNull(v1_25)) {
                    v39 = v2_2.getString(v1_25);
                } else {
                    v39 = 0;
                }
                v18_2 = v1_25;
                String v1_26 = v19_1;
                int v40;
                if (v2_2.getInt(v1_26) == 0) {
                    v40 = 0;
                } else {
                    v40 = 1;
                }
                v19_1 = v1_26;
                String v1_27 = v20_2;
                int v42;
                String v1_28;
                int v43;
                if (!v2_2.isNull(v1_27)) {
                    v42 = v1_27;
                    v1_28 = Long.valueOf(v2_2.getLong(v1_27));
                    v43 = v3_3;
                    v20_2 = v2_2;
                } else {
                    v42 = v1_27;
                    v1_28 = 0;
                    v20_2 = v2_2;
                    v43 = v3_3;
                }
                v2_2 = this;
                java.util.Date v41_1 = this.__dataConverters.fromTimestamp(v1_28);
                if (v41_1 == null) {
                    throw new IllegalStateException("Expected NON-NULL \'java.util.Date\', but it was NULL.");
                } else {
                    v0_13.add(new com.yunke.rpa.model.db.LiveSingleDataEntity(v23, v25, v26, v27, v28, v29, v30, v31, v32, v33, v34, v35, v36, v37, v38, v39, v40, v41_1));
                    v2_2 = v20_2;
                    v20_2 = v42;
                    v3_3 = v43;
                }
            }
            v2_2.close();
            v16.release();
            return v0_13;
        } catch (IllegalStateException v0_1) {
            v16 = v1_31;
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

    public void upsert(com.yunke.rpa.model.db.LiveSingleDataEntity p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__upsertionAdapterOfLiveSingleDataEntity.upsert(p2);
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
