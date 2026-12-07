package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$Content$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic int $index;
    final synthetic androidx.glance.action.Action $itemAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem $row;
    final synthetic java.util.List $rows;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$Content$1$1$1$1(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p1, int p2, androidx.glance.action.Action p3, int p4, int p5, java.util.List p6)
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
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(93342004, p11, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MaterialChangeWidget.kt:146)");
        }
        com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.access$MaterialRow(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE, this.$row, this.$titleMaxChars, this.$itemAction, p10, (((this.$$dirty >> 3) & 112) | 3584));
        if (this.$index < kotlin.collections.CollectionsKt.getLastIndex(this.$rows)) {
            androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), p10, 0, 0);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
