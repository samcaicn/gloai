package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingHomeScreenKt {
    private static final androidx.compose.ui.graphics.Brush HostingHomeStatusBrush;
    private static final androidx.compose.ui.graphics.Brush HostingHomeTitleBrush;

    static HostingHomeScreenKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.M()), androidx.compose.ui.graphics.Color.box-impl(v7.L())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeStatusBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.J()), androidx.compose.ui.graphics.Color.box-impl(v7.I())})), 0, 0, 0, 14, 0);
        return;
    }

    public static final void HostingHomeScreen(com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p23, androidx.paging.compose.LazyPagingItems p24, kotlin.jvm.functions.Function0 p25, kotlin.jvm.functions.Function0 p26, kotlin.jvm.functions.Function1 p27, kotlin.jvm.functions.Function1 p28, kotlin.jvm.functions.Function0 p29, kotlin.jvm.functions.Function0 p30, kotlin.jvm.functions.Function1 p31, androidx.compose.runtime.Composer p32, int p33)
    {
        int v12_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "uiState");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "logItems");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onSettingClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onToggleClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "onFindFriend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "onLookExtension");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "onAnalysisMore");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "onSnsMore");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p31, "onProfileClick");
        int v11_2 = p32.startRestartGroup(1240594621);
        if ((p33 & 14) != 0) {
            v12_0 = p33;
        } else {
            int v12_3;
            if (!v11_2.changed(p23)) {
                v12_3 = 2;
            } else {
                v12_3 = 4;
            }
            v12_0 = (v12_3 | p33);
        }
        if ((p33 & 112) == 0) {
            int v14_14;
            if (!v11_2.changed(p24)) {
                v14_14 = 16;
            } else {
                v14_14 = 32;
            }
            v12_0 |= v14_14;
        }
        if ((p33 & 896) == 0) {
            int v14_17;
            if (!v11_2.changedInstance(p25)) {
                v14_17 = 128;
            } else {
                v14_17 = 256;
            }
            v12_0 |= v14_17;
        }
        if ((p33 & 7168) == 0) {
            int v14_20;
            if (!v11_2.changedInstance(p26)) {
                v14_20 = 1024;
            } else {
                v14_20 = 2048;
            }
            v12_0 |= v14_20;
        }
        if ((57344 & p33) == 0) {
            int v14_24;
            if (!v11_2.changedInstance(p27)) {
                v14_24 = 8192;
            } else {
                v14_24 = 16384;
            }
            v12_0 |= v14_24;
        }
        if ((458752 & p33) == 0) {
            int v14_28;
            if (!v11_2.changedInstance(p28)) {
                v14_28 = 65536;
            } else {
                v14_28 = 131072;
            }
            v12_0 |= v14_28;
        }
        if ((3670016 & p33) == 0) {
            int v14_32;
            if (!v11_2.changedInstance(p29)) {
                v14_32 = 524288;
            } else {
                v14_32 = 1048576;
            }
            v12_0 |= v14_32;
        }
        if ((29360128 & p33) == 0) {
            int v14_0;
            if (!v11_2.changedInstance(p30)) {
                v14_0 = 4194304;
            } else {
                v14_0 = 8388608;
            }
            v12_0 |= v14_0;
        }
        if ((234881024 & p33) == 0) {
            int v14_4;
            if (!v11_2.changedInstance(p31)) {
                v14_4 = 33554432;
            } else {
                v14_4 = 67108864;
            }
            v12_0 |= v14_4;
        }
        if (((191739611 & v12_0) == 38347922) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v5_0 = v11_2;
            int v11_6 = v5_0.endRestartGroup();
            if (v11_6 != 0) {
                v11_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreen$3(p23, p24, p25, p26, p27, p28, p29, p30, p31, p33));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1240594621, v12_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreen (HostingHomeScreen.kt:75)");
            }
            v11_2.startReplaceableGroup(-1977343171);
            if (p23.q() != com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.c) {
                v11_2.endReplaceableGroup();
                boolean v0_4 = androidx.compose.ui.Modifier.Companion;
                long v4_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_4, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.u(), 0, 2, 0);
                v11_2.startReplaceableGroup(733328855);
                androidx.compose.ui.Alignment$Companion v16 = androidx.compose.ui.Alignment.Companion;
                long v6_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v16.getTopStart(), 0, v11_2, 0);
                v11_2.startReplaceableGroup(-1323940314);
                int v8_3 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.runtime.ScopeUpdateScope v9_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.node.ComposeUiNode$Companion v17 = androidx.compose.ui.node.ComposeUiNode.Companion;
                androidx.compose.runtime.ScopeUpdateScope v5_4 = v17.getConstructor();
                long v4_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_1);
                if (v11_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_2.startReusableNode();
                if (!v11_2.getInserting()) {
                    v11_2.useNode();
                } else {
                    v11_2.createNode(v5_4);
                }
                v11_2.disableReusing();
                androidx.compose.runtime.ScopeUpdateScope v5_5 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
                androidx.compose.runtime.Updater.set-impl(v5_5, v6_1, v17.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v5_5, v8_3, v17.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v5_5, v9_3, v17.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v5_5, v10_2, v17.getSetViewConfiguration());
                v11_2.enableReusing();
                v4_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
                v11_2.startReplaceableGroup(2058660585);
                int v8_7 = v11_2;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230861, v11_2, 0), 0, androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_4, 0, 1, 0), 1055683589, 0, 2, 0), v16.getTopStart(), androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v8_7, 28088, 96);
                androidx.compose.runtime.ScopeUpdateScope v5_10 = v8_7;
                boolean v1_4 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_4, 0, 1, 0), v5_10, 6);
                v5_10.startReplaceableGroup(-483455358);
                com.yunke.helper.compose.components.pullrefresh.PullRefreshState v2_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v16.getStart(), v5_10, 0);
                v5_10.startReplaceableGroup(-1323940314);
                androidx.compose.ui.Modifier v3_6 = ((androidx.compose.ui.unit.Density) v5_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v4_8 = ((androidx.compose.ui.unit.LayoutDirection) v5_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v6_11 = ((androidx.compose.ui.platform.ViewConfiguration) v5_10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v7_6 = v17.getConstructor();
                boolean v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
                if (v5_10.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v5_10.startReusableNode();
                if (!v5_10.getInserting()) {
                    v5_10.useNode();
                } else {
                    v5_10.createNode(v7_6);
                }
                v5_10.disableReusing();
                int v7_7 = androidx.compose.runtime.Updater.constructor-impl(v5_10);
                androidx.compose.runtime.Updater.set-impl(v7_7, v2_7, v17.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_7, v3_6, v17.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_7, v4_8, v17.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_7, v6_11, v17.getSetViewConfiguration());
                v5_10.enableReusing();
                v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_10)), v5_10, Integer.valueOf(0));
                v5_10.startReplaceableGroup(2058660585);
                int v8_11 = com.yunke.helper.compose.theme.AppDimensions.a;
                int v10_5 = v0_4;
                com.yunke.helper.compose.components.PageTitleBarKt.PageTitleBar-FJfuzF0("AI托管", 2131231935, p25, 0, v8_11.p1(), v5_10, ((v12_0 & 896) | 24582), 8);
                androidx.compose.ui.Modifier v3_11 = v5_10;
                com.yunke.helper.compose.components.PagingPullRefreshUiState v18_2 = com.yunke.helper.compose.components.PagingComponentsKt.rememberPagingPullRefreshState(p24, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreen$2$1$pullState$1(p24), 0, v3_11, (androidx.paging.compose.LazyPagingItems.$stable | ((v12_0 >> 3) & 14)), 4);
                boolean v0_16 = v3_11;
                boolean v1_12 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v10_5, 0, 1, 0), v18_2.f());
                v0_16.startReplaceableGroup(733328855);
                com.yunke.helper.compose.components.pullrefresh.PullRefreshState v2_20 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v16.getTopStart(), 0, v0_16, 0);
                v0_16.startReplaceableGroup(-1323940314);
                androidx.compose.ui.Modifier v3_14 = ((androidx.compose.ui.unit.Density) v0_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v4_16 = ((androidx.compose.ui.unit.LayoutDirection) v0_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.runtime.ScopeUpdateScope v5_14 = ((androidx.compose.ui.platform.ViewConfiguration) v0_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v6_13 = v17.getConstructor();
                boolean v1_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_12);
                if (v0_16.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v0_16.startReusableNode();
                if (!v0_16.getInserting()) {
                    v0_16.useNode();
                } else {
                    v0_16.createNode(v6_13);
                }
                v0_16.disableReusing();
                long v6_14 = androidx.compose.runtime.Updater.constructor-impl(v0_16);
                androidx.compose.runtime.Updater.set-impl(v6_14, v2_20, v17.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_14, v3_14, v17.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_14, v4_16, v17.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_14, v5_14, v17.getSetViewConfiguration());
                v0_16.enableReusing();
                v1_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v0_16)), v0_16, Integer.valueOf(0));
                v0_16.startReplaceableGroup(2058660585);
                boolean v0_19 = v10_5;
                int v10_6 = v0_16;
                androidx.compose.foundation.lazy.LazyDslKt.LazyColumn(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v10_5, 0, 1, 0), 0, androidx.compose.foundation.layout.PaddingKt.PaddingValues-a9UjIt4$default(0, 0, 0, v8_11.Bf(), 7, 0), 0, 0, 0, 0, 0, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreen$2$1$1$1(p24, p27, p28, p29, p30, p31, p23, p26, v12_0), v10_6, 390, 250);
                androidx.compose.runtime.ScopeUpdateScope v9_10 = v10_6;
                com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v18_2.e(), v18_2.f(), androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_19, v16.getTopCenter()), 0, 0, 0, v9_10, 0, 56);
                v5_0 = v9_10;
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
                if (!androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                } else {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
            } else {
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipScreen(v11_2, 0);
                v11_2.endReplaceableGroup();
                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                }
                int v11_7 = v11_2.endRestartGroup();
                if (v11_7 != 0) {
                    v11_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreen$1(p23, p24, p25, p26, p27, p28, p29, p30, p31, p33));
                    return;
                }
            }
        }
        return;
    }

    private static final void HostingHomeScreenNotVipPreview(androidx.compose.runtime.Composer p23, int p24)
    {
        androidx.compose.runtime.Composer v11 = p23.startRestartGroup(1540869566);
        if ((p24 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1540869566, p24, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenNotVipPreview (HostingHomeScreen.kt:521)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$8 v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState;
            v2_2(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.c, 0, 0, 0, 0, 0, 0, 0, 254, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreen(v2_2, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.previewLogItems(v11, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$7.a, v11, (115043718 | (androidx.paging.compose.LazyPagingItems.$stable << 3)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v11.endRestartGroup();
        if (v1_5 != null) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenNotVipPreview$8(p24));
            return;
        } else {
            return;
        }
    }

    private static final void HostingHomeScreenRunningPreview(androidx.compose.runtime.Composer p23, int p24)
    {
        androidx.compose.runtime.Composer v11 = p23.startRestartGroup(740485925);
        if ((p24 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(740485925, p24, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenRunningPreview (HostingHomeScreen.kt:475)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$8 v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState;
            v2_2(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.b, Boolean.TRUE, "09:00-18:00", 10, "r1", "小助手", 0, 0, 192, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreen(v2_2, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.previewLogItems(v11, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$7.a, v11, (115043718 | (androidx.paging.compose.LazyPagingItems.$stable << 3)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v11.endRestartGroup();
        if (v1_5 != null) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenRunningPreview$8(p24));
            return;
        } else {
            return;
        }
    }

    private static final void HostingHomeScreenStoppedPreview(androidx.compose.runtime.Composer p23, int p24)
    {
        androidx.compose.runtime.Composer v11 = p23.startRestartGroup(557591859);
        if ((p24 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(557591859, p24, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenStoppedPreview (HostingHomeScreen.kt:499)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$8 v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState;
            v2_2(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.b, Boolean.FALSE, "09:00-18:00", 10, 0, 0, 0, 0, 240, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreen(v2_2, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.previewLogItems(v11, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$7.a, v11, (115043718 | (androidx.paging.compose.LazyPagingItems.$stable << 3)));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v11.endRestartGroup();
        if (v1_5 != null) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingHomeScreenStoppedPreview$8(p24));
            return;
        } else {
            return;
        }
    }

    private static final void HostingInfoRow(int p48, String p49, boolean p50, androidx.compose.runtime.Composer p51, int p52)
    {
        long v5_0;
        androidx.compose.runtime.Composer v12_1 = p51.startRestartGroup(1627872079);
        if ((p52 & 14) != 0) {
            v5_0 = p52;
        } else {
            long v5_4;
            if (!v12_1.changed(p48)) {
                v5_4 = 2;
            } else {
                v5_4 = 4;
            }
            v5_0 = (v5_4 | p52);
        }
        if ((p52 & 112) == 0) {
            int v6_6;
            if (!v12_1.changed(p49)) {
                v6_6 = 16;
            } else {
                v6_6 = 32;
            }
            v5_0 |= v6_6;
        }
        if ((p52 & 896) == 0) {
            int v6_9;
            if (!v12_1.changed(p50)) {
                v6_9 = 128;
            } else {
                v6_9 = 256;
            }
            v5_0 |= v6_9;
        }
        int v15 = v5_0;
        if (((v15 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1627872079, v15, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingInfoRow (HostingHomeScreen.kt:318)");
            }
            int v4_15 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v12_1.startReplaceableGroup(693286680);
            long v5_14 = androidx.compose.ui.Modifier.Companion;
            int v4_16 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v4_15, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v6_17 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v10_2 = v9_2.getConstructor();
            int v11_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_14);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v10_2);
            }
            int v4_10;
            v12_1.disableReusing();
            long v10_3 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v10_3, v4_16, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_3, v6_17, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_3, v7_5, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_3, v8_4, v9_2.getSetViewConfiguration());
            v12_1.enableReusing();
            v11_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            int v16_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v4_7 = v5_14;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p48, v12_1, (v15 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v5_14, v16_0.r1()), 0, 0, 0, 0, v12_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_7, v16_0.s1()), v12_1, 6);
            int v20_0 = v16_0.t1();
            int v4_9 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p50) {
                v4_10 = v4_9.y();
            } else {
                v4_10 = v4_9.x();
            }
            androidx.compose.runtime.Composer v22_1 = v12_1;
            androidx.compose.material.TextKt.Text--4IGK_g(p49, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v4_10, v20_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0), v22_1, ((v15 >> 3) & 14), 0, 65534);
            v12_1 = v22_1;
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_3 = v12_1.endRestartGroup();
        if (v2_3) {
            v2_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingInfoRow$2(p48, p49, p50, p52));
            return;
        } else {
            return;
        }
    }

    private static final void HostingStatusCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p32, kotlin.jvm.functions.Function0 p33, androidx.compose.runtime.Composer p34, int p35)
    {
        androidx.compose.ui.graphics.painter.Painter v4_0;
        androidx.compose.runtime.Composer v11 = p34.startRestartGroup(-2013533849);
        if ((p35 & 14) != 0) {
            v4_0 = p35;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_2;
            if (!v11.changed(p32)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_0 = (v4_2 | p35);
        }
        if ((p35 & 112) == 0) {
            int v5_8;
            if (!v11.changedInstance(p33)) {
                v5_8 = 16;
            } else {
                v5_8 = 32;
            }
            v4_0 |= v5_8;
        }
        androidx.compose.foundation.layout.BoxScopeInstance v15_1 = v4_0;
        if (((v15_1 & 91) == 18) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2013533849, v15_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingStatusCard (HostingHomeScreen.kt:177)");
            }
            float v3_8 = p32.o();
            androidx.compose.ui.graphics.painter.Painter v4_17 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v16 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_43 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_17, 0, 1, 0), v16.k1(), 0, 2, 0), 0, v16.l1(), 0, 0, 13, 0);
            v11.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v17_1 = androidx.compose.ui.Alignment.Companion;
            int v7_22 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v17_1.getTopStart(), 0, v11, 0);
            v11.startReplaceableGroup(-1323940314);
            int v10_9 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_5 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v18_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v6_25 = v18_1.getConstructor();
            int v5_44 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_43);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v6_25);
            }
            int v9_2;
            v11.disableReusing();
            androidx.compose.ui.Modifier v6_0 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v6_0, v7_22, v18_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_0, v10_9, v18_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_0, v12_5, v18_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_0, v13_5, v18_1.getSetViewConfiguration());
            v11.enableReusing();
            v5_44.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            int v7_4 = Boolean.FALSE;
            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_8, v7_4)) {
                v9_2 = 2131230862;
            } else {
                v9_2 = 2131230863;
            }
            int v12_0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            int v34_1 = v15_1;
            androidx.compose.foundation.layout.BoxScopeInstance v15_0 = v12_0;
            boolean v0_1 = v7_4;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState v14_0 = v4_17;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v9_2, v11, 0), 0, v12_0.matchParentSize(v4_17), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillBounds(), 0, 0, v11, 24632, 104);
            androidx.compose.ui.graphics.painter.Painter v4_5 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v15_0.align(v14_0, v17_1.getTopStart()), v16.n1(), v16.m1(), 0, v16.m1(), 4, 0);
            v11.startReplaceableGroup(-483455358);
            int v5_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v17_1.getStart(), v11, 0);
            v11.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_9 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_9 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_5 = v18_1.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v4_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_5);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v9_5);
            }
            v11.disableReusing();
            int v9_6 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v9_6, v5_6, v18_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_6, v6_9, v18_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_6, v7_9, v18_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_6, v8_3, v18_1.getSetViewConfiguration());
            v11.enableReusing();
            v4_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            if (v3_8 == 0) {
                v11.startReplaceableGroup(571578758);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_0, androidx.compose.ui.unit.Dp.constructor-impl((v16.f2() - androidx.compose.ui.unit.Dp.constructor-impl((v16.o1() * ((float) 2)))))), v11, 6);
                v11.endReplaceableGroup();
            } else {
                v11.startReplaceableGroup(571577842);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingStatusRow(v3_8.booleanValue(), v11, 0);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_0, v16.h2()), v11, 6);
                int v5_24 = p32.r();
                if (v5_24.length() == 0) {
                    v5_24 = "--:-- - --:--";
                }
                int v5_29;
                androidx.compose.ui.Modifier v6_16 = new StringBuilder();
                v6_16.append("工作时间");
                v6_16.append(v5_24);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingInfoRow(2131231279, v6_16.toString(), v3_8.booleanValue(), v11, 0);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_0, v16.q1()), v11, 6);
                if (p32.k() <= 0) {
                    v5_29 = 5;
                } else {
                    v5_29 = p32.k();
                }
                androidx.compose.ui.Modifier v6_19 = new StringBuilder();
                v6_19.append("闲置");
                v6_19.append(v5_29);
                v6_19.append("分钟后自动执行");
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingInfoRow(2131231273, v6_19.toString(), v3_8.booleanValue(), v11, 0);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_0, v16.i1()), v11, 6);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingToggleButton(v3_8.booleanValue(), (p32.p() ^ 1), p33, v11, ((v34_1 << 3) & 896));
                v11.endReplaceableGroup();
            }
            boolean v0_3;
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (kotlin.jvm.internal.Intrinsics.areEqual(v3_8, v0_1)) {
                v0_3 = 2131231275;
            } else {
                v0_3 = 2131231276;
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_3, v11, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.ui.layout.LayoutModifierKt.layout(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4(v15_0.align(v14_0, v17_1.getTopEnd()), androidx.compose.ui.unit.Dp.constructor-impl((- v16.c2())), androidx.compose.ui.unit.Dp.constructor-impl((- v16.d2()))), com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusCard$1$2.a), v16.e2(), v16.b2()), 0, 0, 0, 0, v11, 56, 120);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_9 = v11.endRestartGroup();
        if (v0_9) {
            v0_9.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusCard$2(p32, p33, p35));
            return;
        } else {
            return;
        }
    }

    private static final void HostingStatusRow(boolean p47, androidx.compose.runtime.Composer p48, int p49)
    {
        String v3_2;
        int v10_3 = p48.startRestartGroup(807742457);
        if ((p49 & 14) != 0) {
            v3_2 = p49;
        } else {
            String v3_1;
            if (!v10_3.changed(p47)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (v3_1 | p49);
        }
        if (((v3_2 & 11) == 2) && (v10_3.getSkipping())) {
            v10_3.skipToGroupEnd();
            androidx.compose.runtime.Composer v24_1 = v10_3;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(807742457, p49, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingStatusRow (HostingHomeScreen.kt:275)");
            }
            boolean v2_17 = androidx.compose.ui.Alignment.Companion;
            String v3_11 = v2_17.getCenterVertically();
            v10_3.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier$Companion v13 = androidx.compose.ui.Modifier.Companion;
            String v3_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_11, v10_3, 48);
            v10_3.startReplaceableGroup(-1323940314);
            long v5_6 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_6 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_9 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_6 = v8_1.getConstructor();
            int v11_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v9_6);
            }
            v10_3.disableReusing();
            int v9_7 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v9_7, v3_14, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_7, v5_6, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_7, v6_6, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_7, v7_9, v8_1.getSetViewConfiguration());
            v10_3.enableReusing();
            v11_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            int v14_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v6_1 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13, v14_0.r1());
            boolean v2_0 = v2_17.getCenter();
            v10_3.startReplaceableGroup(733328855);
            boolean v2_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_0, 0, v10_3, 6);
            v10_3.startReplaceableGroup(-1323940314);
            int v4_2 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v7_3 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = v8_1.getConstructor();
            int v6_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_1);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v11_0);
            }
            boolean v2_7;
            v10_3.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v11_1, v2_1, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_2, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_3, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v8_1.getSetViewConfiguration());
            v10_3.enableReusing();
            v6_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            if (!p47) {
                v2_7 = 2131231271;
            } else {
                v2_7 = 2131231272;
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v2_7, v10_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13, v14_0.g2()), 0, 0, 0, 0, v10_3, 440, 120);
            v10_3.endReplaceableGroup();
            v10_3.endNode();
            v10_3.endReplaceableGroup();
            v10_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13, v14_0.s1()), v10_3, 6);
            if (!p47) {
                v10_3.startReplaceableGroup(1336634768);
                v24_1 = v10_3;
                androidx.compose.material.TextKt.Text--4IGK_g("托管关闭中", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.K(), v14_0.i2(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194296, 0), v24_1, 6, 0, 65534);
                v24_1.endReplaceableGroup();
            } else {
                v10_3.startReplaceableGroup(1336634420);
                v24_1 = v10_3;
                androidx.compose.material.TextKt.Text--4IGK_g("正在托管中", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeStatusBrush, 0, v14_0.i2(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554418, 0), v24_1, 6, 0, 65534);
                v24_1.endReplaceableGroup();
            }
            v24_1.endReplaceableGroup();
            v24_1.endNode();
            v24_1.endReplaceableGroup();
            v24_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_19 = v24_1.endRestartGroup();
        if (v2_19) {
            v2_19.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingStatusRow$2(p47, p49));
            return;
        } else {
            return;
        }
    }

    private static final void HostingToggleButton(boolean p63, boolean p64, kotlin.jvm.functions.Function0 p65, androidx.compose.runtime.Composer p66, int p67)
    {
        androidx.compose.ui.graphics.painter.Painter v5_0;
        androidx.compose.runtime.Composer v12_1 = p66.startRestartGroup(-2017255721);
        if ((p67 & 14) != 0) {
            v5_0 = p67;
        } else {
            androidx.compose.ui.graphics.painter.Painter v5_3;
            if (!v12_1.changed(p63)) {
                v5_3 = 2;
            } else {
                v5_3 = 4;
            }
            v5_0 = (v5_3 | p67);
        }
        if ((p67 & 112) == 0) {
            androidx.compose.ui.Modifier v7_10;
            if (!v12_1.changed(p64)) {
                v7_10 = 16;
            } else {
                v7_10 = 32;
            }
            v5_0 |= v7_10;
        }
        if ((p67 & 896) == 0) {
            androidx.compose.ui.Modifier v7_14;
            if (!v12_1.changedInstance(p65)) {
                v7_14 = 128;
            } else {
                v7_14 = 256;
            }
            v5_0 |= v7_14;
        }
        if (((v5_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2017255721, v5_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingToggleButton (HostingHomeScreen.kt:349)");
            }
            androidx.compose.ui.Modifier v7_19;
            int v15_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape();
            androidx.compose.ui.Modifier$Companion v4_3 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p63) {
                v7_19 = v4_3.w();
            } else {
                v7_19 = v4_3.v();
            }
            int v17_2 = v7_19;
            androidx.compose.ui.Modifier$Companion v4_4 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v6_12 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_4, v30.j1()), v30.e1()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), v15_0, 0, v17_2, v17_2, 4, 0), com.yunke.helper.compose.theme.AppColors.a.G0(), v15_0);
            v12_1.startReplaceableGroup(-1506487557);
            if (p64) {
                v6_12 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v6_12, p65, v12_1, ((v5_0 >> 3) & 112));
            }
            int v13_7 = v6_12;
            v12_1.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v5_13 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v13_7, v30.g1(), 0, v30.f1(), 0, 10, 0);
            int v6_0 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            androidx.compose.ui.Modifier v7_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getSpaceBetween();
            v12_1.startReplaceableGroup(693286680);
            int v6_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_1, v6_0, v12_1, 54);
            v12_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v7_5 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_4 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v10_0.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v5_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_13);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_0);
            }
            androidx.compose.ui.graphics.painter.Painter v5_5;
            v12_1.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_1, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_5, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_4, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v10_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v5_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            if (!p63) {
                v5_5 = "开始托管";
            } else {
                v5_5 = "停止托管";
            }
            androidx.compose.ui.graphics.painter.Painter v5_6;
            androidx.compose.runtime.Composer v26 = v12_1;
            androidx.compose.material.TextKt.Text--4IGK_g(v5_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeStatusBrush, 0, v30.h1(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0), v26, 0, 0, 65534);
            v12_1 = v26;
            if (!p63) {
                v5_6 = 2131231277;
            } else {
                v5_6 = 2131231278;
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v5_6, v12_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v4_4, v30.k2(), v30.j2()), 0, 0, 0, 0, v12_1, 440, 120);
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_4 = v12_1.endRestartGroup();
        if (v0_4) {
            v0_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$HostingToggleButton$2(p63, p64, p65, p67));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingHomeScreenNotVipPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreenNotVipPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingHomeScreenRunningPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreenRunningPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingHomeScreenStoppedPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeScreenStoppedPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingInfoRow(int p0, String p1, boolean p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingInfoRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingStatusCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingHomeUiState p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingStatusCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HostingStatusRow(boolean p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingStatusRow(p0, p1, p2);
        return;
    }

    public static final synthetic void access$HostingToggleButton(boolean p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingToggleButton(p0, p1, p2, p3, p4);
        return;
    }

    public static final androidx.compose.ui.graphics.Brush getHostingHomeStatusBrush()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeStatusBrush;
    }

    public static final androidx.compose.ui.graphics.Brush getHostingHomeTitleBrush()
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.HostingHomeTitleBrush;
    }

    private static final androidx.paging.compose.LazyPagingItems previewLogItems(androidx.compose.runtime.Composer p13, int p14)
    {
        p13.startReplaceableGroup(415937857);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(415937857, p14, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.previewLogItems (HostingHomeScreen.kt:427)");
        }
        androidx.paging.compose.LazyPagingItems v14_2 = androidx.paging.compose.LazyPagingItemsKt.collectAsLazyPagingItems(new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 0, 0, 0, 62, 0), 0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt$previewLogItems$1.a, 2, 0).getFlow(), 0, p13, 8, 1);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        p13.endReplaceableGroup();
        return v14_2;
    }
}
