package com.yunke.helper.ui.newMain.screen;
public final class TaskCreateSheetKt {
    public static final String TASK_CREATE_TYPE_FRIEND = "friend";
    public static final String TASK_CREATE_TYPE_NEWS = "news";
    public static final String TASK_CREATE_TYPE_SNS = "sns";
    private static final androidx.compose.ui.graphics.Brush TaskCreateSheetBrush;
    private static final java.util.List TiktokCreateItems;
    private static final java.util.List WechatCreateItems;
    private static final java.util.List XhsCreateItems;

    static TaskCreateSheetKt()
    {
        com.yunke.helper.ui.newMain.screen.TaskCreateItem v1_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TaskCreateSheetBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v1_0.q3()), androidx.compose.ui.graphics.Color.box-impl(v1_0.p3())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.WechatCreateItems = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.screen.TaskCreateItem[] {new com.yunke.helper.ui.newMain.screen.TaskCreateItem("朋友圈任务", 2131231849, "sns"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("发消息任务", 2131231831, "news"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("加好友任务", 2131231824, "friend"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("发视频号任务", 2131231861, "locality_wechat_send_video_type"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("视频号互动", 2131231856, "locality_wechat_video_interaction_type")}));
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TiktokCreateItems = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.screen.TaskCreateItem[] {new com.yunke.helper.ui.newMain.screen.TaskCreateItem("发视频任务", 2131231859, "locality_tiktok_send_video_type"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("运营任务", 2131231489, "locality_tiktok_extension_guest_type"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("视频评论互动", 2131231855, "locality_tiktok_video_interaction_type")}));
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.XhsCreateItems = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.screen.TaskCreateItem[] {new com.yunke.helper.ui.newMain.screen.TaskCreateItem("发笔记任务", 2131231836, "locality_xhs_send_video_type"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("运营任务", 2131231494, "locality_xhs_extension_guest_type"), new com.yunke.helper.ui.newMain.screen.TaskCreateItem("视频评论互动", 2131231857, "locality_xhs_video_interaction_type")}));
        return;
    }

