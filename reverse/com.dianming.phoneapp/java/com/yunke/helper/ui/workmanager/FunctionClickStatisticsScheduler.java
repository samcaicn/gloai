package com.yunke.helper.ui.workmanager;
public final class FunctionClickStatisticsScheduler {
    public static final com.yunke.helper.ui.workmanager.FunctionClickStatisticsScheduler a = None;
    private static final String b = "FunctionClickStatisticsScheduler";
    private static final String c = "FUNCTION_CLICK_STATISTICS_UPLOAD_WORK";
    private static final String d = "FUNCTION_CLICK_STATISTICS_UPLOAD_ONETIME_WORK";
    public static final int e;

    static FunctionClickStatisticsScheduler()
    {
        com.yunke.helper.ui.workmanager.FunctionClickStatisticsScheduler.a = new com.yunke.helper.ui.workmanager.FunctionClickStatisticsScheduler();
        return;
    }

    private FunctionClickStatisticsScheduler()
    {
        return;
    }

    public static final void a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            androidx.work.WorkManager.getInstance(p3).cancelUniqueWork("FUNCTION_CLICK_STATISTICS_UPLOAD_WORK");
            com.yunke.util.j.a("FunctionClickStatisticsScheduler", "功能点击统计数据定时上传已取消");
            return;
        } catch (String v3_1) {
            String v3_2 = v3_1.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("取消定时上传任务失败: ");
            v1_2.append(v3_2);
            com.yunke.util.j.c("FunctionClickStatisticsScheduler", v1_2.toString());
            return;
        }
    }

    public static final void b(android.content.Context p4, long p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        try {
            String v4_2 = androidx.work.WorkManager.getInstance(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getInstance(context)");
            String v1_4 = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).setRequiresBatteryNotLow(0).setRequiresDeviceIdle(0).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "Builder()\n              …\n                .build()");
            String v1_9 = ((androidx.work.OneTimeWorkRequest$Builder) ((androidx.work.OneTimeWorkRequest$Builder) new androidx.work.OneTimeWorkRequest$Builder(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker).setConstraints(v1_4)).setInitialDelay(p5, java.util.concurrent.TimeUnit.SECONDS)).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "OneTimeWorkRequestBuilde…\n                .build()");
            v4_2.enqueueUniqueWork("FUNCTION_CLICK_STATISTICS_UPLOAD_ONETIME_WORK", androidx.work.ExistingWorkPolicy.REPLACE, ((androidx.work.OneTimeWorkRequest) v1_9));
            String v4_3 = new StringBuilder();
            v4_3.append("已安排立即上传任务，延迟 ");
            v4_3.append(p5);
            v4_3.append("秒执行");
            com.yunke.util.j.a("FunctionClickStatisticsScheduler", v4_3.toString());
            return;
        } catch (String v4_5) {
            String v4_6 = v4_5.getMessage();
            StringBuilder v5_3 = new StringBuilder();
            v5_3.append("安排立即上传任务失败: ");
            v5_3.append(v4_6);
            com.yunke.util.j.c("FunctionClickStatisticsScheduler", v5_3.toString());
            return;
        }
    }

    public static synthetic void c(android.content.Context p0, long p1, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 30;
        }
        com.yunke.helper.ui.workmanager.FunctionClickStatisticsScheduler.b(p0, p1);
        return;
    }

    public static final void d(android.content.Context p6, long p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        try {
            String v6_5 = androidx.work.WorkManager.getInstance(p6);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "getInstance(context)");
            v6_5.cancelUniqueWork("FUNCTION_CLICK_STATISTICS_UPLOAD_WORK");
            androidx.work.PeriodicWorkRequest v2_5 = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).setRequiresBatteryNotLow(0).setRequiresDeviceIdle(0).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "Builder()\n              …\n                .build()");
            androidx.work.PeriodicWorkRequest v2_8 = ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.helper.ui.workmanager.FunctionClickStatisticsUploadWorker, p7, java.util.concurrent.TimeUnit.MINUTES).setConstraints(v2_5)).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "PeriodicWorkRequestBuild…\n                .build()");
            v6_5.enqueueUniquePeriodicWork("FUNCTION_CLICK_STATISTICS_UPLOAD_WORK", androidx.work.ExistingPeriodicWorkPolicy.REPLACE, ((androidx.work.PeriodicWorkRequest) v2_8));
            String v6_2 = new StringBuilder();
            v6_2.append("功能点击统计数据定时上传已启动，间隔: ");
            v6_2.append(p7);
            v6_2.append("分钟");
            com.yunke.util.j.a("FunctionClickStatisticsScheduler", v6_2.toString());
            return;
        } catch (String v6_4) {
            String v6_6 = v6_4.getMessage();
            StringBuilder v7_3 = new StringBuilder();
            v7_3.append("启动定时上传任务失败: ");
            v7_3.append(v6_6);
            com.yunke.util.j.c("FunctionClickStatisticsScheduler", v7_3.toString());
            return;
        }
    }

    public static synthetic void e(android.content.Context p0, long p1, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 15;
        }
        com.yunke.helper.ui.workmanager.FunctionClickStatisticsScheduler.d(p0, p1);
        return;
    }
}
