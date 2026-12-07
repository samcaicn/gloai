package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$provideGlance$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;
    final synthetic android.content.Context $context;
    final synthetic boolean $hasData;
    final synthetic androidx.glance.action.Action $itemAction;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot $snapshot;

    MaterialChangeWidget$provideGlance$2(android.content.Context p1, boolean p2, com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p3, boolean p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, String p7)
    {
        this.$context = p1;
        this.$hasData = p2;
        this.$snapshot = p3;
        this.$notLoggedIn = p4;
        this.$itemAction = p5;
        this.$loginAction = p6;
        this.$appName = p7;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(1960851376, p22, -1, "com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.provideGlance.<anonymous> (MaterialChangeWidget.kt:87)");
            }
            String v1_3;
            if (!com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.isShortGridPhone(this.$context)) {
                v1_3 = 2147483647;
            } else {
                v1_3 = 11;
            }
            String v1_9;
            int v6 = v1_3;
            String v1_5 = new StringBuilder();
            v1_5.append("rows=");
            v1_5.append(3);
            v1_5.append(" scrollable titleMax=");
            v1_5.append(v6);
            v1_5.append(" mark=20261112-r15-ai-hosting");
            com.yunke.util.j.a("widgetBuild", v1_5.toString());
            if (!this.$hasData) {
                v1_9 = 0;
            } else {
                String v1_8 = this.$snapshot;
                if (v1_8 == null) {
                } else {
                    String v1_13;
                    if (v1_8.getTotalCount() <= 0) {
                        v1_13 = this.$snapshot.getItems().size();
                    } else {
                        v1_13 = this.$snapshot.getTotalCount();
                    }
                    StringBuilder v2_8 = new StringBuilder();
                    v2_8.append(v1_13);
                    v2_8.append("条");
                    v1_9 = v2_8.toString();
                }
            }
            androidx.glance.action.Action v15 = this.$itemAction;
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetShell-jQtd5us("今日推荐", v1_9, (this.$notLoggedIn ^ 1), 0, Integer.valueOf(2131230907), androidx.compose.ui.unit.Dp.constructor-impl(((float) 32)), 0, 0, v15, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p21, 1485035016, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$provideGlance$2$1(this.$notLoggedIn, this.$snapshot, 3, v6, v15, this.$loginAction, this.$appName)), p21, 939720710, 200);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
