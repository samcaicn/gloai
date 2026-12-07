package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$provideGlance$2$bodyContent$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;

    TodayOverviewWidget$provideGlance$2$bodyContent$1$2(String p1)
    {
        this.$appName = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-937408472, p5, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.provideGlance.<anonymous>.<anonymous>.<anonymous> (TodayOverviewWidget.kt:84)");
            }
            String v5_1 = this.$appName;
            int v0_3 = new StringBuilder();
            v0_3.append("打开");
            v0_3.append(v5_1);
            v0_3.append(" 后自动同步");
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetEmptyState("暂无今日概况数据", v0_3.toString(), p4, 6, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
