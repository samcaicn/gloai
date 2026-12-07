package com.yunke.helper.appwidget.glance.ui;
final class QuickToolsWidget$provideGlance$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic java.util.List $toolActions;

    QuickToolsWidget$provideGlance$2$1(boolean p1, java.util.List p2, androidx.glance.action.Action p3, String p4)
    {
        this.$notLoggedIn = p1;
        this.$toolActions = p2;
        this.$loginAction = p3;
        this.$appName = p4;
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$WidgetShell");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1653289368, p15, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.provideGlance.<anonymous>.<anonymous> (QuickToolsWidget.kt:71)");
        }
        if (!this.$notLoggedIn) {
            if (!this.$toolActions.isEmpty()) {
                p14.startReplaceableGroup(1985167559);
                com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.access$Content(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.INSTANCE, p13, this.$toolActions, p14, 456);
                p14.endReplaceableGroup();
            } else {
                p14.startReplaceableGroup(1985167374);
                com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, com.yunke.helper.appwidget.glance.ui.ComposableSingletons$QuickToolsWidgetKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), p14, 384, 2);
                p14.endReplaceableGroup();
            }
        } else {
            p14.startReplaceableGroup(1985167134);
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p14, 1990973368, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$2$1$1(this.$loginAction, this.$appName)), p14, 384, 2);
            p14.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
