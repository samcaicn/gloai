package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetShell$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic kotlin.jvm.functions.Function3 $body;
    final synthetic boolean $showRefresh;
    final synthetic String $title;
    final synthetic androidx.glance.action.Action $titleAction;
    final synthetic float $titleBarHeight;
    final synthetic String $trailingText;

    WidgetUiCommonKt$WidgetShell$1$2(String p1, String p2, boolean p3, float p4, androidx.glance.action.Action p5, int p6, kotlin.jvm.functions.Function3 p7)
    {
        this.$title = p1;
        this.$trailingText = p2;
        this.$showRefresh = p3;
        this.$titleBarHeight = p4;
        this.$titleAction = p5;
        this.$$dirty = p6;
        this.$body = p7;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p12, androidx.compose.runtime.Composer p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-864735659, p14, -1, "com.yunke.helper.appwidget.glance.ui.WidgetShell.<anonymous>.<anonymous> (WidgetUiCommon.kt:196)");
        }
        Integer v14_1 = this.$$dirty;
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetTitleBar-hGBTI10(this.$title, this.$trailingText, this.$showRefresh, this.$titleBarHeight, this.$titleAction, p13, (((((v14_1 & 14) | 32768) | (v14_1 & 112)) | (v14_1 & 896)) | ((v14_1 >> 6) & 7168)), 0);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 5))), p13, 0, 0);
        this.$body.invoke(p12, p13, Integer.valueOf((((this.$$dirty >> 24) & 112) | 8)));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
