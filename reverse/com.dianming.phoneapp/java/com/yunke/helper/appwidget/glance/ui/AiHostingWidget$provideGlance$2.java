package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$provideGlance$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic android.content.Context $appContext;

    AiHostingWidget$provideGlance$2(android.content.Context p1)
    {
        this.$appContext = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p10, int p11)
    {
        if (((p11 & 11) == 2) && (p10.getSkipping())) {
            p10.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1332645520, p11, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.provideGlance.<anonymous> (AiHostingWidget.kt:79)");
            }
            String v11_3;
            String v11_1 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE;
            v11_1.noteRendered();
            com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot v1_2 = v11_1.loadHosting();
            if (com.yunke.login.m1.b() != null) {
                v11_3 = 0;
            } else {
                v11_3 = 1;
            }
            int v2_1 = v11_3;
            String v11_4 = this.$appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_4, "appContext");
            String v11_5 = com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.appDisplayName(v11_4);
            androidx.glance.action.Action v4_0 = com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE;
            androidx.glance.action.Action v5_0 = this.$appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_0, "appContext");
            androidx.glance.action.Action v5_1 = v4_0.login(v5_0);
            androidx.glance.action.Action v6_0 = this.$appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "appContext");
            androidx.glance.action.Action v6_1 = v4_0.hostingTab(v6_0);
            androidx.compose.runtime.Composer v7_0 = this.$appContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "appContext");
            com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$Content(com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE, v1_2, v2_1, v11_5, v5_1, v6_1, v4_0.hostingSettings(v7_0), p10, 1871872);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
