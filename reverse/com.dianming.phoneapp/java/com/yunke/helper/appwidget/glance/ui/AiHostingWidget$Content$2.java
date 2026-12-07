package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$Content$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic androidx.glance.action.Action $settingsAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $tabAction;
    final synthetic com.yunke.helper.appwidget.glance.ui.AiHostingWidget $tmp0_rcvr;

    AiHostingWidget$Content$2(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p1, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p2, boolean p3, String p4, androidx.glance.action.Action p5, androidx.glance.action.Action p6, androidx.glance.action.Action p7, int p8)
    {
        this.$tmp0_rcvr = p1;
        this.$snapshot = p2;
        this.$notLoggedIn = p3;
        this.$appName = p4;
        this.$loginAction = p5;
        this.$tabAction = p6;
        this.$settingsAction = p7;
        this.$$changed = p8;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$Content(this.$tmp0_rcvr, this.$snapshot, this.$notLoggedIn, this.$appName, this.$loginAction, this.$tabAction, this.$settingsAction, p10, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
