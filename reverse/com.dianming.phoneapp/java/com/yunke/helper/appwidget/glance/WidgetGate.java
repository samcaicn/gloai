package com.yunke.helper.appwidget.glance;
public final class WidgetGate {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.WidgetGate INSTANCE = None;
    public static final String KEY_GLANCE_WIDGET_SWITCH = "KEY_GLANCE_WIDGET_SWITCH";
    private static final String TAG = "GlanceWidgetGate";
    private static final String XGZS_PACKAGE = "com.dianming.phoneapp";

    static WidgetGate()
    {
        com.yunke.helper.appwidget.glance.WidgetGate.INSTANCE = new com.yunke.helper.appwidget.glance.WidgetGate();
        return;
    }

    private WidgetGate()
    {
        return;
    }

    public final boolean isSalesChampionChannel()
    {
        return kotlin.jvm.internal.Intrinsics.areEqual("com.dianming.phoneapp", com.blankj.utilcode.util.h.n());
    }

    public final boolean isWidgetEnabled()
    {
        if (this.isSalesChampionChannel()) {
            return com.yunke.common.utils.b0.b("KEY_GLANCE_WIDGET_SWITCH", 1);
        } else {
            return 0;
        }
    }

    public final Object refreshSwitchCache(android.content.Context p3, kotlin.coroutines.Continuation p4)
    {
        if (this.isSalesChampionChannel()) {
            kotlin.Unit v3_4 = kotlinx.coroutines.BuildersKt.withContext(kotlinx.coroutines.Dispatchers.getIO(), new com.yunke.helper.appwidget.glance.WidgetGate$refreshSwitchCache$2(0), p4);
            if (v3_4 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v3_4;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }
}
