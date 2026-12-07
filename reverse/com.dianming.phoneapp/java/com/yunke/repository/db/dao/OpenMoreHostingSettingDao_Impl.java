package com.yunke.repository.db.dao;
public final class OpenMoreHostingSettingDao_Impl implements com.yunke.repository.db.dao.OpenMoreHostingSettingDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfOpenMoreHostingSettingModel;
    private final com.yunke.repository.db.ListConverters __listConverters;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfDelAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAggregateChatSend;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateTaskStartTypeByTaskKey;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfOpenMoreHostingSettingModel;

    public OpenMoreHostingSettingDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__listConverters = new com.yunke.repository.db.ListConverters();
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfOpenMoreHostingSettingModel = new com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl$1(this, p2);
        this.__updateAdapterOfOpenMoreHostingSettingModel = new com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl$2(this, p2);
        this.__preparedStmtOfDelAll = new com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl$3(this, p2);
        this.__preparedStmtOfUpdateAggregateChatSend = new com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl$4(this, p2);
        this.__preparedStmtOfUpdateTaskStartTypeByTaskKey = new com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl$5(this, p2);
        return;
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    static bridge synthetic com.yunke.repository.db.ListConverters b(com.yunke.repository.db.dao.OpenMoreHostingSettingDao_Impl p0)
    {
        return p0.__listConverters;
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

    public java.util.List getOpenMoreHostingSettingNowDateList(String p44, String p45, java.util.Date p46)
    {
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM open_more_hosting_setting_model \n    WHERE userId = ? \n    AND `key`=?\n    AND `taskExpirationTime`=?\n", 3);
        if (p45 != null) {
            v3_1.bindString(1, p45);
        } else {
            v3_1.bindNull(1);
        }
        if (p44 != null) {
            v3_1.bindString(2, p44);
        } else {
            v3_1.bindNull(2);
        }
        Throwable v0_10 = this.__dataConverters.dateToTimestamp(p46);
        if (v0_10 != null) {
            v3_1.bindLong(3, v0_10.longValue());
        } else {
            v3_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_1 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "key");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskKey");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "userId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "eachExecutionInterval");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "performRestrictionsEachTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "maximumDailyLimit");
            int v2_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "totalExecutionsTodayNumber");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "nowDate");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v46_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "chooseAppIndex");
                int v17_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "toDayStartNumber");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "appId");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskStartType");
                int v20_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskExpirationTime");
                java.util.ArrayList v3_11 = new java.util.ArrayList(v6_1.getCount());
            } catch (Throwable v0_16) {
                v6_1.close();
                v16.release();
                throw v0_16;
            }
            while (v6_1.moveToNext()) {
                String v22;
                if (!v6_1.isNull(v0_18)) {
                    v22 = v6_1.getString(v0_18);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_1.isNull(v7_1)) {
                    v23 = v6_1.getString(v7_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v6_1.isNull(v8_1)) {
                    v24 = v6_1.getString(v8_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v6_1.isNull(v9_1)) {
                    v25 = v6_1.getString(v9_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v6_1.isNull(v10_1)) {
                    v26 = v6_1.getString(v10_1);
                } else {
                    v26 = 0;
                }
                int v5_11;
                if (!v6_1.isNull(v11_1)) {
                    v5_11 = v6_1.getString(v11_1);
                } else {
                    v5_11 = 0;
                }
                Throwable v42;
                java.util.List v27;
                if (v5_11 != 0) {
                    v42 = v0_18;
                    v27 = this.__listConverters.fromString(v5_11);
                } else {
                    v42 = v0_18;
                    v27 = 0;
                }
                Long v28_1;
                if (!v6_1.isNull(v12_1)) {
                    v28_1 = Long.valueOf(v6_1.getLong(v12_1));
                } else {
                    v28_1 = 0;
                }
                Long v29_1;
                if (!v6_1.isNull(v13_1)) {
                    v29_1 = Long.valueOf(v6_1.getLong(v13_1));
                } else {
                    v29_1 = 0;
                }
                Throwable v0_9;
                long v30 = v6_1.getLong(v14_1);
                long v32 = v6_1.getLong(v15_1);
                long v34 = v6_1.getLong(v2_5);
                if (!v6_1.isNull(v4_3)) {
                    v0_9 = Long.valueOf(v6_1.getLong(v4_3));
                } else {
                    v0_9 = 0;
                }
                int v5_14;
                java.util.Date v36_1 = this.__dataConverters.fromTimestamp(v0_9);
                Throwable v0_11 = v20_1;
                if (!v6_1.isNull(v0_11)) {
                    v5_14 = Long.valueOf(v6_1.getLong(v0_11));
                } else {
                    v5_14 = 0;
                }
                v20_1 = v0_11;
                String v40;
                java.util.Date v37 = this.__dataConverters.fromTimestamp(v5_14);
                Throwable v0_13 = v46_1;
                int v38 = v6_1.getInt(v0_13);
                int v5_15 = v17_3;
                int v39 = v6_1.getInt(v5_15);
                v46_1 = v0_13;
                Throwable v0_14 = v18;
                if (!v6_1.isNull(v0_14)) {
                    v40 = v6_1.getString(v0_14);
                } else {
                    v40 = 0;
                }
                v18 = v0_14;
                Throwable v0_15 = v19;
                int v41;
                if (v6_1.getInt(v0_15) == 0) {
                    v41 = 0;
                } else {
                    v41 = 1;
                }
                v19 = v0_15;
                v3_11.add(new com.yunke.repository.db.table.OpenMoreHostingSettingModel(v22, v23, v24, v25, v26, v27, v28_1, v29_1, v30, v32, v34, v36_1, v37, v38, v39, v40, v41));
                v17_3 = v5_15;
                v0_18 = v42;
            }
            v6_1.close();
            v16.release();
            return v3_11;
        } catch (Throwable v0_16) {
            v16 = v3_1;
        }
    }

    public com.yunke.repository.db.table.OpenMoreHostingSettingModel getOpenMoreHostingSettingNowDateOnly(String p41, String p42, java.util.Date p43)
    {
        int v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM open_more_hosting_setting_model \n    WHERE userId = ? \n    AND `key`=?\n    AND `taskExpirationTime`=?\n    ORDER BY updateTime ASC\n    LIMIT 1\n", 3);
        if (p42 != null) {
            v3_1.bindString(1, p42);
        } else {
            v3_1.bindNull(1);
        }
        if (p41 != null) {
            v3_1.bindString(2, p41);
        } else {
            v3_1.bindNull(2);
        }
        int v0_20 = this.__dataConverters.dateToTimestamp(p43);
        if (v0_20 != 0) {
            v3_1.bindLong(3, v0_20.longValue());
        } else {
            v3_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_1 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v0_30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "key");
            long v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskKey");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "userId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "eachExecutionInterval");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "performRestrictionsEachTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "maximumDailyLimit");
            boolean v2_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "totalExecutionsTodayNumber");
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "nowDate");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskExpirationTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                com.yunke.repository.db.table.OpenMoreHostingSettingModel v4_2;
                int v43_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "chooseAppIndex");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "toDayStartNumber");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "appId");
                int v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskStartType");
            } catch (int v0_26) {
                v6_1.close();
                v16.release();
                throw v0_26;
            }
            if (!v6_1.moveToFirst()) {
                v4_2 = 0;
            } else {
                String v20;
                if (!v6_1.isNull(v0_30)) {
                    v20 = v6_1.getString(v0_30);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_1.isNull(v7_5)) {
                    v21 = v6_1.getString(v7_5);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_1.isNull(v8_1)) {
                    v22 = v6_1.getString(v8_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_1.isNull(v9_1)) {
                    v23 = v6_1.getString(v9_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v6_1.isNull(v10_1)) {
                    v24 = v6_1.getString(v10_1);
                } else {
                    v24 = 0;
                }
                int v0_10;
                if (!v6_1.isNull(v11_1)) {
                    v0_10 = v6_1.getString(v11_1);
                } else {
                    v0_10 = 0;
                }
                java.util.List v25;
                if (v0_10 != 0) {
                    v25 = this.__listConverters.fromString(v0_10);
                } else {
                    v25 = 0;
                }
                Long v26;
                if (!v6_1.isNull(v12_1)) {
                    v26 = Long.valueOf(v6_1.getLong(v12_1));
                } else {
                    v26 = 0;
                }
                Long v27;
                if (!v6_1.isNull(v13_1)) {
                    v27 = Long.valueOf(v6_1.getLong(v13_1));
                } else {
                    v27 = 0;
                }
                int v0_18;
                long v28 = v6_1.getLong(v14_1);
                long v30 = v6_1.getLong(v15_1);
                long v32 = v6_1.getLong(v2_8);
                if (!v6_1.isNull(v4_6)) {
                    v0_18 = Long.valueOf(v6_1.getLong(v4_6));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                java.util.Date v34 = this.__dataConverters.fromTimestamp(v0_18);
                if (!v6_1.isNull(v5_1)) {
                    v0_21 = Long.valueOf(v6_1.getLong(v5_1));
                } else {
                    v0_21 = 0;
                }
                String v38;
                java.util.Date v35 = this.__dataConverters.fromTimestamp(v0_21);
                int v36 = v6_1.getInt(v43_1);
                int v37 = v6_1.getInt(v17);
                int v0_24 = v18;
                if (!v6_1.isNull(v0_24)) {
                    v38 = v6_1.getString(v0_24);
                } else {
                    v38 = 0;
                }
                int v39;
                if (v6_1.getInt(v3_9) == 0) {
                    v39 = 0;
                } else {
                    v39 = 1;
                }
                v4_2 = new com.yunke.repository.db.table.OpenMoreHostingSettingModel(v20, v21, v22, v23, v24, v25, v26, v27, v28, v30, v32, v34, v35, v36, v37, v38, v39);
            }
            v6_1.close();
            v16.release();
            return v4_2;
        } catch (int v0_26) {
            v16 = v3_1;
        }
    }

    public com.yunke.repository.db.table.OpenMoreHostingSettingModel getOpenMoreHostingSettingNowDateOnlyNotTime(String p42, String p43)
    {
        int v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM open_more_hosting_setting_model \n    WHERE userId = ? \n    AND `key`=?\n    LIMIT 1\n", 2);
        if (p43 != null) {
            v3_1.bindString(1, p43);
        } else {
            v3_1.bindNull(1);
        }
        if (p42 != null) {
            v3_1.bindString(2, p42);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v0_25 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "key");
            long v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "eachExecutionInterval");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "performRestrictionsEachTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "maximumDailyLimit");
            boolean v2_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "totalExecutionsTodayNumber");
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "nowDate");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskExpirationTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                com.yunke.repository.db.table.OpenMoreHostingSettingModel v4_3;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "chooseAppIndex");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "toDayStartNumber");
                int v19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "appId");
                int v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskStartType");
            } catch (int v0_23) {
                v6.close();
                v16.release();
                throw v0_23;
            }
            if (!v6.moveToFirst()) {
                v4_3 = 0;
            } else {
                String v21;
                if (!v6.isNull(v0_25)) {
                    v21 = v6.getString(v0_25);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6.isNull(v7_5)) {
                    v22 = v6.getString(v7_5);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6.isNull(v8_1)) {
                    v23 = v6.getString(v8_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v6.isNull(v9_1)) {
                    v24 = v6.getString(v9_1);
                } else {
                    v24 = 0;
                }
                String v25;
                if (!v6.isNull(v10_1)) {
                    v25 = v6.getString(v10_1);
                } else {
                    v25 = 0;
                }
                int v0_7;
                if (!v6.isNull(v11_1)) {
                    v0_7 = v6.getString(v11_1);
                } else {
                    v0_7 = 0;
                }
                java.util.List v26;
                if (v0_7 != 0) {
                    v26 = this.__listConverters.fromString(v0_7);
                } else {
                    v26 = 0;
                }
                Long v27;
                if (!v6.isNull(v12_1)) {
                    v27 = Long.valueOf(v6.getLong(v12_1));
                } else {
                    v27 = 0;
                }
                Long v28;
                if (!v6.isNull(v13_1)) {
                    v28 = Long.valueOf(v6.getLong(v13_1));
                } else {
                    v28 = 0;
                }
                int v0_15;
                long v29 = v6.getLong(v14_1);
                long v31 = v6.getLong(v15_1);
                long v33 = v6.getLong(v2_6);
                if (!v6.isNull(v4_6)) {
                    v0_15 = Long.valueOf(v6.getLong(v4_6));
                } else {
                    v0_15 = 0;
                }
                int v0_18;
                java.util.Date v35 = this.__dataConverters.fromTimestamp(v0_15);
                if (!v6.isNull(v5_1)) {
                    v0_18 = Long.valueOf(v6.getLong(v5_1));
                } else {
                    v0_18 = 0;
                }
                String v39;
                java.util.Date v36 = this.__dataConverters.fromTimestamp(v0_18);
                int v37 = v6.getInt(v17);
                int v38 = v6.getInt(v18);
                int v0_21 = v19;
                if (!v6.isNull(v0_21)) {
                    v39 = v6.getString(v0_21);
                } else {
                    v39 = 0;
                }
                int v40;
                if (v6.getInt(v3_9) == 0) {
                    v40 = 0;
                } else {
                    v40 = 1;
                }
                v4_3 = new com.yunke.repository.db.table.OpenMoreHostingSettingModel(v21, v22, v23, v24, v25, v26, v27, v28, v29, v31, v33, v35, v36, v37, v38, v39, v40);
            }
            v6.close();
            v16.release();
            return v4_3;
        } catch (int v0_23) {
            v16 = v3_1;
        }
    }

    public com.yunke.repository.db.table.OpenMoreHostingSettingModel getOpenMoreHostingSettingNowDateOnlyOne(String p41, String p42, java.util.Date p43)
    {
        int v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM open_more_hosting_setting_model \n    WHERE userId = ? \n    AND `taskKey`=?\n    AND `taskExpirationTime`=?\n    ORDER BY updateTime DESC\n    LIMIT 1\n", 3);
        if (p42 != null) {
            v3_1.bindString(1, p42);
        } else {
            v3_1.bindNull(1);
        }
        if (p41 != null) {
            v3_1.bindString(2, p41);
        } else {
            v3_1.bindNull(2);
        }
        int v0_20 = this.__dataConverters.dateToTimestamp(p43);
        if (v0_20 != 0) {
            v3_1.bindLong(3, v0_20.longValue());
        } else {
            v3_1.bindNull(3);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_1 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            int v0_30 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "key");
            long v7_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskKey");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "userId");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskType");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "eachExecutionInterval");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "performRestrictionsEachTime");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "maximumDailyLimit");
            boolean v2_8 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "totalExecutionsTodayNumber");
            com.yunke.repository.db.table.OpenMoreHostingSettingModel v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "nowDate");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskExpirationTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                com.yunke.repository.db.table.OpenMoreHostingSettingModel v4_2;
                int v43_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "chooseAppIndex");
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "toDayStartNumber");
                int v18 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "appId");
                int v3_9 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_1, "taskStartType");
            } catch (int v0_26) {
                v6_1.close();
                v16.release();
                throw v0_26;
            }
            if (!v6_1.moveToFirst()) {
                v4_2 = 0;
            } else {
                String v20;
                if (!v6_1.isNull(v0_30)) {
                    v20 = v6_1.getString(v0_30);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_1.isNull(v7_5)) {
                    v21 = v6_1.getString(v7_5);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_1.isNull(v8_1)) {
                    v22 = v6_1.getString(v8_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_1.isNull(v9_1)) {
                    v23 = v6_1.getString(v9_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v6_1.isNull(v10_1)) {
                    v24 = v6_1.getString(v10_1);
                } else {
                    v24 = 0;
                }
                int v0_10;
                if (!v6_1.isNull(v11_1)) {
                    v0_10 = v6_1.getString(v11_1);
                } else {
                    v0_10 = 0;
                }
                java.util.List v25;
                if (v0_10 != 0) {
                    v25 = this.__listConverters.fromString(v0_10);
                } else {
                    v25 = 0;
                }
                Long v26;
                if (!v6_1.isNull(v12_1)) {
                    v26 = Long.valueOf(v6_1.getLong(v12_1));
                } else {
                    v26 = 0;
                }
                Long v27;
                if (!v6_1.isNull(v13_1)) {
                    v27 = Long.valueOf(v6_1.getLong(v13_1));
                } else {
                    v27 = 0;
                }
                int v0_18;
                long v28 = v6_1.getLong(v14_1);
                long v30 = v6_1.getLong(v15_1);
                long v32 = v6_1.getLong(v2_8);
                if (!v6_1.isNull(v4_6)) {
                    v0_18 = Long.valueOf(v6_1.getLong(v4_6));
                } else {
                    v0_18 = 0;
                }
                int v0_21;
                java.util.Date v34 = this.__dataConverters.fromTimestamp(v0_18);
                if (!v6_1.isNull(v5_1)) {
                    v0_21 = Long.valueOf(v6_1.getLong(v5_1));
                } else {
                    v0_21 = 0;
                }
                String v38;
                java.util.Date v35 = this.__dataConverters.fromTimestamp(v0_21);
                int v36 = v6_1.getInt(v43_1);
                int v37 = v6_1.getInt(v17);
                int v0_24 = v18;
                if (!v6_1.isNull(v0_24)) {
                    v38 = v6_1.getString(v0_24);
                } else {
                    v38 = 0;
                }
                int v39;
                if (v6_1.getInt(v3_9) == 0) {
                    v39 = 0;
                } else {
                    v39 = 1;
                }
                v4_2 = new com.yunke.repository.db.table.OpenMoreHostingSettingModel(v20, v21, v22, v23, v24, v25, v26, v27, v28, v30, v32, v34, v35, v36, v37, v38, v39);
            }
            v6_1.close();
            v16.release();
            return v4_2;
        } catch (int v0_26) {
            v16 = v3_1;
        }
    }

    public void pendingTasksInsert(com.yunke.repository.db.table.OpenMoreHostingSettingModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfOpenMoreHostingSettingModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int updateAggregateChatSend(String p3, String p4, long p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAggregateChatSend.acquire();
        v0_2.bindLong(1, p5);
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        if (p3 != null) {
            v0_2.bindString(3, p3);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAggregateChatSend.release(v0_2);
            return v3_2;
        } catch (Throwable v3_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAggregateChatSend.release(v0_2);
            throw v3_3;
        }
    }

    public void updatePendingTask(com.yunke.repository.db.table.OpenMoreHostingSettingModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfOpenMoreHostingSettingModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public int updateTaskStartTypeByTaskKey(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateTaskStartTypeByTaskKey.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            Throwable v3_1 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateTaskStartTypeByTaskKey.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateTaskStartTypeByTaskKey.release(v0_2);
            throw v3_2;
        }
    }

    public int updateTaskStartTypeByTaskKeys(java.util.List p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.room.RoomDatabase v0_3 = androidx.room.util.StringUtil.newStringBuilder();
        v0_3.append("\n");
        v0_3.append("        UPDATE open_more_hosting_setting_model ");
        v0_3.append("\n");
        v0_3.append("        SET taskStartType = 0");
        v0_3.append("\n");
        v0_3.append("        WHERE taskKey IN (");
        androidx.room.util.StringUtil.appendPlaceholders(v0_3, p4.size());
        v0_3.append(")");
        v0_3.append("\n");
        v0_3.append("    ");
        androidx.room.RoomDatabase v0_2 = this.__db.compileStatement(v0_3.toString());
        Throwable v4_1 = p4.iterator();
        int v1_2 = 1;
        while (v4_1.hasNext()) {
            String v2_5 = ((String) v4_1.next());
            if (v2_5 != null) {
                v0_2.bindString(v1_2, v2_5);
            } else {
                v0_2.bindNull(v1_2);
            }
            v1_2++;
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_3 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v4_3;
        } catch (Throwable v4_4) {
            this.__db.endTransaction();
            throw v4_4;
        }
    }
}
