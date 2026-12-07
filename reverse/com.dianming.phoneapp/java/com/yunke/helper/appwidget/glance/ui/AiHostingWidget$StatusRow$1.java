package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$StatusRow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic boolean $running;

    AiHostingWidget$StatusRow$1(boolean p1)
    {
        this.$running = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p24, androidx.compose.runtime.Composer p25, int p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1025109050, p26, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.StatusRow.<anonymous> (AiHostingWidget.kt:205)");
        }
        boolean v1_2;
        if (!this.$running) {
            v1_2 = 2131231271;
        } else {
            v1_2 = 2131231272;
        }
        boolean v1_10;
        int v3_0 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.GlanceModifier$Companion v10 = v3_0;
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(v1_2), 0, androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(v3_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 0, 0, 0, 14, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), 0, 0, p25, 56, 24);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v10, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), p25, 0, 0);
        if (!this.$running) {
            v1_10 = "托管关闭中";
        } else {
            v1_10 = "正在托管中";
        }
        long v5_3;
        String v12 = v1_10;
        boolean v1_12 = androidx.compose.ui.unit.TextUnitKt.getSp(18);
        int v3_5 = androidx.glance.text.FontWeight.Companion.getMedium-WjrlUT0();
        if (!this.$running) {
            v5_3 = com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$getStatusOffBlue$p();
        } else {
            v5_3 = com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$getStatusOnBlue$p();
        }
        androidx.glance.text.TextKt.Text(v12, 0, new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$cp-8_81llA(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v5_3), androidx.compose.ui.unit.TextUnit.box-impl(v1_12), androidx.glance.text.FontWeight.box-impl(v3_5), 0, 0, 0, 0, 120, 0), 1, p25, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
