package com.yunke.helper.ui.voice.record;
public final class VoiceWaveformKt {

    public static final void VoiceWaveform-yrwZFoE(float p21, boolean p22, androidx.compose.ui.Modifier p23, int p24, long p25, androidx.compose.runtime.Composer p27, int p28, int p29)
    {
        androidx.compose.runtime.ScopeUpdateScope v4_3;
        float v1_0;
        androidx.compose.runtime.Composer v13 = p27.startRestartGroup(-725642129);
        if ((p29 & 1) == 0) {
            if ((p28 & 14) != 0) {
                v1_0 = p21;
                v4_3 = p28;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v4_11;
                v1_0 = p21;
                if (!v13.changed(p21)) {
                    v4_11 = 2;
                } else {
                    v4_11 = 4;
                }
                v4_3 = (v4_11 | p28);
            }
        } else {
            v4_3 = (p28 | 6);
            v1_0 = p21;
        }
        if ((p29 & 2) == 0) {
            if ((p28 & 112) == 0) {
                long v5_4;
                if (!v13.changed(p22)) {
                    v5_4 = 16;
                } else {
                    v5_4 = 32;
                }
                v4_3 |= v5_4;
            }
        } else {
            v4_3 |= 48;
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1;
        long v5_5 = (p29 & 4);
        if (v5_5 == 0) {
            if ((p28 & 896) != 0) {
                v6_1 = p23;
            } else {
                int v8_6;
                v6_1 = p23;
                if (!v13.changed(p23)) {
                    v8_6 = 128;
                } else {
                    v8_6 = 256;
                }
                v4_3 |= v8_6;
            }
        } else {
            v4_3 |= 384;
        }
        androidx.compose.animation.core.TweenSpec v9_8;
        int v8_7 = (p29 & 8);
        if (v8_7 == 0) {
            if ((p28 & 7168) != 0) {
                v9_8 = p24;
            } else {
                int v10_3;
                v9_8 = p24;
                if (!v13.changed(p24)) {
                    v10_3 = 1024;
                } else {
                    v10_3 = 2048;
                }
                v4_3 |= v10_3;
            }
        } else {
            v4_3 |= 3072;
        }
        int v11_3;
        int v10_4 = (p29 & 16);
        if (v10_4 == 0) {
            if ((57344 & p28) != 0) {
                v11_3 = p25;
            } else {
                com.yunke.helper.ui.voice.record.VoiceWaveformKt$VoiceWaveform$1 v14_4;
                v11_3 = p25;
                if (!v13.changed(p25)) {
                    v14_4 = 8192;
                } else {
                    v14_4 = 16384;
                }
                v4_3 |= v14_4;
            }
        } else {
            v4_3 |= 24576;
        }
        if (((46811 & v4_3) == 9362) && (v13.getSkipping())) {
            v13.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_2 = v6_1;
            androidx.compose.runtime.ScopeUpdateScope v4_10 = v9_8;
            long v5_0 = v11_3;
        } else {
            long v5_6;
            if (v5_5 == 0) {
                v5_6 = v6_1;
            } else {
                v5_6 = androidx.compose.ui.Modifier.Companion;
            }
            androidx.compose.runtime.ScopeUpdateScope v6_2;
            if (v8_7 == 0) {
                v6_2 = v9_8;
            } else {
                v6_2 = 30;
            }
            long v17;
            if (v10_4 == 0) {
                v17 = v11_3;
            } else {
                v17 = com.yunke.helper.compose.theme.AppColors.a.I0();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-725642129, v4_3, -1, "com.yunke.helper.ui.voice.record.VoiceWaveform (VoiceWaveform.kt:29)");
            }
            boolean v0_0 = Integer.valueOf(v6_2);
            v13.startReplaceableGroup(1157296644);
            boolean v0_1 = v13.changed(v0_0);
            androidx.compose.runtime.ScopeUpdateScope v4_1 = v13.rememberedValue();
            if ((v0_1) || (v4_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_1 = new java.util.ArrayList(v6_2);
                boolean v0_4 = 0;
                while (v0_4 < v6_2) {
                    v4_1.add(Float.valueOf(kotlin.random.Random.Default.nextFloat()));
                    v0_4++;
                }
                v13.updateRememberedValue(v4_1);
            }
            androidx.compose.runtime.ScopeUpdateScope v4_4;
            v13.endReplaceableGroup();
            if (!p22) {
                v4_4 = 0;
            } else {
                v4_4 = v1_0;
            }
            androidx.compose.runtime.ScopeUpdateScope v15_1 = v6_2;
            androidx.compose.foundation.CanvasKt.Canvas(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_6, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 60))), new com.yunke.helper.ui.voice.record.VoiceWaveformKt$VoiceWaveform$1(v15_1, ((java.util.List) v4_1), v17, androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(v4_4, androidx.compose.animation.core.AnimationSpecKt.tween$default(100, 0, androidx.compose.animation.core.EasingKt.getLinearEasing(), 2, 0), 0, 0, 0, v13, 0, 28)), v13, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_2 = v5_6;
            v4_10 = v15_1;
            v5_0 = v17;
        }
        androidx.compose.animation.core.TweenSpec v9_3 = v13.endRestartGroup();
        if (v9_3 != null) {
            v9_3.updateScope(new com.yunke.helper.ui.voice.record.VoiceWaveformKt$VoiceWaveform$2(v1_0, p22, v3_2, v4_10, v5_0, p28, p29));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceWaveformPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(-1895749212);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1895749212, p11, -1, "com.yunke.helper.ui.voice.record.VoiceWaveformPreview (VoiceWaveform.kt:69)");
            }
            v7.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v0_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7, 0);
            v7.startReplaceableGroup(-1323940314);
            int v1_6 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v3_2 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v4_2 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v5_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v6_0 = v5_0.getConstructor();
            boolean v10_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v6_0);
            }
            v7.disableReusing();
            androidx.compose.runtime.Composer v6_1 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v6_1, v0_5, v5_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v1_6, v5_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v3_2, v5_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_2, v5_0.getSetViewConfiguration());
            v7.enableReusing();
            v10_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveform-yrwZFoE(1058642330, 1, 0, 0, 0, v7, 54, 28);
            com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveform-yrwZFoE(1058642330, 0, 0, 0, 0, v7, 54, 28);
            com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveform-yrwZFoE(1065353216, 1, 0, 20, 0, v7, 3126, 20);
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v10_2 = v7.endRestartGroup();
        if (v10_2) {
            v10_2.updateScope(new com.yunke.helper.ui.voice.record.VoiceWaveformKt$VoiceWaveformPreview$2(p11));
            return;
        } else {
            return;
        }
    }

    private static final float VoiceWaveform_yrwZFoE$lambda$2(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    public static final synthetic void access$VoiceWaveformPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveformPreview(p0, p1);
        return;
    }

    public static final synthetic float access$VoiceWaveform_yrwZFoE$lambda$2(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.voice.record.VoiceWaveformKt.VoiceWaveform_yrwZFoE$lambda$2(p0);
    }
}
