package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$Content$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int $$dirty;
    final synthetic String $appName;
    final synthetic androidx.glance.action.Action $loginAction;
    final synthetic boolean $notLoggedIn;
    final synthetic boolean $running;
    final synthetic androidx.glance.action.Action $settingsAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot $snapshot;
    final synthetic androidx.glance.action.Action $tabAction;

    AiHostingWidget$Content$1(androidx.glance.action.Action p1, boolean p2, boolean p3, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p4, androidx.glance.action.Action p5, int p6, androidx.glance.action.Action p7, String p8)
    {
        this.$tabAction = p1;
        this.$running = p2;
        this.$notLoggedIn = p3;
        this.$snapshot = p4;
        this.$settingsAction = p5;
        this.$$dirty = p6;
        this.$loginAction = p7;
        this.$appName = p8;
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
                androidx.compose.runtime.ComposerKt.traceEventStart(-497949852, p13, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.Content.<anonymous> (AiHostingWidget.kt:110)");
            }
            int v0_5;
            int v13_4 = androidx.glance.action.ActionKt.clickable(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$getCARD_HEIGHT$p()), this.$tabAction);
            if (!this.$running) {
                v0_5 = 2131230908;
            } else {
                v0_5 = 2131230909;
            }
            androidx.glance.layout.BoxKt.Box(androidx.glance.BackgroundKt.background-l7F5y5Q(v13_4, androidx.glance.ImageKt.ImageProvider(v0_5), androidx.glance.layout.ContentScale.Companion.getFillBounds-Ae3V0ko()), 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(p12, -1051849018, 1, new com.yunke.helper.appwidget.glance.ui.AiHostingWidget$Content$1$1(this.$notLoggedIn, this.$snapshot, this.$running, this.$settingsAction, this.$$dirty, this.$loginAction, this.$appName)), p12, 384, 2);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
