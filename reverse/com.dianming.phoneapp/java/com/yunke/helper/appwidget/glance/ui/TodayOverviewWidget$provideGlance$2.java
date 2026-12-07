package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$provideGlance$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;
    final synthetic android.content.Context $context;
    final synthetic androidx.glance.action.Action $homeAction;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic androidx.glance.action.Action $reachAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $todoAction;
    final synthetic androidx.glance.action.Action $wakeupAction;

    TodayOverviewWidget$provideGlance$2(android.content.Context p1, boolean p2, androidx.glance.action.Action p3, com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, androidx.glance.action.Action p7, androidx.glance.action.Action p8, String p9)
    {
        this.$context = p1;
        this.$notLoggedIn = p2;
        this.$homeAction = p3;
        this.$snapshot = p4;
        this.$todoAction = p5;
        this.$wakeupAction = p6;
        this.$reachAction = p7;
        this.$loginAction = p8;
        this.$appName = p9;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p21, int p22)
    {
        if (((p22 & 11) == 2) && (p21.getSkipping())) {
            p21.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1898373472, p22, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.provideGlance.<anonymous> (TodayOverviewWidget.kt:70)");
            }
            int v4_2;
            boolean v7 = com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.isShortGridPhone(this.$context);
            boolean v1_3 = new StringBuilder();
            v1_3.append("overview shortGrid=");
            v1_3.append(v7);
            v1_3.append(" mark=20261112-r15-ai-hosting");
            com.yunke.util.j.a("widgetBuild", v1_3.toString());
            boolean v1_7 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p21, -320385919, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$2$bodyContent$1(this.$notLoggedIn, this.$snapshot, this.$todoAction, this.$wakeupAction, this.$reachAction, this.$loginAction, this.$appName));
            if (!v7) {
                v4_2 = 2131230906;
            } else {
                v4_2 = 2131230907;
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetShell-jQtd5us("今日概况", 0, (this.$notLoggedIn ^ 1), 0, Integer.valueOf(v4_2), 0, v7, 0, this.$homeAction, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p21, -553618696, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$2$1(v7, v1_7)), p21, 939524102, 170);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
