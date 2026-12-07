package com.yunke.helper.appwidget.glance.ui;
final class WidgetUiCommonKt$WidgetEmptyState$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$changed;
    final synthetic int $$default;
    final synthetic String $subtitle;
    final synthetic String $title;

    WidgetUiCommonKt$WidgetEmptyState$2(String p1, String p2, int p3, int p4)
    {
        this.$title = p1;
        this.$subtitle = p2;
        this.$$changed = p3;
        this.$$default = p4;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetEmptyState(this.$title, this.$subtitle, p4, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.$$changed | 1)), this.$$default);
        return;
    }
}
