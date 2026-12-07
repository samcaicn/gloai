package com.yunke.helper.ui.newMain.material.components;
public final class MaterialCardKt {
    private static final androidx.compose.ui.graphics.Brush MaterialActionTextBrush;
    private static final androidx.compose.ui.graphics.Brush MaterialCardHeadBrush;

    static MaterialCardKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionTextBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.K1()), androidx.compose.ui.graphics.Color.box-impl(v7.J1())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardHeadBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, new kotlin.Pair[] {kotlin.TuplesKt.to(Float.valueOf(0), androidx.compose.ui.graphics.Color.box-impl(v7.A1())), kotlin.TuplesKt.to(Float.valueOf(1063675494), androidx.compose.ui.graphics.Color.box-impl(v7.z1())), kotlin.TuplesKt.to(Float.valueOf(1065353216), androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.ColorKt.Color(4294704127)))}), 0, 0, 0, 14, 0);
        return;
    }

    private static final void MaterialActionItem(int p63, String p64, androidx.compose.ui.Modifier p65, boolean p66, kotlin.jvm.functions.Function0 p67, androidx.compose.runtime.Composer p68, int p69, int p70)
    {
        androidx.compose.ui.Modifier v3_2;
        int v10_6 = p68.startRestartGroup(1876186357);
        if ((p70 & 1) == 0) {
            if ((p69 & 14) != 0) {
                v3_2 = p69;
            } else {
                androidx.compose.ui.Modifier v3_5;
                if (!v10_6.changed(p63)) {
                    v3_5 = 2;
                } else {
                    v3_5 = 4;
                }
                v3_2 = (v3_5 | p69);
            }
        } else {
            v3_2 = (p69 | 6);
        }
        int v11_0;
        if ((p70 & 2) == 0) {
            v11_0 = p64;
            if ((p69 & 112) == 0) {
                androidx.compose.runtime.ScopeUpdateScope v4_22;
                if (!v10_6.changed(p64)) {
                    v4_22 = 16;
                } else {
                    v4_22 = 32;
                }
                v3_2 |= v4_22;
            }
        } else {
            v3_2 |= 48;
            v11_0 = p64;
        }
        int v6_11;
        androidx.compose.runtime.ScopeUpdateScope v4_26 = (p70 & 4);
        if (v4_26 == null) {
            if ((p69 & 896) != 0) {
                v6_11 = p65;
            } else {
                androidx.compose.ui.Alignment$Vertical v7_8;
                v6_11 = p65;
                if (!v10_6.changed(p65)) {
                    v7_8 = 128;
                } else {
                    v7_8 = 256;
                }
                v3_2 |= v7_8;
            }
        } else {
            v3_2 |= 384;
        }
        androidx.compose.ui.Modifier v8_9;
        androidx.compose.ui.Alignment$Vertical v7_9 = (p70 & 8);
        if (v7_9 == null) {
            if ((p69 & 7168) != 0) {
                v8_9 = p66;
            } else {
                int v9_5;
                v8_9 = p66;
                if (!v10_6.changed(p66)) {
                    v9_5 = 1024;
                } else {
                    v9_5 = 2048;
                }
                v3_2 |= v9_5;
            }
        } else {
            v3_2 |= 3072;
        }
        if ((p70 & 16) == 0) {
            if ((57344 & p69) == 0) {
                int v9_10;
                if (!v10_6.changedInstance(p67)) {
                    v9_10 = 8192;
                } else {
                    v9_10 = 16384;
                }
                v3_2 |= v9_10;
            }
        } else {
            v3_2 |= 24576;
        }
        int v13 = v3_2;
        if (((46811 & v13) == 9362) && (v10_6.getSkipping())) {
            v10_6.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_12 = v6_11;
            androidx.compose.runtime.ScopeUpdateScope v4_25 = v8_9;
            androidx.compose.ui.Alignment$Vertical v7_5 = v10_6;
        } else {
            int v14_1;
            if (v4_26 == null) {
                v14_1 = v6_11;
            } else {
                v14_1 = androidx.compose.ui.Modifier.Companion;
            }
            androidx.compose.runtime.ScopeUpdateScope v28;
            if (v7_9 == null) {
                v28 = v8_9;
            } else {
                v28 = 0;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1876186357, v13, -1, "com.yunke.helper.ui.newMain.material.components.MaterialActionItem (MaterialCard.kt:512)");
            }
            int v65_1;
            int v10_0;
            androidx.compose.ui.Alignment$Vertical v7_0;
            androidx.compose.ui.Modifier v2_3;
            long v12_0;
            int v15_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            androidx.compose.ui.Modifier v2_0 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            if (v28 == null) {
                v12_0 = 6;
                v7_0 = v10_6;
                v65_1 = 0;
                v10_0 = v2_0;
                v7_0.startReplaceableGroup(-1096304119);
                v2_3 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.ui.Modifier.Companion, p67, v7_0, (((v13 >> 9) & 112) | 6));
                v7_0.endReplaceableGroup();
            } else {
                v10_6.startReplaceableGroup(-1096304210);
                v12_0 = 6;
                v7_0 = v10_6;
                v65_1 = 0;
                v10_0 = v2_0;
                v2_3 = com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable(androidx.compose.ui.Modifier.Companion, 0, 0, p67, v7_0, (((v13 >> 3) & 7168) | 6), 3);
                v7_0.endReplaceableGroup();
            }
            androidx.compose.ui.Modifier v2_5 = v14_1.then(v2_3);
            v7_0.startReplaceableGroup(693286680);
            androidx.compose.runtime.ScopeUpdateScope v4_7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v15_5, v10_0, v7_0, 54);
            v7_0.startReplaceableGroup(-1323940314);
            long v5_5 = ((androidx.compose.ui.unit.Density) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_6 = ((androidx.compose.ui.unit.LayoutDirection) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v7_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_1 = v9_1.getConstructor();
            androidx.compose.ui.Modifier v2_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_5);
            if (v7_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_0.startReusableNode();
            if (!v7_0.getInserting()) {
                v7_0.useNode();
            } else {
                v7_0.createNode(v10_1);
            }
            v7_0.disableReusing();
            int v10_2 = androidx.compose.runtime.Updater.constructor-impl(v7_0);
            androidx.compose.runtime.Updater.set-impl(v10_2, v4_7, v9_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_2, v5_5, v9_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_2, v6_6, v9_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_2, v8_3, v9_1.getSetViewConfiguration());
            v7_0.enableReusing();
            v2_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_0)), v7_0, Integer.valueOf(v65_1));
            v7_0.startReplaceableGroup(2058660585);
            int v15_3 = androidx.compose.ui.Modifier.Companion;
            long v16_0 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v2_10 = v12_0;
            int v10_4 = v7_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p63, v7_0, (v13 & 14)), v11_0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v15_3, v16_0.h9()), 0, 0, 0, 0, v10_4, ((v13 & 112) | 392), 120);
            androidx.compose.ui.Alignment$Vertical v7_3 = v10_4;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_3, v16_0.i9()), v7_3, v2_10);
            androidx.compose.ui.Alignment$Vertical v24_1 = v7_3;
            androidx.compose.ui.Modifier v2_12 = v14_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p64, 0, 0, v16_0.wg(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionTextBrush, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v24_1, (((v13 >> 3) & 14) | 3072), 1572864, 65526);
            v7_5 = v24_1;
            v7_5.endReplaceableGroup();
            v7_5.endNode();
            v7_5.endReplaceableGroup();
            v7_5.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_12 = v2_12;
            v4_25 = v28;
        }
        androidx.compose.ui.Modifier v8_7 = v7_5.endRestartGroup();
        if (v8_7 != null) {
            v8_7.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionItem$2(p63, p64, v3_12, v4_25, p67, p69, p70));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialActionRow(boolean p24, boolean p25, boolean p26, kotlin.jvm.functions.Function1 p27, androidx.compose.runtime.Composer p28, int p29)
    {
        boolean v6_0;
        androidx.compose.runtime.Composer v11 = p28.startRestartGroup(-571099210);
        if ((p29 & 14) != 0) {
            v6_0 = p29;
        } else {
            boolean v6_8;
            if (!v11.changed(p24)) {
                v6_8 = 2;
            } else {
                v6_8 = 4;
            }
            v6_0 = (v6_8 | p29);
        }
        if ((p29 & 112) == 0) {
            kotlin.jvm.functions.Function0 v7_14;
            if (!v11.changed(p25)) {
                v7_14 = 16;
            } else {
                v7_14 = 32;
            }
            v6_0 |= v7_14;
        }
        if ((p29 & 896) == 0) {
            kotlin.jvm.functions.Function0 v7_18;
            if (!v11.changed(p26)) {
                v7_18 = 128;
            } else {
                v7_18 = 256;
            }
            v6_0 |= v7_18;
        }
        if ((p29 & 7168) == 0) {
            kotlin.jvm.functions.Function0 v7_25;
            if (!v11.changedInstance(p27)) {
                v7_25 = 1024;
            } else {
                v7_25 = 2048;
            }
            v6_0 |= v7_25;
        }
        if (((v6_0 & 5851) == 1170) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-571099210, v6_0, -1, "com.yunke.helper.ui.newMain.material.components.MaterialActionRow (MaterialCard.kt:449)");
            }
            Object v0_11 = androidx.compose.ui.Alignment.Companion;
            boolean v6_37 = v0_11.getCenterVertically();
            kotlin.jvm.functions.Function0 v7_31 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getSpaceBetween();
            int v15_4 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function1 v8_20 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function1 v8_21 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v15_4, 0, 1, 0), v8_20.j9(), 0, v8_20.j9(), v8_20.k9(), 2, 0);
            v11.startReplaceableGroup(693286680);
            boolean v6_39 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_31, v6_37, v11, 54);
            v11.startReplaceableGroup(-1323940314);
            int v9_18 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_8 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_1 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function0 v7_0 = v16_0.getConstructor();
            kotlin.jvm.functions.Function1 v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_21);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v7_0);
            }
            v11.disableReusing();
            kotlin.jvm.functions.Function0 v7_1 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v7_1, v6_39, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v9_18, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v12_8, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v13_1, v16_0.getSetViewConfiguration());
            v11.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            v11.startReplaceableGroup(1157296644);
            int v9_1 = v11.changed(p27);
            kotlin.jvm.functions.Function0 v10_1 = v11.rememberedValue();
            if ((v9_1 != 0) || (v10_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_1 = new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$1$1$1(p27);
                v11.updateRememberedValue(v10_1);
            }
            v11.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$2 v21_0 = v0_11;
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionItem(2131231599, "下载", 0, 1, ((kotlin.jvm.functions.Function0) v10_1), v11, 3120, 4);
            v11.startReplaceableGroup(-1165585895);
            if (p24) {
                v11.startReplaceableGroup(1157296644);
                boolean v6_11 = v11.changed(p27);
                kotlin.jvm.functions.Function0 v7_4 = v11.rememberedValue();
                if ((v6_11) || (v7_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_4 = new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$1$2$1(p27);
                    v11.updateRememberedValue(v7_4);
                }
                v11.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionItem(2131231600, "转发", 0, 1, ((kotlin.jvm.functions.Function0) v7_4), v11, 3120, 4);
            }
            v11.endReplaceableGroup();
            v11.startReplaceableGroup(-1165585612);
            if (p25) {
                v11.startReplaceableGroup(1157296644);
                boolean v6_16 = v11.changed(p27);
                kotlin.jvm.functions.Function0 v7_8 = v11.rememberedValue();
                if ((v6_16) || (v7_8 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v7_8 = new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$1$3$1(p27);
                    v11.updateRememberedValue(v7_8);
                }
                v11.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionItem(2131231601, "朋友圈", 0, 1, ((kotlin.jvm.functions.Function0) v7_8), v11, 3120, 4);
            }
            v11.endReplaceableGroup();
            v11.startReplaceableGroup(-1974743761);
            if (p26) {
                v11.startReplaceableGroup(-492369756);
                boolean v6_22 = v11.rememberedValue();
                androidx.compose.runtime.Composer$Companion v18_0 = androidx.compose.runtime.Composer.Companion;
                if (v6_22 == v18_0.getEmpty()) {
                    v6_22 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                    v11.updateRememberedValue(v6_22);
                }
                v11.endReplaceableGroup();
                androidx.compose.runtime.MutableState v14_2 = ((androidx.compose.runtime.MutableState) v6_22);
                v11.startReplaceableGroup(733328855);
                boolean v6_26 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v21_0.getTopStart(), 0, v11, 0);
                v11.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function1 v8_8 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v9_10 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                kotlin.jvm.functions.Function0 v10_10 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v12_3 = v16_0.getConstructor();
                int v13_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v15_4);
                if (v11.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v11.startReusableNode();
                if (!v11.getInserting()) {
                    v11.useNode();
                } else {
                    v11.createNode(v12_3);
                }
                v11.disableReusing();
                int v12_4 = androidx.compose.runtime.Updater.constructor-impl(v11);
                androidx.compose.runtime.Updater.set-impl(v12_4, v6_26, v16_0.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v12_4, v8_8, v16_0.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v12_4, v9_10, v16_0.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v12_4, v10_10, v16_0.getSetViewConfiguration());
                v11.enableReusing();
                v13_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
                v11.startReplaceableGroup(2058660585);
                v11.startReplaceableGroup(1157296644);
                boolean v6_32 = v11.changed(v14_2);
                kotlin.jvm.functions.Function1 v8_10 = v11.rememberedValue();
                if ((v6_32) || (v8_10 == v18_0.getEmpty())) {
                    v8_10 = new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$1$4$1$1(v14_2);
                    v11.updateRememberedValue(v8_10);
                }
                v11.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionItem(2131231602, "更多", 0, 0, ((kotlin.jvm.functions.Function0) v8_10), v11, 48, 12);
                boolean v6_35 = com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionRow$lambda$23$lambda$17(v14_2);
                v11.startReplaceableGroup(1157296644);
                Object v0_1 = v11.changed(v14_2);
                kotlin.jvm.functions.Function0 v7_20 = v11.rememberedValue();
                if ((v0_1 != null) || (v7_20 == v18_0.getEmpty())) {
                    v7_20 = new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$1$4$2$1(v14_2);
                    v11.updateRememberedValue(v7_20);
                }
                v11.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v7_22 = ((kotlin.jvm.functions.Function0) v7_20);
                v11.startReplaceableGroup(511388516);
                Object v0_5 = (v11.changed(v14_2) | v11.changed(p27));
                kotlin.jvm.functions.Function1 v8_14 = v11.rememberedValue();
                if ((v0_5 != null) || (v8_14 == v18_0.getEmpty())) {
                    v8_14 = new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$1$4$3$1(p27, v14_2);
                    v11.updateRememberedValue(v8_14);
                }
                v11.endReplaceableGroup();
                com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.MaterialActionPopup(v6_35, v7_22, ((kotlin.jvm.functions.Function1) v8_14), v11, 0);
                v11.endReplaceableGroup();
                v11.endNode();
                v11.endReplaceableGroup();
                v11.endReplaceableGroup();
            }
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v6_36 = v11.endRestartGroup();
        if (v6_36) {
            v6_36.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialActionRow$2(p24, p25, p26, p27, p29));
            return;
        } else {
            return;
        }
    }

    private static final boolean MaterialActionRow$lambda$23$lambda$17(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void MaterialActionRow$lambda$23$lambda$18(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    public static final void MaterialCard(String p38, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p39, java.util.List p40, kotlin.jvm.functions.Function0 p41, kotlin.jvm.functions.Function1 p42, androidx.compose.ui.Modifier p43, com.yunke.helper.ui.newMain.material.model.MaterialSource p44, boolean p45, boolean p46, boolean p47, kotlin.jvm.functions.Function1 p48, java.util.List p49, androidx.compose.runtime.Composer p50, int p51, int p52, int p53)
    {
        androidx.compose.ui.Modifier v22;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "messages");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onToggle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onAction");
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag v2_2 = p50.startRestartGroup(-542148908);
        if ((p53 & 32) == 0) {
            v22 = p43;
        } else {
            v22 = androidx.compose.ui.Modifier.Companion;
        }
        com.yunke.helper.ui.newMain.material.model.MaterialSource v23;
        if ((p53 & 64) == 0) {
            v23 = p44;
        } else {
            v23 = 0;
        }
        boolean v18;
        if ((p53 & 128) == 0) {
            v18 = p45;
        } else {
            v18 = 1;
        }
        boolean v19;
        if ((p53 & 256) == 0) {
            v19 = p46;
        } else {
            v19 = 1;
        }
        boolean v20;
        if ((p53 & 512) == 0) {
            v20 = p47;
        } else {
            v20 = 0;
        }
        kotlin.jvm.functions.Function1 v11;
        if ((p53 & 1024) == 0) {
            v11 = p48;
        } else {
            v11 = com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCard$1.a;
        }
        java.util.List v12;
        if ((p53 & 2048) == 0) {
            v12 = p49;
        } else {
            v12 = kotlin.collections.CollectionsKt.emptyList();
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-542148908, p51, p52, "com.yunke.helper.ui.newMain.material.components.MaterialCard (MaterialCard.kt:257)");
        }
        androidx.compose.ui.Modifier v6_16 = (p51 >> 15);
        androidx.compose.ui.Modifier v6_18 = (p51 << 3);
        androidx.compose.runtime.Composer v33 = v2_2;
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardShell-72OplKs(p38, p39, v18, v19, v20, p42, v22, v23, p41, 0, 0, 0, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v2_2, 1093168385, 1, new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCard$2(p40, v11, p52, v12)), v33, ((((((((p51 & 126) | (v6_16 & 896)) | (v6_16 & 7168)) | (v6_16 & 57344)) | (458752 & v6_18)) | (3670016 & v6_18)) | (v6_18 & 29360128)) | (234881024 & (p51 << 15))), 24576, 15872);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCard$3 v0_1 = v33.endRestartGroup();
        if (v0_1 != null) {
            v0_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCard$3(p38, p39, p40, p41, p42, v22, v23, v18, v19, v20, v11, v12, p51, p52, p53));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialCardEnterprisePreview(androidx.compose.runtime.Composer p25, int p26)
    {
        androidx.compose.runtime.Composer v14 = p25.startRestartGroup(-1874426968);
        if ((p26 == 0) && (v14.getSkipping())) {
            v14.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1874426968, p26, -1, "com.yunke.helper.ui.newMain.material.components.MaterialCardEnterprisePreview (MaterialCard.kt:566)");
            }
            int v9 = "满减";
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCard("产品功能演示话术", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, "有的，这个面膜试用反馈特别好，您直接点击链接购买，商城满 50 元就有优惠券～", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f, 0, 0, "文件名称文件名文文件.ppt", "7.33MB", 0, 0, 102, 0)})), com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardEnterprisePreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardEnterprisePreview$2.a, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.listOf(new String[] {"国庆", "满减"})), v14, 28086, 48, 2016);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_4 = v14.endRestartGroup();
        if (v1_4 != null) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardEnterprisePreview$3(p26));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialCardPersonalPreview(androidx.compose.runtime.Composer p25, int p26)
    {
        androidx.compose.runtime.Composer v14 = p25.startRestartGroup(-1302699385);
        if ((p26 == 0) && (v14.getSkipping())) {
            v14.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1302699385, p26, -1, "com.yunke.helper.ui.newMain.material.components.MaterialCardPersonalPreview (MaterialCard.kt:548)");
            }
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCard("产品发布会·高光视频", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, "有的，这个面膜试用反馈特别好，您直接点击链接购买～", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e, 0, 0, 0, 0, 0, 0, 126, 0)})), com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardPersonalPreview$1.a, com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardPersonalPreview$2.a, 0, 0, 0, 0, 1, 0, 0, v14, 805334454, 0, 3552);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_3 = v14.endRestartGroup();
        if (v1_3 != null) {
            v1_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardPersonalPreview$3(p26));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialCardShell-72OplKs(String p74, com.yunke.helper.ui.newMain.material.model.MaterialChgTag p75, boolean p76, boolean p77, boolean p78, kotlin.jvm.functions.Function1 p79, androidx.compose.ui.Modifier p80, com.yunke.helper.ui.newMain.material.model.MaterialSource p81, kotlin.jvm.functions.Function0 p82, float p83, long p84, long p86, float p88, float p89, kotlin.jvm.functions.Function2 p90, androidx.compose.runtime.Composer p91, int p92, int p93, int p94)
    {
        int v8_12;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p74, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p79, "onAction");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p90, "content");
        int v7_6 = p91.startRestartGroup(631147345);
        if ((p94 & 1) == 0) {
            if ((p92 & 14) != 0) {
                v8_12 = p92;
            } else {
                int v8_14;
                if (!v7_6.changed(p74)) {
                    v8_14 = 2;
                } else {
                    v8_14 = 4;
                }
                v8_12 = (v8_14 | p92);
            }
        } else {
            v8_12 = (p92 | 6);
        }
        if ((p94 & 2) == 0) {
            if ((p92 & 112) == 0) {
                int v11_12;
                if (!v7_6.changed(p75)) {
                    v11_12 = 16;
                } else {
                    v11_12 = 32;
                }
                v8_12 |= v11_12;
            }
        } else {
            v8_12 |= 48;
        }
        if ((p94 & 4) == 0) {
            if ((p92 & 896) == 0) {
                float v16_8;
                if (!v7_6.changed(p76)) {
                    v16_8 = 128;
                } else {
                    v16_8 = 256;
                }
                v8_12 |= v16_8;
            }
        } else {
            v8_12 |= 384;
        }
        boolean v17_5 = 1024;
        if ((p94 & 8) == 0) {
            if ((p92 & 7168) == 0) {
                float v16_11;
                if (!v7_6.changed(p77)) {
                    v16_11 = 1024;
                } else {
                    v16_11 = 2048;
                }
                v8_12 |= v16_11;
            }
        } else {
            v8_12 |= 3072;
        }
        float v16_0;
        int v19_1 = 8192;
        if ((p94 & 16) == 0) {
            if ((p92 & 57344) != 0) {
                v16_0 = v8_12;
            } else {
                androidx.compose.ui.Modifier v21_1;
                if (!v7_6.changed(p78)) {
                    v21_1 = 8192;
                } else {
                    v21_1 = 16384;
                }
                v16_0 = (v8_12 | v21_1);
            }
        } else {
            v8_12 |= 24576;
        }
        androidx.compose.ui.Modifier v21_7;
        if ((p94 & 32) == 0) {
            if ((p92 & 458752) == 0) {
                if (!v7_6.changedInstance(p79)) {
                    v21_7 = 65536;
                    v16_0 |= v21_7;
                } else {
                    v21_7 = 131072;
                }
            }
        } else {
            v21_7 = 196608;
        }
        int v10_0;
        androidx.compose.ui.Modifier v21_8 = (p94 & 64);
        if (v21_8 == null) {
            v10_0 = p80;
            if ((p92 & 3670016) == 0) {
                int v23_1;
                if (!v7_6.changed(p80)) {
                    v23_1 = 524288;
                } else {
                    v23_1 = 1048576;
                }
                v16_0 |= v23_1;
            }
        } else {
            v16_0 |= 1572864;
            v10_0 = p80;
        }
        int v13_9;
        float v12_4 = (p94 & 128);
        if (v12_4 == 0) {
            v13_9 = p81;
            if ((p92 & 29360128) == 0) {
                long v25_1;
                if (!v7_6.changed(p81)) {
                    v25_1 = 4194304;
                } else {
                    v25_1 = 8388608;
                }
                v16_0 |= v25_1;
            }
        } else {
            v16_0 |= 12582912;
            v13_9 = p81;
        }
        float v15_1;
        int v14_11 = (p94 & 256);
        if (v14_11 == 0) {
            v15_1 = p82;
            if ((p92 & 234881024) == 0) {
                float v27_1;
                if (!v7_6.changedInstance(p82)) {
                    v27_1 = 33554432;
                } else {
                    v27_1 = 67108864;
                }
                v16_0 |= v27_1;
            }
        } else {
            v16_0 |= 100663296;
            v15_1 = p82;
        }
        androidx.compose.ui.Modifier v2_3;
        float v27_4;
        kotlin.Unit v0_27 = (p94 & 512);
        if (v0_27 == null) {
            if ((p92 & 1879048192) != 0) {
                v27_4 = v0_27;
            } else {
                float v28_1;
                v27_4 = v0_27;
                if (!v7_6.changed(p83)) {
                    v28_1 = 268435456;
                } else {
                    v28_1 = 536870912;
                }
                v16_0 |= v28_1;
            }
            v2_3 = v16_0;
        } else {
            v27_4 = v0_27;
            v2_3 = (v16_0 | 805306368);
        }
        float v16_4;
        float v28_2;
        kotlin.Unit v0_29 = (p94 & 1024);
        if (v0_29 == null) {
            if ((p93 & 14) != 0) {
                v16_4 = v0_29;
                v28_2 = p93;
            } else {
                float v28_4;
                v16_4 = v0_29;
                if (!v7_6.changed(p84)) {
                    v28_4 = 2;
                } else {
                    v28_4 = 4;
                }
                v28_2 = (p93 | v28_4);
            }
        } else {
            v28_2 = (p93 | 6);
            v16_4 = v0_29;
        }
        long v91_1;
        kotlin.Unit v0_31 = (p94 & 2048);
        if (v0_31 == null) {
            v91_1 = v0_31;
            if ((p93 & 112) == 0) {
                int v23_2;
                if (!v7_6.changed(p86)) {
                    v23_2 = 16;
                } else {
                    v23_2 = 32;
                }
                v28_2 |= v23_2;
            }
        } else {
            v28_2 |= 48;
            v91_1 = v0_31;
        }
        kotlin.Unit v0_36;
        kotlin.Unit v0_33 = v28_2;
        androidx.compose.ui.Modifier v1_5 = (p94 & 4096);
        if (v1_5 == null) {
            int v23_3 = v0_33;
            if ((p93 & 896) == 0) {
                long v25_2;
                if (!v7_6.changed(p88)) {
                    v25_2 = 128;
                } else {
                    v25_2 = 256;
                }
                v23_3 |= v25_2;
            }
            v0_36 = v23_3;
        } else {
            v0_36 = (v0_33 | 384);
        }
        kotlin.Unit v0_38;
        int v23_4 = v1_5;
        androidx.compose.ui.Modifier v1_6 = (p94 & 8192);
        if (v1_6 == null) {
            int v24_4 = v0_36;
            if ((p93 & 7168) != 0) {
                v0_38 = v24_4;
            } else {
                if (v7_6.changed(p89)) {
                    v17_5 = 2048;
                }
                v0_38 = (v24_4 | v17_5);
            }
        } else {
            v0_38 = (v0_36 | 3072);
        }
        boolean v17_7 = v1_6;
        if ((p94 & 16384) == 0) {
            if ((57344 & p93) == 0) {
                if (v7_6.changedInstance(p90)) {
                    v19_1 = 16384;
                }
                v0_38 |= v19_1;
            }
        } else {
            v0_38 |= 24576;
        }
        if (((1533916891 & v2_3) == 306783378) && (((46811 & v0_38) == 9362) && (v7_6.getSkipping()))) {
            v7_6.skipToGroupEnd();
            int v11_8 = p84;
            float v16_1 = p89;
            kotlin.jvm.functions.Function2 v3_6 = p90;
            androidx.compose.ui.Modifier v1_16 = v7_6;
            int v7_4 = v10_0;
            int v8_8 = v13_9;
            float v9_8 = v15_1;
            int v10_5 = p83;
            int v13_11 = p86;
            float v15_0 = p88;
        } else {
            androidx.compose.ui.Modifier v1_17;
            if (v21_8 == null) {
                v1_17 = v10_0;
            } else {
                v1_17 = androidx.compose.ui.Modifier.Companion;
            }
            long v25_4;
            if (v12_4 == 0) {
                v25_4 = v13_9;
            } else {
                v25_4 = 0;
            }
            int v10_6;
            if (v14_11 == 0) {
                v10_6 = v15_1;
            } else {
                v10_6 = 0;
            }
            float v12_5;
            if (v27_4 == 0) {
                v12_5 = p83;
            } else {
                v12_5 = com.yunke.helper.compose.theme.AppDimensions.a.s9();
            }
            int v13_12;
            if (v16_4 == 0) {
                v13_12 = p84;
            } else {
                v13_12 = com.yunke.helper.compose.theme.AppDimensions.a.Cb();
            }
            long v26_3;
            if (v91_1 == 0) {
                v26_3 = p86;
            } else {
                v26_3 = com.yunke.helper.compose.theme.AppDimensions.a.lb();
            }
            float v28_5;
            if (v23_4 == 0) {
                v28_5 = p88;
            } else {
                v28_5 = com.yunke.helper.compose.theme.AppDimensions.a.n9();
            }
            float v29_1;
            if (!v17_7) {
                v29_1 = p89;
            } else {
                v29_1 = com.yunke.helper.compose.theme.AppDimensions.a.l9();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(631147345, v2_3, v0_38, "com.yunke.helper.ui.newMain.material.components.MaterialCardShell (MaterialCard.kt:82)");
            }
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function2 v3_13 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v30.jb());
            float v16_6 = v2_3;
            boolean v17_8 = v0_38;
            int v18_1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_17, 0, 1, 0);
            v7_6.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v31 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v82_4 = v3_13;
            kotlin.Unit v0_43 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v7_6, 0);
            v7_6.startReplaceableGroup(-1323940314);
            int v6_21 = ((androidx.compose.ui.unit.Density) v7_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function2 v3_17 = ((androidx.compose.ui.unit.LayoutDirection) v7_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v2_8 = ((androidx.compose.ui.platform.ViewConfiguration) v7_6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v32 = androidx.compose.ui.node.ComposeUiNode.Companion;
            float v15_11 = v32.getConstructor();
            int v24_5 = v1_17;
            androidx.compose.ui.Modifier v1_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v18_1);
            if (v7_6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_6.startReusableNode();
            if (!v7_6.getInserting()) {
                v7_6.useNode();
            } else {
                v7_6.createNode(v15_11);
            }
            v7_6.disableReusing();
            float v15_12 = androidx.compose.runtime.Updater.constructor-impl(v7_6);
            androidx.compose.runtime.Updater.set-impl(v15_12, v0_43, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_12, v6_21, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_12, v3_17, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_12, v2_8, v32.getSetViewConfiguration());
            v7_6.enableReusing();
            v1_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_6)), v7_6, Integer.valueOf(0));
            v7_6.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v2_10 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v33 = com.yunke.helper.compose.theme.AppColors.a;
            long v4_5 = v82_4;
            androidx.compose.ui.graphics.Color$Companion v34_1 = androidx.compose.ui.graphics.Color.Companion;
            androidx.compose.ui.Modifier v1_20 = v7_6;
            kotlin.Unit v0_54 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_10, 0, 1, 0), v30.kb(), v82_4, 0, v33.U1(), v33.U1(), 4, 0), v4_5), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656)), v34_1.getWhite-0d7_KjU(), v4_5), com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardHeadBrush, 0, 0, 6, 0);
            v1_20.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function2 v3_25 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v31.getTopStart(), 0, v1_20, 0);
            v1_20.startReplaceableGroup(-1323940314);
            long v4_11 = ((androidx.compose.ui.unit.Density) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_28 = ((androidx.compose.ui.unit.LayoutDirection) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_10 = ((androidx.compose.ui.platform.ViewConfiguration) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v81_7 = v0_54;
            kotlin.Unit v0_55 = v32.getConstructor();
            Integer v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v81_7);
            if (v1_20.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_20.startReusableNode();
            if (!v1_20.getInserting()) {
                v1_20.useNode();
            } else {
                v1_20.createNode(v0_55);
            }
            v1_20.disableReusing();
            kotlin.Unit v0_56 = androidx.compose.runtime.Updater.constructor-impl(v1_20);
            androidx.compose.runtime.Updater.set-impl(v0_56, v3_25, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_56, v4_11, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_56, v6_28, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_56, v7_10, v32.getSetViewConfiguration());
            v1_20.enableReusing();
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_20)), v1_20, Integer.valueOf(0));
            v1_20.startReplaceableGroup(2058660585);
            int v7_11 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_10, 0, 1, 0);
            v1_20.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v35 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function2 v3_32 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v35.getTop(), v31.getStart(), v1_20, 0);
            v1_20.startReplaceableGroup(-1323940314);
            long v4_16 = ((androidx.compose.ui.unit.Density) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            Integer v5_7 = ((androidx.compose.ui.unit.LayoutDirection) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_18 = ((androidx.compose.ui.platform.ViewConfiguration) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.Unit v0_61 = v32.getConstructor();
            int v7_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_11);
            if (v1_20.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_20.startReusableNode();
            if (!v1_20.getInserting()) {
                v1_20.useNode();
            } else {
                v1_20.createNode(v0_61);
            }
            long v4_18;
            v1_20.disableReusing();
            kotlin.Unit v0_62 = androidx.compose.runtime.Updater.constructor-impl(v1_20);
            androidx.compose.runtime.Updater.set-impl(v0_62, v3_32, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_62, v4_16, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_62, v5_7, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_62, v8_18, v32.getSetViewConfiguration());
            v1_20.enableReusing();
            v7_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_20)), v1_20, Integer.valueOf(0));
            v1_20.startReplaceableGroup(2058660585);
            kotlin.Unit v0_65 = v31.getCenterVertically();
            int v7_13 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_10, 0, 1, 0);
            v1_20.startReplaceableGroup(1164326137);
            if (v10_6 == 0) {
                v4_18 = v2_10;
            } else {
                v4_18 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v2_10, v10_6, v1_20, (((v16_6 >> 21) & 112) | 6));
            }
            v1_20.endReplaceableGroup();
            long v4_24 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v7_13.then(v4_18), v30.r9(), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 20)), 0, 10, 0), 0, v12_5, 1, 0);
            v1_20.startReplaceableGroup(693286680);
            kotlin.Unit v0_66 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v35.getStart(), v0_65, v1_20, 48);
            v1_20.startReplaceableGroup(-1323940314);
            Integer v5_16 = ((androidx.compose.ui.unit.Density) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_20 = ((androidx.compose.ui.unit.LayoutDirection) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_23 = ((androidx.compose.ui.platform.ViewConfiguration) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_34 = v32.getConstructor();
            long v4_25 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_24);
            if (v1_20.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_20.startReusableNode();
            if (!v1_20.getInserting()) {
                v1_20.useNode();
            } else {
                v1_20.createNode(v6_34);
            }
            v1_20.disableReusing();
            int v6_35 = androidx.compose.runtime.Updater.constructor-impl(v1_20);
            androidx.compose.runtime.Updater.set-impl(v6_35, v0_66, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_35, v5_16, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_35, v7_20, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_35, v8_23, v32.getSetViewConfiguration());
            v1_20.enableReusing();
            v4_25.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_20)), v1_20, Integer.valueOf(0));
            v1_20.startReplaceableGroup(2058660585);
            kotlin.Unit v0_72 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231623, v1_20, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v0_72.align(v2_10, v31.getCenterVertically()), v30.u9(), v30.t9()), 0, 0, 0, 0, v1_20, 56, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_10, v30.q9()), v1_20, 6);
            int v83_9 = v0_72;
            kotlin.Unit v0_73 = androidx.compose.foundation.layout.RowScope.weight$default(v83_9, v2_10, 1065353216, 0, 2, 0);
            kotlin.jvm.functions.Function2 v3_48 = v83_9;
            Integer v5_21 = v31.getCenterVertically();
            v1_20.startReplaceableGroup(693286680);
            Integer v5_22 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v35.getStart(), v5_21, v1_20, 48);
            v1_20.startReplaceableGroup(-1323940314);
            int v8_29 = ((androidx.compose.ui.unit.Density) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v4_31 = ((androidx.compose.ui.unit.LayoutDirection) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_39 = ((androidx.compose.ui.platform.ViewConfiguration) v1_20.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_28 = v32.getConstructor();
            kotlin.Unit v0_74 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_73);
            if (v1_20.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_20.startReusableNode();
            if (!v1_20.getInserting()) {
                v1_20.useNode();
            } else {
                v1_20.createNode(v7_28);
            }
            float v15_16;
            androidx.compose.ui.Modifier v2_12;
            v1_20.disableReusing();
            int v7_29 = androidx.compose.runtime.Updater.constructor-impl(v1_20);
            androidx.compose.runtime.Updater.set-impl(v7_29, v5_22, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_29, v8_29, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_29, v4_31, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_29, v6_39, v32.getSetViewConfiguration());
            v1_20.enableReusing();
            v0_74.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_20)), v1_20, Integer.valueOf(0));
            v1_20.startReplaceableGroup(2058660585);
            long v4_35 = v13_12;
            androidx.compose.runtime.ScopeUpdateScope v36_7 = v24_5;
            androidx.compose.ui.Modifier v21_3 = v1_20;
            float v43_1 = v10_6;
            float v45_1 = v12_5;
            com.yunke.helper.ui.newMain.material.model.MaterialChgTag v46_1 = v16_6;
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardShell$2 v47_1 = v17_8;
            androidx.compose.ui.Modifier$Companion v71 = v2_10;
            androidx.compose.foundation.layout.RowScopeInstance v72 = v3_48;
            androidx.compose.material3.TextKt.Text--4IGK_g(p74, v3_48.weight(v2_10, 1065353216, 0), 0, v4_35, 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, v30.ob(), androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.screen.TaskCardComponentsKt.getTaskTitleBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v21_3, (((v16_6 & 14) | 196608) | ((v17_8 << 9) & 7168)), 1575990, 54228);
            v1_16 = v21_3;
            v1_16.startReplaceableGroup(1538097620);
            if (p75 != null) {
                v2_12 = v71;
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_12, v30.v9()), v1_16, 6);
                int v81_10 = v26_3;
                com.yunke.helper.ui.newMain.material.components.MaterialChgTagChipKt.MaterialChgTagChip-KmRG4DE(p75, v81_10, v1_16, (v47_1 & 112), 0);
                v15_16 = v81_10;
            } else {
                v15_16 = v26_3;
                v2_12 = v71;
            }
            float v9_14;
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.startReplaceableGroup(1164328502);
            if (v43_1 == 0) {
                v9_14 = 0;
            } else {
                v9_14 = 0;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231622, v1_16, 0), "收起", v72.align(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_12, v30.td()), v31.getCenterVertically()), 0, 0, 0, 0, v1_16, 56, 120);
            }
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            int v8_38 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_12, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 0, 12, 0)), v34_1.getWhite-0d7_KjU(), 0, 2, 0);
            v1_16.startReplaceableGroup(-483455358);
            int v11_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v35.getTop(), v31.getStart(), v1_16, v9_14);
            v1_16.startReplaceableGroup(-1323940314);
            int v13_2 = ((androidx.compose.ui.unit.Density) v1_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_2 = ((androidx.compose.ui.unit.LayoutDirection) v1_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v3_2 = ((androidx.compose.ui.platform.ViewConfiguration) v1_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v12_0 = v32.getConstructor();
            int v8_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_38);
            if (v1_16.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_16.startReusableNode();
            if (!v1_16.getInserting()) {
                v1_16.useNode();
            } else {
                v1_16.createNode(v12_0);
            }
            v1_16.disableReusing();
            float v12_1 = androidx.compose.runtime.Updater.constructor-impl(v1_16);
            int v20_0 = v9_14;
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_20, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v13_2, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v14_2, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v3_2, v32.getSetViewConfiguration());
            v1_16.enableReusing();
            v8_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_16)), v1_16, Integer.valueOf(v20_0));
            v1_16.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v82_1 = v28_5;
            int v84_1 = v29_1;
            int v8_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_12, 0, 1, 0), v30.m9(), 0, 2, 0), 0, v82_1, 0, v84_1, 5, 0);
            float v9_7 = v82_1;
            float v12_3 = v84_1;
            v1_16.startReplaceableGroup(-483455358);
            int v10_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v35.getTop(), v31.getStart(), v1_16, v20_0);
            v1_16.startReplaceableGroup(-1323940314);
            int v13_8 = ((androidx.compose.ui.unit.Density) v1_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_7 = ((androidx.compose.ui.unit.LayoutDirection) v1_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_3 = ((androidx.compose.ui.platform.ViewConfiguration) v1_16.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.Unit v0_1 = v32.getConstructor();
            int v8_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_3);
            if (v1_16.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_16.startReusableNode();
            if (!v1_16.getInserting()) {
                v1_16.useNode();
            } else {
                v1_16.createNode(v0_1);
            }
            v1_16.disableReusing();
            kotlin.Unit v0_2 = androidx.compose.runtime.Updater.constructor-impl(v1_16);
            androidx.compose.runtime.Updater.set-impl(v0_2, v10_2, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_2, v13_8, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_2, v14_7, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_2, v11_3, v32.getSetViewConfiguration());
            v1_16.enableReusing();
            v8_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_16)), v1_16, Integer.valueOf(0));
            v1_16.startReplaceableGroup(2058660585);
            v3_6 = p90;
            p90.invoke(v1_16, Integer.valueOf(((v47_1 >> 12) & 14)));
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_12, 0, 1, 0), v30.p9(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), v33.c2(), 0, 2, 0), v1_16, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_12, v30.o9()), v1_16, 6);
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionRow(p76, p77, p78, p79, v1_16, ((v46_1 >> 6) & 8190));
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.startReplaceableGroup(1107329571);
            if (v25_4 != 0) {
                kotlin.Unit v0_19;
                kotlin.Unit v0_18 = com.yunke.helper.ui.newMain.material.components.MaterialCardKt$WhenMappings.a[v25_4.ordinal()];
                if (v0_18 == 1) {
                    v0_19 = 2131231605;
                } else {
                    if (v0_18 != 2) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v0_19 = 2131231606;
                    }
                }
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v0_19, v1_16, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v2_12, v31.getTopEnd()), v30.Qa(), v30.Pa()), 0, 0, 0, 0, v1_16, 56, 120);
            }
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            v1_16.endNode();
            v1_16.endReplaceableGroup();
            v1_16.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v13_11 = v15_16;
            v8_8 = v25_4;
            v7_4 = v36_7;
            v10_5 = v45_1;
            v15_0 = v9_7;
            v16_1 = v12_3;
            v9_8 = v43_1;
            v11_8 = v4_35;
        }
        kotlin.Unit v0_24 = v1_16.endRestartGroup();
        if (v0_24 != null) {
            v0_24.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardShell$2(p74, p75, p76, p77, p78, p79, v7_4, v8_8, v9_8, v10_5, v11_8, v13_11, v15_0, v16_1, v3_6, p92, p93, p94));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialCardTagRow(java.util.List p33, androidx.compose.ui.Modifier p34, boolean p35, androidx.compose.runtime.Composer p36, int p37, int p38)
    {
        androidx.compose.runtime.Composer v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p33, "tags");
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardTagRow$2 v1_7 = p36.startRestartGroup(-193005120);
        if ((p38 & 2) == 0) {
            v3_0 = p34;
        } else {
            v3_0 = androidx.compose.ui.Modifier.Companion;
        }
        boolean v28;
        int v5_0 = 1;
        if ((p38 & 4) == 0) {
            v28 = p35;
        } else {
            v28 = 1;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-193005120, p37, -1, "com.yunke.helper.ui.newMain.material.components.MaterialCardTagRow (MaterialCard.kt:306)");
        }
        int v6_17 = androidx.compose.foundation.layout.IntrinsicKt.height(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_0, 0, 1, 0), androidx.compose.foundation.layout.IntrinsicSize.Min);
        v1_7.startReplaceableGroup(733328855);
        long v8_12 = androidx.compose.ui.Alignment.Companion;
        int v10_2 = 0;
        int v9_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v8_12.getTopStart(), 0, v1_7, 0);
        v1_7.startReplaceableGroup(-1323940314);
        long v12_12 = ((androidx.compose.ui.unit.Density) v1_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.Composer v13_4 = ((androidx.compose.ui.unit.LayoutDirection) v1_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v14_7 = ((androidx.compose.ui.platform.ViewConfiguration) v1_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v15_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.ScopeUpdateScope v0_15 = v15_3.getConstructor();
        int v6_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_17);
        if (v1_7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v1_7.startReusableNode();
        if (!v1_7.getInserting()) {
            v1_7.useNode();
        } else {
            v1_7.createNode(v0_15);
        }
        v1_7.disableReusing();
        androidx.compose.runtime.ScopeUpdateScope v0_16 = androidx.compose.runtime.Updater.constructor-impl(v1_7);
        androidx.compose.runtime.Updater.set-impl(v0_16, v9_11, v15_3.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v0_16, v12_12, v15_3.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v0_16, v13_4, v15_3.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v0_16, v14_7, v15_3.getSetViewConfiguration());
        v1_7.enableReusing();
        v6_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_7)), v1_7, Integer.valueOf(0));
        v1_7.startReplaceableGroup(2058660585);
        boolean v4_10 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
        int v9_12 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v6_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v9_12.w9());
        long v16_0 = androidx.compose.ui.Modifier.Companion;
        long v12_1 = androidx.compose.foundation.ScrollKt.horizontalScroll$default(v16_0, androidx.compose.foundation.ScrollKt.rememberScrollState(0, v1_7, 0, 1), 0, 0, 0, 14, 0);
        if (v28) {
            v16_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_0, 0, 0, v9_12.Sa(), 0, 11, 0);
        }
        int v9_1 = v12_1.then(v16_0);
        v1_7.startReplaceableGroup(693286680);
        int v6_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v6_0, v8_12.getTop(), v1_7, 6);
        v1_7.startReplaceableGroup(-1323940314);
        long v8_3 = ((androidx.compose.ui.unit.Density) v1_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v11_2 = ((androidx.compose.ui.unit.LayoutDirection) v1_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        long v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v1_7.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v13_0 = v15_3.getConstructor();
        int v9_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_1);
        if (v1_7.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v1_7.startReusableNode();
        if (!v1_7.getInserting()) {
            v1_7.useNode();
        } else {
            v1_7.createNode(v13_0);
        }
        v1_7.disableReusing();
        androidx.compose.runtime.Composer v13_1 = androidx.compose.runtime.Updater.constructor-impl(v1_7);
        androidx.compose.runtime.Updater.set-impl(v13_1, v6_1, v15_3.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v13_1, v8_3, v15_3.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v15_3.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v13_1, v12_6, v15_3.getSetViewConfiguration());
        v1_7.enableReusing();
        v9_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_7)), v1_7, Integer.valueOf(0));
        v1_7.startReplaceableGroup(2058660585);
        v1_7.startReplaceableGroup(1687327093);
        androidx.compose.runtime.ScopeUpdateScope v0_2 = p33.iterator();
        while (v0_2.hasNext()) {
            int v6_16 = ((String) v0_2.next());
            if (!kotlin.text.StringsKt.startsWith$default(v6_16, "#", v10_2, 2, 0)) {
                int v9_8 = new StringBuilder();
                v9_8.append("#");
                v9_8.append(v6_16);
                v6_16 = v9_8.toString();
            }
            androidx.compose.runtime.Composer v31_1 = v3_0;
            boolean v35_1 = v0_2;
            androidx.compose.runtime.ScopeUpdateScope v0_14 = v4_10;
            androidx.compose.ui.graphics.Color v24_1 = v1_7;
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardTagRow$2 v1_6 = v5_0;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_16, 0, com.yunke.helper.compose.theme.AppColors.a.C1(), com.yunke.helper.compose.theme.AppDimensions.a.x9(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v24_1, 3456, 3072, 122866);
            v4_10 = v0_14;
            v5_0 = v1_6;
            v1_7 = v24_1;
            v3_0 = v31_1;
            v10_2 = 0;
            v0_2 = v35_1;
        }
        androidx.compose.runtime.Composer v31_0 = v3_0;
        androidx.compose.runtime.ScopeUpdateScope v0_3 = v4_10;
        androidx.compose.runtime.Composer v3_1 = v1_7;
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardTagRow$2 v1_0 = v5_0;
        v3_1.endReplaceableGroup();
        v3_1.endReplaceableGroup();
        v3_1.endNode();
        v3_1.endReplaceableGroup();
        v3_1.endReplaceableGroup();
        v3_1.startReplaceableGroup(655333315);
        if (v28) {
            androidx.compose.runtime.ScopeUpdateScope v0_6 = androidx.compose.ui.graphics.Color.Companion;
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(v0_3.align(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.Alignment.Companion.getCenterEnd()), 0, v1_0, 0), com.yunke.helper.compose.theme.AppDimensions.a.Sa()), androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v0_6.getTransparent-0d7_KjU()), androidx.compose.ui.graphics.Color.box-impl(v0_6.getWhite-0d7_KjU())})), 0, 0, 0, 14, 0), 0, 0, 6, 0), v3_1, 0);
        }
        v3_1.endReplaceableGroup();
        v3_1.endReplaceableGroup();
        v3_1.endNode();
        v3_1.endReplaceableGroup();
        v3_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_12 = v3_1.endRestartGroup();
        if (v0_12 != null) {
            v0_12.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialCardTagRow$2(p33, v31_0, v28, p37, p38));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialMomentsCard(com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel p23, kotlin.jvm.functions.Function1 p24, androidx.compose.ui.Modifier p25, com.yunke.helper.ui.newMain.material.model.MaterialSource p26, boolean p27, boolean p28, kotlin.jvm.functions.Function1 p29, kotlin.jvm.functions.Function0 p30, androidx.compose.runtime.Composer p31, int p32, int p33)
    {
        boolean v5_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "model");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "onAction");
        int v4_0 = p31.startRestartGroup(-1150321618);
        if ((p33 & 1) == 0) {
            if ((p32 & 14) != 0) {
                v5_0 = p32;
            } else {
                boolean v5_5;
                if (!v4_0.changed(p23)) {
                    v5_5 = 2;
                } else {
                    v5_5 = 4;
                }
                v5_0 = (v5_5 | p32);
            }
        } else {
            v5_0 = (p32 | 6);
        }
        if ((p33 & 2) == 0) {
            if ((p32 & 112) == 0) {
                int v6_5;
                if (!v4_0.changedInstance(p24)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v5_0 |= v6_5;
            }
        } else {
            v5_0 |= 48;
        }
        kotlin.jvm.functions.Function0 v8_1;
        int v6_6 = (p33 & 4);
        if (v6_6 == 0) {
            if ((p32 & 896) != 0) {
                v8_1 = p25;
            } else {
                int v9_3;
                v8_1 = p25;
                if (!v4_0.changed(p25)) {
                    v9_3 = 128;
                } else {
                    v9_3 = 256;
                }
                v5_0 |= v9_3;
            }
        } else {
            v5_0 |= 384;
        }
        kotlin.jvm.functions.Function0 v10_4;
        int v9_4 = (p33 & 8);
        if (v9_4 == 0) {
            if ((p32 & 7168) != 0) {
                v10_4 = p26;
            } else {
                float v11_5;
                v10_4 = p26;
                if (!v4_0.changed(p26)) {
                    v11_5 = 1024;
                } else {
                    v11_5 = 2048;
                }
                v5_0 |= v11_5;
            }
        } else {
            v5_0 |= 3072;
        }
        com.yunke.helper.compose.theme.AppDimensions v13_3;
        float v11_6 = (p33 & 16);
        if (v11_6 == 0) {
            if ((p32 & 57344) != 0) {
                v13_3 = p27;
            } else {
                long v14_3;
                v13_3 = p27;
                if (!v4_0.changed(p27)) {
                    v14_3 = 8192;
                } else {
                    v14_3 = 16384;
                }
                v5_0 |= v14_3;
            }
        } else {
            v5_0 |= 24576;
        }
        long v12_0;
        boolean v31_1;
        long v14_4 = (p33 & 32);
        if (v14_4 == 0) {
            v31_1 = 57344;
            v12_0 = p28;
            if ((p32 & 458752) == 0) {
                float v16_4;
                if (!v4_0.changed(p28)) {
                    v16_4 = 65536;
                } else {
                    v16_4 = 131072;
                }
                v5_0 |= v16_4;
            }
        } else {
            v5_0 |= 196608;
            v31_1 = 57344;
            v12_0 = p28;
        }
        androidx.compose.runtime.internal.ComposableLambda v18_1;
        int v15_0;
        float v16_6 = (p33 & 64);
        if (v16_6 == 0) {
            if ((p32 & 3670016) != 0) {
                v18_1 = 458752;
                v15_0 = p29;
            } else {
                com.yunke.helper.ui.newMain.material.model.MaterialSource v19_1;
                v18_1 = 458752;
                v15_0 = p29;
                if (!v4_0.changedInstance(p29)) {
                    v19_1 = 524288;
                } else {
                    v19_1 = 1048576;
                }
                v5_0 |= v19_1;
            }
        } else {
            v5_0 |= 1572864;
        }
        androidx.compose.ui.Modifier$Companion v3_0 = (p33 & 128);
        if (v3_0 == null) {
            if ((p32 & 29360128) == 0) {
                int v21_2;
                if (!v4_0.changedInstance(p30)) {
                    v21_2 = 4194304;
                } else {
                    v21_2 = 8388608;
                }
                v5_0 |= v21_2;
            }
        } else {
            v5_0 |= 12582912;
        }
        if (((v5_0 & 23967451) == 4793490) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
            com.yunke.helper.ui.newMain.material.model.MaterialSource v19_2 = v4_0;
            androidx.compose.ui.Modifier$Companion v3_1 = v8_1;
            int v4_1 = v10_4;
            int v6_0 = v12_0;
            boolean v5_2 = v13_3;
            kotlin.jvm.functions.Function1 v7_1 = v15_0;
            kotlin.jvm.functions.Function0 v8_0 = p30;
        } else {
            if (v6_6 != 0) {
                v8_1 = androidx.compose.ui.Modifier.Companion;
            }
            int v9_0;
            kotlin.jvm.functions.Function1 v0_4 = 0;
            if (v9_4 == 0) {
                v9_0 = v10_4;
            } else {
                v9_0 = 0;
            }
            int v6_1;
            if (v11_6 == 0) {
                v6_1 = v13_3;
            } else {
                v6_1 = 0;
            }
            if (v14_4 != 0) {
                v12_0 = 1;
            }
            kotlin.jvm.functions.Function0 v10_0;
            if (v16_6 == 0) {
                v10_0 = v15_0;
            } else {
                v10_0 = com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialMomentsCard$1.a;
            }
            if (v3_0 == null) {
                v0_4 = p30;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1150321618, v5_0, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsCard (MaterialCard.kt:368)");
            }
            com.yunke.helper.compose.theme.AppDimensions v13_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v16_0 = v13_1;
            int v22_0 = v16_0;
            String v2_6 = (v5_0 << 12);
            boolean v5_7 = v12_0;
            v19_2 = v4_0;
            kotlin.jvm.functions.Function1 v0_8 = v10_0;
            kotlin.jvm.functions.Function0 v10_1 = v0_4;
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardShell-72OplKs(p23.m(), p23.i(), 0, v5_7, v6_1, p24, v8_1, v9_0, v10_1, v13_1.Ob(), v16_0.fc(), v16_0.ec(), v22_0.Qb(), v22_0.Pb(), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4_0, -1108289893, 1, new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialMomentsCard$2(p23, v10_0, v5_0)), v19_2, ((((((((v5_0 >> 6) & 7168) | 805306752) | (v5_0 & v31_1)) | (v2_6 & v18_1)) | (v2_6 & 3670016)) | (v2_6 & 29360128)) | ((v5_0 << 3) & 234881024)), 28086, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_0 = v5_7;
            v5_2 = v6_1;
            v7_1 = v0_8;
            v3_1 = v8_1;
            v4_1 = v9_0;
            v8_0 = v10_1;
        }
        float v11_3 = v19_2.endRestartGroup();
        if (v11_3 != 0) {
            v11_3.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialMomentsCard$3(p23, p24, v3_1, v4_1, v5_2, v6_0, v7_1, v8_0, p32, p33));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialMomentsCardPreview(androidx.compose.runtime.Composer p20, int p21)
    {
        androidx.compose.runtime.Composer v10 = p20.startRestartGroup(-2041113360);
        if ((p21 == 0) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2041113360, p21, -1, "com.yunke.helper.ui.newMain.material.components.MaterialMomentsCardPreview (MaterialCard.kt:584)");
            }
            boolean v1_2 = new java.util.ArrayList(3);
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialMomentsCardPreview$2 v3_1 = 0;
            while (v3_1 < 3) {
                v1_2.add(new com.yunke.helper.ui.newMain.material.model.MaterialMediaUiModel(0, 1, 0));
                v3_1++;
            }
            com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel v2_4 = new com.yunke.helper.ui.newMain.material.model.MaterialMomentsUiModel;
            v2_4("Q4 促销朋友圈图文", com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, "10-09", "国庆活动开始啦：全场满 10,000 减 1,500，老客户额外 95 折，活动到 10 月 8 日截止。转发给客户或自己发朋友圈都可以～", v1_2, 0, 32, 0);
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialMomentsCard(v2_4, com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialMomentsCardPreview$2.a, 0, com.yunke.helper.ui.newMain.material.model.MaterialSource.a, 0, 0, 0, 0, v10, 3120, 244);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v10.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialMomentsCardPreview$3(p21));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialPostedRow(String p28, androidx.compose.runtime.Composer p29, int p30)
    {
        int v4_4;
        String v3_4 = p29.startRestartGroup(335011701);
        if ((p30 & 14) != 0) {
            v4_4 = p30;
        } else {
            int v4_1;
            if (!v3_4.changed(p28)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_4 = (v4_1 | p30);
        }
        if (((v4_4 & 11) == 2) && (v3_4.getSkipping())) {
            v3_4.skipToGroupEnd();
            com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialPostedRow$2 v24 = v3_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(335011701, p30, -1, "com.yunke.helper.ui.newMain.material.components.MaterialPostedRow (MaterialCard.kt:412)");
            }
            boolean v2_18 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            int v4_10 = androidx.compose.ui.Modifier.Companion;
            long v5_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v6_2 = com.yunke.helper.compose.theme.AppColors.a;
            long v7_4 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(v4_10, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v5_2.Yb())), v6_2.e2(), 0, 2, 0), v5_2.Wb(), v5_2.Xb());
            v3_4.startReplaceableGroup(693286680);
            boolean v2_19 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_18, v3_4, 48);
            v3_4.startReplaceableGroup(-1323940314);
            int v8_9 = ((androidx.compose.ui.unit.Density) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_7 = ((androidx.compose.ui.unit.LayoutDirection) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v12_2 = v11_2.getConstructor();
            long v7_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_4);
            if (v3_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_4.startReusableNode();
            if (!v3_4.getInserting()) {
                v3_4.useNode();
            } else {
                v3_4.createNode(v12_2);
            }
            v3_4.disableReusing();
            long v12_3 = androidx.compose.runtime.Updater.constructor-impl(v3_4);
            androidx.compose.runtime.Updater.set-impl(v12_3, v2_19, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v8_9, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_7, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v10_4, v11_2.getSetViewConfiguration());
            v3_4.enableReusing();
            v7_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_4)), v3_4, Integer.valueOf(0));
            v3_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_10, v5_2.Ub()), v6_2.f2(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v3_4, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_10, v5_2.Vb()), v3_4, 6);
            boolean v2_12 = new StringBuilder();
            v2_12.append("已发圈 ");
            v2_12.append(p28);
            v24 = v3_4;
            androidx.compose.material3.TextKt.Text--4IGK_g(v2_12.toString(), 0, v6_2.f2(), v5_2.Zb(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, 3456, 0, 131058);
            v24.endReplaceableGroup();
            v24.endNode();
            v24.endReplaceableGroup();
            v24.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_15 = v24.endRestartGroup();
        if (v2_15) {
            v2_15.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialCardKt$MaterialPostedRow$2(p28, p30));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialActionItem(int p0, String p1, androidx.compose.ui.Modifier p2, boolean p3, kotlin.jvm.functions.Function0 p4, androidx.compose.runtime.Composer p5, int p6, int p7)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionItem(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic void access$MaterialActionRow(boolean p0, boolean p1, boolean p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionRow(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$MaterialActionRow$lambda$23$lambda$18(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialActionRow$lambda$23$lambda$18(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialCardEnterprisePreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardEnterprisePreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialCardPersonalPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardPersonalPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialMomentsCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialMomentsCardPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialPostedRow(String p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialPostedRow(p0, p1, p2);
        return;
    }
}
