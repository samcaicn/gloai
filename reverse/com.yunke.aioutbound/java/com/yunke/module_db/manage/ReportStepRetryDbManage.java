package com.yunke.module_db.manage;
public final class ReportStepRetryDbManage {
    public static final com.yunke.module_db.manage.ReportStepRetryDbManage INSTANCE;

    static ReportStepRetryDbManage()
    {
        com.yunke.module_db.manage.ReportStepRetryDbManage.INSTANCE = new com.yunke.module_db.manage.ReportStepRetryDbManage();
        return;
    }

    private ReportStepRetryDbManage()
    {
        return;
    }

    public static synthetic Integer deleteOldSuccess$default(com.yunke.module_db.manage.ReportStepRetryDbManage p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 7;
        }
        return p0.deleteOldSuccess(p1);
    }

    public static synthetic java.util.List queryPending$default(com.yunke.module_db.manage.ReportStepRetryDbManage p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 50;
        }
        return p0.queryPending(p1);
    }

    public final int deleteAll()
    {
        try {
            Object v0_2 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
        } catch (Object v0_4) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
            return 0;
        }
        if (v0_2 != null) {
            Object v0_3 = v0_2.reportStepRetryDao();
            if (v0_3 != null) {
                return v0_3.deleteAll();
            }
        }
        return 0;
    }

    public final Integer deleteOldSuccess(int p5)
    {
        try {
            long v0_1 = (System.currentTimeMillis() - (((long) (p5 * 86400)) * 1000));
            Integer v4_0 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
        } catch (Integer v4_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_2));
            return Integer.valueOf(0);
        }
        if (v4_0 != null) {
            Integer v4_1 = v4_0.reportStepRetryDao();
            if (v4_1 != null) {
                return Integer.valueOf(v4_1.deleteOldSuccess(v0_1));
            }
        }
        return 0;
    }

    public final long insert(com.yunke.module_db.bean.ReportStepRetryRecord p3)
    {
        p3.getClass();
        try {
            long v2_4 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
        } catch (long v2_0) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_0));
            return 0;
        }
        if (v2_4 != 0) {
            long v2_5 = v2_4.reportStepRetryDao();
            if (v2_5 != 0) {
                return v2_5.insert(p3);
            }
        }
        return 0;
    }

    public final java.util.List queryPending(int p2)
    {
        try {
            kotlin.Result$Companion v0_1 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
        } catch (Object v2_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            return 0;
        }
        if (v0_1 != null) {
            kotlin.Result$Companion v0_2 = v0_1.reportStepRetryDao();
            if (v0_2 != null) {
                return v0_2.queryPending(p2);
            }
        }
        return 0;
    }

    public final Integer updateStatus(long p9, int p11, int p12, String p13, long p14)
    {
        p13.getClass();
        try {
            Integer v8_8 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
        } catch (com.yunke.module_db.dao.ReportStepRetryDao v0_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
            return Integer.valueOf(0);
        }
        if (v8_8 != null) {
            com.yunke.module_db.dao.ReportStepRetryDao v0_0 = v8_8.reportStepRetryDao();
            if (v0_0 != null) {
                return Integer.valueOf(v0_0.updateStatus(p9, p11, p12, p13, p14));
            }
        }
        return 0;
    }
}
