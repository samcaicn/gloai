package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$ToolCell$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetQuickTool $tool;

    QuickToolsWidget$ToolCell$2$1(com.yunke.helper.appwidget.glance.data.WidgetQuickTool p1)
    {
        this.$tool = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p26, androidx.compose.runtime.Composer p27, int p28)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1983496554, p28, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.ToolCell.<anonymous>.<anonymous> (QuickToolsWidget.kt:135)");
        }
        boolean v1_4 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.ImageKt.Image-GCr5PR4(androidx.glance.ImageKt.ImageProvider(this.$tool.getIconRes()), this.$tool.getName(), androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(v1_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 37))), 0, 0, p27, 8, 24);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(v1_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3))), p27, 0, 0);
        String v10 = this.$tool.getName();
        androidx.glance.text.TextStyle v12 = new androidx.glance.text.TextStyle;
        v12(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getMutedText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(11)), 0, 0, 0, 0, 0, 124, 0);
        androidx.glance.text.TextKt.Text(v10, 0, v12, 1, p27, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
