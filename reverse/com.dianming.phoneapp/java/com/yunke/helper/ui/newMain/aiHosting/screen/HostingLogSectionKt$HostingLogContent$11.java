package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingLogSectionKt$HostingLogContent$11 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel a;

    HostingLogSectionKt$HostingLogContent$11(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogUiModel p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p29, int p30)
    {
        if (((p30 & 11) == 2) && (p29.getSkipping())) {
            p29.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1594205577, p30, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogContent.<anonymous> (HostingLogSection.kt:968)");
            }
            int v12_0;
            int v15_0;
            int v13_0;
            p29.startReplaceableGroup(-1271141009);
            int v12_1 = 12;
            int v13_1 = 48;
            int v15_1 = 2058660585;
            int v2_15 = -1323940314;
            androidx.compose.ui.Modifier v3_15 = 693286680;
            int v5_4 = 0;
            if (this.a.a0().isEmpty()) {
                v12_0 = 693286680;
                v15_0 = 6;
                v13_0 = 0;
            } else {
                int v7_9 = androidx.compose.ui.Alignment.Companion;
                androidx.compose.ui.Modifier v1_52 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-D5KLDUw(androidx.compose.ui.unit.Dp.constructor-impl(((float) 14)), v7_9.getCenterHorizontally());
                int v6_15 = this.a;
                p29.startReplaceableGroup(693286680);
                androidx.compose.ui.Modifier v1_54 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_52, v7_9.getTop(), p29, 6);
                p29.startReplaceableGroup(-1323940314);
                int v7_15 = ((androidx.compose.ui.unit.Density) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v10_6 = ((androidx.compose.ui.unit.LayoutDirection) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v4_19 = ((androidx.compose.ui.platform.ViewConfiguration) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v16 = androidx.compose.ui.node.ComposeUiNode.Companion;
                java.util.Iterator v11_3 = v16.getConstructor();
                int v9_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
                if (p29.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p29.startReusableNode();
                if (!p29.getInserting()) {
                    p29.useNode();
                } else {
                    p29.createNode(v11_3);
                }
                p29.disableReusing();
                java.util.Iterator v11_4 = androidx.compose.runtime.Updater.constructor-impl(p29);
                androidx.compose.runtime.Updater.set-impl(v11_4, v1_54, v16.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_4, v7_15, v16.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_4, v10_6, v16.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_4, v4_19, v16.getSetViewConfiguration());
                p29.enableReusing();
                v9_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p29)), p29, Integer.valueOf(0));
                p29.startReplaceableGroup(2058660585);
                p29.startReplaceableGroup(-1271140741);
                java.util.Iterator v11_0 = v6_15.a0().iterator();
                while (v11_0.hasNext()) {
                    androidx.compose.ui.Modifier v1_50;
                    String v14_3 = ((String) v11_0.next());
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_3, "已关注")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v14_3, "AI智能点赞")) {
                            v1_50 = 2131231288;
                        } else {
                            v1_50 = 2131231289;
                        }
                    } else {
                        v1_50 = 2131231286;
                    }
                    int v4_10 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
                    p29.startReplaceableGroup(v3_15);
                    int v19 = androidx.compose.ui.Modifier.Companion;
                    int v4_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v4_10, p29, v13_1);
                    p29.startReplaceableGroup(v2_15);
                    int v6_12 = ((androidx.compose.ui.unit.Density) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    int v7_8 = ((androidx.compose.ui.unit.LayoutDirection) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    int v9_6 = ((androidx.compose.ui.platform.ViewConfiguration) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    int v10_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
                    int v2_19 = v10_2.getConstructor();
                    androidx.compose.ui.Modifier v3_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v19);
                    if (p29.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    p29.startReusableNode();
                    if (!p29.getInserting()) {
                        p29.useNode();
                    } else {
                        p29.createNode(v2_19);
                    }
                    p29.disableReusing();
                    int v2_20 = androidx.compose.runtime.Updater.constructor-impl(p29);
                    androidx.compose.runtime.Updater.set-impl(v2_20, v4_11, v10_2.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v2_20, v6_12, v10_2.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v2_20, v7_8, v10_2.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v2_20, v9_6, v10_2.getSetViewConfiguration());
                    p29.enableReusing();
                    v3_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p29)), p29, Integer.valueOf(v5_4));
                    p29.startReplaceableGroup(v15_1);
                    int v13_3 = v5_4;
                    androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v1_50, p29, v5_4), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v19, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), 0, 11, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) v12_1))), 0, 0, 0, 0, p29, 440, 120);
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogActionText(v14_3, 0, p29, v13_3, 2);
                    p29.endReplaceableGroup();
                    p29.endNode();
                    p29.endReplaceableGroup();
                    p29.endReplaceableGroup();
                    v3_15 = 693286680;
                    v5_4 = v13_3;
                    v2_15 = -1323940314;
                    v12_1 = 12;
                    v13_1 = 48;
                    v15_1 = 2058660585;
                }
                v12_0 = v3_15;
                v13_0 = v5_4;
                v15_0 = 6;
                p29.endReplaceableGroup();
                p29.endReplaceableGroup();
                p29.endNode();
                p29.endReplaceableGroup();
                p29.endReplaceableGroup();
                if (!this.a.c0().isEmpty()) {
                    int v20_0 = androidx.compose.ui.Modifier.Companion;
                    int v2_1 = ((float) 2);
                    int v2_3 = v20_0;
                    androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v20_0, androidx.compose.ui.unit.Dp.constructor-impl(v2_1), androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)), androidx.compose.ui.unit.Dp.constructor-impl(v2_1), 0, 8, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.H(), 0, 2, 0), p29, v13_0);
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_3, com.yunke.helper.compose.theme.AppDimensions.a.zf()), p29, 6);
                }
            }
            p29.endReplaceableGroup();
            java.util.Iterator v11_1 = kotlin.collections.CollectionsKt.chunked(this.a.c0(), 2).iterator();
            while (v11_1.hasNext()) {
                androidx.compose.ui.Modifier v1_29;
                String v14_1 = ((java.util.List) v11_1.next());
                androidx.compose.ui.Modifier v1_26 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogSpan) kotlin.collections.CollectionsKt.firstOrNull(v14_1));
                if (v1_26 == null) {
                    v1_29 = "";
                } else {
                    v1_29 = v1_26.f();
                    if (v1_29 == null) {
                    }
                }
                androidx.compose.ui.Modifier v1_31;
                if (!kotlin.text.StringsKt.startsWith$default(v1_29, "营销工具", v13_0, 2, 0)) {
                    v1_31 = 2131231292;
                } else {
                    v1_31 = 2131231293;
                }
                int v2_7 = androidx.compose.ui.Alignment.Companion.getTop();
                p29.startReplaceableGroup(v12_0);
                int v20_2 = androidx.compose.ui.Modifier.Companion;
                int v2_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_7, p29, 48);
                p29.startReplaceableGroup(-1323940314);
                int v6_2 = ((androidx.compose.ui.unit.Density) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
                androidx.compose.ui.Modifier v3_9 = v10_0.getConstructor();
                int v4_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v20_2);
                if (p29.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p29.startReusableNode();
                if (!p29.getInserting()) {
                    p29.useNode();
                } else {
                    p29.createNode(v3_9);
                }
                p29.disableReusing();
                androidx.compose.ui.Modifier v3_10 = androidx.compose.runtime.Updater.constructor-impl(p29);
                androidx.compose.runtime.Updater.set-impl(v3_10, v2_8, v10_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v3_10, v6_2, v10_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v3_10, v7_2, v10_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v3_10, v9_2, v10_0.getSetViewConfiguration());
                p29.enableReusing();
                v4_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p29)), p29, Integer.valueOf(v13_0));
                p29.startReplaceableGroup(2058660585);
                int v12_2 = v20_2;
                int v18 = 0;
                int v27 = 48;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v1_31, p29, v13_0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v20_2, 0, androidx.compose.ui.unit.Dp.constructor-impl((androidx.compose.ui.unit.Dp.constructor-impl((((androidx.compose.ui.unit.Density) p29.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity())).toDp-GaN1DYA(com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getLogTitleLineHeight$p()) - androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)))) / ((float) 2))), 0, 0, 13, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, p29, 56, 120);
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v12_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), p29, v15_0);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$HostingLogTitleText(v14_1, com.yunke.helper.ui.newMain.aiHosting.screen.HostingLogSectionKt.access$getMsgTitleTextStyle$p(), p29, 56, v13_0);
                p29.endReplaceableGroup();
                p29.endNode();
                p29.endReplaceableGroup();
                p29.endReplaceableGroup();
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10))), p29, v15_0);
                v12_0 = 693286680;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
