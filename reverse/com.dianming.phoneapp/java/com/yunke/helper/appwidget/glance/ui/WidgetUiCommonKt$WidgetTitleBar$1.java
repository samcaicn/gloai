package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetTitleBar$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic boolean $showRefresh;
    final synthetic String $title;
    final synthetic androidx.glance.action.Action $titleAction;
    final synthetic String $trailingText;

    WidgetUiCommonKt$WidgetTitleBar$1(String p1, boolean p2, androidx.glance.action.Action p3, String p4, int p5)
    {
        this.$trailingText = p1;
        this.$showRefresh = p2;
        this.$titleAction = p3;
        this.$title = p4;
        this.$$dirty = p5;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p18, androidx.compose.runtime.Composer p19, int p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1422061768, p20, -1, "com.yunke.helper.appwidget.glance.ui.WidgetTitleBar.<anonymous> (WidgetUiCommon.kt:236)");
        }
        int v8_1 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.layout.Alignment v2_1 = p18.defaultWeight(v8_1);
        androidx.compose.runtime.internal.ComposableLambda v3_2 = this.$titleAction;
        if (v3_2 != null) {
            androidx.compose.runtime.internal.ComposableLambda v3_3 = androidx.glance.action.ActionKt.clickable(v2_1, v3_2);
            if (v3_3 != null) {
                v2_1 = v3_3;
            }
        }
        androidx.glance.layout.BoxKt.Box(v2_1, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p19, -101988058, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetTitleBar$1$1(this.$title, this.$$dirty)), p19, 384, 2);
        p19.startReplaceableGroup(-935239162);
        androidx.glance.layout.Alignment v2_4 = this.$trailingText;
        if ((v2_4 != null) && (v2_4.length() != 0)) {
            androidx.glance.GlanceModifier v10;
            androidx.glance.GlanceModifier v1_2 = p18.defaultWeight(v8_1);
            androidx.glance.layout.Alignment v2_6 = this.$titleAction;
            if (v2_6 == null) {
                v10 = v1_2;
            } else {
                androidx.glance.layout.Alignment v2_7 = androidx.glance.action.ActionKt.clickable(v1_2, v2_6);
                if (v2_7 != null) {
                    v10 = v2_7;
                }
            }
            if (this.$showRefresh) {
                v10 = androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(v10, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)), 0, 11, 0);
            }
            androidx.glance.layout.BoxKt.Box(v10, androidx.glance.layout.Alignment.Companion.getCenterEnd(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p19, 1407044097, 1, new com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt$WidgetTitleBar$1$4(this.$trailingText, this.$$dirty)), p19, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
        }
        p19.endReplaceableGroup();
        if (this.$showRefresh) {
            androidx.compose.runtime.internal.ComposableLambda v3_13 = new androidx.glance.action.ActionParameters$Pair[0];
            androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(2131231453), "刷新", androidx.glance.action.ActionKt.clickable(androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(v8_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 20))), androidx.glance.appwidget.action.RunCallbackActionKt.actionRunCallback(com.yunke.helper.appwidget.glance.ui.WidgetRefreshAction, androidx.glance.action.ActionParametersKt.actionParametersOf(v3_13))), 0, 0, p19, 56, 24);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
