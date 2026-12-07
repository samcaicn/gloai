package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$Content$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.layout.ColumnScope $this_Content;
    final synthetic com.yunke.helper.appwidget.glance.ui.QuickToolsWidget $tmp0_rcvr;
    final synthetic java.util.List $tools;

    QuickToolsWidget$Content$2(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget p1, androidx.glance.layout.ColumnScope p2, java.util.List p3, int p4)
    {
        this.$tmp0_rcvr = p1;
        this.$this_Content = p2;
        this.$tools = p3;
        this.$$changed = p4;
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
        com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.access$Content(this.$tmp0_rcvr, this.$this_Content, this.$tools, p4, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
