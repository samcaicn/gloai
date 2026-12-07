package com.yunke.helper.appwidget.glance.ui;
final class AiHostingWidget$HostContent$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic int $$dirty;
    final synthetic boolean $running;
    final synthetic androidx.glance.action.Action $settingsAction;
    final synthetic com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot $snapshot;

    AiHostingWidget$HostContent$1$1(boolean p1, int p2, com.yunke.helper.appwidget.glance.data.WidgetHostingSnapshot p3, androidx.glance.action.Action p4)
    {
        this.$running = p1;
        this.$$dirty = p2;
        this.$snapshot = p3;
        this.$settingsAction = p4;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.glance.layout.ColumnScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.glance.layout.ColumnScope p12, androidx.compose.runtime.Composer p13, int p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "$this$Column");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2145517089, p14, -1, "com.yunke.helper.appwidget.glance.ui.AiHostingWidget.HostContent.<anonymous>.<anonymous> (AiHostingWidget.kt:164)");
        }
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget v2 = com.yunke.helper.appwidget.glance.ui.AiHostingWidget.INSTANCE;
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$StatusRow(v2, this.$running, p13, (((this.$$dirty >> 3) & 14) | 48));
        boolean v12_4 = androidx.glance.GlanceModifier.Companion;
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(v12_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 7))), p13, 0, 0);
        float v4_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622776132509787750));
        float v5_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622776132509787750));
        float v6_0 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
        StringBuilder v14_12 = this.$snapshot.getWorkTimeText();
        if (v14_12.length() == 0) {
            v14_12 = "--:-- - --:--";
        }
        int v13_17;
        String v1_2 = new StringBuilder();
        v1_2.append("工作时间");
        v1_2.append(v14_12);
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$InfoRow-z_eaty8(v2, 2131231279, v4_0, v5_0, v6_0, v1_2.toString(), this.$settingsAction, p13, 1838512);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(v12_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 9))), p13, 0, 0);
        float v4_1 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622044297570340045));
        float v5_1 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 11));
        float v6_1 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656));
        if (this.$snapshot.getIdleMinutes() <= 0) {
            v13_17 = 5;
        } else {
            v13_17 = this.$snapshot.getIdleMinutes();
        }
        StringBuilder v14_14 = new StringBuilder();
        v14_14.append("闲置");
        v14_14.append(v13_17);
        v14_14.append("分钟后自动执行");
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$InfoRow-z_eaty8(v2, 2131231273, v4_1, v5_1, v6_1, v14_14.toString(), this.$settingsAction, p13, 1838512);
        androidx.glance.layout.SpacerKt.Spacer(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(v12_4, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622663542519103488))), p13, 0, 0);
        com.yunke.helper.appwidget.glance.ui.AiHostingWidget.access$ToggleButton(v2, this.$running, p13, (((this.$$dirty >> 3) & 14) | 48));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }
}
