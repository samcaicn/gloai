package com.yunke.helper.appwidget.glance.worker;
public final class WidgetRefreshScheduler {
    public static final int $stable = 0;
    private static final long HOME_ENTER_THROTTLE_MS = 60000;
    public static final com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler INSTANCE = None;
    public static final String KEY_HOME_ENTER_REFRESH_AT = "KEY_GLANCE_WIDGET_HOME_ENTER_REFRESH_AT";
    private static final String TAG = "GlanceWidgetScheduler";

    static WidgetRefreshScheduler()
    {
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE = new com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler();
        return;
    }

    private WidgetRefreshScheduler()
    {
        return;
    }

    public final void enqueueImmediate(android.content.Context p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        androidx.work.OneTimeWorkRequest v0_2 = ((androidx.work.OneTimeWorkRequest$Builder) new androidx.work.OneTimeWorkRequest$Builder(com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker).setConstraints(com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker.Companion.getNETWORK_CONSTRAINT())).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "OneTimeWorkRequestBuilde…\n                .build()");
        androidx.work.WorkManager.getInstance(p4).enqueueUniqueWork("glance_widget_onetime_refresh", androidx.work.ExistingWorkPolicy.REPLACE, ((androidx.work.OneTimeWorkRequest) v0_2));
        return;
    }

    public final void enqueueImmediateThrottled(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
            String v0_6 = System.currentTimeMillis();
            long v2_1 = (v0_6 - com.yunke.common.utils.b0.f("KEY_GLANCE_WIDGET_HOME_ENTER_REFRESH_AT", 0));
            if (v2_1 >= 60000) {
                com.yunke.common.utils.b0.r("KEY_GLANCE_WIDGET_HOME_ENTER_REFRESH_AT", v0_6);
                this.enqueueImmediate(p8);
                return;
            } else {
                String v8_2 = new StringBuilder();
                v8_2.append("home enter refresh throttled: ");
                v8_2.append(v2_1);
                v8_2.append("ms since last");
                com.yunke.util.j.a("GlanceWidgetScheduler", v8_2.toString());
                return;
            }
        } else {
            return;
        }
    }

    public final void ensurePeriodicRefresh(android.content.Context p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "context");
        androidx.work.PeriodicWorkRequest v0_3 = ((androidx.work.PeriodicWorkRequest$Builder) new androidx.work.PeriodicWorkRequest$Builder(com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker, 15, java.util.concurrent.TimeUnit.MINUTES).setConstraints(com.yunke.helper.appwidget.glance.worker.WidgetRefreshWorker.Companion.getNETWORK_CONSTRAINT())).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "PeriodicWorkRequestBuild…\n                .build()");
        androidx.work.WorkManager.getInstance(p6).enqueueUniquePeriodicWork("glance_widget_periodic_refresh", androidx.work.ExistingPeriodicWorkPolicy.KEEP, ((androidx.work.PeriodicWorkRequest) v0_3));
        return;
    }
}
