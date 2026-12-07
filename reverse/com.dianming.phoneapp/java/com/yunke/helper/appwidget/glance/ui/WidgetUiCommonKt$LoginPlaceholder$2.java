package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$LoginPlaceholder$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;

    WidgetUiCommonKt$LoginPlaceholder$2(androidx.glance.action.Action p1, String p2, int p3)
    {
        this.$loginAction = p1;
        this.$appName = p2;
        this.$$changed = p3;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.LoginPlaceholder(this.$loginAction, this.$appName, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
