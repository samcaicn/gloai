package com.yunke.helper.compose.components;
public final class FunctionSmallEditKt {

    public static final void FunctionSmallEdit(String p22, String p23, String p24, kotlin.jvm.functions.Function1 p25, androidx.compose.ui.Modifier p26, androidx.compose.runtime.Composer p27, int p28, int p29)
    {
        androidx.compose.runtime.ScopeUpdateScope v2_1;
        androidx.compose.ui.Modifier v5_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "value");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "onValueChange");
        androidx.compose.runtime.Composer v10_0 = p27.startRestartGroup(278044056);
        String v1_0 = (p29 & 1);
        if (v1_0 == null) {
            if ((p28 & 14) != 0) {
                v2_1 = p22;
                v5_0 = p28;
            } else {
                androidx.compose.ui.Modifier v5_6;
                v2_1 = p22;
                if (!v10_0.changed(p22)) {
                    v5_6 = 2;
                } else {
                    v5_6 = 4;
                }
                v5_0 = (v5_6 | p28);
            }
        } else {
            v5_0 = (p28 | 6);
            v2_1 = p22;
        }
        androidx.compose.ui.Modifier v8_10;
        kotlin.jvm.functions.Function1 v7_5 = (p29 & 2);
        if (v7_5 == null) {
            if ((p28 & 112) != 0) {
                v8_10 = p23;
            } else {
                kotlin.jvm.functions.Function1 v9_9;
                v8_10 = p23;
                if (!v10_0.changed(p23)) {
                    v9_9 = 16;
                } else {
                    v9_9 = 32;
                }
                v5_0 |= v9_9;
            }
        } else {
            v5_0 |= 48;
        }
        if ((p29 & 4) == 0) {
            if ((p28 & 896) == 0) {
                kotlin.jvm.functions.Function1 v9_13;
                if (!v10_0.changed(p24)) {
                    v9_13 = 128;
                } else {
                    v9_13 = 256;
                }
                v5_0 |= v9_13;
            }
        } else {
            v5_0 |= 384;
        }
        if ((p29 & 8) == 0) {
            if ((p28 & 7168) == 0) {
                kotlin.jvm.functions.Function1 v9_17;
                if (!v10_0.changedInstance(p25)) {
                    v9_17 = 1024;
                } else {
                    v9_17 = 2048;
                }
                v5_0 |= v9_17;
            }
        } else {
            v5_0 |= 3072;
        }
        if (((v5_0 & 5851) == 1170) && (v10_0.getSkipping())) {
            v10_0.skipToGroupEnd();
            androidx.compose.ui.Modifier v5_14 = p26;
            String v1_7 = v2_1;
            androidx.compose.runtime.ScopeUpdateScope v2_3 = v8_10;
            androidx.compose.runtime.Composer v11_5 = v10_0;
        } else {
            String v1_8;
            if (v1_0 == null) {
                v1_8 = v2_1;
            } else {
                v1_8 = "关键词";
            }
            if (v7_5 == null) {
                v2_3 = v8_10;
            } else {
                v2_3 = "收藏标题关键词，不填写默认群发第一条";
            }
            androidx.compose.ui.Modifier v14;
            if ((p29 & 16) == 0) {
                v14 = p26;
            } else {
                v14 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(278044056, v5_0, -1, "com.yunke.helper.compose.components.FunctionSmallEdit (FunctionSmallEdit.kt:30)");
            }
            androidx.compose.ui.Modifier v15_2 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function1 v7_11 = com.yunke.helper.compose.theme.ViewStyles.a;
            boolean v0_28 = com.yunke.helper.compose.theme.ModifierExtensions.a.a(v15_2, v7_11.a());
            v10_0.startReplaceableGroup(-483455358);
            long v16_0 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v8_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v16_0.getStart(), v10_0, 0);
            v10_0.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v9_4 = ((androidx.compose.ui.unit.Density) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v17_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v11_1 = v17_0.getConstructor();
            boolean v0_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_28);
            if (v10_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_0.startReusableNode();
            if (!v10_0.getInserting()) {
                v10_0.useNode();
            } else {
                v10_0.createNode(v11_1);
            }
            v10_0.disableReusing();
            androidx.compose.runtime.Composer v11_2 = androidx.compose.runtime.Updater.constructor-impl(v10_0);
            String v27_1 = v1_8;
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_1, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_4, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v12_2, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v13_2, v17_0.getSetViewConfiguration());
            v10_0.enableReusing();
            v0_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_0)), v10_0, Integer.valueOf(0));
            v10_0.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v11_3 = v10_0;
            androidx.compose.ui.Modifier v8_3 = v27_1;
            com.yunke.helper.compose.components.Texts.a.a(v8_3, v7_11.b(), 0, v11_3, ((v5_0 & 14) | 3120), 4);
            v1_7 = v8_3;
            boolean v0_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v8_7 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.heightIn-VpY3zN4(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.wrapContentHeight(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_2, 0, 1, 0), v16_0.getTop(), 1), 0, v0_6.Se(), 0, 0, 13, 0), v0_6.yf(), androidx.compose.ui.unit.Dp.constructor-impl(((float) 120))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_6.rf())), com.yunke.helper.compose.theme.AppColors.a.Q3(), 0, 2, 0);
            v11_3.startReplaceableGroup(1618982084);
            boolean v0_13 = ((v11_3.changed(v2_3) | v11_3.changed(p24)) | v11_3.changed(p25));
            androidx.compose.ui.Modifier v5_9 = v11_3.rememberedValue();
            if ((v0_13) || (v5_9 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_9 = new com.yunke.helper.compose.components.FunctionSmallEditKt$FunctionSmallEdit$1$1$1(v2_3, p24, p25);
                v11_3.updateRememberedValue(v5_9);
            }
            v11_3.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v7_4 = ((kotlin.jvm.functions.Function1) v5_9);
            v11_3.startReplaceableGroup(511388516);
            boolean v0_18 = (v11_3.changed(p24) | v11_3.changed(v2_3));
            androidx.compose.ui.Modifier v5_12 = v11_3.rememberedValue();
            if ((v0_18) || (v5_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_12 = new com.yunke.helper.compose.components.FunctionSmallEditKt$a(p24, v2_3);
                v11_3.updateRememberedValue(v5_12);
            }
            v11_3.endReplaceableGroup();
            androidx.compose.runtime.Composer v10_2 = v11_3;
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(v7_4, v8_7, ((kotlin.jvm.functions.Function1) v5_12), v10_2, 0, 0);
            v11_5 = v10_2;
            v11_5.endReplaceableGroup();
            v11_5.endNode();
            v11_5.endReplaceableGroup();
            v11_5.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_14 = v14;
        }
        androidx.compose.ui.Modifier v8_8 = v11_5.endRestartGroup();
        if (v8_8 != null) {
            v8_8.updateScope(new com.yunke.helper.compose.components.FunctionSmallEditKt$b(v1_7, v2_3, p24, p25, v5_14, p28, p29));
            return;
        } else {
            return;
        }
    }

    private static final void FunctionSmallEditPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.Composer v6 = p9.startRestartGroup(-1342143659);
        if ((p10 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1342143659, p10, -1, "com.yunke.helper.compose.components.FunctionSmallEditPreview (FunctionSmallEdit.kt:115)");
            }
            v6.startReplaceableGroup(-492369756);
            boolean v9_3 = v6.rememberedValue();
            Object v0_1 = androidx.compose.runtime.Composer.Companion;
            if (v9_3 == v0_1.getEmpty()) {
                v9_3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
                v6.updateRememberedValue(v9_3);
            }
            v6.endReplaceableGroup();
            boolean v9_5 = ((androidx.compose.runtime.MutableState) v9_3);
            String v3 = com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEditPreview$lambda$4(v9_5);
            v6.startReplaceableGroup(1157296644);
            int v1_4 = v6.changed(v9_5);
            int v2_1 = v6.rememberedValue();
            if ((v1_4 != 0) || (v2_1 == v0_1.getEmpty())) {
                v2_1 = new com.yunke.helper.compose.components.FunctionSmallEditKt$c(v9_5);
                v6.updateRememberedValue(v2_1);
            }
            v6.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEdit(0, 0, v3, ((kotlin.jvm.functions.Function1) v2_1), 0, v6, 0, 19);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v9_8 = v6.endRestartGroup();
        if (v9_8) {
            v9_8.updateScope(new com.yunke.helper.compose.components.FunctionSmallEditKt$d(p10));
            return;
        } else {
            return;
        }
    }

    private static final String FunctionSmallEditPreview$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void FunctionSmallEditPreview$lambda$5(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    public static final synthetic void access$FunctionSmallEditPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEditPreview(p0, p1);
        return;
    }

    public static final synthetic void access$FunctionSmallEditPreview$lambda$5(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.compose.components.FunctionSmallEditKt.FunctionSmallEditPreview$lambda$5(p0, p1);
        return;
    }
}
