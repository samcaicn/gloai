package com.yunke.helper.appwidget.glance.provider;
public final class MaterialChangeWidgetReceiver extends androidx.glance.appwidget.GlanceAppWidgetReceiver {
    public static final int $stable;
    private final androidx.glance.appwidget.GlanceAppWidget glanceAppWidget;

    static MaterialChangeWidgetReceiver()
    {
        com.yunke.helper.appwidget.glance.provider.MaterialChangeWidgetReceiver.$stable = androidx.glance.appwidget.GlanceAppWidget.$stable;
        return;
    }

    public MaterialChangeWidgetReceiver()
    {
        this.glanceAppWidget = com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE;
        return;
    }

    public androidx.glance.appwidget.GlanceAppWidget getGlanceAppWidget()
    {
        return this.glanceAppWidget;
    }

    public void onEnabled(android.content.Context p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        super.onEnabled(p3);
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v0_1 = com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE;
        v0_1.ensurePeriodicRefresh(p3);
        com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.INSTANCE.ensureStarted(p3);
        v0_1.enqueueImmediate(p3);
        return;
    }

    public void onUpdate(android.content.Context p2, android.appwidget.AppWidgetManager p3, int[] p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "appWidgetManager");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "appWidgetIds");
        super.onUpdate(p2, p3, p4);
        com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler v3_1 = com.yunke.helper.appwidget.glance.worker.WidgetRefreshScheduler.INSTANCE;
        v3_1.ensurePeriodicRefresh(p2);
        com.yunke.helper.appwidget.glance.worker.WidgetTimerRefresher.INSTANCE.ensureStarted(p2);
        v3_1.enqueueImmediate(p2);
        com.yunke.helper.appwidget.glance.provider.GlanceWidgetReceiversKt.access$refreshOnPlaced(p2);
        return;
    }
}
