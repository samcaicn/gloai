package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$provideGlance$2$bodyContent$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;

    TodayOverviewWidget$provideGlance$2$bodyContent$1$1(androidx.glance.action.Action p1, String p2)
    {
        this.$loginAction = p1;
        this.$appName = p2;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1181442353, p5, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.provideGlance.<anonymous>.<anonymous>.<anonymous> (TodayOverviewWidget.kt:80)");
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.LoginPlaceholder(this.$loginAction, this.$appName, p4, 8);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
