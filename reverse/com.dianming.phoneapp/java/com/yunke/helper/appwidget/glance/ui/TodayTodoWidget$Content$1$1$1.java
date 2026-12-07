package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$Content$1$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic java.util.Map $detailActions;
    final synthetic int $index;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoItem $row;
    final synthetic java.util.List $rows;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$Content$1$1$1(com.yunke.helper.appwidget.glance.data.WidgetTodoItem p1, java.util.Map p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, int p5, java.util.List p6)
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
        this.invoke(((androidx.glance.appwidget.lazy.LazyItemScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.appwidget.lazy.LazyItemScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$item");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1089918101, p13, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.Content.<anonymous>.<anonymous>.<anonymous> (TodayTodoWidget.kt:143)");
        }
        androidx.glance.layout.ColumnKt.Column-K4GKKTE(0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p12, -1113308577, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$Content$1$1$1$1(this.$row, this.$detailActions, this.$pendingAction, this.$todoAction, this.$index, this.$rows)), p12, 3072, 7);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
