package com.yunke.helper.ui.voice;
public final class VoiceItemRowKt {

    private static final void ActionEntry(int p32, String p33, kotlin.jvm.functions.Function0 p34, androidx.compose.ui.Modifier p35, androidx.compose.runtime.Composer p36, int p37, int p38)
    {
        String v2_0;
        int v13_2 = p36.startRestartGroup(892371337);
        if ((p38 & 1) == 0) {
            if ((p37 & 14) != 0) {
                v2_0 = p37;
            } else {
                String v2_2;
                if (!v13_2.changed(p32)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p37);
            }
        } else {
            v2_0 = (p37 | 6);
        }
        String v6_2;
        if ((p38 & 2) == 0) {
            v6_2 = p33;
            if ((p37 & 112) == 0) {
                androidx.compose.ui.Modifier v4_7;
                if (!v13_2.changed(p33)) {
                    v4_7 = 16;
                } else {
                    v4_7 = 32;
                }
                v2_0 |= v4_7;
            }
        } else {
            v2_0 |= 48;
            v6_2 = p33;
        }
        if ((p38 & 4) == 0) {
            if ((p37 & 896) == 0) {
                androidx.compose.ui.Modifier v4_11;
                if (!v13_2.changedInstance(p34)) {
                    v4_11 = 128;
                } else {
                    v4_11 = 256;
                }
                v2_0 |= v4_11;
            }
        } else {
            v2_0 |= 384;
        }
        androidx.compose.ui.Modifier v7_13;
        androidx.compose.ui.Modifier v4_12 = (p38 & 8);
        if (v4_12 == null) {
            if ((p37 & 7168) != 0) {
                v7_13 = p35;
            } else {
                long v8_7;
                v7_13 = p35;
                if (!v13_2.changed(p35)) {
                    v8_7 = 1024;
                } else {
                    v8_7 = 2048;
                }
                v2_0 |= v8_7;
            }
        } else {
            v2_0 |= 3072;
        }
        if (((v2_0 & 5851) == 1170) && (v13_2.getSkipping())) {
            v13_2.skipToGroupEnd();
            androidx.compose.ui.Modifier v4_5 = v7_13;
            androidx.compose.runtime.Composer v27 = v13_2;
        } else {
            int v14_3;
            if (v4_12 == null) {
                v14_3 = v7_13;
            } else {
                v14_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(892371337, v2_0, -1, "com.yunke.helper.ui.voice.ActionEntry (VoiceItemRow.kt:210)");
            }
            boolean v0_20 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v13_2.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v4_17 = v13_2.changed(p34);
            androidx.compose.ui.Modifier v7_15 = v13_2.rememberedValue();
            if ((v4_17 != null) || (v7_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v7_15 = new com.yunke.helper.ui.voice.VoiceItemRowKt$ActionEntry$1$1(p34);
                v13_2.updateRememberedValue(v7_15);
            }
            v13_2.endReplaceableGroup();
            androidx.compose.ui.Modifier v4_0 = androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v14_3, 0, 0, 0, ((kotlin.jvm.functions.Function0) v7_15), 7, 0);
            androidx.compose.ui.Modifier v31 = v14_3;
            v13_2.startReplaceableGroup(693286680);
            boolean v0_0 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v0_20, v13_2, 48);
            v13_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v7_6 = ((androidx.compose.ui.unit.Density) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v10_0.getConstructor();
            androidx.compose.ui.Modifier v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_0);
            if (v13_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_2.startReusableNode();
            if (!v13_2.getInserting()) {
                v13_2.useNode();
            } else {
                v13_2.createNode(v11_0);
            }
            v13_2.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v13_2);
            androidx.compose.runtime.Updater.set-impl(v11_1, v0_0, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_6, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_3, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v10_0.getSetViewConfiguration());
            v13_2.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_2)), v13_2, Integer.valueOf(0));
            v13_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p32, v13_2, (v2_0 & 14)), v6_2, 0, 0, 0, 0, 0, v13_2, ((v2_0 & 112) | 8), 124);
            v27 = v13_2;
            androidx.compose.material3.TextKt.Text--4IGK_g(p33, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 6)), 0, 0, 0, 14, 0), androidx.compose.ui.graphics.ColorKt.Color(2570269491), androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v27, (((v2_0 >> 3) & 14) | 3504), 0, 131056);
            v27.endReplaceableGroup();
            v27.endNode();
            v27.endReplaceableGroup();
            v27.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_5 = v31;
        }
        androidx.compose.ui.Modifier v7_11 = v27.endRestartGroup();
        if (v7_11 != null) {
            v7_11.updateScope(new com.yunke.helper.ui.voice.VoiceItemRowKt$ActionEntry$3(p32, p33, p34, v4_5, p37, p38));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceAnimIcon(boolean p11, androidx.compose.runtime.Composer p12, int p13)
    {
        boolean v12_4;
        androidx.compose.runtime.Composer v8 = p12.startRestartGroup(672797064);
        if ((p13 & 14) != 0) {
            v12_4 = p13;
        } else {
            boolean v12_1;
            if (!v8.changed(p11)) {
                v12_1 = 2;
            } else {
                v12_1 = 4;
            }
            v12_4 = (v12_1 | p13);
        }
        if (((v12_4 & 11) == 2) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(672797064, v12_4, -1, "com.yunke.helper.ui.voice.VoiceAnimIcon (VoiceItemRow.kt:235)");
            }
            v8.startReplaceableGroup(-492369756);
            boolean v12_6 = v8.rememberedValue();
            float v0_3 = androidx.compose.runtime.Composer.Companion;
            if (v12_6 == v0_3.getEmpty()) {
                v12_6 = kotlin.collections.CollectionsKt.listOf(new Integer[] {Integer.valueOf(2131231940), Integer.valueOf(2131231942), Integer.valueOf(2131231941)}));
                v8.updateRememberedValue(v12_6);
            }
            v8.endReplaceableGroup();
            boolean v12_11 = ((java.util.List) v12_6);
            int v2_8 = Boolean.valueOf(p11);
            v8.startReplaceableGroup(1157296644);
            int v2_9 = v8.changed(v2_8);
            androidx.compose.ui.Modifier v3_4 = v8.rememberedValue();
            if ((v2_9 != 0) || (v3_4 == v0_3.getEmpty())) {
                v3_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(0), 0, 2, 0);
                v8.updateRememberedValue(v3_4);
            }
            v8.endReplaceableGroup();
            androidx.compose.ui.Modifier v3_5 = ((androidx.compose.runtime.MutableState) v3_4);
            v8.startReplaceableGroup(-1658569707);
            if (p11) {
                androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceAnimIcon$1(v12_11, v3_5, 0), v8, 70);
            }
            v8.endReplaceableGroup();
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(((Number) v12_11.get(com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceAnimIcon$lambda$20(v3_5))).intValue(), v8, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 20))), 0, 0, 0, 0, v8, 440, 120);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v12_3 = v8.endRestartGroup();
        if (v12_3) {
            v12_3.updateScope(new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceAnimIcon$2(p11, p13));
            return;
        } else {
            return;
        }
    }

    private static final int VoiceAnimIcon$lambda$20(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final void VoiceAnimIcon$lambda$21(androidx.compose.runtime.MutableState p0, int p1)
    {
        p0.setValue(Integer.valueOf(p1));
        return;
    }

    public static final void VoiceItemRow(com.yunke.helper.ui.voice.VoiceUiModel p51, boolean p52, boolean p53, kotlin.jvm.functions.Function1 p54, kotlin.jvm.functions.Function1 p55, kotlin.jvm.functions.Function1 p56, kotlin.jvm.functions.Function1 p57, kotlin.jvm.functions.Function1 p58, androidx.compose.ui.Modifier p59, androidx.compose.runtime.Composer p60, int p61, int p62)
    {
        androidx.compose.ui.graphics.painter.Painter v12_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p51, "item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p54, "onPlayClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p55, "onToTextClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p56, "onRemarkClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "onShareClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p58, "onMoreClick");
        com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_13 = p60.startRestartGroup(-1996749892);
        if ((p62 & 1) == 0) {
            if ((p61 & 14) != 0) {
                v12_1 = p61;
            } else {
                androidx.compose.ui.graphics.painter.Painter v12_25;
                if (!v9_13.changed(p51)) {
                    v12_25 = 2;
                } else {
                    v12_25 = 4;
                }
                v12_1 = (v12_25 | p61);
            }
        } else {
            v12_1 = (p61 | 6);
        }
        if ((p62 & 2) == 0) {
            if ((p61 & 112) == 0) {
                androidx.compose.ui.Modifier v14_46;
                if (!v9_13.changed(p52)) {
                    v14_46 = 16;
                } else {
                    v14_46 = 32;
                }
                v12_1 |= v14_46;
            }
        } else {
            v12_1 |= 48;
        }
        if ((p62 & 4) == 0) {
            if ((p61 & 896) == 0) {
                androidx.compose.ui.Modifier v14_53;
                if (!v9_13.changed(p53)) {
                    v14_53 = 128;
                } else {
                    v14_53 = 256;
                }
                v12_1 |= v14_53;
            }
        } else {
            v12_1 |= 384;
        }
        if ((p62 & 8) == 0) {
            if ((p61 & 7168) == 0) {
                androidx.compose.ui.Modifier v14_58;
                if (!v9_13.changedInstance(p54)) {
                    v14_58 = 1024;
                } else {
                    v14_58 = 2048;
                }
                v12_1 |= v14_58;
            }
        } else {
            v12_1 |= 3072;
        }
        if ((p62 & 16) == 0) {
            if ((57344 & p61) == 0) {
                androidx.compose.ui.Modifier v14_67;
                if (!v9_13.changedInstance(p55)) {
                    v14_67 = 8192;
                } else {
                    v14_67 = 16384;
                }
                v12_1 |= v14_67;
            }
        } else {
            v12_1 |= 24576;
        }
        androidx.compose.ui.Modifier v14_74;
        if ((p62 & 32) == 0) {
            if ((458752 & p61) == 0) {
                if (!v9_13.changedInstance(p56)) {
                    v14_74 = 65536;
                    v12_1 |= v14_74;
                } else {
                    v14_74 = 131072;
                }
            }
        } else {
            v14_74 = 196608;
        }
        androidx.compose.ui.Modifier v14_2;
        if ((p62 & 64) == 0) {
            if ((3670016 & p61) == 0) {
                if (!v9_13.changedInstance(p57)) {
                    v14_2 = 524288;
                    v12_1 |= v14_2;
                } else {
                    v14_2 = 1048576;
                }
            }
        } else {
            v14_2 = 1572864;
        }
        androidx.compose.ui.Modifier v14_13;
        if ((p62 & 128) == 0) {
            if ((29360128 & p61) == 0) {
                if (!v9_13.changedInstance(p58)) {
                    v14_13 = 4194304;
                    v12_1 |= v14_13;
                } else {
                    v14_13 = 8388608;
                }
            }
        } else {
            v14_13 = 12582912;
        }
        String v13_6;
        androidx.compose.ui.Modifier v14_15 = (p62 & 256);
        if (v14_15 == null) {
            v13_6 = p59;
            if ((p61 & 234881024) == 0) {
                int v17_11;
                if (!v9_13.changed(p59)) {
                    v17_11 = 33554432;
                } else {
                    v17_11 = 67108864;
                }
                v12_1 |= v17_11;
            }
        } else {
            v12_1 |= 100663296;
            v13_6 = p59;
        }
        if (((v12_1 & 191739611) == 38347922) && (v9_13.getSkipping())) {
            v9_13.skipToGroupEnd();
            androidx.compose.ui.Modifier v33_5 = v9_13;
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_4 = v13_6;
        } else {
            boolean v0_51;
            if (v14_15 == null) {
                v0_51 = v13_6;
            } else {
                v0_51 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1996749892, v12_1, -1, "com.yunke.helper.ui.voice.VoiceItemRow (VoiceItemRow.kt:43)");
            }
            int v16_20 = v9_13;
            androidx.compose.ui.Modifier v37_1 = v12_1;
            String v13_17 = v16_20;
            androidx.compose.ui.graphics.painter.Painter v12_21 = ((androidx.compose.runtime.MutableState) androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(new Object[] {p51.q()}), 0, 0, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$textExpanded$2.a, v16_20, 3080, 6));
            int v16_21 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_51, 0, 1, 0);
            v13_17.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v38 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v40 = androidx.compose.ui.Alignment.Companion;
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v38.getTop(), v40.getStart(), v13_17, 0);
            v13_17.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v14_36 = ((androidx.compose.ui.unit.Density) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_38 = ((androidx.compose.ui.unit.LayoutDirection) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v41 = v0_51;
            boolean v0_60 = ((androidx.compose.ui.platform.ViewConfiguration) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v42 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_23 = v42.getConstructor();
            long v10_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_21);
            if (v13_17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_17.startReusableNode();
            if (!v13_17.getInserting()) {
                v13_17.useNode();
            } else {
                v13_17.createNode(v3_23);
            }
            int v43_0;
            kotlin.jvm.functions.Function3 v46_0;
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_28;
            v13_17.disableReusing();
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_24 = androidx.compose.runtime.Updater.constructor-impl(v13_17);
            androidx.compose.runtime.Updater.set-impl(v3_24, v9_8, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_24, v14_36, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_24, v15_38, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_24, v0_60, v42.getSetViewConfiguration());
            v13_17.enableReusing();
            v10_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_17)), v13_17, Integer.valueOf(0));
            v13_17.startReplaceableGroup(2058660585);
            v13_17.startReplaceableGroup(390989490);
            if (!p51.o()) {
                v3_28 = v12_21;
                v46_0 = 21;
                v43_0 = 15;
            } else {
                com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_29 = p51.s();
                v43_0 = 15;
                v13_17.startReplaceableGroup(1157296644);
                com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_30 = v13_17.changed(v3_29);
                long v10_18 = v13_17.rememberedValue();
                if ((v3_30 != null) || (v10_18 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v10_18 = Boolean.valueOf(com.yunke.common.utils.e.y(p51.s()));
                    v13_17.updateRememberedValue(v10_18);
                }
                v13_17.endReplaceableGroup();
                long v10_20 = androidx.compose.ui.Modifier.Companion;
                int v21_10 = ((Boolean) v10_18).booleanValue();
                androidx.compose.ui.Modifier v14_39 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_20, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 21)), 0, 2, 0);
                v13_17.startReplaceableGroup(693286680);
                com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_38 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v38.getStart(), v40.getTop(), v13_17, 0);
                v13_17.startReplaceableGroup(-1323940314);
                int v15_43 = ((androidx.compose.ui.unit.Density) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                boolean v0_71 = ((androidx.compose.ui.unit.LayoutDirection) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_17 = ((androidx.compose.ui.platform.ViewConfiguration) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v22_1 = v10_20;
                long v10_21 = v42.getConstructor();
                androidx.compose.ui.Modifier v14_40 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_39);
                if (v13_17.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_17.startReusableNode();
                if (!v13_17.getInserting()) {
                    v13_17.useNode();
                } else {
                    v13_17.createNode(v10_21);
                }
                int v11_17;
                v13_17.disableReusing();
                long v10_22 = androidx.compose.runtime.Updater.constructor-impl(v13_17);
                androidx.compose.runtime.Updater.set-impl(v10_22, v3_38, v42.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v10_22, v15_43, v42.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v10_22, v0_71, v42.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v10_22, v9_17, v42.getSetViewConfiguration());
                v13_17.enableReusing();
                v14_40.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_17)), v13_17, Integer.valueOf(0));
                v13_17.startReplaceableGroup(2058660585);
                if (v21_10 == 0) {
                    v3_28 = v12_21;
                    v46_0 = 21;
                    v11_17 = v22_1;
                    long v10 = 1;
                    v13_17.startReplaceableGroup(2003167378);
                    androidx.compose.ui.graphics.painter.Painter v12_27 = p51.s();
                    androidx.compose.ui.Modifier v14_41 = p51.t();
                    int v15_45 = Boolean.valueOf(p51.u());
                    v13_17.startReplaceableGroup(1618982084);
                    com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_21 = ((v13_17.changed(v12_27) | v13_17.changed(v14_41)) | v13_17.changed(v15_45));
                    androidx.compose.ui.graphics.painter.Painter v12_30 = v13_17.rememberedValue();
                    if ((v9_21 != null) || (v12_30 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v12_30 = com.yunke.helper.ui.voice.VoiceItemRowKt.access$parseDateParts(p51);
                        v13_17.updateRememberedValue(v12_30);
                    }
                    v13_17.endReplaceableGroup();
                    androidx.compose.ui.graphics.painter.Painter v12_31 = ((kotlin.Pair) v12_30);
                    String v48_1 = ((String) v12_31.component2());
                    int v49_2 = com.yunke.helper.compose.theme.AppColors.a;
                    androidx.compose.ui.Modifier v33_6 = v13_17;
                    androidx.compose.material3.TextKt.Text--4IGK_g(((String) v12_31.component1()), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v11_17, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, 0, 13, 0), v49_2.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(21), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v33_6, 3504, 0, 131056);
                    androidx.compose.material3.TextKt.Text--4IGK_g(v48_1, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v11_17, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 19)), 0, 0, 13, 0), v49_2.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(13), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v33_6, 3504, 0, 131056);
                    v13_17 = v33_6;
                    v13_17.endReplaceableGroup();
                } else {
                    v13_17.startReplaceableGroup(2003167056);
                    int v21_15 = v22_1;
                    v11_17 = v21_15;
                    int v49 = 0;
                    v46_0 = 21;
                    v3_28 = v12_21;
                    androidx.compose.ui.Modifier v33_8 = v13_17;
                    androidx.compose.material3.TextKt.Text--4IGK_g("今天", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v21_15, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, 0, 13, 0), com.yunke.helper.compose.theme.AppColors.a.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(21), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v33_8, 3510, 0, 131056);
                    v13_17 = v33_8;
                    v13_17.endReplaceableGroup();
                }
                v13_17.startReplaceableGroup(390990819);
                if (!kotlin.text.StringsKt.isBlank(p51.n())) {
                    com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_33 = p51.n();
                    long v10_28 = new StringBuilder();
                    v10_28.append("备注：");
                    v10_28.append(v9_33);
                    androidx.compose.ui.Modifier v33_10 = v13_17;
                    androidx.compose.material3.TextKt.Text--4IGK_g(v10_28.toString(), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v11_17, 1065353216, 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 21)), 0, 8, 0), com.yunke.helper.compose.theme.AppColors.a.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getRight-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v33_10, 3456, 0, 130544);
                    v13_17 = v33_10;
                }
                v13_17.endReplaceableGroup();
                v13_17.endReplaceableGroup();
                v13_17.endNode();
                v13_17.endReplaceableGroup();
                v13_17.endReplaceableGroup();
            }
            v13_17.endReplaceableGroup();
            androidx.compose.ui.Modifier v14_55 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_39 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.graphics.painter.Painter v12_40 = ((float) v43_0);
            com.yunke.helper.compose.theme.AppColors v60_1 = v9_39;
            int v21_21 = v12_40;
            boolean v0_82 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_55, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) v46_0)), 0, 2, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 0, 0, 13, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 5)))), v9_39.G0(), 0, 2, 0), androidx.compose.ui.unit.Dp.constructor-impl(v12_40), androidx.compose.ui.unit.Dp.constructor-impl(((float) 17)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 17)));
            v13_17.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_45 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v38.getTop(), v40.getStart(), v13_17, 0);
            v13_17.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v12_44 = ((androidx.compose.ui.unit.Density) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_25 = ((androidx.compose.ui.unit.LayoutDirection) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_44 = ((androidx.compose.ui.platform.ViewConfiguration) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_30 = v0_82;
            boolean v0_83 = v42.getConstructor();
            int v17_22 = v14_55;
            androidx.compose.ui.Modifier v14_59 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_30);
            if (v13_17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_17.startReusableNode();
            if (!v13_17.getInserting()) {
                v13_17.useNode();
            } else {
                v13_17.createNode(v0_83);
            }
            v13_17.disableReusing();
            boolean v0_84 = androidx.compose.runtime.Updater.constructor-impl(v13_17);
            androidx.compose.runtime.Updater.set-impl(v0_84, v9_45, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_84, v12_44, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_84, v11_25, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_84, v10_44, v42.getSetViewConfiguration());
            v13_17.enableReusing();
            v14_59.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_17)), v13_17, Integer.valueOf(0));
            v13_17.startReplaceableGroup(2058660585);
            boolean v0_88 = v40.getTop();
            v13_17.startReplaceableGroup(693286680);
            boolean v0_89 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v38.getStart(), v0_88, v13_17, 48);
            v13_17.startReplaceableGroup(-1323940314);
            long v10_49 = ((androidx.compose.ui.unit.Density) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.graphics.painter.Painter v12_47 = ((androidx.compose.ui.unit.LayoutDirection) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v14_65 = ((androidx.compose.ui.platform.ViewConfiguration) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v15_51 = v42.getConstructor();
            int v11_27 = androidx.compose.ui.layout.LayoutKt.materializerOf(v17_22);
            if (v13_17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_17.startReusableNode();
            if (!v13_17.getInserting()) {
                v13_17.useNode();
            } else {
                v13_17.createNode(v15_51);
            }
            v13_17.disableReusing();
            int v15_52 = androidx.compose.runtime.Updater.constructor-impl(v13_17);
            androidx.compose.runtime.Updater.set-impl(v15_52, v0_89, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_52, v10_49, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_52, v12_47, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_52, v14_65, v42.getSetViewConfiguration());
            v13_17.enableReusing();
            v11_27.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_17)), v13_17, Integer.valueOf(0));
            v13_17.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_53 = v40.getCenterVertically();
            androidx.compose.ui.Modifier v14_68 = v17_22;
            int v11_28 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_68, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 9)), 0, 0, 13, 0);
            v13_17.startReplaceableGroup(693286680);
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_54 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v38.getStart(), v9_53, v13_17, 48);
            v13_17.startReplaceableGroup(-1323940314);
            androidx.compose.ui.graphics.painter.Painter v12_53 = ((androidx.compose.ui.unit.Density) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_57 = ((androidx.compose.ui.unit.LayoutDirection) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.foundation.layout.RowScopeInstance v39 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            boolean v0_99 = ((androidx.compose.ui.platform.ViewConfiguration) v13_17.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v10_55 = v42.getConstructor();
            int v11_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_28);
            if (v13_17.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_17.startReusableNode();
            if (!v13_17.getInserting()) {
                v13_17.useNode();
            } else {
                v13_17.createNode(v10_55);
            }
            androidx.compose.ui.Modifier v37_3;
            v13_17.disableReusing();
            long v10_56 = androidx.compose.runtime.Updater.constructor-impl(v13_17);
            int v17_24 = v14_68;
            androidx.compose.runtime.Updater.set-impl(v10_56, v9_54, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_56, v12_53, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_56, v15_57, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_56, v0_99, v42.getSetViewConfiguration());
            v13_17.enableReusing();
            v11_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_17)), v13_17, Integer.valueOf(0));
            v13_17.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceAnimIcon(p52, v13_17, ((v37_1 >> 3) & 14));
            androidx.compose.ui.Modifier v14_75 = v17_24;
            androidx.compose.ui.Modifier v37_2 = v14_75;
            androidx.compose.ui.Modifier v33_11 = v13_17;
            boolean v0_109 = v21_21;
            androidx.compose.material3.TextKt.Text--4IGK_g(com.yunke.helper.ui.voice.VoiceItemRowKt.formatDuration(p51.p()), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_75, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 0, 0, 14, 0), v60_1.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v33_11, 3504, 0, 131056);
            String v13_1 = v33_11;
            v13_1.endReplaceableGroup();
            v13_1.endNode();
            v13_1.endReplaceableGroup();
            v13_1.endReplaceableGroup();
            int v15_59 = v37_2;
            androidx.compose.ui.Modifier v14_80 = v15_59;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v39, v15_59, 1065353216, 0, 2, 0), v13_1, 0);
            v13_1.startReplaceableGroup(-1878103816);
            if (!p53) {
                v37_3 = v14_80;
            } else {
                androidx.compose.ui.graphics.painter.Painter v12_55 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231944, v13_1, 0);
                v37_3 = v14_80;
                androidx.compose.ui.Modifier v14_82 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_80, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 23)), 0, 11, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 32)));
                v13_1.startReplaceableGroup(1618982084);
                long v10_67 = ((v13_1.changed(v3_28) | v13_1.changed(p51)) | v13_1.changed(p55));
                int v11_37 = v13_1.rememberedValue();
                if ((v10_67 != 0) || (v11_37 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v11_37 = new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$1$2$1(p51, p55, v3_28);
                    v13_1.updateRememberedValue(v11_37);
                }
                v13_1.endReplaceableGroup();
                androidx.compose.ui.Modifier v19_1 = v13_1;
                androidx.compose.foundation.ImageKt.Image(v12_55, "转文字", androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v14_82, 0, 0, 0, ((kotlin.jvm.functions.Function0) v11_37), 7, 0), 0, 0, 0, 0, v19_1, 56, 120);
                v13_1 = v19_1;
            }
            long v10_0;
            v13_1.endReplaceableGroup();
            if (!p52) {
                v10_0 = 2131231948;
            } else {
                v10_0 = 2131232555;
            }
            long v10_1;
            androidx.compose.ui.graphics.painter.Painter v12_0 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(v10_0, v13_1, 0);
            if (!p52) {
                v10_1 = "播放";
            } else {
                v10_1 = "暂停";
            }
            androidx.compose.ui.Modifier v14_3 = v37_3;
            int v16_2 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_3, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 3)), 0, 0, 13, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 30)));
            v13_1.startReplaceableGroup(511388516);
            int v15_7 = (v13_1.changed(p54) | v13_1.changed(p51));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_0 = v13_1.rememberedValue();
            if ((v15_7 != 0) || (v9_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v9_0 = new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$1$3$1(p54, p51);
                v13_1.updateRememberedValue(v9_0);
            }
            v13_1.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2 v9_3 = v14_3;
            androidx.compose.ui.Modifier v19_5 = v13_1;
            androidx.compose.foundation.ImageKt.Image(v12_0, v10_1, androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v16_2, 0, 0, 0, ((kotlin.jvm.functions.Function0) v9_0), 7, 0), 0, 0, 0, 0, v19_5, 8, 120);
            String v13_3 = v19_5;
            v13_3.endReplaceableGroup();
            v13_3.endNode();
            v13_3.endReplaceableGroup();
            v13_3.endReplaceableGroup();
            v13_3.startReplaceableGroup(2003171223);
            if (com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow$lambda$0(v3_28)) {
                com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_1 = v40.getCenterVertically();
                long v10_4 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_3, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 17)), 0, 0, 13, 0);
                v13_3.startReplaceableGroup(693286680);
                com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v38.getStart(), v3_1, v13_3, 48);
                v13_3.startReplaceableGroup(-1323940314);
                androidx.compose.ui.graphics.painter.Painter v12_8 = ((androidx.compose.ui.unit.Density) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.Modifier v14_11 = ((androidx.compose.ui.unit.LayoutDirection) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v15_15 = ((androidx.compose.ui.platform.ViewConfiguration) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v11_5 = v42.getConstructor();
                long v10_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_4);
                if (v13_3.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_3.startReusableNode();
                if (!v13_3.getInserting()) {
                    v13_3.useNode();
                } else {
                    v13_3.createNode(v11_5);
                }
                v13_3.disableReusing();
                int v11_6 = androidx.compose.runtime.Updater.constructor-impl(v13_3);
                int v21_4 = v0_109;
                androidx.compose.runtime.Updater.set-impl(v11_6, v3_2, v42.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_6, v12_8, v42.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_6, v14_11, v42.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_6, v15_15, v42.getSetViewConfiguration());
                v13_3.enableReusing();
                v10_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_3)), v13_3, Integer.valueOf(0));
                v13_3.startReplaceableGroup(2058660585);
                if (p51.r().length() != 0) {
                    v13_3.startReplaceableGroup(-1878102083);
                    androidx.compose.ui.Modifier v33_1 = v13_3;
                    androidx.compose.material3.TextKt.Text--4IGK_g(p51.r(), 0, v60_1.O3(), androidx.compose.ui.unit.TextUnitKt.getSp(14), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v33_1, 3456, 0, 131058);
                    v13_3 = v33_1;
                    v13_3.endReplaceableGroup();
                } else {
                    v13_3.startReplaceableGroup(-1878102323);
                    androidx.compose.ui.Modifier v19_8 = v13_3;
                    androidx.compose.material3.ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v9_3, androidx.compose.ui.unit.Dp.constructor-impl(v21_4)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4609434218613702656)), 0, 0, v19_8, 390, 26);
                    v13_3 = v19_8;
                    v13_3.endReplaceableGroup();
                }
                v13_3.endReplaceableGroup();
                v13_3.endNode();
                v13_3.endReplaceableGroup();
                v13_3.endReplaceableGroup();
            }
            v13_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_3, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 13)), 0, 0, 13, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 1))), androidx.compose.ui.graphics.ColorKt.Color(4294046193), 0, 2, 0), v13_3, 0);
            boolean v0_20 = v40.getCenterVertically();
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v9_3, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 18)), 0, 0, 13, 0);
            v13_3.startReplaceableGroup(693286680);
            boolean v0_21 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v38.getStart(), v0_20, v13_3, 48);
            v13_3.startReplaceableGroup(-1323940314);
            long v10_13 = ((androidx.compose.ui.unit.Density) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_10 = ((androidx.compose.ui.unit.LayoutDirection) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.graphics.painter.Painter v12_14 = ((androidx.compose.ui.platform.ViewConfiguration) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v14_19 = v42.getConstructor();
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_9);
            if (v13_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_3.startReusableNode();
            if (!v13_3.getInserting()) {
                v13_3.useNode();
            } else {
                v13_3.createNode(v14_19);
            }
            v13_3.disableReusing();
            androidx.compose.ui.Modifier v14_20 = androidx.compose.runtime.Updater.constructor-impl(v13_3);
            androidx.compose.runtime.Updater.set-impl(v14_20, v0_21, v42.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_20, v10_13, v42.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_20, v11_10, v42.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_20, v12_14, v42.getSetViewConfiguration());
            v13_3.enableReusing();
            v3_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_3)), v13_3, Integer.valueOf(0));
            v13_3.startReplaceableGroup(2058660585);
            v13_3.startReplaceableGroup(511388516);
            boolean v0_30 = (v13_3.changed(p57) | v13_3.changed(p51));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_12 = v13_3.rememberedValue();
            if ((v0_30) || (v3_12 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_12 = new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$1$1(p57, p51);
                v13_3.updateRememberedValue(v3_12);
            }
            v13_3.endReplaceableGroup();
            int v16_14 = v13_3;
            com.yunke.helper.ui.voice.VoiceItemRowKt.ActionEntry(2131231945, "群发", ((kotlin.jvm.functions.Function0) v3_12), 0, v16_14, 48, 8);
            String v13_8 = v16_14;
            v13_8.startReplaceableGroup(511388516);
            boolean v0_36 = (v13_8.changed(p56) | v13_8.changed(p51));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_15 = v13_8.rememberedValue();
            if ((v0_36) || (v3_15 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_15 = new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$2$1(p56, p51);
                v13_8.updateRememberedValue(v3_15);
            }
            v13_8.endReplaceableGroup();
            androidx.compose.ui.Modifier v14_23 = v9_3;
            androidx.compose.ui.Modifier v37_0 = v14_23;
            int v16_16 = v13_8;
            com.yunke.helper.ui.voice.VoiceItemRowKt.ActionEntry(2131231946, "备注", ((kotlin.jvm.functions.Function0) v3_15), androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_23, androidx.compose.ui.unit.Dp.constructor-impl(((float) 33)), 0, 0, 0, 14, 0), v16_16, 3120, 0);
            String v13_10 = v16_16;
            int v15_29 = v37_0;
            androidx.compose.ui.Modifier v14_26 = v15_29;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v39, v15_29, 1065353216, 0, 2, 0), v13_10, 0);
            androidx.compose.ui.graphics.painter.Painter v12_17 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131232554, v13_10, 0);
            int v15_30 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(v14_26, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)));
            v13_10.startReplaceableGroup(511388516);
            boolean v0_48 = (v13_10.changed(p58) | v13_10.changed(p51));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1 v3_19 = v13_10.rememberedValue();
            if ((v0_48) || (v3_19 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_19 = new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$1$2$3$3$1(p58, p51);
                v13_10.updateRememberedValue(v3_19);
            }
            v13_10.endReplaceableGroup();
            v33_5 = v13_10;
            androidx.compose.foundation.ImageKt.Image(v12_17, "更多", androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v15_30, 0, 0, 0, ((kotlin.jvm.functions.Function0) v3_19), 7, 0), 0, 0, 0, 0, v33_5, 56, 120);
            v33_5.endReplaceableGroup();
            v33_5.endNode();
            v33_5.endReplaceableGroup();
            v33_5.endReplaceableGroup();
            v33_5.endReplaceableGroup();
            v33_5.endNode();
            v33_5.endReplaceableGroup();
            v33_5.endReplaceableGroup();
            v33_5.endReplaceableGroup();
            v33_5.endNode();
            v33_5.endReplaceableGroup();
            v33_5.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v9_4 = v41;
        }
        androidx.compose.ui.graphics.painter.Painter v12_18 = v33_5.endRestartGroup();
        if (v12_18 != null) {
            v12_18.updateScope(new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRow$2(p51, p52, p53, p54, p55, p56, p57, p58, v9_4, p61, p62));
            return;
        } else {
            return;
        }
    }

    private static final boolean VoiceItemRow$lambda$0(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void VoiceItemRow$lambda$1(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void VoiceItemRowPreview(androidx.compose.runtime.Composer p25, int p26)
    {
        androidx.compose.runtime.Composer v11 = p25.startRestartGroup(-141272963);
        if ((p26 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-141272963, p26, -1, "com.yunke.helper.ui.voice.VoiceItemRowPreview (VoiceItemRow.kt:283)");
            }
            boolean v1_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.F0(), 0, 2, 0);
            v11.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.voice.VoiceUiModel v2_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v11, 0);
            v11.startReplaceableGroup(-1323940314);
            int v3_9 = ((androidx.compose.ui.unit.Density) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$6 v5_5 = ((androidx.compose.ui.unit.LayoutDirection) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$7 v6_5 = ((androidx.compose.ui.platform.ViewConfiguration) v11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$8 v7_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$9 v8_3 = v7_2.getConstructor();
            boolean v1_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_5);
            if (v11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11.startReusableNode();
            if (!v11.getInserting()) {
                v11.useNode();
            } else {
                v11.createNode(v8_3);
            }
            v11.disableReusing();
            com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$9 v8_4 = androidx.compose.runtime.Updater.constructor-impl(v11);
            androidx.compose.runtime.Updater.set-impl(v8_4, v2_10, v7_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_4, v3_9, v7_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_4, v5_5, v7_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_4, v6_5, v7_2.getSetViewConfiguration());
            v11.enableReusing();
            v1_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11)), v11, Integer.valueOf(0));
            v11.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.VoiceUiModel v2_17 = new com.yunke.helper.ui.voice.VoiceUiModel;
            v2_17("1", "1", "2026年08月31日", 1, 35, "客户回访", "/voice/a.amr", 0, "", 0, 512, 0);
            com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow(v2_17, 1, 1, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$1.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$2.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$3.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$4.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$5.a, 0, v11, 14380470, 256);
            com.yunke.helper.ui.voice.VoiceUiModel v2_1 = new com.yunke.helper.ui.voice.VoiceUiModel;
            v2_1("2", "2", "2026-08-31", 0, 5, "", "/voice/b.amr", 1, "喂你好，我是", 0, 512, 0);
            com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow(v2_1, 0, 1, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$6.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$7.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$8.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$9.a, com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$1$10.a, 0, v11, 14380470, 256);
            v11.endReplaceableGroup();
            v11.endNode();
            v11.endReplaceableGroup();
            v11.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v11.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.voice.VoiceItemRowKt$VoiceItemRowPreview$2(p26));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$ActionEntry(int p0, String p1, kotlin.jvm.functions.Function0 p2, androidx.compose.ui.Modifier p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.voice.VoiceItemRowKt.ActionEntry(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$VoiceAnimIcon(boolean p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceAnimIcon(p0, p1, p2);
        return;
    }

    public static final synthetic int access$VoiceAnimIcon$lambda$20(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceAnimIcon$lambda$20(p0);
    }

    public static final synthetic void access$VoiceAnimIcon$lambda$21(androidx.compose.runtime.MutableState p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceAnimIcon$lambda$21(p0, p1);
        return;
    }

    public static final synthetic boolean access$VoiceItemRow$lambda$0(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow$lambda$0(p0);
    }

    public static final synthetic void access$VoiceItemRow$lambda$1(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRow$lambda$1(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceItemRowPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceItemRowKt.VoiceItemRowPreview(p0, p1);
        return;
    }

    public static final synthetic kotlin.Pair access$parseDateParts(com.yunke.helper.ui.voice.VoiceUiModel p0)
    {
        return com.yunke.helper.ui.voice.VoiceItemRowKt.parseDateParts(p0);
    }

    private static final String formatDuration(int p4)
    {
        String v0_1;
        String v0_0 = (p4 / 60);
        String v4_1 = (p4 % 60);
        if (v0_0 < 10) {
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("0");
            v3_1.append(v0_0);
            v0_1 = v3_1.toString();
        } else {
            v0_1 = String.valueOf(v0_0);
        }
        String v4_2;
        if (v4_1 < 10) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("0");
            v2_1.append(v4_1);
            v4_2 = v2_1.toString();
        } else {
            v4_2 = String.valueOf(v4_1);
        }
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append(v0_1);
        v1_2.append(":");
        v1_2.append(v4_2);
        return v1_2.toString();
    }

    private static final kotlin.Pair parseDateParts(com.yunke.helper.ui.voice.VoiceUiModel p8)
    {
        String v0_0 = p8.s();
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p8.t(), "1")) && ((!p8.u()) || (!kotlin.text.StringsKt.contains$default(v0_0, "年", 0, 2, 0)))) {
            kotlin.Pair v8_6 = v0_0.substring((kotlin.text.StringsKt.indexOf$default(v0_0, "-", 0, 0, 6, 0) + 1), kotlin.text.StringsKt.lastIndexOf$default(v0_0, "-", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "this as java.lang.String…ing(startIndex, endIndex)");
            String v1_6 = new StringBuilder();
            v1_6.append(v8_6);
            v1_6.append("月");
            kotlin.Pair v8_8 = v1_6.toString();
            String v0_1 = v0_0.substring((kotlin.text.StringsKt.lastIndexOf$default(v0_0, "-", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "this as java.lang.String).substring(startIndex)");
            return kotlin.TuplesKt.to(v0_1, v8_8);
        } else {
            kotlin.Pair v8_12 = v0_0.substring((kotlin.text.StringsKt.indexOf$default(v0_0, "年", 0, 0, 6, 0) + 1), (kotlin.text.StringsKt.indexOf$default(v0_0, "月", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_12, "this as java.lang.String…ing(startIndex, endIndex)");
            String v0_2 = v0_0.substring((kotlin.text.StringsKt.indexOf$default(v0_0, "月", 0, 0, 6, 0) + 1), kotlin.text.StringsKt.indexOf$default(v0_0, "日", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "this as java.lang.String…ing(startIndex, endIndex)");
            return kotlin.TuplesKt.to(v0_2, v8_12);
        }
    }
}
