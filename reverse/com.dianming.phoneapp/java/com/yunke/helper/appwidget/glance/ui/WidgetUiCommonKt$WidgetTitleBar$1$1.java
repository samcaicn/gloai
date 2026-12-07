package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetTitleBar$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $title;

    WidgetUiCommonKt$WidgetTitleBar$1$1(String p1, int p2)
    {
        this.$title = p1;
        this.$$dirty = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p17, int p18)
    {
        if (((p18 & 11) == 2) && (p17.getSkipping())) {
            p17.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-101988058, p18, -1, "com.yunke.helper.appwidget.glance.ui.WidgetTitleBar.<anonymous>.<anonymous> (WidgetUiCommon.kt:239)");
            }
            androidx.glance.text.TextKt.Text(this.$title, 0, new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getTitleText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(14)), androidx.glance.text.FontWeight.box-impl(androidx.glance.text.FontWeight.Companion.getBold-WjrlUT0()), 0, 0, 0, 0, 120, 0), 1, p17, ((14 & this.$$dirty) | 3072), 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
