package com.yunke.helper.ui.floating;
final class ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1 a;

    static ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1()
    {
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.a = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1();
        return;
    }

    ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1()
    {
        super(2);
        return;
    }

    public static final synthetic void a(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.e(p0, p1);
        return;
    }

    public static final synthetic void b(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.h(p0, p1);
        return;
    }

    public static final synthetic void c(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.j(p0, p1);
        return;
    }

    private static final String d(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void e(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final String f(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void h(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final boolean i(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void j(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p53, int p54)
    {
        if (((p54 & 11) == 2) && (p53.getSkipping())) {
            p53.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1693733547, p54, -1, "com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt.lambda-1.<anonymous> (FloatingPanelDemoActivity.kt:48)");
            }
            p53.startReplaceableGroup(-492369756);
            int v2_4 = p53.rememberedValue();
            androidx.compose.runtime.Composer$Companion v25 = androidx.compose.runtime.Composer.Companion;
            if (v2_4 == v25.getEmpty()) {
                v2_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("点「显示面板」开始", 0, 2, 0);
                p53.updateRememberedValue(v2_4);
            }
            p53.endReplaceableGroup();
            int v2_10 = ((androidx.compose.runtime.MutableState) v2_4);
            p53.startReplaceableGroup(-492369756);
            Integer v4_4 = p53.rememberedValue();
            if (v4_4 == v25.getEmpty()) {
                v4_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                p53.updateRememberedValue(v4_4);
            }
            p53.endReplaceableGroup();
            Integer v4_7 = ((androidx.compose.runtime.MutableState) v4_4);
            p53.startReplaceableGroup(1157296644);
            androidx.compose.ui.platform.ViewConfiguration v7_4 = p53.changed(v2_10);
            androidx.compose.runtime.Composer v8_4 = p53.rememberedValue();
            if ((v7_4 != null) || (v8_4 == v25.getEmpty())) {
                v8_4 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$refresh$1$1(v2_10);
                p53.updateRememberedValue(v8_4);
            }
            p53.endReplaceableGroup();
            androidx.compose.runtime.Composer v8_8 = ((kotlin.jvm.functions.Function1) v8_4);
            androidx.compose.ui.platform.ViewConfiguration v7_9 = androidx.compose.ui.Modifier.Companion;
            int v11_11 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_9, 0, 1, 0), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 24)));
            int v12_10 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v14_5 = v12_10.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            androidx.compose.ui.Alignment$Companion v26 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v15_8 = v26.getCenterHorizontally();
            p53.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v1_22 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v14_5, v15_8, p53, 54);
            p53.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v15_11 = ((androidx.compose.ui.unit.Density) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v3_2 = ((androidx.compose.ui.unit.LayoutDirection) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v27 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.unit.LayoutDirection v6_0 = v27.getConstructor();
            int v11_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_11);
            if (p53.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p53.startReusableNode();
            if (!p53.getInserting()) {
                p53.useNode();
            } else {
                p53.createNode(v6_0);
            }
            p53.disableReusing();
            androidx.compose.ui.unit.LayoutDirection v6_1 = androidx.compose.runtime.Updater.constructor-impl(p53);
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_22, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v15_11, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_2, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v5_2, v27.getSetViewConfiguration());
            p53.enableReusing();
            v11_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p53)), p53, Integer.valueOf(0));
            p53.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.Arrangement v33 = v12_10;
            androidx.compose.runtime.MutableState v44 = v2_10;
            kotlin.jvm.functions.Function1 v47 = v8_8;
            androidx.compose.ui.Modifier$Companion v48 = v7_9;
            androidx.compose.runtime.MutableState v45_0 = v4_7;
            androidx.compose.material.TextKt.Text--4IGK_g("悬浮面板框架 Demo", 0, com.yunke.helper.compose.theme.AppColors.a.A3(), androidx.compose.ui.unit.TextUnitKt.getSp(18), 0, androidx.compose.ui.text.font.FontWeight.Companion.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p53, 200070, 0, 131026);
            boolean v0_2 = p53;
            p53.startReplaceableGroup(1157296644);
            androidx.compose.runtime.Composer v8_1 = v47;
            int v2_5 = p53.changed(v8_1);
            kotlin.jvm.functions.Function0 v3_4 = p53.rememberedValue();
            if ((v2_5 != 0) || (v3_4 == v25.getEmpty())) {
                v3_4 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$1$1(v8_1);
                p53.updateRememberedValue(v3_4);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("显示面板", ((kotlin.jvm.functions.Function0) v3_4), p53, 6);
            p53.startReplaceableGroup(1157296644);
            int v2_8 = v44;
            kotlin.jvm.functions.Function0 v3_7 = p53.changed(v2_8);
            int v5_7 = p53.rememberedValue();
            if ((v3_7 != null) || (v5_7 == v25.getEmpty())) {
                v5_7 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$2$1(v2_8);
                p53.updateRememberedValue(v5_7);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("第二面板（Phase 5 通用性验收）", ((kotlin.jvm.functions.Function0) v5_7), p53, 6);
            p53.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v3_10 = p53.changed(v2_8);
            int v5_11 = p53.rememberedValue();
            if ((v3_10 != null) || (v5_11 == v25.getEmpty())) {
                v5_11 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$3$1(v2_8);
                p53.updateRememberedValue(v5_11);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("AI 话术面板（Phase 3）", ((kotlin.jvm.functions.Function0) v5_11), p53, 6);
            p53.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v3_13 = p53.changed(v2_8);
            int v5_14 = p53.rememberedValue();
            if ((v3_13 != null) || (v5_14 == v25.getEmpty())) {
                v5_14 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$4$1(v2_8);
                p53.updateRememberedValue(v5_14);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("辅助回复 Phase1（状态机日志）", ((kotlin.jvm.functions.Function0) v5_14), p53, 6);
            p53.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v3_16 = p53.changed(v2_8);
            int v5_17 = p53.rememberedValue();
            if ((v3_16 != null) || (v5_17 == v25.getEmpty())) {
                v5_17 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$5$1(v2_8);
                p53.updateRememberedValue(v5_17);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("辅助回复 ✕ 结束", ((kotlin.jvm.functions.Function0) v5_17), p53, 6);
            p53.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v3_19 = v45_0;
            int v5_20 = p53.changed(v3_19);
            androidx.compose.ui.unit.LayoutDirection v6_3 = p53.rememberedValue();
            if ((v5_20 != 0) || (v6_3 == v25.getEmpty())) {
                v6_3 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$6$1(v3_19);
                p53.updateRememberedValue(v6_3);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("辅助回复面板·UI 预览（P5-1 样张）", ((kotlin.jvm.functions.Function0) v6_3), p53, 6);
            p53.startReplaceableGroup(-492369756);
            int v5_24 = p53.rememberedValue();
            if (v5_24 == v25.getEmpty()) {
                v5_24 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("NORMAL", 0, 2, 0);
                p53.updateRememberedValue(v5_24);
            }
            p53.endReplaceableGroup();
            int v5_26 = ((androidx.compose.runtime.MutableState) v5_24);
            androidx.compose.ui.unit.LayoutDirection v6_8 = com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.f(v5_26);
            androidx.compose.foundation.layout.ColumnScopeInstance v9_5 = new StringBuilder();
            v9_5.append("Mock 模式：");
            v9_5.append(v6_8);
            v9_5.append("（点击切换并重开 AITalk）");
            androidx.compose.ui.unit.LayoutDirection v6_10 = v9_5.toString();
            p53.startReplaceableGroup(511388516);
            androidx.compose.foundation.layout.ColumnScopeInstance v9_8 = (v0_2.changed(v5_26) | v0_2.changed(v2_8));
            androidx.compose.ui.Modifier$Companion v10_2 = p53.rememberedValue();
            if ((v9_8 != null) || (v10_2 == v25.getEmpty())) {
                v10_2 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$7$1(v5_26, v2_8);
                p53.updateRememberedValue(v10_2);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton(v6_10, ((kotlin.jvm.functions.Function0) v10_2), p53, 0);
            p53.startReplaceableGroup(1157296644);
            androidx.compose.ui.unit.LayoutDirection v6_11 = p53.changed(v8_1);
            androidx.compose.foundation.layout.ColumnScopeInstance v9_10 = p53.rememberedValue();
            if ((v6_11 != null) || (v9_10 == v25.getEmpty())) {
                v9_10 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$8$1(v8_1);
                p53.updateRememberedValue(v9_10);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("轻关（hide，组合树保留）", ((kotlin.jvm.functions.Function0) v9_10), p53, 6);
            p53.startReplaceableGroup(1157296644);
            androidx.compose.ui.unit.LayoutDirection v6_15 = p53.changed(v8_1);
            androidx.compose.foundation.layout.ColumnScopeInstance v9_13 = p53.rememberedValue();
            if ((v6_15 != null) || (v9_13 == v25.getEmpty())) {
                v9_13 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$9$1(v8_1);
                p53.updateRememberedValue(v9_13);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("重开（零成本复显）", ((kotlin.jvm.functions.Function0) v9_13), p53, 6);
            p53.startReplaceableGroup(1157296644);
            androidx.compose.ui.unit.LayoutDirection v6_18 = p53.changed(v8_1);
            androidx.compose.foundation.layout.ColumnScopeInstance v9_16 = p53.rememberedValue();
            if ((v6_18 != null) || (v9_16 == v25.getEmpty())) {
                v9_16 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$1$10$1(v8_1);
                p53.updateRememberedValue(v9_16);
            }
            p53.endReplaceableGroup();
            com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("彻底销毁（VM/协程全释放）", ((kotlin.jvm.functions.Function0) v9_16), p53, 6);
            androidx.compose.runtime.MutableState v36_1 = v3_19;
            androidx.compose.material.TextKt.Text--4IGK_g(com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.d(v2_8), 0, androidx.compose.ui.graphics.ColorKt.Color(4284252605), androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p53, 3456, 0, 131058);
            p53.endReplaceableGroup();
            p53.endNode();
            p53.endReplaceableGroup();
            p53.endReplaceableGroup();
            if (com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1.i(v36_1)) {
                androidx.compose.ui.Modifier$Companion v10_7 = v48;
                androidx.compose.ui.Modifier v1_13 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v10_7, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0);
                p53.startReplaceableGroup(-483455358);
                kotlin.jvm.functions.Function0 v3_24 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v33.getTop(), v26.getStart(), p53, 0);
                p53.startReplaceableGroup(-1323940314);
                Integer v4_12 = ((androidx.compose.ui.unit.Density) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.unit.LayoutDirection v6_25 = ((androidx.compose.ui.unit.LayoutDirection) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v7_7 = ((androidx.compose.ui.platform.ViewConfiguration) p53.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v8_5 = v27.getConstructor();
                androidx.compose.ui.Modifier v1_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_13);
                if (p53.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p53.startReusableNode();
                if (!p53.getInserting()) {
                    p53.useNode();
                } else {
                    p53.createNode(v8_5);
                }
                p53.disableReusing();
                androidx.compose.runtime.Composer v8_6 = androidx.compose.runtime.Updater.constructor-impl(p53);
                androidx.compose.runtime.Updater.set-impl(v8_6, v3_24, v27.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v8_6, v4_12, v27.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v8_6, v6_25, v27.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v8_6, v7_7, v27.getSetViewConfiguration());
                p53.enableReusing();
                v1_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p53)), p53, Integer.valueOf(0));
                p53.startReplaceableGroup(2058660585);
                p53.startReplaceableGroup(1157296644);
                androidx.compose.ui.Modifier v15_5 = v36_1;
                androidx.compose.ui.Modifier v1_16 = p53.changed(v15_5);
                kotlin.jvm.functions.Function0 v3_30 = p53.rememberedValue();
                if ((v1_16 != null) || (v3_30 == v25.getEmpty())) {
                    v3_30 = new com.yunke.helper.ui.floating.ComposableSingletons$FloatingPanelDemoActivityKt$lambda-1$1$2$1$1(v15_5);
                    p53.updateRememberedValue(v3_30);
                }
                p53.endReplaceableGroup();
                com.yunke.helper.ui.floating.FloatingPanelDemoActivityKt.access$DemoActivityButton("← 关闭预览", ((kotlin.jvm.functions.Function0) v3_30), p53, 6);
                com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.AssistPanelPreviewGallery(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v10_7, 1065353216, 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, p53, 0, 1), 0, 0, 0, 14, 0), p53, 0, 0);
                p53.endReplaceableGroup();
                p53.endNode();
                p53.endReplaceableGroup();
                p53.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
