package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$MaterialRow$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem $item;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$MaterialRow$1$1$1(com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p1, int p2)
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

    public final void invoke(androidx.glance.layout.RowScope p12, androidx.compose.runtime.Composer p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-507417532, p14, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.MaterialRow.<anonymous>.<anonymous>.<anonymous> (MaterialChangeWidget.kt:193)");
        }
        boolean v12_4;
        if (this.$item.getTitle().length() <= this.$titleMaxChars) {
            v12_4 = this.$item.getTitle();
        } else {
            boolean v12_7 = kotlin.text.StringsKt.take(this.$item.getTitle(), this.$titleMaxChars);
            int v14_4 = new StringBuilder();
            v14_4.append(v12_7);
            v14_4.append("…");
            v12_4 = v14_4.toString();
        }
        androidx.glance.text.TextKt.Text(v12_4, 0, new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getRowText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(15)), androidx.glance.text.FontWeight.box-impl(androidx.glance.text.FontWeight.Companion.getMedium-WjrlUT0()), 0, 0, 0, 0, 120, 0), 1, p13, 3072, 2);
        if (this.$item.getTag() != com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NONE) {
            androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), p13, 0, 0);
            com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.access$TagPill(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE, this.$item.getTag(), p13, 48);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
