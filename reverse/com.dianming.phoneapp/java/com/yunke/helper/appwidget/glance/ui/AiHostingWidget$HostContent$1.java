package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$HostContent$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic boolean $running;
    final synthetic androidx.glance.action.Action $settingsAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot $snapshot;

    AiHostingWidget$HostContent$1(boolean p1, int p2, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p3, androidx.glance.action.Action p4)
    {
        this.$running = p1;
        this.$$dirty = p2;
        this.$snapshot = p3;
        this.$settingsAction = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p23, androidx.compose.runtime.Composer p24, int p25)
    {
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget$HostContent$1 v0 = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1642924437, p25, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.HostContent.<anonymous> (AiHostingWidget.kt:158)");
        }
        boolean v1_8;
        androidx.glance.GlanceModifier$Companion v5_1 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.layout.ColumnKt.Column-K4GKKTE(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(p23.defaultWeight(v5_1), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 29)), 0, 0, 12, 0), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p24, -2145517089, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$HostContent$1$1(v0.$running, v0.$$dirty, v0.$snapshot, this.$settingsAction)), p24, 3072, 6);
        if (!this.$running) {
            v1_8 = 2131231275;
        } else {
            v1_8 = 2131231276;
        }
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(v1_8), 0, androidx.glance.layout.SizeModifiersKt.size-VpY3zN4(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(v5_1, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4623226492472524800)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4623789442425946112)), 0, 9, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4638461325586989056)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 140))), 0, 0, p24, 56, 24);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
