package com.yunke.helper.ui.voice.record;
public final class VoiceRecordScreenKt {

    private static final void ActionText(String p26, boolean p27, kotlin.jvm.functions.Function0 p28, androidx.compose.runtime.Composer p29, int p30)
    {
        int v6_0;
        int v5_2 = p29.startRestartGroup(-940381549);
        if ((p30 & 14) != 0) {
            v6_0 = p30;
        } else {
            int v6_5;
            if (!v5_2.changed(p26)) {
                v6_5 = 2;
            } else {
                v6_5 = 4;
            }
            v6_0 = (v6_5 | p30);
        }
        if ((p30 & 112) == 0) {
            int v7_3;
            if (!v5_2.changed(p27)) {
                v7_3 = 16;
            } else {
                v7_3 = 32;
            }
            v6_0 |= v7_3;
        }
        if ((p30 & 896) == 0) {
            int v7_6;
            if (!v5_2.changedInstance(p28)) {
                v7_6 = 128;
            } else {
                v7_6 = 256;
            }
            v6_0 |= v7_6;
        }
        if (((v6_0 & 731) == 146) && (v5_2.getSkipping())) {
            v5_2.skipToGroupEnd();
            int v21_0 = v5_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-940381549, v6_0, -1, "com.yunke.helper.ui.voice.record.ActionText (VoiceRecordScreen.kt:168)");
            }
            int v7_11;
            long v4_5 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p27) {
                v7_11 = v4_5.I0();
            } else {
                v7_11 = v4_5.G0();
            }
            int v11_3;
            long v4_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v9_1 = v4_6.yg();
            long v13_1 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.Modifier.Companion, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v4_6.Ne()));
            int v11_2 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p27) {
                v11_3 = v11_2.P3();
            } else {
                v11_3 = v11_2.I0();
            }
            int v19_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v13_1, v11_3, 0, 2, 0);
            v5_2.startReplaceableGroup(1157296644);
            int v11_5 = v5_2.changed(p28);
            int v12_4 = v5_2.rememberedValue();
            if ((v11_5 != 0) || (v12_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_4 = new com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$ActionText$1$1(p28);
                v5_2.updateRememberedValue(v12_4);
            }
            v5_2.endReplaceableGroup();
            v21_0 = v5_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p26, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v19_1, 0, 0, 0, ((kotlin.jvm.functions.Function0) v12_4), 7, 0), v4_6.Xe(), v4_6.Se()), v7_11, v9_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v21_0, ((v6_0 & 14) | 3072), 0, 131056);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v21_0.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$ActionText$2(p26, p27, p28, p30));
            return;
        } else {
            return;
        }
    }

    public static final void VoiceRecordScreen(com.yunke.helper.ui.voice.record.RecordState p51, String p52, float p53, boolean p54, int p55, kotlin.jvm.functions.Function0 p56, kotlin.jvm.functions.Function0 p57, kotlin.jvm.functions.Function0 p58, kotlin.jvm.functions.Function0 p59, kotlin.jvm.functions.Function0 p60, androidx.compose.runtime.Composer p61, int p62)
    {
        androidx.compose.ui.Modifier v11_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p52, "elapsedText");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "onToggleRecord");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "onPlayClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onRestartClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p59, "onUploadClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p60, "onBack");
        String v10_3 = p61.startRestartGroup(1135282290);
        if ((p62 & 14) != 0) {
            v11_1 = p62;
        } else {
            androidx.compose.ui.Modifier v11_4;
            if (!v10_3.changed(p51)) {
                v11_4 = 2;
            } else {
                v11_4 = 4;
            }
            v11_1 = (v11_4 | p62);
        }
        if ((p62 & 112) == 0) {
            long v14_5;
            if (!v10_3.changed(p52)) {
                v14_5 = 16;
            } else {
                v14_5 = 32;
            }
            v11_1 |= v14_5;
        }
        if ((p62 & 896) == 0) {
            androidx.compose.runtime.Composer v15_7;
            if (!v10_3.changed(p53)) {
                v15_7 = 128;
            } else {
                v15_7 = 256;
            }
            v11_1 |= v15_7;
        }
        if ((p62 & 7168) == 0) {
            int v16_14;
            if (!v10_3.changed(p54)) {
                v16_14 = 1024;
            } else {
                v16_14 = 2048;
            }
            v11_1 |= v16_14;
        }
        if ((p62 & 57344) == 0) {
            int v16_20;
            if (!v10_3.changed(p55)) {
                v16_20 = 8192;
            } else {
                v16_20 = 16384;
            }
            v11_1 |= v16_20;
        }
        if ((p62 & 458752) == 0) {
            int v16_26;
            if (!v10_3.changedInstance(p56)) {
                v16_26 = 65536;
            } else {
                v16_26 = 131072;
            }
            v11_1 |= v16_26;
        }
        if ((p62 & 3670016) == 0) {
            int v16_31;
            if (!v10_3.changedInstance(p57)) {
                v16_31 = 524288;
            } else {
                v16_31 = 1048576;
            }
            v11_1 |= v16_31;
        }
        if ((p62 & 29360128) == 0) {
            int v16_36;
            if (!v10_3.changedInstance(p58)) {
                v16_36 = 4194304;
            } else {
                v16_36 = 8388608;
            }
            v11_1 |= v16_36;
        }
        if ((p62 & 234881024) == 0) {
            int v16_3;
            if (!v10_3.changedInstance(p59)) {
                v16_3 = 33554432;
            } else {
                v16_3 = 67108864;
            }
            v11_1 |= v16_3;
        }
        if ((p62 & 1879048192) == 0) {
            int v16_7;
            if (!v10_3.changedInstance(p60)) {
                v16_7 = 268435456;
            } else {
                v16_7 = 536870912;
            }
            v11_1 |= v16_7;
        }
        if (((v11_1 & 1533916891) == 306783378) && (v10_3.getSkipping())) {
            v10_3.skipToGroupEnd();
            com.yunke.helper.ui.voice.record.RecordState v9_0 = p51;
            kotlin.jvm.functions.Function0 v31_0 = v10_3;
            int v1_1 = p55;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1135282290, v11_1, -1, "com.yunke.helper.ui.voice.record.VoiceRecordScreen (VoiceRecordScreen.kt:34)");
            }
            com.yunke.helper.ui.voice.record.RecordState v9_4 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v35 = com.yunke.helper.compose.theme.AppColors.a;
            int v17_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v9_4, 0, 1, 0), v35.G0(), 0, 2, 0);
            v10_3.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v37 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v38 = androidx.compose.ui.Alignment.Companion;
            int v8_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v37.getTop(), v38.getStart(), v10_3, 0);
            v10_3.startReplaceableGroup(-1323940314);
            long v12_10 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v13_6 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function3 v2_4 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v39 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v3_1 = v39.getConstructor();
            float v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v17_1);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v3_1);
            }
            v10_3.disableReusing();
            int v3_2 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v3_2, v8_4, v39.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_2, v12_10, v39.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_2, v13_6, v39.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_2, v2_4, v39.getSetViewConfiguration());
            v10_3.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            int v3_4 = v38.getCenter();
            com.yunke.helper.compose.theme.AppDimensions v41 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v12_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_4, 0, 1, 0), 0, v41.Se(), 1, 0);
            v10_3.startReplaceableGroup(733328855);
            int v3_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_4, 0, v10_3, 6);
            v10_3.startReplaceableGroup(-1323940314);
            float v4_7 = ((androidx.compose.ui.unit.Density) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_8 = ((androidx.compose.ui.unit.LayoutDirection) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_9 = ((androidx.compose.ui.platform.ViewConfiguration) v10_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v13_9 = v39.getConstructor();
            long v12_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_12);
            if (v10_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_3.startReusableNode();
            if (!v10_3.getInserting()) {
                v10_3.useNode();
            } else {
                v10_3.createNode(v13_9);
            }
            v10_3.disableReusing();
            float v13_10 = androidx.compose.runtime.Updater.constructor-impl(v10_3);
            androidx.compose.runtime.Updater.set-impl(v13_10, v3_5, v39.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_10, v4_7, v39.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_10, v5_8, v39.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_10, v8_9, v39.getSetViewConfiguration());
            v10_3.enableReusing();
            v12_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_3)), v10_3, Integer.valueOf(0));
            v10_3.startReplaceableGroup(2058660585);
            long v12_14 = v35.J3();
            long v14_0 = v41.yg();
            int v22_4 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v9_4, v38.getCenterStart()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v41.Ne()));
            v10_3.startReplaceableGroup(1157296644);
            float v4_11 = v10_3.changed(p60);
            int v5_9 = v10_3.rememberedValue();
            if ((v4_11 != 0) || (v5_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_9 = new com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreen$1$1$1$1(p60);
                v10_3.updateRememberedValue(v5_9);
            }
            v10_3.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v31_2 = v10_3;
            int v42_1 = v11_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("返回", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v22_4, 0, 0, 0, ((kotlin.jvm.functions.Function0) v5_9), 7, 0), v41.Xe(), 0, 0, 0, 14, 0), v12_14, v14_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v31_2, 3462, 0, 131056);
            androidx.compose.ui.text.font.FontWeight$Companion v44_1 = androidx.compose.ui.text.font.FontWeight.Companion;
            androidx.compose.material3.TextKt.Text--4IGK_g("录制语音", 0, v35.O3(), v41.Cg(), 0, v44_1.getBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v31_2, 200070, 0, 131026);
            v31_2.endReplaceableGroup();
            v31_2.endNode();
            v31_2.endReplaceableGroup();
            v31_2.endReplaceableGroup();
            int v43 = 0;
            int v27 = 1;
            int v30 = 1157296644;
            kotlin.Unit v0_5 = v9_4;
            androidx.compose.material3.TextKt.Text--4IGK_g(p52, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_4, 0, 1, 0), 0, v41.mf(), 0, 0, 13, 0), v41.Xe(), 0, 2, 0), v35.O3(), v41.Ag(), 0, v44_1.getBold(), 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v31_2, (((v42_1 >> 3) & 14) | 200112), 0, 130512);
            kotlin.jvm.functions.Function3 v2_18 = (v42_1 >> 6);
            int v16_11 = v31_2;
            com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveform-yrwZFoE(p53, p54, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v0_5, v41.Xe(), 0, 2, 0), 0, 0, v16_11, (((v2_18 & 14) | 384) | (v2_18 & 112)), 24);
            String v10_9 = v16_11;
            int v3_14 = v0_5;
            kotlin.jvm.functions.Function3 v2_21 = v3_14;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v3_14, 1065353216, 0, 2, 0), v10_9, 0);
            kotlin.Unit v0_8 = com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$WhenMappings.a[p51.ordinal()];
            if ((v0_8 == 1) || (v0_8 == 2)) {
                float v13 = p58;
                v10_9.startReplaceableGroup(-433103969);
                int v1_5 = v38.getCenterHorizontally();
                int v5_15 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_21, 0, 1, 0), 0, 0, 0, v41.mf(), 7, 0);
                v10_9.startReplaceableGroup(-483455358);
                int v1_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v37.getTop(), v1_5, v10_9, 48);
                v10_9.startReplaceableGroup(-1323940314);
                int v8_17 = ((androidx.compose.ui.unit.Density) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                com.yunke.helper.ui.voice.record.RecordState v9_15 = ((androidx.compose.ui.unit.LayoutDirection) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                androidx.compose.ui.Modifier v11_12 = ((androidx.compose.ui.platform.ViewConfiguration) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                long v14_13 = v39.getConstructor();
                int v5_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_15);
                if (v10_9.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v10_9.startReusableNode();
                if (!v10_9.getInserting()) {
                    v10_9.useNode();
                } else {
                    v10_9.createNode(v14_13);
                }
                androidx.compose.runtime.Composer v15_14;
                v10_9.disableReusing();
                long v14_14 = androidx.compose.runtime.Updater.constructor-impl(v10_9);
                androidx.compose.runtime.Updater.set-impl(v14_14, v1_6, v39.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v14_14, v8_17, v39.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v14_14, v9_15, v39.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v14_14, v11_12, v39.getSetViewConfiguration());
                v10_9.enableReusing();
                v5_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_9)), v10_9, Integer.valueOf(0));
                v10_9.startReplaceableGroup(2058660585);
                int v1_12 = v38.getCenter();
                long v14_15 = androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_21, androidx.compose.ui.unit.Dp.constructor-impl(((float) 88))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape(50));
                int v5_21 = com.yunke.helper.ui.voice.record.RecordState.b;
                v9_0 = p51;
                if (p51 != v5_21) {
                    v15_14 = v35.I0();
                } else {
                    v15_14 = v35.M3();
                }
                androidx.compose.ui.Modifier v20_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v14_15, v15_14, 0, 2, 0);
                v10_9.startReplaceableGroup(1157296644);
                androidx.compose.ui.Modifier v11_13 = v10_9.changed(p56);
                long v14_16 = v10_9.rememberedValue();
                if ((v11_13 != null) || (v14_16 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v14_16 = new com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreen$1$2$1$1(p56);
                    v10_9.updateRememberedValue(v14_16);
                }
                v10_9.endReplaceableGroup();
                androidx.compose.ui.Modifier v11_16 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v20_5, 0, 0, 0, ((kotlin.jvm.functions.Function0) v14_16), 7, 0);
                v10_9.startReplaceableGroup(733328855);
                int v1_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_12, 0, v10_9, 6);
                v10_9.startReplaceableGroup(-1323940314);
                int v7_5 = ((androidx.compose.ui.unit.Density) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                long v12_21 = ((androidx.compose.ui.unit.LayoutDirection) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                long v14_21 = ((androidx.compose.ui.platform.ViewConfiguration) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.runtime.Composer v15_15 = v39.getConstructor();
                androidx.compose.ui.Modifier v11_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_16);
                if (v10_9.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v10_9.startReusableNode();
                if (!v10_9.getInserting()) {
                    v10_9.useNode();
                } else {
                    v10_9.createNode(v15_15);
                }
                kotlin.Unit v0_10;
                v10_9.disableReusing();
                androidx.compose.runtime.Composer v15_16 = androidx.compose.runtime.Updater.constructor-impl(v10_9);
                androidx.compose.runtime.Updater.set-impl(v15_16, v1_13, v39.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v15_16, v7_5, v39.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v15_16, v12_21, v39.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v15_16, v14_21, v39.getSetViewConfiguration());
                v10_9.enableReusing();
                v11_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_9)), v10_9, Integer.valueOf(0));
                v10_9.startReplaceableGroup(2058660585);
                if (p51 != v5_21) {
                    v0_10 = "开始";
                } else {
                    v0_10 = "停止";
                }
                kotlin.Unit v0_11;
                v31_0 = v10_9;
                androidx.compose.material3.TextKt.Text--4IGK_g(v0_10, 0, v35.G0(), v41.Ag(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v31_0, 3456, 0, 131058);
                v31_0.endReplaceableGroup();
                v31_0.endNode();
                v31_0.endReplaceableGroup();
                v31_0.endReplaceableGroup();
                if (p51 != v5_21) {
                    v1_1 = p55;
                    v0_11 = "点击开始录制";
                } else {
                    kotlin.Unit v0_13 = new StringBuilder();
                    v0_13.append("录制中，最长");
                    v1_1 = p55;
                    v0_13.append(p55);
                    v0_13.append("秒");
                    v0_11 = v0_13.toString();
                }
                androidx.compose.material3.TextKt.Text--4IGK_g(v0_11, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v2_21, 0, v41.Xe(), 0, 0, 13, 0), v35.J3(), v41.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v31_0, 3504, 0, 131056);
                v31_0.endReplaceableGroup();
                v31_0.endNode();
                v31_0.endReplaceableGroup();
                v31_0.endReplaceableGroup();
                v31_0.endReplaceableGroup();
            } else {
                if (v0_8 == 3) {
                    v10_9.startReplaceableGroup(-433102479);
                    int v1_21 = v37.getSpaceEvenly();
                    kotlin.jvm.functions.Function3 v2_22 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_21, 0, 1, 0), 0, 0, 0, v41.mf(), 7, 0);
                    v10_9.startReplaceableGroup(693286680);
                    int v1_22 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_21, v38.getTop(), v10_9, 6);
                    v10_9.startReplaceableGroup(-1323940314);
                    int v6_9 = ((androidx.compose.ui.unit.Density) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                    int v7_12 = ((androidx.compose.ui.unit.LayoutDirection) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                    int v8_27 = ((androidx.compose.ui.platform.ViewConfiguration) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                    com.yunke.helper.ui.voice.record.RecordState v9_16 = v39.getConstructor();
                    kotlin.jvm.functions.Function3 v2_23 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_22);
                    if (v10_9.getApplier() == null) {
                        androidx.compose.runtime.ComposablesKt.invalidApplier();
                    }
                    v10_9.startReusableNode();
                    if (!v10_9.getInserting()) {
                        v10_9.useNode();
                    } else {
                        v10_9.createNode(v9_16);
                    }
                    v10_9.disableReusing();
                    com.yunke.helper.ui.voice.record.RecordState v9_17 = androidx.compose.runtime.Updater.constructor-impl(v10_9);
                    androidx.compose.runtime.Updater.set-impl(v9_17, v1_22, v39.getSetMeasurePolicy());
                    androidx.compose.runtime.Updater.set-impl(v9_17, v6_9, v39.getSetDensity());
                    androidx.compose.runtime.Updater.set-impl(v9_17, v7_12, v39.getSetLayoutDirection());
                    androidx.compose.runtime.Updater.set-impl(v9_17, v8_27, v39.getSetViewConfiguration());
                    v10_9.enableReusing();
                    v2_23.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_9)), v10_9, Integer.valueOf(0));
                    v10_9.startReplaceableGroup(2058660585);
                    com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.ActionText("试听", 0, p57, v10_9, (((v42_1 >> 12) & 896) | 54));
                    com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.ActionText("重录", 0, p58, v10_9, (((v42_1 >> 15) & 896) | 54));
                    com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.ActionText("上传", 1, p59, v10_9, (((v42_1 >> 18) & 896) | 54));
                    v10_9.endReplaceableGroup();
                    v10_9.endNode();
                    v10_9.endReplaceableGroup();
                    v10_9.endReplaceableGroup();
                    v10_9.endReplaceableGroup();
                } else {
                    if (v0_8 == 4) {
                        v10_9.startReplaceableGroup(-433101886);
                        kotlin.Unit v0_25 = v37.getCenter();
                        int v7_14 = v38.getCenterVertically();
                        int v5_23 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_21, 0, 1, 0), 0, 0, 0, v41.mf(), 7, 0);
                        v10_9.startReplaceableGroup(693286680);
                        kotlin.Unit v0_26 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v0_25, v7_14, v10_9, 54);
                        v10_9.startReplaceableGroup(-1323940314);
                        int v6_14 = ((androidx.compose.ui.unit.Density) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                        int v7_18 = ((androidx.compose.ui.unit.LayoutDirection) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                        int v8_30 = ((androidx.compose.ui.platform.ViewConfiguration) v10_9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                        com.yunke.helper.ui.voice.record.RecordState v9_19 = v39.getConstructor();
                        int v5_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_23);
                        if (v10_9.getApplier() == null) {
                            androidx.compose.runtime.ComposablesKt.invalidApplier();
                        }
                        v10_9.startReusableNode();
                        if (!v10_9.getInserting()) {
                            v10_9.useNode();
                        } else {
                            v10_9.createNode(v9_19);
                        }
                        v10_9.disableReusing();
                        com.yunke.helper.ui.voice.record.RecordState v9_20 = androidx.compose.runtime.Updater.constructor-impl(v10_9);
                        androidx.compose.runtime.Updater.set-impl(v9_20, v0_26, v39.getSetMeasurePolicy());
                        androidx.compose.runtime.Updater.set-impl(v9_20, v6_14, v39.getSetDensity());
                        androidx.compose.runtime.Updater.set-impl(v9_20, v7_18, v39.getSetLayoutDirection());
                        androidx.compose.runtime.Updater.set-impl(v9_20, v8_30, v39.getSetViewConfiguration());
                        v10_9.enableReusing();
                        v5_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_9)), v10_9, Integer.valueOf(0));
                        v10_9.startReplaceableGroup(2058660585);
                        int v17_18 = v10_9;
                        androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_21, androidx.compose.ui.unit.Dp.constructor-impl(((float) 18))), v35.I0(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), 0, 0, v17_18, 438, 24);
                        v31_0 = v17_18;
                        androidx.compose.material3.TextKt.Text--4IGK_g("上传中...", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v2_21, v41.Se(), 0, 0, 0, 14, 0), v35.J3(), v41.yg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v31_0, 3510, 0, 131056);
                        String v10_0 = v31_0;
                        v10_0.endReplaceableGroup();
                        v10_0.endNode();
                        v10_0.endReplaceableGroup();
                        v10_0.endReplaceableGroup();
                        v10_0.endReplaceableGroup();
                        v9_0 = p51;
                        v1_1 = p55;
                        v31_0.endReplaceableGroup();
                        v31_0.endNode();
                        v31_0.endReplaceableGroup();
                        v31_0.endReplaceableGroup();
                        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                            androidx.compose.runtime.ComposerKt.traceEventEnd();
                        }
                        long v12_0 = v31_0.endRestartGroup();
                        if (v12_0 != 0) {
                            v12_0.updateScope(new com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreen$2(v9_0, p52, p53, p54, v1_1, p56, p57, p58, p59, p60, p62));
                            return;
                        } else {
                            return;
                        }
                    } else {
                        v10_9.startReplaceableGroup(-433101009);
                        v10_9.endReplaceableGroup();
                    }
                }
                v9_0 = p51;
                v1_1 = p55;
                v31_0 = v10_9;
            }
        }
    }

    private static final void VoiceRecordScreenPreview(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.Composer v11 = p13.startRestartGroup(-1810311516);
        if ((p14 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1810311516, p14, -1, "com.yunke.helper.ui.voice.record.VoiceRecordScreenPreview (VoiceRecordScreen.kt:187)");
            }
            com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.VoiceRecordScreen(com.yunke.helper.ui.voice.record.RecordState.c, "00:12", 0, 0, 55, com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreenPreview$1.a, com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreenPreview$2.a, com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreenPreview$3.a, com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreenPreview$4.a, com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreenPreview$5.a, v11, 920350134);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v13_3 = v11.endRestartGroup();
        if (v13_3 != null) {
            v13_3.updateScope(new com.yunke.helper.ui.voice.record.VoiceRecordScreenKt$VoiceRecordScreenPreview$6(p14));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$ActionText(String p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.ActionText(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$VoiceRecordScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.record.VoiceRecordScreenKt.VoiceRecordScreenPreview(p0, p1);
        return;
    }
}
