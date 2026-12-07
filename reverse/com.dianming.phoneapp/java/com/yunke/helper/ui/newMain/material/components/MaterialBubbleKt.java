package com.yunke.helper.ui.newMain.material.components;
public final class MaterialBubbleKt {

    public static final void MaterialBubble(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p17, androidx.compose.ui.Modifier p18, int p19, kotlin.jvm.functions.Function1 p20, androidx.compose.runtime.Composer p21, int p22, int p23)
    {
        String v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "msg");
        androidx.compose.ui.Modifier v3_1 = p21.startRestartGroup(-850045161);
        if ((p23 & 1) == 0) {
            if ((p22 & 14) != 0) {
                v2_2 = p22;
            } else {
                String v2_4;
                if (!v3_1.changed(p17)) {
                    v2_4 = 2;
                } else {
                    v2_4 = 4;
                }
                v2_2 = (v2_4 | p22);
            }
        } else {
            v2_2 = (p22 | 6);
        }
        int v8_1;
        androidx.compose.ui.graphics.painter.Painter v7_0 = (p23 & 2);
        if (v7_0 == null) {
            if ((p22 & 112) != 0) {
                v8_1 = p18;
            } else {
                androidx.compose.ui.Modifier v9_1;
                v8_1 = p18;
                if (!v3_1.changed(p18)) {
                    v9_1 = 16;
                } else {
                    v9_1 = 32;
                }
                v2_2 |= v9_1;
            }
        } else {
            v2_2 |= 48;
        }
        androidx.compose.ui.Modifier v9_4;
        if ((p22 & 896) != 0) {
            v9_4 = p19;
        } else {
            int v10_9;
            if ((p23 & 4) != 0) {
                v9_4 = p19;
                v10_9 = 128;
            } else {
                v9_4 = p19;
                if (!v3_1.changed(p19)) {
                } else {
                    v10_9 = 256;
                }
            }
            v2_2 |= v10_9;
        }
        int v11_2;
        int v10_10 = (p23 & 8);
        if (v10_10 == 0) {
            if ((p22 & 7168) != 0) {
                v11_2 = p20;
            } else {
                String v12_9;
                v11_2 = p20;
                if (!v3_1.changedInstance(p20)) {
                    v12_9 = 1024;
                } else {
                    v12_9 = 2048;
                }
                v2_2 |= v12_9;
            }
        } else {
            v2_2 |= 3072;
        }
        if (((v2_2 & 5851) == 1170) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
            int v14_4 = v3_1;
            String v2_27 = v8_1;
            androidx.compose.ui.Modifier v3_0 = v9_4;
            androidx.compose.ui.Modifier$Companion v4_23 = v11_2;
        } else {
            androidx.compose.ui.graphics.painter.Painter v7_4;
            int v8_3;
            v3_1.startDefaults();
            if (((p22 & 1) != 0) && (!v3_1.getDefaultsInvalid())) {
                v3_1.skipToGroupEnd();
                if ((p23 & 4) != 0) {
                    v2_2 &= -897;
                }
                v7_4 = v8_1;
                v8_3 = v9_4;
            } else {
                if (v7_0 == null) {
                    v7_4 = v8_1;
                } else {
                    v7_4 = androidx.compose.ui.Modifier.Companion;
                }
                if ((p23 & 4) != 0) {
                    v2_2 &= -897;
                    v9_4 = 2131231988;
                }
                v8_3 = v9_4;
                if (v10_10 != 0) {
                    v11_2 = 0;
                }
            }
            androidx.compose.ui.Modifier v9_6 = v2_2;
            v3_1.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-850045161, v9_6, -1, "com.yunke.helper.ui.newMain.material.components.MaterialBubble (MaterialBubble.kt:129)");
            }
            androidx.compose.ui.Modifier v1_1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_4, 0, 1, 0);
            int v10_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getEnd();
            String v12_1 = androidx.compose.ui.Alignment.Companion.getTop();
            v3_1.startReplaceableGroup(693286680);
            int v10_3 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v10_2, v12_1, v3_1, 54);
            v3_1.startReplaceableGroup(-1323940314);
            String v12_5 = ((androidx.compose.ui.unit.Density) v3_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_4 = ((androidx.compose.ui.unit.LayoutDirection) v3_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_2 = ((androidx.compose.ui.platform.ViewConfiguration) v3_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v5_0 = v15_0.getConstructor();
            androidx.compose.ui.Modifier v1_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
            if (v3_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_1.startReusableNode();
            if (!v3_1.getInserting()) {
                v3_1.useNode();
            } else {
                v3_1.createNode(v5_0);
            }
            int v0_1;
            v3_1.disableReusing();
            int v5_1 = androidx.compose.runtime.Updater.constructor-impl(v3_1);
            androidx.compose.runtime.Updater.set-impl(v5_1, v10_3, v15_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_1, v12_5, v15_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_1, v13_4, v15_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_1, v14_2, v15_0.getSetViewConfiguration());
            v3_1.enableReusing();
            v1_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_1)), v3_1, Integer.valueOf(0));
            v3_1.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v1_4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            androidx.compose.ui.Modifier$Companion v4_8 = com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$WhenMappings.a[p17.p().ordinal()];
            if (v4_8 == 1) {
                v0_1 = v11_2;
                v3_1.startReplaceableGroup(-34490600);
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialTextBubble(p17.o(), v1_4.weight(androidx.compose.ui.Modifier.Companion, 1065353216, 0), v3_1, 0, 0);
                v3_1.endReplaceableGroup();
            } else {
                if (v4_8 == 2) {
                    v3_1.startReplaceableGroup(-34490499);
                    androidx.compose.ui.Modifier v1_9 = v11_2;
                    com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialImageBubble(p17, v1_9, v1_4.weight(androidx.compose.ui.Modifier.Companion, 1065353216, 0), v3_1, ((v9_6 & 14) | ((v9_6 >> 6) & 112)), 0);
                    v0_1 = v1_9;
                    v3_1.endReplaceableGroup();
                } else {
                    if (v4_8 == 3) {
                        v3_1.startReplaceableGroup(-34490388);
                        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialVideoBubble(p17, v11_2, v1_4.weight(androidx.compose.ui.Modifier.Companion, 1065353216, 0), v3_1, (((v9_6 >> 6) & 112) | (v9_6 & 14)), 0);
                        v3_1.endReplaceableGroup();
                    } else {
                        if (v4_8 == 4) {
                            v3_1.startReplaceableGroup(-34490278);
                            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialFileBubble(p17, v1_4.weight(androidx.compose.ui.Modifier.Companion, 1065353216, 0), v3_1, (v9_6 & 14), 0);
                            v3_1.endReplaceableGroup();
                        } else {
                            if (v4_8 == 5) {
                                String v2_22;
                                v3_1.startReplaceableGroup(-34490049);
                                if (p17.j().length() != 0) {
                                    String v2_21 = p17.j();
                                    androidx.compose.ui.Modifier$Companion v4_15 = new StringBuilder();
                                    v4_15.append("[语音] ");
                                    v4_15.append(v2_21);
                                    v2_22 = v4_15.toString();
                                } else {
                                    v2_22 = "[语音]";
                                }
                                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialTextBubble(v2_22, v1_4.weight(androidx.compose.ui.Modifier.Companion, 1065353216, 0), v3_1, 0, 0);
                                v3_1.endReplaceableGroup();
                            } else {
                                v3_1.startReplaceableGroup(-34489863);
                                v3_1.endReplaceableGroup();
                            }
                        }
                    }
                    v0_1 = v11_2;
                }
            }
            androidx.compose.ui.Modifier v1_15 = androidx.compose.ui.Modifier.Companion;
            String v2_23 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v1_15, v2_23.Q8()), v3_1, 6);
            String v2_26 = v8_3;
            androidx.compose.ui.Modifier v1_18 = v7_4;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(v8_3, v3_1, ((v9_6 >> 6) & 14)), 0, androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v1_15, v2_23.P8()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), 0, 0, 0, 0, v3_1, 56, 120);
            v3_1.endReplaceableGroup();
            v3_1.endNode();
            v3_1.endReplaceableGroup();
            v3_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_23 = v0_1;
            v14_4 = v3_1;
            v3_0 = v2_26;
            v2_27 = v1_18;
        }
        androidx.compose.ui.graphics.painter.Painter v7_2 = v14_4.endRestartGroup();
        if (v7_2 != null) {
            v7_2.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialBubble$2(p17, v2_27, v3_0, v4_23, p22, p23));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialBubbleList(java.util.List p22, androidx.compose.ui.Modifier p23, int p24, kotlin.jvm.functions.Function1 p25, kotlin.jvm.functions.Function1 p26, Integer p27, kotlin.jvm.functions.Function3 p28, androidx.compose.runtime.Composer p29, int p30, int p31)
    {
        Integer v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "messages");
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialBubbleList$2 v1_3 = p29.startRestartGroup(-790526065);
        if ((p31 & 2) == 0) {
            v3_0 = p23;
        } else {
            v3_0 = androidx.compose.ui.Modifier.Companion;
        }
        int v9;
        kotlin.jvm.functions.Function1 v5_1;
        int v4_1;
        if ((p31 & 4) == 0) {
            v9 = p30;
            v4_1 = p24;
            v5_1 = p30;
        } else {
            v9 = p30;
            v5_1 = (p30 & -897);
            v4_1 = 2131231988;
        }
        kotlin.jvm.functions.Function3 v6_3;
        if ((p31 & 8) == 0) {
            v6_3 = p25;
        } else {
            v6_3 = 0;
        }
        kotlin.jvm.functions.Function3 v8_2;
        if ((p31 & 16) == 0) {
            v8_2 = p26;
        } else {
            v8_2 = 0;
        }
        int v10_2;
        if ((p31 & 32) == 0) {
            v10_2 = p27;
        } else {
            v10_2 = 0;
        }
        kotlin.jvm.functions.Function3 v11_1;
        if ((p31 & 64) == 0) {
            v11_1 = p28;
        } else {
            v11_1 = 0;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-790526065, v5_1, -1, "com.yunke.helper.ui.newMain.material.components.MaterialBubbleList (MaterialBubble.kt:84)");
        }
        int v0_19 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.W8());
        v1_3.startReplaceableGroup(-483455358);
        int v0_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v0_19, androidx.compose.ui.Alignment.Companion.getStart(), v1_3, 6);
        v1_3.startReplaceableGroup(-1323940314);
        int v14_3 = ((androidx.compose.ui.unit.Density) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.layout.MeasurePolicy v15_13 = ((androidx.compose.ui.unit.LayoutDirection) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v12_12 = ((androidx.compose.ui.platform.ViewConfiguration) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v16 = androidx.compose.ui.node.ComposeUiNode.Companion;
        com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v13_5 = v16.getConstructor();
        Integer v7_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_0);
        if (v1_3.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v1_3.startReusableNode();
        if (!v1_3.getInserting()) {
            v1_3.useNode();
        } else {
            v1_3.createNode(v13_5);
        }
        v1_3.disableReusing();
        com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v13_6 = androidx.compose.runtime.Updater.constructor-impl(v1_3);
        androidx.compose.runtime.Updater.set-impl(v13_6, v0_20, v16.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v13_6, v14_3, v16.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v13_6, v15_13, v16.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v13_6, v12_12, v16.getSetViewConfiguration());
        v1_3.enableReusing();
        Integer v2_1 = 0;
        v7_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_3)), v1_3, Integer.valueOf(0));
        v1_3.startReplaceableGroup(2058660585);
        v1_3.startReplaceableGroup(-1898627220);
        Integer v7_1 = p22.iterator();
        int v12_1 = 0;
        while (v7_1.hasNext()) {
            com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v13_1 = v7_1.next();
            int v14_0 = (v12_1 + 1);
            if (v12_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            Integer v7_4;
            int v17_0;
            int v18_1;
            kotlin.jvm.functions.Function1 v20_0;
            com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v13_2 = ((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v13_1);
            if (v8_2 == null) {
                v17_0 = v2_1;
                v18_1 = v3_0;
                v20_0 = v7_1;
                v7_4 = v6_3;
                v1_3.startReplaceableGroup(917986467);
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubble(v13_2, 0, v4_1, v7_4, v1_3, (v5_1 & 8064), 2);
                v1_3.endReplaceableGroup();
            } else {
                v1_3.startReplaceableGroup(917985908);
                v18_1 = v3_0;
                int v0_9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
                Integer v2_6 = Integer.valueOf(v12_1);
                v1_3.startReplaceableGroup(511388516);
                Integer v2_8 = (v1_3.changed(v2_6) | v1_3.changed(v8_2));
                androidx.compose.ui.layout.MeasurePolicy v15_4 = v1_3.rememberedValue();
                if ((v2_8 != null) || (v15_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v15_4 = new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialBubbleList$1$1$1$1(v8_2, v12_1);
                    v1_3.updateRememberedValue(v15_4);
                }
                v1_3.endReplaceableGroup();
                int v0_10 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v0_9, ((kotlin.jvm.functions.Function0) v15_4), v1_3, 6);
                v1_3.startReplaceableGroup(733328855);
                androidx.compose.ui.layout.MeasurePolicy v15_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v1_3, 0);
                v1_3.startReplaceableGroup(-1323940314);
                Integer v2_16 = ((androidx.compose.ui.unit.Density) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                Integer v3_6 = ((androidx.compose.ui.unit.LayoutDirection) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v23_2 = v0_10;
                int v0_13 = ((androidx.compose.ui.platform.ViewConfiguration) v1_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                androidx.compose.ui.node.ComposeUiNode$Companion v19 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v24_2 = v4_1;
                int v4_3 = v19.getConstructor();
                int v25_2 = v6_3;
                kotlin.jvm.functions.Function3 v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v23_2);
                if (v1_3.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v1_3.startReusableNode();
                if (!v1_3.getInserting()) {
                    v1_3.useNode();
                } else {
                    v1_3.createNode(v4_3);
                }
                v1_3.disableReusing();
                int v4_4 = androidx.compose.runtime.Updater.constructor-impl(v1_3);
                v20_0 = v7_1;
                androidx.compose.runtime.Updater.set-impl(v4_4, v15_10, v19.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v4_4, v2_16, v19.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v4_4, v3_6, v19.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v4_4, v0_13, v19.getSetViewConfiguration());
                v1_3.enableReusing();
                v17_0 = 0;
                v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_3)), v1_3, Integer.valueOf(0));
                v1_3.startReplaceableGroup(2058660585);
                Integer v26_2 = v25_2;
                int v25_3 = v24_2;
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubble(v13_2, 0, v25_3, v26_2, v1_3, (v5_1 & 8064), 2);
                v4_1 = v25_3;
                v7_4 = v26_2;
                v1_3.startReplaceableGroup(917986292);
                if ((v10_2 != 0) && ((v10_2.intValue() == v12_1) && (v11_1 != null))) {
                    v11_1.invoke(Integer.valueOf(v12_1), v1_3, Integer.valueOf(((v5_1 >> 15) & 112)));
                }
                v1_3.endReplaceableGroup();
                v1_3.endReplaceableGroup();
                v1_3.endNode();
                v1_3.endReplaceableGroup();
                v1_3.endReplaceableGroup();
                v1_3.endReplaceableGroup();
            }
            v6_3 = v7_4;
            v12_1 = v14_0;
            v2_1 = v17_0;
            v3_0 = v18_1;
            v7_1 = v20_0;
        }
        int v18_0 = v3_0;
        Integer v7_2 = v6_3;
        v1_3.endReplaceableGroup();
        v1_3.endReplaceableGroup();
        v1_3.endNode();
        v1_3.endReplaceableGroup();
        v1_3.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        int v0_7 = v1_3.endRestartGroup();
        if (v0_7 != 0) {
            v0_7.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialBubbleList$2(p22, v18_0, v4_1, v7_2, v8_2, v10_2, v11_1, v9, p31));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialBubblePreview(androidx.compose.runtime.Composer p24, int p25)
    {
        androidx.compose.runtime.Composer v9 = p24.startRestartGroup(1656213095);
        if ((p25 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1656213095, p25, -1, "com.yunke.helper.ui.newMain.material.components.MaterialBubblePreview (MaterialBubble.kt:380)");
            }
            com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v14_1 = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f;
            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubbleList(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel[] {new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, "有的，这个面膜试用反馈特别好，您直接点击链接购买，商城满 50 元就有优惠券点击链接直接下单有减免", 0, 0, 0, 0, 0, 124, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d, 0, 0, 0, 0, 0, 0, 126, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e, 0, 0, 0, 0, 0, 0, 126, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v14_1, 0, 0, "文件名称文件名文文件.ppt", "7.33MB", 0, 0, 102, 0), new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(v14_1, 0, 0, "产品说明文档.docx", "1.2MB", 0, 0, 102, 0)})), androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12))), 0, 0, 0, 0, 0, v9, 54, 124);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v9.endRestartGroup();
        if (v1_5 != null) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialBubblePreview$1(p25));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialFileBubble(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p62, androidx.compose.ui.Modifier p63, androidx.compose.runtime.Composer p64, int p65, int p66)
    {
        String v4_0;
        int v11_3 = p64.startRestartGroup(717818883);
        if ((p66 & 1) == 0) {
            if ((p65 & 14) != 0) {
                v4_0 = p65;
            } else {
                String v4_4;
                if (!v11_3.changed(p62)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_0 = (v4_4 | p65);
            }
        } else {
            v4_0 = (p65 | 6);
        }
        androidx.compose.ui.Modifier v6_6;
        int v5_10 = (p66 & 2);
        if (v5_10 == 0) {
            if ((p65 & 112) != 0) {
                v6_6 = p63;
            } else {
                androidx.compose.ui.platform.ViewConfiguration v7_6;
                v6_6 = p63;
                if (!v11_3.changed(p63)) {
                    v7_6 = 16;
                } else {
                    v7_6 = 32;
                }
                v4_0 |= v7_6;
            }
        } else {
            v4_0 |= 48;
        }
        if (((v4_0 & 91) == 18) && (v11_3.getSkipping())) {
            v11_3.skipToGroupEnd();
            int v25_1 = v11_3;
        } else {
            int v14_2;
            if (v5_10 == 0) {
                v14_2 = v6_6;
            } else {
                v14_2 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(717818883, p65, -1, "com.yunke.helper.ui.newMain.material.components.MaterialFileBubble (MaterialBubble.kt:294)");
            }
            androidx.compose.ui.Modifier v3_17 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
            String v4_34 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v14_2, v3_17.V8(), v3_17.R8()), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v3_17.Mb())), v29.v1(), 0, 2, 0), v3_17.Z8(), 0, 0, 0, 14, 0);
            int v15_4 = androidx.compose.ui.Alignment.Companion;
            int v5_18 = v15_4.getCenterVertically();
            v11_3.startReplaceableGroup(693286680);
            int v16_4 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v5_19 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_4.getStart(), v5_18, v11_3, 48);
            v11_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v7_12 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_1 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function3 v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v17_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_0 = v17_0.getConstructor();
            String v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_34);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v10_0);
            }
            v11_3.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_19, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_12, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_1, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v9_2, v17_0.getSetViewConfiguration());
            v11_3.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            long v8_3 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v18_1 = v14_2;
            com.yunke.helper.compose.theme.AppDimensions v63_2 = v3_17;
            androidx.compose.ui.Modifier v64_1 = v15_4;
            int v15_0 = v8_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.fileIconRes(p62.k()), v11_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_3, v3_17.S8()), 0, 0, 0, 0, v11_3, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v15_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 9))), v11_3, 6);
            v11_3.startReplaceableGroup(-483455358);
            String v4_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v16_4.getTop(), v64_1.getStart(), v11_3, 0);
            v11_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v3_3 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v6_4 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v8_5 = v17_0.getConstructor();
            kotlin.jvm.functions.Function3 v9_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v15_0);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v8_5);
            }
            v11_3.disableReusing();
            long v8_6 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v8_6, v4_12, v17_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_6, v3_3, v17_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_6, v6_4, v17_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_6, v7_4, v17_0.getSetViewConfiguration());
            v11_3.enableReusing();
            v9_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            int v25_0 = v11_3;
            androidx.compose.ui.Modifier v64_2 = v18_1;
            androidx.compose.ui.Modifier v3_13 = v15_0;
            androidx.compose.material.TextKt.Text--4IGK_g(p62.k(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(v29.y1(), v63_2.T8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0), v25_0, 0, 3120, 55294);
            int v11_1 = v25_0;
            v11_1.startReplaceableGroup(-1888606892);
            if (p62.l().length() <= 0) {
                v25_1 = v11_1;
            } else {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_13, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3))), v11_1, 6);
                v25_1 = v11_1;
                androidx.compose.material.TextKt.Text--4IGK_g(p62.l(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v29.w1(), v63_2.U8(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932156, 0), v25_1, 0, 0, 65534);
            }
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v6_6 = v64_2;
        }
        boolean v0_5 = v25_1.endRestartGroup();
        if (v0_5) {
            v0_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialFileBubble$2(p62, v6_6, p65, p66));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialImageBubble(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p19, kotlin.jvm.functions.Function1 p20, androidx.compose.ui.Modifier p21, androidx.compose.runtime.Composer p22, int p23, int p24)
    {
        kotlin.jvm.functions.Function1 v2_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "msg");
        androidx.compose.runtime.Composer v8 = p22.startRestartGroup(628238763);
        if ((p24 & 1) == 0) {
            if ((p23 & 14) != 0) {
                v2_5 = p23;
            } else {
                kotlin.jvm.functions.Function1 v2_10;
                if (!v8.changed(p19)) {
                    v2_10 = 2;
                } else {
                    v2_10 = 4;
                }
                v2_5 = (v2_10 | p23);
            }
        } else {
            v2_5 = (p23 | 6);
        }
        String v5_4;
        androidx.compose.ui.Modifier v3_0 = (p24 & 2);
        if (v3_0 == null) {
            if ((p23 & 112) != 0) {
                v5_4 = p20;
            } else {
                androidx.compose.ui.Modifier v6_8;
                v5_4 = p20;
                if (!v8.changedInstance(p20)) {
                    v6_8 = 16;
                } else {
                    v6_8 = 32;
                }
                v2_5 |= v6_8;
            }
        } else {
            v2_5 |= 48;
        }
        int v7_5;
        androidx.compose.ui.Modifier v6_9 = (p24 & 4);
        if (v6_9 == null) {
            if ((p23 & 896) != 0) {
                v7_5 = p21;
            } else {
                int v9_5;
                v7_5 = p21;
                if (!v8.changed(p21)) {
                    v9_5 = 128;
                } else {
                    v9_5 = 256;
                }
                v2_5 |= v9_5;
            }
        } else {
            v2_5 |= 384;
        }
        if (((v2_5 & 731) == 146) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v2_20 = v5_4;
            androidx.compose.ui.Modifier v3_1 = v7_5;
        } else {
            androidx.compose.ui.Modifier v3_2;
            int v9_8 = 0;
            if (v3_0 == null) {
                v3_2 = v5_4;
            } else {
                v3_2 = 0;
            }
            androidx.compose.ui.Modifier v11;
            if (v6_9 == null) {
                v11 = v7_5;
            } else {
                v11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(628238763, v2_5, -1, "com.yunke.helper.ui.newMain.material.components.MaterialImageBubble (MaterialBubble.kt:200)");
            }
            boolean v0_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function1 v2_23 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_9.Mb());
            v8.startReplaceableGroup(511388516);
            String v5_10 = (v8.changed(p19) | v8.changed(v3_2));
            androidx.compose.ui.Modifier v6_12 = v8.rememberedValue();
            if ((v5_10 != null) || (v6_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                if (v3_2 != null) {
                    v9_8 = new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialImageBubble$onClick$1$1(v3_2, p19);
                }
                v8.updateRememberedValue(v9_8);
                v6_12 = v9_8;
            }
            v8.endReplaceableGroup();
            int v16_2 = ((kotlin.jvm.functions.Function0) v6_12);
            androidx.compose.ui.Modifier v12_0 = androidx.compose.ui.draw.ClipKt.clip(v11, v2_23);
            if (v16_2 != 0) {
                v12_0 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v12_0, 0, 0, 0, v16_2, 7, 0);
            }
            v8.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function1 v2_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v8, 0);
            v8.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_3 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_1 = v10_0.getConstructor();
            androidx.compose.ui.Modifier v12_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_0);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v13_1);
            }
            v8.disableReusing();
            long v13_2 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v13_2, v2_4, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_2, v6_3, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_2, v7_2, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_2, v9_2, v10_0.getSetViewConfiguration());
            v8.enableReusing();
            v12_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            if (p19.m().length() <= 0) {
                v8.startReplaceableGroup(711783363);
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, v0_9.X8()), com.yunke.helper.compose.theme.AppColors.a.b2(), 0, 2, 0), v8, 0);
                v8.endReplaceableGroup();
            } else {
                v8.startReplaceableGroup(711783184);
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialNetImage(p19.m(), androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, v0_9.X8()), 0, v8, 48, 4);
                v8.endReplaceableGroup();
            }
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_20 = v3_2;
            v3_1 = v11;
        }
        androidx.compose.ui.Modifier v6_6 = v8.endRestartGroup();
        if (v6_6 != null) {
            v6_6.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialImageBubble$3(p19, v2_20, v3_1, p23, p24));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialNetImage(String p11, androidx.compose.ui.Modifier p12, int p13, androidx.compose.runtime.Composer p14, int p15, int p16)
    {
        int v14_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "url");
        androidx.compose.runtime.Composer v4 = p14.startRestartGroup(1749168230);
        if ((p16 & 1) == 0) {
            if ((p15 & 14) != 0) {
                v14_3 = p15;
            } else {
                int v14_2;
                if (!v4.changed(p11)) {
                    v14_2 = 2;
                } else {
                    v14_2 = 4;
                }
                v14_3 = (v14_2 | p15);
            }
        } else {
            v14_3 = (p15 | 6);
        }
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$1 v1_0 = (p16 & 2);
        if (v1_0 == null) {
            if ((p15 & 112) == 0) {
                androidx.compose.runtime.ScopeUpdateScope v2_2;
                if (!v4.changed(p12)) {
                    v2_2 = 16;
                } else {
                    v2_2 = 32;
                }
                v14_3 |= v2_2;
            }
        } else {
            v14_3 |= 48;
        }
        if ((p15 & 896) == 0) {
            if (((p16 & 4) != 0) || (!v4.changed(p13))) {
                androidx.compose.runtime.ScopeUpdateScope v2_6 = 128;
            } else {
                v2_6 = 256;
            }
            v14_3 |= v2_6;
        }
        if (((v14_3 & 731) == 146) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v7 = p12;
        } else {
            v4.startDefaults();
            if (((p15 & 1) != 0) && (!v4.getDefaultsInvalid())) {
                v4.skipToGroupEnd();
                if ((p16 & 4) != 0) {
                    v14_3 &= -897;
                }
            } else {
                if (v1_0 != null) {
                    p12 = androidx.compose.ui.Modifier.Companion;
                }
                if ((p16 & 4) != 0) {
                    v14_3 &= -897;
                    p13 = 2131231034;
                }
            }
            v4.endDefaults();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1749168230, v14_3, -1, "com.yunke.helper.ui.newMain.material.components.MaterialNetImage (MaterialBubble.kt:349)");
            }
            boolean v12_4 = Integer.valueOf(p13);
            v4.startReplaceableGroup(511388516);
            boolean v12_6 = (v4.changed(v12_4) | v4.changed(p11));
            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$2$1 v0_4 = v4.rememberedValue();
            if ((v12_6) || (v0_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_4 = new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$2$1(p11, p13);
                v4.updateRememberedValue(v0_4);
            }
            v4.endReplaceableGroup();
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$1.a, p12, ((kotlin.jvm.functions.Function1) v0_4), v4, ((v14_3 & 112) | 6), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v7 = p12;
        }
        boolean v12_1 = v4.endRestartGroup();
        if (v12_1) {
            v12_1.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialNetImage$3(p11, v7, p13, p15, p16));
            return;
        } else {
            return;
        }
    }

    private static final void MaterialTextBubble(String p39, androidx.compose.ui.Modifier p40, androidx.compose.runtime.Composer p41, int p42, int p43)
    {
        int v3_2;
        long v2_4 = p41.startRestartGroup(-1238794786);
        if ((p43 & 1) == 0) {
            if ((p42 & 14) != 0) {
                v3_2 = p42;
            } else {
                int v3_1;
                if (!v2_4.changed(p39)) {
                    v3_1 = 2;
                } else {
                    v3_1 = 4;
                }
                v3_2 = (p42 | v3_1);
            }
        } else {
            v3_2 = (p42 | 6);
        }
        int v5_1;
        long v4_0 = (p43 & 2);
        if (v4_0 == 0) {
            if ((p42 & 112) != 0) {
                v5_1 = p40;
            } else {
                int v6_5;
                v5_1 = p40;
                if (!v2_4.changed(p40)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v3_2 |= v6_5;
            }
        } else {
            v3_2 |= 48;
        }
        if (((v3_2 & 91) == 18) && (v2_4.getSkipping())) {
            v2_4.skipToGroupEnd();
            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialTextBubble$2 v21_1 = v2_4;
        } else {
            long v4_3;
            if (v4_0 == 0) {
                v4_3 = v5_1;
            } else {
                v4_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1238794786, v3_2, -1, "com.yunke.helper.ui.newMain.material.components.MaterialTextBubble (MaterialBubble.kt:167)");
            }
            boolean v1_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_6 = com.yunke.helper.compose.theme.AppColors.a;
            int v6_13 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.widthIn-VpY3zN4$default(v4_3, 0, v1_6.Y8(), 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v1_6.c9())), v5_6.x1(), 0, 2, 0), v1_6.Z8(), v1_6.a9());
            v2_4.startReplaceableGroup(733328855);
            int v7_14 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v2_4, 0);
            v2_4.startReplaceableGroup(-1323940314);
            long v9_7 = ((androidx.compose.ui.unit.Density) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_5 = ((androidx.compose.ui.unit.LayoutDirection) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_5 = ((androidx.compose.ui.platform.ViewConfiguration) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_0 = v12_0.getConstructor();
            int v6_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_13);
            if (v2_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_4.startReusableNode();
            if (!v2_4.getInserting()) {
                v2_4.useNode();
            } else {
                v2_4.createNode(v13_0);
            }
            v2_4.disableReusing();
            long v13_1 = androidx.compose.runtime.Updater.constructor-impl(v2_4);
            androidx.compose.runtime.Updater.set-impl(v13_1, v7_14, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_7, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_5, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_5, v12_0.getSetViewConfiguration());
            v2_4.enableReusing();
            v6_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_4)), v2_4, Integer.valueOf(0));
            v2_4.startReplaceableGroup(2058660585);
            v21_1 = v2_4;
            int v25 = v4_3;
            androidx.compose.material.TextKt.Text--4IGK_g(p39, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v5_6.y1(), v1_6.d9(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v1_6.e9(), 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3866620, 0), v21_1, (v3_2 & 14), 0, 65534);
            v21_1.endReplaceableGroup();
            v21_1.endNode();
            v21_1.endReplaceableGroup();
            v21_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_1 = v25;
        }
        boolean v1_5 = v21_1.endRestartGroup();
        if (v1_5) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialTextBubble$2(p39, v5_1, p42, p43));
            return;
        } else {
            return;
        }
    }

    public static final void MaterialVideoBubble(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p24, kotlin.jvm.functions.Function1 p25, androidx.compose.ui.Modifier p26, androidx.compose.runtime.Composer p27, int p28, int p29)
    {
        kotlin.jvm.functions.Function1 v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "msg");
        androidx.compose.runtime.Composer v8 = p27.startRestartGroup(-1677187893);
        if ((p29 & 1) == 0) {
            if ((p28 & 14) != 0) {
                v2_2 = p28;
            } else {
                kotlin.jvm.functions.Function1 v2_6;
                if (!v8.changed(p24)) {
                    v2_6 = 2;
                } else {
                    v2_6 = 4;
                }
                v2_2 = (v2_6 | p28);
            }
        } else {
            v2_2 = (p28 | 6);
        }
        androidx.compose.ui.Modifier v6_9;
        String v5_11 = (p29 & 2);
        if (v5_11 == null) {
            if ((p28 & 112) != 0) {
                v6_9 = p25;
            } else {
                int v7_7;
                v6_9 = p25;
                if (!v8.changedInstance(p25)) {
                    v7_7 = 16;
                } else {
                    v7_7 = 32;
                }
                v2_2 |= v7_7;
            }
        } else {
            v2_2 |= 48;
        }
        int v9_6;
        int v7_8 = (p29 & 4);
        if (v7_8 == 0) {
            if ((p28 & 896) != 0) {
                v9_6 = p26;
            } else {
                int v10_3;
                v9_6 = p26;
                if (!v8.changed(p26)) {
                    v10_3 = 128;
                } else {
                    v10_3 = 256;
                }
                v2_2 |= v10_3;
            }
        } else {
            v2_2 |= 384;
        }
        if (((v2_2 & 731) == 146) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
            kotlin.jvm.functions.Function1 v2_8 = v6_9;
            androidx.compose.ui.Modifier v3_6 = v9_6;
        } else {
            kotlin.jvm.functions.Function1 v11_1;
            if (v5_11 == null) {
                v11_1 = v6_9;
            } else {
                v11_1 = 0;
            }
            androidx.compose.ui.Modifier v12;
            if (v7_8 == 0) {
                v12 = v9_6;
            } else {
                v12 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1677187893, v2_2, -1, "com.yunke.helper.ui.newMain.material.components.MaterialVideoBubble (MaterialBubble.kt:243)");
            }
            boolean v0_9 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function1 v2_11 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v0_9.Mb());
            v8.startReplaceableGroup(511388516);
            String v5_18 = (v8.changed(p24) | v8.changed(v11_1));
            androidx.compose.ui.Modifier v6_12 = v8.rememberedValue();
            if ((v5_18 != null) || (v6_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                if (v11_1 == null) {
                    v6_12 = 0;
                } else {
                    v6_12 = new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialVideoBubble$onClick$1$1(v11_1, p24);
                }
                v8.updateRememberedValue(v6_12);
            }
            v8.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v17_1 = ((kotlin.jvm.functions.Function0) v6_12);
            kotlin.jvm.functions.Function3 v13_0 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v12, v0_9.g9(), v0_9.f9()), v2_11), com.yunke.helper.compose.theme.AppColors.a.C2(), 0, 2, 0);
            if (v17_1 != null) {
                v13_0 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v13_0, 0, 0, 0, v17_1, 7, 0);
            }
            v8.startReplaceableGroup(733328855);
            kotlin.jvm.functions.Function1 v2_4 = androidx.compose.ui.Alignment.Companion;
            String v5_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_4.getTopStart(), 0, v8, 0);
            v8.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_3 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v15_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v3_0 = v15_1.getConstructor();
            kotlin.jvm.functions.Function3 v13_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_0);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v3_0);
            }
            v8.disableReusing();
            androidx.compose.ui.Modifier v3_1 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v3_1, v5_2, v15_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_1, v6_3, v15_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_1, v7_2, v15_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_1, v9_2, v15_1.getSetViewConfiguration());
            v8.enableReusing();
            v13_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            v8.startReplaceableGroup(1416395193);
            if (p24.m().length() > 0) {
                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialNetImage(p24.m(), androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.ui.Modifier.Companion, v0_9.g9(), v0_9.f9()), 1071877689, 0, 2, 0), 0, v8, 432, 0);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.PlayButton(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(androidx.compose.ui.Modifier.Companion, v2_4.getCenter()), v8, 0, 0);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v2_8 = v11_1;
            v3_6 = v12;
        }
        androidx.compose.ui.Modifier v6_8 = v8.endRestartGroup();
        if (v6_8 != null) {
            v6_8.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$MaterialVideoBubble$3(p24, v2_8, v3_6, p28, p29));
            return;
        } else {
            return;
        }
    }

    public static final void PlayButton(androidx.compose.ui.Modifier p11, androidx.compose.runtime.Composer p12, int p13, int p14)
    {
        int v2_2;
        androidx.compose.runtime.Composer v8 = p12.startRestartGroup(-2075241455);
        boolean v12_3 = (p14 & 1);
        if (!v12_3) {
            if ((p13 & 14) != 0) {
                v2_2 = p13;
            } else {
                int v2_1;
                if (!v8.changed(p11)) {
                    v2_1 = 2;
                } else {
                    v2_1 = 4;
                }
                v2_2 = (v2_1 | p13);
            }
        } else {
            v2_2 = (p13 | 6);
        }
        if (((v2_2 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (v12_3) {
                p11 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2075241455, p13, -1, "com.yunke.helper.ui.newMain.material.components.PlayButton (MaterialBubble.kt:284)");
            }
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231589, v8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(p11, com.yunke.helper.compose.theme.AppDimensions.a.b9()), 0, 0, 0, 0, v8, 56, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v12_8 = v8.endRestartGroup();
        if (v12_8) {
            v12_8.updateScope(new com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt$PlayButton$1(p11, p13, p14));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$MaterialBubblePreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubblePreview(p0, p1);
        return;
    }

    public static final synthetic void access$MaterialFileBubble(com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialFileBubble(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$MaterialTextBubble(String p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialTextBubble(p0, p1, p2, p3, p4);
        return;
    }

    public static final int fileIconRes(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "fileName");
        int v2_19 = kotlin.text.StringsKt.substringAfterLast(p2, 46, "").toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_19, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        switch (v2_19.hashCode()) {
            case 99640:
                if (v2_19.equals("doc")) {
                    return 2131231772;
                } else {
                }
            case 103649:
                if (v2_19.equals("htm")) {
                    return 2131231773;
                } else {
                }
            case 110834:
                if (v2_19.equals("pdf")) {
                    return 2131231774;
                } else {
                }
            case 111220:
                if (v2_19.equals("ppt")) {
                    return 2131231775;
                } else {
                }
            case 115312:
                if (v2_19.equals("txt")) {
                    return 2131231776;
                } else {
                }
            case 118783:
                if (v2_19.equals("xls")) {
                    return 2131231777;
                } else {
                }
            case 3088960:
                if (v2_19.equals("docx")) {
                    return 2131231772;
                } else {
                }
            case 3213227:
                if (v2_19.equals("html")) {
                    return 2131231773;
                } else {
                }
            case 3447940:
                if (v2_19.equals("pptx")) {
                    return 2131231775;
                } else {
                }
            case 3682393:
                if (v2_19.equals("xlsx")) {
                    return 2131231777;
                } else {
                }
            default:
        }
        return 2131231770;
    }
}
