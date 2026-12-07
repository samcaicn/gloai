package com.yunke.helper.appwidget.glance.ui;
final class TodayOverviewWidget$provideGlance$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function2 $bodyContent;
    final synthetic boolean $tall;

    TodayOverviewWidget$provideGlance$2$1(boolean p1, kotlin.jvm.functions.Function2 p2)
    {
        this.$tall = p1;
        this.$bodyContent = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p7, androidx.compose.runtime.Composer p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "$this$WidgetShell");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-553618696, p9, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.provideGlance.<anonymous>.<anonymous> (TodayOverviewWidget.kt:101)");
        }
        if (!this.$tall) {
            p8.startReplaceableGroup(-1145521352);
            this.$bodyContent.invoke(p8, Integer.valueOf(6));
            p8.endReplaceableGroup();
        } else {
            p8.startReplaceableGroup(-1145521614);
            androidx.glance.layout.BoxKt.Box(p7.defaultWeight(androidx.glance.GlanceModifier.Companion), androidx.glance.layout.Alignment.Companion.getCenter(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p8, -1717595919, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$2$1$1(this.$bodyContent)), p8, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
            p8.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
