package com.yunke.helper.ui.newMain.material.components;
public final class MaterialTextMessageSheetKt {
    private static final int MAX_TEXT_MESSAGE = 600;

    public static final void MaterialTextMessageSheet(kotlin.jvm.functions.Function1 p24, kotlin.jvm.functions.Function0 p25, androidx.compose.runtime.Composer p26, int p27)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$1$submitSave$1 v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onSave");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onClose");
        androidx.compose.runtime.Composer v12_0 = p26.startRestartGroup(-372052764);
        if ((p27 & 14) != 0) {
            v3_1 = p27;
        } else {
            com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$1$submitSave$1 v3_7;
            if (!v12_0.changedInstance(p24)) {
                v3_7 = 2;
            } else {
                v3_7 = 4;
            }
            v3_1 = (v3_7 | p27);
        }
        if ((p27 & 112) == 0) {
            com.yunke.helper.compose.theme.AppDimensions v4_8;
            if (!v12_0.changedInstance(p25)) {
                v4_8 = 16;
            } else {
                v4_8 = 32;
            }
            v3_1 |= v4_8;
        }
        if (((v3_1 & 91) == 18) && (v12_0.getSkipping())) {
            v12_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-372052764, v3_1, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheet (MaterialTextMessageSheet.kt:46)");
            }
            v12_0.startReplaceableGroup(-492369756);
            boolean v1_17 = v12_0.rememberedValue();
            com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$1$submitSave$1 v10_3 = androidx.compose.runtime.Composer.Companion;
            if (v1_17 == v10_3.getEmpty()) {
                v1_17 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
                v12_0.updateRememberedValue(v1_17);
            }
            v12_0.endReplaceableGroup();
            int v13_3 = ((androidx.compose.runtime.MutableState) v1_17);
            int v14_1 = kotlin.text.StringsKt.trim(com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.MaterialTextMessageSheet$lambda$1(v13_3)).toString();
            androidx.compose.ui.Modifier$Companion v15 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v5_9 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.imePadding(com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetContainer(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15, 0, 1, 0), v12_0, 6));
            v12_0.startReplaceableGroup(-483455358);
            boolean v1_27 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v12_0, 0);
            v12_0.startReplaceableGroup(-1323940314);
            com.yunke.helper.compose.theme.AppDimensions v4_19 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            float v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            String v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v11_0 = v18_0.getConstructor();
            androidx.compose.ui.Modifier v5_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_9);
            if (v12_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_0.startReusableNode();
            if (!v12_0.getInserting()) {
                v12_0.useNode();
            } else {
                v12_0.createNode(v11_0);
            }
            v12_0.disableReusing();
            androidx.compose.ui.Modifier v11_1 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
            androidx.compose.runtime.Updater.set-impl(v11_1, v1_27, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v4_19, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_5, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_2, v18_0.getSetViewConfiguration());
            v12_0.enableReusing();
            v5_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
            v12_0.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeader("新建文本消息", p25, 0, v12_0, ((v3_1 & 112) | 6), 4);
            v12_0.startReplaceableGroup(-492369756);
            boolean v1_9 = v12_0.rememberedValue();
            if (v1_9 == v10_3.getEmpty()) {
                v1_9 = new com.yunke.helper.compose.components.ThrottleState();
                v12_0.updateRememberedValue(v1_9);
            }
            v12_0.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$1$submitSave$1 v3_6 = new com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$1$submitSave$1(v14_1, ((com.yunke.helper.compose.components.ThrottleState) v1_9), p24);
            boolean v1_12 = com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.MaterialTextMessageSheet$lambda$1(v13_3);
            v12_0.startReplaceableGroup(1157296644);
            com.yunke.helper.compose.theme.AppDimensions v4_3 = v12_0.changed(v13_3);
            androidx.compose.ui.Modifier v5_2 = v12_0.rememberedValue();
            if ((v4_3 != null) || (v5_2 == v10_3.getEmpty())) {
                v5_2 = new com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$1$1$1(v13_3);
                v12_0.updateRememberedValue(v5_2);
            }
            int v9_3;
            v12_0.endReplaceableGroup();
            com.yunke.helper.compose.theme.AppDimensions v4_5 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v11_3 = v12_0;
            com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.TextInputCard(v1_12, ((kotlin.jvm.functions.Function1) v5_2), androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v15, 0, v4_5.Gd(), 0, 0, 13, 0), v4_5.U9(), 0, 2, 0), v11_3, 384, 0);
            v12_0 = v11_3;
            if (v14_1.length() <= 0) {
                v9_3 = 0;
            } else {
                v9_3 = 1;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetGradientButton("保 存", v9_3, v3_6, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v15, 0, v4_5.Ad(), 0, 0, 13, 0), v12_0, 3078, 0);
            v12_0.endReplaceableGroup();
            v12_0.endNode();
            v12_0.endReplaceableGroup();
            v12_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_15 = v12_0.endRestartGroup();
        if (v1_15) {
            v1_15.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheet$2(p24, p25, p27));
            return;
        } else {
            return;
        }
    }

    private static final String MaterialTextMessageSheet$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void MaterialTextMessageSheet$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void MaterialTextMessageSheetPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(878330951);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(878330951, p4, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetPreview (MaterialTextMessageSheet.kt:147)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.MaterialTextMessageSheet(com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheetPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheetPreview$2.a, v3_1, 54);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$MaterialTextMessageSheetPreview$3(p4));
            return;
        } else {
            return;
        }
    }

    private static final void TextInputCard(String p38, kotlin.jvm.functions.Function1 p39, androidx.compose.ui.Modifier p40, androidx.compose.runtime.Composer p41, int p42, int p43)
    {
        int v4_0;
        androidx.compose.runtime.ScopeUpdateScope v3_3 = p41.startRestartGroup(1950710729);
        if ((p43 & 1) == 0) {
            if ((p42 & 14) != 0) {
                v4_0 = p42;
            } else {
                int v4_4;
                if (!v3_3.changed(p38)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_0 = (v4_4 | p42);
            }
        } else {
            v4_0 = (p42 | 6);
        }
        if ((p43 & 2) == 0) {
            if ((p42 & 112) == 0) {
                int v6_3;
                if (!v3_3.changedInstance(p39)) {
                    v6_3 = 16;
                } else {
                    v6_3 = 32;
                }
                v4_0 |= v6_3;
            }
        } else {
            v4_0 |= 48;
        }
        int v7_3;
        int v6_4 = (p43 & 4);
        if (v6_4 == 0) {
            if ((p42 & 896) != 0) {
                v7_3 = p40;
            } else {
                int v8_5;
                v7_3 = p40;
                if (!v3_3.changed(p40)) {
                    v8_5 = 128;
                } else {
                    v8_5 = 256;
                }
                v4_0 |= v8_5;
            }
        } else {
            v4_0 |= 384;
        }
        if (((v4_0 & 731) == 146) && (v3_3.getSkipping())) {
            v3_3.skipToGroupEnd();
            androidx.compose.ui.Modifier v16_0 = v3_3;
            androidx.compose.runtime.ScopeUpdateScope v3_1 = v7_3;
        } else {
            int v6_5;
            if (v6_4 == 0) {
                v6_5 = v7_3;
            } else {
                v6_5 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1950710729, v4_0, -1, "com.yunke.helper.ui.newMain.material.components.TextInputCard (MaterialTextMessageSheet.kt:88)");
            }
            androidx.compose.ui.Modifier v2_11 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v37 = com.yunke.helper.compose.theme.AppColors.a;
            int v7_0 = androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v3_3.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v37.N1(), v2_11.Fd(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0);
            v16_0 = v3_3;
            androidx.compose.runtime.ScopeUpdateScope v20_0 = v6_5;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p38, p39, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), 0, 0, v7_0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.graphics.SolidColor(v37.I0(), 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v3_3, -1538221869, 1, new com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$TextInputCard$1(v6_5, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v2_11.Ed()), boolean v0_0, v7_0)), v16_0, (((v4_0 & 14) | 384) | (v4_0 & 112)), 221184, 16344);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_1 = v20_0;
        }
        int v6_1 = v16_0.endRestartGroup();
        if (v6_1 != 0) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt$TextInputCard$2(p38, p39, v3_1, p42, p43));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialTextMessageSheet$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.MaterialTextMessageSheet$lambda$2(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialTextMessageSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.MaterialTextMessageSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$TextInputCard(String p0, kotlin.jvm.functions.Function1 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialTextMessageSheetKt.TextInputCard(p0, p1, p2, p3, p4, p5);
        return;
    }
}
