package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$ToolCell$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.action.Action $action;
    final synthetic androidx.glance.GlanceModifier $modifier;
    final synthetic com.yunke.helper.appwidget.glance.ui.QuickToolsWidget $tmp0_rcvr;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetQuickTool $tool;

    QuickToolsWidget$ToolCell$3(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget p1, com.yunke.helper.appwidget.glance.data.WidgetQuickTool p2, androidx.glance.action.Action p3, androidx.glance.GlanceModifier p4, int p5)
    {
        this.$tmp0_rcvr = p1;
        this.$tool = p2;
        this.$action = p3;
        this.$modifier = p4;
        this.$$changed = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.access$ToolCell(this.$tmp0_rcvr, this.$tool, this.$action, this.$modifier, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
