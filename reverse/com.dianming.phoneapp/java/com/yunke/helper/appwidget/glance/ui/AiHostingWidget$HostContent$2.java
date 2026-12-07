package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$HostContent$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic boolean $running;
    final synthetic androidx.glance.action.Action $settingsAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot $snapshot;
    final synthetic com.yunke.helper.appwidget.glance.ui.AiHostingWidget $tmp0_rcvr;

    AiHostingWidget$HostContent$2(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p1, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p2, boolean p3, androidx.glance.action.Action p4, int p5)
    {
        this.$tmp0_rcvr = p1;
        this.$snapshot = p2;
        this.$running = p3;
        this.$settingsAction = p4;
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
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$HostContent(this.$tmp0_rcvr, this.$snapshot, this.$running, this.$settingsAction, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
