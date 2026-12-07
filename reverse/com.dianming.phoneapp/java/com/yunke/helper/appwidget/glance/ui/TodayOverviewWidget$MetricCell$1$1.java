package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$MetricCell$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic String $label;
    final synthetic long $number;

    TodayOverviewWidget$MetricCell$1$1(long p1, String p3, int p4)
    {
        this.$number = p1;
        this.$label = p3;
        this.$$dirty = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p22, androidx.compose.runtime.Composer p23, int p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-720768994, p24, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.MetricCell.<anonymous>.<anonymous> (TodayOverviewWidget.kt:165)");
        }
        boolean v1_2 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
        androidx.glance.text.TextKt.Text(String.valueOf(this.$number), 0, new androidx.glance.text.TextStyle(v1_2.getNumberBlue().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(24)), androidx.glance.text.FontWeight.box-impl(androidx.glance.text.FontWeight.Companion.getBold-WjrlUT0()), 0, 0, 0, 0, 120, 0), 1, p23, 3072, 2);
        androidx.glance.text.TextKt.Text(this.$label, 0, new androidx.glance.text.TextStyle(v1_2.getMutedText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(11)), 0, 0, 0, 0, 0, 124, 0), 1, p23, (((this.$$dirty >> 3) & 14) | 3072), 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
