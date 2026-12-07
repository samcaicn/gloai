package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$Content$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic androidx.glance.action.Action $reachAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $todoAction;
    final synthetic androidx.glance.action.Action $wakeupAction;

    TodayOverviewWidget$Content$1(com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p1, androidx.glance.action.Action p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4)
    {
        this.$snapshot = p1;
        this.$todoAction = p2;
        this.$wakeupAction = p3;
        this.$reachAction = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-805530528, p13, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.Content.<anonymous> (TodayOverviewWidget.kt:125)");
        }
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget v3 = com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.INSTANCE;
        androidx.glance.GlanceModifier$Companion v13_2 = androidx.glance.GlanceModifier.Companion;
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.access$MetricCell(v3, this.$snapshot.getPendingCount(), "待完成", androidx.glance.action.ActionKt.clickable(p11.defaultWeight(v13_2), this.$todoAction), p12, 3120);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v13_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), p12, 0, 0);
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.access$MetricCell(v3, this.$snapshot.getWakeupCount(), "待唤醒", androidx.glance.action.ActionKt.clickable(p11.defaultWeight(v13_2), this.$wakeupAction), p12, 3120);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v13_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), p12, 0, 0);
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.access$MetricCell(v3, this.$snapshot.getReachCount(), "待触达", androidx.glance.action.ActionKt.clickable(p11.defaultWeight(v13_2), this.$reachAction), p12, 3120);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
