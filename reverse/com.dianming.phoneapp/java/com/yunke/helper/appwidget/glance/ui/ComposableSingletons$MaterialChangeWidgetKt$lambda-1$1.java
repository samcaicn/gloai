package com.yunke.helper.appwidget.glance.ui;
final class ComposableSingletons$MaterialChangeWidgetKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.appwidget.glance.ui.ComposableSingletons$MaterialChangeWidgetKt$lambda-1$1 INSTANCE;

    static ComposableSingletons$MaterialChangeWidgetKt$lambda-1$1()
    {
        com.yunke.helper.appwidget.glance.ui.ComposableSingletons$MaterialChangeWidgetKt$lambda-1$1.INSTANCE = new com.yunke.helper.appwidget.glance.ui.ComposableSingletons$MaterialChangeWidgetKt$lambda-1$1();
        return;
    }

    ComposableSingletons$MaterialChangeWidgetKt$lambda-1$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p5, int p6)
    {
        if (((p6 & 11) == 2) && (p5.getSkipping())) {
            p5.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(2057659296, p6, -1, "com.yunke.helper.appwidget.glance.ui.ComposableSingletons$MaterialChangeWidgetKt.lambda-1.<anonymous> (MaterialChangeWidget.kt:121)");
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetEmptyState("暂无素材", 0, p5, 6, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
