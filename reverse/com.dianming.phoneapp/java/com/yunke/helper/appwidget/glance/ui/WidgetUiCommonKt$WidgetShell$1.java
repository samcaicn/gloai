package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetShell$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic kotlin.jvm.functions.Function3 $body;
    final synthetic float $bottomPadding;
    final synthetic boolean $fillHeight;
    final synthetic androidx.glance.GlanceModifier $shellBackground;
    final synthetic boolean $showRefresh;
    final synthetic String $title;
    final synthetic androidx.glance.action.Action $titleAction;
    final synthetic float $titleBarHeight;
    final synthetic String $trailingText;

    WidgetUiCommonKt$WidgetShell$1(androidx.glance.GlanceModifier p1, float p2, boolean p3, String p4, String p5, boolean p6, float p7, androidx.glance.action.Action p8, int p9, kotlin.jvm.functions.Function3 p10)
    {
        this.$shellBackground = p1;
        this.$bottomPadding = p2;
        this.$fillHeight = p3;
        this.$title = p4;
        this.$trailingText = p5;
        this.$showRefresh = p6;
        this.$titleBarHeight = p7;
        this.$titleAction = p8;
        this.$$dirty = p9;
        this.$body = p10;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        if (((p15 & 11) == 2) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1170702069, p15, -1, "com.yunke.helper.appwidget.glance.ui.WidgetShell.<anonymous> (WidgetUiCommon.kt:188)");
            }
            int v15_2 = androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion);
            if (this.$fillHeight) {
                v15_2 = androidx.glance.layout.SizeModifiersKt.fillMaxHeight(v15_2);
            }
            int v0_5 = ((float) 13);
            androidx.glance.layout.ColumnKt.Column-K4GKKTE(androidx.glance.layout.PaddingKt.padding-qDBjuR0(v15_2.then(this.$shellBackground), androidx.compose.ui.unit.Dp.constructor-impl(v0_5), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), androidx.compose.ui.unit.Dp.constructor-impl(v0_5), this.$bottomPadding), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p14, -864735659, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetShell$1$2(this.$title, this.$trailingText, this.$showRefresh, this.$titleBarHeight, this.$titleAction, this.$$dirty, this.$body)), p14, 3072, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
