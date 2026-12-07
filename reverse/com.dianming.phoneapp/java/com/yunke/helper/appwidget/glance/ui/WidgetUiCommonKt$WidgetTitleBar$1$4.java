package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetTitleBar$1$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $trailingText;

    WidgetUiCommonKt$WidgetTitleBar$1$4(String p1, int p2)
    {
        this.$trailingText = p1;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1407044097, p18, -1, "com.yunke.helper.appwidget.glance.ui.WidgetTitleBar.<anonymous>.<anonymous> (WidgetUiCommon.kt:263)");
            }
            androidx.glance.text.TextKt.Text(this.$trailingText, 0, new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getTitleText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(13)), 0, 0, 0, 0, 0, 124, 0), 1, p17, (((this.$$dirty >> 3) & 14) | 3072), 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
