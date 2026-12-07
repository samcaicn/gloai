package com.yunke.helper.appwidget.glance.ui;
final class ComposableSingletons$QuickToolsWidgetKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.appwidget.glance.ui.ComposableSingletons$QuickToolsWidgetKt$lambda-1$1 INSTANCE;

    static ComposableSingletons$QuickToolsWidgetKt$lambda-1$1()
    {
        com.yunke.helper.appwidget.glance.ui.ComposableSingletons$QuickToolsWidgetKt$lambda-1$1.INSTANCE = new com.yunke.helper.appwidget.glance.ui.ComposableSingletons$QuickToolsWidgetKt$lambda-1$1();
        return;
    }

    ComposableSingletons$QuickToolsWidgetKt$lambda-1$1()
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1986381279, p6, -1, "com.yunke.helper.appwidget.glance.ui.ComposableSingletons$QuickToolsWidgetKt.lambda-1.<anonymous> (QuickToolsWidget.kt:77)");
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetEmptyState("您当前暂无快捷工作方式～", 0, p5, 6, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
