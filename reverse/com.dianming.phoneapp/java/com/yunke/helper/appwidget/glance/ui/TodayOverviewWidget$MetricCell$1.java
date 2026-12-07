package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$MetricCell$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $label;
    final synthetic long $number;

    TodayOverviewWidget$MetricCell$1(long p1, String p3, int p4)
    {
        this.$number = p1;
        this.$label = p3;
        this.$$dirty = p4;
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
        if (((p9 & 11) == 2) && (p8.getSkipping())) {
            p8.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-787588908, p9, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.MetricCell.<anonymous> (TodayOverviewWidget.kt:164)");
            }
            androidx.glance.layout.ColumnKt.Column-K4GKKTE(0, 0, androidx.glance.layout.Alignment.Companion.getCenterHorizontally-PGIyAqw(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p8, -720768994, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$MetricCell$1$1(this.$number, this.$label, this.$$dirty)), p8, 3072, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
