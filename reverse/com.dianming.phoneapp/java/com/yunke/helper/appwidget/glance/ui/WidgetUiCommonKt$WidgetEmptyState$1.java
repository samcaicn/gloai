package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetEmptyState$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String $subtitle;
    final synthetic String $title;

    WidgetUiCommonKt$WidgetEmptyState$1(String p1, String p2)
    {
        this.$subtitle = p1;
        this.$title = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p26, androidx.compose.runtime.Composer p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-331337723, p28, -1, "com.yunke.helper.appwidget.glance.ui.WidgetEmptyState.<anonymous> (WidgetUiCommon.kt:316)");
        }
        boolean v1_5;
        boolean v1_2 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(2131231146), 0, androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(v1_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 24))), 0, 0, p27, 56, 24);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v1_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), p27, 0, 0);
        boolean v1_4 = this.$subtitle;
        if (v1_4) {
            String v2_6 = this.$title;
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append(v2_6);
            v3_5.append("，");
            v3_5.append(v1_4);
            v1_5 = v3_5.toString();
        } else {
            v1_5 = this.$title;
        }
        String v10 = v1_5;
        androidx.glance.text.TextStyle v12 = new androidx.glance.text.TextStyle;
        v12(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getMutedText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(13)), 0, 0, androidx.glance.text.TextAlign.box-impl(androidx.glance.text.TextAlign.Companion.getCenter-ROrN78o()), 0, 0, 108, 0);
        androidx.glance.text.TextKt.Text(v10, 0, v12, 1, p27, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
