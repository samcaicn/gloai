package com.yunke.helper.appwidget.glance.ui;
public final class TodayTodoWidget extends androidx.glance.appwidget.GlanceAppWidget {
    public static final int $stable = 0;
    public static final com.yunke.helper.appwidget.glance.ui.TodayTodoWidget INSTANCE = None;
    private static final String TAG = "widgetBuild";

    static TodayTodoWidget()
    {
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.INSTANCE = new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget();
        return;
    }

    private TodayTodoWidget()
    {
        super(0, 1, 0);
        return;
    }

    private final void Content(com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p14, int p15, java.util.Map p16, androidx.glance.action.Action p17, androidx.glance.action.Action p18, androidx.compose.runtime.Composer p19, int p20)
    {
        int v12;
        androidx.compose.runtime.Composer v4 = p19.startRestartGroup(839542748);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v12 = p20;
        } else {
            v12 = p20;
            androidx.compose.runtime.ComposerKt.traceEventStart(839542748, p20, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.Content (TodayTodoWidget.kt:128)");
        }
        com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$Content$1 v3 = new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$Content$1;
        v3(p14, p15, p16, p17, p18);
        androidx.glance.appwidget.lazy.LazyListKt.LazyColumn-EiNPFjs(0, 0, v3, v4, 0, 3);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_2 = v4.endRestartGroup();
        if (v0_2 != null) {
            v0_2.updateScope(new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$Content$2(this, p14, p15, p16, p17, p18, v12));
            return;
        } else {
            return;
        }
    }

