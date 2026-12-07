package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$Content$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;

    AiHostingWidget$Content$1$1$1$1(androidx.glance.action.Action p1, String p2, int p3)
    {
        this.$loginAction = p1;
        this.$appName = p2;
        this.$$dirty = p3;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(465754180, p5, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiHostingWidget.kt:126)");
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.LoginPlaceholder(this.$loginAction, this.$appName, p4, (((this.$$dirty >> 3) & 112) | 8));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
