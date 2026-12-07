package com.yunke.helper.assistreply.screen;
public final class AssistMatchSectionKt {
    private static final int ASSIST_MATCH_ROW_PREVIEW = 3;

    private static final void AssistMatchEntry(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p11, boolean p12, kotlin.jvm.functions.Function0 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        int v1_1;
        androidx.compose.runtime.ScopeUpdateScope v14_2 = p14.startRestartGroup(-1946266696);
        if ((p15 & 14) != 0) {
            v1_1 = p15;
        } else {
            int v1_0;
            if (!v14_2.changed(p11)) {
                v1_0 = 2;
            } else {
                v1_0 = 4;
            }
            v1_1 = (v1_0 | p15);
        }
        if ((p15 & 112) == 0) {
            androidx.compose.runtime.SkippableUpdater v2_4;
            if (!v14_2.changed(p12)) {
                v2_4 = 16;
            } else {
                v2_4 = 32;
            }
            v1_1 |= v2_4;
        }
        if ((p15 & 896) == 0) {
            androidx.compose.runtime.SkippableUpdater v2_7;
            if (!v14_2.changedInstance(p13)) {
                v2_7 = 128;
            } else {
                v2_7 = 256;
            }
            v1_1 |= v2_7;
        }
        if (((v1_1 & 731) == 146) && (v14_2.getSkipping())) {
            v14_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1946266696, v1_1, -1, "com.yunke.helper.assistreply.screen.AssistMatchEntry (AssistMatchSection.kt:112)");
            }
            boolean v0_12 = androidx.compose.animation.AnimationModifierKt.animateContentSize$default(androidx.compose.ui.Modifier.Companion, 0, 0, 3, 0);
            v14_2.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v2_16 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v14_2, 0);
            v14_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v5_3 = ((androidx.compose.ui.unit.Density) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v14_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v8 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v9_0 = v8.getConstructor();
            boolean v0_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_12);
            if (v14_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v14_2.startReusableNode();
            if (!v14_2.getInserting()) {
                v14_2.useNode();
            } else {
                v14_2.createNode(v9_0);
            }
            v14_2.disableReusing();
            androidx.compose.runtime.Composer v9_1 = androidx.compose.runtime.Updater.constructor-impl(v14_2);
            androidx.compose.runtime.Updater.set-impl(v9_1, v2_16, v8.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_3, v8.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v8.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v8.getSetViewConfiguration());
            v14_2.enableReusing();
            v0_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_2)), v14_2, Integer.valueOf(0));
            v14_2.startReplaceableGroup(2058660585);
            if (!p12) {
                v14_2.startReplaceableGroup(459152924);
                com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchRow(p11, p13, v14_2, ((v1_1 & 14) | ((v1_1 >> 3) & 112)));
                v14_2.endReplaceableGroup();
            } else {
                v14_2.startReplaceableGroup(459152839);
                com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchExpandedCard(p11, p13, v14_2, ((v1_1 & 14) | ((v1_1 >> 3) & 112)));
                v14_2.endReplaceableGroup();
            }
            v14_2.endReplaceableGroup();
            v14_2.endNode();
            v14_2.endReplaceableGroup();
            v14_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v14_1 = v14_2.endRestartGroup();
        if (v14_1 != null) {
            v14_1.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$a(p11, p12, p13, p15));
            return;
        } else {
            return;
        }
    }

    private static final void AssistMatchExpandedCard(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p69, kotlin.jvm.functions.Function0 p70, androidx.compose.runtime.Composer p71, int p72)
    {
        androidx.compose.ui.Alignment v4_2;
        androidx.compose.runtime.Composer v11_1 = p71.startRestartGroup(344618799);
        if ((p72 & 14) != 0) {
            v4_2 = p72;
        } else {
            androidx.compose.ui.Alignment v4_1;
            if (!v11_1.changed(p69)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p72);
        }
        if ((p72 & 112) == 0) {
            androidx.compose.foundation.layout.BoxScopeInstance v5_7;
            if (!v11_1.changedInstance(p70)) {
                v5_7 = 16;
            } else {
                v5_7 = 32;
            }
            v4_2 |= v5_7;
        }
        if (((v4_2 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(344618799, v4_2, -1, "com.yunke.helper.assistreply.screen.AssistMatchExpandedCard (AssistMatchSection.kt:192)");
            }
            androidx.compose.ui.Modifier v3_2 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.runtime.Composer v8_16 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0);
            v11_1.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            kotlin.jvm.functions.Function2 v9_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v29.getTopStart(), 0, v11_1, 0);
            v11_1.startReplaceableGroup(-1323940314);
            int v13_10 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel v15_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v30 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_10 = v30.getConstructor();
            androidx.compose.runtime.Composer v8_22 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_16);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v12_10);
            }
            v11_1.disableReusing();
            int v12_11 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v12_11, v9_19, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_11, v13_10, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_11, v15_7, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_11, v14_5, v30.getSetViewConfiguration());
            v11_1.enableReusing();
            v8_22.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelTokens v31 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            androidx.compose.runtime.Composer v8_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), v31.m(), 0, 2, 0);
            v11_1.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v32 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function2 v9_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v32.getTop(), v29.getStart(), v11_1, 0);
            v11_1.startReplaceableGroup(-1323940314);
            boolean v10_5 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.foundation.layout.BoxScopeInstance v5_0 = v30.getConstructor();
            androidx.compose.runtime.Composer v8_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_1);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v5_0);
            }
            v11_1.disableReusing();
            androidx.compose.foundation.layout.BoxScopeInstance v5_2 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v5_2, v9_8, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_2, v10_5, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_2, v12_3, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_2, v13_2, v30.getSetViewConfiguration());
            v11_1.enableReusing();
            v8_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.ui.Alignment v4_6 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0), p70, v11_1, ((v4_2 & 112) | 6)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            androidx.compose.foundation.layout.BoxScopeInstance v5_9 = v29.getCenterVertically();
            v11_1.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.BoxScopeInstance v5_10 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v32.getStart(), v5_9, v11_1, 48);
            v11_1.startReplaceableGroup(-1323940314);
            String v6_10 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.runtime.Composer v8_11 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function2 v9_10 = v30.getConstructor();
            androidx.compose.ui.Alignment v4_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_6);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v9_10);
            }
            v11_1.disableReusing();
            kotlin.jvm.functions.Function2 v9_11 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v9_11, v5_10, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_11, v6_10, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_11, v7_2, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_11, v8_11, v30.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v33 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231623, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v3_2, v33.u9(), v33.t9()), 0, 0, 0, 0, v11_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_2, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v11_1, 6);
            androidx.compose.ui.Alignment v4_14 = p69.t();
            androidx.compose.runtime.Composer v8_14 = androidx.compose.ui.unit.TextUnitKt.getSp(15);
            androidx.compose.foundation.layout.BoxScopeInstance v5_23 = androidx.compose.ui.text.font.FontWeight.Companion.getMedium();
            int v24_3 = new androidx.compose.ui.text.TextStyle;
            v24_3(v31.O(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0);
            long v17_0 = v3_2;
            androidx.compose.ui.Modifier v3_3 = v17_0;
            androidx.compose.runtime.Composer v25_2 = v11_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_14, androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v17_0, 1065353216, 0, 2, 0), 0, v8_14, 0, v5_23, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, v24_3, v25_2, 199680, 1575984, 55252);
            v11_1 = v25_2;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231622, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 15))), 0, 0, 0, 0, v11_1, 440, 120);
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            androidx.compose.ui.Alignment v4_18 = p69.p();
            if (v4_18.isEmpty()) {
                androidx.compose.ui.Alignment v4_19 = p69.q();
                if (v4_19 != null) {
                    int v7_9 = v4_19.l();
                    if (v7_9 != 0) {
                        long v17_2;
                        if (kotlin.text.StringsKt.isBlank(v7_9)) {
                            v17_2 = 0;
                        } else {
                            v17_2 = v7_9;
                        }
                        if (v17_2 != 0) {
                            v4_18 = kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, v17_2, 0, 0, 0, 0, 0, 124, 0));
                            if (v4_18 != null) {
                                com.yunke.helper.ui.newMain.material.components.MaterialBubbleKt.MaterialBubbleList(v4_18, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_3, v33.dd(), 0, 2, 0), 0, 0, 0, 0, 0, v11_1, 56, 124);
                                boolean v10_12 = p69.n().isEmpty();
                                v11_1.startReplaceableGroup(-668099242);
                                if (!v10_12) {
                                    com.yunke.helper.ui.newMain.material.components.MaterialCardKt.MaterialCardTagRow(p69.n(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_3, v33.dd(), 0, 2, 0), 0, v33.y9(), 0, 0, 13, 0), 0, v11_1, 440, 0);
                                }
                                androidx.compose.ui.Alignment v4_24;
                                v11_1.endReplaceableGroup();
                                if (v10_12) {
                                    v4_24 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 15));
                                } else {
                                    v4_24 = v33.l9();
                                }
                                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_3, v4_24), v11_1, 0);
                                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v3_3, v33.p9(), 0, 2, 0), 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4602678819172646912))), v31.l(), 0, 2, 0), v11_1, 0);
                                boolean v1_4 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_3, 0, 1, 0), v33.j9(), v33.k9());
                                androidx.compose.ui.Alignment v4_31 = v32.getSpaceBetween();
                                v11_1.startReplaceableGroup(693286680);
                                androidx.compose.ui.Alignment v4_32 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v4_31, v29.getTop(), v11_1, 6);
                                v11_1.startReplaceableGroup(-1323940314);
                                androidx.compose.foundation.layout.BoxScopeInstance v5_41 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                                String v6_29 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                                int v7_16 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                                androidx.compose.runtime.Composer v8_20 = v30.getConstructor();
                                boolean v1_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_4);
                                if (v11_1.getApplier() == null) {
                                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                                }
                                v11_1.startReusableNode();
                                if (!v11_1.getInserting()) {
                                    v11_1.useNode();
                                } else {
                                    v11_1.createNode(v8_20);
                                }
                                v11_1.disableReusing();
                                androidx.compose.runtime.Composer v8_21 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
                                androidx.compose.runtime.Updater.set-impl(v8_21, v4_32, v30.getSetMeasurePolicy());
                                androidx.compose.runtime.Updater.set-impl(v8_21, v5_41, v30.getSetDensity());
                                androidx.compose.runtime.Updater.set-impl(v8_21, v6_29, v30.getSetLayoutDirection());
                                androidx.compose.runtime.Updater.set-impl(v8_21, v7_16, v30.getSetViewConfiguration());
                                v11_1.enableReusing();
                                v1_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
                                v11_1.startReplaceableGroup(2058660585);
                                v11_1.startReplaceableGroup(1157296644);
                                androidx.compose.ui.Alignment v4_38 = v11_1.changed(p69);
                                androidx.compose.foundation.layout.BoxScopeInstance v5_43 = v11_1.rememberedValue();
                                if ((v4_38 != null) || (v5_43 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                    v5_43 = new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$b(p69);
                                    v11_1.updateRememberedValue(v5_43);
                                }
                                v11_1.endReplaceableGroup();
                                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelActionItem(2131231633, "复制", ((kotlin.jvm.functions.Function0) v5_43), v11_1, 48);
                                v11_1.startReplaceableGroup(1157296644);
                                boolean v1_8 = v11_1.changed(p69);
                                androidx.compose.ui.Alignment v4_42 = v11_1.rememberedValue();
                                if ((v1_8) || (v4_42 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                                    v4_42 = new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$c(p69);
                                    v11_1.updateRememberedValue(v4_42);
                                }
                                v11_1.endReplaceableGroup();
                                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelActionItem(2131231637, "转发", ((kotlin.jvm.functions.Function0) v4_42), v11_1, 48);
                                v11_1.endReplaceableGroup();
                                v11_1.endNode();
                                v11_1.endReplaceableGroup();
                                v11_1.endReplaceableGroup();
                                v11_1.endReplaceableGroup();
                                v11_1.endNode();
                                v11_1.endReplaceableGroup();
                                v11_1.endReplaceableGroup();
                                com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.PanelSourceBadge(p69.r(), androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v3_3, v29.getTopEnd()), v11_1, 0, 0);
                                v11_1.endReplaceableGroup();
                                v11_1.endNode();
                                v11_1.endReplaceableGroup();
                                v11_1.endReplaceableGroup();
                                if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                                    androidx.compose.runtime.ComposerKt.traceEventEnd();
                                }
                                boolean v1_14 = v11_1.endRestartGroup();
                                if (v1_14) {
                                    v1_14.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$d(p69, p70, p72));
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                }
                v4_18 = kotlin.collections.CollectionsKt.emptyList();
            }
        }
    }

    public static final void AssistMatchRow(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p64, kotlin.jvm.functions.Function0 p65, androidx.compose.runtime.Composer p66, int p67)
    {
        kotlin.jvm.functions.Function0 v5_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p64, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p65, "onToggle");
        kotlin.jvm.functions.Function0 v4_0 = p66.startRestartGroup(953576772);
        if ((p67 & 14) != 0) {
            v5_2 = p67;
        } else {
            kotlin.jvm.functions.Function0 v5_6;
            if (!v4_0.changed(p64)) {
                v5_6 = 2;
            } else {
                v5_6 = 4;
            }
            v5_2 = (v5_6 | p67);
        }
        if ((p67 & 112) == 0) {
            androidx.compose.ui.Modifier v7_10;
            if (!v4_0.changedInstance(p65)) {
                v7_10 = 16;
            } else {
                v7_10 = 32;
            }
            v5_2 |= v7_10;
        }
        if (((v5_2 & 91) == 18) && (v4_0.getSkipping())) {
            v4_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(953576772, v5_2, -1, "com.yunke.helper.assistreply.screen.AssistMatchRow (AssistMatchSection.kt:136)");
            }
            int v10_3 = androidx.compose.ui.Modifier.Companion;
            int v3_31 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            kotlin.jvm.functions.Function0 v5_37 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_3, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), v3_31.m(), 0, 2, 0), p65, v4_0, (v5_2 & 112)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4622663542519103488)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            int v15_4 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier$Companion v9_7 = v15_4.getCenterVertically();
            int v11_11 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v12_14 = v11_11.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 8)));
            v4_0.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier$Companion v9_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v12_14, v9_7, v4_0, 54);
            v4_0.startReplaceableGroup(-1323940314);
            int v14_9 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v6_1 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v8_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v8_0.getConstructor();
            kotlin.jvm.functions.Function0 v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_37);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v12_0);
            }
            v4_0.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_8, v8_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v14_9, v8_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v6_1, v8_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_2, v8_0.getSetViewConfiguration());
            v4_0.enableReusing();
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v9_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            kotlin.jvm.functions.Function0 v6_5 = v11_11;
            int v11_1 = androidx.compose.foundation.layout.RowScope.weight$default(v9_3, v10_3, 1065353216, 0, 2, 0);
            int v10_0 = v9_3;
            androidx.compose.ui.Modifier$Companion v9_4 = v10_3;
            v4_0.startReplaceableGroup(-483455358);
            int v12_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_5.getTop(), v15_4.getStart(), v4_0, 0);
            v4_0.startReplaceableGroup(-1323940314);
            long v13_5 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_3 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v7_6 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            kotlin.jvm.functions.Function0 v5_7 = v8_0.getConstructor();
            int v11_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_1);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v5_7);
            }
            v4_0.disableReusing();
            kotlin.jvm.functions.Function0 v5_8 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt$g v30 = v3_31;
            androidx.compose.runtime.Updater.set-impl(v5_8, v12_5, v8_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_8, v13_5, v8_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_8, v14_3, v8_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_8, v7_6, v8_0.getSetViewConfiguration());
            v4_0.enableReusing();
            v11_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            int v3_7 = v15_4.getCenterVertically();
            v4_0.startReplaceableGroup(693286680);
            int v3_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v6_5.getStart(), v3_7, v4_0, 48);
            v4_0.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function0 v5_15 = ((androidx.compose.ui.unit.Density) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v6_9 = ((androidx.compose.ui.unit.LayoutDirection) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v7_12 = ((androidx.compose.ui.platform.ViewConfiguration) v4_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_3 = v8_0.getConstructor();
            int v12_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_4);
            if (v4_0.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_0.startReusableNode();
            if (!v4_0.getInserting()) {
                v4_0.useNode();
            } else {
                v4_0.createNode(v11_3);
            }
            v4_0.disableReusing();
            int v11_4 = androidx.compose.runtime.Updater.constructor-impl(v4_0);
            androidx.compose.runtime.Updater.set-impl(v11_4, v3_8, v8_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_4, v5_15, v8_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_4, v6_9, v8_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_4, v7_12, v8_0.getSetViewConfiguration());
            v4_0.enableReusing();
            v12_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_0)), v4_0, Integer.valueOf(0));
            v4_0.startReplaceableGroup(2058660585);
            kotlin.jvm.functions.Function0 v25_0 = v4_0;
            int v3_18 = androidx.compose.ui.text.style.TextOverflow.Companion;
            androidx.compose.ui.text.style.TextOverflow$Companion v34_1 = v3_18;
            int v3_19 = v9_4;
            androidx.compose.material3.TextKt.Text--4IGK_g(p64.t(), v10_0.weight(v9_4, 1065353216, 0), 0, androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, v3_18.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(v30.O(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554430, 0), v25_0, 199680, 1575984, 55252);
            v4_0 = v25_0;
            kotlin.jvm.functions.Function0 v5_20 = p64.r();
            v4_0.startReplaceableGroup(2065923336);
            if (v5_20 != null) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_19, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6))), v4_0, 6);
                com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSourceTag(v5_20, v4_0, 0);
            }
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            v4_0.endNode();
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            v4_0.startReplaceableGroup(826348037);
            if (p64.s().length() > 0) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_19, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v4_0, 6);
                kotlin.jvm.functions.Function0 v25_1 = v4_0;
                androidx.compose.material3.TextKt.Text--4IGK_g(p64.s(), 0, v30.p(), androidx.compose.ui.unit.TextUnitKt.getSp(4622663542519103488), 0, 0, 0, 0, 0, 0, 0, v34_1.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, 0, v25_1, 3456, 3120, 120818);
                v4_0 = v25_1;
            }
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            v4_0.endNode();
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            v4_0.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v5_28 = v4_0.changed(p64);
            kotlin.jvm.functions.Function0 v6_14 = v4_0.rememberedValue();
            if ((v5_28 != null) || (v6_14 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_14 = new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$e(p64);
                v4_0.updateRememberedValue(v6_14);
            }
            v4_0.endReplaceableGroup();
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchRowBtn(2131231351, ((kotlin.jvm.functions.Function0) v6_14), v4_0, 0);
            v4_0.startReplaceableGroup(1157296644);
            int v3_23 = v4_0.changed(p64);
            kotlin.jvm.functions.Function0 v5_32 = v4_0.rememberedValue();
            if ((v3_23 != 0) || (v5_32 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_32 = new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$f(p64);
                v4_0.updateRememberedValue(v5_32);
            }
            v4_0.endReplaceableGroup();
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchRowBtn(2131231350, ((kotlin.jvm.functions.Function0) v5_32), v4_0, 0);
            v4_0.endReplaceableGroup();
            v4_0.endNode();
            v4_0.endReplaceableGroup();
            v4_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_3 = v4_0.endRestartGroup();
        if (v1_3) {
            v1_3.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$g(p64, p65, p67));
            return;
        } else {
            return;
        }
    }

    private static final void AssistMatchRowBtn(int p20, kotlin.jvm.functions.Function0 p21, androidx.compose.runtime.Composer p22, int p23)
    {
        androidx.compose.ui.graphics.painter.Painter v4_6;
        androidx.compose.runtime.Composer v9_1 = p22.startRestartGroup(1381160552);
        if ((p23 & 14) != 0) {
            v4_6 = p23;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_2;
            if (!v9_1.changed(p20)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_6 = (v4_2 | p23);
        }
        if ((p23 & 112) == 0) {
            int v5_9;
            if (!v9_1.changedInstance(p21)) {
                v5_9 = 16;
            } else {
                v5_9 = 32;
            }
            v4_6 |= v5_9;
        }
        int v12_1 = v4_6;
        if (((v12_1 & 91) == 18) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1381160552, v12_1, -1, "com.yunke.helper.assistreply.screen.AssistMatchRowBtn (AssistMatchSection.kt:315)");
            }
            boolean v3_3 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.graphics.painter.Painter v4_18 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 26))), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), com.yunke.helper.assistreply.screen.AssistPanelTokens.a.n(), 0, 2, 0);
            v9_1.startReplaceableGroup(1157296644);
            int v5_14 = v9_1.changed(p21);
            androidx.compose.ui.Modifier v6_2 = v9_1.rememberedValue();
            if ((v5_14 != 0) || (v6_2 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_2 = new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$h(p21);
                v9_1.updateRememberedValue(v6_2);
            }
            v9_1.endReplaceableGroup();
            androidx.compose.ui.graphics.painter.Painter v4_20 = com.yunke.helper.compose.components.ThrottleClickableKt.throttleClickable(v4_18, 500, 0, ((kotlin.jvm.functions.Function0) v6_2), v9_1, 48, 2);
            int v5_19 = androidx.compose.ui.Alignment.Companion.getCenter();
            v9_1.startReplaceableGroup(733328855);
            int v5_20 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_19, 0, v9_1, 6);
            v9_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_9 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v11_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v14_0 = v11_0.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_20);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v14_0);
            }
            v9_1.disableReusing();
            androidx.compose.runtime.Composer v14_1 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v14_1, v5_20, v11_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v6_9, v11_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v8_5, v11_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v10_2, v11_0.getSetViewConfiguration());
            v9_1.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            androidx.compose.runtime.Composer v11_1 = v9_1;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p20, v9_1, (v12_1 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 26))), 0, 0, 0, 0, v11_1, 440, 120);
            v9_1 = v11_1;
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_1 = v9_1.endRestartGroup();
        if (v3_1) {
            v3_1.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$i(p20, p21, p23));
            return;
        } else {
            return;
        }
    }

    public static final void AssistMatchSection(java.util.List p42, String p43, kotlin.jvm.functions.Function1 p44, kotlin.jvm.functions.Function0 p45, androidx.compose.runtime.Composer p46, int p47, int p48)
    {
        int v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "rows");
        String v2_18 = p46.startRestartGroup(1088461676);
        if ((p48 & 2) == 0) {
            v3_0 = p43;
        } else {
            v3_0 = 0;
        }
        int v6_4;
        if ((p48 & 4) == 0) {
            v6_4 = p44;
        } else {
            v6_4 = com.yunke.helper.assistreply.screen.AssistMatchSectionKt$j.a;
        }
        androidx.compose.runtime.ScopeUpdateScope v7_2;
        if ((p48 & 8) == 0) {
            v7_2 = p45;
        } else {
            v7_2 = com.yunke.helper.assistreply.screen.AssistMatchSectionKt$k.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1088461676, p47, -1, "com.yunke.helper.assistreply.screen.AssistMatchSection (AssistMatchSection.kt:69)");
        }
        if (!p42.isEmpty()) {
            java.util.List v1_4 = v3_0;
            int v3_15 = v6_4;
            int v5_8 = androidx.compose.ui.Modifier.Companion;
            kotlin.jvm.functions.Function0 v4_12 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v5_8, 0, 1, 0);
            v2_18.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function0 v8_9 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v26 = androidx.compose.ui.Alignment.Companion;
            int v9_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v8_9.getTop(), v26.getStart(), v2_18, 0);
            v2_18.startReplaceableGroup(-1323940314);
            int v12_5 = ((androidx.compose.ui.unit.Density) v2_18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_6 = ((androidx.compose.ui.unit.LayoutDirection) v2_18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_4 = ((androidx.compose.ui.platform.ViewConfiguration) v2_18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v27 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v15_0 = v27.getConstructor();
            kotlin.jvm.functions.Function0 v4_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_12);
            if (v2_18.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_18.startReusableNode();
            if (!v2_18.getInserting()) {
                v2_18.useNode();
            } else {
                v2_18.createNode(v15_0);
            }
            v2_18.disableReusing();
            androidx.compose.runtime.Composer v15_1 = androidx.compose.runtime.Updater.constructor-impl(v2_18);
            androidx.compose.runtime.Updater.set-impl(v15_1, v9_9, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_1, v12_5, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_1, v13_6, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_1, v14_4, v27.getSetViewConfiguration());
            v2_18.enableReusing();
            v4_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_18)), v2_18, Integer.valueOf(0));
            v2_18.startReplaceableGroup(2058660585);
            int v6_0 = p42.size();
            int v9_2 = new StringBuilder();
            v9_2.append("素材库·命中素材·");
            v9_2.append(v6_0);
            v9_2.append("条");
            kotlin.jvm.functions.Function1 v22 = v2_18;
            int v33 = 2058660585;
            String v36 = v1_4;
            androidx.compose.runtime.ScopeUpdateScope v39 = v8_9;
            kotlin.jvm.functions.Function0 v38 = v7_2;
            int v37 = v3_15;
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt$n v0_0 = v5_8;
            androidx.compose.material3.TextKt.Text--4IGK_g(v9_2.toString(), 0, com.yunke.helper.assistreply.screen.AssistPanelTokens.a.o(), androidx.compose.ui.unit.TextUnitKt.getSp(11), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v22, 3456, 0, 131058);
            java.util.List v1_2 = v22;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 2))), v1_2, 6);
            String v2_7 = v39.spacedBy-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)));
            v1_2.startReplaceableGroup(-483455358);
            String v2_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v2_7, v26.getStart(), v1_2, 6);
            v1_2.startReplaceableGroup(-1323940314);
            int v3_6 = ((androidx.compose.ui.unit.Density) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v4_6 = ((androidx.compose.ui.unit.LayoutDirection) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_4 = ((androidx.compose.ui.platform.ViewConfiguration) v1_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_5 = v27.getConstructor();
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt$n v0_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_0);
            if (v1_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_2.startReusableNode();
            if (!v1_2.getInserting()) {
                v1_2.useNode();
            } else {
                v1_2.createNode(v6_5);
            }
            v1_2.disableReusing();
            int v6_6 = androidx.compose.runtime.Updater.constructor-impl(v1_2);
            androidx.compose.runtime.Updater.set-impl(v6_6, v2_8, v27.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_6, v3_6, v27.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_6, v4_6, v27.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_6, v5_4, v27.getSetViewConfiguration());
            v1_2.enableReusing();
            v0_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_2)), v1_2, Integer.valueOf(0));
            v1_2.startReplaceableGroup(2058660585);
            v1_2.startReplaceableGroup(-734841675);
            int v3_9 = kotlin.collections.CollectionsKt.take(p42, 3).iterator();
            while (v3_9.hasNext()) {
                kotlin.jvm.functions.Function0 v4_10 = ((com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel) v3_9.next());
                int v6_9 = v36;
                int v5_7 = kotlin.jvm.internal.Intrinsics.areEqual(v4_10.m(), v6_9);
                v1_2.startReplaceableGroup(511388516);
                int v13_3 = v37;
                androidx.compose.runtime.ScopeUpdateScope v7_9 = (v1_2.changed(v13_3) | v1_2.changed(v4_10));
                kotlin.jvm.functions.Function0 v8_4 = v1_2.rememberedValue();
                if ((v7_9 != null) || (v8_4 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v8_4 = new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$m(v13_3, v4_10);
                    v1_2.updateRememberedValue(v8_4);
                }
                v1_2.endReplaceableGroup();
                com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchEntry(v4_10, v5_7, ((kotlin.jvm.functions.Function0) v8_4), v1_2, 0);
                v36 = v6_9;
                v37 = v13_3;
            }
            kotlin.jvm.functions.Function0 v4_8;
            int v6_7 = v36;
            int v13_2 = v37;
            v1_2.endReplaceableGroup();
            v1_2.startReplaceableGroup(194011524);
            if (p42.size() <= 3) {
                v4_8 = v38;
            } else {
                v4_8 = v38;
                com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchViewAllButton(p42.size(), v4_8, v1_2, ((p47 >> 6) & 112));
            }
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            v1_2.endNode();
            v1_2.endReplaceableGroup();
            v1_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            androidx.compose.runtime.ScopeUpdateScope v7_6 = v1_2.endRestartGroup();
            if (v7_6 != null) {
                v7_6.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$n(p42, v6_7, v13_2, v4_8, p47, p48));
                return;
            }
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            kotlin.jvm.functions.Function0 v8_7 = v2_18.endRestartGroup();
            if (v8_7 != null) {
                v8_7.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$l(p42, v3_0, v6_4, v7_2, p47, p48));
                return;
            }
        }
        return;
    }

    private static final void AssistMatchSourceTag(com.yunke.helper.ui.newMain.material.model.MaterialSource p28, androidx.compose.runtime.Composer p29, int p30)
    {
        int v4_0;
        String v3_4 = p29.startRestartGroup(-1566431394);
        if ((p30 & 14) != 0) {
            v4_0 = p30;
        } else {
            int v4_3;
            if (!v3_4.changed(p28)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_0 = (v4_3 | p30);
        }
        if (((v4_0 & 11) == 2) && (v3_4.getSkipping())) {
            v3_4.skipToGroupEnd();
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt$o v24 = v3_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1566431394, p30, -1, "com.yunke.helper.assistreply.screen.AssistMatchSourceTag (AssistMatchSection.kt:291)");
            }
            boolean v2_11;
            boolean v2_8 = com.yunke.helper.assistreply.screen.AssistMatchSectionKt$WhenMappings.a[p28.ordinal()];
            if (v2_8 == 1) {
                boolean v2_9 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
                v2_11 = kotlin.TuplesKt.to(androidx.compose.ui.graphics.Color.box-impl(v2_9.q()), androidx.compose.ui.graphics.Color.box-impl(v2_9.r()));
            } else {
                if (v2_8 != 2) {
                    throw new kotlin.NoWhenBranchMatchedException();
                } else {
                    boolean v2_12 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
                    v2_11 = kotlin.TuplesKt.to(androidx.compose.ui.graphics.Color.box-impl(v2_12.s()), androidx.compose.ui.graphics.Color.box-impl(v2_12.t()));
                }
            }
            long v7_5 = ((androidx.compose.ui.graphics.Color) v2_11.component1()).unbox-impl();
            long v12_1 = ((androidx.compose.ui.graphics.Color) v2_11.component2()).unbox-impl();
            boolean v2_18 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 29)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16))), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)))), v7_5, 0, 2, 0);
            int v4_30 = androidx.compose.ui.Alignment.Companion.getCenter();
            v3_4.startReplaceableGroup(733328855);
            int v4_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_30, 0, v3_4, 6);
            v3_4.startReplaceableGroup(-1323940314);
            long v5_4 = ((androidx.compose.ui.unit.Density) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v7_2 = ((androidx.compose.ui.unit.LayoutDirection) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.text.font.FontWeight v10_0 = v9_0.getConstructor();
            boolean v2_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_18);
            if (v3_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_4.startReusableNode();
            if (!v3_4.getInserting()) {
                v3_4.useNode();
            } else {
                v3_4.createNode(v10_0);
            }
            boolean v2_3;
            v3_4.disableReusing();
            androidx.compose.ui.text.font.FontWeight v10_1 = androidx.compose.runtime.Updater.constructor-impl(v3_4);
            androidx.compose.runtime.Updater.set-impl(v10_1, v4_1, v9_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_4, v9_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_2, v9_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_2, v9_0.getSetViewConfiguration());
            v3_4.enableReusing();
            v2_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_4)), v3_4, Integer.valueOf(0));
            v3_4.startReplaceableGroup(2058660585);
            if (p28 != com.yunke.helper.ui.newMain.material.model.MaterialSource.a) {
                v2_3 = "个人";
            } else {
                v2_3 = "企业";
            }
            v24 = v3_4;
            androidx.compose.material3.TextKt.Text--4IGK_g(v2_3, 0, v12_1, androidx.compose.ui.unit.TextUnitKt.getSp(10), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, v24, 199680, 3072, 122834);
            v24.endReplaceableGroup();
            v24.endNode();
            v24.endReplaceableGroup();
            v24.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_6 = v24.endRestartGroup();
        if (v2_6) {
            v2_6.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$o(p28, p30));
            return;
        } else {
            return;
        }
    }

    private static final void AssistMatchViewAllButton(int p44, kotlin.jvm.functions.Function0 p45, androidx.compose.runtime.Composer p46, int p47)
    {
        androidx.compose.ui.graphics.painter.Painter v4_7;
        androidx.compose.runtime.Composer v11_2 = p46.startRestartGroup(-503131784);
        if ((p47 & 14) != 0) {
            v4_7 = p47;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_2;
            if (!v11_2.changed(p44)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_7 = (v4_2 | p47);
        }
        if ((p47 & 112) == 0) {
            int v5_11;
            if (!v11_2.changedInstance(p45)) {
                v5_11 = 16;
            } else {
                v5_11 = 32;
            }
            v4_7 |= v5_11;
        }
        if (((v4_7 & 91) == 18) && (v11_2.getSkipping())) {
            v11_2.skipToGroupEnd();
            androidx.compose.runtime.Composer v25_1 = v11_2;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-503131784, v4_7, -1, "com.yunke.helper.assistreply.screen.AssistMatchViewAllButton (AssistMatchSection.kt:350)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt$p v3_3 = androidx.compose.ui.Modifier.Companion;
            int v8_4 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            androidx.compose.ui.graphics.painter.Painter v4_18 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_3, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), v8_4.J(), 0, 0, 6, 0), p45, v11_2, (v4_7 & 112)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 1, 0);
            int v5_24 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            androidx.compose.ui.Modifier v6_7 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v11_2.startReplaceableGroup(693286680);
            int v5_25 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_24, v6_7, v11_2, 54);
            v11_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_11 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_11 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v10_2.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_18);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v12_0);
            }
            v11_2.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v12_1, v5_25, v10_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v6_11, v10_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_7, v10_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v9_11, v10_2.getSetViewConfiguration());
            v11_2.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v4_5 = new StringBuilder();
            v4_5.append("查看全部");
            v4_5.append(p44);
            v4_5.append("条");
            v25_1 = v11_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_5.toString(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(v8_4.A(), 0, androidx.compose.ui.unit.TextUnitKt.getSp(12), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 33554426, 0), v25_1, 0, 1572864, 65534);
            androidx.compose.runtime.Composer v11_1 = v25_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3))), v11_1, 6);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231332, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v3_3, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 8))), 0, 0, 0, 0, v11_1, 440, 120);
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_5 = v25_1.endRestartGroup();
        if (v0_5) {
            v0_5.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$p(p44, p45, p47));
            return;
        } else {
            return;
        }
    }

    private static final void MatchPreviewStage(kotlin.jvm.functions.Function2 p20, androidx.compose.runtime.Composer p21, int p22)
    {
        int v4_2;
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt$q v3_3 = p21.startRestartGroup(-1458494942);
        if ((p22 & 14) != 0) {
            v4_2 = p22;
        } else {
            int v4_1;
            if (!v3_3.changedInstance(p20)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p22);
        }
        if (((v4_2 & 11) == 2) && (v3_3.getSkipping())) {
            v3_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1458494942, v4_2, -1, "com.yunke.helper.assistreply.screen.MatchPreviewStage (AssistMatchSection.kt:378)");
            }
            boolean v2_9 = androidx.compose.ui.Modifier.Companion;
            int v5_7 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_9, 0, 1, 0), androidx.compose.ui.graphics.ColorKt.Color(4293783021), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)));
            v3_3.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v6_14 = androidx.compose.ui.Alignment.Companion;
            Integer v7_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_14.getTopStart(), 0, v3_3, 0);
            v3_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v10_9 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v11_5 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v13_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v14_1 = v13_1.getConstructor();
            int v5_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_7);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v14_1);
            }
            v3_3.disableReusing();
            androidx.compose.ui.Modifier v14_2 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v14_2, v7_19, v13_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_2, v10_9, v13_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_2, v11_5, v13_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_2, v12_6, v13_1.getSetViewConfiguration());
            v3_3.enableReusing();
            v5_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            boolean v2_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(v2_9, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)))), com.yunke.helper.assistreply.screen.AssistPanelTokens.a.b(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4621537642612260864)));
            v3_3.startReplaceableGroup(-483455358);
            androidx.compose.runtime.SkippableUpdater v6_1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v6_14.getStart(), v3_3, 0);
            v3_3.startReplaceableGroup(-1323940314);
            Integer v7_15 = ((androidx.compose.ui.unit.Density) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v9_2 = ((androidx.compose.ui.unit.LayoutDirection) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v10_6 = ((androidx.compose.ui.platform.ViewConfiguration) v3_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v11_0 = v13_1.getConstructor();
            boolean v2_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_2);
            if (v3_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v3_3.startReusableNode();
            if (!v3_3.getInserting()) {
                v3_3.useNode();
            } else {
                v3_3.createNode(v11_0);
            }
            v3_3.disableReusing();
            androidx.compose.runtime.Composer v11_1 = androidx.compose.runtime.Updater.constructor-impl(v3_3);
            androidx.compose.runtime.Updater.set-impl(v11_1, v6_1, v13_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_15, v13_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v13_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v10_6, v13_1.getSetViewConfiguration());
            v3_3.enableReusing();
            v2_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_3)), v3_3, Integer.valueOf(0));
            v3_3.startReplaceableGroup(2058660585);
            p20.invoke(v3_3, Integer.valueOf((v4_2 & 14)));
            v3_3.endReplaceableGroup();
            v3_3.endNode();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            v3_3.endNode();
            v3_3.endReplaceableGroup();
            v3_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_8 = v3_3.endRestartGroup();
        if (v2_8) {
            v2_8.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$q(p20, p22));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchSectionExpanded(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(639261850);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(639261850, p4, -1, "com.yunke.helper.assistreply.screen.PreviewMatchSectionExpanded (AssistMatchSection.kt:460)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.MatchPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.INSTANCE.getLambda-4$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$r(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchSectionExpandedTags(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(1688210945);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1688210945, p4, -1, "com.yunke.helper.assistreply.screen.PreviewMatchSectionExpandedTags (AssistMatchSection.kt:480)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.MatchPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.INSTANCE.getLambda-5$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$s(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchSectionSingle(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-621435029);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-621435029, p4, -1, "com.yunke.helper.assistreply.screen.PreviewMatchSectionSingle (AssistMatchSection.kt:448)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.MatchPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.INSTANCE.getLambda-3$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$t(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchSectionThreeRows(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1295204176);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1295204176, p4, -1, "com.yunke.helper.assistreply.screen.PreviewMatchSectionThreeRows (AssistMatchSection.kt:417)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.MatchPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.INSTANCE.getLambda-1$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$u(p4));
            return;
        } else {
            return;
        }
    }

    private static final void PreviewMatchSectionViewAll(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-314938197);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-314938197, p4, -1, "com.yunke.helper.assistreply.screen.PreviewMatchSectionViewAll (AssistMatchSection.kt:431)");
            }
            com.yunke.helper.assistreply.screen.AssistMatchSectionKt.MatchPreviewStage(com.yunke.helper.assistreply.screen.ComposableSingletons$AssistMatchSectionKt.INSTANCE.getLambda-2$ui_yxz_dRelease(), v3_1, 6);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.assistreply.screen.AssistMatchSectionKt$v(p4));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$AssistMatchEntry(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0, boolean p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchEntry(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$AssistMatchExpandedCard(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchExpandedCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$AssistMatchRowBtn(int p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchRowBtn(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$AssistMatchSourceTag(com.yunke.helper.ui.newMain.material.model.MaterialSource p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchSourceTag(p0, p1, p2);
        return;
    }

    public static final synthetic void access$AssistMatchViewAllButton(int p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.AssistMatchViewAllButton(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MatchPreviewStage(kotlin.jvm.functions.Function2 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.MatchPreviewStage(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PreviewMatchSectionExpanded(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.PreviewMatchSectionExpanded(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewMatchSectionExpandedTags(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.PreviewMatchSectionExpandedTags(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewMatchSectionSingle(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.PreviewMatchSectionSingle(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewMatchSectionThreeRows(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.PreviewMatchSectionThreeRows(p0, p1);
        return;
    }

    public static final synthetic void access$PreviewMatchSectionViewAll(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.PreviewMatchSectionViewAll(p0, p1);
        return;
    }

    public static final synthetic void access$forwardMatchRow(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p0)
    {
        com.yunke.helper.assistreply.screen.AssistMatchSectionKt.forwardMatchRow(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel access$previewRow(String p0, String p1, com.yunke.helper.ui.newMain.material.model.MaterialSource p2, String p3, java.util.List p4)
    {
        return com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow(p0, p1, p2, p3, p4);
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel access$previewTextMsg(String p0)
    {
        return com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewTextMsg(p0);
    }

    private static final void forwardMatchRow(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p4)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.q(p4.m(), 1);
        android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.p(v1_1, p4.p(), p4.q(), com.yunke.helper.assistreply.screen.AssistMatchSectionKt$w.a);
        return;
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewRow(String p12, String p13, com.yunke.helper.ui.newMain.material.model.MaterialSource p14, String p15, java.util.List p16)
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel(p12, p13, 0, p16, 0, p14, 0, 0, p15, 208, 0);
    }

    static synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel previewRow$default(String p0, String p1, com.yunke.helper.ui.newMain.material.model.MaterialSource p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 16) != 0) {
            p4 = kotlin.collections.CollectionsKt.emptyList();
        }
        return com.yunke.helper.assistreply.screen.AssistMatchSectionKt.previewRow(p0, p1, p2, p3, p4);
    }

    private static final com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel previewTextMsg(String p10)
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel(com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, p10, 0, 0, 0, 0, 0, 124, 0);
    }
}
