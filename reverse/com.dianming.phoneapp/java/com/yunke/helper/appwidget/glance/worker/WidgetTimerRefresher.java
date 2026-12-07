package com.yunke.helper.appwidget.glance.worker;
public final class WidgetTimerRefresher {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher INSTANCE = None;
    private static final long INTERVAL_MS = 180000;
    private static final String TAG = "GlanceWidgetTimer";
    private static final kotlinx.coroutines.CoroutineScope scope;
    private static volatile boolean started;

    static WidgetTimerRefresher()
    {
        com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.INSTANCE = new com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher();
        com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.scope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getDefault()));
        com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.$stable = 8;
        return;
    }

    private WidgetTimerRefresher()
    {
        return;
    }

    public static final synthetic boolean access$hasAnyBoundWidget(com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher p0, android.content.Context p1)
    {
        return p0.hasAnyBoundWidget(p1);
    }

    private final boolean hasAnyBoundWidget(android.content.Context p7)
    {
        android.appwidget.AppWidgetManager v0 = android.appwidget.AppWidgetManager.getInstance(p7);
        if (v0 != null) {
            java.util.Iterator v2_0 = kotlin.collections.CollectionsKt.listOf(new Class[] {com.yunke.helper.appwidget.glance.provider.TodayOverviewWidgetReceiver, com.yunke.helper.appwidget.glance.provider.MaterialChangeWidgetReceiver, com.yunke.helper.appwidget.glance.provider.TodayTodoWidgetReceiver, com.yunke.helper.appwidget.glance.provider.QuickToolsWidgetReceiver}));
            if ((v2_0 == null) || (!v2_0.isEmpty())) {
                java.util.Iterator v2_1 = v2_0.iterator();
                while (v2_1.hasNext()) {
                    int v3_6;
                    int v3_4 = v0.getAppWidgetIds(new android.content.ComponentName(p7, ((Class) v2_1.next())));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "manager.getAppWidgetIds(…mponentName(context, it))");
                    if (v3_4.length != 0) {
                        v3_6 = 0;
                    } else {
                        v3_6 = 1;
                    }
                    if (v3_6 == 0) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final void ensureStarted(android.content.Context p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        if (!com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.started) {
            try {
                if (!com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.started) {
                    com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.started = 1;
                    kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.scope, 0, 0, new com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher$ensureStarted$1$1(p7.getApplicationContext(), 0), 3, 0);
                    com.yunke.util.j.a("GlanceWidgetTimer", "timer started, interval=180000ms");
                    return;
                } else {
                    return;
                }
            } catch (String v0_4) {
                throw v0_4;
            }
        } else {
            return;
        }
    }
}