    private static final void TaskCreateGroupCard(String p66, java.util.List p67, kotlin.jvm.functions.Function1 p68, androidx.compose.runtime.Composer p69, int p70)
    {
        androidx.compose.runtime.Composer v11_2 = p69.startRestartGroup(-1539779258);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1539779258, p70, -1, "com.yunke.helper.ui.newMain.screen.TaskCreateGroupCard (TaskCreateSheet.kt:207)");
        }
        int v3_0 = androidx.compose.ui.Modifier.Companion;
        java.util.Iterator v29_0 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v7_12 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_0, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v29_0.Qf())), com.yunke.helper.compose.theme.AppColors.a.G0(), 0, 2, 0), v29_0.Xe());
        v11_2.startReplaceableGroup(-483455358);
        int v9_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v11_2, 0);
        v11_2.startReplaceableGroup(-1323940314);
        long v13_11 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.platform.ViewConfiguration v14_4 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v15_7 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.foundation.layout.RowScopeInstance v16_7 = androidx.compose.ui.node.ComposeUiNode.Companion;
        float v4_18 = v16_7.getConstructor();
        int v7_21 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_12);
        if (v11_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_2.startReusableNode();
        if (!v11_2.getInserting()) {
            v11_2.useNode();
        } else {
            v11_2.createNode(v4_18);
        }
        v11_2.disableReusing();
        float v4_20 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
        androidx.compose.runtime.Updater.set-impl(v4_20, v9_12, v16_7.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v4_20, v13_11, v16_7.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v4_20, v14_4, v16_7.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v4_20, v15_7, v16_7.getSetViewConfiguration());
        v11_2.enableReusing();
        v7_21.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
        v11_2.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v25_0 = v11_2;
        java.util.Iterator v31 = -1323940314;
        int v2_1 = 0;
        int v1_0 = 1;
        androidx.compose.material.TextKt.Text--4IGK_g(p66, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, v29_0.Ag(), androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505842, 0), v25_0, (p70 & 14), 0, 65534);
        androidx.compose.runtime.Composer v11_1 = v25_0;
        androidx.compose.ui.platform.ViewConfiguration v14_1 = 6;
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_0, v29_0.Ue()), v11_1, 6);
        v11_1.startReplaceableGroup(-1183561685);
        int v3_3 = 4;
        java.util.Iterator v29_1 = kotlin.collections.CollectionsKt.chunked(p67, 4).iterator();
        while (v29_1.hasNext()) {
            java.util.List v30_3 = ((java.util.List) v29_1.next());
            int v15_2 = 0;
            float v4_9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, v2_1, v1_0, 0);
            v11_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v5_11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v11_1, 0);
            int v6_4 = -1323940314;
            v11_1.startReplaceableGroup(-1323940314);
            int v7_4 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_2 = v10_1.getConstructor();
            float v4_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_9);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v12_2);
            }
            v11_1.disableReusing();
            int v12_3 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v12_3, v5_11, v10_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v7_4, v10_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v8_5, v10_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_3, v10_1.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            float v4_11 = 2058660585;
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v16_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v11_1.startReplaceableGroup(1153974131);
            java.util.Iterator v31_1 = v30_3.iterator();
            while (v31_1.hasNext()) {
                androidx.compose.ui.Modifier v5_20 = ((com.yunke.helper.ui.newMain.screen.TaskCreateItem) v31_1.next());
                int v7_9 = v5_20.c();
                v11_1.startReplaceableGroup(511388516);
                int v7_11 = (v11_1.changed(v7_9) | v11_1.changed(p68));
                int v9_5 = v11_1.rememberedValue();
                if ((v7_11 != 0) || (v9_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v9_5 = new com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateGroupCard$1$1$1$1$onClick$1$1(p68, v5_20);
                    v11_1.updateRememberedValue(v9_5);
                }
                v11_1.endReplaceableGroup();
                int v9_7 = ((kotlin.jvm.functions.Function0) v9_5);
                int v7_16 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
                long v17_3 = androidx.compose.ui.Modifier.Companion;
                androidx.compose.foundation.layout.RowScopeInstance v33_3 = v16_3;
                long v13_6 = v17_3;
                int v9_8 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.RowScope.weight$default(v16_3, v17_3, 1065353216, 0, 2, 0), v9_7, v11_1, 0);
                v11_1.startReplaceableGroup(-483455358);
                int v1_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v7_16, v11_1, 48);
                v11_1.startReplaceableGroup(v6_4);
                int v7_19 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v12_10 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v2_7 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.foundation.layout.RowScopeInstance v16_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v35_2 = v3_3;
                int v3_12 = v16_5.getConstructor();
                int v9_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_8);
                if (v11_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11_1.startReusableNode();
                if (!v11_1.getInserting()) {
                    v11_1.useNode();
                } else {
                    v11_1.createNode(v3_12);
                }
                v11_1.disableReusing();
                int v3_13 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
                androidx.compose.runtime.Updater.set-impl(v3_13, v1_3, v16_5.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v3_13, v7_19, v16_5.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v3_13, v12_10, v16_5.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v3_13, v2_7, v16_5.getSetViewConfiguration());
                v11_1.enableReusing();
                v9_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
                v11_1.startReplaceableGroup(v4_11);
                int v2_9 = v5_20;
                int v3_14 = com.yunke.helper.compose.theme.AppDimensions.a;
                long v17_6 = v13_6;
                float v65 = v4_11;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v5_20.a(), v11_1, 0), v2_9.b(), androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v13_6, v3_14.sf()), 0, 0, 0, 0, v11_1, 392, 120);
                androidx.compose.runtime.Composer v25_1 = v11_1;
                int v2_13 = v14_1;
                int v62 = v15_2;
                androidx.compose.material.TextKt.Text--4IGK_g(v2_9.b(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v17_6, 0, v3_14.Se(), 0, 0, 13, 0), com.yunke.helper.compose.theme.AppColors.a.o3(), v3_14.wg(), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 1, 0, 0, 0, v25_1, 3504, 3072, 122352);
                v11_1 = v25_1;
                v11_1.endReplaceableGroup();
                v11_1.endNode();
                v11_1.endReplaceableGroup();
                v11_1.endReplaceableGroup();
                v14_1 = v2_13;
                v16_3 = v33_3;
                v3_3 = v35_2;
                v15_2 = v62;
                v6_4 = -1323940314;
                v4_11 = v65;
                int v2 = 0;
            }
            int v35_1 = v3_3;
            int v64 = v6_4;
            int v2_4 = v14_1;
            androidx.compose.foundation.layout.RowScopeInstance v33_2 = v16_3;
            v11_1.endReplaceableGroup();
            v11_1.startReplaceableGroup(-795353524);
            int v3_9 = (4 - v30_3.size());
            int v12_4 = 0;
            while (v12_4 < v3_9) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v33_2, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v11_1, 0);
                v12_4++;
            }
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.Ue()), v11_1, v2_4);
            v14_1 = v2_4;
            v3_3 = v35_1;
            v1_0 = 1;
            v2_1 = 0;
        }
        v11_1.endReplaceableGroup();
        v11_1.endReplaceableGroup();
        v11_1.endNode();
        v11_1.endReplaceableGroup();
        v11_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        int v2_3 = v11_1.endRestartGroup();
        if (v2_3 != 0) {
            v2_3.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateGroupCard$2(p66, p67, p68, p70));
            return;
        } else {
            return;
        }
    }

    public static final void TaskCreateSheet(boolean p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function1 p14, androidx.compose.runtime.Composer p15, int p16)
    {
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheet$2 v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "onTaskType");
        androidx.compose.runtime.Composer v8 = p15.startRestartGroup(428570865);
        if ((p16 & 14) != 0) {
            v3_0 = p16;
        } else {
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheet$2 v3_2;
            if (!v8.changed(p12)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_0 = (v3_2 | p16);
        }
        if ((p16 & 112) == 0) {
            int v4_2;
            if (!v8.changedInstance(p13)) {
                v4_2 = 16;
            } else {
                v4_2 = 32;
            }
            v3_0 |= v4_2;
        }
        if ((p16 & 896) == 0) {
            int v4_5;
            if (!v8.changedInstance(p14)) {
                v4_5 = 128;
            } else {
                v4_5 = 256;
            }
            v3_0 |= v4_5;
        }
        if (((v3_0 & 731) == 146) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(428570865, v3_0, -1, "com.yunke.helper.ui.newMain.screen.TaskCreateSheet (TaskCreateSheet.kt:122)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialOverlayKt.MaterialOverlay-hYmLsZ8(p12, p13, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v8, 559747753, 1, new com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheet$1(p13, v3_0, p14)), v8, ((1572864 | (v3_0 & 14)) | (v3_0 & 112)), 60);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v2_9 = v8.endRestartGroup();
        if (v2_9 != null) {
            v2_9.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheet$2(p12, p13, p14, p16));
            return;
        } else {
            return;
        }
    }

    private static final void TaskCreateSheetPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v10_1 = p10.startRestartGroup(976305656);
        if ((p11 == 0) && (v10_1.getSkipping())) {
            v10_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(976305656, p11, -1, "com.yunke.helper.ui.newMain.screen.TaskCreateSheetPreview (TaskCreateSheet.kt:265)");
            }
            boolean v0_4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            v10_1.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheetPreview$1$2 v1_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v10_1, 0);
            v10_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v4_3 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_2 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v8_0 = v7.getConstructor();
            boolean v0_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_4);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v8_0);
            }
            v10_1.disableReusing();
            androidx.compose.runtime.Composer v8_1 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v8_1, v1_5, v7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_1, v4_3, v7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_1, v5_2, v7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_1, v6_2, v7.getSetViewConfiguration());
            v10_1.enableReusing();
            v0_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TaskCreateSheet(1, com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheetPreview$1$1.a, com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheetPreview$1$2.a, v10_1, 438);
            v10_1.endReplaceableGroup();
            v10_1.endNode();
            v10_1.endReplaceableGroup();
            v10_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_2 = v10_1.endRestartGroup();
        if (v10_2 != null) {
            v10_2.updateScope(new com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt$TaskCreateSheetPreview$2(p11));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$TaskCreateGroupCard(String p0, java.util.List p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TaskCreateGroupCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$TaskCreateSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TaskCreateSheetPreview(p0, p1);
        return;
    }

    public static final synthetic androidx.compose.ui.graphics.Brush access$getTaskCreateSheetBrush$p()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TaskCreateSheetBrush;
    }

    public static final synthetic java.util.List access$getTiktokCreateItems$p()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.TiktokCreateItems;
    }

    public static final synthetic java.util.List access$getWechatCreateItems$p()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.WechatCreateItems;
    }

    public static final synthetic java.util.List access$getXhsCreateItems$p()
    {
        return com.yunke.helper.ui.newMain.screen.TaskCreateSheetKt.XhsCreateItems;
    }
}
