package com.yunke.repository.db.dao;
public final class PendingTasksDao_Impl implements com.yunke.repository.db.dao.PendingTasksDao {
    private final com.yunke.repository.db.DataConverters __dataConverters;
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfPendingTasksModel;
    private final com.yunke.repository.db.ListConverters __listConverters;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfPendingTasksDeleteAll;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfPendingTasksDeleteTask;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfPendingTasksDeleteUpdate;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfRestAddCount;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateExecuteCount;
    private final androidx.room.EntityDeletionOrUpdateAdapter __updateAdapterOfPendingTasksModel;

    public PendingTasksDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__listConverters = new com.yunke.repository.db.ListConverters();
        this.__dataConverters = new com.yunke.repository.db.DataConverters();
        this.__db = p2;
        this.__insertionAdapterOfPendingTasksModel = new com.yunke.repository.db.dao.PendingTasksDao_Impl$1(this, p2);
        this.__updateAdapterOfPendingTasksModel = new com.yunke.repository.db.dao.PendingTasksDao_Impl$2(this, p2);
        this.__preparedStmtOfPendingTasksDeleteTask = new com.yunke.repository.db.dao.PendingTasksDao_Impl$3(this, p2);
        this.__preparedStmtOfPendingTasksDeleteAll = new com.yunke.repository.db.dao.PendingTasksDao_Impl$4(this, p2);
        this.__preparedStmtOfPendingTasksDeleteUpdate = new com.yunke.repository.db.dao.PendingTasksDao_Impl$5(this, p2);
        this.__preparedStmtOfUpdateExecuteCount = new com.yunke.repository.db.dao.PendingTasksDao_Impl$6(this, p2);
        this.__preparedStmtOfRestAddCount = new com.yunke.repository.db.dao.PendingTasksDao_Impl$7(this, p2);
        return;
    }

    private com.yunke.repository.db.table.PendingTasksModel __entityCursorConverter_comYunkeRepositoryDbTablePendingTasksModel(android.database.Cursor p36)
    {
        String v20;
        int v2_14 = p36.getColumnIndex("taskKey");
        boolean v3_11 = p36.getColumnIndex("userId");
        com.yunke.repository.db.DataConverters v4_0 = p36.getColumnIndex("taskType");
        int v5_1 = p36.getColumnIndex("taskName");
        int v6_1 = p36.getColumnIndex("taskEntity");
        int v7_1 = p36.getColumnIndex("sendPeople");
        int v8_1 = p36.getColumnIndex("updateTime");
        int v9_1 = p36.getColumnIndex("taskStatus");
        int v10_1 = p36.getColumnIndex("isCondition");
        int v11_1 = p36.getColumnIndex("taskTypeQ");
        int v12_1 = p36.getColumnIndex("failCount");
        int v13_1 = p36.getColumnIndex("executeCount");
        int v14_1 = p36.getColumnIndex("superiorLimitTime");
        int v16 = p36.getColumnIndex("isGetComment");
        String v17 = 0;
        int v18 = p36.getColumnIndex("wechatId");
        if ((v2_14 != -1) && (!p36.isNull(v2_14))) {
            v20 = p36.getString(v2_14);
        } else {
            v20 = 0;
        }
        if ((v3_11 != -1) && (!p36.isNull(v3_11))) {
            String v21 = p36.getString(v3_11);
        } else {
            v21 = 0;
        }
        if ((v4_0 != -1) && (!p36.isNull(v4_0))) {
            String v22 = p36.getString(v4_0);
        } else {
            v22 = 0;
        }
        if ((v5_1 != -1) && (!p36.isNull(v5_1))) {
            String v23 = p36.getString(v5_1);
        } else {
            v23 = 0;
        }
        if ((v6_1 != -1) && (!p36.isNull(v6_1))) {
            String v24 = p36.getString(v6_1);
        } else {
            v24 = 0;
        }
        java.util.List v25;
        if (v7_1 != -1) {
            int v2_25;
            if (!p36.isNull(v7_1)) {
                v2_25 = p36.getString(v7_1);
            } else {
                v2_25 = 0;
            }
            if (v2_25 != 0) {
                v25 = this.__listConverters.fromString(v2_25);
            } else {
                v25 = 0;
            }
        }
        java.util.Date v26;
        if (v8_1 != -1) {
            int v2_3;
            if (!p36.isNull(v8_1)) {
                v2_3 = Long.valueOf(p36.getLong(v8_1));
            } else {
                v2_3 = 0;
            }
            v26 = this.__dataConverters.fromTimestamp(v2_3);
        } else {
            v26 = 0;
        }
        if ((v9_1 != -1) && (!p36.isNull(v9_1))) {
            String v27 = p36.getString(v9_1);
        } else {
            v27 = 0;
        }
        if ((v10_1 != -1) && (!p36.isNull(v10_1))) {
            String v28 = p36.getString(v10_1);
        } else {
            v28 = 0;
        }
        if ((v11_1 != -1) && (!p36.isNull(v11_1))) {
            String v29 = p36.getString(v11_1);
        } else {
            v29 = 0;
        }
        int v30;
        int v2_11 = 0;
        if (v12_1 != -1) {
            v30 = p36.getInt(v12_1);
        } else {
            v30 = 0;
        }
        int v31;
        if (v13_1 != -1) {
            v31 = p36.getInt(v13_1);
        } else {
            v31 = 0;
        }
        java.util.Date v32;
        if (v14_1 != -1) {
            boolean v3_5;
            if (!p36.isNull(v14_1)) {
                v3_5 = Long.valueOf(p36.getLong(v14_1));
            } else {
                v3_5 = 0;
            }
            v32 = this.__dataConverters.fromTimestamp(v3_5);
        } else {
            v32 = 0;
        }
        boolean v3_7 = v16;
        if ((v3_7 != -1) && (p36.getInt(v3_7) != 0)) {
            v2_11 = 1;
        }
        String v33 = v2_11;
        int v2_12 = v18;
        if ((v2_12 != -1) && (!p36.isNull(v2_12))) {
            v17 = p36.getString(v2_12);
        }
        return new com.yunke.repository.db.table.PendingTasksModel(v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33, v17);
    }

    static bridge synthetic com.yunke.repository.db.DataConverters a(com.yunke.repository.db.dao.PendingTasksDao_Impl p0)
    {
        return p0.__dataConverters;
    }

    static bridge synthetic com.yunke.repository.db.ListConverters b(com.yunke.repository.db.dao.PendingTasksDao_Impl p0)
    {
        return p0.__listConverters;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public java.util.List getAiSnsContentList(String p5, String p6)
    {
        androidx.room.RoomSQLiteQuery v0_1 = androidx.room.RoomSQLiteQuery.acquire("select sendPeople from pending_tasks_table where userId=? and taskKey=?", 2);
        if (p5 != null) {
            v0_1.bindString(1, p5);
        } else {
            v0_1.bindNull(1);
        }
        if (p6 != null) {
            v0_1.bindString(2, p6);
        } else {
            v0_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5_3 = androidx.room.util.DBUtil.query(this.__db, v0_1, 0, 0);
        try {
            java.util.ArrayList v2_1 = new java.util.ArrayList(v5_3.getCount());
        } catch (Throwable v6_2) {
            v5_3.close();
            v0_1.release();
            throw v6_2;
        }
        while (v5_3.moveToNext()) {
            String v3_3;
            if (!v5_3.isNull(0)) {
                v3_3 = v5_3.getString(0);
            } else {
                v3_3 = 0;
            }
            v2_1.add(v3_3);
        }
        v5_3.close();
        v0_1.release();
        return v2_1;
    }

    public java.util.List getFailureTaskByUserId(String p35, Integer p36, java.util.List p37, String p38, java.util.Date p39)
    {
        java.util.ArrayList v3_8 = androidx.room.util.StringUtil.newStringBuilder();
        v3_8.append("\n");
        v3_8.append("    SELECT * FROM pending_tasks_table ");
        v3_8.append("\n");
        v3_8.append("    WHERE userId = ");
        v3_8.append("?");
        v3_8.append(" ");
        v3_8.append("\n");
        v3_8.append("    AND taskStatus == \'-2\'");
        v3_8.append("\n");
        v3_8.append("    AND failCount > 0");
        v3_8.append("\n");
        v3_8.append("    AND taskType IN (");
        android.database.Cursor v6_7 = p37.size();
        androidx.room.util.StringUtil.appendPlaceholders(v3_8, v6_7);
        v3_8.append(")");
        v3_8.append("\n");
        v3_8.append("    AND (superiorLimitTime IS NULL OR superiorLimitTime != ");
        v3_8.append("?");
        v3_8.append(")");
        v3_8.append("\n");
        v3_8.append("    AND isGetComment = 0");
        v3_8.append("\n");
        v3_8.append("    ORDER BY ");
        v3_8.append("\n");
        v3_8.append("        CASE ");
        v3_8.append("\n");
        v3_8.append("            WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0 ");
        v3_8.append("\n");
        v3_8.append("            ELSE 1 ");
        v3_8.append("\n");
        v3_8.append("        END,");
        v3_8.append("\n");
        v3_8.append("        CASE taskType ");
        v3_8.append("\n");
        v3_8.append("              WHEN \'3\' THEN 1 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'2\' THEN 2 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'17\' THEN 3");
        v3_8.append("\n");
        v3_8.append("            WHEN \'4\' THEN 4 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'1\' THEN 5 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'29\' THEN 6");
        v3_8.append("\n");
        v3_8.append("            WHEN \'15\' THEN 7");
        v3_8.append("\n");
        v3_8.append("            WHEN \'16\' THEN 8");
        v3_8.append("\n");
        v3_8.append("            WHEN \'22\' THEN 9");
        v3_8.append("\n");
        v3_8.append("            WHEN \'23\' THEN 10");
        v3_8.append("\n");
        v3_8.append("            WHEN \'24\' THEN 11");
        v3_8.append("\n");
        v3_8.append("            ELSE 12");
        v3_8.append("\n");
        v3_8.append("        END,");
        v3_8.append("\n");
        v3_8.append("                    CASE ");
        v3_8.append("\n");
        v3_8.append("        WHEN taskType = \'16\' THEN ");
        v3_8.append("\n");
        v3_8.append("            CASE ");
        v3_8.append("\n");
        v3_8.append("                WHEN taskTypeQ = ");
        v3_8.append("?");
        v3_8.append(" THEN 0");
        v3_8.append("\n");
        v3_8.append("                ELSE 1");
        v3_8.append("\n");
        v3_8.append("            END");
        v3_8.append("\n");
        v3_8.append("        ELSE 2");
        v3_8.append("\n");
        v3_8.append("    END,");
        v3_8.append("\n");
        v3_8.append("        updateTime ASC");
        v3_8.append("\n");
        v3_8.append("    LIMIT ");
        v3_8.append("?");
        v3_8.append("\n");
        int v4_0 = (v6_7 + 4);
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire(v3_8.toString(), v4_0);
        if (p35 != null) {
            v3_1.bindString(1, p35);
        } else {
            v3_1.bindNull(1);
        }
        Throwable v0_1 = p37.iterator();
        int v7_9 = 2;
        while (v0_1.hasNext()) {
            int v8_6 = ((String) v0_1.next());
            if (v8_6 != 0) {
                v3_1.bindString(v7_9, v8_6);
            } else {
                v3_1.bindNull(v7_9);
            }
            v7_9++;
        }
        Throwable v0_2 = (v6_7 + 2);
        int v7_11 = this.__dataConverters.dateToTimestamp(p39);
        if (v7_11 != 0) {
            v3_1.bindLong(v0_2, v7_11.longValue());
        } else {
            v3_1.bindNull(v0_2);
        }
        android.database.Cursor v6_1 = (v6_7 + 3);
        if (p38 != 0) {
            v3_1.bindString(v6_1, p38);
        } else {
            v3_1.bindNull(v6_1);
        }
        if (p36 != null) {
            v3_1.bindLong(v4_0, ((long) p36.intValue()));
        } else {
            v3_1.bindNull(v4_0);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_4 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskKey");
            int v7_14 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "userId");
            int v8_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskTypeQ");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "failCount");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "isGetComment");
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "wechatId");
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "superiorLimitTime");
                java.util.ArrayList v3_7 = new java.util.ArrayList(v6_4.getCount());
            } catch (Throwable v0_8) {
                v6_4.close();
                v16.release();
                throw v0_8;
            }
            while (v6_4.moveToNext()) {
                String v18;
                if (!v6_4.isNull(v0_7)) {
                    v18 = v6_4.getString(v0_7);
                } else {
                    v18 = 0;
                }
                String v19;
                if (!v6_4.isNull(v7_14)) {
                    v19 = v6_4.getString(v7_14);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6_4.isNull(v8_3)) {
                    v20 = v6_4.getString(v8_3);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_4.isNull(v9_1)) {
                    v21 = v6_4.getString(v9_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_4.isNull(v10_1)) {
                    v22 = v6_4.getString(v10_1);
                } else {
                    v22 = 0;
                }
                int v5_18;
                if (!v6_4.isNull(v11_1)) {
                    v5_18 = v6_4.getString(v11_1);
                } else {
                    v5_18 = 0;
                }
                Throwable v33;
                java.util.List v23;
                if (v5_18 != 0) {
                    v33 = v0_7;
                    v23 = this.__listConverters.fromString(v5_18);
                } else {
                    v33 = v0_7;
                    v23 = 0;
                }
                Throwable v0_12;
                if (!v6_4.isNull(v12_1)) {
                    v0_12 = Long.valueOf(v6_4.getLong(v12_1));
                } else {
                    v0_12 = 0;
                }
                String v25;
                java.util.Date v24_1 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6_4.isNull(v13_1)) {
                    v25 = v6_4.getString(v13_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v6_4.isNull(v14_1)) {
                    v26 = v6_4.getString(v14_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_4.isNull(v15_1)) {
                    v27 = v6_4.getString(v15_1);
                } else {
                    v27 = 0;
                }
                int v5_21;
                int v28 = v6_4.getInt(v2_3);
                int v29 = v6_4.getInt(v4_3);
                Throwable v0_19 = v39_1;
                if (!v6_4.isNull(v0_19)) {
                    v5_21 = Long.valueOf(v6_4.getLong(v0_19));
                } else {
                    v5_21 = 0;
                }
                v39_1 = v0_19;
                int v31;
                java.util.Date v30_1 = this.__dataConverters.fromTimestamp(v5_21);
                Throwable v0_21 = v37_1;
                if (v6_4.getInt(v0_21) == 0) {
                    v31 = 0;
                } else {
                    v31 = 1;
                }
                int v5_23 = v38_1;
                String v32;
                if (!v6_4.isNull(v5_23)) {
                    v32 = v6_4.getString(v5_23);
                } else {
                    v32 = 0;
                }
                v37_1 = v0_21;
                v3_7.add(new com.yunke.repository.db.table.PendingTasksModel(v18, v19, v20, v21, v22, v23, v24_1, v25, v26, v27, v28, v29, v30_1, v31, v32));
                v38_1 = v5_23;
                v0_7 = v33;
            }
            v6_4.close();
            v16.release();
            return v3_7;
        } catch (Throwable v0_8) {
            v16 = v3_1;
        }
    }

    public java.util.List getFailureTaskByUserIdAll(String p36, Integer p37, String p38, java.util.Date p39)
    {
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM pending_tasks_table \n    WHERE userId = ? \n    AND taskStatus == \'-2\'\n    AND failCount > 0\n    AND (superiorLimitTime IS NULL OR superiorLimitTime != ?)\n    AND isGetComment = 0\n    ORDER BY \n        CASE \n            WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0 \n            ELSE 1 \n        END,\n        CASE taskType \n            WHEN \'3\' THEN 1 \n            WHEN \'2\' THEN 2 \n            WHEN \'17\' THEN 3\n            WHEN \'4\' THEN 4 \n            WHEN \'1\' THEN 5 \n            WHEN \'29\' THEN 6\n            WHEN \'15\' THEN 7\n            WHEN \'16\' THEN 8\n            WHEN \'22\' THEN 9\n            WHEN \'23\' THEN 10\n            WHEN \'24\' THEN 11\n            ELSE 12\n        END,\n                    CASE \n        WHEN taskType = \'16\' THEN \n            CASE \n                WHEN taskTypeQ = ? THEN 0\n                ELSE 1\n            END\n        ELSE 2\n    END,\n        updateTime ASC\n    LIMIT ?\n", 4);
        if (p36 != null) {
            v3_1.bindString(1, p36);
        } else {
            v3_1.bindNull(1);
        }
        Throwable v0_2 = this.__dataConverters.dateToTimestamp(p39);
        if (v0_2 != null) {
            v3_1.bindLong(2, v0_2.longValue());
        } else {
            v3_1.bindNull(2);
        }
        if (p38 != 0) {
            v3_1.bindString(3, p38);
        } else {
            v3_1.bindNull(3);
        }
        if (p37 != null) {
            v3_1.bindLong(4, ((long) p37.intValue()));
        } else {
            v3_1.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskKey");
            int v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskTypeQ");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "failCount");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isGetComment");
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "wechatId");
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "superiorLimitTime");
                java.util.ArrayList v3_7 = new java.util.ArrayList(v6_3.getCount());
            } catch (Throwable v0_17) {
                v6_3.close();
                v16.release();
                throw v0_17;
            }
            while (v6_3.moveToNext()) {
                String v19;
                if (!v6_3.isNull(v0_19)) {
                    v19 = v6_3.getString(v0_19);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6_3.isNull(v7_2)) {
                    v20 = v6_3.getString(v7_2);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_3.isNull(v8_1)) {
                    v21 = v6_3.getString(v8_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_3.isNull(v9_1)) {
                    v22 = v6_3.getString(v9_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_3.isNull(v10_1)) {
                    v23 = v6_3.getString(v10_1);
                } else {
                    v23 = 0;
                }
                int v5_11;
                if (!v6_3.isNull(v11_1)) {
                    v5_11 = v6_3.getString(v11_1);
                } else {
                    v5_11 = 0;
                }
                java.util.List v24;
                Throwable v34;
                if (v5_11 != 0) {
                    v34 = v0_19;
                    v24 = this.__listConverters.fromString(v5_11);
                } else {
                    v34 = v0_19;
                    v24 = 0;
                }
                Throwable v0_6;
                if (!v6_3.isNull(v12_1)) {
                    v0_6 = Long.valueOf(v6_3.getLong(v12_1));
                } else {
                    v0_6 = 0;
                }
                String v26;
                java.util.Date v25_1 = this.__dataConverters.fromTimestamp(v0_6);
                if (!v6_3.isNull(v13_1)) {
                    v26 = v6_3.getString(v13_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_3.isNull(v14_1)) {
                    v27 = v6_3.getString(v14_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6_3.isNull(v15_1)) {
                    v28 = v6_3.getString(v15_1);
                } else {
                    v28 = 0;
                }
                int v5_14;
                int v29 = v6_3.getInt(v2_3);
                int v30 = v6_3.getInt(v4_3);
                Throwable v0_13 = v17_1;
                if (!v6_3.isNull(v0_13)) {
                    v5_14 = Long.valueOf(v6_3.getLong(v0_13));
                } else {
                    v5_14 = 0;
                }
                v17_1 = v0_13;
                int v32;
                java.util.Date v31 = this.__dataConverters.fromTimestamp(v5_14);
                Throwable v0_15 = v38_1;
                if (v6_3.getInt(v0_15) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                int v5_16 = v39_1;
                String v33;
                if (!v6_3.isNull(v5_16)) {
                    v33 = v6_3.getString(v5_16);
                } else {
                    v33 = 0;
                }
                v38_1 = v0_15;
                v3_7.add(new com.yunke.repository.db.table.PendingTasksModel(v19, v20, v21, v22, v23, v24, v25_1, v26, v27, v28, v29, v30, v31, v32, v33));
                v39_1 = v5_16;
                v0_19 = v34;
            }
            v6_3.close();
            v16.release();
            return v3_7;
        } catch (Throwable v0_17) {
            v16 = v3_1;
        }
    }

    public java.util.List getFailureTaskByUserIdAllOrdered(String p1, Integer p2, String p3, java.util.Date p4, java.util.List p5)
    {
        return com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getFailureTaskByUserIdAllOrdered(this, p1, p2, p3, p4, p5);
    }

    public java.util.List getFailureTaskByUserIdOrdered(String p1, Integer p2, java.util.List p3, String p4, java.util.Date p5, java.util.List p6)
    {
        return com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getFailureTaskByUserIdOrdered(this, p1, p2, p3, p4, p5, p6);
    }

    public com.yunke.repository.db.table.PendingTasksModel getPendingTasks(String p35, String p36)
    {
        int v3_1 = androidx.room.RoomSQLiteQuery.acquire("select * from pending_tasks_table where userId=? and taskKey=?", 2);
        if (p35 != null) {
            v3_1.bindString(1, p35);
        } else {
            v3_1.bindNull(1);
        }
        if (p36 != null) {
            v3_1.bindString(2, p36);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            boolean v0_23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            com.yunke.repository.db.DataConverters v7_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskTypeQ");
            com.yunke.repository.db.DataConverters v2_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
            com.yunke.repository.db.table.PendingTasksModel v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "executeCount");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "superiorLimitTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                com.yunke.repository.db.table.PendingTasksModel v4_3;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isGetComment");
                int v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatId");
            } catch (boolean v0_21) {
                v6.close();
                v16.release();
                throw v0_21;
            }
            if (!v6.moveToFirst()) {
                v4_3 = 0;
            } else {
                String v19;
                if (!v6.isNull(v0_23)) {
                    v19 = v6.getString(v0_23);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6.isNull(v7_4)) {
                    v20 = v6.getString(v7_4);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6.isNull(v8_1)) {
                    v21 = v6.getString(v8_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6.isNull(v9_1)) {
                    v22 = v6.getString(v9_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6.isNull(v10_1)) {
                    v23 = v6.getString(v10_1);
                } else {
                    v23 = 0;
                }
                boolean v0_4;
                if (!v6.isNull(v11_1)) {
                    v0_4 = v6.getString(v11_1);
                } else {
                    v0_4 = 0;
                }
                java.util.List v24;
                if (v0_4) {
                    v24 = this.__listConverters.fromString(v0_4);
                } else {
                    v24 = 0;
                }
                boolean v0_7;
                if (!v6.isNull(v12_1)) {
                    v0_7 = Long.valueOf(v6.getLong(v12_1));
                } else {
                    v0_7 = 0;
                }
                String v26;
                java.util.Date v25 = this.__dataConverters.fromTimestamp(v0_7);
                if (!v6.isNull(v13_1)) {
                    v26 = v6.getString(v13_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6.isNull(v14_1)) {
                    v27 = v6.getString(v14_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6.isNull(v15_1)) {
                    v28 = v6.getString(v15_1);
                } else {
                    v28 = 0;
                }
                boolean v0_17;
                int v29 = v6.getInt(v2_4);
                int v30 = v6.getInt(v4_6);
                if (!v6.isNull(v5_1)) {
                    v0_17 = Long.valueOf(v6.getLong(v5_1));
                } else {
                    v0_17 = 0;
                }
                int v32;
                java.util.Date v31 = this.__dataConverters.fromTimestamp(v0_17);
                if (v6.getInt(v17) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                String v33;
                if (!v6.isNull(v3_5)) {
                    v33 = v6.getString(v3_5);
                } else {
                    v33 = 0;
                }
                v4_3 = new com.yunke.repository.db.table.PendingTasksModel(v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33);
            }
            v6.close();
            v16.release();
            return v4_3;
        } catch (boolean v0_21) {
            v16 = v3_1;
        }
    }

    public com.yunke.repository.db.table.PendingTasksModel getPendingTasksBack(String p35, String p36)
    {
        int v3_1 = androidx.room.RoomSQLiteQuery.acquire(" SELECT * FROM pending_tasks_table WHERE userId=? AND taskKey=?  AND failCount > 2", 2);
        if (p35 != null) {
            v3_1.bindString(1, p35);
        } else {
            v3_1.bindNull(1);
        }
        if (p36 != null) {
            v3_1.bindString(2, p36);
        } else {
            v3_1.bindNull(2);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            boolean v0_23 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskKey");
            com.yunke.repository.db.DataConverters v7_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "taskTypeQ");
            com.yunke.repository.db.DataConverters v2_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "failCount");
            com.yunke.repository.db.table.PendingTasksModel v4_6 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "executeCount");
            int v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "superiorLimitTime");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                com.yunke.repository.db.table.PendingTasksModel v4_3;
                int v17 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "isGetComment");
                int v3_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6, "wechatId");
            } catch (boolean v0_21) {
                v6.close();
                v16.release();
                throw v0_21;
            }
            if (!v6.moveToFirst()) {
                v4_3 = 0;
            } else {
                String v19;
                if (!v6.isNull(v0_23)) {
                    v19 = v6.getString(v0_23);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6.isNull(v7_4)) {
                    v20 = v6.getString(v7_4);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6.isNull(v8_1)) {
                    v21 = v6.getString(v8_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6.isNull(v9_1)) {
                    v22 = v6.getString(v9_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6.isNull(v10_1)) {
                    v23 = v6.getString(v10_1);
                } else {
                    v23 = 0;
                }
                boolean v0_4;
                if (!v6.isNull(v11_1)) {
                    v0_4 = v6.getString(v11_1);
                } else {
                    v0_4 = 0;
                }
                java.util.List v24;
                if (v0_4) {
                    v24 = this.__listConverters.fromString(v0_4);
                } else {
                    v24 = 0;
                }
                boolean v0_7;
                if (!v6.isNull(v12_1)) {
                    v0_7 = Long.valueOf(v6.getLong(v12_1));
                } else {
                    v0_7 = 0;
                }
                String v26;
                java.util.Date v25 = this.__dataConverters.fromTimestamp(v0_7);
                if (!v6.isNull(v13_1)) {
                    v26 = v6.getString(v13_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6.isNull(v14_1)) {
                    v27 = v6.getString(v14_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6.isNull(v15_1)) {
                    v28 = v6.getString(v15_1);
                } else {
                    v28 = 0;
                }
                boolean v0_17;
                int v29 = v6.getInt(v2_4);
                int v30 = v6.getInt(v4_6);
                if (!v6.isNull(v5_1)) {
                    v0_17 = Long.valueOf(v6.getLong(v5_1));
                } else {
                    v0_17 = 0;
                }
                int v32;
                java.util.Date v31 = this.__dataConverters.fromTimestamp(v0_17);
                if (v6.getInt(v17) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                String v33;
                if (!v6.isNull(v3_5)) {
                    v33 = v6.getString(v3_5);
                } else {
                    v33 = 0;
                }
                v4_3 = new com.yunke.repository.db.table.PendingTasksModel(v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v32, v33);
            }
            v6.close();
            v16.release();
            return v4_3;
        } catch (boolean v0_21) {
            v16 = v3_1;
        }
    }

    public java.util.List getTaskTaskType(String p37, java.util.List p38, Integer p39)
    {
        java.util.ArrayList v2_6 = androidx.room.util.StringUtil.newStringBuilder();
        v2_6.append("\n");
        v2_6.append("    SELECT * FROM pending_tasks_table ");
        v2_6.append("\n");
        v2_6.append("    WHERE userId = ");
        v2_6.append("?");
        v2_6.append(" ");
        v2_6.append("\n");
        v2_6.append("    AND taskStatus != \'-2\'");
        v2_6.append("\n");
        v2_6.append("    AND taskTypeQ IN (");
        int v5_21 = p38.size();
        androidx.room.util.StringUtil.appendPlaceholders(v2_6, v5_21);
        v2_6.append(")");
        v2_6.append("\n");
        v2_6.append("    AND isGetComment = 0");
        v2_6.append("\n");
        v2_6.append("    LIMIT ");
        v2_6.append("?");
        v2_6.append("\n");
        int v3_0 = 2;
        int v5_24 = (v5_21 + 2);
        java.util.ArrayList v2_8 = androidx.room.RoomSQLiteQuery.acquire(v2_6.toString(), v5_24);
        if (p37 != null) {
            v2_8.bindString(1, p37);
        } else {
            v2_8.bindNull(1);
        }
        Throwable v0_17 = p38.iterator();
        while (v0_17.hasNext()) {
            android.database.Cursor v6_2 = ((String) v0_17.next());
            if (v6_2 != null) {
                v2_8.bindString(v3_0, v6_2);
            } else {
                v2_8.bindNull(v3_0);
            }
            v3_0++;
        }
        if (p39 != 0) {
            v2_8.bindLong(v5_24, ((long) p39.intValue()));
        } else {
            v2_8.bindNull(v5_24);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_7 = androidx.room.util.DBUtil.query(this.__db, v2_8, 0, 0);
        try {
            Throwable v0_16 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "taskKey");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "taskTypeQ");
            int v3_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "failCount");
            int v4_5 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v2_8;
            try {
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "isGetComment");
                int v17_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "wechatId");
                int v18_0 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_7, "superiorLimitTime");
                java.util.ArrayList v2_5 = new java.util.ArrayList(v6_7.getCount());
            } catch (Throwable v0_1) {
                v6_7.close();
                v16.release();
                throw v0_1;
            }
            while (v6_7.moveToNext()) {
                String v20;
                if (!v6_7.isNull(v0_16)) {
                    v20 = v6_7.getString(v0_16);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_7.isNull(v7_1)) {
                    v21 = v6_7.getString(v7_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_7.isNull(v8_1)) {
                    v22 = v6_7.getString(v8_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_7.isNull(v9_1)) {
                    v23 = v6_7.getString(v9_1);
                } else {
                    v23 = 0;
                }
                String v24;
                if (!v6_7.isNull(v10_1)) {
                    v24 = v6_7.getString(v10_1);
                } else {
                    v24 = 0;
                }
                int v5_16;
                if (!v6_7.isNull(v11_1)) {
                    v5_16 = v6_7.getString(v11_1);
                } else {
                    v5_16 = 0;
                }
                Throwable v35;
                java.util.List v25;
                if (v5_16 != 0) {
                    v35 = v0_16;
                    v25 = this.__listConverters.fromString(v5_16);
                } else {
                    v35 = v0_16;
                    v25 = 0;
                }
                Throwable v0_5;
                if (!v6_7.isNull(v12_1)) {
                    v0_5 = Long.valueOf(v6_7.getLong(v12_1));
                } else {
                    v0_5 = 0;
                }
                String v27;
                java.util.Date v26_1 = this.__dataConverters.fromTimestamp(v0_5);
                if (!v6_7.isNull(v13_1)) {
                    v27 = v6_7.getString(v13_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6_7.isNull(v14_1)) {
                    v28 = v6_7.getString(v14_1);
                } else {
                    v28 = 0;
                }
                String v29;
                if (!v6_7.isNull(v15_1)) {
                    v29 = v6_7.getString(v15_1);
                } else {
                    v29 = 0;
                }
                int v5_20;
                int v30 = v6_7.getInt(v3_4);
                int v31 = v6_7.getInt(v4_5);
                Throwable v0_12 = v18_0;
                if (!v6_7.isNull(v0_12)) {
                    v5_20 = Long.valueOf(v6_7.getLong(v0_12));
                } else {
                    v5_20 = 0;
                }
                v18_0 = v0_12;
                int v33;
                java.util.Date v32 = this.__dataConverters.fromTimestamp(v5_20);
                Throwable v0_14 = v39_1;
                if (v6_7.getInt(v0_14) == 0) {
                    v33 = 0;
                } else {
                    v33 = 1;
                }
                int v5_23 = v17_0;
                String v34;
                if (!v6_7.isNull(v5_23)) {
                    v34 = v6_7.getString(v5_23);
                } else {
                    v34 = 0;
                }
                v39_1 = v0_14;
                v2_5.add(new com.yunke.repository.db.table.PendingTasksModel(v20, v21, v22, v23, v24, v25, v26_1, v27, v28, v29, v30, v31, v32, v33, v34));
                v17_0 = v5_23;
                v0_16 = v35;
            }
            v6_7.close();
            v16.release();
            return v2_5;
        } catch (Throwable v0_1) {
            v16 = v2_8;
        }
    }

    public java.util.List getTopPriorityTaskByUserId(String p35, Integer p36, java.util.List p37, String p38, java.util.Date p39)
    {
        java.util.ArrayList v3_8 = androidx.room.util.StringUtil.newStringBuilder();
        v3_8.append("\n");
        v3_8.append("    SELECT * FROM pending_tasks_table ");
        v3_8.append("\n");
        v3_8.append("    WHERE userId = ");
        v3_8.append("?");
        v3_8.append(" ");
        v3_8.append("\n");
        v3_8.append("    AND taskStatus != \'-2\'");
        v3_8.append("\n");
        v3_8.append("    AND taskType IN (");
        android.database.Cursor v6_6 = p37.size();
        androidx.room.util.StringUtil.appendPlaceholders(v3_8, v6_6);
        v3_8.append(")");
        v3_8.append("\n");
        v3_8.append("    AND (superiorLimitTime IS NULL OR superiorLimitTime != ");
        v3_8.append("?");
        v3_8.append(")");
        v3_8.append("\n");
        v3_8.append("    AND isGetComment = 0");
        v3_8.append("\n");
        v3_8.append("    ORDER BY ");
        v3_8.append("\n");
        v3_8.append("        CASE ");
        v3_8.append("\n");
        v3_8.append("            WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0 ");
        v3_8.append("\n");
        v3_8.append("            ELSE 1");
        v3_8.append("\n");
        v3_8.append("    END,");
        v3_8.append("\n");
        v3_8.append("\n");
        v3_8.append("        CASE taskType ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'3\' THEN 1 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'2\' THEN 2 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'17\' THEN 3");
        v3_8.append("\n");
        v3_8.append("            WHEN \'4\' THEN 4 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'1\' THEN 5 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'29\' THEN 6");
        v3_8.append("\n");
        v3_8.append("            WHEN \'15\' THEN 7");
        v3_8.append("\n");
        v3_8.append("            WHEN \'16\' THEN 8");
        v3_8.append("\n");
        v3_8.append("            WHEN \'22\' THEN 9");
        v3_8.append("\n");
        v3_8.append("            WHEN \'23\' THEN 10");
        v3_8.append("\n");
        v3_8.append("            WHEN \'24\' THEN 11");
        v3_8.append("\n");
        v3_8.append("            ELSE 12");
        v3_8.append("\n");
        v3_8.append("        END,");
        v3_8.append("\n");
        v3_8.append("        CASE ");
        v3_8.append("\n");
        v3_8.append("        WHEN taskType = \'16\' THEN ");
        v3_8.append("\n");
        v3_8.append("            CASE ");
        v3_8.append("\n");
        v3_8.append("                WHEN taskTypeQ = ");
        v3_8.append("?");
        v3_8.append(" THEN 0");
        v3_8.append("\n");
        v3_8.append("                ELSE 1");
        v3_8.append("\n");
        v3_8.append("            END");
        v3_8.append("\n");
        v3_8.append("        ELSE 2");
        v3_8.append("\n");
        v3_8.append("    END,");
        v3_8.append("\n");
        v3_8.append("        updateTime ASC");
        v3_8.append("\n");
        v3_8.append("    LIMIT ");
        v3_8.append("?");
        v3_8.append("\n");
        int v4_0 = (v6_6 + 4);
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire(v3_8.toString(), v4_0);
        if (p35 != null) {
            v3_1.bindString(1, p35);
        } else {
            v3_1.bindNull(1);
        }
        Throwable v0_1 = p37.iterator();
        int v7_7 = 2;
        while (v0_1.hasNext()) {
            int v8_6 = ((String) v0_1.next());
            if (v8_6 != 0) {
                v3_1.bindString(v7_7, v8_6);
            } else {
                v3_1.bindNull(v7_7);
            }
            v7_7++;
        }
        Throwable v0_2 = (v6_6 + 2);
        int v7_9 = this.__dataConverters.dateToTimestamp(p39);
        if (v7_9 != 0) {
            v3_1.bindLong(v0_2, v7_9.longValue());
        } else {
            v3_1.bindNull(v0_2);
        }
        android.database.Cursor v6_1 = (v6_6 + 3);
        if (p38 != 0) {
            v3_1.bindString(v6_1, p38);
        } else {
            v3_1.bindNull(v6_1);
        }
        if (p36 != null) {
            v3_1.bindLong(v4_0, ((long) p36.intValue()));
        } else {
            v3_1.bindNull(v4_0);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskKey");
            int v7_12 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskTypeQ");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "failCount");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isGetComment");
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "wechatId");
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "superiorLimitTime");
                java.util.ArrayList v3_7 = new java.util.ArrayList(v6_3.getCount());
            } catch (Throwable v0_8) {
                v6_3.close();
                v16.release();
                throw v0_8;
            }
            while (v6_3.moveToNext()) {
                String v18;
                if (!v6_3.isNull(v0_7)) {
                    v18 = v6_3.getString(v0_7);
                } else {
                    v18 = 0;
                }
                String v19;
                if (!v6_3.isNull(v7_12)) {
                    v19 = v6_3.getString(v7_12);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6_3.isNull(v8_3)) {
                    v20 = v6_3.getString(v8_3);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_3.isNull(v9_1)) {
                    v21 = v6_3.getString(v9_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_3.isNull(v10_1)) {
                    v22 = v6_3.getString(v10_1);
                } else {
                    v22 = 0;
                }
                int v5_18;
                if (!v6_3.isNull(v11_1)) {
                    v5_18 = v6_3.getString(v11_1);
                } else {
                    v5_18 = 0;
                }
                java.util.List v23;
                Throwable v33;
                if (v5_18 != 0) {
                    v33 = v0_7;
                    v23 = this.__listConverters.fromString(v5_18);
                } else {
                    v33 = v0_7;
                    v23 = 0;
                }
                Throwable v0_12;
                if (!v6_3.isNull(v12_1)) {
                    v0_12 = Long.valueOf(v6_3.getLong(v12_1));
                } else {
                    v0_12 = 0;
                }
                String v25;
                java.util.Date v24_1 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6_3.isNull(v13_1)) {
                    v25 = v6_3.getString(v13_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v6_3.isNull(v14_1)) {
                    v26 = v6_3.getString(v14_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_3.isNull(v15_1)) {
                    v27 = v6_3.getString(v15_1);
                } else {
                    v27 = 0;
                }
                int v5_21;
                int v28 = v6_3.getInt(v2_3);
                int v29 = v6_3.getInt(v4_3);
                Throwable v0_19 = v39_1;
                if (!v6_3.isNull(v0_19)) {
                    v5_21 = Long.valueOf(v6_3.getLong(v0_19));
                } else {
                    v5_21 = 0;
                }
                v39_1 = v0_19;
                int v31;
                java.util.Date v30_1 = this.__dataConverters.fromTimestamp(v5_21);
                Throwable v0_21 = v37_1;
                if (v6_3.getInt(v0_21) == 0) {
                    v31 = 0;
                } else {
                    v31 = 1;
                }
                int v5_23 = v38_1;
                String v32;
                if (!v6_3.isNull(v5_23)) {
                    v32 = v6_3.getString(v5_23);
                } else {
                    v32 = 0;
                }
                v37_1 = v0_21;
                v3_7.add(new com.yunke.repository.db.table.PendingTasksModel(v18, v19, v20, v21, v22, v23, v24_1, v25, v26, v27, v28, v29, v30_1, v31, v32));
                v38_1 = v5_23;
                v0_7 = v33;
            }
            v6_3.close();
            v16.release();
            return v3_7;
        } catch (Throwable v0_8) {
            v16 = v3_1;
        }
    }

    public java.util.List getTopPriorityTaskByUserIdAll(String p36, Integer p37, String p38, java.util.Date p39)
    {
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM pending_tasks_table \n    WHERE userId = ? \n    AND taskStatus != \'-2\'\n    AND (superiorLimitTime IS NULL OR superiorLimitTime != ?)\n    AND isGetComment = 0\n    ORDER BY \n        CASE \n            WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0 \n            ELSE 1 \n        END,\n        CASE taskType \n            WHEN \'3\' THEN 1 \n            WHEN \'2\' THEN 2 \n            WHEN \'17\' THEN 3\n            WHEN \'4\' THEN 4 \n            WHEN \'1\' THEN 5 \n            WHEN \'29\' THEN 6\n            WHEN \'15\' THEN 7\n            WHEN \'16\' THEN 8\n            WHEN \'22\' THEN 9\n            WHEN \'23\' THEN 10\n            WHEN \'24\' THEN 11\n            ELSE 12\n        END,\n              CASE \n        WHEN taskType = \'16\' THEN \n            CASE \n                WHEN taskTypeQ = ? THEN 0\n                ELSE 1\n            END\n        ELSE 2\n    END,\n        updateTime ASC\n    LIMIT ?\n", 4);
        if (p36 != null) {
            v3_1.bindString(1, p36);
        } else {
            v3_1.bindNull(1);
        }
        Throwable v0_2 = this.__dataConverters.dateToTimestamp(p39);
        if (v0_2 != null) {
            v3_1.bindLong(2, v0_2.longValue());
        } else {
            v3_1.bindNull(2);
        }
        if (p38 != 0) {
            v3_1.bindString(3, p38);
        } else {
            v3_1.bindNull(3);
        }
        if (p37 != null) {
            v3_1.bindLong(4, ((long) p37.intValue()));
        } else {
            v3_1.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskKey");
            int v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskTypeQ");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "failCount");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isGetComment");
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "wechatId");
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "superiorLimitTime");
                java.util.ArrayList v3_7 = new java.util.ArrayList(v6_3.getCount());
            } catch (Throwable v0_17) {
                v6_3.close();
                v16.release();
                throw v0_17;
            }
            while (v6_3.moveToNext()) {
                String v19;
                if (!v6_3.isNull(v0_19)) {
                    v19 = v6_3.getString(v0_19);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6_3.isNull(v7_2)) {
                    v20 = v6_3.getString(v7_2);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_3.isNull(v8_1)) {
                    v21 = v6_3.getString(v8_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_3.isNull(v9_1)) {
                    v22 = v6_3.getString(v9_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_3.isNull(v10_1)) {
                    v23 = v6_3.getString(v10_1);
                } else {
                    v23 = 0;
                }
                int v5_11;
                if (!v6_3.isNull(v11_1)) {
                    v5_11 = v6_3.getString(v11_1);
                } else {
                    v5_11 = 0;
                }
                java.util.List v24;
                Throwable v34;
                if (v5_11 != 0) {
                    v34 = v0_19;
                    v24 = this.__listConverters.fromString(v5_11);
                } else {
                    v34 = v0_19;
                    v24 = 0;
                }
                Throwable v0_6;
                if (!v6_3.isNull(v12_1)) {
                    v0_6 = Long.valueOf(v6_3.getLong(v12_1));
                } else {
                    v0_6 = 0;
                }
                String v26;
                java.util.Date v25_1 = this.__dataConverters.fromTimestamp(v0_6);
                if (!v6_3.isNull(v13_1)) {
                    v26 = v6_3.getString(v13_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_3.isNull(v14_1)) {
                    v27 = v6_3.getString(v14_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6_3.isNull(v15_1)) {
                    v28 = v6_3.getString(v15_1);
                } else {
                    v28 = 0;
                }
                int v5_14;
                int v29 = v6_3.getInt(v2_3);
                int v30 = v6_3.getInt(v4_3);
                Throwable v0_13 = v17_1;
                if (!v6_3.isNull(v0_13)) {
                    v5_14 = Long.valueOf(v6_3.getLong(v0_13));
                } else {
                    v5_14 = 0;
                }
                v17_1 = v0_13;
                int v32;
                java.util.Date v31 = this.__dataConverters.fromTimestamp(v5_14);
                Throwable v0_15 = v38_1;
                if (v6_3.getInt(v0_15) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                int v5_16 = v39_1;
                String v33;
                if (!v6_3.isNull(v5_16)) {
                    v33 = v6_3.getString(v5_16);
                } else {
                    v33 = 0;
                }
                v38_1 = v0_15;
                v3_7.add(new com.yunke.repository.db.table.PendingTasksModel(v19, v20, v21, v22, v23, v24, v25_1, v26, v27, v28, v29, v30, v31, v32, v33));
                v39_1 = v5_16;
                v0_19 = v34;
            }
            v6_3.close();
            v16.release();
            return v3_7;
        } catch (Throwable v0_17) {
            v16 = v3_1;
        }
    }

    public java.util.List getTopPriorityTaskByUserIdAllOrdered(String p1, Integer p2, String p3, java.util.Date p4, java.util.List p5)
    {
        return com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdAllOrdered(this, p1, p2, p3, p4, p5);
    }

    public java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskName(String p36, Integer p37, String p38, java.util.Date p39)
    {
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire("\n    SELECT * FROM pending_tasks_table \n    WHERE userId = ? \n    AND taskStatus != \'-2\'\n    AND (superiorLimitTime IS NULL OR superiorLimitTime != ?)\n    AND isGetComment = 0\n    AND taskName IS NOT NULL\n    AND taskName != \'\'\n    ORDER BY \n        CASE \n            WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0 \n            ELSE 1 \n        END,\n        CASE taskType \n            WHEN \'3\' THEN 1 \n            WHEN \'2\' THEN 2 \n            WHEN \'17\' THEN 3\n            WHEN \'4\' THEN 4 \n            WHEN \'1\' THEN 5 \n            WHEN \'29\' THEN 6\n            WHEN \'15\' THEN 7\n            WHEN \'16\' THEN 8\n            WHEN \'22\' THEN 9\n            WHEN \'23\' THEN 10\n            WHEN \'24\' THEN 11\n            ELSE 12\n        END,\n              CASE \n        WHEN taskType = \'16\' THEN \n            CASE \n                WHEN taskTypeQ = ? THEN 0\n                ELSE 1\n            END\n        ELSE 2\n    END,\n        updateTime ASC\n    LIMIT ?\n", 4);
        if (p36 != null) {
            v3_1.bindString(1, p36);
        } else {
            v3_1.bindNull(1);
        }
        Throwable v0_2 = this.__dataConverters.dateToTimestamp(p39);
        if (v0_2 != null) {
            v3_1.bindLong(2, v0_2.longValue());
        } else {
            v3_1.bindNull(2);
        }
        if (p38 != 0) {
            v3_1.bindString(3, p38);
        } else {
            v3_1.bindNull(3);
        }
        if (p37 != null) {
            v3_1.bindLong(4, ((long) p37.intValue()));
        } else {
            v3_1.bindNull(4);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_3 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_19 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskKey");
            int v7_2 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "userId");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "taskTypeQ");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "failCount");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "isGetComment");
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "wechatId");
                int v17_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_3, "superiorLimitTime");
                java.util.ArrayList v3_7 = new java.util.ArrayList(v6_3.getCount());
            } catch (Throwable v0_17) {
                v6_3.close();
                v16.release();
                throw v0_17;
            }
            while (v6_3.moveToNext()) {
                String v19;
                if (!v6_3.isNull(v0_19)) {
                    v19 = v6_3.getString(v0_19);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6_3.isNull(v7_2)) {
                    v20 = v6_3.getString(v7_2);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_3.isNull(v8_1)) {
                    v21 = v6_3.getString(v8_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_3.isNull(v9_1)) {
                    v22 = v6_3.getString(v9_1);
                } else {
                    v22 = 0;
                }
                String v23;
                if (!v6_3.isNull(v10_1)) {
                    v23 = v6_3.getString(v10_1);
                } else {
                    v23 = 0;
                }
                int v5_11;
                if (!v6_3.isNull(v11_1)) {
                    v5_11 = v6_3.getString(v11_1);
                } else {
                    v5_11 = 0;
                }
                java.util.List v24;
                Throwable v34;
                if (v5_11 != 0) {
                    v34 = v0_19;
                    v24 = this.__listConverters.fromString(v5_11);
                } else {
                    v34 = v0_19;
                    v24 = 0;
                }
                Throwable v0_6;
                if (!v6_3.isNull(v12_1)) {
                    v0_6 = Long.valueOf(v6_3.getLong(v12_1));
                } else {
                    v0_6 = 0;
                }
                String v26;
                java.util.Date v25_1 = this.__dataConverters.fromTimestamp(v0_6);
                if (!v6_3.isNull(v13_1)) {
                    v26 = v6_3.getString(v13_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_3.isNull(v14_1)) {
                    v27 = v6_3.getString(v14_1);
                } else {
                    v27 = 0;
                }
                String v28;
                if (!v6_3.isNull(v15_1)) {
                    v28 = v6_3.getString(v15_1);
                } else {
                    v28 = 0;
                }
                int v5_14;
                int v29 = v6_3.getInt(v2_3);
                int v30 = v6_3.getInt(v4_3);
                Throwable v0_13 = v17_1;
                if (!v6_3.isNull(v0_13)) {
                    v5_14 = Long.valueOf(v6_3.getLong(v0_13));
                } else {
                    v5_14 = 0;
                }
                v17_1 = v0_13;
                int v32;
                java.util.Date v31 = this.__dataConverters.fromTimestamp(v5_14);
                Throwable v0_15 = v38_1;
                if (v6_3.getInt(v0_15) == 0) {
                    v32 = 0;
                } else {
                    v32 = 1;
                }
                int v5_16 = v39_1;
                String v33;
                if (!v6_3.isNull(v5_16)) {
                    v33 = v6_3.getString(v5_16);
                } else {
                    v33 = 0;
                }
                v38_1 = v0_15;
                v3_7.add(new com.yunke.repository.db.table.PendingTasksModel(v19, v20, v21, v22, v23, v24, v25_1, v26, v27, v28, v29, v30, v31, v32, v33));
                v39_1 = v5_16;
                v0_19 = v34;
            }
            v6_3.close();
            v16.release();
            return v3_7;
        } catch (Throwable v0_17) {
            v16 = v3_1;
        }
    }

    public java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFind(String p35, Integer p36, java.util.List p37, String p38, java.util.Date p39)
    {
        java.util.ArrayList v3_8 = androidx.room.util.StringUtil.newStringBuilder();
        v3_8.append("\n");
        v3_8.append("    SELECT * FROM pending_tasks_table ");
        v3_8.append("\n");
        v3_8.append("    WHERE userId = ");
        v3_8.append("?");
        v3_8.append(" ");
        v3_8.append("\n");
        v3_8.append("    AND taskStatus != \'-2\'");
        v3_8.append("\n");
        v3_8.append("    AND taskType IN (");
        android.database.Cursor v6_6 = p37.size();
        androidx.room.util.StringUtil.appendPlaceholders(v3_8, v6_6);
        v3_8.append(")");
        v3_8.append("\n");
        v3_8.append("    AND (superiorLimitTime IS NULL OR superiorLimitTime != ");
        v3_8.append("?");
        v3_8.append(")");
        v3_8.append("\n");
        v3_8.append("    AND isGetComment = 0");
        v3_8.append("\n");
        v3_8.append("    AND taskName IS NOT NULL");
        v3_8.append("\n");
        v3_8.append("    AND taskName != \'\'");
        v3_8.append("\n");
        v3_8.append("    ORDER BY ");
        v3_8.append("\n");
        v3_8.append("        CASE ");
        v3_8.append("\n");
        v3_8.append("            WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0 ");
        v3_8.append("\n");
        v3_8.append("            ELSE 1 ");
        v3_8.append("\n");
        v3_8.append("        END,");
        v3_8.append("\n");
        v3_8.append("        CASE taskType ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'3\' THEN 1 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'2\' THEN 2 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'17\' THEN 3");
        v3_8.append("\n");
        v3_8.append("            WHEN \'4\' THEN 4 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'1\' THEN 5 ");
        v3_8.append("\n");
        v3_8.append("            WHEN \'29\' THEN 6");
        v3_8.append("\n");
        v3_8.append("            WHEN \'15\' THEN 7");
        v3_8.append("\n");
        v3_8.append("            WHEN \'16\' THEN 8");
        v3_8.append("\n");
        v3_8.append("            WHEN \'22\' THEN 9");
        v3_8.append("\n");
        v3_8.append("            WHEN \'23\' THEN 10");
        v3_8.append("\n");
        v3_8.append("            WHEN \'24\' THEN 11");
        v3_8.append("\n");
        v3_8.append("            ELSE 12");
        v3_8.append("\n");
        v3_8.append("        END,");
        v3_8.append("\n");
        v3_8.append("              CASE ");
        v3_8.append("\n");
        v3_8.append("        WHEN taskType = \'16\' THEN ");
        v3_8.append("\n");
        v3_8.append("            CASE ");
        v3_8.append("\n");
        v3_8.append("                WHEN taskTypeQ = ");
        v3_8.append("?");
        v3_8.append(" THEN 0");
        v3_8.append("\n");
        v3_8.append("                ELSE 1");
        v3_8.append("\n");
        v3_8.append("            END");
        v3_8.append("\n");
        v3_8.append("        ELSE 2");
        v3_8.append("\n");
        v3_8.append("    END,");
        v3_8.append("\n");
        v3_8.append("        updateTime ASC");
        v3_8.append("\n");
        v3_8.append("    LIMIT ");
        v3_8.append("?");
        v3_8.append("\n");
        int v4_0 = (v6_6 + 4);
        java.util.ArrayList v3_1 = androidx.room.RoomSQLiteQuery.acquire(v3_8.toString(), v4_0);
        if (p35 != null) {
            v3_1.bindString(1, p35);
        } else {
            v3_1.bindNull(1);
        }
        Throwable v0_1 = p37.iterator();
        int v7_10 = 2;
        while (v0_1.hasNext()) {
            int v8_6 = ((String) v0_1.next());
            if (v8_6 != 0) {
                v3_1.bindString(v7_10, v8_6);
            } else {
                v3_1.bindNull(v7_10);
            }
            v7_10++;
        }
        Throwable v0_2 = (v6_6 + 2);
        int v7_12 = this.__dataConverters.dateToTimestamp(p39);
        if (v7_12 != 0) {
            v3_1.bindLong(v0_2, v7_12.longValue());
        } else {
            v3_1.bindNull(v0_2);
        }
        android.database.Cursor v6_1 = (v6_6 + 3);
        if (p38 != 0) {
            v3_1.bindString(v6_1, p38);
        } else {
            v3_1.bindNull(v6_1);
        }
        if (p36 != null) {
            v3_1.bindLong(v4_0, ((long) p36.intValue()));
        } else {
            v3_1.bindNull(v4_0);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v6_4 = androidx.room.util.DBUtil.query(this.__db, v3_1, 0, 0);
        try {
            Throwable v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskKey");
            int v7_15 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "userId");
            int v8_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskType");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskName");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskEntity");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "sendPeople");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "updateTime");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskStatus");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "isCondition");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "taskTypeQ");
            int v2_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "failCount");
            int v4_3 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "executeCount");
            androidx.room.RoomSQLiteQuery v16 = v3_1;
            try {
                int v37_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "isGetComment");
                int v38_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "wechatId");
                int v39_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v6_4, "superiorLimitTime");
                java.util.ArrayList v3_7 = new java.util.ArrayList(v6_4.getCount());
            } catch (Throwable v0_8) {
                v6_4.close();
                v16.release();
                throw v0_8;
            }
            while (v6_4.moveToNext()) {
                String v18;
                if (!v6_4.isNull(v0_7)) {
                    v18 = v6_4.getString(v0_7);
                } else {
                    v18 = 0;
                }
                String v19;
                if (!v6_4.isNull(v7_15)) {
                    v19 = v6_4.getString(v7_15);
                } else {
                    v19 = 0;
                }
                String v20;
                if (!v6_4.isNull(v8_3)) {
                    v20 = v6_4.getString(v8_3);
                } else {
                    v20 = 0;
                }
                String v21;
                if (!v6_4.isNull(v9_1)) {
                    v21 = v6_4.getString(v9_1);
                } else {
                    v21 = 0;
                }
                String v22;
                if (!v6_4.isNull(v10_1)) {
                    v22 = v6_4.getString(v10_1);
                } else {
                    v22 = 0;
                }
                int v5_18;
                if (!v6_4.isNull(v11_1)) {
                    v5_18 = v6_4.getString(v11_1);
                } else {
                    v5_18 = 0;
                }
                java.util.List v23;
                Throwable v33;
                if (v5_18 != 0) {
                    v33 = v0_7;
                    v23 = this.__listConverters.fromString(v5_18);
                } else {
                    v33 = v0_7;
                    v23 = 0;
                }
                Throwable v0_12;
                if (!v6_4.isNull(v12_1)) {
                    v0_12 = Long.valueOf(v6_4.getLong(v12_1));
                } else {
                    v0_12 = 0;
                }
                String v25;
                java.util.Date v24_1 = this.__dataConverters.fromTimestamp(v0_12);
                if (!v6_4.isNull(v13_1)) {
                    v25 = v6_4.getString(v13_1);
                } else {
                    v25 = 0;
                }
                String v26;
                if (!v6_4.isNull(v14_1)) {
                    v26 = v6_4.getString(v14_1);
                } else {
                    v26 = 0;
                }
                String v27;
                if (!v6_4.isNull(v15_1)) {
                    v27 = v6_4.getString(v15_1);
                } else {
                    v27 = 0;
                }
                int v5_21;
                int v28 = v6_4.getInt(v2_3);
                int v29 = v6_4.getInt(v4_3);
                Throwable v0_19 = v39_1;
                if (!v6_4.isNull(v0_19)) {
                    v5_21 = Long.valueOf(v6_4.getLong(v0_19));
                } else {
                    v5_21 = 0;
                }
                v39_1 = v0_19;
                int v31;
                java.util.Date v30_1 = this.__dataConverters.fromTimestamp(v5_21);
                Throwable v0_21 = v37_1;
                if (v6_4.getInt(v0_21) == 0) {
                    v31 = 0;
                } else {
                    v31 = 1;
                }
                int v5_23 = v38_1;
                String v32;
                if (!v6_4.isNull(v5_23)) {
                    v32 = v6_4.getString(v5_23);
                } else {
                    v32 = 0;
                }
                v37_1 = v0_21;
                v3_7.add(new com.yunke.repository.db.table.PendingTasksModel(v18, v19, v20, v21, v22, v23, v24_1, v25, v26, v27, v28, v29, v30_1, v31, v32));
                v38_1 = v5_23;
                v0_7 = v33;
            }
            v6_4.close();
            v16.release();
            return v3_7;
        } catch (Throwable v0_8) {
            v16 = v3_1;
        }
    }

    public java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered(String p1, Integer p2, java.util.List p3, String p4, java.util.Date p5, java.util.List p6)
    {
        return com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered(this, p1, p2, p3, p4, p5, p6);
    }

    public java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered(String p1, Integer p2, String p3, java.util.Date p4, java.util.List p5)
    {
        return com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered(this, p1, p2, p3, p4, p5);
    }

    public java.util.List getTopPriorityTaskByUserIdOrdered(String p1, Integer p2, java.util.List p3, String p4, java.util.Date p5, java.util.List p6)
    {
        return com.yunke.repository.db.dao.PendingTasksDao$DefaultImpls.getTopPriorityTaskByUserIdOrdered(this, p1, p2, p3, p4, p5, p6);
    }

    public void pendingTasksDeleteAll()
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfPendingTasksDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfPendingTasksDeleteAll.release(v0_2);
            return;
        } catch (Throwable v1_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfPendingTasksDeleteAll.release(v0_2);
            throw v1_2;
        }
    }

    public void pendingTasksDeleteTask(String p3, String p4)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfPendingTasksDeleteTask.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        if (p4 != null) {
            v0_2.bindString(2, p4);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfPendingTasksDeleteTask.release(v0_2);
            return;
        } catch (Throwable v3_5) {
            this.__db.endTransaction();
            this.__preparedStmtOfPendingTasksDeleteTask.release(v0_2);
            throw v3_5;
        }
    }

    public void pendingTasksDeleteUpdate(String p4, String p5, String p6, java.util.Date p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfPendingTasksDeleteUpdate.acquire();
        if (p6 != 0) {
            v0_2.bindString(1, p6);
        } else {
            v0_2.bindNull(1);
        }
        int v6_1 = this.__dataConverters.dateToTimestamp(p7);
        if (v6_1 != 0) {
            v0_2.bindLong(2, v6_1.longValue());
        } else {
            v0_2.bindNull(2);
        }
        if (p4 != null) {
            v0_2.bindString(3, p4);
        } else {
            v0_2.bindNull(3);
        }
        if (p5 != null) {
            v0_2.bindString(4, p5);
        } else {
            v0_2.bindNull(4);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfPendingTasksDeleteUpdate.release(v0_2);
            return;
        } catch (Throwable v4_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfPendingTasksDeleteUpdate.release(v0_2);
            throw v4_6;
        }
    }

    public void pendingTasksInsert(com.yunke.repository.db.table.PendingTasksModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfPendingTasksModel.insert(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }

    public java.util.List queryPendingTasksWithCustomOrder(androidx.sqlite.db.SupportSQLiteQuery p4)
    {
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v4_1 = androidx.room.util.DBUtil.query(this.__db, p4, 0, 0);
        try {
            Throwable v0_1 = new java.util.ArrayList(v4_1.getCount());
        } catch (Throwable v0_2) {
            v4_1.close();
            throw v0_2;
        }
        while (v4_1.moveToNext()) {
            v0_1.add(this.__entityCursorConverter_comYunkeRepositoryDbTablePendingTasksModel(v4_1));
        }
        v4_1.close();
        return v0_1;
    }

    public void restAddCount(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfRestAddCount.acquire();
        if (p3 != null) {
            v0_2.bindString(1, p3);
        } else {
            v0_2.bindNull(1);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfRestAddCount.release(v0_2);
            return;
        } catch (Throwable v3_4) {
            this.__db.endTransaction();
            this.__preparedStmtOfRestAddCount.release(v0_2);
            throw v3_4;
        }
    }

    public void updateExecuteCount(String p5, String p6, int p7)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateExecuteCount.acquire();
        v0_2.bindLong(1, ((long) p7));
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        if (p6 != null) {
            v0_2.bindString(3, p6);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateExecuteCount.release(v0_2);
            return;
        } catch (Throwable v5_6) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateExecuteCount.release(v0_2);
            throw v5_6;
        }
    }

    public void updatePendingTask(com.yunke.repository.db.table.PendingTasksModel p2)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfPendingTasksModel.handle(p2);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return;
        } catch (Throwable v2_1) {
            this.__db.endTransaction();
            throw v2_1;
        }
    }
}
