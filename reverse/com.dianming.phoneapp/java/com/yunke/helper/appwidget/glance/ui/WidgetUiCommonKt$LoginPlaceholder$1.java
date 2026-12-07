package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$LoginPlaceholder$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;

    WidgetUiCommonKt$LoginPlaceholder$1(String p1, androidx.glance.action.Action p2)
    {
        this.$appName = p1;
        this.$loginAction = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p13, androidx.compose.runtime.Composer p14, int p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1455635000, p15, -1, "com.yunke.helper.appwidget.glance.ui.LoginPlaceholder.<anonymous> (WidgetUiCommon.kt:367)");
        }
        boolean v13_11 = this.$appName;
        androidx.glance.action.Action v15_2 = new StringBuilder();
        v15_2.append("点击登录");
        v15_2.append(v13_11);
        androidx.glance.text.TextKt.Text(v15_2.toString(), androidx.glance.action.ActionKt.clickable(androidx.glance.GlanceModifier.Companion, this.$loginAction), new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getMutedText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(13)), 0, 0, androidx.glance.text.TextAlign.box-impl(androidx.glance.text.TextAlign.Companion.getCenter-ROrN78o()), 0, 0, 108, 0), 0, p14, 0, 8);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
