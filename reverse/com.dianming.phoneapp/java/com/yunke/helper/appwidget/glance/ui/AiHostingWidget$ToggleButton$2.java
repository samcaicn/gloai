package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$ToggleButton$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic boolean $running;
    final synthetic com.yunke.helper.appwidget.glance.ui.AiHostingWidget $tmp0_rcvr;

    AiHostingWidget$ToggleButton$2(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p1, boolean p2, int p3)
    {
        this.$tmp0_rcvr = p1;
        this.$running = p2;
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
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$ToggleButton(this.$tmp0_rcvr, this.$running, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
