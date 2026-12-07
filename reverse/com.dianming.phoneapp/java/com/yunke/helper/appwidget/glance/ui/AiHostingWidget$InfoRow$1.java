package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$InfoRow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic float $iconHeight;
    final synthetic int $iconRes;
    final synthetic float $iconStartInset;
    final synthetic float $iconWidth;
    final synthetic String $text;

    AiHostingWidget$InfoRow$1(int p1, float p2, float p3, float p4, String p5, int p6)
    {
        this.$iconRes = p1;
        this.$iconStartInset = p2;
        this.$iconWidth = p3;
        this.$iconHeight = p4;
        this.$text = p5;
        this.$$dirty = p6;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(150126908, p13, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.InfoRow.<anonymous> (AiHostingWidget.kt:233)");
        }
        androidx.compose.runtime.internal.ComposableLambda v2_0 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.GlanceModifier$Companion v9 = v2_0;
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(this.$iconRes), 0, androidx.glance.layout.SizeModifiersKt.size-VpY3zN4(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(v2_0, this.$iconStartInset, 0, 0, 0, 14, 0), this.$iconWidth, this.$iconHeight), 0, 0, p12, 56, 24);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v9, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), p12, 0, 0);
        androidx.glance.layout.BoxKt.Box(p11.defaultWeight(v9), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p12, -779247074, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$InfoRow$1$1(this.$text, this.$$dirty)), p12, 384, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
