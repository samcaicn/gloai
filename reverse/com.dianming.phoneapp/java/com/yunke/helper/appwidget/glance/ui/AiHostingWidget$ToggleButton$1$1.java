package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$ToggleButton$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean $running;

    AiHostingWidget$ToggleButton$1$1(boolean p1)
    {
        this.$running = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p18, int p19)
    {
        if (((p19 & 11) == 2) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1694670950, p19, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.ToggleButton.<anonymous>.<anonymous> (AiHostingWidget.kt:269)");
            }
            boolean v1_4;
            if (!this.$running) {
                v1_4 = "开启托管";
            } else {
                v1_4 = "停止托管";
            }
            androidx.glance.text.TextKt.Text(v1_4, 0, new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$cp-8_81llA(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$getStatusOnBlue$p()), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(11)), 0, 0, 0, 0, 0, 124, 0), 1, p18, 3072, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
