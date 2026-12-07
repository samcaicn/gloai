package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$InfoRow$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $text;

    AiHostingWidget$InfoRow$1$1(String p1, int p2)
    {
        this.$text = p1;
        this.$$dirty = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p19, int p20)
    {
        if (((p20 & 11) == 2) && (p19.getSkipping())) {
            p19.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-779247074, p20, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.InfoRow.<anonymous>.<anonymous> (AiHostingWidget.kt:240)");
            }
            String v5 = this.$text;
            androidx.glance.text.TextStyle v7 = new androidx.glance.text.TextStyle;
            v7(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$cp-8_81llA(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$getInfoBlue$p()), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(12)), 0, 0, 0, 0, 0, 124, 0);
            androidx.glance.text.TextKt.Text(v5, 0, v7, 1, p19, (((this.$$dirty >> 12) & 14) | 3072), 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
