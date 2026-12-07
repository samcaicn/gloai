package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$TodoRow$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoItem $item;

    TodayTodoWidget$TodoRow$2$1(com.yunke.helper.appwidget.glance.data.WidgetTodoItem p1)
    {
        this.$item = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p12, int p13)
    {
        if (((p13 & 11) == 2) && (p12.getSkipping())) {
            p12.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1674847293, p13, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.TodoRow.<anonymous>.<anonymous> (TodayTodoWidget.kt:192)");
            }
            androidx.glance.text.TextKt.Text(this.$item.getTitle(), 0, new androidx.glance.text.TextStyle(com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE.getRowText().getProvider(), androidx.compose.ui.unit.TextUnit.box-impl(androidx.compose.ui.unit.TextUnitKt.getSp(15)), androidx.glance.text.FontWeight.box-impl(androidx.glance.text.FontWeight.Companion.getMedium-WjrlUT0()), 0, 0, 0, 0, 120, 0), 1, p12, 3072, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
