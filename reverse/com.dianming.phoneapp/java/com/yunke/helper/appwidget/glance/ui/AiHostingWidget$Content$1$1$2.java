package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$Content$1$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String $appName;

    AiHostingWidget$Content$1$1$2(String p1)
    {
        this.$appName = p1;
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
        if (((p8 & 11) == 2) && (p7.getSkipping())) {
            p7.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-389262395, p8, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.Content.<anonymous>.<anonymous>.<anonymous> (AiHostingWidget.kt:131)");
            }
            com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.WidgetContentCard-uFdPcIQ(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p7, -516034323, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$Content$1$1$2$1(this.$appName)), p7, 384, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
