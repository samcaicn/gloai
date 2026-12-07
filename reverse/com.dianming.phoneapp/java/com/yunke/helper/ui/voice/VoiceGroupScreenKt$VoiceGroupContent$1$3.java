package com.yunke.helper.ui.voice;
final class VoiceGroupScreenKt$VoiceGroupContent$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    final synthetic com.yunke.helper.ui.voice.VoiceTab[] a;
    final synthetic com.yunke.helper.ui.voice.VoiceViewModel$UiState b;
    final synthetic kotlin.jvm.functions.Function1 c;
    final synthetic int d;
    final synthetic androidx.compose.runtime.MutableState e;
    final synthetic androidx.compose.runtime.MutableState f;
    final synthetic androidx.compose.runtime.MutableState g;
    final synthetic kotlin.jvm.functions.Function0 h;

    VoiceGroupScreenKt$VoiceGroupContent$1$3(com.yunke.helper.ui.voice.VoiceTab[] p1, com.yunke.helper.ui.voice.VoiceViewModel$UiState p2, kotlin.jvm.functions.Function1 p3, int p4, androidx.compose.runtime.MutableState p5, androidx.compose.runtime.MutableState p6, androidx.compose.runtime.MutableState p7, kotlin.jvm.functions.Function0 p8)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        this.h = p8;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Number) p1).intValue(), ((androidx.compose.runtime.Composer) p2), ((Number) p3).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(int p36, androidx.compose.runtime.Composer p37, int p38)
    {
        long v3_1;
        if ((p38 & 14) != 0) {
            v3_1 = p38;
        } else {
            long v3_0;
            if (!p37.changed(p36)) {
                v3_0 = 2;
            } else {
                v3_0 = 4;
            }
            v3_1 = (v3_0 | p38);
        }
        if (((v3_1 & 91) == 18) && (p37.getSkipping())) {
            p37.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-240750971, p38, -1, "com.yunke.helper.ui.voice.VoiceGroupContent.<anonymous>.<anonymous> (VoiceGroupScreen.kt:193)");
            }
            String v1_14;
            int v8_0 = this.a[p36];
            int v9_0 = com.yunke.helper.ui.voice.VoiceTab.b;
            String v1_13 = this.b;
            if (v8_0 != v9_0) {
                v1_14 = v1_13.h();
            } else {
                v1_14 = v1_13.j();
            }
            long v10_0 = v1_14;
            String v1_18 = this.b.l();
            int v2_10 = this.c;
            p37.startReplaceableGroup(511388516);
            long v3_19 = (p37.changed(v2_10) | p37.changed(v8_0));
            int v4_41 = p37.rememberedValue();
            if ((v3_19 != 0) || (v4_41 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_41 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$pullState$1$1(v2_10, v8_0);
                p37.updateRememberedValue(v4_41);
            }
            p37.endReplaceableGroup();
            String v1_21 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.rememberPullRefreshState-UuyPYSY(v1_18, ((kotlin.jvm.functions.Function0) v4_41), 0, 0, p37, 0, 12);
            long v3_27 = androidx.compose.ui.Modifier.Companion;
            int v2_22 = com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.pullRefresh(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_27, 0, 1, 0), v1_21);
            long v5_21 = this.c;
            androidx.compose.ui.platform.ViewConfiguration v6_11 = this.e;
            int v7_7 = this.f;
            int v11_4 = this.g;
            int v16_3 = this.b;
            int v17_1 = this.h;
            p37.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v26 = androidx.compose.ui.Alignment.Companion;
            int v4_49 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v26.getTopStart(), 0, p37, 0);
            p37.startReplaceableGroup(-1323940314);
            int v12_0 = ((androidx.compose.ui.unit.Density) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_2 = ((androidx.compose.ui.unit.LayoutDirection) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v23_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            boolean v0_1 = v23_0.getConstructor();
            int v2_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_22);
            if (p37.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p37.startReusableNode();
            if (!p37.getInserting()) {
                p37.useNode();
            } else {
                p37.createNode(v0_1);
            }
            p37.disableReusing();
            boolean v0_2 = androidx.compose.runtime.Updater.constructor-impl(p37);
            int v24_2 = v1_21;
            androidx.compose.runtime.Updater.set-impl(v0_2, v4_49, v23_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_2, v12_0, v23_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_2, v14_2, v23_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_2, v15_2, v23_0.getSetViewConfiguration());
            p37.enableReusing();
            v2_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p37)), p37, Integer.valueOf(0));
            p37.startReplaceableGroup(2058660585);
            int v2_1 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_27, 0, 1, 0);
            p37.startReplaceableGroup(-483455358);
            int v4_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v26.getStart(), p37, 0);
            p37.startReplaceableGroup(-1323940314);
            long v14_7 = ((androidx.compose.ui.unit.Density) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_6 = ((androidx.compose.ui.unit.LayoutDirection) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_6 = ((androidx.compose.ui.platform.ViewConfiguration) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v0_6 = v23_0.getConstructor();
            int v2_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_1);
            if (p37.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p37.startReusableNode();
            if (!p37.getInserting()) {
                p37.useNode();
            } else {
                p37.createNode(v0_6);
            }
            p37.disableReusing();
            boolean v0_7 = androidx.compose.runtime.Updater.constructor-impl(p37);
            androidx.compose.runtime.Updater.set-impl(v0_7, v4_4, v23_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_7, v14_7, v23_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_7, v12_6, v23_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_7, v15_6, v23_0.getSetViewConfiguration());
            p37.enableReusing();
            v2_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p37)), p37, Integer.valueOf(0));
            p37.startReplaceableGroup(2058660585);
            boolean v0_11 = v16_3.k();
            String v1_12 = v16_3.i();
            p37.startReplaceableGroup(511388516);
            int v4_7 = (p37.changed(v5_21) | p37.changed(v8_0));
            int v12_8 = p37.rememberedValue();
            if ((v4_7 != 0) || (v12_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_8 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$1$1(v5_21, v8_0);
                p37.updateRememberedValue(v12_8);
            }
            p37.endReplaceableGroup();
            int v12_10 = ((kotlin.jvm.functions.Function0) v12_8);
            p37.startReplaceableGroup(511388516);
            int v4_13 = (p37.changed(v5_21) | p37.changed(v8_0));
            long v14_9 = p37.rememberedValue();
            if ((v4_13 != 0) || (v14_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v14_9 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$2$1(v5_21, v8_0);
                p37.updateRememberedValue(v14_9);
            }
            p37.endReplaceableGroup();
            long v14_11 = ((kotlin.jvm.functions.Function0) v14_9);
            p37.startReplaceableGroup(1157296644);
            int v4_16 = p37.changed(v5_21);
            int v15_8 = p37.rememberedValue();
            if ((v4_16 != 0) || (v15_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v15_8 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$3$1(v5_21);
                p37.updateRememberedValue(v15_8);
            }
            p37.endReplaceableGroup();
            int v15_10 = ((kotlin.jvm.functions.Function2) v15_8);
            p37.startReplaceableGroup(1157296644);
            int v4_20 = p37.changed(v5_21);
            String v28 = v0_11;
            boolean v0_12 = p37.rememberedValue();
            if ((v4_20 != 0) || (v0_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_12 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$4$1(v5_21);
                p37.updateRememberedValue(v0_12);
            }
            p37.endReplaceableGroup();
            boolean v0_14 = ((kotlin.jvm.functions.Function2) v0_12);
            p37.startReplaceableGroup(1157296644);
            int v4_24 = p37.changed(v6_11);
            long v5_1 = p37.rememberedValue();
            if ((v4_24 != 0) || (v5_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_1 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$5$1(v6_11);
                p37.updateRememberedValue(v5_1);
            }
            p37.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v29_1 = ((kotlin.jvm.functions.Function1) v5_1);
            p37.startReplaceableGroup(1157296644);
            int v4_28 = p37.changed(v7_7);
            long v5_3 = p37.rememberedValue();
            if ((v4_28 != 0) || (v5_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_3 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$6$1(v7_7);
                p37.updateRememberedValue(v5_3);
            }
            p37.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v30_1 = ((kotlin.jvm.functions.Function1) v5_3);
            p37.startReplaceableGroup(1157296644);
            long v5_5 = p37.changed(v11_4);
            androidx.compose.ui.platform.ViewConfiguration v6_0 = p37.rememberedValue();
            if ((v5_5 != 0) || (v6_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_0 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$7$1(v11_4);
                p37.updateRememberedValue(v6_0);
            }
            boolean v0_16;
            p37.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceViewModel$UiState v31_1 = v16_3;
            kotlin.jvm.functions.Function0 v32_1 = v17_1;
            boolean v33_0 = v3_27;
            String v1_15 = v8_0;
            boolean v0_15 = v9_0;
            com.yunke.helper.compose.components.pullrefresh.PullRefreshState v27_3 = v24_2;
            com.yunke.helper.ui.voice.VoiceListScreenKt.VoiceListScreen(v1_15, v10_0, v28, v1_12, v12_10, v14_11, v15_10, v0_14, v29_1, v30_1, ((kotlin.jvm.functions.Function1) v6_0), androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v3_27, 1065353216, 0, 2, 0), p37, 0, 0, 0);
            p37.startReplaceableGroup(980823707);
            if (v1_15 != v0_15) {
                v0_16 = v33_0;
            } else {
                boolean v0_17 = v26.getCenter();
                String v1_17 = v33_0;
                int v2_9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_17, 0, 1, 0);
                p37.startReplaceableGroup(1157296644);
                long v3_7 = v32_1;
                int v4_35 = p37.changed(v3_7);
                long v5_11 = p37.rememberedValue();
                if ((v4_35 != 0) || (v5_11 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v5_11 = new com.yunke.helper.ui.voice.VoiceGroupScreenKt$VoiceGroupContent$1$3$1$1$8$1(v3_7);
                    p37.updateRememberedValue(v5_11);
                }
                p37.endReplaceableGroup();
                int v2_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v2_9, 0, 0, 0, ((kotlin.jvm.functions.Function0) v5_11), 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
                p37.startReplaceableGroup(733328855);
                boolean v0_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_17, 0, p37, 6);
                p37.startReplaceableGroup(-1323940314);
                long v3_17 = ((androidx.compose.ui.unit.Density) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v5_18 = ((androidx.compose.ui.unit.LayoutDirection) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.platform.ViewConfiguration v6_8 = ((androidx.compose.ui.platform.ViewConfiguration) p37.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v7_3 = v23_0.getConstructor();
                int v2_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_12);
                if (p37.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                p37.startReusableNode();
                if (!p37.getInserting()) {
                    p37.useNode();
                } else {
                    p37.createNode(v7_3);
                }
                p37.disableReusing();
                int v7_4 = androidx.compose.runtime.Updater.constructor-impl(p37);
                androidx.compose.runtime.Updater.set-impl(v7_4, v0_18, v23_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_4, v3_17, v23_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_4, v5_18, v23_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_4, v6_8, v23_0.getSetViewConfiguration());
                p37.enableReusing();
                v2_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p37)), p37, Integer.valueOf(0));
                p37.startReplaceableGroup(2058660585);
                v0_16 = v1_17;
                androidx.compose.material3.TextKt.Text--4IGK_g("前往录制", 0, androidx.compose.ui.graphics.ColorKt.Color(4281545523), androidx.compose.ui.unit.TextUnitKt.getSp(16), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, p37, 3462, 0, 131058);
                p37.endReplaceableGroup();
                p37.endNode();
                p37.endReplaceableGroup();
                p37.endReplaceableGroup();
            }
            p37.endReplaceableGroup();
            p37.endReplaceableGroup();
            p37.endNode();
            p37.endReplaceableGroup();
            p37.endReplaceableGroup();
            com.yunke.helper.compose.components.pullrefresh.PullToRefreshKt.PullRefreshIndicator-jB83MbM(v31_1.l(), v27_3, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_16, v26.getTopCenter()), 0, com.yunke.helper.ui.voice.VoiceGroupScreenKt.access$getIndicatorGreen$p(), 0, p37, 24576, 40);
            p37.endReplaceableGroup();
            p37.endNode();
            p37.endReplaceableGroup();
            p37.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
