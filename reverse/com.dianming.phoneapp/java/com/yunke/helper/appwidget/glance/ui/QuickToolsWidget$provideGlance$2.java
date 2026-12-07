package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$provideGlance$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $homeAction;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic java.util.List $toolActions;

    QuickToolsWidget$provideGlance$2(boolean p1, androidx.glance.action.Action p2, java.util.List p3, androidx.glance.action.Action p4, String p5)
    {
        this.$notLoggedIn = p1;
        this.$homeAction = p2;
        this.$toolActions = p3;
        this.$loginAction = p4;
        this.$appName = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p17, int p18)
    {
        if (((p18 & 11) == 2) && (p17.getSkipping())) {
            p17.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1719576560, p18, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.provideGlance.<anonymous> (QuickToolsWidget.kt:54)");
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetShell-jQtd5us("快捷工作", 0, (this.$notLoggedIn ^ 1), 0, Integer.valueOf(2131230907), androidx.compose.ui.unit.Dp.constructor-impl(((float) 32)), 1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), this.$homeAction, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p17, -1653289368, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$2$1(this.$notLoggedIn, this.$toolActions, this.$loginAction, this.$appName)), p17, 953876486, 10);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
