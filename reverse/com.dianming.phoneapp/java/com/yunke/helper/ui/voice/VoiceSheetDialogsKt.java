package com.yunke.helper.ui.voice;
public final class VoiceSheetDialogsKt {
    private static final long EditLineGray;
    private static final long HintGray;
    private static final long PillGray;
    private static final long RowDividerGray;
    private static final long SectionDividerGray;
    private static final long TextBlack;

    static VoiceSheetDialogsKt()
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.TextBlack = androidx.compose.ui.graphics.ColorKt.Color(4281545523);
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RowDividerGray = androidx.compose.ui.graphics.ColorKt.Color(4293848814);
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.SectionDividerGray = androidx.compose.ui.graphics.ColorKt.Color(4294178038);
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.EditLineGray = androidx.compose.ui.graphics.ColorKt.Color(4293783021);
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillGray = androidx.compose.ui.graphics.ColorKt.Color(4294111986);
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.HintGray = androidx.compose.ui.graphics.ColorKt.Color(4291611852);
        return;
    }

    private static final void CancelRow(kotlin.jvm.functions.Function0 p28, androidx.compose.runtime.Composer p29, int p30)
    {
        androidx.compose.ui.Modifier v4_2;
        String v3_3 = p29.startRestartGroup(-1840607105);
        if ((p30 & 14) != 0) {
            v4_2 = p30;
        } else {
            androidx.compose.ui.Modifier v4_1;
            if (!v3_3.changedInstance(p28)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_2 = (v4_1 | p30);
        }
        if (((v4_2 & 11) == 2) && (v3_3.getSkipping())) {
            v3_3.skipToGroupEnd();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$CancelRow$2 v24_0 = v3_3;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1840607105, v4_2, -1, "com.yunke.helper.ui.voice.CancelRow (VoiceSheetDialogs.kt:130)");
            }
            long v7 = androidx.compose.ui.unit.TextUnitKt.getSp(16);
            boolean v2_5 = androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk();
            long v12_0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
            v3_3.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v4_5 = v3_3.changed(p28);
            int v9_1 = v3_3.rememberedValue();
            if ((v4_5 != null) || (v9_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v9_1 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$CancelRow$1$1(p28);
                v3_3.updateRememberedValue(v9_1);
            }
            v3_3.endReplaceableGroup();
            v24_0 = v3_3;
            androidx.compose.material3.TextKt.Text--4IGK_g("取消", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v12_0, 0, 0, 0, ((kotlin.jvm.functions.Function0) v9_1), 7, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 19)), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 23)), 5, 0), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.TextBlack, v7, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v2_5), 0, 0, 0, 0, 0, 0, 0, v24_0, 3462, 0, 130544);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_1 = v24_0.endRestartGroup();
        if (v2_1) {
            v2_1.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$CancelRow$2(p28, p30));
            return;
        } else {
            return;
        }
    }

    private static final void PillButton(String p30, kotlin.jvm.functions.Function0 p31, androidx.compose.ui.Modifier p32, androidx.compose.runtime.Composer p33, int p34, int p35)
    {
        int v5_1;
        androidx.compose.runtime.ScopeUpdateScope v3_0;
        boolean v1_3 = p33.startRestartGroup(1284688234);
        if ((p35 & 1) == 0) {
            v5_1 = p30;
            if ((p34 & 14) != 0) {
                v3_0 = p34;
            } else {
                androidx.compose.runtime.ScopeUpdateScope v3_5;
                if (!v1_3.changed(p30)) {
                    v3_5 = 2;
                } else {
                    v3_5 = 4;
                }
                v3_0 = (v3_5 | p34);
            }
        } else {
            v3_0 = (p34 | 6);
            v5_1 = p30;
        }
        if ((p35 & 2) == 0) {
            if ((p34 & 112) == 0) {
                androidx.compose.ui.Modifier v6_5;
                if (!v1_3.changedInstance(p31)) {
                    v6_5 = 16;
                } else {
                    v6_5 = 32;
                }
                v3_0 |= v6_5;
            }
        } else {
            v3_0 |= 48;
        }
        int v8_1;
        androidx.compose.ui.Modifier v6_6 = (p35 & 4);
        if (v6_6 == null) {
            if ((p34 & 896) != 0) {
                v8_1 = p32;
            } else {
                long v9_1;
                v8_1 = p32;
                if (!v1_3.changed(p32)) {
                    v9_1 = 128;
                } else {
                    v9_1 = 256;
                }
                v3_0 |= v9_1;
            }
        } else {
            v3_0 |= 384;
        }
        if (((v3_0 & 731) == 146) && (v1_3.getSkipping())) {
            v1_3.skipToGroupEnd();
            String v26_1 = v1_3;
            androidx.compose.runtime.ScopeUpdateScope v3_4 = v8_1;
        } else {
            androidx.compose.ui.Modifier v6_7;
            if (v6_6 == null) {
                v6_7 = v8_1;
            } else {
                v6_7 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1284688234, v3_0, -1, "com.yunke.helper.ui.voice.PillButton (VoiceSheetDialogs.kt:146)");
            }
            long v9_5 = androidx.compose.ui.unit.TextUnitKt.getSp(16);
            int v17_1 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(v6_7, androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 21)))), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillGray, 0, 2, 0);
            v1_3.startReplaceableGroup(1157296644);
            androidx.compose.runtime.ScopeUpdateScope v0_12 = v1_3.changed(p31);
            int v11_5 = v1_3.rememberedValue();
            if ((v0_12 != null) || (v11_5 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v11_5 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$PillButton$1$1(p31);
                v1_3.updateRememberedValue(v11_5);
            }
            v1_3.endReplaceableGroup();
            androidx.compose.runtime.ScopeUpdateScope v0_2 = v6_7;
            v26_1 = v1_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_1, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v17_1, 0, 0, 0, ((kotlin.jvm.functions.Function0) v11_5), 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 37)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 14))), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.TextBlack, v9_5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, ((v3_0 & 14) | 3456), 0, 131056);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_4 = v0_2;
        }
        androidx.compose.ui.Modifier v6_1 = v26_1.endRestartGroup();
        if (v6_1 != null) {
            v6_1.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$PillButton$2(p30, p31, v3_4, p34, p35));
            return;
        } else {
            return;
        }
    }

    private static final void PillButtonRow(kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13, androidx.compose.runtime.Composer p14, int p15)
    {
        int v14_2;
        androidx.compose.runtime.Composer v4 = p14.startRestartGroup(927222724);
        if ((p15 & 14) != 0) {
            v14_2 = p15;
        } else {
            int v14_1;
            if (!v4.changedInstance(p12)) {
                v14_1 = 2;
            } else {
                v14_1 = 4;
            }
            v14_2 = (v14_1 | p15);
        }
        if ((p15 & 112) == 0) {
            String v1_9;
            if (!v4.changedInstance(p13)) {
                v1_9 = 16;
            } else {
                v1_9 = 32;
            }
            v14_2 |= v1_9;
        }
        if (((v14_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v2_1 = p13;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(927222724, v14_2, -1, "com.yunke.helper.ui.voice.PillButtonRow (VoiceSheetDialogs.kt:169)");
            }
            androidx.compose.ui.Modifier$Companion v0_1 = androidx.compose.ui.Modifier.Companion;
            String v1_15 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_1, 0, 1, 0);
            v4.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v7 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.runtime.ScopeUpdateScope v2_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7.getTopStart(), 0, v4, 0);
            v4.startReplaceableGroup(-1323940314);
            int v5_5 = ((androidx.compose.ui.unit.Density) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_3 = ((androidx.compose.ui.unit.LayoutDirection) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.foundation.layout.BoxScopeInstance v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v9 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v10_0 = v9.getConstructor();
            String v1_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_15);
            if (v4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4.startReusableNode();
            if (!v4.getInserting()) {
                v4.useNode();
            } else {
                v4.createNode(v10_0);
            }
            v4.disableReusing();
            androidx.compose.runtime.Composer v10_1 = androidx.compose.runtime.Updater.constructor-impl(v4);
            androidx.compose.runtime.Updater.set-impl(v10_1, v2_7, v9.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_5, v9.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_3, v9.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_3, v9.getSetViewConfiguration());
            v4.enableReusing();
            v1_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4)), v4, Integer.valueOf(0));
            v4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxScopeInstance v8_0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillButton("取消", p12, v8_0.align(v0_1, v7.getCenterStart()), v4, (((v14_2 << 3) & 112) | 6), 0);
            v2_1 = p13;
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillButton("确定", p13, v8_0.align(v0_1, v7.getCenterEnd()), v4, ((v14_2 & 112) | 6), 0);
            v4.endReplaceableGroup();
            v4.endNode();
            v4.endReplaceableGroup();
            v4.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v13_2 = v4.endRestartGroup();
        if (v13_2) {
            v13_2.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$PillButtonRow$2(p12, v2_1, p15));
            return;
        } else {
            return;
        }
    }

    private static final void RemarkCardBody(String p67, String p68, String p69, boolean p70, kotlin.jvm.functions.Function1 p71, kotlin.jvm.functions.Function0 p72, androidx.compose.runtime.Composer p73, int p74, int p75)
    {
        boolean v4_1;
        kotlin.jvm.functions.Function1 v5_0;
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$4 v1_4 = p73.startRestartGroup(-1262485357);
        int v2_4 = (p75 & 1);
        if (v2_4 == 0) {
            if ((p74 & 14) != 0) {
                v4_1 = p67;
                v5_0 = p74;
            } else {
                kotlin.jvm.functions.Function1 v5_3;
                v4_1 = p67;
                if (!v1_4.changed(p67)) {
                    v5_3 = 2;
                } else {
                    v5_3 = 4;
                }
                v5_0 = (v5_3 | p74);
            }
        } else {
            v5_0 = (p74 | 6);
            v4_1 = p67;
        }
        kotlin.jvm.functions.Function0 v8_2;
        int v6_8 = (p75 & 2);
        if (v6_8 == 0) {
            if ((p74 & 112) != 0) {
                v8_2 = p68;
            } else {
                String v9_5;
                v8_2 = p68;
                if (!v1_4.changed(p68)) {
                    v9_5 = 16;
                } else {
                    v9_5 = 32;
                }
                v5_0 |= v9_5;
            }
        } else {
            v5_0 |= 48;
        }
        float v10_14;
        String v9_7 = (p75 & 4);
        if (v9_7 == null) {
            if ((p74 & 896) != 0) {
                v10_14 = p69;
            } else {
                androidx.compose.ui.Modifier v11_11;
                v10_14 = p69;
                if (!v1_4.changed(p69)) {
                    v11_11 = 128;
                } else {
                    v11_11 = 256;
                }
                v5_0 |= v11_11;
            }
        } else {
            v5_0 |= 384;
        }
        long v12_14;
        androidx.compose.ui.Modifier v11_12 = (p75 & 8);
        if (v11_12 == null) {
            if ((p74 & 7168) != 0) {
                v12_14 = p70;
            } else {
                androidx.compose.ui.text.TextStyle v13_12;
                v12_14 = p70;
                if (!v1_4.changed(p70)) {
                    v13_12 = 1024;
                } else {
                    v13_12 = 2048;
                }
                v5_0 |= v13_12;
            }
        } else {
            v5_0 |= 3072;
        }
        int v14_18;
        androidx.compose.ui.text.TextStyle v13_13 = (p75 & 16);
        if (v13_13 == null) {
            if ((57344 & p74) != 0) {
                v14_18 = p71;
            } else {
                int v15_23;
                v14_18 = p71;
                if (!v1_4.changedInstance(p71)) {
                    v15_23 = 8192;
                } else {
                    v15_23 = 16384;
                }
                v5_0 |= v15_23;
            }
        } else {
            v5_0 |= 24576;
        }
        String v3_1;
        int v15_24 = (p75 & 32);
        if (v15_24 == 0) {
            v3_1 = p72;
            if ((p74 & 458752) == 0) {
                float v17_9;
                if (!v1_4.changedInstance(p72)) {
                    v17_9 = 65536;
                } else {
                    v17_9 = 131072;
                }
                v5_0 |= v17_9;
            }
        } else {
            v5_0 |= 196608;
            v3_1 = p72;
        }
        if (((v5_0 & 374491) == 74898) && (v1_4.getSkipping())) {
            v1_4.skipToGroupEnd();
            String v9_8 = v1_4;
            int v6_16 = v3_1;
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$4 v1_0 = v4_1;
            int v2_0 = v8_2;
            String v3_0 = v10_14;
            boolean v4_0 = v12_14;
            kotlin.jvm.functions.Function1 v5_1 = v14_18;
        } else {
            boolean v0_1;
            if (v2_4 == 0) {
                v0_1 = v4_1;
            } else {
                v0_1 = "输入备注名称";
            }
            int v2_1;
            if (v6_8 == 0) {
                v2_1 = v8_2;
            } else {
                v2_1 = "确定";
            }
            boolean v4_2;
            if (v9_7 == null) {
                v4_2 = v10_14;
            } else {
                v4_2 = "";
            }
            boolean v33;
            if (v11_12 == null) {
                v33 = v12_14;
            } else {
                v33 = 0;
            }
            kotlin.jvm.functions.Function0 v8_0;
            if (v13_13 == null) {
                v8_0 = v14_18;
            } else {
                v8_0 = com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$1.a;
            }
            if (v15_24 != 0) {
                v3_1 = com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$2.a;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1262485357, v5_0, -1, "com.yunke.helper.ui.voice.RemarkCardBody (VoiceSheetDialogs.kt:236)");
            }
            String v9_2 = new Object[] {v4_2});
            v1_4.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier v11_1 = v1_4.changed(v4_2);
            long v12_0 = v1_4.rememberedValue();
            if ((v11_1 != null) || (v12_0 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v12_0 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$text$2$1(v4_2);
                v1_4.updateRememberedValue(v12_0);
            }
            v1_4.endReplaceableGroup();
            int v71_1 = v1_4;
            String v9_3 = v71_1;
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$4 v1_2 = ((androidx.compose.runtime.MutableState) androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(v9_2, 0, 0, ((kotlin.jvm.functions.Function0) v12_0), v71_1, 8, 6));
            androidx.compose.ui.Alignment$Companion v34 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v11_5 = v34.getCenterHorizontally();
            long v12_3 = androidx.compose.ui.Modifier.Companion;
            int v6_7 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_3, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 21)), 0, 2, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)))), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0, 2, 0), 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 37)), 7, 0);
            v9_3.startReplaceableGroup(-483455358);
            float v10_10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v11_5, v9_3, 48);
            v9_3.startReplaceableGroup(-1323940314);
            int v14_6 = ((androidx.compose.ui.unit.Density) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v11_9 = ((androidx.compose.ui.unit.LayoutDirection) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.text.TextStyle v13_4 = ((androidx.compose.ui.platform.ViewConfiguration) v9_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v35 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_1 = v35.getConstructor();
            int v6_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_7);
            if (v9_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_3.startReusableNode();
            if (!v9_3.getInserting()) {
                v9_3.useNode();
            } else {
                v9_3.createNode(v15_1);
            }
            boolean v0_13;
            String v3_3;
            v9_3.disableReusing();
            int v15_2 = androidx.compose.runtime.Updater.constructor-impl(v9_3);
            String v73_2 = v0_1;
            androidx.compose.runtime.Updater.set-impl(v15_2, v10_10, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_2, v14_6, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_2, v11_9, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_2, v13_4, v35.getSetViewConfiguration());
            v9_3.enableReusing();
            v6_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_3)), v9_3, Integer.valueOf(0));
            v9_3.startReplaceableGroup(2058660585);
            float v10_12 = com.yunke.helper.ui.voice.VoiceSheetDialogsKt.TextBlack;
            int v66 = v2_1;
            float v29_0 = v9_3;
            kotlin.jvm.functions.Function0 v8_3 = v73_2;
            String v73_3 = v4_2;
            int v2_3 = v8_0;
            int v71_2 = v3_1;
            int v6_15 = v12_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v8_3, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v12_3, 0, 1, 0), 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 30)), 0, 0, 13, 0), v10_12, androidx.compose.ui.unit.TextUnitKt.getSp(18), 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, v29_0, ((v5_0 & 14) | 3504), 0, 130544);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$4 v28_3 = v8_3;
            v9_8 = v29_0;
            v9_8.startReplaceableGroup(279247377);
            if (!v33) {
                v3_3 = 733328855;
                v0_13 = 45;
            } else {
                long v12_9 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_15, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 45)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 26)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 45)), 0, 8, 0);
                int v14_9 = v34.getCenterStart();
                v9_8.startReplaceableGroup(733328855);
                int v14_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v14_9, 0, v9_8, 6);
                v9_8.startReplaceableGroup(-1323940314);
                kotlin.jvm.functions.Function0 v8_8 = ((androidx.compose.ui.unit.Density) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                androidx.compose.ui.text.TextStyle v13_9 = ((androidx.compose.ui.unit.LayoutDirection) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v15_11 = ((androidx.compose.ui.platform.ViewConfiguration) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                boolean v0_14 = v35.getConstructor();
                long v12_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_9);
                if (v9_8.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v9_8.startReusableNode();
                if (!v9_8.getInserting()) {
                    v9_8.useNode();
                } else {
                    v9_8.createNode(v0_14);
                }
                v9_8.disableReusing();
                boolean v0_15 = androidx.compose.runtime.Updater.constructor-impl(v9_8);
                androidx.compose.runtime.Updater.set-impl(v0_15, v14_10, v35.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v0_15, v8_8, v35.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v0_15, v13_9, v35.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v0_15, v15_11, v35.getSetViewConfiguration());
                v9_8.enableReusing();
                v12_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_8)), v9_8, Integer.valueOf(0));
                v9_8.startReplaceableGroup(2058660585);
                kotlin.jvm.functions.Function0 v8_9 = com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RemarkCardBody$lambda$6(v1_2);
                androidx.compose.ui.text.TextStyle v13_10 = new androidx.compose.ui.text.TextStyle;
                v13_10(v10_12, androidx.compose.ui.unit.TextUnitKt.getSp(15), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194300, 0);
                boolean v0_21 = new androidx.compose.ui.graphics.SolidColor(v10_12, 0);
                float v10_15 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_15, 0, 1, 0);
                v9_8.startReplaceableGroup(1157296644);
                String v3_11 = v9_8.changed(v1_2);
                androidx.compose.ui.Modifier v11_13 = v9_8.rememberedValue();
                if ((v3_11 != null) || (v11_13 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v11_13 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$3$1$1$1(v1_2);
                    v9_8.updateRememberedValue(v11_13);
                }
                v9_8.endReplaceableGroup();
                String v24_3 = v9_8;
                v3_3 = 733328855;
                v0_13 = 45;
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(v8_9, ((kotlin.jvm.functions.Function1) v11_13), v10_15, 0, 0, v13_10, 0, 0, 1, 0, 0, 0, 0, 0, v0_21, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9_8, 1109170450, 1, new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$3$1$2(v1_2)), v24_3, 100860288, 221184, 16088);
                v9_8 = v24_3;
                v9_8.endReplaceableGroup();
                v9_8.endNode();
                v9_8.endReplaceableGroup();
                v9_8.endReplaceableGroup();
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_15, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 45)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 45)), 0, 8, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 1))), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.EditLineGray, 0, 2, 0), v9_8, 0);
            }
            v9_8.endReplaceableGroup();
            boolean v0_22 = ((float) v0_13);
            boolean v0_23 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_15, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(v0_22), androidx.compose.ui.unit.Dp.constructor-impl(((float) 30)), androidx.compose.ui.unit.Dp.constructor-impl(v0_22), 0, 8, 0);
            v9_8.startReplaceableGroup(v3_3);
            String v3_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v34.getTopStart(), 0, v9_8, 0);
            v9_8.startReplaceableGroup(-1323940314);
            boolean v4_7 = ((androidx.compose.ui.unit.Density) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function0 v8_16 = ((androidx.compose.ui.unit.LayoutDirection) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            float v10_20 = ((androidx.compose.ui.platform.ViewConfiguration) v9_8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.Modifier v11_18 = v35.getConstructor();
            boolean v0_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_23);
            if (v9_8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_8.startReusableNode();
            if (!v9_8.getInserting()) {
                v9_8.useNode();
            } else {
                v9_8.createNode(v11_18);
            }
            v9_8.disableReusing();
            androidx.compose.ui.Modifier v11_19 = androidx.compose.runtime.Updater.constructor-impl(v9_8);
            androidx.compose.runtime.Updater.set-impl(v11_19, v3_17, v35.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_19, v4_7, v35.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_19, v8_16, v35.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_19, v10_20, v35.getSetViewConfiguration());
            v9_8.enableReusing();
            v0_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_8)), v9_8, Integer.valueOf(0));
            v9_8.startReplaceableGroup(2058660585);
            boolean v0_26 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            kotlin.jvm.functions.Function0 v68_3 = v71_2;
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillButton("取消", v68_3, v0_26.align(v6_15, v34.getCenterStart()), v9_8, (((v5_0 >> 12) & 112) | 6), 0);
            String v3_25 = v68_3;
            v9_8.startReplaceableGroup(511388516);
            boolean v4_14 = (v9_8.changed(v2_3) | v9_8.changed(v1_2));
            kotlin.jvm.functions.Function0 v8_19 = v9_8.rememberedValue();
            if ((v4_14) || (v8_19 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v8_19 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$3$2$1$1(v2_3, v1_2);
                v9_8.updateRememberedValue(v8_19);
            }
            v9_8.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillButton(v66, ((kotlin.jvm.functions.Function0) v8_19), v0_26.align(v6_15, v34.getCenterEnd()), v9_8, ((v5_0 >> 3) & 14), 0);
            v9_8.endReplaceableGroup();
            v9_8.endNode();
            v9_8.endReplaceableGroup();
            v9_8.endReplaceableGroup();
            v9_8.endReplaceableGroup();
            v9_8.endNode();
            v9_8.endReplaceableGroup();
            v9_8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_1 = v2_3;
            v6_16 = v3_25;
            v1_0 = v28_3;
            v4_0 = v33;
            v2_0 = v66;
            v3_0 = v73_3;
        }
        String v9_10 = v9_8.endRestartGroup();
        if (v9_10 != null) {
            v9_10.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RemarkCardBody$4(v1_0, v2_0, v3_0, v4_0, v5_1, v6_16, p74, p75));
            return;
        } else {
            return;
        }
    }

    private static final String RemarkCardBody$lambda$6(androidx.compose.runtime.MutableState p0)
    {
        return ((String) p0.getValue());
    }

    private static final void RemarkCardBody$lambda$7(androidx.compose.runtime.MutableState p0, String p1)
    {
        p0.setValue(p1);
        return;
    }

    private static final void RowDivider(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.ScopeUpdateScope v8_1 = p8.startRestartGroup(-472199674);
        if ((p9 == 0) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-472199674, p9, -1, "com.yunke.helper.ui.voice.RowDivider (VoiceSheetDialogs.kt:112)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 1))), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RowDividerGray, 0, 2, 0), v8_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_2 = v8_1.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$RowDivider$1(p9));
            return;
        } else {
            return;
        }
    }

    private static final void SectionDivider(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.ScopeUpdateScope v8_1 = p8.startRestartGroup(520898779);
        if ((p9 == 0) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(520898779, p9, -1, "com.yunke.helper.ui.voice.SectionDivider (VoiceSheetDialogs.kt:121)");
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.SectionDividerGray, 0, 2, 0), v8_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_2 = v8_1.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$SectionDivider$1(p9));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceActionRow(int p27, String p28, kotlin.jvm.functions.Function0 p29, androidx.compose.runtime.Composer p30, int p31)
    {
        long v3_0;
        String v1_0 = p28;
        int v8_1 = p30.startRestartGroup(1555650847);
        if ((p31 & 14) != 0) {
            v3_0 = p31;
        } else {
            long v3_3;
            if (!v8_1.changed(p27)) {
                v3_3 = 2;
            } else {
                v3_3 = 4;
            }
            v3_0 = (v3_3 | p31);
        }
        if ((p31 & 112) == 0) {
            int v4_12;
            if (!v8_1.changed(p28)) {
                v4_12 = 16;
            } else {
                v4_12 = 32;
            }
            v3_0 |= v4_12;
        }
        if ((p31 & 896) == 0) {
            int v4_15;
            if (!v8_1.changedInstance(p29)) {
                v4_15 = 128;
            } else {
                v4_15 = 256;
            }
            v3_0 |= v4_15;
        }
        androidx.compose.runtime.Composer v22;
        int v13_1 = v3_0;
        if (((v13_1 & 731) == 146) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
            v22 = v8_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1555650847, v13_1, -1, "com.yunke.helper.ui.voice.VoiceActionRow (VoiceSheetDialogs.kt:84)");
            }
            boolean v2_14 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            long v14_1 = androidx.compose.ui.Modifier.Companion;
            float v15_1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_1, 0, 1, 0);
            v8_1.startReplaceableGroup(1157296644);
            long v3_18 = v8_1.changed(p29);
            int v4_19 = v8_1.rememberedValue();
            if ((v3_18 != 0) || (v4_19 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v4_19 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceActionRow$1$1(p29);
                v8_1.updateRememberedValue(v4_19);
            }
            v8_1.endReplaceableGroup();
            int v4_22 = ((float) 21);
            long v3_23 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.ClickableKt.clickable-XHw0xAI$default(v15_1, 0, 0, 0, ((kotlin.jvm.functions.Function0) v4_19), 7, 0), androidx.compose.ui.unit.Dp.constructor-impl(v4_22), androidx.compose.ui.unit.Dp.constructor-impl(v4_22));
            v8_1.startReplaceableGroup(693286680);
            boolean v2_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v2_14, v8_1, 48);
            v8_1.startReplaceableGroup(-1323940314);
            int v4_2 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v5_2 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_0 = v7_0.getConstructor();
            long v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_23);
            if (v8_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_1.startReusableNode();
            if (!v8_1.getInserting()) {
                v8_1.useNode();
            } else {
                v8_1.createNode(v9_0);
            }
            v8_1.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
            androidx.compose.runtime.Updater.set-impl(v9_1, v2_15, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v4_2, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_2, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v7_0.getSetViewConfiguration());
            v8_1.enableReusing();
            v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
            v8_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p27, v8_1, (v13_1 & 14)), p28, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v14_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 18)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 19))), 0, 0, 0, 0, v8_1, ((v13_1 & 112) | 392), 120);
            v22 = v8_1;
            v1_0 = p28;
            androidx.compose.material3.TextKt.Text--4IGK_g(p28, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v14_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 11)), 0, 0, 0, 14, 0), com.yunke.helper.ui.voice.VoiceSheetDialogsKt.TextBlack, androidx.compose.ui.unit.TextUnitKt.getSp(17), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v22, (((v13_1 >> 3) & 14) | 3504), 0, 131056);
            v22.endReplaceableGroup();
            v22.endNode();
            v22.endReplaceableGroup();
            v22.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_11 = v22.endRestartGroup();
        if (v2_11) {
            v2_11.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceActionRow$3(p27, v1_0, p29, p31));
            return;
        } else {
            return;
        }
    }

    public static final void VoiceBottomSheet(kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function2 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceBottomSheet$2 v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onDismissRequest");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "content");
        androidx.compose.runtime.Composer v3 = p19.startRestartGroup(528864181);
        if ((p20 & 14) != 0) {
            v2_1 = p20;
        } else {
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceBottomSheet$2 v2_3;
            if (!v3.changedInstance(p17)) {
                v2_3 = 2;
            } else {
                v2_3 = 4;
            }
            v2_1 = (v2_3 | p20);
        }
        if ((p20 & 112) == 0) {
            int v4_2;
            if (!v3.changedInstance(p18)) {
                v4_2 = 16;
            } else {
                v4_2 = 32;
            }
            v2_1 |= v4_2;
        }
        if (((v2_1 & 91) == 18) && (v3.getSkipping())) {
            v3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(528864181, v2_1, -1, "com.yunke.helper.ui.voice.VoiceBottomSheet (VoiceSheetDialogs.kt:53)");
            }
            androidx.compose.runtime.ScopeUpdateScope v1_1 = new androidx.compose.ui.window.DialogProperties;
            v1_1(0, 0, 0, 0, 0, 23, 0);
            androidx.compose.ui.window.AndroidDialog_androidKt.Dialog(p17, v1_1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v3, 9240396, 1, new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceBottomSheet$1(p18, v2_1)), v3, ((v2_1 & 14) | 432), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_4 = v3.endRestartGroup();
        if (v1_4 != null) {
            v1_4.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceBottomSheet$2(p17, p18, p20));
            return;
        } else {
            return;
        }
    }

    public static final void VoiceDeleteConfirmDialog(kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function0 p18, androidx.compose.runtime.Composer p19, int p20)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$2 v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "onConfirm");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "onDismiss");
        androidx.compose.runtime.Composer v4 = p19.startRestartGroup(421982348);
        if ((p20 & 14) != 0) {
            v3_1 = p20;
        } else {
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$2 v3_3;
            if (!v4.changedInstance(p17)) {
                v3_3 = 2;
            } else {
                v3_3 = 4;
            }
            v3_1 = (v3_3 | p20);
        }
        if ((p20 & 112) == 0) {
            int v5_2;
            if (!v4.changedInstance(p18)) {
                v5_2 = 16;
            } else {
                v5_2 = 32;
            }
            v3_1 |= v5_2;
        }
        if (((v3_1 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(421982348, v3_1, -1, "com.yunke.helper.ui.voice.VoiceDeleteConfirmDialog (VoiceSheetDialogs.kt:212)");
            }
            androidx.compose.runtime.ScopeUpdateScope v2_1 = new androidx.compose.ui.window.DialogProperties;
            v2_1(0, 0, 0, 0, 0, 23, 0);
            androidx.compose.ui.window.AndroidDialog_androidKt.Dialog(p18, v2_1, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, -164588253, 1, new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$1(p17, v3_1, p18)), v4, (((v3_1 >> 3) & 14) | 432), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v2_5 = v4.endRestartGroup();
        if (v2_5 != null) {
            v2_5.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialog$2(p17, p18, p20));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceDeleteConfirmDialogPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(532327592);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(532327592, p11, -1, "com.yunke.helper.ui.voice.VoiceDeleteConfirmDialogPreview (VoiceSheetDialogs.kt:412)");
            }
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RemarkCardBody("是否删除本条语音？", 0, 0, 0, 0, 0, v7, 6, 62);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_3 = v7.endRestartGroup();
        if (v10_3 != null) {
            v10_3.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceDeleteConfirmDialogPreview$1(p11));
            return;
        } else {
            return;
        }
    }

    public static final void VoiceMoreDialog(com.yunke.helper.ui.voice.VoiceUiModel p11, kotlin.jvm.functions.Function0 p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function0 p14, androidx.compose.runtime.Composer p15, int p16)
    {
        kotlin.jvm.functions.Function0 v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "onToggleCollect");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onDelete");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "onDismiss");
        androidx.compose.runtime.ScopeUpdateScope v7_0 = p15.startRestartGroup(-1822602605);
        if ((p16 & 14) != 0) {
            v4_2 = p16;
        } else {
            kotlin.jvm.functions.Function0 v4_4;
            if (!v7_0.changed(p11)) {
                v4_4 = 2;
            } else {
                v4_4 = 4;
            }
            v4_2 = (v4_4 | p16);
        }
        if ((p16 & 112) == 0) {
            androidx.compose.runtime.Composer$Companion v8_2;
            if (!v7_0.changedInstance(p12)) {
                v8_2 = 16;
            } else {
                v8_2 = 32;
            }
            v4_2 |= v8_2;
        }
        if ((p16 & 896) == 0) {
            androidx.compose.runtime.Composer$Companion v8_5;
            if (!v7_0.changedInstance(p13)) {
                v8_5 = 128;
            } else {
                v8_5 = 256;
            }
            v4_2 |= v8_5;
        }
        if ((p16 & 7168) == 0) {
            androidx.compose.runtime.Composer$Companion v8_8;
            if (!v7_0.changedInstance(p14)) {
                v8_8 = 1024;
            } else {
                v8_8 = 2048;
            }
            v4_2 |= v8_8;
        }
        if (((v4_2 & 5851) == 1170) && (v7_0.getSkipping())) {
            v7_0.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1822602605, v4_2, -1, "com.yunke.helper.ui.voice.VoiceMoreDialog (VoiceSheetDialogs.kt:329)");
            }
            v7_0.startReplaceableGroup(-492369756);
            int v0_14 = v7_0.rememberedValue();
            androidx.compose.runtime.Composer$Companion v8_13 = androidx.compose.runtime.Composer.Companion;
            if (v0_14 == v8_13.getEmpty()) {
                v0_14 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
                v7_0.updateRememberedValue(v0_14);
            }
            v7_0.endReplaceableGroup();
            int v5_3 = ((androidx.compose.runtime.MutableState) v0_14);
            v7_0.startReplaceableGroup(-876013183);
            if (com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceMoreDialog$lambda$14(v5_3)) {
                v7_0.startReplaceableGroup(1618982084);
                int v0_23 = ((v7_0.changed(v5_3) | v7_0.changed(p13)) | v7_0.changed(p14));
                kotlin.jvm.functions.Function0 v9_7 = v7_0.rememberedValue();
                if ((v0_23 != 0) || (v9_7 == v8_13.getEmpty())) {
                    v9_7 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$1$1(p13, p14, v5_3);
                    v7_0.updateRememberedValue(v9_7);
                }
                v7_0.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v9_0 = ((kotlin.jvm.functions.Function0) v9_7);
                v7_0.startReplaceableGroup(1157296644);
                int v0_2 = v7_0.changed(v5_3);
                kotlin.jvm.functions.Function0 v10_0 = v7_0.rememberedValue();
                if ((v0_2 != 0) || (v10_0 == v8_13.getEmpty())) {
                    v10_0 = new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$2$1(v5_3);
                    v7_0.updateRememberedValue(v10_0);
                }
                v7_0.endReplaceableGroup();
                com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceDeleteConfirmDialog(v9_0, ((kotlin.jvm.functions.Function0) v10_0), v7_0, 0);
            }
            v7_0.endReplaceableGroup();
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceBottomSheet(p14, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7_0, -453704509, 1, new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$3(p11, p12, p14, v4_2, v5_3)), v7_0, (((v4_2 >> 9) & 14) | 48));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_1 = v7_0.endRestartGroup();
        if (v7_1 != null) {
            v7_1.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceMoreDialog$4(p11, p12, p13, p14, p16));
            return;
        } else {
            return;
        }
    }

    private static final boolean VoiceMoreDialog$lambda$14(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void VoiceMoreDialog$lambda$15(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    public static final void VoiceRemarkDialog(String p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function0 p20, androidx.compose.runtime.Composer p21, int p22)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceRemarkDialog$2 v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "initial");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "onConfirm");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "onDismiss");
        androidx.compose.runtime.Composer v5 = p21.startRestartGroup(-2070440005);
        if ((p22 & 14) != 0) {
            v4_2 = p22;
        } else {
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceRemarkDialog$2 v4_4;
            if (!v5.changed(p18)) {
                v4_4 = 2;
            } else {
                v4_4 = 4;
            }
            v4_2 = (v4_4 | p22);
        }
        if ((p22 & 112) == 0) {
            int v6_2;
            if (!v5.changedInstance(p19)) {
                v6_2 = 16;
            } else {
                v6_2 = 32;
            }
            v4_2 |= v6_2;
        }
        if ((p22 & 896) == 0) {
            int v6_5;
            if (!v5.changedInstance(p20)) {
                v6_5 = 128;
            } else {
                v6_5 = 256;
            }
            v4_2 |= v6_5;
        }
        if (((v4_2 & 731) == 146) && (v5.getSkipping())) {
            v5.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2070440005, v4_2, -1, "com.yunke.helper.ui.voice.VoiceRemarkDialog (VoiceSheetDialogs.kt:194)");
            }
            androidx.compose.runtime.ScopeUpdateScope v3_2 = new androidx.compose.ui.window.DialogProperties;
            v3_2(0, 0, 0, 0, 0, 23, 0);
            androidx.compose.ui.window.AndroidDialog_androidKt.Dialog(p20, v3_2, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5, 1637956690, 1, new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceRemarkDialog$1(p18, p19, p20, v4_2)), v5, (((v4_2 >> 6) & 14) | 432), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_6 = v5.endRestartGroup();
        if (v3_6 != null) {
            v3_6.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceRemarkDialog$2(p18, p19, p20, p22));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceRemarkDialogEmptyPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v7 = p10.startRestartGroup(-701318752);
        if ((p11 == 0) && (v7.getSkipping())) {
            v7.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-701318752, p11, -1, "com.yunke.helper.ui.voice.VoiceRemarkDialogEmptyPreview (VoiceSheetDialogs.kt:406)");
            }
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RemarkCardBody(0, 0, "", 1, 0, 0, v7, 3456, 51);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_3 = v7.endRestartGroup();
        if (v10_3 != null) {
            v10_3.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceRemarkDialogEmptyPreview$1(p11));
            return;
        } else {
            return;
        }
    }

    public static final void VoiceShareDialog(kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5, kotlin.jvm.functions.Function0 p6, androidx.compose.runtime.Composer p7, int p8)
    {
        int v1_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onShareFriend");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onShareGroup");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onDismiss");
        androidx.compose.runtime.ScopeUpdateScope v7_2 = p7.startRestartGroup(-1231007306);
        if ((p8 & 14) != 0) {
            v1_0 = p8;
        } else {
            int v1_2;
            if (!v7_2.changedInstance(p4)) {
                v1_2 = 2;
            } else {
                v1_2 = 4;
            }
            v1_0 = (v1_2 | p8);
        }
        if ((p8 & 112) == 0) {
            int v2_2;
            if (!v7_2.changedInstance(p5)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_0 |= v2_2;
        }
        if ((p8 & 896) == 0) {
            int v2_5;
            if (!v7_2.changedInstance(p6)) {
                v2_5 = 128;
            } else {
                v2_5 = 256;
            }
            v1_0 |= v2_5;
        }
        if (((v1_0 & 731) == 146) && (v7_2.getSkipping())) {
            v7_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1231007306, v1_0, -1, "com.yunke.helper.ui.voice.VoiceShareDialog (VoiceSheetDialogs.kt:371)");
            }
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceBottomSheet(p6, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v7_2, -740699162, 1, new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialog$1(p4, p6, v1_0, p5)), v7_2, (((v1_0 >> 6) & 14) | 48));
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v7_1 = v7_2.endRestartGroup();
        if (v7_1 != null) {
            v7_1.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialog$2(p4, p5, p6, p8));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceShareDialogPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2 = p9.startRestartGroup(-981184226);
        if ((p10 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-981184226, p10, -1, "com.yunke.helper.ui.voice.VoiceShareDialogPreview (VoiceSheetDialogs.kt:419)");
            }
            v9_2.startReplaceableGroup(-483455358);
            int v1_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v9_2, 0);
            v9_2.startReplaceableGroup(-1323940314);
            int v2_6 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6.getConstructor();
            boolean v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v7_0);
            }
            v9_2.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_3, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_6, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_2, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6.getSetViewConfiguration());
            v9_2.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceActionRow(2131231950, "群发微信好友", com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialogPreview$1$1.a, v9_2, 432);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RowDivider(v9_2, 0);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceActionRow(2131231949, "群发微信群", com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialogPreview$1$2.a, v9_2, 432);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.SectionDivider(v9_2, 0);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.CancelRow(com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialogPreview$1$3.a, v9_2, 6);
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v9_2.endRestartGroup();
        if (v9_1 != null) {
            v9_1.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceShareDialogPreview$2(p10));
            return;
        } else {
            return;
        }
    }

    private static final void VoiceSheetDialogsPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2 = p9.startRestartGroup(1431927345);
        if ((p10 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1431927345, p10, -1, "com.yunke.helper.ui.voice.VoiceSheetDialogsPreview (VoiceSheetDialogs.kt:393)");
            }
            v9_2.startReplaceableGroup(-483455358);
            int v1_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v9_2, 0);
            v9_2.startReplaceableGroup(-1323940314);
            int v2_6 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6.getConstructor();
            boolean v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
            if (v9_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_2.startReusableNode();
            if (!v9_2.getInserting()) {
                v9_2.useNode();
            } else {
                v9_2.createNode(v7_0);
            }
            v9_2.disableReusing();
            androidx.compose.runtime.Composer v7_1 = androidx.compose.runtime.Updater.constructor-impl(v9_2);
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_3, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_6, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_2, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6.getSetViewConfiguration());
            v9_2.enableReusing();
            v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceActionRow(2131231952, "收藏", com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceSheetDialogsPreview$1$1.a, v9_2, 432);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RowDivider(v9_2, 0);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceActionRow(2131231943, "删除", com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceSheetDialogsPreview$1$2.a, v9_2, 432);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.SectionDivider(v9_2, 0);
            com.yunke.helper.ui.voice.VoiceSheetDialogsKt.CancelRow(com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceSheetDialogsPreview$1$3.a, v9_2, 6);
            v9_2.endReplaceableGroup();
            v9_2.endNode();
            v9_2.endReplaceableGroup();
            v9_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v9_2.endRestartGroup();
        if (v9_1 != null) {
            v9_1.updateScope(new com.yunke.helper.ui.voice.VoiceSheetDialogsKt$VoiceSheetDialogsPreview$2(p10));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CancelRow(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.CancelRow(p0, p1, p2);
        return;
    }

    public static final synthetic void access$PillButton(String p0, kotlin.jvm.functions.Function0 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillButton(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$PillButtonRow(kotlin.jvm.functions.Function0 p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.PillButtonRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$RemarkCardBody(String p0, String p1, String p2, boolean p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function0 p5, androidx.compose.runtime.Composer p6, int p7, int p8)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RemarkCardBody(p0, p1, p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static final synthetic String access$RemarkCardBody$lambda$6(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RemarkCardBody$lambda$6(p0);
    }

    public static final synthetic void access$RemarkCardBody$lambda$7(androidx.compose.runtime.MutableState p0, String p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RemarkCardBody$lambda$7(p0, p1);
        return;
    }

    public static final synthetic void access$RowDivider(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.RowDivider(p0, p1);
        return;
    }

    public static final synthetic void access$SectionDivider(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.SectionDivider(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceActionRow(int p0, String p1, kotlin.jvm.functions.Function0 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceActionRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$VoiceDeleteConfirmDialogPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceDeleteConfirmDialogPreview(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceMoreDialog$lambda$15(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceMoreDialog$lambda$15(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceRemarkDialogEmptyPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceRemarkDialogEmptyPreview(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceShareDialogPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceShareDialogPreview(p0, p1);
        return;
    }

    public static final synthetic void access$VoiceSheetDialogsPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.voice.VoiceSheetDialogsKt.VoiceSheetDialogsPreview(p0, p1);
        return;
    }
}
