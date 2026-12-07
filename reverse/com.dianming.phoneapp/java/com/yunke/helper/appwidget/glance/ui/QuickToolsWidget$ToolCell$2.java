package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$ToolCell$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetQuickTool $tool;

    QuickToolsWidget$ToolCell$2(com.yunke.helper.appwidget.glance.data.WidgetQuickTool p1)
    {
        this.$tool = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(249270816, p9, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.ToolCell.<anonymous> (QuickToolsWidget.kt:134)");
            }
            androidx.glance.layout.ColumnKt.Column-K4GKKTE(0, 0, androidx.glance.layout.Alignment.Companion.getCenterHorizontally-PGIyAqw(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p8, -1983496554, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$ToolCell$2$1(this.$tool)), p8, 3072, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
