package com.yunke.helper.appwidget.glance.ui;
public final class TodayOverviewWidget extends androidx.glance.appwidget.GlanceAppWidget {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget INSTANCE = None;
    private static final String TAG = "widgetBuild";

    static TodayOverviewWidget()
    {
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.INSTANCE = new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget();
        return;
    }

    private TodayOverviewWidget()
    {
        super(0, 1, 0);
        return;
    }

    private final void Content(com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p9, androidx.glance.action.Action p10, androidx.glance.action.Action p11, androidx.glance.action.Action p12, androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.glance.action.Action v5_0 = p13.startRestartGroup(-1414515460);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1414515460, p14, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.Content (TodayOverviewWidget.kt:117)");
        }
        androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5_0, -805530528, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$Content$1(p9, p10, p11, p12)), v5_0, 3072, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v13_4 = v5_0.endRestartGroup();
        if (v13_4 != null) {
            v13_4.updateScope(new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$Content$2(this, p9, p10, p11, p12, p14));
            return;
        } else {
            return;
        }
    }

    private final void MetricCell(long p8, String p10, androidx.glance.GlanceModifier p11, androidx.compose.runtime.Composer p12, int p13)
    {
        androidx.compose.runtime.ScopeUpdateScope v12_2;
        String v4_0 = p12.startRestartGroup(1535886966);
        if ((p13 & 14) != 0) {
            v12_2 = p13;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v12_1;
            if (!v4_0.changed(p8)) {
                v12_1 = 2;
            } else {
                v12_1 = 4;
            }
            v12_2 = (v12_1 | p13);
        }
        if ((p13 & 112) == 0) {
            com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget v1_2;
            if (!v4_0.changed(p10)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v12_2 |= v1_2;
        }
        if ((p13 & 896) == 0) {
            com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget v1_5;
            if (!v4_0.changed(p11)) {
                v1_5 = 128;
            } else {
                v1_5 = 256;
            }
            v12_2 |= v1_5;
        }
        if (((v12_2 & 731) == 146) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1535886966, v12_2, -1, "com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget.MetricCell (TodayOverviewWidget.kt:152)");
            }
            com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget v1_10 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
            androidx.glance.layout.BoxKt.Box(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(p11, androidx.compose.ui.unit.Dp.constructor-impl(((float) 55))), v1_10.getCardBackground().getDay-0d7_KjU(), v1_10.getCardBackground().getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), androidx.glance.layout.Alignment.Companion.getCenter(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4_0, -787588908, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$MetricCell$1(p8, p10, v12_2)), v4_0, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v12_9 = v4_0.endRestartGroup();
        if (v12_9 != null) {
            v12_9.updateScope(new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$MetricCell$2(this, p8, p10, p11, p13));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$Content(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget p0, com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot p1, androidx.glance.action.Action p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, androidx.compose.runtime.Composer p5, int p6)
    {
        p0.Content(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$MetricCell(com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget p0, long p1, String p3, androidx.glance.GlanceModifier p4, androidx.compose.runtime.Composer p5, int p6)
    {
        p0.MetricCell(p1, p3, p4, p5, p6);
        return;
    }

    public Object provideGlance(android.content.Context p14, androidx.glance.GlanceId p15, kotlin.coroutines.Continuation p16)
    {
        int v2_1;
        if (!(p16 instanceof com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$1)) {
            v2_1 = new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$1(this, p16);
        } else {
            v2_1 = ((com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$1) p16);
            androidx.glance.action.Action v3_2 = ((com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$1) p16).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$1) p16).label = (v3_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$1 v10 = v2_1;
        Object v0_1 = v10.result;
        Object v11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_2 = v10.label;
        if (v2_2 == 0) {
            int v2_5;
            kotlin.ResultKt.throwOnFailure(v0_1);
            com.yunke.util.j.a("widgetBuild", "overview build=20261112-r15-ai-hosting");
            com.yunke.helper.appwidget.glance.data.WidgetOverviewSnapshot v4_0 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.loadOverview();
            if (com.yunke.login.m1.b() != null) {
                v2_5 = 0;
            } else {
                v2_5 = 1;
            }
            Object v0_6 = com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE;
            Object v0_9 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1898373472, 1, new com.yunke.helper.appwidget.glance.ui.TodayOverviewWidget$provideGlance$2(p14, v2_5, v0_6.home(p14), v4_0, v0_6.todoList(p14), v0_6.wakeupList(p14), v0_6.reachList(p14), v0_6.login(p14), com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.appDisplayName(p14)));
            v10.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.provideContent(this, v0_9, v10) == v11) {
                return v11;
            }
        } else {
            if (v2_2 == 1) {
                kotlin.ResultKt.throwOnFailure(v0_1);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}
