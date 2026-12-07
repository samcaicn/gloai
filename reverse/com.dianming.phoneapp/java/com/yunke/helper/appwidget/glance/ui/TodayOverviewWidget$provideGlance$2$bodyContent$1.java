package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$provideGlance$2$bodyContent$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic androidx.glance.action.Action $reachAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $todoAction;
    final synthetic androidx.glance.action.Action $wakeupAction;

    TodayOverviewWidget$provideGlance$2$bodyContent$1(boolean p1, com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, String p7)
    {
        this.$notLoggedIn = p1;
        this.$snapshot = p2;
        this.$todoAction = p3;
        this.$wakeupAction = p4;
        this.$reachAction = p5;
        this.$loginAction = p6;
        this.$appName = p7;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-320385919, p9, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.provideGlance.<anonymous>.<anonymous> (TodayOverviewWidget.kt:78)");
            }
            if (!this.$notLoggedIn) {
                if (this.$snapshot != null) {
                    p8.startReplaceableGroup(-1145522163);
                    com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.access$Content(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.INSTANCE, this.$snapshot, this.$todoAction, this.$wakeupAction, this.$reachAction, p8, 29248);
                    p8.endReplaceableGroup();
                } else {
                    p8.startReplaceableGroup(-1145522375);
                    com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p8, -937408472, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$2$bodyContent$1$2(this.$appName)), p8, 384, 2);
                    p8.endReplaceableGroup();
                }
            } else {
                p8.startReplaceableGroup(-1145522610);
                com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p8, 1181442353, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$2$bodyContent$1$1(this.$loginAction, this.$appName)), p8, 384, 2);
                p8.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
