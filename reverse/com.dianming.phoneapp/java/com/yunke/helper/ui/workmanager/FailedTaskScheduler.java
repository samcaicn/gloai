package com.yunke.helper.ui.workmanager;
public final class FailedTaskScheduler {
    public static final com.yunke.helper.ui.workmanager.FailedTaskScheduler a = None;
    private static final String b = "FailedTaskScheduler";
    private static final String c = "FAILED_TASK_PERIODIC_WORK";
    public static final int d;

    static FailedTaskScheduler()
    {
        com.yunke.helper.ui.workmanager.FailedTaskScheduler.a = new com.yunke.helper.ui.workmanager.FailedTaskScheduler();
        return;
    }

    private FailedTaskScheduler()
    {
        return;
    }

    public static final void a(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            androidx.work.WorkManager.getInstance(p3).cancelUniqueWork("FAILED_TASK_PERIODIC_WORK");
            com.yunke.util.j.a("FailedTaskScheduler", "失败任务定时处理已取消");
            return;
        } catch (String v3_1) {
            String v3_2 = v3_1.getMessage();
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("取消定时任务失败: ");
            v1_2.append(v3_2);
            com.yunke.util.j.c("FailedTaskScheduler", v1_2.toString());
            return;
        }
    }

    public static final boolean b(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        int v3_7 = androidx.work.WorkManager.getInstance(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "getInstance(context)");
        int v3_2 = ((java.util.List) v3_7.getWorkInfosForUniqueWork("FAILED_TASK_PERIODIC_WORK").get());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "workInfos");
        if ((v3_2 == 0) || (!v3_2.isEmpty())) {
            int v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                if (!((androidx.work.WorkInfo) v3_3.next()).getState().isFinished()) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public static final void c(android.content.Context p7, long p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        try {
            String v7_3 = androidx.work.WorkManager.getInstance(p7);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "getInstance(context)");
            v7_3.cancelUniqueWork("FAILED_TASK_PERIODIC_WORK");
            androidx.work.PeriodicWorkRequest v2_5 = new androidx.work.Constraints$Builder().setRequiredNetworkType(androidx.work.NetworkType.CONNECTED).setRequiresBatteryNotLow(0).setRequiresDeviceIdle(0).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "Builder()\n              …\n                .build()");
            androidx.work.PeriodicWorkRequest v2_10 = ((androidx.work.PeriodicWorkRequest$Builder) ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.helper.ui.workmanager.FailedTaskWorkManager, p8, java.util.concurrent.TimeUnit.MINUTES).setConstraints(v2_5)).setBackoffCriteria(androidx.work.BackoffPolicy.LINEAR, 10000, java.util.concurrent.TimeUnit.MILLISECONDS)).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "PeriodicWorkRequestBuild…\n                .build()");
            v7_3.enqueueUniquePeriodicWork("FAILED_TASK_PERIODIC_WORK", androidx.work.ExistingPeriodicWorkPolicy.REPLACE, ((androidx.work.PeriodicWorkRequest) v2_10));
            String v7_2 = new StringBuilder();
            v7_2.append("失败任务定时处理已启动，间隔: ");
            v7_2.append(p8);
            v7_2.append("分钟");
            com.yunke.util.j.a("FailedTaskScheduler", v7_2.toString());
            return;
        } catch (String v7_5) {
            String v7_6 = v7_5.getMessage();
            StringBuilder v8_3 = new StringBuilder();
            v8_3.append("启动定时任务失败: ");
            v8_3.append(v7_6);
            com.yunke.util.j.c("FailedTaskScheduler", v8_3.toString());
            return;
        }
    }

    public static synthetic void d(android.content.Context p0, long p1, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p1 = 30;
        }
        com.yunke.helper.ui.workmanager.FailedTaskScheduler.c(p0, p1);
        return;
    }

    public static final void e(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        try {
            String v3_5 = androidx.work.WorkManager.getInstance(p3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "getInstance(context)");
            StringBuilder v1_1 = new androidx.work.OneTimeWorkRequest$Builder(com.yunke.helper.ui.workmanager.FailedTaskWorkManager).build();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "OneTimeWorkRequestBuilde…\n                .build()");
            v3_5.enqueue(((androidx.work.OneTimeWorkRequest) v1_1));
            com.yunke.util.j.a("FailedTaskScheduler", "已触发立即执行失败任务处理");
            return;
        } catch (String v3_2) {
            String v3_3 = v3_2.getMessage();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("触发立即执行失败: ");
            v1_4.append(v3_3);
            com.yunke.util.j.c("FailedTaskScheduler", v1_4.toString());
            return;
        }
    }
}
