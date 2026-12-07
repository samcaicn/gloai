package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupCreateSheetKt {

    private static final void CreateNameField(String p38, kotlin.jvm.functions.Function1 p39, kotlin.jvm.functions.Function0 p40, androidx.compose.ui.Modifier p41, androidx.compose.runtime.Composer p42, int p43, int p44)
    {
        androidx.compose.ui.text.TextStyle v5_0;
        androidx.compose.runtime.ScopeUpdateScope v4_3 = p42.startRestartGroup(9892612);
        if ((p44 & 1) == 0) {
            if ((p43 & 14) != 0) {
                v5_0 = p43;
            } else {
                androidx.compose.ui.text.TextStyle v5_2;
                if (!v4_3.changed(p38)) {
                    v5_2 = 2;
                } else {
                    v5_2 = 4;
                }
                v5_0 = (v5_2 | p43);
            }
        } else {
            v5_0 = (p43 | 6);
        }
        if ((p44 & 2) == 0) {
            if ((p43 & 112) == 0) {
                androidx.compose.foundation.text.KeyboardActions v7_3;
                if (!v4_3.changedInstance(p39)) {
                    v7_3 = 16;
                } else {
                    v7_3 = 32;
                }
                v5_0 |= v7_3;
            }
        } else {
            v5_0 |= 48;
        }
        if ((p44 & 4) == 0) {
            if ((p43 & 896) == 0) {
                androidx.compose.foundation.text.KeyboardActions v7_7;
                if (!v4_3.changedInstance(p40)) {
                    v7_7 = 128;
                } else {
                    v7_7 = 256;
                }
                v5_0 |= v7_7;
            }
        } else {
            v5_0 |= 384;
        }
        int v8_3;
        androidx.compose.foundation.text.KeyboardActions v7_8 = (p44 & 8);
        if (v7_8 == null) {
            if ((p43 & 7168) != 0) {
                v8_3 = p41;
            } else {
                int v9_12;
                v8_3 = p41;
                if (!v4_3.changed(p41)) {
                    v9_12 = 1024;
                } else {
                    v9_12 = 2048;
                }
                v5_0 |= v9_12;
            }
        } else {
            v5_0 |= 3072;
        }
        if (((v5_0 & 5851) == 1170) && (v4_3.getSkipping())) {
            v4_3.skipToGroupEnd();
            androidx.compose.ui.Modifier v16_3 = v4_3;
            androidx.compose.runtime.ScopeUpdateScope v4_1 = v8_3;
        } else {
            androidx.compose.foundation.text.KeyboardActions v7_9;
            if (v7_8 == null) {
                v7_9 = v8_3;
            } else {
                v7_9 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(9892612, v5_0, -1, "com.yunke.helper.ui.newMain.material.components.CreateNameField (MaterialGroupCreateSheet.kt:81)");
            }
            int v3_8 = com.yunke.helper.compose.theme.AppColors.a;
            int v8_0 = androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(((androidx.compose.ui.text.TextStyle) v4_3.consume(androidx.compose.material3.TextKt.getLocalTextStyle())), v3_8.N1(), com.yunke.helper.compose.theme.AppDimensions.a.ea(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0);
            androidx.compose.ui.graphics.SolidColor v14_1 = new androidx.compose.ui.graphics.SolidColor(v3_8.I0(), 0);
            androidx.compose.runtime.internal.ComposableLambda v15_1 = new androidx.compose.foundation.text.KeyboardOptions(0, 0, 0, androidx.compose.ui.text.input.ImeAction.Companion.getDone-eUduSuo(), 7, 0);
            v4_3.startReplaceableGroup(1157296644);
            int v9_3 = v4_3.changed(p40);
            int v10_0 = v4_3.rememberedValue();
            if ((v9_3 != 0) || (v10_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_0 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$CreateNameField$1$1(p40);
                v4_3.updateRememberedValue(v10_0);
            }
            v4_3.endReplaceableGroup();
            v16_3 = v4_3;
            androidx.compose.runtime.ScopeUpdateScope v20_2 = v7_9;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p38, p39, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_9, 0, 1, 0), 0, 0, v8_0, v15_1, new androidx.compose.foundation.text.KeyboardActions(((kotlin.jvm.functions.Function1) v10_0), 0, 0, 0, 0, 0, 62, 0), 1, 0, 0, 0, 0, 0, v14_1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4_3, -1594044146, 1, new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$CreateNameField$2(p38, v8_0)), v16_3, ((102236160 | (v5_0 & 14)) | (v5_0 & 112)), 221184, 15896);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_1 = v20_2;
        }
        androidx.compose.foundation.text.KeyboardActions v7_1 = v16_3.endRestartGroup();
        if (v7_1 != null) {
            v7_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$CreateNameField$3(p38, p39, p40, v4_1, p43, p44));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialGroupCreateSheet(kotlin.jvm.functions.Function1 p25, kotlin.jvm.functions.Function0 p26, androidx.compose.runtime.Composer p27, int p28)
    {
        com.yunke.helper.compose.theme.AppDimensions v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onCreate");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "onClose");
        androidx.compose.runtime.Composer v12 = p27.startRestartGroup(-642607548);
        if ((p28 & 14) != 0) {
            v3_1 = p28;
        } else {
            com.yunke.helper.compose.theme.AppDimensions v3_7;
            if (!v12.changedInstance(p25)) {
                v3_7 = 2;
            } else {
                v3_7 = 4;
            }
            v3_1 = (v3_7 | p28);
        }
        if ((p28 & 112) == 0) {
            androidx.compose.ui.Modifier v4_7;
            if (!v12.changedInstance(p26)) {
                v4_7 = 16;
            } else {
                v4_7 = 32;
            }
            v3_1 |= v4_7;
        }
        if (((v3_1 & 91) == 18) && (v12.getSkipping())) {
            v12.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-642607548, v3_1, -1, "com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheet (MaterialGroupCreateSheet.kt:41)");
            }
            v12.startReplaceableGroup(-492369756);
            boolean v1_16 = v12.rememberedValue();
            com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$1$submitCreate$1 v10_2 = androidx.compose.runtime.Composer.Companion;
            if (v1_16 == v10_2.getEmpty()) {
                v1_16 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
                v12.updateRememberedValue(v1_16);
            }
            v12.endReplaceableGroup();
            int v13_3 = ((androidx.compose.runtime.MutableState) v1_16);
            String v15 = kotlin.text.StringsKt.trim(com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.MaterialGroupCreateSheet$lambda$1(v13_3)).toString();
            int v14_5 = androidx.compose.ui.Modifier.Companion;
            float v5_9 = androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.imePadding(com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.groupSheetContainer(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_5, 0, 1, 0), v12, 6));
            v12.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier$Companion v16_1 = v14_5;
            boolean v1_26 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v12, 0);
            v12.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v4_18 = ((androidx.compose.ui.unit.Density) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v19_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            String v8_0 = v19_0.getConstructor();
            float v5_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_9);
            if (v12.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12.startReusableNode();
            if (!v12.getInserting()) {
                v12.useNode();
            } else {
                v12.createNode(v8_0);
            }
            v12.disableReusing();
            String v8_2 = androidx.compose.runtime.Updater.constructor-impl(v12);
            androidx.compose.runtime.Updater.set-impl(v8_2, v1_26, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v4_18, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_5, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v14_2, v19_0.getSetViewConfiguration());
            v12.enableReusing();
            v5_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12)), v12, Integer.valueOf(0));
            v12.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetHeader("新建分组", p26, 0, v12, ((v3_1 & 112) | 6), 4);
            v12.startReplaceableGroup(-492369756);
            boolean v1_8 = v12.rememberedValue();
            if (v1_8 == v10_2.getEmpty()) {
                v1_8 = new com.yunke.helper.compose.components.ThrottleState();
                v12.updateRememberedValue(v1_8);
            }
            v12.endReplaceableGroup();
            com.yunke.helper.compose.theme.AppDimensions v3_5 = v10_2;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$1$submitCreate$1 v10_1 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$1$submitCreate$1(v15, ((com.yunke.helper.compose.components.ThrottleState) v1_8), p25);
            boolean v1_11 = com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.MaterialGroupCreateSheet$lambda$1(v13_3);
            v12.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v4_3 = v12.changed(v13_3);
            float v5_2 = v12.rememberedValue();
            if ((v4_3 != null) || (v5_2 == v3_5.getEmpty())) {
                v5_2 = new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$1$1$1(v13_3);
                v12.updateRememberedValue(v5_2);
            }
            int v9_2;
            v12.endReplaceableGroup();
            com.yunke.helper.compose.theme.AppDimensions v3_8 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.CreateNameField(v1_11, ((kotlin.jvm.functions.Function1) v5_2), v10_1, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_1, 0, v3_8.sa(), 0, 0, 13, 0), v3_8.U9(), 0, 2, 0), v12, 3072, 0);
            if (v15.length() <= 0) {
                v9_2 = 0;
            } else {
                v9_2 = 1;
            }
            com.yunke.helper.ui.newMain.material.components.MaterialGroupSheetPartsKt.GroupSheetGradientButton("创 建", v9_2, v10_1, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_1, 0, v3_8.ra(), 0, 0, 13, 0), v12, 3078, 0);
            v12.endReplaceableGroup();
            v12.endNode();
            v12.endReplaceableGroup();
            v12.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_14 = v12.endRestartGroup();
        if (v1_14) {
            v1_14.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheet$2(p25, p26, p28));
            return;
        } else {
            return;
        }
    }

    private static final String MaterialGroupCreateSheet$lambda$1(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void MaterialGroupCreateSheet$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void MaterialGroupCreateSheetPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-631905241);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-631905241, p4, -1, "com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetPreview (MaterialGroupCreateSheet.kt:131)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.MaterialGroupCreateSheet(com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheetPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheetPreview$2.a, v3_1, 54);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt$MaterialGroupCreateSheetPreview$3(p4));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CreateNameField(String p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.ui.Modifier p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.CreateNameField(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$MaterialGroupCreateSheet$lambda$2(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.MaterialGroupCreateSheet$lambda$2(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialGroupCreateSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.MaterialGroupCreateSheetPreview(p0, p1);
        return;
    }
}
