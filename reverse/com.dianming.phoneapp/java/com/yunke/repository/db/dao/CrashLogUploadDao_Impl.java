package com.yunke.repository.db.dao;
public final class CrashLogUploadDao_Impl implements com.yunke.repository.db.dao.CrashLogUploadDao {
    private final androidx.room.RoomDatabase __db;
    private final androidx.room.EntityInsertionAdapter __insertionAdapterOfCrashLogUploadModel;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfAccumulateErrorPrecise;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfMarkStartUpload;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfMarkUploadFailure;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfMarkUploadSuccessIfExists;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfTryMarkStartUpload;
    private final androidx.room.SharedSQLiteStatement __preparedStmtOfUpdateAppInfo;

    public CrashLogUploadDao_Impl(androidx.room.RoomDatabase p2)
    {
        this.__db = p2;
        this.__insertionAdapterOfCrashLogUploadModel = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$1(this, p2);
        this.__preparedStmtOfMarkStartUpload = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$2(this, p2);
        this.__preparedStmtOfTryMarkStartUpload = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$3(this, p2);
        this.__preparedStmtOfMarkUploadFailure = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$4(this, p2);
        this.__preparedStmtOfMarkUploadSuccessIfExists = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$5(this, p2);
        this.__preparedStmtOfUpdateAppInfo = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$6(this, p2);
        this.__preparedStmtOfAccumulateErrorPrecise = new com.yunke.repository.db.dao.CrashLogUploadDao_Impl$7(this, p2);
        return;
    }

    public static java.util.List getRequiredConverters()
    {
        return java.util.Collections.EMPTY_LIST;
    }

