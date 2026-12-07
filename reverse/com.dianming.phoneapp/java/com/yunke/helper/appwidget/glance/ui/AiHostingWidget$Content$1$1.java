package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$Content$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic boolean $running;
    final synthetic androidx.glance.action.Action $settingsAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot $snapshot;

    AiHostingWidget$Content$1$1(boolean p1, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p2, boolean p3, androidx.glance.action.Action p4, int p5, androidx.glance.action.Action p6, String p7)
    {
        this.$notLoggedIn = p1;
        this.$snapshot = p2;
        this.$running = p3;
        this.$settingsAction = p4;
        this.$$dirty = p5;
        this.$loginAction = p6;
        this.$appName = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p14, int p15)
    {
        if (((p15 & 11) == 2) && (p14.getSkipping())) {
            p14.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1051849018, p15, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.Content.<anonymous>.<anonymous> (AiHostingWidget.kt:121)");
            }
            if (!this.$notLoggedIn) {
                if (this.$snapshot != null) {
                    p14.startReplaceableGroup(-248295851);
                    com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$HostContent(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, this.$snapshot, this.$running, this.$settingsAction, p14, ((this.$$dirty & 14) | 3584));
                    p14.endReplaceableGroup();
                } else {
                    p14.startReplaceableGroup(-248296207);
                    androidx.glance.layout.BoxKt.Box(androidx.glance.layout.SizeModifiersKt.fillMaxSize(androidx.glance.GlanceModifier.Companion), androidx.glance.layout.Alignment.Companion.getCenter(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p14, -389262395, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$Content$1$1$2(this.$appName)), p14, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
                    p14.endReplaceableGroup();
                }
            } else {
                p14.startReplaceableGroup(-248296596);
                androidx.glance.layout.BoxKt.Box(androidx.glance.layout.SizeModifiersKt.fillMaxSize(androidx.glance.GlanceModifier.Companion), androidx.glance.layout.Alignment.Companion.getCenter(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p14, 2092699932, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$Content$1$1$1(this.$loginAction, this.$appName, this.$$dirty)), p14, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
                p14.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
