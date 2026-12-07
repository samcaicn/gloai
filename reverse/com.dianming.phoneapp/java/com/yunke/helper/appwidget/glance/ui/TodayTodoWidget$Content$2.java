package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$Content$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic java.util.Map $detailActions;
    final synthetic int $maxRows;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot $snapshot;
    final synthetic com.yunke.helper.appwidget.glance.ui.TodayTodoWidget $tmp0_rcvr;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$Content$2(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget p1, com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p2, int p3, java.util.Map p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, int p7)
    {
        this.$tmp0_rcvr = p1;
        this.$snapshot = p2;
        this.$maxRows = p3;
        this.$detailActions = p4;
        this.$pendingAction = p5;
        this.$todoAction = p6;
        this.$$changed = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.access$Content(this.$tmp0_rcvr, this.$snapshot, this.$maxRows, this.$detailActions, this.$pendingAction, this.$todoAction, p9, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
