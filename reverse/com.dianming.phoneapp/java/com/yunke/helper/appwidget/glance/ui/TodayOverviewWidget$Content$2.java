package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$Content$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.action.Action $reachAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot $snapshot;
    final synthetic com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget $tmp0_rcvr;
    final synthetic androidx.glance.action.Action $todoAction;
    final synthetic androidx.glance.action.Action $wakeupAction;

    TodayOverviewWidget$Content$2(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget p1, com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, androidx.glance.action.Action p5, int p6)
    {
        this.$tmp0_rcvr = p1;
        this.$snapshot = p2;
        this.$todoAction = p3;
        this.$wakeupAction = p4;
        this.$reachAction = p5;
        this.$$changed = p6;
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
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.access$Content(this.$tmp0_rcvr, this.$snapshot, this.$todoAction, this.$wakeupAction, this.$reachAction, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
