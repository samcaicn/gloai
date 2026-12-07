package com.yunke.helper.ui.newMain.aiHosting.screen;
final class HostingAiReplyScreenKt$CheckIntervalCard$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval a;
    final synthetic String b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;
    final synthetic kotlin.jvm.functions.Function1 e;
    final synthetic androidx.compose.ui.focus.FocusManager f;

    HostingAiReplyScreenKt$CheckIntervalCard$1(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p1, String p2, kotlin.jvm.functions.Function1 p3, int p4, kotlin.jvm.functions.Function1 p5, androidx.compose.ui.focus.FocusManager p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(3);
        return;
    }

    public final void a(androidx.compose.foundation.layout.BoxScope p65, androidx.compose.runtime.Composer p66, int p67)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "$this$HostingCard");
        if (((p67 & 81) == 16) && (p66.getSkipping())) {
            p66.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(47508887, p67, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.CheckIntervalCard.<anonymous> (HostingAiReplyScreen.kt:436)");
            }
            int v7_2 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.RowScopeInstance v1_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v7_2, v26.n(), 0, 2, 0);
            String v2_14 = this.a;
            androidx.compose.ui.Modifier v5_3 = this.b;
            int v14_3 = this.c;
            int v15_2 = this.d;
            androidx.compose.runtime.Composer v8_4 = this.e;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$1$1$1$2 v9_5 = this.f;
            p66.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v10_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v27 = androidx.compose.ui.Alignment.Companion;
            int v11_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v10_6.getTop(), v27.getStart(), p66, 0);
            p66.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v3_18 = ((androidx.compose.ui.unit.Density) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v4_12 = ((androidx.compose.ui.unit.LayoutDirection) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_10 = ((androidx.compose.ui.platform.ViewConfiguration) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v28 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_5 = v28.getConstructor();
            androidx.compose.foundation.layout.RowScopeInstance v1_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_10);
            if (p66.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p66.startReusableNode();
            if (!p66.getInserting()) {
                p66.useNode();
            } else {
                p66.createNode(v13_5);
            }
            p66.disableReusing();
            int v13_6 = androidx.compose.runtime.Updater.constructor-impl(p66);
            androidx.compose.runtime.Updater.set-impl(v13_6, v11_9, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_6, v3_18, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_6, v4_12, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_6, v12_10, v28.getSetViewConfiguration());
            p66.enableReusing();
            v1_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p66)), p66, Integer.valueOf(0));
            p66.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function1 v31 = v8_4;
            boolean v0_2 = v10_6;
            androidx.compose.ui.focus.FocusManager v59 = v9_5;
            androidx.compose.ui.Modifier$Companion v60 = v7_2;
            int v63 = v15_2;
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval v61 = v2_14;
            androidx.compose.ui.Modifier v62 = v14_3;
            String v29_2 = v5_3;
            androidx.compose.material3.TextKt.Text--4IGK_g("托管状态下，多久看一次未回复消息", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_2, 0, v26.v2(), 0, 0, 13, 0), com.yunke.helper.compose.theme.AppColors.a.O3(), v26.R5(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, v26.Q6(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), p66, 200118, 6, 64464);
            androidx.compose.runtime.Composer v6_1 = p66;
            boolean v0_3 = v0_2.spacedBy-0680j_4(v26.t2());
            androidx.compose.foundation.layout.RowScopeInstance v1_6 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v60, 0, 1, 0), 0, v26.q2(), 0, v26.s2(), 5, 0);
            p66.startReplaceableGroup(693286680);
            boolean v0_4 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_3, v27.getTop(), p66, 6);
            p66.startReplaceableGroup(-1323940314);
            String v2_10 = ((androidx.compose.ui.unit.Density) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v3_6 = ((androidx.compose.ui.unit.LayoutDirection) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v4_3 = ((androidx.compose.ui.platform.ViewConfiguration) p66.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v5_1 = v28.getConstructor();
            androidx.compose.foundation.layout.RowScopeInstance v1_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_6);
            if (p66.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p66.startReusableNode();
            if (!p66.getInserting()) {
                p66.useNode();
            } else {
                p66.createNode(v5_1);
            }
            p66.disableReusing();
            androidx.compose.ui.Modifier v5_2 = androidx.compose.runtime.Updater.constructor-impl(p66);
            androidx.compose.runtime.Updater.set-impl(v5_2, v0_4, v28.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_2, v2_10, v28.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_2, v3_6, v28.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_2, v4_3, v28.getSetViewConfiguration());
            p66.enableReusing();
            v1_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6_1)), v6_1, Integer.valueOf(0));
            p66.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v1_9 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            p66.startReplaceableGroup(-1828650074);
            boolean v0_12 = com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.values();
            int v14_2 = v0_12.length;
            int v15_1 = 0;
            while (v15_1 < v14_2) {
                int v11_6;
                int v12_4;
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$1$1$1$2 v19_3;
                androidx.compose.ui.focus.FocusManager v23_3;
                int v7_6 = v0_12[v15_1];
                if (com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$WhenMappings.a[v7_6.ordinal()] != 1) {
                    int v17_3;
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$1$1$1$2 v9_3 = v1_9;
                    androidx.compose.runtime.Composer v8_3 = v6_1;
                    v12_4 = v61;
                    androidx.compose.ui.Modifier v10_3 = v62;
                    v11_6 = v63;
                    v8_3.startReplaceableGroup(1715153304);
                    String v16_3 = v7_6.b();
                    if (v7_6 != v12_4) {
                        v17_3 = 0;
                    } else {
                        v17_3 = 1;
                    }
                    androidx.compose.foundation.layout.RowScopeInstance v1_13 = v9_3;
                    v19_3 = v1_13;
                    androidx.compose.foundation.layout.RowScopeInstance v1_14 = v59;
                    v62 = v10_3;
                    v23_3 = v1_14;
                    com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientChipKt.HostingGradientChip-3GLzNTs(v16_3, v17_3, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$1$1$1$2(v1_14, v10_3, v7_6), androidx.compose.foundation.layout.RowScope.weight$default(v1_13, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), com.yunke.helper.compose.theme.AppDimensions.a.u2(), 0, 0, v8_3, 24576, 96);
                    p66.endReplaceableGroup();
                } else {
                    androidx.compose.foundation.layout.RowScopeInstance v1_16;
                    v6_1.startReplaceableGroup(1715152885);
                    String v2_20 = v61;
                    kotlin.jvm.functions.Function0 v3_12 = v1_9;
                    if (v7_6 != v2_20) {
                        v1_16 = 0;
                    } else {
                        v1_16 = 1;
                    }
                    v6_1.startReplaceableGroup(511388516);
                    kotlin.jvm.functions.Function1 v4_8 = v62;
                    androidx.compose.ui.Modifier v5_7 = (v6_1.changed(v4_8) | v6_1.changed(v7_6));
                    androidx.compose.runtime.Composer v8_6 = v6_1.rememberedValue();
                    if ((v5_7 != null) || (v8_6 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v8_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$1$1$1$1$1(v4_8, v7_6);
                        v6_1.updateRememberedValue(v8_6);
                    }
                    v6_1.endReplaceableGroup();
                    int v7_8 = v3_12;
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1$1$1$1$2 v9_7 = v7_8;
                    v11_6 = v63;
                    v12_4 = v2_20;
                    androidx.compose.ui.Modifier v10_9 = v4_8;
                    com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.access$CustomIntervalChip(v1_16, v29_2, ((kotlin.jvm.functions.Function0) v8_6), v31, androidx.compose.foundation.layout.RowScope.weight$default(v7_8, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v6_1, (v11_6 & 7280), 0);
                    v6_1.endReplaceableGroup();
                    v19_3 = v9_7;
                    v62 = v10_9;
                    v23_3 = v59;
                }
                v15_1++;
                v6_1 = p66;
                v63 = v11_6;
                v61 = v12_4;
                v1_9 = v19_3;
                v59 = v23_3;
            }
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endNode();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
            p66.endNode();
            p66.endReplaceableGroup();
            p66.endReplaceableGroup();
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
