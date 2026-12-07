package com.yunke.helper.assistreply.screen;
public final class AssistPanelPreviewsKt {
    private static final String listReply = "";
    private static final String longReply = "";
    private static final java.util.List matchRows8 = None;
    private static final kotlin.jvm.functions.Function1 noOp = None;
    private static final long now = 1727000000000;

    static AssistPanelPreviewsKt()
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.noOp = com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$s.a;
        String v0_5 = new kotlin.ranges.IntRange(1, 8);
        java.util.ArrayList v1_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_5, 10));
        String v0_1 = v0_5.iterator();
        while (v0_1.hasNext()) {
            v1_0.add(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.matchRow(((kotlin.collections.IntIterator) v0_1).nextInt()));
        }
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.matchRows8 = v1_0;
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.longReply = "和同行比，我们最大的优势是真正让销售少做重复工作、多签单。\n\n1、自动记录沟通内容：电话、微信聊天自动沉淀到客户档案，销售不用手动录入 CRM，节省大量时间\n\n2、智能推荐下一步动作：系统会告诉销售哪个客户意向高、该什么时候跟进、用什么话术，新人也能快速上手。\n\n3、数据本地存储：支持私有化部署，客户数据掌握在自己手里，比纯 SaaS 更安全。\n\n简单说，别人是记录工具，我们是能帮销售多签单的智能助手。您是想了解具体哪个功能？";
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.listReply = "产品介绍\n• 产品介绍、核心卖点、适用场景\n• 账号、绑定、售后等常见问题\n• 销售方法论与最佳实践\n\n内容创作\n• 小红书种草图文生成\n• 客户跟进话术、介绍文案\n\n您现在想了解哪一块？或者有什么具体任务需要我协助？";
        return;
    }

    public static final void AssistPanelPreviewGallery(androidx.compose.ui.Modifier p9, androidx.compose.runtime.Composer p10, int p11, int p12)
    {
        int v3_2;
        androidx.compose.runtime.ScopeUpdateScope v10_2 = p10.startRestartGroup(-2033619438);
        androidx.compose.runtime.SkippableUpdater v1_7 = (p12 & 1);
        if (v1_7 == null) {
            if ((p11 & 14) != 0) {
                v3_2 = p11;
            } else {
                int v3_1;
                if (!v10_2.changed(p9)) {
                    v3_1 = 2;
                } else {
                    v3_1 = 4;
                }
                v3_2 = (v3_1 | p11);
            }
        } else {
            v3_2 = (p11 | 6);
        }
        if (((v3_2 & 11) == 2) && (v10_2.getSkipping())) {
            v10_2.skipToGroupEnd();
        } else {
            if (v1_7 != null) {
                p9 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2033619438, p11, -1, "com.yunke.helper.assistreply.screen.AssistPanelPreviewGallery (AssistPanelPreviews.kt:236)");
            }
            boolean v0_16 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(p9, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            androidx.compose.runtime.SkippableUpdater v1_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 20)));
            v10_2.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v1_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_13, androidx.compose.ui.Alignment.Companion.getStart(), v10_2, 6);
            v10_2.startReplaceableGroup(-1323940314);
            int v2_14 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            Integer v4_4 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_1 = v6_1.getConstructor();
            boolean v0_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_16);
            if (v10_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_2.startReusableNode();
            if (!v10_2.getInserting()) {
                v10_2.useNode();
            } else {
                v10_2.createNode(v7_1);
            }
            v10_2.disableReusing();
            androidx.compose.runtime.Composer v7_2 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
            androidx.compose.runtime.Updater.set-impl(v7_2, v1_14, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_2, v2_14, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_2, v4_4, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_2, v5_2, v6_1.getSetViewConfiguration());
            v10_2.enableReusing();
            v0_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
            v10_2.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("① 展开态·多卡堆叠（567-692）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateExpandedMultiCards(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("② 生成中（567-237）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateGenerating(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("③ 生成失败（点击重试）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateFailed(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("④ 收起态 HEADER_ONLY（1987-801）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateHeaderOnly(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("⑤ 空态", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateEmpty(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("⑥ 群聊暂停（728-344）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateGroupPaused(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("⑦ 使用提醒页（831-4816）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateReminder(v10_2, 0);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel("⑨ 命中素材段（1992-688 生成时查库）", v10_2, 6);
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateMatchSection(v10_2, 0);
            v10_2.endReplaceableGroup();
            v10_2.endNode();
            v10_2.endReplaceableGroup();
            v10_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_1 = v10_2.endRestartGroup();
        if (v10_1 != null) {
            v10_1.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$a(p9, p11, p12));
            return;
        } else {
            return;
        }
    }

    private static final void GalleryLabel(String p25, androidx.compose.runtime.Composer p26, int p27)
    {
        int v3_2;
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$b v2_1 = p26.startRestartGroup(1339104977);
        if ((p27 & 14) != 0) {
            v3_2 = p27;
        } else {
            int v3_1;
            if (!v2_1.changed(p25)) {
                v3_1 = 2;
            } else {
                v3_1 = 4;
            }
            v3_2 = (p27 | v3_1);
        }
        if (((v3_2 & 11) == 2) && (v2_1.getSkipping())) {
            v2_1.skipToGroupEnd();
            androidx.compose.runtime.Composer v21 = v2_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1339104977, v3_2, -1, "com.yunke.helper.assistreply.screen.GalleryLabel (AssistPanelPreviews.kt:256)");
            }
            v21 = v2_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p25, 0, androidx.compose.ui.graphics.ColorKt.Color(4281545523), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21, ((v3_2 & 14) | 200064), 0, 131026);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_6 = v21.endRestartGroup();
        if (v1_6 != null) {
            v1_6.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$b(p25, p27));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewEmpty(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1832041925);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1832041925, p4, -1, "com.yunke.helper.assistreply.screen.PreviewEmpty (AssistPanelPreviews.kt:301)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-12$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$c(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewExpandedMultiCards(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(199519087);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(199519087, p4, -1, "com.yunke.helper.assistreply.screen.PreviewExpandedMultiCards (AssistPanelPreviews.kt:277)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-8$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$d(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewFailed(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1932980969);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1932980969, p4, -1, "com.yunke.helper.assistreply.screen.PreviewFailed (AssistPanelPreviews.kt:289)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-10$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$e(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewGenerating(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-2121993122);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2121993122, p4, -1, "com.yunke.helper.assistreply.screen.PreviewGenerating (AssistPanelPreviews.kt:283)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-9$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$f(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewHeaderOnly(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1129039493);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1129039493, p4, -1, "com.yunke.helper.assistreply.screen.PreviewHeaderOnly (AssistPanelPreviews.kt:295)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-11$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$g(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewReminder(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1221229986);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1221229986, p4, -1, "com.yunke.helper.assistreply.screen.PreviewReminder (AssistPanelPreviews.kt:307)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-13$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$h(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewStage(kotlin.jvm.functions.Function2 p17, androidx.compose.runtime.Composer p18, int p19)
    {
        int v4_2;
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$i v3_3 = p18.startRestartGroup(-2143353274);
        if ((p19 & 14) != 0) {
            v4_2 = p19;
        } else {
            int v4_1;
            if (!v3_3.changedInstance(p17)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p19);
        }
        if (((v4_2 & 11) == 2) && (v3_3.getSkipping())) {
            v3_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2143353274, v4_2, -1, "com.yunke.helper.assistreply.screen.PreviewStage (AssistPanelPreviews.kt:264)");
            }
            kotlin.jvm.functions.Function3 v7_2 = androidx.compose.ui.Modifier.Companion;
            boolean v2_7 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_2, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0);
            androidx.compose.runtime.SkippableUpdater v5_12 = androidx.compose.ui.Alignment.Companion;
            Integer v6_12 = v5_12.getTopCenter();
            v3_3.startReplaceableGroup(733328855);
            Integer v6_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_12, 0, v3_3, 6);
            v3_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v9_8 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v10_5 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v11_7 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_2 = v16.getConstructor();
            boolean v2_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_7);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v12_2);
            }
            v3_3.disableReusing();
            int v12_3 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v12_3, v6_13, v16.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_8, v16.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v10_5, v16.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v11_7, v16.getSetViewConfiguration());
            v3_3.enableReusing();
            v2_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function3 v7_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_2, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 32)), 0, 0, 13, 0);
            v3_3.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v5_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_12.getTopStart(), 0, v3_3, 0);
            v3_3.startReplaceableGroup(-1323940314);
            Integer v6_7 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_4 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v10_1 = v16.getConstructor();
            kotlin.jvm.functions.Function3 v7_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_0);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v10_1);
            }
            v3_3.disableReusing();
            androidx.compose.runtime.Composer v10_2 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v10_2, v5_1, v16.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_2, v6_7, v16.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_2, v8_3, v16.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_2, v9_4, v16.getSetViewConfiguration());
            v3_3.enableReusing();
            v7_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            p17.invoke(v3_3, Integer.valueOf((v4_2 & 14)));
            v3_3.endReplaceableGroup();
            v3_3.endNode();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            v3_3.endNode();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_4 = v3_3.endRestartGroup();
        if (v2_4) {
            v2_4.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$i(p17, p19));
            return;
        } else {
            return;
        }
    }

    private static final void StateEmpty(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-209318564);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-209318564, p4, -1, "com.yunke.helper.assistreply.screen.StateEmpty (AssistPanelPreviews.kt:180)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-5$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$j(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateExpandedMultiCards(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1333487928);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1333487928, p4, -1, "com.yunke.helper.assistreply.screen.StateExpandedMultiCards (AssistPanelPreviews.kt:98)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$k(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateFailed(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1219652046);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1219652046, p4, -1, "com.yunke.helper.assistreply.screen.StateFailed (AssistPanelPreviews.kt:140)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-3$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$l(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateGenerating(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-946418905);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-946418905, p4, -1, "com.yunke.helper.assistreply.screen.StateGenerating (AssistPanelPreviews.kt:119)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$m(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateGroupPaused(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1662550308);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1662550308, p4, -1, "com.yunke.helper.assistreply.screen.StateGroupPaused (AssistPanelPreviews.kt:191)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-6$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$n(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateHeaderOnly(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1990353586);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1990353586, p4, -1, "com.yunke.helper.assistreply.screen.StateHeaderOnly (AssistPanelPreviews.kt:157)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-4$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$o(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateMatchSection(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1198497451);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1198497451, p4, -1, "com.yunke.helper.assistreply.screen.StateMatchSection (AssistPanelPreviews.kt:214)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelCardSurface(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistPanelPreviewsKt.INSTANCE.getLambda-7$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$p(p4));
            return;
        } else {
            return;
        }
    }

    private static final void StateReminder(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1345353575);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1345353575, p4, -1, "com.yunke.helper.assistreply.screen.StateReminder (AssistPanelPreviews.kt:208)");
            }
            com.yunke.helper.assistreply.screen.AssistReminderScreenKt.AssistReminderScreen(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$q.a, v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt$r(p4));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$GalleryLabel(String p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.GalleryLabel(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PreviewEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewExpandedMultiCards(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewExpandedMultiCards(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewFailed(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewFailed(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewGenerating(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewGenerating(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewHeaderOnly(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewHeaderOnly(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewReminder(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewReminder(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewStage(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.PreviewStage(p0, p1, p2);
        return;
    }

    public static final synthetic void access$StateEmpty(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateEmpty(p0, p1);
        return;
    }

    public static final synthetic void access$StateExpandedMultiCards(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateExpandedMultiCards(p0, p1);
        return;
    }

    public static final synthetic void access$StateFailed(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateFailed(p0, p1);
        return;
    }

    public static final synthetic void access$StateGenerating(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateGenerating(p0, p1);
        return;
    }

    public static final synthetic void access$StateGroupPaused(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateGroupPaused(p0, p1);
        return;
    }

    public static final synthetic void access$StateHeaderOnly(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateHeaderOnly(p0, p1);
        return;
    }

    public static final synthetic void access$StateMatchSection(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateMatchSection(p0, p1);
        return;
    }

    public static final synthetic void access$StateReminder(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.StateReminder(p0, p1);
        return;
    }

    public static final synthetic String access$getListReply$p()
    {
        return com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.listReply;
    }

    public static final synthetic String access$getLongReply$p()
    {
        return com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.longReply;
    }

    public static final synthetic java.util.List access$getMatchRows8$p()
    {
        return com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.matchRows8;
    }

    public static final synthetic kotlin.jvm.functions.Function1 access$getNoOp$p()
    {
        return com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.noOp;
    }

    public static final synthetic long access$getNow$p()
    {
        return com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.now;
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel matchRow(int p12)
    {
        com.yunke.helper.ui.newMain.material.model.MaterialSource v12_1;
        String v1_1 = new StringBuilder();
        v1_1.append("m");
        v1_1.append(p12);
        String v1_2 = v1_1.toString();
        if ((p12 % 2) != 1) {
            v12_1 = com.yunke.helper.ui.newMain.material.model.MaterialSource.b;
        } else {
            v12_1 = com.yunke.helper.ui.newMain.material.model.MaterialSource.a;
        }
        return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(v1_2, "产品功能演示话术", 0, 0, 0, v12_1, 0, 0, "您好，产品按配置分三档：标准版、旗舰...", 216, 0);
    }

    private static final com.yunke.helper.accessibility.chatdetect.VisibleMessage msg(String p7)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("K|K|");
        v1_1.append(p7);
        return new com.yunke.helper.accessibility.chatdetect.VisibleMessage(v1_1.toString(), "K", p7, 0, Long.valueOf(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.now), Boolean.TRUE);
    }

    private static final com.yunke.helper.assistreply.timeline.Suggestion suggestion(String p13, String p14, String p15, com.yunke.helper.assistreply.timeline.SuggestionStatus p16, long p17, java.util.List p19)
    {
        return new com.yunke.helper.assistreply.timeline.Suggestion(p13, "preview", "preview", com.yunke.helper.assistreply.aggregate.TriggerSource.b, kotlin.collections.CollectionsKt.listOf(com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.msg(p14)), 0, 0, p15, p17, p16, p19);
    }

    static synthetic com.yunke.helper.assistreply.timeline.Suggestion suggestion$default(String p7, String p8, String p9, com.yunke.helper.assistreply.timeline.SuggestionStatus p10, long p11, java.util.List p13, int p14, Object p15)
    {
        if ((p14 & 16) != 0) {
            p11 = com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.now;
        }
        if ((p14 & 32) != 0) {
            p13 = kotlin.collections.CollectionsKt.emptyList();
        }
        return com.yunke.helper.assistreply.screen.AssistPanelPreviewsKt.suggestion(p7, p8, p9, p10, p11, p13);
    }
}
