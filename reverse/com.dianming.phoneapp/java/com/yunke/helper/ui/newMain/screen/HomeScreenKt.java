package com.yunke.helper.ui.newMain.screen;
public final class HomeScreenKt {

    public static final void HomeScreen(com.yunke.helper.ui.newMain.model.HomeHeaderUiState p50, kotlin.jvm.functions.Function1 p51, kotlin.jvm.functions.Function1 p52, kotlin.jvm.functions.Function0 p53, kotlin.jvm.functions.Function2 p54, kotlin.jvm.functions.Function0 p55, kotlin.jvm.functions.Function0 p56, androidx.paging.compose.LazyPagingItems p57, kotlin.jvm.functions.Function1 p58, kotlin.jvm.functions.Function2 p59, kotlin.jvm.functions.Function1 p60, kotlin.jvm.functions.Function1 p61, kotlin.jvm.functions.Function1 p62, kotlin.jvm.functions.Function0 p63, kotlin.jvm.functions.Function0 p64, androidx.compose.runtime.Composer p65, int p66, int p67, int p68)
    {
        kotlin.jvm.functions.Function1 v12_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p50, "uiState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "onSegmentChange");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "onToolClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p53, "onAllToolsClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "onStatCardClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "onNoticeClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "onPermissionCheckClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "recommendItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onSelectRecommendFilter");
        kotlin.jvm.functions.Function1 v11_2 = p65.startRestartGroup(638998145);
        if ((p68 & 1) == 0) {
            if ((p66 & 14) != 0) {
                v12_0 = p66;
            } else {
                kotlin.jvm.functions.Function1 v12_5;
                if (!v11_2.changed(p50)) {
                    v12_5 = 2;
                } else {
                    v12_5 = 4;
                }
                v12_0 = (v12_5 | p66);
            }
        } else {
            v12_0 = (p66 | 6);
        }
        int v17_0 = 16;
        if ((p68 & 2) == 0) {
            if ((p66 & 112) == 0) {
                int v16_3;
                if (!v11_2.changedInstance(p51)) {
                    v16_3 = 16;
                } else {
                    v16_3 = 32;
                }
                v12_0 |= v16_3;
            }
        } else {
            v12_0 |= 48;
        }
        com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$9$1$1 v19_0 = 128;
        if ((p68 & 4) == 0) {
            if ((p66 & 896) == 0) {
                kotlin.jvm.functions.Function1 v13_24;
                if (!v11_2.changedInstance(p52)) {
                    v13_24 = 128;
                } else {
                    v13_24 = 256;
                }
                v12_0 |= v13_24;
            }
        } else {
            v12_0 |= 384;
        }
        int v21_0 = 1024;
        if ((p68 & 8) == 0) {
            if ((p66 & 7168) == 0) {
                kotlin.jvm.functions.Function1 v13_28;
                if (!v11_2.changedInstance(p53)) {
                    v13_28 = 1024;
                } else {
                    v13_28 = 2048;
                }
                v12_0 |= v13_28;
            }
        } else {
            v12_0 |= 3072;
        }
        androidx.compose.runtime.MutableState v23_0 = 8192;
        if ((p68 & 16) == 0) {
            if ((57344 & p66) == 0) {
                kotlin.jvm.functions.Function1 v13_35;
                if (!v11_2.changedInstance(p54)) {
                    v13_35 = 8192;
                } else {
                    v13_35 = 16384;
                }
                v12_0 |= v13_35;
            }
        } else {
            v12_0 |= 24576;
        }
        kotlin.jvm.functions.Function1 v13_3;
        if ((p68 & 32) == 0) {
            if ((458752 & p66) == 0) {
                if (!v11_2.changedInstance(p55)) {
                    v13_3 = 65536;
                    v12_0 |= v13_3;
                } else {
                    v13_3 = 131072;
                }
            }
        } else {
            v13_3 = 196608;
        }
        kotlin.jvm.functions.Function1 v13_8;
        if ((p68 & 64) == 0) {
            if ((3670016 & p66) == 0) {
                if (!v11_2.changedInstance(p56)) {
                    v13_8 = 524288;
                    v12_0 |= v13_8;
                } else {
                    v13_8 = 1048576;
                }
            }
        } else {
            v13_8 = 1572864;
        }
        kotlin.jvm.functions.Function1 v13_13;
        if ((p68 & 128) == 0) {
            if ((29360128 & p66) == 0) {
                if (!v11_2.changed(p57)) {
                    v13_13 = 4194304;
                    v12_0 |= v13_13;
                } else {
                    v13_13 = 8388608;
                }
            }
        } else {
            v13_13 = 12582912;
        }
        kotlin.jvm.functions.Function1 v13_18;
        if ((p68 & 256) == 0) {
            if ((234881024 & p66) == 0) {
                if (!v11_2.changedInstance(p58)) {
                    v13_18 = 33554432;
                    v12_0 |= v13_18;
                } else {
                    v13_18 = 67108864;
                }
            }
        } else {
            v13_18 = 100663296;
        }
        int v10_2;
        kotlin.jvm.functions.Function1 v13_19 = (p68 & 512);
        if (v13_19 == null) {
            v10_2 = p59;
            if ((p66 & 1879048192) == 0) {
                kotlin.jvm.functions.Function1 v26_1;
                if (!v11_2.changedInstance(p59)) {
                    v26_1 = 268435456;
                } else {
                    v26_1 = 536870912;
                }
                v12_0 |= v26_1;
            }
        } else {
            v12_0 |= 805306368;
            v10_2 = p59;
        }
        kotlin.jvm.functions.Function1 v27_0;
        kotlin.jvm.functions.Function1 v26_3;
        kotlin.jvm.functions.Function0 v0_0 = (p68 & 1024);
        if (v0_0 == null) {
            if ((p67 & 14) != 0) {
                v26_3 = v0_0;
                v27_0 = p67;
            } else {
                kotlin.jvm.functions.Function1 v27_2;
                v26_3 = v0_0;
                if (!v11_2.changedInstance(p60)) {
                    v27_2 = 2;
                } else {
                    v27_2 = 4;
                }
                v27_0 = (p67 | v27_2);
            }
        } else {
            v27_0 = (p67 | 6);
            v26_3 = v0_0;
        }
        androidx.compose.runtime.Composer$Companion v28_1;
        kotlin.jvm.functions.Function0 v0_2 = (p68 & 2048);
        if (v0_2 == null) {
            if ((p67 & 112) != 0) {
                v28_1 = v0_2;
            } else {
                v28_1 = v0_2;
                if (v11_2.changedInstance(p61)) {
                    v17_0 = 32;
                }
                v27_0 |= v17_0;
            }
        } else {
            v27_0 |= 48;
            v28_1 = v0_2;
        }
        kotlin.jvm.functions.Function0 v0_7;
        kotlin.jvm.functions.Function0 v0_4 = v27_0;
        kotlin.jvm.functions.Function1 v1_1 = (p68 & 4096);
        if (v1_1 == null) {
            int v17_1 = v0_4;
            if ((p67 & 896) == 0) {
                if (v11_2.changedInstance(p62)) {
                    v19_0 = 256;
                }
                v17_1 |= v19_0;
            }
            v0_7 = v17_1;
        } else {
            v0_7 = (v0_4 | 384);
        }
        kotlin.jvm.functions.Function0 v0_10;
        kotlin.jvm.functions.Function1 v1_2 = (p68 & 8192);
        if (v1_2 == null) {
            int v18_1 = v0_7;
            if ((p67 & 7168) == 0) {
                if (v11_2.changedInstance(p63)) {
                    v21_0 = 2048;
                }
                v18_1 |= v21_0;
            }
            v0_10 = v18_1;
        } else {
            v0_10 = (v0_7 | 3072);
        }
        kotlin.jvm.functions.Function0 v0_12;
        kotlin.jvm.functions.Function1 v1_3 = (p68 & 16384);
        if (v1_3 == null) {
            com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$9$1$1 v19_4;
            if ((p67 & 57344) != 0) {
                v19_4 = v0_10;
            } else {
                if (v11_2.changedInstance(p64)) {
                    v23_0 = 16384;
                }
                v19_4 = (v0_10 | v23_0);
            }
            v0_12 = v19_4;
        } else {
            v0_12 = (v0_10 | 24576);
        }
        if (((v12_0 & 1533916891) == 306783378) && (((46811 & v0_12) == 9362) && (v11_2.getSkipping()))) {
            v11_2.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v12_1 = p61;
            kotlin.jvm.functions.Function1 v13_20 = p62;
            kotlin.jvm.functions.Function0 v14_1 = p63;
            kotlin.jvm.functions.Function0 v15_1 = p64;
            kotlin.jvm.functions.Function1 v1_8 = v11_2;
            kotlin.jvm.functions.Function1 v11_0 = p60;
        } else {
            kotlin.jvm.functions.Function1 v1_9;
            if (v13_19 == null) {
                v1_9 = v10_2;
            } else {
                v1_9 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$1.a;
            }
            kotlin.Unit v2_3;
            if (v26_3 == null) {
                v2_3 = p60;
            } else {
                v2_3 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$2.a;
            }
            int v10_9;
            if (v28_1 == null) {
                v10_9 = p61;
            } else {
                v10_9 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$3.a;
            }
            kotlin.jvm.functions.Function1 v13_21;
            if (v1_1 == null) {
                v13_21 = p62;
            } else {
                v13_21 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$4.a;
            }
            kotlin.jvm.functions.Function1 v26_5;
            if (v1_2 == null) {
                v26_5 = p63;
            } else {
                v26_5 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$5.a;
            }
            kotlin.jvm.functions.Function1 v27_3;
            if (v1_3 == null) {
                v27_3 = p64;
            } else {
                v27_3 = com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$6.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(638998145, v12_0, v0_12, "com.yunke.helper.ui.newMain.screen.HomeScreen (HomeScreen.kt:65)");
            }
            v11_2.startReplaceableGroup(-492369756);
            Object v4_1 = v11_2.rememberedValue();
            androidx.compose.runtime.Composer$Companion v28_2 = androidx.compose.runtime.Composer.Companion;
            com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$10 v65_1 = v0_12;
            if (v4_1 == v28_2.getEmpty()) {
                v4_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v11_2.updateRememberedValue(v4_1);
            }
            v11_2.endReplaceableGroup();
            Object v4_3 = ((androidx.compose.runtime.MutableState) v4_1);
            int v3_4 = p50.m();
            v11_2.startReplaceableGroup(1157296644);
            int v17_6 = v11_2.changed(v4_3);
            kotlin.jvm.functions.Function0 v0_15 = v11_2.rememberedValue();
            if ((v17_6 != 0) || (v0_15 == v28_2.getEmpty())) {
                v0_15 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$7$1(v4_3, 0);
                v11_2.updateRememberedValue(v0_15);
            }
            v11_2.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v3_4, ((kotlin.jvm.functions.Function2) v0_15), v11_2, 64);
            v11_2.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v0_19 = v11_2.rememberedValue();
            if (v0_19 == v28_2.getEmpty()) {
                v0_19 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onToggleExpand$1$1(v4_3);
                v11_2.updateRememberedValue(v0_19);
            }
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v0_21 = ((kotlin.jvm.functions.Function1) v0_19);
            v11_2.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v5_3 = v11_2.changed(v1_9);
            int v3_7 = v11_2.rememberedValue();
            if ((v5_3 != null) || (v3_7 == v28_2.getEmpty())) {
                v3_7 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onCardAction$1$1(v1_9);
                v11_2.updateRememberedValue(v3_7);
            }
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_6 = ((kotlin.jvm.functions.Function2) v3_7);
            v11_2.startReplaceableGroup(511388516);
            int v17_8 = (v11_2.changed(v1_9) | v11_2.changed(v2_3));
            int v3_10 = v11_2.rememberedValue();
            int v63_1 = v0_21;
            if ((v17_8 != 0) || (v3_10 == v28_2.getEmpty())) {
                v3_10 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onCardDownload$1$1(v2_3, v1_9);
                v11_2.updateRememberedValue(v3_10);
            }
            v11_2.endReplaceableGroup();
            int v3_12 = ((kotlin.jvm.functions.Function1) v3_10);
            v11_2.startReplaceableGroup(511388516);
            int v64_1 = (v11_2.changed(v1_9) | v11_2.changed(v10_9));
            kotlin.jvm.functions.Function0 v0_26 = v11_2.rememberedValue();
            kotlin.jvm.functions.Function1 v29_1 = v2_3;
            if ((v64_1 != 0) || (v0_26 == v28_2.getEmpty())) {
                v0_26 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onCardShare$1$1(v10_9, v1_9);
                v11_2.updateRememberedValue(v0_26);
            }
            v11_2.endReplaceableGroup();
            kotlin.Unit v2_5 = (v65_1 >> 3);
            int v64_2 = ((kotlin.jvm.functions.Function1) v0_26);
            v11_2.startReplaceableGroup(511388516);
            int v17_11 = (v11_2.changed(v1_9) | v11_2.changed(v13_21));
            kotlin.jvm.functions.Function0 v0_32 = v11_2.rememberedValue();
            kotlin.jvm.functions.Function1 v30_0 = v3_12;
            if ((v17_11 != 0) || (v0_32 == v28_2.getEmpty())) {
                v0_32 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onCardForward$1$1(v13_21, v1_9);
                v11_2.updateRememberedValue(v0_32);
            }
            int v32;
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v0_34 = ((kotlin.jvm.functions.Function1) v0_32);
            v11_2.startReplaceableGroup(-492369756);
            int v3_15 = v11_2.rememberedValue();
            kotlin.jvm.functions.Function1 v31 = v0_34;
            if (v3_15 != v28_2.getEmpty()) {
                v32 = v1_9;
            } else {
                v32 = v1_9;
                v3_15 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(0, 0, 2, 0);
                v11_2.updateRememberedValue(v3_15);
            }
            Object v4_5;
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v0_38 = ((androidx.compose.runtime.MutableState) v3_15);
            v11_2.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v1_11 = v11_2.rememberedValue();
            androidx.compose.runtime.MutableState v33 = v4_3;
            if (v1_11 != v28_2.getEmpty()) {
                v4_5 = 0;
            } else {
                v4_5 = 0;
                v1_11 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v11_2.updateRememberedValue(v1_11);
            }
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v1_13 = ((androidx.compose.runtime.MutableState) v1_11);
            v11_2.startReplaceableGroup(-492369756);
            int v3_20 = v11_2.rememberedValue();
            kotlin.jvm.functions.Function2 v35 = v5_6;
            if (v3_20 == v28_2.getEmpty()) {
                v3_20 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(v4_5, v4_5, 2, v4_5);
                v11_2.updateRememberedValue(v3_20);
            }
            v11_2.endReplaceableGroup();
            int v3_21 = ((androidx.compose.runtime.MutableState) v3_20);
            v11_2.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v5_10 = v11_2.rememberedValue();
            if (v5_10 == v28_2.getEmpty()) {
                v5_10 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onMessageMediaClick$1$1(v0_38, v1_13, v3_21);
                v11_2.updateRememberedValue(v5_10);
            }
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_12 = ((kotlin.jvm.functions.Function1) v5_10);
            v11_2.startReplaceableGroup(-492369756);
            Object v4_9 = v11_2.rememberedValue();
            kotlin.jvm.functions.Function1 v36 = v5_12;
            if (v4_9 == v28_2.getEmpty()) {
                v4_9 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onImagesClick$1$1(v0_38, v1_13);
                v11_2.updateRememberedValue(v4_9);
            }
            v11_2.endReplaceableGroup();
            Object v4_11 = ((kotlin.jvm.functions.Function2) v4_9);
            v11_2.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v5_15 = v11_2.rememberedValue();
            androidx.compose.runtime.MutableState v37 = v0_38;
            if (v5_15 == v28_2.getEmpty()) {
                v5_15 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$onVideoClick$1$1(v3_21);
                v11_2.updateRememberedValue(v5_15);
            }
            int v40;
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v5_17 = ((kotlin.jvm.functions.Function1) v5_15);
            androidx.compose.runtime.MutableState v38 = v1_13;
            kotlin.jvm.functions.Function0 v0_41 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(0, 0, v11_2, 0, 3);
            v11_2.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v1_16 = v11_2.rememberedValue();
            androidx.compose.runtime.MutableState v39 = v3_21;
            if (v1_16 != v28_2.getEmpty()) {
                v40 = v4_11;
            } else {
                v40 = v4_11;
                v1_16 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v11_2.updateRememberedValue(v1_16);
            }
            int v3_28;
            v11_2.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v1_18 = ((androidx.compose.runtime.MutableState) v1_16);
            if ((p57.getItemCount() != 0) || ((p57.getLoadState().getRefresh() instanceof androidx.paging.LoadState$Loading))) {
                v3_28 = 0;
            } else {
                v3_28 = 1;
            }
            v11_2.startReplaceableGroup(-492369756);
            Object v4_14 = v11_2.rememberedValue();
            int v42 = v3_28;
            if (v4_14 == v28_2.getEmpty()) {
                v4_14 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$recommendPinned$2$1(v0_41));
                v11_2.updateRememberedValue(v4_14);
            }
            v11_2.endReplaceableGroup();
            Object v4_15 = ((androidx.compose.runtime.State) v4_14);
            v11_2.startReplaceableGroup(-492369756);
            int v3_33 = v11_2.rememberedValue();
            com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel v59_1 = v4_15;
            if (v3_33 == v28_2.getEmpty()) {
                v3_33 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$listViewportPx$2$1(v0_41));
                v11_2.updateRememberedValue(v3_33);
            }
            Object v4_18;
            v11_2.endReplaceableGroup();
            int v3_36 = ((androidx.compose.runtime.State) v3_33);
            if ((!com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$25(v59_1)) || (v42 == 0)) {
                v4_18 = com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$22(v1_18);
            } else {
                v4_18 = 0;
            }
            kotlin.jvm.functions.Function0 v6_2;
            androidx.compose.runtime.State v43 = v3_36;
            int v3_37 = Integer.valueOf(p57.getItemCount());
            int v44 = v4_18;
            Object v4_19 = p50.m();
            kotlin.jvm.functions.Function1 v45 = v5_17;
            v11_2.startReplaceableGroup(511388516);
            kotlin.jvm.functions.Function1 v62_1 = (v11_2.changed(v0_41) | v11_2.changed(v1_18));
            kotlin.jvm.functions.Function0 v5_21 = v11_2.rememberedValue();
            if ((v62_1 == null) && (v5_21 != v28_2.getEmpty())) {
                v6_2 = 0;
            } else {
                v6_2 = 0;
                v5_21 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$8$1(v0_41, v1_18, 0);
                v11_2.updateRememberedValue(v5_21);
            }
            v11_2.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.LaunchedEffect(v3_37, v4_19, ((kotlin.jvm.functions.Function2) v5_21), v11_2, 512);
            kotlin.jvm.functions.Function1 v1_20 = androidx.compose.ui.Modifier.Companion;
            Object v4_22 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_20, 0, 1, v6_2), com.yunke.helper.compose.theme.AppColors.a.a1(), 0, 2, 0);
            v11_2.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function0 v5_25 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function0 v6_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_25.getTopStart(), 0, v11_2, 0);
            v11_2.startReplaceableGroup(-1323940314);
            int v3_43 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.lazy.LazyListState v46 = v0_41;
            kotlin.jvm.functions.Function0 v0_44 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v17_15 = v4_22;
            Object v4_25 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v47_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Alignment$Companion v48 = v5_25;
            kotlin.jvm.functions.Function0 v5_26 = v47_0.getConstructor();
            int v7_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v17_15);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v5_26);
            }
            v11_2.disableReusing();
            kotlin.jvm.functions.Function0 v5_27 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v5_27, v6_4, v47_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_27, v3_43, v47_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_27, v0_44, v47_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_27, v4_25, v47_0.getSetViewConfiguration());
            v11_2.enableReusing();
            v7_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            androidx.compose.runtime.MutableState v23_1 = v11_2;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230912, v11_2, 0), 0, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_20, 0, 1, 0), 1055683589, 0, 2, 0), v48.getTopStart()), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v23_1, 24632, 104);
            kotlin.jvm.functions.Function0 v0_50 = v23_1;
            int v3_48 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_20, 0, 1, 0), v0_50, 6);
            v0_50.startReplaceableGroup(-483455358);
            Object v4_34 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v48.getStart(), v0_50, 0);
            v0_50.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v5_34 = ((androidx.compose.ui.unit.Density) v0_50.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v6_12 = ((androidx.compose.ui.unit.LayoutDirection) v0_50.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_7 = ((androidx.compose.ui.platform.ViewConfiguration) v0_50.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function1 v8_3 = v47_0.getConstructor();
            int v3_49 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_48);
            if (v0_50.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v0_50.startReusableNode();
            if (!v0_50.getInserting()) {
                v0_50.useNode();
            } else {
                v0_50.createNode(v8_3);
            }
            int v3_55;
            v0_50.disableReusing();
            kotlin.jvm.functions.Function1 v8_4 = androidx.compose.runtime.Updater.constructor-impl(v0_50);
            androidx.compose.runtime.Updater.set-impl(v8_4, v4_34, v47_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v5_34, v47_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v6_12, v47_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v7_7, v47_0.getSetViewConfiguration());
            v0_50.enableReusing();
            v3_49.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v0_50)), v0_50, Integer.valueOf(0));
            v0_50.startReplaceableGroup(2058660585);
            int v21_3 = v0_50;
            int v18_7 = v26_5;
            com.yunke.helper.compose.components.PageTitleBarKt.PageTitleBar-FJfuzF0("首页", 2131231515, v18_7, 0, com.yunke.helper.compose.theme.AppDimensions.a.K8(), v21_3, ((v2_5 & 896) | 24582), 8);
            kotlin.jvm.functions.Function0 v41 = v18_7;
            kotlin.jvm.functions.Function1 v20_6 = v27_3;
            kotlin.jvm.functions.Function1 v27_4 = v10_9;
            kotlin.jvm.functions.Function1 v30_1 = v13_21;
            kotlin.jvm.functions.Function0 v0_53 = v20_6;
            kotlin.jvm.functions.Function1 v20_7 = v21_3;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_20, 0, 1, 0), v46, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$9$1$1(p57, p50, p58, v63_1, v35, v30_0, v64_2, v31, v36, v40, v45, v42, v44, p51, p52, p53, p54, p55, p56, v20_6, v12_0, v65_1, v33, v59_1, v43), v20_7, 6, 252);
            v1_8 = v20_7;
            v1_8.endReplaceableGroup();
            v1_8.endNode();
            v1_8.endReplaceableGroup();
            v1_8.endReplaceableGroup();
            kotlin.Unit v2_9 = com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$10(v37);
            v1_8.startReplaceableGroup(1269249620);
            if (v2_9 != null) {
                v3_55 = 1157296644;
                v1_8.startReplaceableGroup(1157296644);
                Object v4_42 = v37;
                kotlin.jvm.functions.Function0 v5_37 = v1_8.changed(v4_42);
                kotlin.jvm.functions.Function0 v6_15 = v1_8.rememberedValue();
                if ((v5_37 != null) || (v6_15 == v28_2.getEmpty())) {
                    v6_15 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$9$2$1$1(v4_42);
                    v1_8.updateRememberedValue(v6_15);
                }
                v1_8.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaImageViewerPager(v2_9, ((kotlin.jvm.functions.Function0) v6_15), com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$13(v38), v1_8, 8, 0);
            } else {
                v3_55 = 1157296644;
            }
            v1_8.endReplaceableGroup();
            kotlin.Unit v2_10 = com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$16(v39);
            v1_8.startReplaceableGroup(54183578);
            if (v2_10 != null) {
                v1_8.startReplaceableGroup(v3_55);
                int v3_56 = v39;
                Object v4_45 = v1_8.changed(v3_56);
                kotlin.jvm.functions.Function0 v5_40 = v1_8.rememberedValue();
                if ((v4_45 != null) || (v5_40 == v28_2.getEmpty())) {
                    v5_40 = new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$9$3$1$1(v3_56);
                    v1_8.updateRememberedValue(v5_40);
                }
                v1_8.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MediaViewerKt.MediaVideoViewer(v2_10, ((kotlin.jvm.functions.Function0) v5_40), v1_8, 0);
            }
            v1_8.endReplaceableGroup();
            v1_8.endReplaceableGroup();
            v1_8.endNode();
            v1_8.endReplaceableGroup();
            v1_8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v15_1 = v0_53;
            v12_1 = v27_4;
            v11_0 = v29_1;
            v13_20 = v30_1;
            v10_2 = v32;
            v14_1 = v41;
        }
        kotlin.jvm.functions.Function0 v0_55 = v1_8.endRestartGroup();
        if (v0_55 != null) {
            v0_55.updateScope(new com.yunke.helper.ui.newMain.screen.HomeScreenKt$HomeScreen$10(p50, p51, p52, p53, p54, p55, p56, p57, p58, v10_2, v11_0, v12_1, v13_20, v14_1, v15_1, p66, p67, p68));
            return;
        } else {
            return;
        }
    }

    private static final String HomeScreen$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final java.util.List HomeScreen$lambda$10(androidx.compose.runtime.MutableState p0)
    {
        return ((java.util.List) p0.getValue());
    }

    private static final void HomeScreen$lambda$11(androidx.compose.runtime.MutableState p0, java.util.List p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final int HomeScreen$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void HomeScreen$lambda$14(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel HomeScreen$lambda$16(androidx.compose.runtime.MutableState p0)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel) p0.getValue());
    }

    private static final void HomeScreen$lambda$17(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void HomeScreen$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final int HomeScreen$lambda$22(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void HomeScreen$lambda$23(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final boolean HomeScreen$lambda$25(androidx.compose.runtime.State p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final int HomeScreen$lambda$27(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    public static final synthetic String access$HomeScreen$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$1(p0);
    }

    public static final synthetic void access$HomeScreen$lambda$11(androidx.compose.runtime.MutableState p0, java.util.List p1)
    {
        com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$11(p0, p1);
        return;
    }

    public static final synthetic void access$HomeScreen$lambda$14(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$14(p0, p1);
        return;
    }

    public static final synthetic void access$HomeScreen$lambda$17(androidx.compose.runtime.MutableState p0, com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel p1)
    {
        com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$17(p0, p1);
        return;
    }

    public static final synthetic void access$HomeScreen$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$2(p0, p1);
        return;
    }

    public static final synthetic int access$HomeScreen$lambda$22(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$22(p0);
    }

    public static final synthetic void access$HomeScreen$lambda$23(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$23(p0, p1);
        return;
    }

    public static final synthetic boolean access$HomeScreen$lambda$25(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$25(p0);
    }

    public static final synthetic int access$HomeScreen$lambda$27(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.screen.HomeScreenKt.HomeScreen$lambda$27(p0);
    }

    public static final synthetic Integer access$stickyScrollDeficitPx(androidx.compose.foundation.lazy.LazyListLayoutInfo p0)
    {
        return com.yunke.helper.ui.newMain.screen.HomeScreenKt.stickyScrollDeficitPx(p0);
    }

    private static final Integer stickyScrollDeficitPx(androidx.compose.foundation.lazy.LazyListLayoutInfo p7)
    {
        int v0_2 = ((androidx.compose.foundation.lazy.LazyListItemInfo) kotlin.collections.CollectionsKt.firstOrNull(p7.getVisibleItemsInfo()));
        Object v1_0 = 0;
        if (v0_2 != 0) {
            if (v0_2.getIndex() == 0) {
                int v2_2 = ((androidx.compose.foundation.lazy.LazyListItemInfo) kotlin.collections.CollectionsKt.lastOrNull(p7.getVisibleItemsInfo()));
                if (v2_2 != 0) {
                    if ((p7.getTotalItemsCount() != 0) && (v2_2.getIndex() == (p7.getTotalItemsCount() - 1))) {
                        int v3_3 = p7.getVisibleItemsInfo().iterator();
                        while (v3_3.hasNext()) {
                            int v4_3 = v3_3.next();
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((androidx.compose.foundation.lazy.LazyListItemInfo) v4_3).getKey(), "recommend_pinned")) {
                                v1_0 = v4_3;
                                break;
                            }
                        }
                        Object v1_1 = ((androidx.compose.foundation.lazy.LazyListItemInfo) v1_0);
                        if (v1_1 != null) {
                            int v4_6;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2.getKey(), "recommend_scroll_filler")) {
                                v4_6 = 0;
                            } else {
                                v4_6 = v2_2.getSize();
                            }
                            return Integer.valueOf(kotlin.ranges.RangesKt.coerceAtLeast(((v1_1.getOffset() - v0_2.getOffset()) - ((((v2_2.getOffset() + v2_2.getSize()) - v0_2.getOffset()) - v4_6) - (p7.getViewportEndOffset() - p7.getViewportStartOffset()))), 0));
                        } else {
                            return Integer.valueOf(0);
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }
}
