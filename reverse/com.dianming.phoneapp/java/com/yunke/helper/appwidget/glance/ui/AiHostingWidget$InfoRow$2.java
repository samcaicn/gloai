package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$InfoRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.action.Action $action;
    final synthetic float $iconHeight;
    final synthetic int $iconRes;
    final synthetic float $iconStartInset;
    final synthetic float $iconWidth;
    final synthetic String $text;
    final synthetic com.yunke.helper.appwidget.glance.ui.AiHostingWidget $tmp0_rcvr;

    AiHostingWidget$InfoRow$2(com.yunke.helper.appwidget.glance.ui.AiHostingWidget p1, int p2, float p3, float p4, float p5, String p6, androidx.glance.action.Action p7, int p8)
    {
        this.$tmp0_rcvr = p1;
        this.$iconRes = p2;
        this.$iconWidth = p3;
        this.$iconHeight = p4;
        this.$iconStartInset = p5;
        this.$text = p6;
        this.$action = p7;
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
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$InfoRow-z_eaty8(this.$tmp0_rcvr, this.$iconRes, this.$iconWidth, this.$iconHeight, this.$iconStartInset, this.$text, this.$action, p10, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
