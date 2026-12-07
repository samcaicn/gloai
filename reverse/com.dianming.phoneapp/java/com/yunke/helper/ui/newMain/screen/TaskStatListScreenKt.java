package com.yunke.helper.ui.newMain.screen;
public final class TaskStatListScreenKt {

    private static final void TaskStatList(com.yunke.helper.ui.newMain.model.TaskStatSection p17, androidx.paging.compose.LazyPagingItems p18, kotlin.jvm.functions.Function1 p19, androidx.compose.runtime.Composer p20, int p21)
    {
        com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$2 v5_0;
        androidx.compose.runtime.Composer v14 = p20.startRestartGroup(-379038277);
        if ((p21 & 14) != 0) {
            v5_0 = p21;
        } else {
            com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$2 v5_2;
            if (!v14.changed(p17)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p21);
        }
        if ((p21 & 112) == 0) {
            androidx.compose.foundation.layout.PaddingValues v7_2;
            if (!v14.changed(p18)) {
                v7_2 = 16;
            } else {
                v7_2 = 32;
            }
            v5_0 |= v7_2;
        }
        if ((p21 & 896) == 0) {
            androidx.compose.foundation.layout.PaddingValues v7_5;
            if (!v14.changedInstance(p19)) {
                v7_5 = 128;
            } else {
                v7_5 = 256;
            }
            v5_0 |= v7_5;
        }
        if (((v5_0 & 731) == 146) && (v14.getSkipping())) {
            v14.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-379038277, v5_0, -1, "com.yunke.helper.ui.newMain.screen.TaskStatList (TaskStatListScreen.kt:175)");
            }
            androidx.compose.foundation.layout.PaddingValues v7_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v7_11.Zf(), 0, 2, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, 0, 0, v7_11.Bf(), 7, 0), 0, androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v7_11.Se()), 0, 0, 0, new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$1(p18, p17, p19, v5_0), v14, 24966, 234);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v4_5 = v14.endRestartGroup();
        if (v4_5 != null) {
            v4_5.updateScope(new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatList$2(p17, p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    public static final void TaskStatListContent(com.yunke.helper.ui.newMain.model.TaskStatSection p43, androidx.paging.compose.LazyPagingItems p44, kotlin.jvm.functions.Function0 p45, kotlin.jvm.functions.Function1 p46, androidx.compose.runtime.Composer p47, int p48)
    {
        androidx.compose.ui.unit.LayoutDirection v4_7;
        com.yunke.helper.ui.newMain.model.TaskStatSection v1_0 = p43;
        kotlin.jvm.functions.Function1 v11_1 = p46;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "section");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "pagingItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "onTaskAction");
        int v5_0 = p47.startRestartGroup(228793248);
        if ((p48 & 14) != 0) {
            v4_7 = p48;
        } else {
            androidx.compose.ui.unit.LayoutDirection v4_9;
            if (!v5_0.changed(p43)) {
                v4_9 = 2;
            } else {
                v4_9 = 4;
            }
            v4_7 = (v4_9 | p48);
        }
        if ((p48 & 112) == 0) {
            androidx.paging.compose.LazyPagingItems v6_11;
            if (!v5_0.changed(p44)) {
                v6_11 = 16;
            } else {
                v6_11 = 32;
            }
            v4_7 |= v6_11;
        }
        if ((p48 & 896) == 0) {
            androidx.paging.compose.LazyPagingItems v6_19;
            if (!v5_0.changedInstance(p45)) {
                v6_19 = 128;
            } else {
                v6_19 = 256;
            }
            v4_7 |= v6_19;
        }
        if ((p48 & 7168) == 0) {
            androidx.paging.compose.LazyPagingItems v6_22;
            if (!v5_0.changedInstance(p46)) {
                v6_22 = 1024;
            } else {
                v6_22 = 2048;
            }
            v4_7 |= v6_22;
        }
        androidx.paging.compose.LazyPagingItems v6_18;
        androidx.compose.runtime.Composer v8_6 = v4_7;
        if (((v8_6 & 5851) == 1170) && (v5_0.getSkipping())) {
            v5_0.skipToGroupEnd();
            v6_18 = p44;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(228793248, v8_6, -1, "com.yunke.helper.ui.newMain.screen.TaskStatListContent (TaskStatListScreen.kt:74)");
            }
            int v23_3;
            kotlin.jvm.functions.Function2 v9_6 = p44.getLoadState().getRefresh();
            if (p44.getItemCount() != 0) {
                v23_3 = 0;
            } else {
                v23_3 = 1;
            }
            int v24_3 = androidx.paging.compose.LazyPagingItems.$stable;
            androidx.compose.ui.Modifier v14_11 = (v8_6 >> 3);
            long v3_22 = com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState(p44, new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListContent$1(p44), 0, v5_0, (v24_3 | (v14_11 & 14)), 4);
            boolean v2_19 = v3_22.a();
            boolean v38 = v3_22.b();
            long v3_24 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v39 = com.yunke.helper.compose.theme.AppColors.a;
            long v7_0 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_24, 0, 1, 0), v39.b3(), 0, 2, 0);
            v5_0.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v40 = androidx.compose.ui.Alignment.Companion;
            long v15_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v40.getTopStart(), 0, v5_0, 0);
            int v16_0 = v7_0;
            v5_0.startReplaceableGroup(-1323940314);
            long v7_4 = ((androidx.compose.ui.unit.Density) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_2 = ((androidx.compose.ui.unit.LayoutDirection) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.paging.compose.LazyPagingItems v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v28_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function2 v10_0 = v28_0.getConstructor();
            String v13_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_0);
            if (v5_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_0.startReusableNode();
            if (!v5_0.getInserting()) {
                v5_0.useNode();
            } else {
                v5_0.createNode(v10_0);
            }
            v5_0.disableReusing();
            kotlin.jvm.functions.Function2 v10_1 = androidx.compose.runtime.Updater.constructor-impl(v5_0);
            androidx.compose.runtime.Updater.set-impl(v10_1, v15_2, v28_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_4, v28_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v4_2, v28_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_2, v28_0.getSetViewConfiguration());
            v5_0.enableReusing();
            v13_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_0)), v5_0, Integer.valueOf(0));
            v5_0.startReplaceableGroup(2058660585);
            int v20_1 = v5_0;
            long v7_6 = v14_11;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v5_0, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_24, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v20_1, 25016, 104);
            String v13_2 = v20_1;
            androidx.compose.ui.Modifier v14_2 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_24, 0, 1, 0), v13_2, 6);
            v13_2.startReplaceableGroup(-483455358);
            int v16_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.paging.compose.LazyPagingItems v6_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16_5.getTop(), v40.getStart(), v13_2, 0);
            v13_2.startReplaceableGroup(-1323940314);
            int v5_4 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function2 v10_7 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.compose.theme.AppDimensions v0_13 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v15_6 = v28_0.getConstructor();
            androidx.compose.ui.Modifier v14_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_2);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v15_6);
            }
            v13_2.disableReusing();
            long v15_7 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            int v20_4 = v2_19;
            androidx.compose.runtime.Updater.set-impl(v15_7, v6_6, v28_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_7, v5_4, v28_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_7, v10_7, v28_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_7, v0_13, v28_0.getSetViewConfiguration());
            v13_2.enableReusing();
            v14_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v12_0 = v3_24;
            long v17_4 = v8_6;
            androidx.compose.runtime.Composer v8_0 = v13_2;
            int v41 = v7_6;
            String v13_3 = v20_4;
            long v15_9 = 1;
            androidx.compose.ui.Modifier v14_5 = v9_6;
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw(p43.e(), p45, 2131231884, 0, 0, 0, v8_0, (v7_6 & 112), 56);
            v5_0 = v8_0;
            boolean v2_8 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v12_0, 0, 1, 0), v13_3);
            v5_0.startReplaceableGroup(733328855);
            androidx.compose.ui.unit.LayoutDirection v4_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v40.getTopStart(), 0, v5_0, 0);
            v5_0.startReplaceableGroup(-1323940314);
            androidx.paging.compose.LazyPagingItems v6_14 = ((androidx.compose.ui.unit.Density) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v7_11 = ((androidx.compose.ui.unit.LayoutDirection) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function2 v9_1 = v28_0.getConstructor();
            boolean v2_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_8);
            if (v5_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_0.startReusableNode();
            if (!v5_0.getInserting()) {
                v5_0.useNode();
            } else {
                v5_0.createNode(v9_1);
            }
            boolean v2_12;
            v5_0.disableReusing();
            kotlin.jvm.functions.Function2 v9_2 = androidx.compose.runtime.Updater.constructor-impl(v5_0);
            androidx.compose.runtime.Updater.set-impl(v9_2, v4_12, v28_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_2, v6_14, v28_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_2, v7_11, v28_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_2, v8_3, v28_0.getSetViewConfiguration());
            v5_0.enableReusing();
            v2_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_0)), v5_0, Integer.valueOf(0));
            v5_0.startReplaceableGroup(2058660585);
            if ((v23_3 == 0) || (!(v14_5 instanceof androidx.paging.LoadState$Loading))) {
                v2_12 = v13_3;
                if ((v23_3 == 0) || (!(v14_5 instanceof androidx.paging.LoadState$Error))) {
                    v6_18 = p44;
                    v5_0.startReplaceableGroup(123069181);
                    v1_0 = p43;
                    v11_1 = p46;
                    com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt.TaskStatList(p43, p44, p46, v5_0, ((((v17_4 & 14) | (v24_3 << 3)) | (v17_4 & 112)) | (v41 & 896)));
                    v5_0.endReplaceableGroup();
                } else {
                    v5_0.startReplaceableGroup(123067967);
                    long v3_6 = v40.getCenterHorizontally();
                    androidx.compose.ui.unit.LayoutDirection v4_18 = v16_5.getCenter();
                    v6_18 = p44;
                    com.yunke.helper.ui.newMain.model.TaskStatSection v1_7 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v12_0, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v5_0, 0, 1), 0, 0, 0, 14, 0), 0, 0, 0, new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListContent$2$1$1$2(p44), 7, 0);
                    v5_0.startReplaceableGroup(-483455358);
                    long v3_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v4_18, v3_6, v5_0, 54);
                    v5_0.startReplaceableGroup(-1323940314);
                    com.yunke.helper.compose.theme.AppDimensions v0_26 = ((androidx.compose.ui.unit.Density) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    androidx.compose.ui.unit.LayoutDirection v4_21 = ((androidx.compose.ui.unit.LayoutDirection) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    long v7_18 = ((androidx.compose.ui.platform.ViewConfiguration) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    androidx.compose.runtime.Composer v8_4 = v28_0.getConstructor();
                    com.yunke.helper.ui.newMain.model.TaskStatSection v1_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_7);
                    if (v5_0.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v5_0.startReusableNode();
                    if (!v5_0.getInserting()) {
                        v5_0.useNode();
                    } else {
                        v5_0.createNode(v8_4);
                    }
                    v5_0.disableReusing();
                    androidx.compose.runtime.Composer v8_5 = androidx.compose.runtime.Updater.constructor-impl(v5_0);
                    androidx.compose.runtime.Updater.set-impl(v8_5, v3_7, v28_0.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v8_5, v0_26, v28_0.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v8_5, v4_21, v28_0.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v8_5, v7_18, v28_0.getSetViewConfiguration());
                    v5_0.enableReusing();
                    v1_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_0)), v5_0, Integer.valueOf(0));
                    v5_0.startReplaceableGroup(2058660585);
                    com.yunke.helper.compose.theme.AppDimensions v0_32 = com.yunke.helper.compose.theme.AppDimensions.a;
                    int v34_1 = v5_0;
                    androidx.compose.material3.TextKt.Text--4IGK_g("网络异常,稍后重试", 0, v39.J3(), v0_32.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v34_1, 3462, 0, 131058);
                    androidx.compose.material3.TextKt.Text--4IGK_g("点击重试", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_0, 0, v0_32.Se(), 0, 0, 13, 0), v39.I0(), v0_32.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v34_1, 3510, 0, 131056);
                    v5_0.endReplaceableGroup();
                    v5_0.endNode();
                    v5_0.endReplaceableGroup();
                    v5_0.endReplaceableGroup();
                    v5_0.endReplaceableGroup();
                    v1_0 = p43;
                    v11_1 = p46;
                }
            } else {
                v5_0.startReplaceableGroup(123067385);
                boolean v2_14 = v40.getCenter();
                com.yunke.helper.ui.newMain.model.TaskStatSection v1_9 = androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v12_0, 0, v15_9, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v5_0, 0, v15_9), 0, 0, 0, 14, 0);
                v5_0.startReplaceableGroup(733328855);
                boolean v2_15 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_14, 0, v5_0, 6);
                v5_0.startReplaceableGroup(-1323940314);
                com.yunke.helper.compose.theme.AppDimensions v0_35 = ((androidx.compose.ui.unit.Density) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v3_15 = ((androidx.compose.ui.unit.LayoutDirection) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.unit.LayoutDirection v4_26 = ((androidx.compose.ui.platform.ViewConfiguration) v5_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.paging.compose.LazyPagingItems v6_24 = v28_0.getConstructor();
                com.yunke.helper.ui.newMain.model.TaskStatSection v1_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_9);
                if (v5_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v5_0.startReusableNode();
                if (!v5_0.getInserting()) {
                    v5_0.useNode();
                } else {
                    v5_0.createNode(v6_24);
                }
                v5_0.disableReusing();
                androidx.paging.compose.LazyPagingItems v6_25 = androidx.compose.runtime.Updater.constructor-impl(v5_0);
                androidx.compose.runtime.Updater.set-impl(v6_25, v2_15, v28_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_25, v0_35, v28_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_25, v3_15, v28_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_25, v4_26, v28_0.getSetViewConfiguration());
                v5_0.enableReusing();
                v1_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_0)), v5_0, Integer.valueOf(0));
                v5_0.startReplaceableGroup(2058660585);
                v2_12 = v13_3;
                androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(0, v39.I0(), 0, 0, 0, v5_0, 48, 29);
                v5_0.endReplaceableGroup();
                v5_0.endNode();
                v5_0.endReplaceableGroup();
                v5_0.endReplaceableGroup();
                v5_0.endReplaceableGroup();
                v1_0 = p43;
                v6_18 = p44;
            }
            com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v38, v2_12, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v12_0, v40.getTopCenter()), 0, 0, 0, v5_0, 0, 56);
            v5_0.endReplaceableGroup();
            v5_0.endNode();
            v5_0.endReplaceableGroup();
            v5_0.endReplaceableGroup();
            v5_0.endReplaceableGroup();
            v5_0.endNode();
            v5_0.endReplaceableGroup();
            v5_0.endReplaceableGroup();
            v5_0.endReplaceableGroup();
            v5_0.endNode();
            v5_0.endReplaceableGroup();
            v5_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        long v7_23 = v5_0.endRestartGroup();
        if (v7_23 != 0) {
            v7_23.updateScope(new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListContent$3(v1_0, v6_18, p45, v11_1, p48));
            return;
        } else {
            return;
        }
    }

    public static final void TaskStatListScreen(com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel p8, kotlin.jvm.functions.Function0 p9, kotlin.jvm.functions.Function1 p10, androidx.compose.runtime.Composer p11, int p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "onTaskAction");
        androidx.compose.runtime.Composer v5 = p11.startRestartGroup(-658606954);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-658606954, p12, -1, "com.yunke.helper.ui.newMain.screen.TaskStatListScreen (TaskStatListScreen.kt:54)");
        }
        int v11_3 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p8.d(), 0, 0, 0, v5, 8, 7);
        androidx.paging.compose.LazyPagingItems v2_2 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(p8.c(), 0, v5, 8, 1);
        int v0_3 = androidx.paging.compose.LazyPagingItems.$stable;
        com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingRefresher(com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt.TaskStatListScreen$lambda$0(v11_3), v2_2, v5, (v0_3 << 3));
        int v0_4 = (p12 << 3);
        com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt.TaskStatListContent(p8.e(), v2_2, p9, p10, v5, (((v0_3 << 3) | (v0_4 & 896)) | (v0_4 & 7168)));
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_2 = v5.endRestartGroup();
        if (v9_2 != null) {
            v9_2.updateScope(new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListScreen$1(p8, p9, p10, p12));
            return;
        } else {
            return;
        }
    }

    private static final int TaskStatListScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void TaskStatListScreenPreview(androidx.compose.runtime.Composer p14, int p15)
    {
        androidx.compose.runtime.Composer v7_1 = p14.startRestartGroup(-2002191756);
        if ((p15 == 0) && (v7_1.getSkipping())) {
            v7_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2002191756, p15, -1, "com.yunke.helper.ui.newMain.screen.TaskStatListScreenPreview (TaskStatListScreen.kt:223)");
            }
            v7_1.startReplaceableGroup(-483455358);
            boolean v14_5 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.newMain.model.TaskStatSection v0_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7_1, 0);
            v7_1.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.model.TaskCardUiModel v1_8 = ((androidx.compose.ui.unit.Density) v7_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            boolean v3_3 = ((androidx.compose.ui.unit.LayoutDirection) v7_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListScreenPreview$1$2 v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) v7_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v5_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v6_0 = v5_1.getConstructor();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_5);
            if (v7_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_1.startReusableNode();
            if (!v7_1.getInserting()) {
                v7_1.useNode();
            } else {
                v7_1.createNode(v6_0);
            }
            v7_1.disableReusing();
            int v6_1 = androidx.compose.runtime.Updater.constructor-impl(v7_1);
            androidx.compose.runtime.Updater.set-impl(v6_1, v0_5, v5_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_8, v5_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_3, v5_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_3, v5_1.getSetViewConfiguration());
            v7_1.enableReusing();
            v8_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_1)), v7_1, Integer.valueOf(0));
            v7_1.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.model.TaskStatSection v0_12 = com.yunke.helper.ui.newMain.model.TaskStatSection.e;
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw(v0_12.e(), com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListScreenPreview$1$1.a, 2131231884, 0, 0, 0, v7_1, 54, 56);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_5, com.yunke.helper.compose.theme.AppDimensions.a.Se()), v7_1, 6);
            com.yunke.helper.ui.newMain.model.TaskCardUiModel v1_1 = new com.yunke.helper.ui.newMain.model.TaskCardUiModel;
            v1_1("k1", "七夕客户关怀", "素材快捷群发", "今日09:00", "李经理");
            androidx.compose.runtime.Composer v8_1 = v7_1;
            com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.TaskCard(v1_1, v0_12.d(), v0_12.c(), com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListScreenPreview$1$2.a, 0, 0, 0, v8_1, 28086, 96);
            v7_1 = v8_1;
            v7_1.endReplaceableGroup();
            v7_1.endNode();
            v7_1.endReplaceableGroup();
            v7_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v14_3 = v7_1.endRestartGroup();
        if (v14_3) {
            v14_3.updateScope(new com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt$TaskStatListScreenPreview$2(p15));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$TaskStatList(com.yunke.helper.ui.newMain.model.TaskStatSection p0, androidx.paging.compose.LazyPagingItems p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt.TaskStatList(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$TaskStatListScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.TaskStatListScreenKt.TaskStatListScreenPreview(p0, p1);
        return;
    }
}
