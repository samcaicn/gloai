package com.yunke.helper.ui.newMain.screen;
final class NewBottomBarKt$NewBottomBar$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.screen.NewMainTab a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;
    final synthetic boolean d;

    NewBottomBarKt$NewBottomBar$1(com.yunke.helper.ui.newMain.screen.NewMainTab p1, kotlin.jvm.functions.Function1 p2, int p3, boolean p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        super(3);
        return;
    }

    private static final boolean a(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final float b(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((androidx.compose.foundation.layout.BoxWithConstraintsScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.layout.BoxWithConstraintsScope p73, androidx.compose.runtime.Composer p74, int p75)
    {
        long v3_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p73, "$this$BoxWithConstraints");
        if ((p75 & 14) != 0) {
            v3_6 = p75;
        } else {
            long v3_4;
            if (!p74.changed(p73)) {
                v3_4 = 2;
            } else {
                v3_4 = 4;
            }
            v3_6 = (v3_4 | p75);
        }
        if (((v3_6 & 91) == 18) && (p74.getSkipping())) {
            p74.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1467992429, p75, -1, "com.yunke.helper.ui.newMain.screen.NewBottomBar.<anonymous> (NewBottomBar.kt:72)");
            }
            androidx.compose.ui.text.style.TextAlign v13_0 = androidx.compose.ui.unit.Dp.constructor-impl((p73.getMaxWidth-D9Ej5fM() * 1045220557));
            float v26 = (p73.getMaxWidth-D9Ej5fM() / 1136361472);
            kotlin.jvm.functions.Function1 v15_0 = androidx.compose.ui.Modifier.Companion;
            int v16_3 = androidx.compose.ui.Alignment.Companion;
            int v75_1 = 0;
            long v14_2 = 1;
            int v0_9 = 0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230968, p74, 0), 0, androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(p73.align(v15_0, v16_3.getBottomCenter()), 0, 1, 0), 1081909679, 0, 2, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, p74, 24632, 104);
            int v8_7 = p74;
            String v1_36 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(p73.align(v15_0, v16_3.getBottomCenter()), int v12_14, 1, v0_9), v13_0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, 2, 0);
            androidx.compose.ui.Modifier v2_31 = v16_3.getCenterVertically();
            androidx.compose.ui.text.style.TextAlign v13_2 = this.a;
            kotlin.jvm.functions.Function1 v15_1 = this.b;
            int v9_13 = this.d;
            p74.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v2_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_31, p74, 48);
            p74.startReplaceableGroup(-1323940314);
            com.yunke.helper.compose.theme.AppColors v4_2 = ((androidx.compose.ui.unit.Density) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v5_2 = ((androidx.compose.ui.unit.LayoutDirection) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v3_5 = v7_0.getConstructor();
            String v1_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_36);
            if (p74.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p74.startReusableNode();
            if (!p74.getInserting()) {
                p74.useNode();
            } else {
                p74.createNode(v3_5);
            }
            p74.disableReusing();
            long v3_7 = androidx.compose.runtime.Updater.constructor-impl(p74);
            androidx.compose.runtime.Updater.set-impl(v3_7, v2_0, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_7, v4_2, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_7, v5_2, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_7, v6_2, v7_0.getSetViewConfiguration());
            p74.enableReusing();
            v1_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_7)), v8_7, Integer.valueOf(0));
            p74.startReplaceableGroup(2058660585);
            int v17_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            p74.startReplaceableGroup(-1894780097);
            String v1_3 = com.yunke.helper.ui.newMain.screen.NewMainTab.values();
            androidx.compose.ui.Modifier v2_6 = v1_3.length;
            long v3_10 = 0;
            while (v3_10 < v2_6) {
                int v18_0;
                com.yunke.helper.compose.theme.AppColors v4_4 = v1_3[v3_10];
                if (v4_4 != v13_2) {
                    v18_0 = v75_1;
                } else {
                    v18_0 = v14_2;
                }
                v8_7.startReplaceableGroup(-492369756);
                long v5_4 = v8_7.rememberedValue();
                int v19_0 = androidx.compose.runtime.Composer.Companion;
                if (v5_4 == v19_0.getEmpty()) {
                    v5_4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource();
                    v8_7.updateRememberedValue(v5_4);
                }
                int v7_3;
                v8_7.endReplaceableGroup();
                long v5_5 = ((androidx.compose.foundation.interaction.MutableInteractionSource) v5_4);
                if (!com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$1.a(androidx.compose.foundation.interaction.PressInteractionKt.collectIsPressedAsState(v5_5, v8_7, 6))) {
                    v7_3 = 1065353216;
                } else {
                    v7_3 = 1063675494;
                }
                int v28_0 = v5_5;
                int v37 = v2_6;
                com.yunke.helper.ui.newMain.screen.NewMainTab[] v36 = v1_3;
                int v38 = v3_10;
                long v10_5 = v4_4;
                androidx.compose.runtime.Composer v22_1 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(v7_3, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, v75_1, v0_9, 6, v0_9), 0, "tabContentScale", 0, p74, 3120, 20);
                androidx.compose.ui.Modifier v2_9 = androidx.compose.ui.Modifier.Companion;
                String v1_5 = v17_0;
                androidx.compose.foundation.layout.RowScopeInstance v39 = v1_5;
                int v27_0 = androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.foundation.layout.RowScope.weight$default(v1_5, v2_9, 1065353216, 0, 2, 0), 0, v14_2, v0_9);
                p74.startReplaceableGroup(511388516);
                String v1_9 = (p74.changed(v15_1) | p74.changed(v10_5));
                long v3_17 = p74.rememberedValue();
                if ((v1_9 != null) || (v3_17 == v19_0.getEmpty())) {
                    v3_17 = new com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$1$1$1$1$1(v15_1, v10_5);
                    p74.updateRememberedValue(v3_17);
                }
                p74.endReplaceableGroup();
                String v1_11 = androidx.compose.foundation.ClickableKt.clickable-O2vRcR0$default(v27_0, v28_0, 0, 0, 0, 0, ((kotlin.jvm.functions.Function0) v3_17), 28, 0);
                long v3_20 = androidx.compose.ui.Alignment.Companion;
                com.yunke.helper.compose.theme.AppColors v4_8 = v3_20.getCenter();
                p74.startReplaceableGroup(733328855);
                com.yunke.helper.compose.theme.AppColors v4_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_8, 0, p74, 6);
                p74.startReplaceableGroup(-1323940314);
                int v6_11 = ((androidx.compose.ui.unit.Density) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v7_7 = ((androidx.compose.ui.unit.LayoutDirection) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v12_5 = ((androidx.compose.ui.platform.ViewConfiguration) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v19_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
                long v5_10 = v19_1.getConstructor();
                String v1_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_11);
                if (p74.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p74.startReusableNode();
                if (!p74.getInserting()) {
                    p74.useNode();
                } else {
                    p74.createNode(v5_10);
                }
                int v27_1;
                int v32_1;
                int v28_2;
                kotlin.jvm.functions.Function1 v33_2;
                int v0_8;
                com.yunke.helper.ui.newMain.screen.NewMainTab v29_2;
                p74.disableReusing();
                long v5_11 = androidx.compose.runtime.Updater.constructor-impl(p74);
                androidx.compose.runtime.Updater.set-impl(v5_11, v4_9, v19_1.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v5_11, v6_11, v19_1.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v5_11, v7_7, v19_1.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v5_11, v12_5, v19_1.getSetViewConfiguration());
                p74.enableReusing();
                v1_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p74)), p74, Integer.valueOf(0));
                p74.startReplaceableGroup(2058660585);
                if (v10_5 != com.yunke.helper.ui.newMain.screen.NewMainTab.f) {
                    v0_8 = v9_13;
                    p74.startReplaceableGroup(1120256086);
                    int v16_2 = com.yunke.helper.compose.theme.AppDimensions.a;
                    String v1_17 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_9, 0, v14_2, 0), v16_2.K7());
                    com.yunke.helper.compose.theme.AppColors v4_13 = v3_20.getCenter();
                    p74.startReplaceableGroup(733328855);
                    com.yunke.helper.compose.theme.AppColors v4_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_13, 0, p74, 6);
                    p74.startReplaceableGroup(-1323940314);
                    long v5_16 = ((androidx.compose.ui.unit.Density) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    int v6_17 = ((androidx.compose.ui.unit.LayoutDirection) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    int v7_10 = ((androidx.compose.ui.platform.ViewConfiguration) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    int v9_0 = v19_1.getConstructor();
                    String v1_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_17);
                    if (p74.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    p74.startReusableNode();
                    if (!p74.getInserting()) {
                        p74.useNode();
                    } else {
                        p74.createNode(v9_0);
                    }
                    p74.disableReusing();
                    int v9_1 = androidx.compose.runtime.Updater.constructor-impl(p74);
                    androidx.compose.runtime.Updater.set-impl(v9_1, v4_14, v19_1.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v9_1, v5_16, v19_1.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v9_1, v6_17, v19_1.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v9_1, v7_10, v19_1.getSetViewConfiguration());
                    p74.enableReusing();
                    v1_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p74)), p74, Integer.valueOf(0));
                    p74.startReplaceableGroup(2058660585);
                    p74.startReplaceableGroup(318976128);
                    if (v18_0 != 0) {
                        androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_9, 0, v14_2, 0), com.yunke.helper.compose.theme.AppColors.a.L0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50)), p74, 0);
                    }
                    p74.endReplaceableGroup();
                    long v3_24 = v3_20.getCenterHorizontally();
                    p74.startReplaceableGroup(-483455358);
                    long v3_26 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v3_24, p74, 48);
                    p74.startReplaceableGroup(-1323940314);
                    int v6_21 = ((androidx.compose.ui.unit.Density) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    int v7_15 = ((androidx.compose.ui.unit.LayoutDirection) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    int v9_4 = ((androidx.compose.ui.platform.ViewConfiguration) p74.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    String v1_21 = v19_1.getConstructor();
                    com.yunke.helper.compose.theme.AppColors v4_26 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_9);
                    if (p74.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    p74.startReusableNode();
                    if (!p74.getInserting()) {
                        p74.useNode();
                    } else {
                        p74.createNode(v1_21);
                    }
                    String v1_25;
                    p74.disableReusing();
                    String v1_22 = androidx.compose.runtime.Updater.constructor-impl(p74);
                    androidx.compose.runtime.Updater.set-impl(v1_22, v3_26, v19_1.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v1_22, v6_21, v19_1.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v1_22, v7_15, v19_1.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v1_22, v9_4, v19_1.getSetViewConfiguration());
                    p74.enableReusing();
                    v4_26.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p74)), p74, Integer.valueOf(0));
                    p74.startReplaceableGroup(2058660585);
                    if (v18_0 == 0) {
                        v1_25 = v10_5.d();
                    } else {
                        v1_25 = v10_5.c();
                    }
                    androidx.compose.ui.text.TextStyle v40_0;
                    int v23_1 = v10_5;
                    int v11_1 = v2_9;
                    v27_1 = 0;
                    androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v1_25, p74, 0), v10_5.e(), androidx.compose.ui.draw.ScaleKt.scale(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_9, v16_2.I7()), com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$1.b(v22_1)), 0, 0, 0, 0, p74, 8, 120);
                    String v1_27 = v23_1.e();
                    androidx.compose.ui.Modifier v2_17 = androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk();
                    long v3_36 = androidx.compose.ui.draw.ScaleKt.scale(v11_1, com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$1.b(v22_1));
                    if (v18_0 == 0) {
                        v40_0 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.A3(), v16_2.M7(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
                    } else {
                        long v5_28 = com.yunke.helper.compose.theme.AppColors.a;
                        v40_0 = new androidx.compose.ui.text.TextStyle(androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v5_28.K0()), androidx.compose.ui.graphics.Color.box-impl(v5_28.J0())})), 0, 0, 0, 14, 0), 0, v16_2.M7(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0);
                    }
                    v32_1 = 0;
                    v33_2 = v15_1;
                    v29_2 = v13_2;
                    v28_2 = v14_2;
                    androidx.compose.material.TextKt.Text--4IGK_g(v1_27, v3_36, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v2_17), 0, 0, 0, 0, 0, 0, v40_0, p74, 0, 0, 65020);
                    p74.endReplaceableGroup();
                    p74.endNode();
                    p74.endReplaceableGroup();
                    p74.endReplaceableGroup();
                    p74.endReplaceableGroup();
                    p74.endNode();
                    p74.endReplaceableGroup();
                    p74.endReplaceableGroup();
                    p74.endReplaceableGroup();
                } else {
                    com.yunke.helper.compose.theme.AppColors v4_34;
                    p74.startReplaceableGroup(1120254723);
                    if (v9_13 == 0) {
                        v4_34 = 2131231816;
                    } else {
                        v4_34 = 2131231817;
                    }
                    androidx.compose.ui.Modifier v2_20 = com.yunke.helper.compose.theme.AppDimensions.a;
                    v0_8 = v9_13;
                    androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v4_34, p74, 0), v10_5.e(), androidx.compose.ui.draw.ScaleKt.scale(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v2_9, v3_20.getTopCenter()), 0, androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((- v2_20.H7())) * v26)), v14_2, 0), androidx.compose.ui.unit.Dp.constructor-impl((v2_20.G7() * v26)), androidx.compose.ui.unit.Dp.constructor-impl((v2_20.F7() * v26))), com.yunke.helper.ui.newMain.screen.NewBottomBarKt$NewBottomBar$1.b(v22_1)), 0, 0, 0, 0, p74, 8, 120);
                    p74.endReplaceableGroup();
                    v29_2 = v13_2;
                    v28_2 = v14_2;
                    v33_2 = v15_1;
                    v27_1 = 0;
                    v32_1 = 0;
                }
                p74.endReplaceableGroup();
                p74.endNode();
                p74.endReplaceableGroup();
                p74.endReplaceableGroup();
                v3_10 = (v38 + 1);
                v8_7 = p74;
                v9_13 = v0_8;
                v0_9 = v27_1;
                v14_2 = v28_2;
                v13_2 = v29_2;
                v75_1 = v32_1;
                v15_1 = v33_2;
                v1_3 = v36;
                v2_6 = v37;
                v17_0 = v39;
            }
            p74.endReplaceableGroup();
            p74.endReplaceableGroup();
            p74.endNode();
            p74.endReplaceableGroup();
            p74.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