    public int accumulateErrorPrecise(String p4, int p5)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfAccumulateErrorPrecise.acquire();
        v0_2.bindLong(1, ((long) p5));
        v0_2.bindLong(2, ((long) p5));
        if (p4 != null) {
            v0_2.bindString(3, p4);
        } else {
            v0_2.bindNull(3);
        }
        this.__db.beginTransaction();
        try {
            Throwable v4_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfAccumulateErrorPrecise.release(v0_2);
            return v4_2;
        } catch (Throwable v4_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfAccumulateErrorPrecise.release(v0_2);
            throw v4_3;
        }
    }

    public java.util.List findPendingOrFailedWithLocalFiles()
    {
        androidx.room.RoomSQLiteQuery v3 = androidx.room.RoomSQLiteQuery.acquire("SELECT `crash_log_upload_tab`.`dayKey` AS `dayKey`, `crash_log_upload_tab`.`createdAt` AS `createdAt`, `crash_log_upload_tab`.`updatedAt` AS `updatedAt`, `crash_log_upload_tab`.`crashCount` AS `crashCount`, `crash_log_upload_tab`.`scriptErrorCount` AS `scriptErrorCount`, `crash_log_upload_tab`.`errorCount` AS `errorCount`, `crash_log_upload_tab`.`uploadStatus` AS `uploadStatus`, `crash_log_upload_tab`.`uploadTrigger` AS `uploadTrigger`, `crash_log_upload_tab`.`uploadTryCount` AS `uploadTryCount`, `crash_log_upload_tab`.`lastUploadTime` AS `lastUploadTime`, `crash_log_upload_tab`.`appVersionCode` AS `appVersionCode`, `crash_log_upload_tab`.`appVersionName` AS `appVersionName`, `crash_log_upload_tab`.`deviceModel` AS `deviceModel` FROM crash_log_upload_tab WHERE (uploadStatus IN (0, 3)) AND (crashCount > 0 OR scriptErrorCount > 0)", 0);
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v5 = androidx.room.util.DBUtil.query(this.__db, v3, 0, 0);
        try {
            Throwable v0_2 = new java.util.ArrayList(v5.getCount());
        } catch (Throwable v0_5) {
            v5.close();
            v3.release();
            throw v0_5;
        }
        while (v5.moveToNext()) {
            String v8;
            if (!v5.isNull(0)) {
                v8 = v5.getString(0);
            } else {
                v8 = 0;
            }
            Long v19;
            long v9 = v5.getLong(1);
            long v11 = v5.getLong(2);
            int v13 = v5.getInt(3);
            int v14 = v5.getInt(4);
            int v15 = v5.getInt(5);
            int v16 = v5.getInt(6);
            int v17 = v5.getInt(7);
            int v18 = v5.getInt(8);
            if (!v5.isNull(9)) {
                v19 = Long.valueOf(v5.getLong(9));
            } else {
                v19 = 0;
            }
            Integer v20;
            if (!v5.isNull(10)) {
                v20 = Integer.valueOf(v5.getInt(10));
            } else {
                v20 = 0;
            }
            String v21;
            if (!v5.isNull(11)) {
                v21 = v5.getString(11);
            } else {
                v21 = 0;
            }
            String v22;
            if (!v5.isNull(12)) {
                v22 = v5.getString(12);
            } else {
                v22 = 0;
            }
            v0_2.add(new com.yunke.repository.db.table.CrashLogUploadModel(v8, v9, v11, v13, v14, v15, v16, v17, v18, v19, v20, v21, v22));
        }
        v5.close();
        v3.release();
        return v0_2;
    }

    public com.yunke.repository.db.table.CrashLogUploadModel getAllByDayKey(String p33)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM crash_log_upload_tab WHERE dayKey = ? LIMIT 1", 1);
        if (p33 != null) {
            v2_1.bindString(1, p33);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            com.yunke.repository.db.table.CrashLogUploadModel v4_1;
            boolean v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "dayKey");
            long v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "createdAt");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "updatedAt");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "crashCount");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "scriptErrorCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "errorCount");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uploadStatus");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uploadTrigger");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uploadTryCount");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "lastUploadTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "appVersionCode");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "appVersionName");
            com.yunke.repository.db.table.CrashLogUploadModel v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "deviceModel");
        } catch (boolean v0_5) {
            v3_1.close();
            v2_1.release();
            throw v0_5;
        }
        if (!v3_1.moveToFirst()) {
            v4_1 = 0;
        } else {
            String v17;
            if (!v3_1.isNull(v0_7)) {
                v17 = v3_1.getString(v0_7);
            } else {
                v17 = 0;
            }
            Long v28;
            long v18 = v3_1.getLong(v5_1);
            long v20 = v3_1.getLong(v6_1);
            int v22 = v3_1.getInt(v7_1);
            int v23 = v3_1.getInt(v8_1);
            int v24 = v3_1.getInt(v9_1);
            int v25 = v3_1.getInt(v10_1);
            int v26 = v3_1.getInt(v11_1);
            int v27 = v3_1.getInt(v12_1);
            if (!v3_1.isNull(v13_1)) {
                v28 = Long.valueOf(v3_1.getLong(v13_1));
            } else {
                v28 = 0;
            }
            Integer v29;
            if (!v3_1.isNull(v14_1)) {
                v29 = Integer.valueOf(v3_1.getInt(v14_1));
            } else {
                v29 = 0;
            }
            String v30;
            if (!v3_1.isNull(v15_1)) {
                v30 = v3_1.getString(v15_1);
            } else {
                v30 = 0;
            }
            String v31;
            if (!v3_1.isNull(v4_4)) {
                v31 = v3_1.getString(v4_4);
            } else {
                v31 = 0;
            }
            v4_1 = new com.yunke.repository.db.table.CrashLogUploadModel(v17, v18, v20, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31);
        }
        v3_1.close();
        v2_1.release();
        return v4_1;
    }

    public com.yunke.repository.db.table.CrashLogUploadModel getByDayKey(String p33)
    {
        androidx.room.RoomSQLiteQuery v2_1 = androidx.room.RoomSQLiteQuery.acquire("SELECT * FROM crash_log_upload_tab WHERE dayKey = ? AND uploadStatus = 0  LIMIT 1", 1);
        if (p33 != null) {
            v2_1.bindString(1, p33);
        } else {
            v2_1.bindNull(1);
        }
        this.__db.assertNotSuspendingTransaction();
        android.database.Cursor v3_1 = androidx.room.util.DBUtil.query(this.__db, v2_1, 0, 0);
        try {
            com.yunke.repository.db.table.CrashLogUploadModel v4_1;
            boolean v0_7 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "dayKey");
            long v5_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "createdAt");
            int v6_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "updatedAt");
            int v7_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "crashCount");
            int v8_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "scriptErrorCount");
            int v9_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "errorCount");
            int v10_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uploadStatus");
            int v11_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uploadTrigger");
            int v12_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "uploadTryCount");
            int v13_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "lastUploadTime");
            int v14_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "appVersionCode");
            int v15_1 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "appVersionName");
            com.yunke.repository.db.table.CrashLogUploadModel v4_4 = androidx.room.util.CursorUtil.getColumnIndexOrThrow(v3_1, "deviceModel");
        } catch (boolean v0_5) {
            v3_1.close();
            v2_1.release();
            throw v0_5;
        }
        if (!v3_1.moveToFirst()) {
            v4_1 = 0;
        } else {
            String v17;
            if (!v3_1.isNull(v0_7)) {
                v17 = v3_1.getString(v0_7);
            } else {
                v17 = 0;
            }
            Long v28;
            long v18 = v3_1.getLong(v5_1);
            long v20 = v3_1.getLong(v6_1);
            int v22 = v3_1.getInt(v7_1);
            int v23 = v3_1.getInt(v8_1);
            int v24 = v3_1.getInt(v9_1);
            int v25 = v3_1.getInt(v10_1);
            int v26 = v3_1.getInt(v11_1);
            int v27 = v3_1.getInt(v12_1);
            if (!v3_1.isNull(v13_1)) {
                v28 = Long.valueOf(v3_1.getLong(v13_1));
            } else {
                v28 = 0;
            }
            Integer v29;
            if (!v3_1.isNull(v14_1)) {
                v29 = Integer.valueOf(v3_1.getInt(v14_1));
            } else {
                v29 = 0;
            }
            String v30;
            if (!v3_1.isNull(v15_1)) {
                v30 = v3_1.getString(v15_1);
            } else {
                v30 = 0;
            }
            String v31;
            if (!v3_1.isNull(v4_4)) {
                v31 = v3_1.getString(v4_4);
            } else {
                v31 = 0;
            }
            v4_1 = new com.yunke.repository.db.table.CrashLogUploadModel(v17, v18, v20, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31);
        }
        v3_1.close();
        v2_1.release();
        return v4_1;
    }

    public long insertIfAbsent(com.yunke.repository.db.table.CrashLogUploadModel p3)
    {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            androidx.room.RoomDatabase v0_4 = this.__insertionAdapterOfCrashLogUploadModel.insertAndReturnId(p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v0_4;
        } catch (Throwable v3_1) {
            this.__db.endTransaction();
            throw v3_1;
        }
    }

    public int markStartUpload(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfMarkStartUpload.acquire();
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
            this.__preparedStmtOfMarkStartUpload.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfMarkStartUpload.release(v0_2);
            throw v3_2;
        }
    }

    public int markUploadFailure(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfMarkUploadFailure.acquire();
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
            this.__preparedStmtOfMarkUploadFailure.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfMarkUploadFailure.release(v0_2);
            throw v3_2;
        }
    }

    public int markUploadSuccessIfExists(String p5, int p6)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfMarkUploadSuccessIfExists.acquire();
        v0_2.bindLong(1, ((long) p6));
        if (p5 != null) {
            v0_2.bindString(2, p5);
        } else {
            v0_2.bindNull(2);
        }
        this.__db.beginTransaction();
        try {
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfMarkUploadSuccessIfExists.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfMarkUploadSuccessIfExists.release(v0_2);
            throw v5_3;
        }
    }

    public int tryMarkStartUpload(String p3)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfTryMarkStartUpload.acquire();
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
            this.__preparedStmtOfTryMarkStartUpload.release(v0_2);
            return v3_1;
        } catch (Throwable v3_2) {
            this.__db.endTransaction();
            this.__preparedStmtOfTryMarkStartUpload.release(v0_2);
            throw v3_2;
        }
    }

    public int updateAppInfo(String p5, Integer p6, String p7, String p8)
    {
        this.__db.assertNotSuspendingTransaction();
        androidx.sqlite.db.SupportSQLiteStatement v0_2 = this.__preparedStmtOfUpdateAppInfo.acquire();
        if (p6 != null) {
            v0_2.bindLong(1, ((long) p6.intValue()));
        } else {
            v0_2.bindNull(1);
        }
        if (p7 != null) {
            v0_2.bindString(2, p7);
        } else {
            v0_2.bindNull(2);
        }
        if (p8 != null) {
            v0_2.bindString(3, p8);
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
            Throwable v5_2 = v0_2.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAppInfo.release(v0_2);
            return v5_2;
        } catch (Throwable v5_3) {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateAppInfo.release(v0_2);
            throw v5_3;
        }
    }

    public int upsertByDayKey(String p2, int p3)
    {
        this.__db.beginTransaction();
        try {
            Throwable v2_1 = com.yunke.repository.db.dao.CrashLogUploadDao$DefaultImpls.upsertByDayKey(this, p2, p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_1;
        } catch (Throwable v2_2) {
            this.__db.endTransaction();
            throw v2_2;
        }
    }

    public int upsertByDayKeyPrecise(String p2, int p3)
    {
        this.__db.beginTransaction();
        try {
            Throwable v2_1 = com.yunke.repository.db.dao.CrashLogUploadDao$DefaultImpls.upsertByDayKeyPrecise(this, p2, p3);
            this.__db.setTransactionSuccessful();
            this.__db.endTransaction();
            return v2_1;
        } catch (Throwable v2_2) {
            this.__db.endTransaction();
            throw v2_2;
        }
    }
}
