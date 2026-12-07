package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetContentCard$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic int $$default;
    final synthetic kotlin.jvm.functions.Function2 $content;
    final synthetic float $contentPadding;
    final synthetic androidx.glance.GlanceModifier $modifier;

    WidgetUiCommonKt$WidgetContentCard$2(androidx.glance.GlanceModifier p1, float p2, kotlin.jvm.functions.Function2 p3, int p4, int p5)
    {
        this.$modifier = p1;
        this.$contentPadding = p2;
        this.$content = p3;
        this.$$changed = p4;
        this.$$default = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(this.$modifier, this.$contentPadding, this.$content, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)), this.$$default);
        return;
    }
}
