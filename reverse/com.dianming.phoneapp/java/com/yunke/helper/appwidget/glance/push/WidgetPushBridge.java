package com.yunke.helper.appwidget.glance.push;
public final class WidgetPushBridge {
    public static final int $stable = 0;
    private static final long DEBOUNCE_MS = 10000;
    private static final long HARD_LIMIT_MS = 30000;
    public static final com.yunke.helper.appwidget.glance.push.WidgetPushBridge INSTANCE = None;
    private static final String TAG = "GlanceWidgetPushBridge";
    private static final java.util.concurrent.atomic.AtomicLong firstPushAt;
    private static volatile kotlinx.coroutines.Job pendingJob;
    private static final kotlinx.coroutines.CoroutineScope scope;

    static WidgetPushBridge()
    {
        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.INSTANCE = new com.yunke.helper.appwidget.glance.push.WidgetPushBridge();
        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.scope = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getDefault()));
        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.firstPushAt = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.helper.appwidget.glance.push.WidgetPushBridge.$stable = 8;
        return;
    }

    private WidgetPushBridge()
    {
        return;
    }

    public static final synthetic java.util.concurrent.atomic.AtomicLong access$getFirstPushAt$p()
    {
        return com.yunke.helper.appwidget.glance.push.WidgetPushBridge.firstPushAt;
    }

    private final void scheduleDebouncedRefresh()
    {
        if (com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE.isWidgetEnabled()) {
            kotlinx.coroutines.Job v0_2 = com.yunke.helper.UiApp.mContext;
            if (v0_2 != null) {
                String v1_3 = System.currentTimeMillis();
                long v3_5 = com.yunke.helper.appwidget.glance.push.WidgetPushBridge.firstPushAt;
                if (v3_5.get() == 0) {
                    v3_5.set(v1_3);
                }
                kotlinx.coroutines.Job v4_2 = com.yunke.helper.appwidget.glance.push.WidgetPushBridge.pendingJob;
                if (v4_2 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v4_2, 0, 1, 0);
                }
                String v1_0 = (v1_3 - v3_5.get());
                long v3_4 = Math.min(10000, kotlin.ranges.RangesKt.coerceAtLeast((30000 - v1_0), 0));
                kotlinx.coroutines.CoroutineScope v6_3 = new StringBuilder();
                v6_3.append("push debounce delay=");
                v6_3.append(v3_4);
                v6_3.append("ms elapsed=");
                v6_3.append(v1_0);
                v6_3.append("ms");
                com.yunke.util.j.a("GlanceWidgetPushBridge", v6_3.toString());
                com.yunke.helper.appwidget.glance.push.WidgetPushBridge.pendingJob = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.appwidget.glance.push.WidgetPushBridge.scope, 0, 0, new com.yunke.helper.appwidget.glance.push.WidgetPushBridge$scheduleDebouncedRefresh$1(v3_4, v0_2, 0), 3, 0);
                return;
            }
        }
        return;
    }

    public final void onHostingChanged()
    {
        this.scheduleDebouncedRefresh();
        return;
    }

    public final void onMaterialChanged()
    {
        this.scheduleDebouncedRefresh();
        return;
    }

    public final void onTaskChanged()
    {
        this.scheduleDebouncedRefresh();
        return;
    }
}
