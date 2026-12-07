package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$Content$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic int $index;
    final synthetic androidx.glance.action.Action $itemAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem $row;
    final synthetic java.util.List $rows;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$Content$1$1$1(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p1, int p2, androidx.glance.action.Action p3, int p4, int p5, java.util.List p6)
    {
        this.$row = p1;
        this.$titleMaxChars = p2;
        this.$itemAction = p3;
        this.$$dirty = p4;
        this.$index = p5;
        this.$rows = p6;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.appwidget.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.appwidget.lazy.LazyItemScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$item");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1966646978, p13, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.Content.<anonymous>.<anonymous>.<anonymous> (MaterialChangeWidget.kt:145)");
        }
        androidx.glance.layout.ColumnKt.Column-K4GKKTE(0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p12, 93342004, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$Content$1$1$1$1(this.$row, this.$titleMaxChars, this.$itemAction, this.$$dirty, this.$index, this.$rows)), p12, 3072, 7);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
