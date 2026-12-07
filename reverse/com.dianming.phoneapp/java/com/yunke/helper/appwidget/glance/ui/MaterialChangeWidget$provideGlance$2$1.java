package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$provideGlance$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $itemAction;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic int $maxRows;
    final synthetic boolean $notLoggedIn;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot $snapshot;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$provideGlance$2$1(boolean p1, com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p2, int p3, int p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, String p7)
    {
        this.$notLoggedIn = p1;
        this.$snapshot = p2;
        this.$maxRows = p3;
        this.$titleMaxChars = p4;
        this.$itemAction = p5;
        this.$loginAction = p6;
        this.$appName = p7;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p8, androidx.compose.runtime.Composer p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$this$WidgetShell");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1485035016, p10, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.provideGlance.<anonymous>.<anonymous> (MaterialChangeWidget.kt:111)");
        }
        if (!this.$notLoggedIn) {
            com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget v0_1 = this.$snapshot;
            if (v0_1 != null) {
                if (!v0_1.getItems().isEmpty()) {
                    p9.startReplaceableGroup(-1885037090);
                    com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.access$Content(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.INSTANCE, this.$snapshot, this.$maxRows, this.$titleMaxChars, this.$itemAction, p9, 28720);
                    p9.endReplaceableGroup();
                } else {
                    p9.startReplaceableGroup(-1885037291);
                    com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, com.yunke.helper.appwidget.glance.ui.ComposableSingletons$MaterialChangeWidgetKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), p9, 384, 2);
                    p9.endReplaceableGroup();
                }
            } else {
                p9.startReplaceableGroup(-1885037545);
                com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p9, 260208833, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$2$1$2(this.$appName)), p9, 384, 2);
                p9.endReplaceableGroup();
            }
        } else {
            p9.startReplaceableGroup(-1885037780);
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p9, -939225256, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$2$1$1(this.$loginAction, this.$appName)), p9, 384, 2);
            p9.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
