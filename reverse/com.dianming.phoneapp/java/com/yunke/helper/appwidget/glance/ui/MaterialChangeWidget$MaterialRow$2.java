package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$MaterialRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.action.Action $action;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialItem $item;
    final synthetic int $titleMaxChars;
    final synthetic com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget $tmp0_rcvr;

    MaterialChangeWidget$MaterialRow$2(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p1, com.yunke.helper.appwidget.glance.data.WidgetMaterialItem p2, int p3, androidx.glance.action.Action p4, int p5)
    {
        this.$tmp0_rcvr = p1;
        this.$item = p2;
        this.$titleMaxChars = p3;
        this.$action = p4;
        this.$$changed = p5;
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
        com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.access$MaterialRow(this.$tmp0_rcvr, this.$item, this.$titleMaxChars, this.$action, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
