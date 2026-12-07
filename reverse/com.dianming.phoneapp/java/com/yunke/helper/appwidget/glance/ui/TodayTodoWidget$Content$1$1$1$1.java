package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$Content$1$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.Map $detailActions;
    final synthetic int $index;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoItem $row;
    final synthetic java.util.List $rows;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$Content$1$1$1$1(com.yunke.helper.appwidget.glance.data.WidgetTodoItem p1, java.util.Map p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, int p5, java.util.List p6)
    {
        this.$row = p1;
        this.$detailActions = p2;
        this.$pendingAction = p3;
        this.$todoAction = p4;
        this.$index = p5;
        this.$rows = p6;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1113308577, p12, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.Content.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TodayTodoWidget.kt:144)");
        }
        com.yunke.helper.appwidget.glance.data.WidgetTodoItem v3 = this.$row;
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.access$TodoRow(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE, v3, ((androidx.glance.action.Action) this.$detailActions.get(v3.getTaskKey())), this.$pendingAction, this.$todoAction, p11, 29248);
        if (this.$index < kotlin.collections.CollectionsKt.getLastIndex(this.$rows)) {
            androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), p11, 0, 0);
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
