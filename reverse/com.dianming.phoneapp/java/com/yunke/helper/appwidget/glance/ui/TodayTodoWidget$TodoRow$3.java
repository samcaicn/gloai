package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$TodoRow$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.action.Action $detailAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoItem $item;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.ui.TodayTodoWidget $tmp0_rcvr;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$TodoRow$3(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget p1, com.yunke.helper.appwidget.glance.data.WidgetTodoItem p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, androidx.glance.action.Action p5, int p6)
    {
        this.$tmp0_rcvr = p1;
        this.$item = p2;
        this.$detailAction = p3;
        this.$pendingAction = p4;
        this.$todoAction = p5;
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
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.access$TodoRow(this.$tmp0_rcvr, this.$item, this.$detailAction, this.$pendingAction, this.$todoAction, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
