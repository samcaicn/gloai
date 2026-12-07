package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$Content$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List $tools;

    QuickToolsWidget$Content$1(java.util.List p1)
    {
        this.$tools = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p13, androidx.compose.runtime.Composer p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1760149315, p15, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.Content.<anonymous> (QuickToolsWidget.kt:95)");
        }
        java.util.Iterator v15_3 = kotlin.collections.CollectionsKt.chunked(kotlin.collections.CollectionsKt.take(this.$tools, 6), 3).iterator();
        int v2_0 = 0;
        while (v15_3.hasNext()) {
            int v3_1 = v15_3.next();
            int v4 = (v2_0 + 1);
            if (v2_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v3_2 = ((java.util.List) v3_1);
            p14.startReplaceableGroup(1032103979);
            if (v2_0 > 0) {
                androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), p14, 0, 0);
            }
            p14.endReplaceableGroup();
            androidx.glance.layout.RowKt.Row-lMAjyxE(p13.defaultWeight(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion)), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p14, -209676032, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$Content$1$1$1(v3_2)), p14, 3072, 6);
            v2_0 = v4;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
