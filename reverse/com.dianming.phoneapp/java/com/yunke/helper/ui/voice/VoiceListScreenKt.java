package com.yunke.helper.ui.voice;
public final class VoiceListScreenKt {
    private static final int MIN_ITEMS_FOR_END_FOOTER = 5;

    public static final void VoiceListScreen(com.yunke.helper.ui.voice.VoiceTab p42, com.yunke.helper.ui.voice.VoiceListState p43, String p44, boolean p45, kotlin.jvm.functions.Function0 p46, kotlin.jvm.functions.Function0 p47, kotlin.jvm.functions.Function2 p48, kotlin.jvm.functions.Function2 p49, kotlin.jvm.functions.Function1 p50, kotlin.jvm.functions.Function1 p51, kotlin.jvm.functions.Function1 p52, androidx.compose.ui.Modifier p53, androidx.compose.runtime.Composer p54, int p55, int p56, int p57)
    {
        boolean v6_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "tab");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "onRefresh");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p47, "onLoadMore");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p48, "onPlayClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p49, "onToTextClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "onRemarkClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "onShareClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "onMoreClick");
        int v4_12 = p54.startRestartGroup(-987496924);
        if ((p57 & 1) == 0) {
            if ((p55 & 14) != 0) {
                v6_0 = p55;
            } else {
                boolean v6_13;
                if (!v4_12.changed(p42)) {
                    v6_13 = 2;
                } else {
                    v6_13 = 4;
                }
                v6_0 = (v6_13 | p55);
            }
        } else {
            v6_0 = (p55 | 6);
        }
        androidx.compose.foundation.lazy.LazyListState v17_0 = 16;
        if ((p57 & 2) == 0) {
            if ((p55 & 112) == 0) {
                androidx.compose.ui.Modifier v16_12;
                if (!v4_12.changed(p43)) {
                    v16_12 = 16;
                } else {
                    v16_12 = 32;
                }
                v6_0 |= v16_12;
            }
        } else {
            v6_0 |= 48;
        }
        if ((p57 & 4) == 0) {
            if ((p55 & 896) == 0) {
                androidx.compose.ui.Modifier v16_19;
                if (!v4_12.changed(p44)) {
                    v16_19 = 128;
                } else {
                    v16_19 = 256;
                }
                v6_0 |= v16_19;
            }
        } else {
            v6_0 |= 384;
        }
        Integer v13_2;
        if ((p57 & 8) == 0) {
            if ((p55 & 7168) != 0) {
                v13_2 = p45;
            } else {
                int v19_13;
                v13_2 = p45;
                if (!v4_12.changed(p45)) {
                    v19_13 = 1024;
                } else {
                    v19_13 = 2048;
                }
                v6_0 |= v19_13;
            }
        } else {
            v6_0 |= 3072;
        }
        if ((p57 & 16) == 0) {
            if ((p55 & 57344) == 0) {
                int v19_18;
                if (!v4_12.changedInstance(p46)) {
                    v19_18 = 8192;
                } else {
                    v19_18 = 16384;
                }
                v6_0 |= v19_18;
            }
        } else {
            v6_0 |= 24576;
        }
        int v19_1;
        if ((p57 & 32) == 0) {
            if ((p55 & 458752) == 0) {
                if (!v4_12.changedInstance(p47)) {
                    v19_1 = 65536;
                    v6_0 |= v19_1;
                } else {
                    v19_1 = 131072;
                }
            }
        } else {
            v19_1 = 196608;
        }
        int v19_6;
        if ((p57 & 64) == 0) {
            if ((p55 & 3670016) == 0) {
                if (!v4_12.changedInstance(p48)) {
                    v19_6 = 524288;
                    v6_0 |= v19_6;
                } else {
                    v19_6 = 1048576;
                }
            }
        } else {
            v19_6 = 1572864;
        }
        com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_5;
        if ((p57 & 128) == 0) {
            if ((29360128 & p55) == 0) {
                if (!v4_12.changedInstance(p49)) {
                    v2_5 = 4194304;
                    v6_0 |= v2_5;
                } else {
                    v2_5 = 8388608;
                }
            }
        } else {
            v2_5 = 12582912;
        }
        com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_11;
        if ((p57 & 256) == 0) {
            if ((234881024 & p55) == 0) {
                if (!v4_12.changedInstance(p50)) {
                    v2_11 = 33554432;
                    v6_0 |= v2_11;
                } else {
                    v2_11 = 67108864;
                }
            }
        } else {
            v2_11 = 100663296;
        }
        com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_17;
        if ((p57 & 512) == 0) {
            if ((1879048192 & p55) == 0) {
                if (!v4_12.changedInstance(p51)) {
                    v2_17 = 268435456;
                    v6_0 |= v2_17;
                } else {
                    v2_17 = 536870912;
                }
            }
        } else {
            v2_17 = 805306368;
        }
        com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_18 = v6_0;
        boolean v6_3;
        if ((p57 & 1024) == 0) {
            if ((p56 & 14) != 0) {
                v6_3 = p56;
            } else {
                androidx.compose.ui.Modifier v16_0;
                if (!v4_12.changedInstance(p52)) {
                    v16_0 = 2;
                } else {
                    v16_0 = 4;
                }
                v6_3 = (p56 | v16_0);
            }
        } else {
            v6_3 = (p56 | 6);
        }
        androidx.compose.ui.Modifier v16_2;
        String v5_0 = (p57 & 2048);
        if (v5_0 == null) {
            if ((p56 & 112) != 0) {
                v16_2 = v5_0;
            } else {
                v16_2 = v5_0;
                if (v4_12.changed(p53)) {
                    v17_0 = 32;
                }
                v6_3 |= v17_0;
            }
        } else {
            v6_3 |= 48;
        }
        if (((v2_18 & 1533916891) == 306783378) && (((v6_3 & 91) == 18) && (v4_12.getSkipping()))) {
            v4_12.skipToGroupEnd();
            int v12_1 = p53;
        } else {
            String v5_5;
            if (v16_2 == null) {
                v5_5 = p53;
            } else {
                v5_5 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-987496924, v2_18, v6_3, "com.yunke.helper.ui.voice.VoiceListScreen (VoiceListScreen.kt:38)");
            }
            kotlin.jvm.functions.Function0 v1_1;
            if (!(p43 instanceof com.yunke.helper.ui.voice.VoiceListState$Loading)) {
                if (!(p43 instanceof com.yunke.helper.ui.voice.VoiceListState$Error)) {
                    if (!(p43 instanceof com.yunke.helper.ui.voice.VoiceListState$Content)) {
                        v1_1 = v5_5;
                        v4_12.startReplaceableGroup(936272843);
                        v4_12.endReplaceableGroup();
                    } else {
                        v4_12.startReplaceableGroup(936268413);
                        if (!((com.yunke.helper.ui.voice.VoiceListState$Content) p43).f().isEmpty()) {
                            kotlin.jvm.functions.Function1 v10_0 = v4_12;
                            v10_0.startReplaceableGroup(936269010);
                            v10_0.startReplaceableGroup(511388516);
                            kotlin.jvm.functions.Function1 v11_1 = (v10_0.changed(p42) | v10_0.changed(p48));
                            kotlin.jvm.functions.Function2 v7_6 = v10_0.rememberedValue();
                            if ((v11_1 != null) || (v7_6 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                v7_6 = new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$stablePlayClick$1$1(p48, p42);
                                v10_0.updateRememberedValue(v7_6);
                            }
                            v10_0.endReplaceableGroup();
                            kotlin.jvm.functions.Function1 v11_5 = ((kotlin.jvm.functions.Function1) v7_6);
                            v10_0.startReplaceableGroup(511388516);
                            int v4_3 = (v10_0.changed(p42) | v10_0.changed(p49));
                            kotlin.jvm.functions.Function2 v7_9 = v10_0.rememberedValue();
                            if ((v4_3 != 0) || (v7_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                v7_9 = new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$stableToTextClick$1$1(p49, p42);
                                v10_0.updateRememberedValue(v7_9);
                            }
                            v10_0.endReplaceableGroup();
                            androidx.compose.ui.Modifier v16_6 = ((kotlin.jvm.functions.Function1) v7_9);
                            v10_0.startReplaceableGroup(-492369756);
                            kotlin.jvm.functions.Function2 v7_11 = v10_0.rememberedValue();
                            androidx.compose.foundation.lazy.LazyListState v17_2 = androidx.compose.runtime.Composer.Companion;
                            if (v7_11 == v17_2.getEmpty()) {
                                v7_11 = Boolean.valueOf(com.yunke.helper.j.c().h());
                                v10_0.updateRememberedValue(v7_11);
                            }
                            v10_0.endReplaceableGroup();
                            kotlin.jvm.functions.Function1 v9_4 = ((Boolean) v7_11).booleanValue();
                            kotlin.jvm.functions.Function1 v8_3 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v10_0, 0, 3);
                            v10_0.startReplaceableGroup(-492369756);
                            int v4_7 = v10_0.rememberedValue();
                            if (v4_7 == v17_2.getEmpty()) {
                                v4_7 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$shouldLoadMore$2$1(v8_3));
                                v10_0.updateRememberedValue(v4_7);
                            }
                            v10_0.endReplaceableGroup();
                            int v4_11 = ((androidx.compose.runtime.State) v4_7);
                            int v19_9 = v2_18;
                            Integer v13_0 = v6_3;
                            v1_1 = v5_5;
                            androidx.compose.foundation.lazy.LazyListState v17_5 = v8_3;
                            boolean v53_2 = v9_4;
                            androidx.compose.runtime.EffectsKt.LaunchedEffect(new Object[] {Boolean.valueOf(com.yunke.helper.ui.voice.VoiceListScreenKt.VoiceListScreen$lambda$8(v4_11)), Boolean.valueOf(v13_2), Integer.valueOf(((com.yunke.helper.ui.voice.VoiceListState$Content) p43).f().size()), Boolean.valueOf(((com.yunke.helper.ui.voice.VoiceListState$Content) p43).e())}), new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$5(p43, v13_2, p47, v4_11, 0), v10_0, 72);
                            int v25_0 = v10_0;
                            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_1, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4294506744), 0, 2, 0), v17_5, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, 0, 0, com.yunke.helper.compose.theme.AppDimensions.a.Bf(), 7, 0), 0, 0, 0, 0, 0, new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6(p43, p45, p44, v53_2, v11_5, v16_6, p50, p51, p52, v19_9, v13_0), v25_0, 384, 248);
                            v4_12 = v25_0;
                            v4_12.endReplaceableGroup();
                        } else {
                            v4_12.startReplaceableGroup(936268454);
                            androidx.compose.ui.Modifier v0_12 = androidx.compose.ui.Alignment.Companion.getCenter();
                            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_33 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v5_5, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v4_12, 0, 1), 0, 0, 0, 14, 0);
                            v4_12.startReplaceableGroup(733328855);
                            androidx.compose.ui.Modifier v0_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_12, 0, v4_12, 6);
                            v4_12.startReplaceableGroup(-1323940314);
                            boolean v6_16 = ((androidx.compose.ui.unit.Density) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                            kotlin.jvm.functions.Function2 v7_26 = ((androidx.compose.ui.unit.LayoutDirection) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                            kotlin.jvm.functions.Function1 v8_10 = ((androidx.compose.ui.platform.ViewConfiguration) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                            kotlin.jvm.functions.Function1 v9_8 = androidx.compose.ui.node.ComposeUiNode.Companion;
                            kotlin.jvm.functions.Function1 v10_2 = v9_8.getConstructor();
                            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_34 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_33);
                            if (v4_12.getApplier() == null) {
                                androidx.compose.runtime.ComposablesKt.invalidApplier();
                            }
                            v4_12.startReusableNode();
                            if (!v4_12.getInserting()) {
                                v4_12.useNode();
                            } else {
                                v4_12.createNode(v10_2);
                            }
                            v4_12.disableReusing();
                            kotlin.jvm.functions.Function1 v10_3 = androidx.compose.runtime.Updater.constructor-impl(v4_12);
                            androidx.compose.runtime.Updater.set-impl(v10_3, v0_13, v9_8.getSetMeasurePolicy());
                            androidx.compose.runtime.Updater.set-impl(v10_3, v6_16, v9_8.getSetDensity());
                            androidx.compose.runtime.Updater.set-impl(v10_3, v7_26, v9_8.getSetLayoutDirection());
                            androidx.compose.runtime.Updater.set-impl(v10_3, v8_10, v9_8.getSetViewConfiguration());
                            v4_12.enableReusing();
                            v2_34.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_12)), v4_12, Integer.valueOf(0));
                            v4_12.startReplaceableGroup(2058660585);
                            int v37_1 = v4_12;
                            androidx.compose.material3.TextKt.Text--4IGK_g("暂无语音!", 0, com.yunke.helper.compose.theme.AppColors.a.J3(), com.yunke.helper.compose.theme.AppDimensions.a.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37_1, 3462, 0, 131058);
                            kotlin.jvm.functions.Function1 v10_4 = v37_1;
                            v10_4.endReplaceableGroup();
                            v10_4.endNode();
                            v10_4.endReplaceableGroup();
                            v10_4.endReplaceableGroup();
                            v10_4.endReplaceableGroup();
                            v1_1 = v5_5;
                            v4_12 = v10_4;
                        }
                        v4_12.endReplaceableGroup();
                    }
                } else {
                    v4_12.startReplaceableGroup(936267644);
                    com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_38 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
                    boolean v6_19 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
                    int v28_1 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v5_5, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v4_12, 0, 1), 0, 0, 0, 14, 0);
                    v4_12.startReplaceableGroup(1157296644);
                    kotlin.jvm.functions.Function2 v7_28 = v4_12.changed(p46);
                    kotlin.jvm.functions.Function1 v8_12 = v4_12.rememberedValue();
                    if ((v7_28 != null) || (v8_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v8_12 = new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$2$1(p46);
                        v4_12.updateRememberedValue(v8_12);
                    }
                    v4_12.endReplaceableGroup();
                    kotlin.jvm.functions.Function2 v7_31 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v28_1, 0, 0, 0, ((kotlin.jvm.functions.Function0) v8_12), 7, 0);
                    v4_12.startReplaceableGroup(-483455358);
                    com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_39 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_19, v2_38, v4_12, 54);
                    v4_12.startReplaceableGroup(-1323940314);
                    boolean v6_23 = ((androidx.compose.ui.unit.Density) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    kotlin.jvm.functions.Function1 v8_18 = ((androidx.compose.ui.unit.LayoutDirection) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    kotlin.jvm.functions.Function1 v9_12 = ((androidx.compose.ui.platform.ViewConfiguration) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    kotlin.jvm.functions.Function1 v10_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
                    kotlin.jvm.functions.Function1 v11_10 = v10_5.getConstructor();
                    kotlin.jvm.functions.Function2 v7_32 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_31);
                    if (v4_12.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v4_12.startReusableNode();
                    if (!v4_12.getInserting()) {
                        v4_12.useNode();
                    } else {
                        v4_12.createNode(v11_10);
                    }
                    v4_12.disableReusing();
                    kotlin.jvm.functions.Function1 v11_11 = androidx.compose.runtime.Updater.constructor-impl(v4_12);
                    androidx.compose.runtime.Updater.set-impl(v11_11, v2_39, v10_5.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v11_11, v6_23, v10_5.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v11_11, v8_18, v10_5.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v11_11, v9_12, v10_5.getSetViewConfiguration());
                    v4_12.enableReusing();
                    v7_32.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_12)), v4_12, Integer.valueOf(0));
                    v4_12.startReplaceableGroup(2058660585);
                    androidx.compose.ui.Modifier v0_29 = com.yunke.helper.compose.theme.AppColors.a;
                    com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_42 = com.yunke.helper.compose.theme.AppDimensions.a;
                    int v37_2 = v4_12;
                    androidx.compose.material3.TextKt.Text--4IGK_g(((com.yunke.helper.ui.voice.VoiceListState$Error) p43).d(), 0, v0_29.J3(), v2_42.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37_2, 3456, 0, 131058);
                    androidx.compose.material3.TextKt.Text--4IGK_g("点击重试", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, 0, v2_42.Se(), 0, 0, 13, 0), v0_29.I0(), v2_42.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v37_2, 3510, 0, 131056);
                    v4_12.endReplaceableGroup();
                    v4_12.endNode();
                    v4_12.endReplaceableGroup();
                    v4_12.endReplaceableGroup();
                    v4_12.endReplaceableGroup();
                    v1_1 = v5_5;
                }
            } else {
                v4_12.startReplaceableGroup(936267417);
                com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_45 = androidx.compose.ui.Alignment.Companion.getCenter();
                boolean v6_25 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v5_5, 0, 1, 0);
                v4_12.startReplaceableGroup(733328855);
                com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$6 v2_46 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_45, 0, v4_12, 6);
                v4_12.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function2 v7_40 = ((androidx.compose.ui.unit.Density) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                kotlin.jvm.functions.Function1 v8_22 = ((androidx.compose.ui.unit.LayoutDirection) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                boolean v53_3 = v6_25;
                boolean v6_28 = ((androidx.compose.ui.platform.ViewConfiguration) v4_12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.Modifier v16_20 = androidx.compose.ui.node.ComposeUiNode.Companion;
                kotlin.jvm.functions.Function1 v9_14 = v16_20.getConstructor();
                kotlin.jvm.functions.Function1 v10_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v53_3);
                if (v4_12.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v4_12.startReusableNode();
                if (!v4_12.getInserting()) {
                    v4_12.useNode();
                } else {
                    v4_12.createNode(v9_14);
                }
                v4_12.disableReusing();
                kotlin.jvm.functions.Function1 v9_15 = androidx.compose.runtime.Updater.constructor-impl(v4_12);
                androidx.compose.runtime.Updater.set-impl(v9_15, v2_46, v16_20.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v9_15, v7_40, v16_20.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v9_15, v8_22, v16_20.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v9_15, v6_28, v16_20.getSetViewConfiguration());
                v4_12.enableReusing();
                v10_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_12)), v4_12, Integer.valueOf(0));
                v4_12.startReplaceableGroup(2058660585);
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, com.yunke.helper.compose.theme.AppColors.a.I0(), 0, 0, 0, v4_12, 48, 29);
                v4_12.endReplaceableGroup();
                v4_12.endNode();
                v4_12.endReplaceableGroup();
                v4_12.endReplaceableGroup();
                v4_12.endReplaceableGroup();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v12_1 = v1_1;
        }
        androidx.compose.ui.Modifier v0_31 = v4_12.endRestartGroup();
        if (v0_31 != null) {
            v0_31.updateScope(new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreen$7(p42, p43, p44, p45, p46, p47, p48, p49, p50, p51, p52, v12_1, p55, p56, p57));
            return;
        } else {
            return;
        }
    }

    private static final boolean VoiceListScreen$lambda$8(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void VoiceListScreenPreview(androidx.compose.runtime.Composer p28, int p29)
    {
        androidx.compose.runtime.Composer v14 = p28.startRestartGroup(1204664181);
        if ((p29 == 0) && (v14.getSkipping())) {
            v14.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1204664181, p29, -1, "com.yunke.helper.ui.voice.VoiceListScreenPreview (VoiceListScreen.kt:176)");
            }
            boolean v1_6 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.voice.VoiceUiModel[] {new com.yunke.helper.ui.voice.VoiceUiModel("1", "1", "2026-08-31", 1, 12, "客户回访", "/voice/a.amr", 0, "喂你好", 0, 512, 0), new com.yunke.helper.ui.voice.VoiceUiModel("2", "2", "2026-08-31", 0, 5, "", "/voice/b.amr", 1, "", 0, 512, 0)}));
            com.yunke.helper.ui.voice.VoiceTab v2_9 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppColors.a.Q3(), 0, 2, 0);
            v14.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.voice.VoiceListState$Content v3_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v14, 0);
            v14.startReplaceableGroup(-1323940314);
            String v4_8 = ((androidx.compose.ui.unit.Density) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$1 v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$2 v7_5 = ((androidx.compose.ui.platform.ViewConfiguration) v14.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$3 v8_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$4 v9_3 = v8_2.getConstructor();
            com.yunke.helper.ui.voice.VoiceTab v2_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_9);
            if (v14.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14.startReusableNode();
            if (!v14.getInserting()) {
                v14.useNode();
            } else {
                v14.createNode(v9_3);
            }
            v14.disableReusing();
            com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$4 v9_0 = androidx.compose.runtime.Updater.constructor-impl(v14);
            androidx.compose.runtime.Updater.set-impl(v9_0, v3_14, v8_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_0, v4_8, v8_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_0, v6_5, v8_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_0, v7_5, v8_2.getSetViewConfiguration());
            v14.enableReusing();
            v2_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14)), v14, Integer.valueOf(0));
            v14.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.VoiceListScreenKt.VoiceListScreen(com.yunke.helper.ui.voice.VoiceTab.b, new com.yunke.helper.ui.voice.VoiceListState$Content(v1_6, 0), "/voice/a.amr", 0, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$1.a, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$2.a, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$3.a, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$4.a, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$5.a, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$6.a, com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$1$7.a, 0, v14, 920350150, 6, 2048);
            v14.endReplaceableGroup();
            v14.endNode();
            v14.endReplaceableGroup();
            v14.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v14.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.voice.VoiceListScreenKt$VoiceListScreenPreview$2(p29));
            return;
        } else {
            return;
        }
    }

    public static final synthetic boolean access$VoiceListScreen$lambda$8(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.voice.VoiceListScreenKt.VoiceListScreen$lambda$8(p0);
    }

    public static final synthetic void access$VoiceListScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceListScreenKt.VoiceListScreenPreview(p0, p1);
        return;
    }
}
