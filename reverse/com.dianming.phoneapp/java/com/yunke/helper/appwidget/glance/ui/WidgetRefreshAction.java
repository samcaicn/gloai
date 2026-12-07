package com.yunke.helper.appwidget.glance.ui;
public final class WidgetRefreshAction implements androidx.glance.appwidget.action.ActionCallback {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction$Companion Companion = None;
    private static final long DEBOUNCE_MS = 5000;
    private static final java.util.concurrent.atomic.AtomicLong LAST_TRIGGER_AT = None;
    private static final kotlinx.coroutines.CoroutineScope MANUAL_REFRESH_SCOPE = None;
    private static final String TAG_REFRESH = "widgetRefresh";

    static WidgetRefreshAction()
    {
        com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction.Companion = new com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction$Companion(0);
        com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction.LAST_TRIGGER_AT = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction.MANUAL_REFRESH_SCOPE = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getIO()));
        return;
    }

    public WidgetRefreshAction()
    {
        return;
    }

    public static synthetic void a(android.content.Context p0)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction.onAction$lambda$0(p0);
        return;
    }

    private static final void onAction$lambda$0(android.content.Context p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.showGlanceToast(p1, "正在刷新小组件…");
        return;
    }

    public Object onAction(android.content.Context p7, androidx.glance.GlanceId p8, androidx.glance.action.ActionParameters p9, kotlin.coroutines.Continuation p10)
    {
        long v8_0 = android.os.SystemClock.elapsedRealtime();
        int v10_2 = com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction.LAST_TRIGGER_AT;
        if ((v8_0 - v10_2.get()) >= 5000) {
            v10_2.set(v8_0);
            com.yunke.helper.appwidget.glance.provider.PlaceWindow.INSTANCE.breakIfActive();
            long v8_2 = android.os.SystemClock.elapsedRealtime();
            new android.os.Handler(android.os.Looper.getMainLooper()).post(new com.yunke.helper.appwidget.glance.ui.a(p7));
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction.MANUAL_REFRESH_SCOPE, 0, 0, new com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction$onAction$3(p7.getApplicationContext(), v8_2, 0), 3, 0);
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }
}
