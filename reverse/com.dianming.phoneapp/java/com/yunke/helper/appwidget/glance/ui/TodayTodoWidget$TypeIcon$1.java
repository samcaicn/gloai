package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$TypeIcon$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean $pending;

    TodayTodoWidget$TypeIcon$1(boolean p1)
    {
        this.$pending = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        if (((p10 & 11) == 2) && (p9.getSkipping())) {
            p9.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1770489279, p10, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.TypeIcon.<anonymous> (TodayTodoWidget.kt:234)");
            }
            if (!this.$pending) {
                p9.startReplaceableGroup(-1011845442);
                androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(2131231450), 0, androidx.glance.layout.SizeModifiersKt.size-VpY3zN4(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), 0, 0, p9, 56, 24);
                p9.endReplaceableGroup();
            } else {
                p9.startReplaceableGroup(-1011845703);
                androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(2131231449), 0, androidx.glance.layout.SizeModifiersKt.size-VpY3zN4(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622100592565682176)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), 0, 0, p9, 56, 24);
                p9.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
