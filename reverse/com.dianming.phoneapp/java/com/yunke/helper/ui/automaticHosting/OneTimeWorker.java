package com.yunke.helper.ui.automaticHosting;
public final class OneTimeWorker extends androidx.work.Worker {
    public static final int a;

    static OneTimeWorker()
    {
        return;
    }

    public OneTimeWorker(android.content.Context p2, androidx.work.WorkerParameters p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "workerParams");
        super(p2, p3);
        return;
    }

    public androidx.work.ListenableWorker$Result doWork()
    {
        com.yunke.util.j.a("OneTimeWorker----", "执行第二天启动");
        String v1_2 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "mContext");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.r(v1_2);
        androidx.work.ListenableWorker$Result v0_2 = androidx.work.ListenableWorker$Result.success();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "success()");
        return v0_2;
    }
}
