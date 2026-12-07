package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$provideGlance$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String $appName;
    final synthetic java.util.Map $detailActions;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic int $maxRows;
    final synthetic boolean $notLoggedIn;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$provideGlance$2$1(boolean p1, com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p2, int p3, java.util.Map p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, androidx.glance.action.Action p7, String p8)
    {
        this.$notLoggedIn = p1;
        this.$snapshot = p2;
        this.$maxRows = p3;
        this.$detailActions = p4;
        this.$pendingAction = p5;
        this.$todoAction = p6;
        this.$loginAction = p7;
        this.$appName = p8;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p9, androidx.compose.runtime.Composer p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "$this$WidgetShell");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(811890014, p11, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.provideGlance.<anonymous>.<anonymous> (TodayTodoWidget.kt:108)");
        }
        if (!this.$notLoggedIn) {
            com.yunke.helper.appwidget.glance.ui.TodayTodoWidget v0_1 = this.$snapshot;
            if (v0_1 != null) {
                if (!v0_1.getItems().isEmpty()) {
                    p10.startReplaceableGroup(-94989647);
                    com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.access$Content(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE, this.$snapshot, this.$maxRows, this.$detailActions, this.$pendingAction, this.$todoAction, p10, 234032);
                    p10.endReplaceableGroup();
                } else {
                    p10.startReplaceableGroup(-94989832);
                    com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, com.yunke.helper.appwidget.glance.ui.ComposableSingletons$TodayTodoWidgetKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), p10, 384, 2);
                    p10.endReplaceableGroup();
                }
            } else {
                p10.startReplaceableGroup(-94990088);
                com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p10, -734823593, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$2$1$2(this.$appName)), p10, 384, 2);
                p10.endReplaceableGroup();
            }
        } else {
            p10.startReplaceableGroup(-94990323);
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p10, -1485991250, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$2$1$1(this.$loginAction, this.$appName)), p10, 384, 2);
            p10.endReplaceableGroup();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
