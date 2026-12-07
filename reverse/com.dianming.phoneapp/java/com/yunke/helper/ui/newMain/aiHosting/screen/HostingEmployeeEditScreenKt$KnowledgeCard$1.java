package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingEmployeeEditScreenKt$KnowledgeCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic int c;
    final synthetic kotlin.jvm.functions.Function1 d;
    final synthetic kotlin.jvm.functions.Function1 e;

    HostingEmployeeEditScreenKt$KnowledgeCard$1(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p1, kotlin.jvm.functions.Function0 p2, int p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p96, androidx.compose.runtime.Composer p97, int p98)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p96, "$this$HostingCard");
        if (((p98 & 81) == 16) && (p97.getSkipping())) {
            p97.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(204361943, p98, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.KnowledgeCard.<anonymous> (HostingEmployeeEditScreen.kt:586)");
            }
            com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel v1_6 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v2_21 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_6, v26.n(), 0, 2, 0), 0, v26.w(), 1, 0);
            kotlin.jvm.functions.Function0 v3_9 = this.a;
            kotlin.jvm.functions.Function0 v4_5 = this.b;
            int v6_3 = this.c;
            kotlin.jvm.functions.Function1 v8_2 = this.d;
            int v9_1 = this.e;
            p97.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v11 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v27 = androidx.compose.ui.Alignment.Companion;
            int v12_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11.getTop(), v27.getStart(), p97, 0);
            p97.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v15_4 = ((androidx.compose.ui.unit.Density) p97.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v7_11 = ((androidx.compose.ui.unit.LayoutDirection) p97.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_6 = ((androidx.compose.ui.platform.ViewConfiguration) p97.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v28 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_6 = v28.getConstructor();
            boolean v2_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_21);
            if (p97.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p97.startReusableNode();
            if (!p97.getInserting()) {
                p97.useNode();
            } else {
                p97.createNode(v13_6);
            }
            p97.disableReusing();
            int v13_7 = androidx.compose.runtime.Updater.constructor-impl(p97);
            androidx.compose.runtime.Updater.set-impl(v13_7, v12_4, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_7, v15_4, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_7, v7_11, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_7, v10_6, v28.getSetViewConfiguration());
            p97.enableReusing();
            v2_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p97)), p97, Integer.valueOf(0));
            p97.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
            int v33_1 = v6_3;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v31_1 = v3_9;
            kotlin.jvm.functions.Function0 v60 = v4_5;
            kotlin.jvm.functions.Function1 v62 = v9_1;
            androidx.compose.foundation.layout.Arrangement v63 = v11;
            kotlin.jvm.functions.Function1 v61 = v8_2;
            java.util.Iterator v0_1 = v1_6;
            androidx.compose.material3.TextKt.Text--4IGK_g("知识", 0, v29.O3(), v26.E(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p97, 200070, 0, 65490);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v26.G()), p97, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g("上传知识库文件，数智员工将基于文件内容进行回复", 0, v29.i(), v26.e0(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p97, 3462, 0, 65522);
            p97.startReplaceableGroup(837427996);
            if (!v31_1.t().isEmpty()) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v26.G()), p97, 6);
                com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel v1_14 = v63.spacedBy-0680j_4(v26.G());
                p97.startReplaceableGroup(-483455358);
                com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel v1_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_14, v27.getStart(), p97, 6);
                p97.startReplaceableGroup(-1323940314);
                boolean v2_17 = ((androidx.compose.ui.unit.Density) p97.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                kotlin.jvm.functions.Function0 v3_7 = ((androidx.compose.ui.unit.LayoutDirection) p97.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                kotlin.jvm.functions.Function0 v4_4 = ((androidx.compose.ui.platform.ViewConfiguration) p97.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v6_1 = v28.getConstructor();
                java.util.Iterator v0_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_1);
                if (p97.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p97.startReusableNode();
                if (!p97.getInserting()) {
                    p97.useNode();
                } else {
                    p97.createNode(v6_1);
                }
                p97.disableReusing();
                int v6_2 = androidx.compose.runtime.Updater.constructor-impl(p97);
                androidx.compose.runtime.Updater.set-impl(v6_2, v1_15, v28.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v6_2, v2_17, v28.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v6_2, v3_7, v28.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v6_2, v4_4, v28.getSetViewConfiguration());
                p97.enableReusing();
                v0_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p97)), p97, Integer.valueOf(0));
                p97.startReplaceableGroup(2058660585);
                p97.startReplaceableGroup(837428258);
                java.util.Iterator v0_6 = v31_1.t().iterator();
                while (v0_6.hasNext()) {
                    kotlin.jvm.functions.Function1 v7_8;
                    com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel v1_27 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel) v0_6.next());
                    boolean v2_22 = v31_1.s();
                    p97.startReplaceableGroup(1157296644);
                    kotlin.jvm.functions.Function0 v4_6 = p97.changed(v1_27);
                    int v6_4 = p97.rememberedValue();
                    if ((v4_6 == null) && (v6_4 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v7_8 = v61;
                    } else {
                        v7_8 = v61;
                        v6_4 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$KnowledgeCard$1$1$1$1$1$1(v7_8, v1_27);
                        p97.updateRememberedValue(v6_4);
                    }
                    kotlin.jvm.functions.Function1 v8_3;
                    p97.endReplaceableGroup();
                    int v6_6 = ((kotlin.jvm.functions.Function0) v6_4);
                    p97.startReplaceableGroup(1157296644);
                    kotlin.jvm.functions.Function0 v3_11 = p97.changed(v1_27);
                    kotlin.jvm.functions.Function0 v4_9 = p97.rememberedValue();
                    if ((v3_11 == null) && (v4_9 != androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v8_3 = v62;
                    } else {
                        v8_3 = v62;
                        v4_9 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$KnowledgeCard$1$1$1$1$2$1(v8_3, v1_27);
                        p97.updateRememberedValue(v4_9);
                    }
                    p97.endReplaceableGroup();
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.access$KnowledgeFileRow(v1_27, v2_22, v6_6, ((kotlin.jvm.functions.Function0) v4_9), p97, 0);
                    v61 = v7_8;
                    v62 = v8_3;
                }
                p97.endReplaceableGroup();
                p97.endReplaceableGroup();
                p97.endNode();
                p97.endReplaceableGroup();
                p97.endReplaceableGroup();
            }
            p97.endReplaceableGroup();
            p97.startReplaceableGroup(78566425);
            if (v31_1.s()) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.h0()), p97, 6);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.access$UploadDashedButton((v31_1.t().isEmpty() ^ 1), v60, p97, (v33_1 & 112));
            }
            p97.endReplaceableGroup();
            p97.endReplaceableGroup();
            p97.endNode();
            p97.endReplaceableGroup();
            p97.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.a(((androidx.compose.foundation.layout.BoxScope) p1), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
