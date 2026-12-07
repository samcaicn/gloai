package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$TypeIcon$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic boolean $pending;
    final synthetic com.yunke.helper.appwidget.glance.ui.TodayTodoWidget $tmp0_rcvr;

    TodayTodoWidget$TypeIcon$2(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget p1, boolean p2, int p3)
    {
        this.$tmp0_rcvr = p1;
        this.$pending = p2;
        this.$$changed = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.access$TypeIcon(this.$tmp0_rcvr, this.$pending, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
