package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$MaterialRow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem $item;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$MaterialRow$1(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p1, int p2)
    {
        this.$item = p1;
        this.$titleMaxChars = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(895398602, p11, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.MaterialRow.<anonymous> (MaterialChangeWidget.kt:185)");
        }
        int v6_1 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.layout.BoxKt.Box(p9.defaultWeight(v6_1), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p10, -1565953496, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$MaterialRow$1$1(this.$item, this.$titleMaxChars)), p10, 384, 2);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v6_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), p10, 0, 0);
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(2131231448), 0, androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(v6_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 26))), 0, 0, p10, 56, 24);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
