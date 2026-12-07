package com.yunke.helper.appwidget.glance.ui;
final class TodayTodoWidget$TodoRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetTodoItem $item;

    TodayTodoWidget$TodoRow$2(com.yunke.helper.appwidget.glance.data.WidgetTodoItem p1)
    {
        this.$item = p1;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.RowScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.RowScope p11, androidx.compose.runtime.Composer p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "$this$Row");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1807015525, p13, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.TodoRow.<anonymous> (TodayTodoWidget.kt:189)");
        }
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.access$TypeIcon(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE, this.$item.getPending(), p12, 48);
        androidx.glance.GlanceModifier$Companion v7 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4617878467915022336))), p12, 0, 0);
        androidx.glance.layout.BoxKt.Box(p11.defaultWeight(v7), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p12, -1674847293, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$TodoRow$2$1(this.$item)), p12, 384, 2);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.width-3ABfNKs(v7, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), p12, 0, 0);
        androidx.glance.layout.BoxKt.Box(p11.defaultWeight(v7), androidx.glance.layout.Alignment.Companion.getCenterEnd(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p12, 2107422970, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$TodoRow$2$2(this.$item)), p12, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
