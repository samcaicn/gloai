package com.yunke.helper.ui.automaticHosting;
public final class OneTimeWorkerKt {

    public static final void scheduleOneTimeWork(long p5)
    {
        StringBuilder v0_1 = androidx.work.WorkManager.getInstance(com.yunke.helper.UiApp.mContext);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getInstance(UiApp.mContext)");
        String v5_1 = ((p5 + ((long) 3000)) - java.util.Calendar.getInstance().getTimeInMillis());
        String v1_2 = new StringBuilder();
        v1_2.append("delayInMillis----");
        v1_2.append(v5_1);
        com.yunke.util.j.a("OneTimeWorker----", v1_2.toString());
        String v1_11 = ((androidx.work.OneTimeWorkRequest$Builder) ((androidx.work.OneTimeWorkRequest$Builder) new androidx.work.OneTimeWorkRequest$Builder(com.yunke.helper.ui.automaticHosting.OneTimeWorker).setInitialDelay(v5_1, java.util.concurrent.TimeUnit.MILLISECONDS)).addTag("OneTimeWork")).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "Builder(OneTimeWorker::c…rk\")\n            .build()");
        v0_1.enqueueUniqueWork("OneTimeWork_Unique", androidx.work.ExistingWorkPolicy.REPLACE, ((androidx.work.OneTimeWorkRequest) v1_11));
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("已设置新任务，延迟时间: ");
        v0_3.append(v5_1);
        v0_3.append("ms");
        com.yunke.util.j.a("OneTimeWorker----", v0_3.toString());
        return;
    }
}
