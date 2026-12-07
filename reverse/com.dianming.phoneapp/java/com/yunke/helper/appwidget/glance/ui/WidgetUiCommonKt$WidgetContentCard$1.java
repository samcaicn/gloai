package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetContentCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic kotlin.jvm.functions.Function2 $content;

    WidgetUiCommonKt$WidgetContentCard$1(kotlin.jvm.functions.Function2 p1, int p2)
    {
        this.$content = p1;
        this.$$dirty = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        if (((p5 & 11) == 2) && (p4.getSkipping())) {
            p4.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2007557291, p5, -1, "com.yunke.helper.appwidget.glance.ui.WidgetContentCard.<anonymous> (WidgetUiCommon.kt:300)");
            }
            this.$content.invoke(p4, Integer.valueOf(((this.$$dirty >> 6) & 14)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
