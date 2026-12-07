package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$Content$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.List $rowTools;

    QuickToolsWidget$Content$1$1$1(java.util.List p1)
    {
        this.$rowTools = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-209676032, p13, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.Content.<anonymous>.<anonymous>.<anonymous> (QuickToolsWidget.kt:98)");
        }
        p12.startReplaceableGroup(-49609320);
        int v13_2 = this.$rowTools.iterator();
        while (v13_2.hasNext()) {
            androidx.glance.GlanceModifier v0_6 = ((kotlin.Pair) v13_2.next());
            androidx.glance.GlanceModifier v0_9 = androidx.glance.GlanceModifier.Companion;
            com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.access$ToolCell(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.INSTANCE, ((com.yunke.helper.appwidget.glance.data.WidgetQuickTool) v0_6.component1()), ((androidx.glance.action.Action) v0_6.component2()), p11.defaultWeight(v0_9), p12, 3136);
            androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(v0_9, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), p12, 0, 0);
        }
        p12.endReplaceableGroup();
        int v12_3 = (3 - this.$rowTools.size());
        int v13_3 = 0;
        while (v13_3 < v12_3) {
            androidx.glance.GlanceModifier v0_3 = androidx.glance.GlanceModifier.Companion;
            androidx.glance.layout.SpacerKt.Spacer(p11.defaultWeight(v0_3), p12, 0, 0);
            androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(v0_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), p12, 0, 0);
            v13_3++;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
