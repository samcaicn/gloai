package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$Content$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic androidx.glance.action.Action $itemAction;
    final synthetic int $maxRows;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot $snapshot;
    final synthetic int $titleMaxChars;
    final synthetic com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget $tmp0_rcvr;

    MaterialChangeWidget$Content$2(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p1, com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p2, int p3, int p4, androidx.glance.action.Action p5, int p6)
    {
        this.$tmp0_rcvr = p1;
        this.$snapshot = p2;
        this.$maxRows = p3;
        this.$titleMaxChars = p4;
        this.$itemAction = p5;
        this.$$changed = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.access$Content(this.$tmp0_rcvr, this.$snapshot, this.$maxRows, this.$titleMaxChars, this.$itemAction, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
