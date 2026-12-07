package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$Content$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.Map $detailActions;
    final synthetic int $maxRows;
    final synthetic androidx.glance.action.Action $pendingAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $todoAction;

    TodayTodoWidget$Content$1(com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p1, int p2, java.util.Map p3, androidx.glance.action.Action p4, androidx.glance.action.Action p5)
    {
        this.$snapshot = p1;
        this.$maxRows = p2;
        this.$detailActions = p3;
        this.$pendingAction = p4;
        this.$todoAction = p5;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.glance.appwidget.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.appwidget.lazy.LazyListScope p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$this$LazyColumn");
        java.util.List v9 = kotlin.collections.CollectionsKt.take(this.$snapshot.getItems(), this.$maxRows);
        java.util.Map v5_1 = this.$detailActions;
        androidx.glance.action.Action v6_1 = this.$pendingAction;
        androidx.glance.action.Action v7_0 = this.$todoAction;
        java.util.Iterator v0_1 = v9.iterator();
        int v8_0 = 0;
        while (v0_1.hasNext()) {
            long v2_2 = v0_1.next();
            int v10 = (v8_0 + 1);
            if (v8_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v8_1 = v6_1;
            androidx.glance.action.Action v11 = v7_0;
            androidx.glance.action.Action v7_1 = v5_1;
            androidx.glance.appwidget.lazy.LazyListScope.item$default(p13, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(1089918101, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$Content$1$1$1(((com.yunke.helper.appwidget.glance.data.WidgetTodoItem) v2_2), v5_1, v6_1, v7_0, v8_0, v9)), 1, 0);
            v5_1 = v7_1;
            v6_1 = v8_1;
            v8_0 = v10;
            v7_0 = v11;
        }
        return;
    }
}
