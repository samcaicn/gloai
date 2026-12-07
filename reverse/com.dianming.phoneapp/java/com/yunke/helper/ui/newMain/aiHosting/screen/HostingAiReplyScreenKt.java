package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingAiReplyScreenKt {
    private static final String PLATFORM_HINT_TEXT = "回复平台和间隔时间请合理设置，不建议选择3个及以上的平台数量的同时，将间隔时间设置为5分钟，否则会存在消息太多，回复不过来的情况哦";

    private static final void AssistantCard(String p16, String p17, String p18, kotlin.jvm.functions.Function0 p19, androidx.compose.runtime.Composer p20, int p21)
    {
        String v1_2;
        androidx.compose.runtime.Composer v9 = p20.startRestartGroup(-732970285);
        if ((p21 & 14) != 0) {
            v1_2 = p21;
        } else {
            String v1_1;
            if (!v9.changed(p16)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p21);
        }
        if ((p21 & 112) == 0) {
            String v2_2;
            if (!v9.changed(p17)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_2 |= v2_2;
        }
        if ((p21 & 896) == 0) {
            String v2_5;
            if (!v9.changed(p18)) {
                v2_5 = 128;
            } else {
                v2_5 = 256;
            }
            v1_2 |= v2_5;
        }
        if ((p21 & 7168) == 0) {
            String v2_8;
            if (!v9.changedInstance(p19)) {
                v2_8 = 1024;
            } else {
                v2_8 = 2048;
            }
            v1_2 |= v2_8;
        }
        int v12 = v1_2;
        if (((v12 & 5851) == 1170) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-732970285, v12, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.AssistantCard (HostingAiReplyScreen.kt:194)");
            }
            v9.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$AssistantCard$2 v0_2 = v9.rememberedValue();
            if (v0_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v9.updateRememberedValue(p19);
                v0_2 = p19;
            }
            v9.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9, 1772073433, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$AssistantCard$1(p18, v12, p17, p16, ((kotlin.jvm.functions.Function0) v0_2))), v9, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v6_1 = v9.endRestartGroup();
        if (v6_1 != 0) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$AssistantCard$2(p16, p17, p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    private static final void ChangeAssistantChip(kotlin.jvm.functions.Function0 p42, androidx.compose.ui.Modifier p43, androidx.compose.runtime.Composer p44, int p45, int p46)
    {
        androidx.compose.ui.Modifier v5_0;
        boolean v4_4 = p44.startRestartGroup(-230287055);
        if ((p46 & 1) == 0) {
            if ((p45 & 14) != 0) {
                v5_0 = p45;
            } else {
                androidx.compose.ui.Modifier v5_4;
                if (!v4_4.changedInstance(p42)) {
                    v5_4 = 2;
                } else {
                    v5_4 = 4;
                }
                v5_0 = (v5_4 | p45);
            }
        } else {
            v5_0 = (p45 | 6);
        }
        float v7_2;
        long v6_1 = (p46 & 2);
        if (v6_1 == 0) {
            if ((p45 & 112) != 0) {
                v7_2 = p43;
            } else {
                long v8_3;
                v7_2 = p43;
                if (!v4_4.changed(p43)) {
                    v8_3 = 16;
                } else {
                    v8_3 = 32;
                }
                v5_0 |= v8_3;
            }
        } else {
            v5_0 |= 48;
        }
        if (((v5_0 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v25_1 = v4_4;
            androidx.compose.ui.Modifier v3_8 = v7_2;
        } else {
            long v6_2;
            if (v6_1 == 0) {
                v6_2 = v7_2;
            } else {
                v6_2 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-230287055, v5_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ChangeAssistantChip (HostingAiReplyScreen.kt:266)");
            }
            androidx.compose.ui.Modifier v3_11 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.Modifier v5_11 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU(v6_2, com.yunke.helper.compose.theme.AppColors.a.c(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), p42, v4_4, ((v5_0 << 3) & 112));
            v4_4.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_11, 0, v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            long v8_11 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v9_4 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_5 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_3 = v11_2.getConstructor();
            androidx.compose.ui.Modifier v5_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_11);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v12_3);
            }
            v4_4.disableReusing();
            int v12_0 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v12_0, v3_12, v11_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_0, v8_11, v11_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_0, v9_4, v11_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_0, v10_5, v11_2.getSetViewConfiguration());
            v4_4.enableReusing();
            v5_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v3_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            v25_1 = v4_4;
            v3_8 = v6_2;
            androidx.compose.material3.TextKt.Text--4IGK_g("更换", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.ui.Modifier.Companion, v3_6.p(), v3_6.q()), 0, v3_6.r(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0), v25_1, 3126, 0, 65524);
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v4_2 = v25_1.endRestartGroup();
        if (v4_2) {
            v4_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$ChangeAssistantChip$2(p42, v3_8, p45, p46));
            return;
        } else {
            return;
        }
    }

    private static final void CheckIntervalCard(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p17, String p18, kotlin.jvm.functions.Function1 p19, kotlin.jvm.functions.Function1 p20, androidx.compose.runtime.Composer p21, int p22)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval v1_2;
        androidx.compose.runtime.Composer v9 = p21.startRestartGroup(194393693);
        if ((p22 & 14) != 0) {
            v1_2 = p22;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval v1_1;
            if (!v9.changed(p17)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p22);
        }
        if ((p22 & 112) == 0) {
            String v2_2;
            if (!v9.changed(p18)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_2 |= v2_2;
        }
        if ((p22 & 896) == 0) {
            String v2_5;
            if (!v9.changedInstance(p19)) {
                v2_5 = 128;
            } else {
                v2_5 = 256;
            }
            v1_2 |= v2_5;
        }
        if ((p22 & 7168) == 0) {
            String v2_8;
            if (!v9.changedInstance(p20)) {
                v2_8 = 1024;
            } else {
                v2_8 = 2048;
            }
            v1_2 |= v2_8;
        }
        int v14 = v1_2;
        if (((v14 & 5851) == 1170) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(194393693, v14, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.CheckIntervalCard (HostingAiReplyScreen.kt:425)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9, 47508887, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$1(p17, p18, p19, v14, p20, ((androidx.compose.ui.focus.FocusManager) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager())))), v9, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1 = v9.endRestartGroup();
        if (v6_1 != null) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CheckIntervalCard$2(p17, p18, p19, p20, p22));
            return;
        } else {
            return;
        }
    }

    private static final void CustomIntervalChip(boolean p70, String p71, kotlin.jvm.functions.Function0 p72, kotlin.jvm.functions.Function1 p73, androidx.compose.ui.Modifier p74, androidx.compose.runtime.Composer p75, int p76, int p77)
    {
        androidx.compose.ui.Modifier v6_1;
        androidx.compose.foundation.text.KeyboardOptions v5_5 = p75.startRestartGroup(1265723451);
        if ((p77 & 1) == 0) {
            if ((p76 & 14) != 0) {
                v6_1 = p76;
            } else {
                androidx.compose.ui.Modifier v6_3;
                if (!v5_5.changed(p70)) {
                    v6_3 = 2;
                } else {
                    v6_3 = 4;
                }
                v6_1 = (v6_3 | p76);
            }
        } else {
            v6_1 = (p76 | 6);
        }
        if ((p77 & 2) == 0) {
            if ((p76 & 112) == 0) {
                long v7_4;
                if (!v5_5.changed(p71)) {
                    v7_4 = 16;
                } else {
                    v7_4 = 32;
                }
                v6_1 |= v7_4;
            }
        } else {
            v6_1 |= 48;
        }
        if ((p77 & 4) == 0) {
            if ((p76 & 896) == 0) {
                long v7_13;
                if (!v5_5.changedInstance(p72)) {
                    v7_13 = 128;
                } else {
                    v7_13 = 256;
                }
                v6_1 |= v7_13;
            }
        } else {
            v6_1 |= 384;
        }
        if ((p77 & 8) == 0) {
            if ((p76 & 7168) == 0) {
                androidx.compose.foundation.text.KeyboardOptions v8_5;
                if (!v5_5.changedInstance(p73)) {
                    v8_5 = 1024;
                } else {
                    v8_5 = 2048;
                }
                v6_1 |= v8_5;
            }
        } else {
            v6_1 |= 3072;
        }
        long v9_13;
        androidx.compose.foundation.text.KeyboardOptions v8_6 = (p77 & 16);
        if (v8_6 == null) {
            if ((57344 & p76) != 0) {
                v9_13 = p74;
            } else {
                int v10_11;
                v9_13 = p74;
                if (!v5_5.changed(p74)) {
                    v10_11 = 8192;
                } else {
                    v10_11 = 16384;
                }
                v6_1 |= v10_11;
            }
        } else {
            v6_1 |= 24576;
        }
        if (((46811 & v6_1) == 9362) && (v5_5.getSkipping())) {
            v5_5.skipToGroupEnd();
            int v26_3 = v5_5;
            androidx.compose.foundation.text.KeyboardOptions v5_3 = v9_13;
        } else {
            androidx.compose.foundation.text.KeyboardOptions v8_7;
            if (v8_6 == null) {
                v8_7 = v9_13;
            } else {
                v8_7 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1265723451, v6_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.CustomIntervalChip (HostingAiReplyScreen.kt:500)");
            }
            v5_5.startReplaceableGroup(-492369756);
            androidx.compose.foundation.text.KeyboardOptions v4_8 = v5_5.rememberedValue();
            if (v4_8 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v5_5.updateRememberedValue(p72);
                v4_8 = p72;
            }
            int v13_4;
            v5_5.endReplaceableGroup();
            androidx.compose.foundation.text.KeyboardOptions v4_9 = ((kotlin.jvm.functions.Function0) v4_8);
            long v9_1 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0);
            int v10_2 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v11_5 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(v8_7, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            com.yunke.helper.compose.theme.AppDimensions v39_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v12_2 = v39_1.o2();
            if (!p70) {
                int v13_1 = com.yunke.helper.compose.theme.AppColors.a;
                v13_4 = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v13_1.N()), androidx.compose.ui.graphics.Color.box-impl(v13_1.N())})), 0, 0, 0, 14, 0);
            } else {
                v13_4 = com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush();
            }
            androidx.compose.foundation.text.KeyboardOptions v4_0 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BorderKt.border-ziNgDLE(v11_5, v12_2, v13_4, androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v4_9, v5_5, 48);
            v5_5.startReplaceableGroup(733328855);
            int v10_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v10_2, 0, v5_5, 6);
            v5_5.startReplaceableGroup(-1323940314);
            int v12_7 = ((androidx.compose.ui.unit.Density) v5_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v13_7 = ((androidx.compose.ui.unit.LayoutDirection) v5_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v14_6 = ((androidx.compose.ui.platform.ViewConfiguration) v5_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v15_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_9 = v15_5.getConstructor();
            androidx.compose.foundation.text.KeyboardOptions v4_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_0);
            if (v5_5.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_5.startReusableNode();
            if (!v5_5.getInserting()) {
                v5_5.useNode();
            } else {
                v5_5.createNode(v11_9);
            }
            androidx.compose.foundation.text.KeyboardOptions v40_1;
            v5_5.disableReusing();
            int v11_10 = androidx.compose.runtime.Updater.constructor-impl(v5_5);
            androidx.compose.runtime.Updater.set-impl(v11_10, v10_3, v15_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_10, v12_7, v15_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_10, v13_7, v15_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_10, v14_6, v15_5.getSetViewConfiguration());
            v5_5.enableReusing();
            v4_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_5)), v5_5, Integer.valueOf(0));
            v5_5.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v0_9 = 0;
            androidx.compose.foundation.text.KeyboardOptions v4_2 = 0;
            if (p70) {
                v40_1 = v8_7;
                v5_5.startReplaceableGroup(2083404812);
                v26_3 = v5_5;
                androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(p71, p73, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.widthIn-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, v0_9, androidx.compose.ui.unit.Dp.constructor-impl(((float) 42)), androidx.compose.foundation.text.KeyboardOptions v8_0, v4_2), v0_9, v39_1.u2(), 1, v4_2), 0, 0, androidx.compose.ui.text.TextStyle.copy-CXVQc50$default(v9_1, 0, v39_1.p2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, 0, 4177917, 0), new androidx.compose.foundation.text.KeyboardOptions(0, 0, androidx.compose.ui.text.input.KeyboardType.Companion.getNumber-PjHm6EE(), 0, 11, 0), 0, 1, 0, 0, 0, 0, 0, new androidx.compose.ui.graphics.SolidColor(com.yunke.helper.compose.theme.AppColors.a.o0(), 0), androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v5_5, 1437625199, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CustomIntervalChip$1$1(p71)), v26_3, ((((v6_1 >> 3) & 14) | 102236544) | ((v6_1 >> 6) & 112)), 221184, 16024);
                v26_3.endReplaceableGroup();
            } else {
                androidx.compose.ui.Modifier v6_11;
                v5_5.startReplaceableGroup(2083404300);
                if (p71.length() != 0) {
                    androidx.compose.ui.Modifier v6_10 = new StringBuilder();
                    v6_10.append(p71);
                    v6_10.append("分钟");
                    v6_11 = v6_10.toString();
                } else {
                    v6_11 = "自定义";
                }
                v26_3 = v5_5;
                v40_1 = v8_7;
                androidx.compose.material3.TextKt.Text--4IGK_g(v6_11, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.ui.Modifier.Companion, 0, v39_1.u2(), 1, 0), com.yunke.helper.compose.theme.AppColors.a.O(), v39_1.p2(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v26_3, 3504, 0, 65520);
                v26_3.endReplaceableGroup();
            }
            v26_3.endReplaceableGroup();
            v26_3.endNode();
            v26_3.endReplaceableGroup();
            v26_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v5_3 = v40_1;
        }
        androidx.compose.foundation.text.KeyboardOptions v8_3 = v26_3.endRestartGroup();
        if (v8_3 != null) {
            v8_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$CustomIntervalChip$2(p70, p71, p72, p73, v5_3, p76, p77));
            return;
        } else {
            return;
        }
    }

    public static final void HostingAiReplyScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel p40, kotlin.jvm.functions.Function0 p41, kotlin.jvm.functions.Function0 p42, kotlin.jvm.functions.Function0 p43, kotlin.jvm.functions.Function0 p44, kotlin.jvm.functions.Function2 p45, kotlin.jvm.functions.Function1 p46, androidx.compose.runtime.Composer p47, int p48)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onChangeAssistantClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "onPlatformSettingClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "onSaveClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "onSaved");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p46, "onShowToast");
        androidx.compose.runtime.Composer v12_0 = p47.startRestartGroup(1273898327);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1273898327, p48, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreen (HostingAiReplyScreen.kt:75)");
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$3 v0_9 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p40.q(), 0, 0, 0, v12_0, 8, 7);
        int v8_21 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v0_9).t();
        v12_0.startReplaceableGroup(-492369756);
        androidx.compose.ui.Modifier v10_22 = v12_0.rememberedValue();
        int v11_23 = androidx.compose.runtime.Composer.Companion;
        if (v10_22 == v11_23.getEmpty()) {
            v12_0.updateRememberedValue(p41);
            v10_22 = p41;
        }
        v12_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v18_1 = ((kotlin.jvm.functions.Function0) v10_22);
        androidx.compose.ui.Modifier v10_26 = Boolean.valueOf(v8_21);
        v12_0.startReplaceableGroup(511388516);
        androidx.compose.ui.Modifier v10_28 = (v12_0.changed(v10_26) | v12_0.changed(p42));
        int v14_19 = v12_0.rememberedValue();
        if ((v10_28 != null) || (v14_19 == v11_23.getEmpty())) {
            v14_19 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$onChangeAssistant$1$1(v8_21, p42);
            v12_0.updateRememberedValue(v14_19);
        }
        v12_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v19_1 = ((kotlin.jvm.functions.Function0) v14_19);
        androidx.compose.ui.Modifier v10_30 = Boolean.valueOf(v8_21);
        v12_0.startReplaceableGroup(511388516);
        androidx.compose.ui.Modifier v10_32 = (v12_0.changed(v10_30) | v12_0.changed(p43));
        int v13_22 = v12_0.rememberedValue();
        if ((v10_32 != null) || (v13_22 == v11_23.getEmpty())) {
            v13_22 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$onPlatformSetting$1$1(v8_21, p43);
            v12_0.updateRememberedValue(v13_22);
        }
        v12_0.endReplaceableGroup();
        int v13_24 = ((kotlin.jvm.functions.Function0) v13_22);
        v12_0.startReplaceableGroup(-492369756);
        int v8_0 = v12_0.rememberedValue();
        if (v8_0 == v11_23.getEmpty()) {
            v12_0.updateRememberedValue(p44);
            v8_0 = p44;
        }
        v12_0.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v20_1 = ((kotlin.jvm.functions.Function0) v8_0);
        v12_0.startReplaceableGroup(-492369756);
        int v8_1 = v12_0.rememberedValue();
        if (v8_1 == v11_23.getEmpty()) {
            v12_0.updateRememberedValue(p45);
            v8_1 = p45;
        }
        v12_0.endReplaceableGroup();
        int v8_2 = ((kotlin.jvm.functions.Function2) v8_1);
        v12_0.startReplaceableGroup(-492369756);
        androidx.compose.ui.Modifier v10_2 = v12_0.rememberedValue();
        if (v10_2 == v11_23.getEmpty()) {
            v12_0.updateRememberedValue(p46);
            v10_2 = p46;
        }
        v12_0.endReplaceableGroup();
        androidx.compose.ui.Modifier v10_3 = ((kotlin.jvm.functions.Function1) v10_2);
        v12_0.startReplaceableGroup(-492369756);
        int v14_1 = v12_0.rememberedValue();
        if (v14_1 == v11_23.getEmpty()) {
            v14_1 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$onTogglePlatform$1$1(p40);
            v12_0.updateRememberedValue(v14_1);
        }
        v12_0.endReplaceableGroup();
        androidx.compose.ui.Modifier v21_1 = ((kotlin.reflect.KFunction) v14_1);
        v12_0.startReplaceableGroup(-492369756);
        int v14_3 = v12_0.rememberedValue();
        if (v14_3 == v11_23.getEmpty()) {
            v14_3 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$onSelectInterval$1$1(p40);
            v12_0.updateRememberedValue(v14_3);
        }
        v12_0.endReplaceableGroup();
        int v22_1 = ((kotlin.reflect.KFunction) v14_3);
        v12_0.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v9_4 = v12_0.rememberedValue();
        if (v9_4 == v11_23.getEmpty()) {
            v9_4 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$onCustomInput$1$1(p40);
            v12_0.updateRememberedValue(v9_4);
        }
        v12_0.endReplaceableGroup();
        int v23_1 = ((kotlin.reflect.KFunction) v9_4);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$1(p40, v10_3, v8_2, 0), v12_0, 70);
        int v8_4 = androidx.compose.ui.Modifier.Companion;
        int v11_4 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v8_4, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
        v12_0.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v30 = androidx.compose.ui.Alignment.Companion;
        boolean v16_0 = v11_4;
        androidx.compose.runtime.ScopeUpdateScope v9_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v30.getTopStart(), 0, v12_0, 0);
        androidx.compose.foundation.layout.Arrangement v17_0 = v13_24;
        v12_0.startReplaceableGroup(-1323940314);
        int v13_3 = ((androidx.compose.ui.unit.Density) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.Modifier v10_7 = ((androidx.compose.ui.unit.LayoutDirection) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v14_8 = ((androidx.compose.ui.platform.ViewConfiguration) v12_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v11_6 = v31.getConstructor();
        androidx.compose.runtime.State v32 = v0_9;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$3 v0_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_0);
        if (v12_0.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_0.startReusableNode();
        if (!v12_0.getInserting()) {
            v12_0.useNode();
        } else {
            v12_0.createNode(v11_6);
        }
        v12_0.disableReusing();
        int v11_7 = androidx.compose.runtime.Updater.constructor-impl(v12_0);
        androidx.compose.runtime.Updater.set-impl(v11_7, v9_10, v31.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_7, v13_3, v31.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_7, v10_7, v31.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_7, v14_8, v31.getSetViewConfiguration());
        v12_0.enableReusing();
        v0_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_0)), v12_0, Integer.valueOf(0));
        v12_0.startReplaceableGroup(2058660585);
        com.yunke.helper.compose.theme.AppDimensions v15_0 = v12_0;
        kotlin.jvm.functions.Function0 v2_1 = v8_4;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel v1_9 = v17_0;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v12_0, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_4, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v15_0, 25016, 104);
        androidx.compose.runtime.Composer v12_2 = v15_0;
        int v8_10 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_1, 0, 1, 0), v12_2, 6);
        v12_2.startReplaceableGroup(-483455358);
        androidx.compose.foundation.layout.Arrangement v17_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        int v11_11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_2.getTop(), v30.getStart(), v12_2, 0);
        v12_2.startReplaceableGroup(-1323940314);
        int v14_13 = ((androidx.compose.ui.unit.Density) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        com.yunke.helper.compose.theme.AppDimensions v15_4 = ((androidx.compose.ui.unit.LayoutDirection) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.runtime.ScopeUpdateScope v9_18 = ((androidx.compose.ui.platform.ViewConfiguration) v12_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.Modifier v10_11 = v31.getConstructor();
        int v8_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_10);
        if (v12_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_2.startReusableNode();
        if (!v12_2.getInserting()) {
            v12_2.useNode();
        } else {
            v12_2.createNode(v10_11);
        }
        v12_2.disableReusing();
        androidx.compose.ui.Modifier v10_12 = androidx.compose.runtime.Updater.constructor-impl(v12_2);
        androidx.compose.runtime.Updater.set-impl(v10_12, v11_11, v31.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v10_12, v14_13, v31.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v10_12, v15_4, v31.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v10_12, v9_18, v31.getSetViewConfiguration());
        v12_2.enableReusing();
        v8_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_2)), v12_2, Integer.valueOf(0));
        v12_2.startReplaceableGroup(2058660585);
        int v14_15 = v12_2;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("AI智能回复设置", v18_1, 2131231884, 0, 0, 0, v14_15, 54, 56);
        androidx.compose.runtime.Composer v12_4 = v14_15;
        float v25_4 = v2_1;
        int v14_16 = v25_4;
        com.yunke.helper.compose.theme.AppDimensions v15_6 = com.yunke.helper.compose.theme.AppDimensions.a;
        kotlin.jvm.functions.Function0 v2_4 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.imePadding(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v25_4, 1065353216, 0, 2, 0)), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v12_4, 0, 1), 0, 0, 0, 14, 0), v15_6.M5(), 0, 2, 0);
        v12_4.startReplaceableGroup(-483455358);
        int v8_19 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_2.getTop(), v30.getStart(), v12_4, 0);
        v12_4.startReplaceableGroup(-1323940314);
        androidx.compose.ui.Modifier v10_20 = ((androidx.compose.ui.unit.Density) v12_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v11_20 = ((androidx.compose.ui.unit.LayoutDirection) v12_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v13_15 = ((androidx.compose.ui.platform.ViewConfiguration) v12_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        kotlin.jvm.functions.Function0 v4_2 = v31.getConstructor();
        kotlin.jvm.functions.Function0 v2_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_4);
        if (v12_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v12_4.startReusableNode();
        if (!v12_4.getInserting()) {
            v12_4.useNode();
        } else {
            v12_4.createNode(v4_2);
        }
        int v8_27;
        v12_4.disableReusing();
        kotlin.jvm.functions.Function0 v4_3 = androidx.compose.runtime.Updater.constructor-impl(v12_4);
        androidx.compose.runtime.Updater.set-impl(v4_3, v8_19, v31.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v4_3, v10_20, v31.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v4_3, v11_20, v31.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v4_3, v13_15, v31.getSetViewConfiguration());
        v12_4.enableReusing();
        v2_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_4)), v12_4, Integer.valueOf(0));
        v12_4.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.AssistantCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).q(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).p(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).o(), v19_1, v12_4, 0);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_16, v15_6.m()), v12_4, 6);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.PlatformCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).x(), v1_9, ((kotlin.jvm.functions.Function1) v21_1), v12_4, 392);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_16, v15_6.m()), v12_4, 6);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.CheckIntervalCard(com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).r(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).s(), ((kotlin.jvm.functions.Function1) v22_1), ((kotlin.jvm.functions.Function1) v23_1), v12_4, 3456);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v14_16, v15_6.m()), v12_4, 6);
        v12_4.endReplaceableGroup();
        v12_4.endNode();
        v12_4.endReplaceableGroup();
        v12_4.endReplaceableGroup();
        int v11_26 = (com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).z() ^ 1);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$3 v0_11 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v14_16, v15_6.L5(), 0, 2, 0)), 0, 0, 0, v15_6.T5(), 7, 0);
        if (com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen$lambda$0(v32).t()) {
            v8_27 = v14_16;
        } else {
            v8_27 = androidx.compose.ui.draw.AlphaKt.alpha(v14_16, 1051931443);
        }
        com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("保存方案", v20_1, v0_11.then(v8_27), v11_26, v12_4, 54, 0);
        v12_4.endReplaceableGroup();
        v12_4.endNode();
        v12_4.endReplaceableGroup();
        v12_4.endReplaceableGroup();
        v12_4.endReplaceableGroup();
        v12_4.endNode();
        v12_4.endReplaceableGroup();
        v12_4.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_29 = v12_4.endRestartGroup();
        if (v9_29 != null) {
            v9_29.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreen$3(p40, p41, p42, p43, p44, p45, p46, p48));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState HostingAiReplyScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyUiState) p0.getValue());
    }

    private static final void HostingAiReplyScreenPreview(androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v8 = p10.startRestartGroup(-1602164970);
        if ((p11 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1602164970, p11, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenPreview (HostingAiReplyScreen.kt:583)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreen(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingAiReplyViewModel(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$6.a, v8, 1797560);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v10_3 = v8.endRestartGroup();
        if (v10_3 != null) {
            v10_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$HostingAiReplyScreenPreview$7(p11));
            return;
        } else {
            return;
        }
    }

    private static final void PlatformCard(java.util.List p7, kotlin.jvm.functions.Function0 p8, kotlin.jvm.functions.Function1 p9, androidx.compose.runtime.Composer p10, int p11)
    {
        androidx.compose.runtime.Composer v4 = p10.startRestartGroup(1356971274);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1356971274, p11, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.PlatformCard (HostingAiReplyScreen.kt:305)");
        }
        v4.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$2 v0_1 = v4.rememberedValue();
        int v1_0 = androidx.compose.runtime.Composer.Companion;
        if (v0_1 == v1_0.getEmpty()) {
            v4.updateRememberedValue(p8);
            v0_1 = p8;
        }
        v4.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$2 v0_2 = ((kotlin.jvm.functions.Function0) v0_1);
        v4.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v10_1 = v4.rememberedValue();
        if (v10_1 == v1_0.getEmpty()) {
            v10_1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
            v4.updateRememberedValue(v10_1);
        }
        v4.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, 257034436, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$1(v0_2, ((androidx.compose.runtime.MutableState) v10_1), p7, p9)), v4, 384, 3);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v10_7 = v4.endRestartGroup();
        if (v10_7 != null) {
            v10_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformCard$2(p7, p8, p9, p11));
            return;
        } else {
            return;
        }
    }

    private static final boolean PlatformCard$lambda$17(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void PlatformCard$lambda$18(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final void PlatformRow(com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel p62, kotlin.jvm.functions.Function0 p63, androidx.compose.runtime.Composer p64, int p65)
    {
        androidx.compose.ui.graphics.painter.Painter v4_4;
        androidx.compose.runtime.Composer v11_1 = p64.startRestartGroup(-1925608251);
        if ((p65 & 14) != 0) {
            v4_4 = p65;
        } else {
            androidx.compose.ui.graphics.painter.Painter v4_1;
            if (!v11_1.changed(p62)) {
                v4_1 = 2;
            } else {
                v4_1 = 4;
            }
            v4_4 = (v4_1 | p65);
        }
        if ((p65 & 112) == 0) {
            String v5_9;
            if (!v11_1.changedInstance(p63)) {
                v5_9 = 16;
            } else {
                v5_9 = 32;
            }
            v4_4 |= v5_9;
        }
        if (((v4_4 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1925608251, v4_4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.PlatformRow (HostingAiReplyScreen.kt:379)");
            }
            androidx.compose.ui.Modifier$Companion v3_12 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            androidx.compose.ui.Modifier$Companion v14 = androidx.compose.ui.Modifier.Companion;
            int v15_2 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v29 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.painter.Painter v4_16 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14, 0, 1, 0), v15_2.P(), com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.getHostingInnerRowShape()), p63, v11_1, (v4_4 & 112)), v29.k5(), v29.l5());
            v11_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier$Companion v3_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v3_12, v11_1, 48);
            v11_1.startReplaceableGroup(-1323940314);
            String v5_25 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v6_14 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_7 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_7 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_5 = v8_7.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v4_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_16);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v9_5);
            }
            v11_1.disableReusing();
            int v9_0 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v9_0, v3_13, v8_7.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_0, v5_25, v8_7.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_0, v6_14, v8_7.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_0, v7_7, v8_7.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppColors v64_1 = v15_2;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p62.g(), v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14, v29.i5()), 0, 0, 0, 0, v11_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14, v29.j5()), v11_1, 6);
            androidx.compose.ui.Modifier v6_3 = v14;
            androidx.compose.ui.Modifier$Companion v3_7 = v6_3;
            androidx.compose.runtime.Composer v25 = v11_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(p62.i(), androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v6_3, 1065353216, 0, 2, 0), v64_1.O3(), v29.I6(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25, 3456, 0, 65520);
            v11_1 = v25;
            v11_1.startReplaceableGroup(852876898);
            if (p62.j()) {
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231264, v11_1, 0), "已选择", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_7, v29.h5()), 0, 0, 0, 0, v11_1, 440, 120);
            }
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_4 = v11_1.endRestartGroup();
        if (v0_4) {
            v0_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt$PlatformRow$2(p62, p63, p65));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$AssistantCard(String p0, String p1, String p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.AssistantCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$ChangeAssistantChip(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.ChangeAssistantChip(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$CheckIntervalCard(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval p0, String p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.CheckIntervalCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$CustomIntervalChip(boolean p0, String p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3, androidx.compose.ui.Modifier p4, androidx.compose.runtime.Composer p5, int p6, int p7)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.CustomIntervalChip(p0, p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static final synthetic void access$HostingAiReplyScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.HostingAiReplyScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$PlatformCard(java.util.List p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.PlatformCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic boolean access$PlatformCard$lambda$17(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.PlatformCard$lambda$17(p0);
    }

    public static final synthetic void access$PlatformCard$lambda$18(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.PlatformCard$lambda$18(p0, p1);
        return;
    }

    public static final synthetic void access$PlatformRow(com.yunke.helper.ui.newMain.aiHosting.model.ReplyPlatformUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingAiReplyScreenKt.PlatformRow(p0, p1, p2, p3);
        return;
    }
}