    private final void TodoRow(com.yunke.helper.appwidget.glance.data.WidgetTodoItem p21, androidx.glance.action.Action p22, androidx.glance.action.Action p23, androidx.glance.action.Action p24, androidx.compose.runtime.Composer p25, int p26)
    {
        int v12;
        androidx.compose.runtime.Composer v5 = p25.startRestartGroup(2073376513);
        if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            v12 = p26;
        } else {
            v12 = p26;
            androidx.compose.runtime.ComposerKt.traceEventStart(2073376513, p26, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.TodoRow (TodayTodoWidget.kt:172)");
        }
        androidx.compose.runtime.ScopeUpdateScope v0_2;
        if (!p21.getPending()) {
            v0_2 = p24;
        } else {
            v0_2 = p23;
        }
        boolean v1_3 = androidx.glance.layout.SizeModifiersKt.height-3ABfNKs(androidx.glance.layout.SizeModifiersKt.fillMaxWidth(androidx.glance.GlanceModifier.Companion), androidx.compose.ui.unit.Dp.constructor-impl(((float) 48)));
        if (p22 != null) {
            v0_2 = p22;
        }
        if (v0_2 != null) {
            androidx.compose.runtime.ScopeUpdateScope v0_3 = androidx.glance.action.ActionKt.clickable(v1_3, v0_2);
            if (v0_3 != null) {
                v1_3 = v0_3;
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v0_4 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
        androidx.glance.layout.RowKt.Row-lMAjyxE(androidx.glance.layout.PaddingKt.padding-qDBjuR0$default(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(v1_3, v0_4.getCardBackground().getDay-0d7_KjU(), v0_4.getCardBackground().getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4620130267728707584)), 0, 10, 0), 0, androidx.glance.layout.Alignment.Companion.getCenterVertically-mnfRV0w(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, 1807015525, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$TodoRow$2(p21)), v5, 3072, 2);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_15 = v5.endRestartGroup();
        if (v0_15 != null) {
            v0_15.updateScope(new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$TodoRow$3(this, p21, p22, p23, p24, v12));
            return;
        } else {
            return;
        }
    }

    private final void TypeIcon(boolean p8, androidx.compose.runtime.Composer p9, int p10)
    {
        boolean v9_2;
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(1634044255);
        if ((p10 & 14) != 0) {
            v9_2 = p10;
        } else {
            boolean v9_1;
            if (!v4.changed(p8)) {
                v9_1 = 2;
            } else {
                v9_1 = 4;
            }
            v9_2 = (v9_1 | p10);
        }
        if (((v9_2 & 11) == 2) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1634044255, p10, -1, "com.yunke.helper.appwidget.glance.ui.TodayTodoWidget.TypeIcon (TodayTodoWidget.kt:225)");
            }
            boolean v9_8;
            boolean v9_7 = com.yunke.helper.appwidget.glance.ui.WidgetPalette.INSTANCE;
            if (!p8) {
                v9_8 = v9_7.getCalendarBg();
            } else {
                v9_8 = v9_7.getRedBg();
            }
            androidx.glance.layout.BoxKt.Box(androidx.glance.appwidget.CornerRadiusKt.cornerRadius-3ABfNKs(androidx.glance.appwidget.BackgroundKt.background-WkMS-hQ(androidx.glance.layout.SizeModifiersKt.size-3ABfNKs(androidx.glance.GlanceModifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), v9_8.getDay-0d7_KjU(), v9_8.getNight-0d7_KjU()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 7))), androidx.glance.layout.Alignment.Companion.getCenter(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, -1770489279, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$TypeIcon$1(p8)), v4, ((androidx.glance.layout.Alignment.$stable << 3) | 384), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v9_17 = v4.endRestartGroup();
        if (v9_17) {
            v9_17.updateScope(new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$TypeIcon$2(this, p8, p10));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$Content(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget p0, com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot p1, int p2, java.util.Map p3, androidx.glance.action.Action p4, androidx.glance.action.Action p5, androidx.compose.runtime.Composer p6, int p7)
    {
        p0.Content(p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic void access$TodoRow(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget p0, com.yunke.helper.appwidget.glance.data.WidgetTodoItem p1, androidx.glance.action.Action p2, androidx.glance.action.Action p3, androidx.glance.action.Action p4, androidx.compose.runtime.Composer p5, int p6)
    {
        p0.TodoRow(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$TypeIcon(com.yunke.helper.appwidget.glance.ui.TodayTodoWidget p0, boolean p1, androidx.compose.runtime.Composer p2, int p3)
    {
        p0.TypeIcon(p1, p2, p3);
        return;
    }

    public Object provideGlance(android.content.Context p13, androidx.glance.GlanceId p14, kotlin.coroutines.Continuation p15)
    {
        String v14_3;
        if (!(p15 instanceof com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$1)) {
            v14_3 = new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$1(this, p15);
        } else {
            v14_3 = ((com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$1) p15);
            Object v0_2 = ((com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$1) p15).label;
            if ((v0_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$1) p15).label = (v0_2 - -2147483648);
            }
        }
        com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v15_1 = v14_3.result;
        Object v0_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v1_0 = v14_3.label;
        if (v1_0 == null) {
            int v6;
            kotlin.ResultKt.throwOnFailure(v15_1);
            com.yunke.util.j.a("widgetBuild", "build=20261112-r15-ai-hosting");
            com.yunke.helper.appwidget.glance.data.WidgetTodoSnapshot v5 = com.yunke.helper.appwidget.glance.data.WidgetSnapshotStore.INSTANCE.loadTodo();
            if (com.yunke.login.m1.b() != null) {
                v6 = 0;
            } else {
                v6 = 1;
            }
            int v4;
            if (v5 == null) {
                v4 = 0;
            } else {
                com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v15_5 = v5.getItems();
                if ((v15_5 == null) || ((v15_5.isEmpty() ^ int v2_0) != 1)) {
                } else {
                    v4 = 1;
                }
            }
            com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v15_9;
            String v11 = com.yunke.helper.appwidget.glance.ui.WidgetUiCommonKt.appDisplayName(p13);
            androidx.glance.action.Action v10 = com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE.login(p13);
            if (v5 == null) {
                v15_9 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v15_9 = v5.getItems();
                if (v15_9 == null) {
                }
            }
            java.util.LinkedHashMap v8_1 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v15_9, 10)), 16));
            com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v15_10 = v15_9.iterator();
            while (v15_10.hasNext()) {
                Object v1_10 = ((com.yunke.helper.appwidget.glance.data.WidgetTodoItem) v15_10.next());
                Object v1_13 = kotlin.TuplesKt.to(v1_10.getTaskKey(), com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE.taskDetail(p13, v1_10.getTaskKey()));
                v8_1.put(v1_13.getFirst(), v1_13.getSecond());
            }
            com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks v15_11 = com.yunke.helper.appwidget.glance.ui.WidgetDeepLinks.INSTANCE;
            Object v13_6 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1109964538, 1, new com.yunke.helper.appwidget.glance.ui.TodayTodoWidget$provideGlance$2(v4, v5, v6, v15_11.todoList(p13), v8_1, v15_11.pendingList(p13), v10, v11));
            v14_3.label = 1;
            if (androidx.glance.appwidget.GlanceAppWidgetKt.provideContent(this, v13_6, v14_3) == v0_1) {
                return v0_1;
            }
        } else {
            if (v1_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v15_1);
            } else {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        throw new kotlin.KotlinNothingValueException();
    }
}
