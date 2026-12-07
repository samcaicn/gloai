package com.yunke.helper.ui.newMain.screen;
public final class TaskRecordScreenKt {
    private static final int ITEM_INDEX_STATS = 1;
    private static final androidx.compose.ui.graphics.Brush TaskPageBgBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape TaskStatShape;

    static TaskRecordScreenKt()
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.ig());
        androidx.compose.ui.graphics.Brush v0_6 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskPageBgBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.d3()), androidx.compose.ui.graphics.Color.box-impl(v0_6.c3())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void TaskRecordScreen(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p38, androidx.paging.compose.LazyPagingItems p39, int p40, kotlin.jvm.functions.Function1 p41, kotlin.jvm.functions.Function1 p42, kotlin.jvm.functions.Function0 p43, kotlin.jvm.functions.Function1 p44, kotlin.jvm.functions.Function1 p45, kotlin.jvm.functions.Function0 p46, kotlin.jvm.functions.Function1 p47, kotlin.jvm.functions.Function0 p48, androidx.compose.runtime.Composer p49, int p50, int p51, int p52)
    {
        kotlin.jvm.functions.Function0 v6_0;
        int v5_0;
        com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState v1_1 = p49.startRestartGroup(228654121);
        int v2_15 = (p52 & 1);
        if (v2_15 == 0) {
            if ((p50 & 14) != 0) {
                v5_0 = p38;
                v6_0 = p50;
            } else {
                kotlin.jvm.functions.Function0 v6_2;
                v5_0 = p38;
                if (!v1_1.changed(p38)) {
                    v6_2 = 2;
                } else {
                    v6_2 = 4;
                }
                v6_0 = (v6_2 | p50);
            }
        } else {
            v6_0 = (p50 | 6);
            v5_0 = p38;
        }
        kotlin.jvm.functions.Function1 v8_1;
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$4 v7_1 = (p52 & 2);
        if (v7_1 == null) {
            if ((p50 & 112) != 0) {
                v8_1 = p39;
            } else {
                kotlin.jvm.functions.Function0 v9_6;
                v8_1 = p39;
                if (!v1_1.changed(p39)) {
                    v9_6 = 16;
                } else {
                    v9_6 = 32;
                }
                v6_0 |= v9_6;
            }
        } else {
            v6_0 |= 48;
        }
        kotlin.jvm.functions.Function1 v10_1;
        kotlin.jvm.functions.Function0 v9_8 = (p52 & 4);
        if (v9_8 == null) {
            if ((p50 & 896) != 0) {
                v10_1 = p40;
            } else {
                kotlin.jvm.functions.Function0 v11_19;
                v10_1 = p40;
                if (!v1_1.changed(p40)) {
                    v11_19 = 128;
                } else {
                    v11_19 = 256;
                }
                v6_0 |= v11_19;
            }
        } else {
            v6_0 |= 384;
        }
        androidx.compose.ui.Modifier$Companion v13_3;
        kotlin.jvm.functions.Function0 v11_22 = (p52 & 8);
        if (v11_22 == null) {
            if ((p50 & 7168) != 0) {
                v13_3 = p41;
            } else {
                int v15_17;
                v13_3 = p41;
                if (!v1_1.changedInstance(p41)) {
                    v15_17 = 1024;
                } else {
                    v15_17 = 2048;
                }
                v6_0 |= v15_17;
            }
        } else {
            v6_0 |= 3072;
        }
        int v15_19 = (p52 & 16);
        if (v15_19 == 0) {
            if ((p50 & 57344) == 0) {
                int v16_3;
                if (!v1_1.changedInstance(p42)) {
                    v16_3 = 8192;
                } else {
                    v16_3 = 16384;
                }
                v6_0 |= v16_3;
            }
        } else {
            v6_0 |= 24576;
        }
        int v16_4 = (p52 & 32);
        if (v16_4 == 0) {
            if ((p50 & 458752) == 0) {
                int v18_3;
                if (!v1_1.changedInstance(p43)) {
                    v18_3 = 65536;
                } else {
                    v18_3 = 131072;
                }
                v6_0 |= v18_3;
            }
        } else {
            v6_0 |= 196608;
        }
        int v4_0;
        int v18_4 = (p52 & 64);
        if (v18_4 == 0) {
            v4_0 = p44;
            if ((p50 & 3670016) == 0) {
                com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$12 v20_0;
                if (!v1_1.changedInstance(p44)) {
                    v20_0 = 524288;
                } else {
                    v20_0 = 1048576;
                }
                v6_0 |= v20_0;
            }
        } else {
            v6_0 |= 1572864;
            v4_0 = p44;
        }
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$12 v20_3;
        boolean v0_0 = (p52 & 128);
        if (!v0_0) {
            if ((p50 & 29360128) != 0) {
                v20_3 = v0_0;
            } else {
                int v21_1;
                v20_3 = v0_0;
                if (!v1_1.changedInstance(p45)) {
                    v21_1 = 4194304;
                } else {
                    v21_1 = 8388608;
                }
                v6_0 |= v21_1;
            }
        } else {
            v6_0 |= 12582912;
        }
        int v21_4;
        boolean v0_2 = (p52 & 256);
        if (!v0_2) {
            if ((p50 & 234881024) != 0) {
                v21_4 = v0_2;
            } else {
                androidx.compose.ui.Alignment$Companion v22_1;
                v21_4 = v0_2;
                if (!v1_1.changedInstance(p46)) {
                    v22_1 = 33554432;
                } else {
                    v22_1 = 67108864;
                }
                v6_0 |= v22_1;
            }
        } else {
            v6_0 |= 100663296;
        }
        androidx.compose.ui.Alignment$Companion v22_4;
        boolean v0_4 = (p52 & 512);
        if (!v0_4) {
            if ((p50 & 1879048192) != 0) {
                v22_4 = v0_4;
            } else {
                com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1 v23_1;
                v22_4 = v0_4;
                if (!v1_1.changedInstance(p47)) {
                    v23_1 = 268435456;
                } else {
                    v23_1 = 536870912;
                }
                v6_0 |= v23_1;
            }
        } else {
            v6_0 |= 805306368;
        }
        boolean v0_7;
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1 v23_3;
        boolean v0_6 = (p52 & 1024);
        if (!v0_6) {
            if ((p51 & 14) != 0) {
                v23_3 = v0_6;
                v0_7 = p51;
            } else {
                int v24_1;
                v23_3 = v0_6;
                if (!v1_1.changedInstance(p48)) {
                    v24_1 = 2;
                } else {
                    v24_1 = 4;
                }
                v0_7 = (p51 | v24_1);
            }
        } else {
            v23_3 = v0_6;
            v0_7 = (p51 | 6);
        }
        if (((v6_0 & 1533916891) == 306783378) && (((v0_7 & 11) == 2) && (v1_1.getSkipping()))) {
            v1_1.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v31_0 = p42;
            kotlin.jvm.functions.Function0 v6_3 = p43;
            kotlin.jvm.functions.Function0 v9_0 = p46;
            kotlin.jvm.functions.Function0 v11_0 = p48;
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$4 v7_0 = v4_0;
            int v2_3 = v8_1;
            int v3_2 = v10_1;
            int v4_1 = v13_3;
            kotlin.jvm.functions.Function1 v8_0 = p45;
            kotlin.jvm.functions.Function1 v10_0 = p47;
        } else {
            int v24_4;
            if (v2_15 == 0) {
                v24_4 = v5_0;
            } else {
                v24_4 = new com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            }
            if (v7_1 != null) {
                v8_1 = 0;
            }
            if (v9_8 != null) {
                v10_1 = 0;
            }
            int v30_1;
            if (v11_22 == null) {
                v30_1 = v13_3;
            } else {
                v30_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$1.a;
            }
            if (v15_19 == 0) {
                v31_0 = p42;
            } else {
                v31_0 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$2.a;
            }
            kotlin.jvm.functions.Function0 v29_1;
            if (v16_4 == 0) {
                v29_1 = p43;
            } else {
                v29_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$3.a;
            }
            if (v18_4 != 0) {
                v4_0 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$4.a;
            }
            kotlin.jvm.functions.Function1 v33_1;
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$4 v32_1 = v4_0;
            if (v20_3 == null) {
                v33_1 = p45;
            } else {
                v33_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$5.a;
            }
            kotlin.jvm.functions.Function0 v34_1;
            if (v21_4 == 0) {
                v34_1 = p46;
            } else {
                v34_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$6.a;
            }
            kotlin.jvm.functions.Function1 v35_1;
            if (v22_4 == null) {
                v35_1 = p47;
            } else {
                v35_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$7.a;
            }
            int v4_5;
            if (v23_3 == null) {
                v4_5 = p48;
            } else {
                v4_5 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$8.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(228654121, v6_0, v0_7, "com.yunke.helper.ui.newMain.screen.TaskRecordScreen (TaskRecordScreen.kt:113)");
            }
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$4 v7_3 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v1_1, 0, 3);
            v1_1.startReplaceableGroup(773894976);
            v1_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v11_1 = v1_1.rememberedValue();
            androidx.compose.ui.Modifier$Companion v13_0 = androidx.compose.runtime.Composer.Companion;
            if (v11_1 == v13_0.getEmpty()) {
                int v15_2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller(androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(kotlin.coroutines.EmptyCoroutineContext.INSTANCE, v1_1));
                v1_1.updateRememberedValue(v15_2);
                v11_1 = v15_2;
            }
            v1_1.endReplaceableGroup();
            kotlinx.coroutines.CoroutineScope v27_1 = ((androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) v11_1).getCoroutineScope();
            v1_1.endReplaceableGroup();
            v1_1.startReplaceableGroup(-425061300);
            if (v8_1 != null) {
                com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher(v10_1, v8_1, v1_1, (((v6_0 >> 6) & 14) | (androidx.paging.compose.LazyPagingItems.$stable << 3)));
            }
            v1_1.endReplaceableGroup();
            v1_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v9_4 = v1_1.rememberedValue();
            if (v9_4 == v13_0.getEmpty()) {
                v9_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v1_1.updateRememberedValue(v9_4);
            }
            v1_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v9_7 = ((androidx.compose.runtime.MutableState) v9_4);
            v1_1.startReplaceableGroup(511388516);
            kotlin.jvm.functions.Function0 v11_13 = (v1_1.changed(v7_3) | v1_1.changed(v9_7));
            int v15_6 = v1_1.rememberedValue();
            if ((v11_13 != null) || (v15_6 == v13_0.getEmpty())) {
                v15_6 = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$10$1(v7_3, v9_7, 0);
                v1_1.updateRememberedValue(v15_6);
            }
            v1_1.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v7_3, ((kotlin.jvm.functions.Function2) v15_6), v1_1, 64);
            kotlin.jvm.functions.Function0 v11_17 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230972, v1_1, 0);
            androidx.compose.ui.Modifier$Companion v13_1 = androidx.compose.ui.Modifier.Companion;
            int v17_1 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v13_1, 0, 1, 0), com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskPageBgBrush, 0, 0, 6, 0);
            v1_1.startReplaceableGroup(733328855);
            int v2_6 = androidx.compose.ui.Alignment.Companion;
            int v5_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_6.getTopStart(), 0, v1_1, 0);
            v1_1.startReplaceableGroup(-1323940314);
            int v3_7 = ((androidx.compose.ui.unit.Density) v1_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_12 = ((androidx.compose.ui.unit.LayoutDirection) v1_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$12 v20_6 = v0_7;
            boolean v0_12 = ((androidx.compose.ui.platform.ViewConfiguration) v1_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v21_7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Alignment$Companion v22_7 = v2_6;
            int v2_7 = v21_7.getConstructor();
            kotlin.jvm.functions.Function0 v26_1 = v6_0;
            kotlin.jvm.functions.Function0 v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v17_1);
            if (v1_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_1.startReusableNode();
            if (!v1_1.getInserting()) {
                v1_1.useNode();
            } else {
                v1_1.createNode(v2_7);
            }
            v1_1.disableReusing();
            int v2_8 = androidx.compose.runtime.Updater.constructor-impl(v1_1);
            int v25_1 = v8_1;
            androidx.compose.runtime.Updater.set-impl(v2_8, v5_10, v21_7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v2_8, v3_7, v21_7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v2_8, v15_12, v21_7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v2_8, v0_12, v21_7.getSetViewConfiguration());
            v1_1.enableReusing();
            v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_1)), v1_1, Integer.valueOf(0));
            v1_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(v11_17, 0, com.yunke.helper.compose.components.BgScrollTranslationKt.bgScrollWithList(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_1, 0, 1, 0), v7_3, v1_1, 6), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v1_1, 24632, 104);
            int v3_14 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.lazy.LazyListState v28_1 = v7_3;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v13_1, 0, 1, 0), v1_1, 6), v28_1, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, 0, 0, v3_14.Bf(), 7, 0), 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$11$1(v24_4, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_0, v32_1, v33_1, v34_1, v35_1, v9_7), v1_1, 384, 248);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231888, v1_1, 0), "创建任务", com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v13_1, v22_7.getBottomEnd()), 0, 0, 0, v3_14.Rf(), 7, 0), v3_14.Tf(), v3_14.Sf()), v4_5, v1_1, ((v20_6 << 3) & 112)), 0, 0, 0, 0, v1_1, 56, 120);
            v1_1.endReplaceableGroup();
            v1_1.endNode();
            v1_1.endReplaceableGroup();
            v1_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v11_0 = v4_5;
            v3_2 = v10_1;
            v5_0 = v24_4;
            v2_3 = v25_1;
            v6_3 = v29_1;
            v4_1 = v30_1;
            v7_0 = v32_1;
            v8_0 = v33_1;
            v9_0 = v34_1;
            v10_0 = v35_1;
        }
        int v15_18 = v1_1.endRestartGroup();
        if (v15_18 != 0) {
            v15_18.updateScope(new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreen$12(v5_0, v2_3, v3_2, v4_1, v31_0, v6_3, v7_0, v8_0, v9_0, v10_0, v11_0, p50, p51, p52));
            return;
        } else {
            return;
        }
    }

    private static final int TaskRecordScreen$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void TaskRecordScreen$lambda$3(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final void TaskRecordScreenPreview(androidx.compose.runtime.Composer p27, int p28)
    {
        androidx.compose.runtime.Composer v13 = p27.startRestartGroup(-122300810);
        if ((p28 == 0) && (v13.getSkipping())) {
            v13.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-122300810, p28, -1, "com.yunke.helper.ui.newMain.screen.TaskRecordScreenPreview (TaskRecordScreen.kt:532)");
            }
            boolean v1_1 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreenPreview$card$1.a;
            com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState v2_3 = new java.util.ArrayList(2);
            int v4_0 = 0;
            int v5_0 = 0;
            while (v5_0 < 2) {
                v2_3.add(((com.yunke.helper.ui.newMain.model.TaskCardUiModel) v1_1.invoke(Integer.valueOf(v5_0))));
                v5_0++;
            }
            int v5_2 = new java.util.ArrayList(2);
            while (v4_0 < 2) {
                v5_2.add(((com.yunke.helper.ui.newMain.model.TaskCardUiModel) v1_1.invoke(Integer.valueOf((v4_0 + 10)))));
                v4_0++;
            }
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskRecordScreen(new com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState(2, 5, 5, v2_3, v5_2, 0, 0, 0, 0, 0, 992, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v13, 0, 0, 2046);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v13.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreenPreview$3(p28));
            return;
        } else {
            return;
        }
    }

    private static final void TaskSectionHeader(String p32, boolean p33, kotlin.jvm.functions.Function0 p34, androidx.compose.runtime.Composer p35, int p36)
    {
        androidx.compose.ui.graphics.painter.Painter v5_0;
        boolean v1_0 = p33;
        androidx.compose.runtime.Composer v12_1 = p35.startRestartGroup(558643364);
        if ((p36 & 14) != 0) {
            v5_0 = p36;
        } else {
            androidx.compose.ui.graphics.painter.Painter v5_2;
            if (!v12_1.changed(p32)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p36);
        }
        if ((p36 & 112) == 0) {
            int v6_8;
            if (!v12_1.changed(p33)) {
                v6_8 = 16;
            } else {
                v6_8 = 32;
            }
            v5_0 |= v6_8;
        }
        if ((p36 & 896) == 0) {
            int v6_12;
            if (!v12_1.changedInstance(p34)) {
                v6_12 = 128;
            } else {
                v6_12 = 256;
            }
            v5_0 |= v6_12;
        }
        if (((v5_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            String v15_2 = p32;
            kotlin.jvm.functions.Function0 v4_1 = p34;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(558643364, v5_0, -1, "com.yunke.helper.ui.newMain.screen.TaskSectionHeader (TaskRecordScreen.kt:483)");
            }
            kotlin.jvm.functions.Function0 v4_3 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v6_19 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_3, 0, 1, 0), v30.fg(), v30.gg(), v30.Xe(), v30.eg());
            androidx.compose.ui.Modifier v7_16 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v12_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v7_17 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v7_16, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v8_12 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_10 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_7 = v11_4.getConstructor();
            int v6_20 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_19);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v13_7);
            }
            v12_1.disableReusing();
            int v13_0 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v13_0, v7_17, v11_4.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v8_12, v11_4.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v9_10, v11_4.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v10_4, v11_4.getSetViewConfiguration());
            v12_1.enableReusing();
            v6_20.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v26_0 = com.yunke.helper.compose.theme.AppColors.a;
            int v21_0 = v12_1;
            int v27_0 = v4_3;
            androidx.compose.material.TextKt.Text--4IGK_g(p32, 0, v26_0.o3(), v30.yg(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v5_0 & 14) | 200064), 0, 131026);
            v12_1 = v21_0;
            v12_1.startReplaceableGroup(-883509093);
            if (!p33) {
                v15_2 = p32;
                v1_0 = p33;
                v4_1 = p34;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v27_0, 1065353216, 0, 2, 0), v12_1, 0);
                v4_1 = p34;
                boolean v0_3 = v27_0;
                androidx.compose.runtime.Composer v26_1 = v12_1;
                androidx.compose.material.TextKt.Text--4IGK_g("全部", androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v0_3, 0, 0, 0, p34, 7, 0), v26_0.o3(), v30.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, 3462, 0, 131056);
                v12_1 = v26_1;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_3, v30.cf()), v12_1, 6);
                v15_2 = p32;
                v1_0 = p33;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231886, v12_1, 0), 0, androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_3, v30.Gf(), v30.Ff()), 0, 0, 0, p34, 7, 0), 0, 0, 0, 0, v12_1, 56, 120);
            }
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_7 = v12_1.endRestartGroup();
        if (v0_7) {
            v0_7.updateScope(new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskSectionHeader$2(v15_2, v1_0, v4_1, p36));
            return;
        } else {
            return;
        }
    }

    private static final void TaskStatCard(int p66, String p67, boolean p68, androidx.compose.ui.Modifier p69, kotlin.jvm.functions.Function0 p70, androidx.compose.runtime.Composer p71, int p72, int p73)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_1;
        boolean v2_3 = p71.startRestartGroup(-1874149550);
        if ((p73 & 1) == 0) {
            if ((p72 & 14) != 0) {
                v4_1 = p72;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v4_3;
                if (!v2_3.changed(p66)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_1 = (v4_3 | p72);
            }
        } else {
            v4_1 = (p72 | 6);
        }
        if ((p73 & 2) == 0) {
            if ((p72 & 112) == 0) {
                int v8_1;
                if (!v2_3.changed(p67)) {
                    v8_1 = 16;
                } else {
                    v8_1 = 32;
                }
                v4_1 |= v8_1;
            }
        } else {
            v4_1 |= 48;
        }
        if ((p73 & 4) == 0) {
            if ((p72 & 896) == 0) {
                int v8_10;
                if (!v2_3.changed(p68)) {
                    v8_10 = 128;
                } else {
                    v8_10 = 256;
                }
                v4_1 |= v8_10;
            }
        } else {
            v4_1 |= 384;
        }
        long v9_13;
        int v8_11 = (p73 & 8);
        if (v8_11 == 0) {
            if ((p72 & 7168) != 0) {
                v9_13 = p69;
            } else {
                Integer v10_11;
                v9_13 = p69;
                if (!v2_3.changed(p69)) {
                    v10_11 = 1024;
                } else {
                    v10_11 = 2048;
                }
                v4_1 |= v10_11;
            }
        } else {
            v4_1 |= 3072;
        }
        if ((p73 & 16) == 0) {
            if ((57344 & p72) == 0) {
                Integer v10_16;
                if (!v2_3.changedInstance(p70)) {
                    v10_16 = 8192;
                } else {
                    v10_16 = 16384;
                }
                v4_1 |= v10_16;
            }
        } else {
            v4_1 |= 24576;
        }
        if (((46811 & v4_1) == 9362) && (v2_3.getSkipping())) {
            v2_3.skipToGroupEnd();
            String v28 = v2_3;
            androidx.compose.runtime.ScopeUpdateScope v4_7 = v9_13;
        } else {
            int v8_12;
            if (v8_11 == 0) {
                v8_12 = v9_13;
            } else {
                v8_12 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1874149550, v4_1, -1, "com.yunke.helper.ui.newMain.screen.TaskStatCard (TaskRecordScreen.kt:424)");
            }
            androidx.compose.runtime.ScopeUpdateScope v0_13 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.unit.LayoutDirection v12_5 = com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatShape;
            com.yunke.helper.compose.theme.AppColors v32 = com.yunke.helper.compose.theme.AppColors.a;
            int v15_1 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v8_12, v0_13.hg()), v0_13.jg(), v12_5, 0, v32.R0(), v32.R0(), 4, 0), v12_5), com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskGlassCardBrush(), 0, 0, 6, 0), v0_13.kg(), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v12_5);
            long v9_2 = Integer.valueOf(p66);
            v2_3.startReplaceableGroup(511388516);
            long v9_4 = (v2_3.changed(v9_2) | v2_3.changed(p70));
            Integer v10_3 = v2_3.rememberedValue();
            if ((v9_4 != 0) || (v10_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_3 = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskStatCard$1$1(p66, p70);
                v2_3.updateRememberedValue(v10_3);
            }
            v2_3.endReplaceableGroup();
            long v9_7 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v15_1, 0, 0, 0, ((kotlin.jvm.functions.Function0) v10_3), 7, 0);
            Integer v10_6 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            long v11_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            v2_3.startReplaceableGroup(-483455358);
            Integer v10_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_2, v10_6, v2_3, 54);
            v2_3.startReplaceableGroup(-1323940314);
            long v11_6 = ((androidx.compose.ui.unit.Density) v2_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v12_4 = ((androidx.compose.ui.unit.LayoutDirection) v2_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) v2_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_2 = v14_1.getConstructor();
            long v9_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_7);
            if (v2_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_3.startReusableNode();
            if (!v2_3.getInserting()) {
                v2_3.useNode();
            } else {
                v2_3.createNode(v15_2);
            }
            int v27_0;
            v2_3.disableReusing();
            int v15_3 = androidx.compose.runtime.Updater.constructor-impl(v2_3);
            com.yunke.helper.compose.theme.AppDimensions v69_1 = v0_13;
            androidx.compose.runtime.Updater.set-impl(v15_3, v10_7, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_3, v11_6, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_3, v12_4, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_3, v13_5, v14_1.getSetViewConfiguration());
            v2_3.enableReusing();
            v9_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_3)), v2_3, Integer.valueOf(0));
            v2_3.startReplaceableGroup(2058660585);
            String v7_2 = String.valueOf(p66);
            if (!p68) {
                v27_0 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, v69_1.Eg(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0);
            } else {
                v27_0 = new androidx.compose.ui.text.TextStyle(v32.r3(), v69_1.Eg(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194296, 0);
            }
            androidx.compose.runtime.ScopeUpdateScope v0_9 = v8_12;
            v28 = v2_3;
            androidx.compose.material.TextKt.Text--4IGK_g(v7_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27_0, v28, 0, 0, 65534);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, v69_1.if()), v2_3, 6);
            androidx.compose.material.TextKt.Text--4IGK_g(p67, 0, v32.s3(), v69_1.xg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v28, (((v4_1 >> 3) & 14) | 3456), 0, 131058);
            v28.endReplaceableGroup();
            v28.endNode();
            v28.endReplaceableGroup();
            v28.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_7 = v0_9;
        }
        int v8_7 = v28.endRestartGroup();
        if (v8_7 != 0) {
            v8_7.updateScope(new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskStatCard$3(p66, p67, p68, v4_7, p70, p72, p73));
            return;
        } else {
            return;
        }
    }

    private static final void TaskStatsRow(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p20, kotlin.jvm.functions.Function1 p21, kotlin.jvm.functions.Function0 p22, androidx.compose.runtime.Composer p23, int p24)
    {
        String v3_0;
        androidx.compose.runtime.Composer v7 = p23.startRestartGroup(313074446);
        if ((p24 & 14) != 0) {
            v3_0 = p24;
        } else {
            String v3_2;
            if (!v7.changed(p20)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p24);
        }
        if ((p24 & 112) == 0) {
            int v4_5;
            if (!v7.changedInstance(p21)) {
                v4_5 = 16;
            } else {
                v4_5 = 32;
            }
            v3_0 |= v4_5;
        }
        if ((p24 & 896) == 0) {
            int v4_8;
            if (!v7.changedInstance(p22)) {
                v4_8 = 128;
            } else {
                v4_8 = 256;
            }
            v3_0 |= v4_8;
        }
        if (((v3_0 & 731) == 146) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(313074446, v3_0, -1, "com.yunke.helper.ui.newMain.screen.TaskStatsRow (TaskRecordScreen.kt:378)");
            }
            androidx.compose.ui.Modifier$Companion v12_6 = androidx.compose.ui.Modifier.Companion;
            boolean v2_13 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v4_14 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_6, 0, 1, 0), v2_13.Xe(), v2_13.lg(), v2_13.Xe(), 0, 8, 0);
            boolean v2_15 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v2_13.Af());
            v7.startReplaceableGroup(693286680);
            boolean v2_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v2_15, androidx.compose.ui.Alignment.Companion.getTop(), v7, 6);
            v7.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v5_14 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_7 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.foundation.layout.RowScopeInstance v11_12 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_7 = v13_6.getConstructor();
            int v4_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_14);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v14_7);
            }
            v7.disableReusing();
            int v14_0 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v14_0, v2_16, v13_6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v5_14, v13_6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v9_7, v13_6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v11_12, v13_6.getSetViewConfiguration());
            v7.enableReusing();
            v4_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v11_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            boolean v2_6 = p20.r();
            int v14_2 = androidx.compose.foundation.layout.RowScope.weight$default(v11_0, v12_6, 1065353216, 0, 2, 0);
            androidx.compose.ui.Modifier v5_2 = v11_0;
            int v4_0 = v12_6;
            v7.startReplaceableGroup(1157296644);
            androidx.compose.foundation.layout.RowScopeInstance v11_1 = v7.changed(p21);
            androidx.compose.ui.Modifier$Companion v12_0 = v7.rememberedValue();
            if ((v11_1 != null) || (v12_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_0 = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskStatsRow$1$1$1(p21);
                v7.updateRememberedValue(v12_0);
            }
            v7.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatCard(v2_6, "需处理", 1, v14_2, ((kotlin.jvm.functions.Function0) v12_0), v7, 432, 0);
            boolean v2_7 = p20.v();
            int v14_4 = androidx.compose.foundation.layout.RowScope.weight$default(v5_2, v4_0, 1065353216, 0, 2, 0);
            v7.startReplaceableGroup(1157296644);
            int v9_1 = v7.changed(p21);
            androidx.compose.foundation.layout.RowScopeInstance v11_6 = v7.rememberedValue();
            if ((v9_1 != 0) || (v11_6 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v11_6 = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskStatsRow$1$2$1(p21);
                v7.updateRememberedValue(v11_6);
            }
            v7.endReplaceableGroup();
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatCard(v2_7, "今日待办", 0, v14_4, ((kotlin.jvm.functions.Function0) v11_6), v7, 432, 0);
            com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatCard(p20.p(), "今日已完成", 0, androidx.compose.foundation.layout.RowScope.weight$default(v5_2, v4_0, 1065353216, 0, 2, 0), p22, v7, (((v3_0 << 6) & 57344) | 432), 0);
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_10 = v7.endRestartGroup();
        if (v2_10) {
            v2_10.updateScope(new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskStatsRow$2(p20, p21, p22, p24));
            return;
        } else {
            return;
        }
    }

    public static final synthetic int access$TaskRecordScreen$lambda$2(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskRecordScreen$lambda$2(p0);
    }

    public static final synthetic void access$TaskRecordScreen$lambda$3(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskRecordScreen$lambda$3(p0, p1);
        return;
    }

    public static final synthetic void access$TaskRecordScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskRecordScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$TaskSectionHeader(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskSectionHeader(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$TaskStatCard(int p0, String p1, boolean p2, androidx.compose.ui.Modifier p3, kotlin.jvm.functions.Function0 p4, androidx.compose.runtime.Composer p5, int p6, int p7)
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatCard(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic void access$TaskStatsRow(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.TaskStatsRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic int access$calendarItemIndex(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p0)
    {
        return com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt.calendarItemIndex(p0);
    }

    private static final int calendarItemIndex(com.yunke.helper.ui.newMain.viewModel.TaskHomeUiState p3)
    {
        int v0_2;
        int v1 = 0;
        if (p3.q().isEmpty()) {
            v0_2 = 0;
        } else {
            v0_2 = (p3.q().size() + 1);
        }
        int v0_3 = (v0_2 + 2);
        if (!p3.u().isEmpty()) {
            v1 = (p3.u().size() + 1);
        }
        return (v0_3 + v1);
    }
}
