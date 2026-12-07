package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$MaterialRow$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem $item;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$MaterialRow$1$1(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p1, int p2)
    {
        this.$item = p1;
        this.$titleMaxChars = p2;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-1565953496, p9, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.MaterialRow.<anonymous>.<anonymous> (MaterialChangeWidget.kt:192)");
            }
            androidx.glance.layout.RowKt.Row-lMAjyxE(0, 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p8, -507417532, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$MaterialRow$1$1$1(this.$item, this.$titleMaxChars)), p8, 3072, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
