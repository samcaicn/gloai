package com.yunke.helper.appwidget.glance.ui;
public final class QuickToolsWidget extends androidx.glance.appwidget.GlanceAppWidget {
    public static final int $stable;
    public static final com.yunke.helper.appwidget.glance.ui.QuickToolsWidget INSTANCE;

    static QuickToolsWidget()
    {
        com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.INSTANCE = new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget();
        return;
    }

    private QuickToolsWidget()
    {
        super(0, 1, 0);
        return;
    }

    private final void Content(androidx.glance.layout.ColumnScope p9, java.util.List p10, androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v5 = p11.startRestartGroup(1607091059);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1607091059, p12, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.Content (QuickToolsWidget.kt:88)");
        }
        androidx.glance.layout.ColumnKt.Column-K4GKKTE(p9.defaultWeight(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion)), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, -1760149315, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$Content$1(p10)), v5, 3072, 6);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v11_5 = v5.endRestartGroup();
        if (v11_5 != null) {
            v11_5.updateScope(new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$Content$2(this, p9, p10, p12));
            return;
        } else {
            return;
        }
    }

    private final void ToolCell(com.yunke.helper.appwidget.glance.data.WidgetQuickTool p8, androidx.glance.action.Action p9, androidx.glance.GlanceModifier p10, androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.glance.GlanceModifier v4_0 = p11.startRestartGroup(1226090814);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1226090814, p12, -1, "com.yunke.helper.appwidget.glance.ui.QuickToolsWidget.ToolCell (QuickToolsWidget.kt:121)");
        }
        com.yunke.helper.appwidget.glance.ui.QuickToolsWidget v1_2;
        com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$ToolCell$3 v0_1 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
        androidx.compose.runtime.ScopeUpdateScope v11_3 = androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.layout.SizeModifiersKt.fillMaxHeight(p10), v0_1.getCardBackground().getDay-0d7_KjU(), v0_1.getCardBackground().getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)));
        if (p9 == null) {
            v1_2 = v11_3;
        } else {
            com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$ToolCell$3 v0_6 = androidx.glance.action.ActionKt.clickable(v11_3, p9);
            if (v0_6 != null) {
                v1_2 = v0_6;
            }
        }
        androidx.glance.layout.BoxKt.Box(v1_2, androidx.glance.layout.Alignment.Companion.getCenter(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4_0, 249270816, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$ToolCell$2(p8)), v4_0, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v11_11 = v4_0.endRestartGroup();
        if (v11_11 != null) {
            v11_11.updateScope(new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$ToolCell$3(this, p8, p9, p10, p12));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$Content(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget p0, androidx.glance.layout.ColumnScope p1, java.util.List p2, androidx.compose.runtime.Composer p3, int p4)
    {
        p0.Content(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$ToolCell(com.yunke.helper.appwidget.glance.ui.QuickToolsWidget p0, com.yunke.helper.appwidget.glance.data.WidgetQuickTool p1, androidx.glance.action.Action p2, androidx.glance.GlanceModifier p3, androidx.compose.runtime.Composer p4, int p5)
    {
        p0.ToolCell(p1, p2, p3, p4, p5);
        return;
    }

    public Object provideGlance(android.content.Context p10, androidx.glance.GlanceId p11, kotlin.coroutines.Continuation p12)
    {
        String v11_2;
        if (!(p12 instanceof com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$1)) {
            v11_2 = new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$1(this, p12);
        } else {
            v11_2 = ((com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$1) p12);
            Object v0_2 = ((com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$1) p12).label;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$1) p12).label = (v0_2 - -2147483648);
            }
        }
        java.util.Iterator v12_1 = v11_2.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Pair v1_0 = v11_2.label;
        if (v1_0 == null) {
            int v4;
            kotlin.ResultKt.throwOnFailure(v12_1);
            java.util.Iterator v12_3 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.loadQuickTools();
            if (com.yunke.login.m1.b() != null) {
                v4 = 0;
            } else {
                v4 = 1;
            }
            java.util.Iterator v12_4;
            String v8 = com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.appDisplayName(p10);
            kotlin.Pair v1_3 = com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE;
            androidx.glance.action.Action v7 = v1_3.login(p10);
            androidx.glance.action.Action v5 = v1_3.home(p10);
            if (v12_3 == null) {
                v12_4 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v12_4 = v12_3.getTools();
                if (v12_4 == null) {
                }
            }
            java.util.ArrayList v6_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v12_4, 10));
            java.util.Iterator v12_5 = v12_4.iterator();
            while (v12_5.hasNext()) {
                kotlin.Pair v1_9 = ((com.yunke.helper.appwidget.glance.data.WidgetQuickTool) v12_5.next());
                v6_1.add(kotlin.TuplesKt.to(v1_9, com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE.toolAction(p10, v1_9)));
            }
            Object v10_2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1719576560, 1, new com.yunke.helper.appwidget.glance.ui.QuickToolsWidget$provideGlance$2(v4, v5, v6_1, v7, v8));
            v11_2.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.provideContent(this, v10_2, v11_2) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v12_1);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}
