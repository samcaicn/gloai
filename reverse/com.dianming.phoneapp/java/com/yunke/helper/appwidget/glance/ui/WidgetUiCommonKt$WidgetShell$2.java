package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetShell$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic int $$default;
    final synthetic Integer $backgroundRes;
    final synthetic kotlin.jvm.functions.Function3 $body;
    final synthetic float $bottomPadding;
    final synthetic boolean $fillHeight;
    final synthetic boolean $showRefresh;
    final synthetic String $title;
    final synthetic androidx.glance.action.Action $titleAction;
    final synthetic float $titleBarHeight;
    final synthetic String $trailingText;
    final synthetic boolean $useGlass15;

    WidgetUiCommonKt$WidgetShell$2(String p1, String p2, boolean p3, boolean p4, Integer p5, float p6, boolean p7, float p8, androidx.glance.action.Action p9, kotlin.jvm.functions.Function3 p10, int p11, int p12)
    {
        this.$title = p1;
        this.$trailingText = p2;
        this.$showRefresh = p3;
        this.$useGlass15 = p4;
        this.$backgroundRes = p5;
        this.$titleBarHeight = p6;
        this.$fillHeight = p7;
        this.$bottomPadding = p8;
        this.$titleAction = p9;
        this.$body = p10;
        this.$$changed = p11;
        this.$$default = p12;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetShell-jQtd5us(this.$title, this.$trailingText, this.$showRefresh, this.$useGlass15, this.$backgroundRes, this.$titleBarHeight, this.$fillHeight, this.$bottomPadding, this.$titleAction, this.$body, p14, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)), this.$$default);
        return;
    }
}
