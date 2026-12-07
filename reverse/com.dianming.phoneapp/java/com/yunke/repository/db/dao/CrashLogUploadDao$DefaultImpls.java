package com.yunke.repository.db.dao;
public final class CrashLogUploadDao$DefaultImpls {

    public static int upsertByDayKey(com.yunke.repository.db.dao.CrashLogUploadDao p20, String p21, int p22)
    {
        int v7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "dayKey");
        long v3_1 = System.currentTimeMillis();
        if ((p22 & 1) == 0) {
            v7 = 0;
        } else {
            v7 = 1;
        }
        int v8;
        if ((p22 & 2) == 0) {
            v8 = 0;
        } else {
            v8 = 1;
        }
        if (p20.insertIfAbsent(new com.yunke.repository.db.table.CrashLogUploadModel(p21, v3_1, v3_1, v7, v8, 1, 0, 0, 0, 0, 0, 0, 0, 8128, 0)) != -1) {
            return 1;
        } else {
            return p20.accumulateErrorPrecise(p21, p22);
        }
    }

    public static int upsertByDayKeyPrecise(com.yunke.repository.db.dao.CrashLogUploadDao p20, String p21, int p22)
    {
        int v7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "dayKey");
        long v3_1 = System.currentTimeMillis();
        if ((p22 & 1) == 0) {
            v7 = 0;
        } else {
            v7 = 1;
        }
        int v8;
        if ((p22 & 2) == 0) {
            v8 = 0;
        } else {
            v8 = 1;
        }
        if (p20.insertIfAbsent(new com.yunke.repository.db.table.CrashLogUploadModel(p21, v3_1, v3_1, v7, v8, 1, 0, 0, 0, 0, 0, 0, 0, 8128, 0)) != -1) {
            return 1;
        } else {
            return p20.accumulateErrorPrecise(p21, p22);
        }
    }
}
