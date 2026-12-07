package com.yunke.helper.compose.components;
public final class FunctionLabelKt {

    public static final void FunctionLabel(int p43, kotlin.jvm.functions.Function1 p44, String p45, kotlin.jvm.functions.Function0 p46, boolean p47, androidx.compose.ui.Modifier p48, androidx.compose.runtime.Composer p49, int p50, int p51)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_0;
        kotlin.jvm.functions.Function0 v4_0;
        androidx.compose.runtime.Composer v13_0 = p49.startRestartGroup(-2039759459);
        kotlin.jvm.functions.Function1 v1_1 = (p51 & 1);
        if (v1_1 == null) {
            if ((p50 & 14) != 0) {
                v3_0 = p43;
                v4_0 = p50;
            } else {
                kotlin.jvm.functions.Function0 v4_3;
                v3_0 = p43;
                if (!v13_0.changed(p43)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_0 = (v4_3 | p50);
            }
        } else {
            v4_0 = (p50 | 6);
            v3_0 = p43;
        }
        androidx.compose.ui.Modifier v6_2;
        boolean v5_0 = (p51 & 2);
        if (!v5_0) {
            if ((p50 & 112) != 0) {
                v6_2 = p44;
            } else {
                androidx.compose.ui.graphics.painter.Painter v8_25;
                v6_2 = p44;
                if (!v13_0.changedInstance(p44)) {
                    v8_25 = 16;
                } else {
                    v8_25 = 32;
                }
                v4_0 |= v8_25;
            }
        } else {
            v4_0 |= 48;
        }
        int v9_10;
        androidx.compose.ui.graphics.painter.Painter v8_28 = (p51 & 4);
        if (v8_28 == null) {
            if ((p50 & 896) != 0) {
                v9_10 = p45;
            } else {
                int v10_14;
                v9_10 = p45;
                if (!v13_0.changed(p45)) {
                    v10_14 = 128;
                } else {
                    v10_14 = 256;
                }
                v4_0 |= v10_14;
            }
        } else {
            v4_0 |= 384;
        }
        int v11_22;
        int v10_17 = (p51 & 8);
        if (v10_17 == 0) {
            if ((p50 & 7168) != 0) {
                v11_22 = p46;
            } else {
                int v12_18;
                v11_22 = p46;
                if (!v13_0.changedInstance(p46)) {
                    v12_18 = 1024;
                } else {
                    v12_18 = 2048;
                }
                v4_0 |= v12_18;
            }
        } else {
            v4_0 |= 3072;
        }
        int v14_30;
        int v12_21 = (p51 & 16);
        if (v12_21 == 0) {
            if ((57344 & p50) != 0) {
                v14_30 = p47;
            } else {
                androidx.compose.runtime.Composer v15_19;
                v14_30 = p47;
                if (!v13_0.changed(p47)) {
                    v15_19 = 8192;
                } else {
                    v15_19 = 16384;
                }
                v4_0 |= v15_19;
            }
        } else {
            v4_0 |= 24576;
        }
        if (((46811 & v4_0) == 9362) && (v13_0.getSkipping())) {
            v13_0.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v1_2 = v3_0;
            androidx.compose.ui.Modifier v2_38 = v6_2;
            androidx.compose.runtime.ScopeUpdateScope v3_3 = v9_10;
            kotlin.jvm.functions.Function0 v4_19 = v11_22;
            boolean v5_1 = v14_30;
            androidx.compose.ui.Modifier v6_3 = p48;
        } else {
            if (v1_1 != null) {
                v3_0 = 0;
            }
            kotlin.jvm.functions.Function1 v1_3;
            if (!v5_0) {
                v1_3 = v6_2;
            } else {
                v1_3 = com.yunke.helper.compose.components.FunctionLabelKt$a.a;
            }
            boolean v5_2;
            if (v8_28 == null) {
                v5_2 = v9_10;
            } else {
                v5_2 = "";
            }
            androidx.compose.ui.Modifier v6_0;
            if (v10_17 == 0) {
                v6_0 = v11_22;
            } else {
                v6_0 = com.yunke.helper.compose.components.FunctionLabelKt$b.a;
            }
            boolean v33;
            if (v12_21 == 0) {
                v33 = v14_30;
            } else {
                v33 = 0;
            }
            androidx.compose.ui.Modifier v34;
            if ((p51 & 32) == 0) {
                v34 = p48;
            } else {
                v34 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2039759459, v4_0, -1, "com.yunke.helper.compose.components.FunctionLabel (FunctionLabel.kt:26)");
            }
            int v0_2;
            if (!v33) {
                v0_2 = new kotlin.Pair[3];
                v0_2[0] = kotlin.TuplesKt.to("所有好友", "通讯录好友");
                v0_2[1] = kotlin.TuplesKt.to("部分好友", "选择选中标签");
                v0_2[2] = kotlin.TuplesKt.to("屏蔽部分好友", "选择选中标签");
            } else {
                v0_2 = new kotlin.Pair[3];
                v0_2[0] = kotlin.TuplesKt.to("所有群组", "选择所有群组");
                v0_2[1] = kotlin.TuplesKt.to("部分群组", "选择选中群组");
                v0_2[2] = kotlin.TuplesKt.to("屏蔽部分群组", "屏蔽选中群组");
            }
            int v9_6 = androidx.compose.ui.Modifier.Companion;
            int v10_0 = com.yunke.helper.compose.theme.ViewStyles.a;
            androidx.compose.ui.graphics.painter.Painter v8_17 = com.yunke.helper.compose.theme.ModifierExtensions.a.a(v9_6, v10_0.a());
            v13_0.startReplaceableGroup(-483455358);
            int v17_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v18 = androidx.compose.ui.Alignment.Companion;
            int v11_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_0.getTop(), v18.getStart(), v13_0, 0);
            v13_0.startReplaceableGroup(-1323940314);
            int v14_2 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v15_2 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v2_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v19_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_2 = v19_0.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v8_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_17);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v12_2);
            }
            v13_0.disableReusing();
            int v12_3 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v12_3, v11_3, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v14_2, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v15_2, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v2_2, v19_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v8_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.Texts.a.a("发送给谁", v10_0.b(), 0, v13_0, 3126, 4);
            com.yunke.helper.compose.theme.AppDimensions v22 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v10_4 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_6, 0, 1, 0), 0, v22.af(), 0, 0, 13, 0);
            int v11_6 = v17_0.getSpaceBetween();
            v13_0.startReplaceableGroup(693286680);
            int v11_7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v11_6, v18.getTop(), v13_0, 6);
            v13_0.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v8_24 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_9 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_8 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v15_5 = v19_0.getConstructor();
            int v10_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_4);
            if (v13_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_0.startReusableNode();
            if (!v13_0.getInserting()) {
                v13_0.useNode();
            } else {
                v13_0.createNode(v15_5);
            }
            androidx.compose.ui.graphics.painter.Painter v8_27;
            v13_0.disableReusing();
            androidx.compose.runtime.Composer v15_6 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
            androidx.compose.runtime.Updater.set-impl(v15_6, v11_7, v19_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_6, v8_24, v19_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_6, v12_9, v19_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_6, v14_8, v19_0.getSetViewConfiguration());
            v13_0.enableReusing();
            v10_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
            v13_0.startReplaceableGroup(2058660585);
            if (v3_0 != null) {
                v8_27 = 0;
            } else {
                v8_27 = 1;
            }
            int v10_8 = ((String) v0_2[0].getFirst());
            int v11_10 = ((String) v0_2[0].getSecond());
            androidx.compose.foundation.layout.RowScopeInstance v43_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            kotlin.jvm.functions.Function0 v44_3 = v9_6;
            int v12_11 = androidx.compose.foundation.layout.RowScope.weight$default(v43_3, v44_3, 1065353216, 0, 2, 0);
            int v26_1 = v43_3;
            kotlin.jvm.functions.Function0 v4_18 = v44_3;
            v13_0.startReplaceableGroup(1157296644);
            int v14_10 = v13_0.changed(v1_3);
            androidx.compose.runtime.Composer v15_8 = v13_0.rememberedValue();
            if ((v14_10 != 0) || (v15_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v15_8 = new com.yunke.helper.compose.components.FunctionLabelKt$c(v1_3);
                v13_0.updateRememberedValue(v15_8);
            }
            androidx.compose.ui.graphics.painter.Painter v8_31;
            v13_0.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionLabelKt.LabelItem(v8_27, v10_8, v11_10, ((kotlin.jvm.functions.Function0) v15_8), v12_11, v13_0, 0, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_18, v22.Se()), v13_0, 6);
            if (v3_0 != 1) {
                v8_31 = 0;
            } else {
                v8_31 = 1;
            }
            int v9_13 = ((String) v0_2[1].getFirst());
            int v10_12 = ((String) v0_2[1].getSecond());
            int v12_13 = androidx.compose.foundation.layout.RowScope.weight$default(v26_1, v4_18, 1065353216, 0, 2, 0);
            v13_0.startReplaceableGroup(1157296644);
            int v14_15 = v13_0.changed(v1_3);
            androidx.compose.runtime.Composer v15_13 = v13_0.rememberedValue();
            if ((v14_15 != 0) || (v15_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v15_13 = new com.yunke.helper.compose.components.FunctionLabelKt$d(v1_3);
                v13_0.updateRememberedValue(v15_13);
            }
            androidx.compose.ui.graphics.painter.Painter v8_34;
            v13_0.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionLabelKt.LabelItem(v8_31, v9_13, v10_12, ((kotlin.jvm.functions.Function0) v15_13), v12_13, v13_0, 0, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_18, v22.Se()), v13_0, 6);
            if (v3_0 != 2) {
                v8_34 = 0;
            } else {
                v8_34 = 1;
            }
            int v9_16 = ((String) v0_2[2].getFirst());
            int v10_16 = ((String) v0_2[2].getSecond());
            int v12_15 = androidx.compose.foundation.layout.RowScope.weight$default(v26_1, v4_18, 1065353216, 0, 2, 0);
            v13_0.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v2_9 = v13_0.changed(v1_3);
            int v11_17 = v13_0.rememberedValue();
            if ((v2_9 != null) || (v11_17 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v11_17 = new com.yunke.helper.compose.components.FunctionLabelKt$e(v1_3);
                v13_0.updateRememberedValue(v11_17);
            }
            v13_0.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionLabelKt.LabelItem(v8_34, v9_16, v10_16, ((kotlin.jvm.functions.Function0) v11_17), v12_15, v13_0, 0, 0);
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.startReplaceableGroup(-305720838);
            if (v3_0 != null) {
                androidx.compose.ui.graphics.painter.Painter v8_38 = com.yunke.helper.compose.theme.AppColors.a;
                androidx.compose.ui.Modifier v36_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_18, 0, 1, 0), 0, v22.Se(), 0, 0, 13, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v22.rf())), v8_38.Q3(), 0, 2, 0);
                v13_0.startReplaceableGroup(1157296644);
                int v0_7 = v13_0.changed(v6_0);
                androidx.compose.ui.Modifier v2_16 = v13_0.rememberedValue();
                if ((v0_7 != 0) || (v2_16 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v2_16 = new com.yunke.helper.compose.components.FunctionLabelKt$f(v6_0);
                    v13_0.updateRememberedValue(v2_16);
                }
                v13_0.endReplaceableGroup();
                int v0_11 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v36_1, 0, 0, 0, ((kotlin.jvm.functions.Function0) v2_16), 7, 0), v22.Xe(), v22.Se());
                v13_0.startReplaceableGroup(733328855);
                androidx.compose.ui.Modifier v2_21 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v18.getTopStart(), 0, v13_0, 0);
                v13_0.startReplaceableGroup(-1323940314);
                int v9_22 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v10_21 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v11_25 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v12_19 = v19_0.getConstructor();
                int v0_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_11);
                if (v13_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_0.startReusableNode();
                if (!v13_0.getInserting()) {
                    v13_0.useNode();
                } else {
                    v13_0.createNode(v12_19);
                }
                v13_0.disableReusing();
                int v12_20 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
                androidx.compose.runtime.Updater.set-impl(v12_20, v2_21, v19_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v12_20, v9_22, v19_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v12_20, v10_21, v19_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v12_20, v11_25, v19_0.getSetViewConfiguration());
                v13_0.enableReusing();
                v0_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
                v13_0.startReplaceableGroup(2058660585);
                int v0_15 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_18, 0, 1, 0);
                androidx.compose.ui.Modifier v2_28 = v17_0.getSpaceBetween();
                int v9_24 = v18.getCenterVertically();
                v13_0.startReplaceableGroup(693286680);
                androidx.compose.ui.Modifier v2_29 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v2_28, v9_24, v13_0, 54);
                v13_0.startReplaceableGroup(-1323940314);
                int v9_27 = ((androidx.compose.ui.unit.Density) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v10_27 = ((androidx.compose.ui.unit.LayoutDirection) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v11_28 = ((androidx.compose.ui.platform.ViewConfiguration) v13_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v12_22 = v19_0.getConstructor();
                int v0_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_15);
                if (v13_0.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_0.startReusableNode();
                if (!v13_0.getInserting()) {
                    v13_0.useNode();
                } else {
                    v13_0.createNode(v12_22);
                }
                int v0_19;
                v13_0.disableReusing();
                int v12_23 = androidx.compose.runtime.Updater.constructor-impl(v13_0);
                androidx.compose.runtime.Updater.set-impl(v12_23, v2_29, v19_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v12_23, v9_27, v19_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v12_23, v10_27, v19_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v12_23, v11_28, v19_0.getSetViewConfiguration());
                v13_0.enableReusing();
                v0_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_0)), v13_0, Integer.valueOf(0));
                v13_0.startReplaceableGroup(2058660585);
                if (v5_2.length() != 0) {
                    v0_19 = v5_2;
                } else {
                    if (!v33) {
                        v0_19 = "点击设置好友标签";
                    } else {
                        v0_19 = "点击设置群标签";
                    }
                }
                androidx.compose.runtime.Composer v29 = v13_0;
                androidx.compose.material3.TextKt.Text--4IGK_g(v0_19, androidx.compose.foundation.layout.RowScope.weight$default(v26_1, v4_18, 1065353216, 0, 2, 0), v8_38.I0(), v22.yg(), 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v29, 3456, 3120, 120816);
                androidx.compose.runtime.Composer v15_22 = v29;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131232208, v29, 0), 0, 0, 0, 0, 0, 0, v15_22, 56, 124);
                v13_0 = v15_22;
                v13_0.endReplaceableGroup();
                v13_0.endNode();
                v13_0.endReplaceableGroup();
                v13_0.endReplaceableGroup();
                v13_0.endReplaceableGroup();
                v13_0.endNode();
                v13_0.endReplaceableGroup();
                v13_0.endReplaceableGroup();
            }
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            v13_0.endNode();
            v13_0.endReplaceableGroup();
            v13_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_38 = v1_3;
            v1_2 = v3_0;
            v3_3 = v5_2;
            v4_19 = v6_0;
            v5_1 = v33;
            v6_3 = v34;
        }
        int v9_32 = v13_0.endRestartGroup();
        if (v9_32 != 0) {
            v9_32.updateScope(new com.yunke.helper.compose.components.FunctionLabelKt$g(v1_2, v2_38, v3_3, v4_19, v5_1, v6_3, p50, p51));
            return;
        } else {
            return;
        }
    }

    private static final void FunctionLabelPreview(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.Composer v7 = p13.startRestartGroup(-909527921);
        if ((p14 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-909527921, p14, -1, "com.yunke.helper.compose.components.FunctionLabelPreview (FunctionLabel.kt:186)");
            }
            v7.startReplaceableGroup(-492369756);
            Object v0_1 = v7.rememberedValue();
            androidx.compose.runtime.Composer$Companion v10 = androidx.compose.runtime.Composer.Companion;
            if (v0_1 == v10.getEmpty()) {
                v0_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v7.updateRememberedValue(v0_1);
            }
            v7.endReplaceableGroup();
            Object v0_7 = ((androidx.compose.runtime.MutableState) v0_1);
            v7.startReplaceableGroup(-492369756);
            boolean v13_5 = v7.rememberedValue();
            if (v13_5 == v10.getEmpty()) {
                v13_5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default("", 0, 2, 0);
                v7.updateRememberedValue(v13_5);
            }
            v7.endReplaceableGroup();
            boolean v13_7 = ((androidx.compose.runtime.MutableState) v13_5);
            v7.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier$Companion v11 = androidx.compose.ui.Modifier.Companion;
            int v1_15 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v7, 0);
            v7.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v2_16 = ((androidx.compose.ui.unit.Density) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v4_10 = ((androidx.compose.ui.unit.LayoutDirection) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_6 = ((androidx.compose.ui.platform.ViewConfiguration) v7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v8_2 = v6_2.getConstructor();
            int v9_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11);
            if (v7.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7.startReusableNode();
            if (!v7.getInserting()) {
                v7.useNode();
            } else {
                v7.createNode(v8_2);
            }
            v7.disableReusing();
            int v8_3 = androidx.compose.runtime.Updater.constructor-impl(v7);
            androidx.compose.runtime.Updater.set-impl(v8_3, v1_15, v6_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_3, v2_16, v6_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_3, v4_10, v6_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_3, v5_6, v6_2.getSetViewConfiguration());
            v7.enableReusing();
            v9_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7)), v7, Integer.valueOf(0));
            v7.startReplaceableGroup(2058660585);
            int v1_4 = com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview$lambda$13(v0_7);
            v7.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function1 v2_1 = v7.changed(v0_7);
            String v3_0 = v7.rememberedValue();
            if ((v2_1 != null) || (v3_0 == v10.getEmpty())) {
                v3_0 = new com.yunke.helper.compose.components.FunctionLabelKt$h(v0_7);
                v7.updateRememberedValue(v3_0);
            }
            v7.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v2_4 = ((kotlin.jvm.functions.Function1) v3_0);
            String v3_2 = com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview$lambda$16(v13_7);
            v7.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v4_0 = v7.changed(v13_7);
            int v5_0 = v7.rememberedValue();
            if ((v4_0 != null) || (v5_0 == v10.getEmpty())) {
                v5_0 = new com.yunke.helper.compose.components.FunctionLabelKt$i(v13_7);
                v7.updateRememberedValue(v5_0);
            }
            v7.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(v1_4, v2_4, v3_2, ((kotlin.jvm.functions.Function0) v5_0), 0, 0, v7, 24576, 32);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v11, com.yunke.helper.compose.theme.AppDimensions.a.df()), v7, 6);
            int v1_9 = com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview$lambda$13(v0_7);
            v7.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function1 v2_6 = v7.changed(v0_7);
            String v3_3 = v7.rememberedValue();
            if ((v2_6 != null) || (v3_3 == v10.getEmpty())) {
                v3_3 = new com.yunke.helper.compose.components.FunctionLabelKt$j(v0_7);
                v7.updateRememberedValue(v3_3);
            }
            v7.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v2_9 = ((kotlin.jvm.functions.Function1) v3_3);
            String v3_5 = com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview$lambda$16(v13_7);
            v7.startReplaceableGroup(1157296644);
            Object v0_2 = v7.changed(v13_7);
            kotlin.jvm.functions.Function0 v4_4 = v7.rememberedValue();
            if ((v0_2 != null) || (v4_4 == v10.getEmpty())) {
                v4_4 = new com.yunke.helper.compose.components.FunctionLabelKt$k(v13_7);
                v7.updateRememberedValue(v4_4);
            }
            v7.endReplaceableGroup();
            com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabel(v1_9, v2_9, v3_5, ((kotlin.jvm.functions.Function0) v4_4), 1, 0, v7, 24576, 32);
            v7.endReplaceableGroup();
            v7.endNode();
            v7.endReplaceableGroup();
            v7.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v13_4 = v7.endRestartGroup();
        if (v13_4) {
            v13_4.updateScope(new com.yunke.helper.compose.components.FunctionLabelKt$l(p14));
            return;
        } else {
            return;
        }
    }

    private static final int FunctionLabelPreview$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void FunctionLabelPreview$lambda$14(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    private static final String FunctionLabelPreview$lambda$16(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void FunctionLabelPreview$lambda$17(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void LabelItem(boolean p36, String p37, String p38, kotlin.jvm.functions.Function0 p39, androidx.compose.ui.Modifier p40, androidx.compose.runtime.Composer p41, int p42, int p43)
    {
        androidx.compose.ui.Alignment v2_0;
        androidx.compose.runtime.Composer v14_4 = p41.startRestartGroup(1080510815);
        if ((p43 & 1) == 0) {
            if ((p42 & 14) != 0) {
                v2_0 = p42;
            } else {
                androidx.compose.ui.Alignment v2_2;
                if (!v14_4.changed(p36)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p42);
            }
        } else {
            v2_0 = (p42 | 6);
        }
        androidx.compose.ui.graphics.painter.Painter v7_0;
        if ((p43 & 2) == 0) {
            v7_0 = p37;
            if ((p42 & 112) == 0) {
                int v3_3;
                if (!v14_4.changed(p37)) {
                    v3_3 = 16;
                } else {
                    v3_3 = 32;
                }
                v2_0 |= v3_3;
            }
        } else {
            v2_0 |= 48;
            v7_0 = p37;
        }
        int v3_6;
        if ((p43 & 4) == 0) {
            if ((p42 & 896) != 0) {
                v3_6 = p38;
            } else {
                androidx.compose.ui.Modifier v5_1;
                v3_6 = p38;
                if (!v14_4.changed(p38)) {
                    v5_1 = 128;
                } else {
                    v5_1 = 256;
                }
                v2_0 |= v5_1;
            }
        } else {
            v2_0 |= 384;
        }
        if ((p43 & 8) == 0) {
            if ((p42 & 7168) == 0) {
                androidx.compose.ui.Modifier v5_5;
                if (!v14_4.changedInstance(p39)) {
                    v5_5 = 1024;
                } else {
                    v5_5 = 2048;
                }
                v2_0 |= v5_5;
            }
        } else {
            v2_0 |= 3072;
        }
        int v8_23;
        androidx.compose.ui.Modifier v5_6 = (p43 & 16);
        if (v5_6 == null) {
            if ((57344 & p42) != 0) {
                v8_23 = p40;
            } else {
                androidx.compose.ui.Modifier v9_16;
                v8_23 = p40;
                if (!v14_4.changed(p40)) {
                    v9_16 = 8192;
                } else {
                    v9_16 = 16384;
                }
                v2_0 |= v9_16;
            }
        } else {
            v2_0 |= 24576;
        }
        if (((46811 & v2_0) == 9362) && (v14_4.getSkipping())) {
            v14_4.skipToGroupEnd();
            androidx.compose.ui.Modifier v5_7 = v8_23;
            androidx.compose.runtime.Composer v28_2 = v14_4;
        } else {
            if (v5_6 == null) {
                v5_7 = v8_23;
            } else {
                v5_7 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1080510815, v2_0, -1, "com.yunke.helper.compose.components.LabelItem (FunctionLabel.kt:133)");
            }
            int v8_0;
            boolean v0_12 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v15_11 = androidx.compose.ui.draw.ClipKt.clip(v5_7, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_12.rf()));
            int v8_28 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p36) {
                v8_0 = v8_28.G0();
            } else {
                v8_0 = v8_28.t1();
            }
            int v10_1;
            int v8_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(v15_11, v8_0, 0, 2, 0);
            androidx.compose.ui.Modifier v9_0 = v0_12.Qe();
            int v10_0 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p36) {
                v10_1 = v10_0.s1();
            } else {
                v10_1 = v10_0.I0();
            }
            int v15_0 = androidx.compose.foundation.BorderKt.border-xT4_qwU(v8_1, v9_0, v10_1, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_12.rf()));
            v14_4.startReplaceableGroup(1157296644);
            int v8_3 = v14_4.changed(p39);
            androidx.compose.ui.Modifier v9_1 = v14_4.rememberedValue();
            if ((v8_3 != 0) || (v9_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v9_1 = new com.yunke.helper.compose.components.FunctionLabelKt$m(p39);
                v14_4.updateRememberedValue(v9_1);
            }
            v14_4.endReplaceableGroup();
            int v8_6 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v15_0, 0, 0, 0, ((kotlin.jvm.functions.Function0) v9_1), 7, 0);
            v14_4.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v32 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v9_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v32.getTopStart(), 0, v14_4, 0);
            v14_4.startReplaceableGroup(-1323940314);
            int v12_4 = ((androidx.compose.ui.unit.Density) v14_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_2 = ((androidx.compose.ui.unit.LayoutDirection) v14_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_3 = ((androidx.compose.ui.platform.ViewConfiguration) v14_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_3 = v16_2.getConstructor();
            int v8_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_6);
            if (v14_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14_4.startReusableNode();
            if (!v14_4.getInserting()) {
                v14_4.useNode();
            } else {
                v14_4.createNode(v10_3);
            }
            v14_4.disableReusing();
            int v10_4 = androidx.compose.runtime.Updater.constructor-impl(v14_4);
            androidx.compose.runtime.Updater.set-impl(v10_4, v9_5, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_4, v12_4, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_4, v13_2, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_4, v15_3, v16_2.getSetViewConfiguration());
            v14_4.enableReusing();
            v8_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_4)), v14_4, Integer.valueOf(0));
            v14_4.startReplaceableGroup(2058660585);
            int v10_6 = androidx.compose.ui.Modifier.Companion;
            int v8_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_6, 0, 1, 0), 0, v0_12.Se(), 1, 0);
            int v11_3 = v32.getCenterHorizontally();
            v14_4.startReplaceableGroup(-483455358);
            int v11_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v11_3, v14_4, 48);
            v14_4.startReplaceableGroup(-1323940314);
            int v12_12 = ((androidx.compose.ui.unit.Density) v14_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v14_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_7 = ((androidx.compose.ui.platform.ViewConfiguration) v14_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.compose.theme.AppDimensions v41_1 = v0_12;
            boolean v0_0 = v16_2.getConstructor();
            int v8_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_10);
            if (v14_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14_4.startReusableNode();
            if (!v14_4.getInserting()) {
                v14_4.useNode();
            } else {
                v14_4.createNode(v0_0);
            }
            boolean v0_6;
            v14_4.disableReusing();
            boolean v0_1 = androidx.compose.runtime.Updater.constructor-impl(v14_4);
            androidx.compose.runtime.Updater.set-impl(v0_1, v11_4, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_1, v12_12, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_1, v13_7, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_1, v15_7, v16_2.getSetViewConfiguration());
            v14_4.enableReusing();
            v8_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_4)), v14_4, Integer.valueOf(0));
            v14_4.startReplaceableGroup(2058660585);
            int v11_5 = v41_1.yg();
            boolean v0_5 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p36) {
                v0_6 = v0_5.O3();
            } else {
                v0_6 = v0_5.I0();
            }
            androidx.compose.ui.Modifier v9_13;
            androidx.compose.ui.text.style.TextAlign$Companion v33 = androidx.compose.ui.text.style.TextAlign.Companion;
            androidx.compose.runtime.Composer v28_0 = v14_4;
            boolean v0_8 = v10_6;
            androidx.compose.material3.TextKt.Text--4IGK_g(v7_0, 0, v0_6, v11_5, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v33.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v28_0, (((v2_0 >> 3) & 14) | 3072), 0, 130546);
            androidx.compose.runtime.Composer v14_1 = v28_0;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_8, v41_1.nf()), v14_1, 6);
            int v11_6 = v41_1.vg();
            androidx.compose.ui.graphics.painter.Painter v7_3 = com.yunke.helper.compose.theme.AppColors.a;
            if (!p36) {
                v9_13 = v7_3.J3();
            } else {
                v9_13 = v7_3.I0();
            }
            androidx.compose.runtime.Composer v28_1 = v14_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v3_6, 0, v9_13, v11_6, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v33.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v28_1, (((v2_0 >> 6) & 14) | 3072), 0, 130546);
            androidx.compose.runtime.Composer v14_3 = v28_1;
            v14_3.endReplaceableGroup();
            v14_3.endNode();
            v14_3.endReplaceableGroup();
            v14_3.endReplaceableGroup();
            v14_3.startReplaceableGroup(502152661);
            if (p36) {
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131232207, v14_3, 0), 0, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_8, v32.getBottomEnd()), 0, 0, 0, 0, v14_3, 56, 120);
            }
            v28_2 = v14_3;
            v28_2.endReplaceableGroup();
            v28_2.endReplaceableGroup();
            v28_2.endNode();
            v28_2.endReplaceableGroup();
            v28_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v8_20 = v28_2.endRestartGroup();
        if (v8_20 != 0) {
            v8_20.updateScope(new com.yunke.helper.compose.components.FunctionLabelKt$n(p36, p37, p38, p39, v5_7, p42, p43));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$FunctionLabelPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview(p0, p1);
        return;
    }

    public static final synthetic void access$FunctionLabelPreview$lambda$14(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview$lambda$14(p0, p1);
        return;
    }

    public static final synthetic void access$FunctionLabelPreview$lambda$17(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.compose.components.FunctionLabelKt.FunctionLabelPreview$lambda$17(p0, p1);
        return;
    }

    public static final synthetic void access$LabelItem(boolean p0, String p1, String p2, kotlin.jvm.functions.Function0 p3, androidx.compose.ui.Modifier p4, androidx.compose.runtime.Composer p5, int p6, int p7)
    {
        com.yunke.helper.compose.components.FunctionLabelKt.LabelItem(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }
}
