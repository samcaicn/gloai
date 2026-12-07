package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$ToggleButton$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic boolean $running;

    AiHostingWidget$ToggleButton$1(boolean p1)
    {
        this.$running = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p14, androidx.compose.runtime.Composer p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2118767816, p16, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.ToggleButton.<anonymous> (AiHostingWidget.kt:268)");
        }
        boolean v0_3;
        androidx.glance.GlanceModifier$Companion v1_1 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.layout.BoxKt.Box(p14.defaultWeight(v1_1), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p15, -1694670950, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$ToggleButton$1$1(this.$running)), p15, 384, 2);
        if (!this.$running) {
            v0_3 = 2131231277;
        } else {
            v0_3 = 2131231278;
        }
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(v0_3), 0, androidx.glance.layout.SizeModifiersKt.size-VpY3zN4(v1_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 35)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 20))), 0, 0, p15, 56, 24);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
