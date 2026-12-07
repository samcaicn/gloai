package com.yunke.helper.appwidget.glance.ui;
final class MaterialChangeWidget$Content$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic int $$dirty;
    final synthetic androidx.glance.action.Action $itemAction;
    final synthetic int $maxRows;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot $snapshot;
    final synthetic int $titleMaxChars;

    MaterialChangeWidget$Content$1(com.yunke.helper.appwidget.glance.data.WidgetMaterialSnapshot p1, int p2, int p3, androidx.glance.action.Action p4, int p5)
    {
        this.$snapshot = p1;
        this.$maxRows = p2;
        this.$titleMaxChars = p3;
        this.$itemAction = p4;
        this.$$dirty = p5;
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
        int v5_1 = this.$titleMaxChars;
        androidx.glance.action.Action v6_1 = this.$itemAction;
        int v7_0 = this.$$dirty;
        java.util.Iterator v0_1 = v9.iterator();
        int v8_0 = 0;
        while (v0_1.hasNext()) {
            long v2_2 = v0_1.next();
            int v10 = (v8_0 + 1);
            if (v8_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v8_1 = v6_1;
            int v11 = v7_0;
            int v7_1 = v5_1;
            androidx.glance.appwidget.lazy.LazyListScope.item$default(p13, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1966646978, 1, new com.yunke.helper.appwidget.glance.ui.MaterialChangeWidget$Content$1$1$1(((com.yunke.helper.appwidget.glance.data.WidgetMaterialItem) v2_2), v5_1, v6_1, v7_0, v8_0, v9)), 1, 0);
            v5_1 = v7_1;
            v6_1 = v8_1;
            v8_0 = v10;
            v7_0 = v11;
        }
        return;
    }
}
