package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$MetricCell$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic String $label;
    final synthetic androidx.glance.GlanceModifier $modifier;
    final synthetic long $number;
    final synthetic com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget $tmp0_rcvr;

    TodayOverviewWidget$MetricCell$2(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget p1, long p2, String p4, androidx.glance.GlanceModifier p5, int p6)
    {
        this.$tmp0_rcvr = p1;
        this.$number = p2;
        this.$label = p4;
        this.$modifier = p5;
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
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.access$MetricCell(this.$tmp0_rcvr, this.$number, this.$label, this.$modifier, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
