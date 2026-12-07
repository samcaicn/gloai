package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$provideGlance$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;
    final synthetic java.util.Map $detailActions;
    final synthetic boolean $hasData;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$provideGlance$2(boolean p1, com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p2, boolean p3, androidx.glance.action.Action p4, java.util.Map p5, androidx.glance.action.Action p6, androidx.glance.action.Action p7, String p8)
    {
        this.$hasData = p1;
        this.$snapshot = p2;
        this.$notLoggedIn = p3;
        this.$todoAction = p4;
        this.$detailActions = p5;
        this.$pendingAction = p6;
        this.$loginAction = p7;
        this.$appName = p8;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p21, int p22)
    {
        if (((p22 & 11) == 2) && (p21.getSkipping())) {
            p21.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1109964538, p22, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.provideGlance.<anonymous> (TodayTodoWidget.kt:84)");
            }
            String v1_6;
            String v1_2 = new StringBuilder();
            v1_2.append("rows=");
            v1_2.append(3);
            v1_2.append(" scrollable mark=20261112-r15-ai-hosting");
            com.yunke.util.j.a("widgetBuild", v1_2.toString());
            if (!this.$hasData) {
                v1_6 = 0;
            } else {
                String v1_5 = this.$snapshot;
                if (v1_5 == null) {
                } else {
                    String v1_10;
                    if (v1_5.getTotalCount() <= 0) {
                        v1_10 = this.$snapshot.getItems().size();
                    } else {
                        v1_10 = this.$snapshot.getTotalCount();
                    }
                    StringBuilder v2_7 = new StringBuilder();
                    v2_7.append(v1_10);
                    v2_7.append("条");
                    v1_6 = v2_7.toString();
                }
            }
            androidx.glance.action.Action v15 = this.$todoAction;
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetShell-jQtd5us("今日待办", v1_6, (this.$notLoggedIn ^ 1), 1, Integer.valueOf(2131230907), androidx.compose.ui.unit.Dp.constructor-impl(((float) 32)), 0, 0, v15, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p21, 811890014, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$2$1(this.$notLoggedIn, this.$snapshot, 3, this.$detailActions, this.$pendingAction, v15, this.$loginAction, this.$appName)), p21, 939723782, 192);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
