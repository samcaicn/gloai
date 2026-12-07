package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$TagPill$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialTag $tag;
    final synthetic com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget $tmp0_rcvr;

    MaterialChangeWidget$TagPill$1(com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget p1, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag p2, int p3)
    {
        this.$tmp0_rcvr = p1;
        this.$tag = p2;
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
        com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget.access$TagPill(this.$tmp0_rcvr, this.$tag, p3, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)));
        return;
    }
}
