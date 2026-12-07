package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetTitleBar$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic int $$default;
    final synthetic float $barHeight;
    final synthetic boolean $showRefresh;
    final synthetic String $title;
    final synthetic androidx.glance.action.Action $titleAction;
    final synthetic String $trailingText;

    WidgetUiCommonKt$WidgetTitleBar$2(String p1, String p2, boolean p3, float p4, androidx.glance.action.Action p5, int p6, int p7)
    {
        this.$title = p1;
        this.$trailingText = p2;
        this.$showRefresh = p3;
        this.$barHeight = p4;
        this.$titleAction = p5;
        this.$$changed = p6;
        this.$$default = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetTitleBar-hGBTI10(this.$title, this.$trailingText, this.$showRefresh, this.$barHeight, this.$titleAction, p9, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)), this.$$default);
        return;
    }
}
