package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingEmployeeEditScreenKt {
    private static final float SAVE_BLOCKED_ALPHA = 1051931443;

    private static final void DescCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p14, kotlin.jvm.functions.Function1 p15, kotlin.jvm.functions.Function1 p16, kotlin.jvm.functions.Function0 p17, androidx.compose.runtime.Composer p18, int p19)
    {
        int v2_2;
        androidx.compose.runtime.Composer v11 = p18.startRestartGroup(-1398382386);
        if ((p19 & 14) != 0) {
            v2_2 = p19;
        } else {
            int v2_1;
            if (!v11.changed(p14)) {
                v2_1 = 2;
            } else {
                v2_1 = 4;
            }
            v2_2 = (v2_1 | p19);
        }
        if ((p19 & 112) == 0) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v3_2;
            if (!v11.changedInstance(p15)) {
                v3_2 = 16;
            } else {
                v3_2 = 32;
            }
            v2_2 |= v3_2;
        }
        if ((p19 & 896) == 0) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v3_5;
            if (!v11.changedInstance(p16)) {
                v3_5 = 128;
            } else {
                v3_5 = 256;
            }
            v2_2 |= v3_5;
        }
        if ((p19 & 7168) == 0) {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v3_8;
            if (!v11.changedInstance(p17)) {
                v3_8 = 1024;
            } else {
                v3_8 = 2048;
            }
            v2_2 |= v3_8;
        }
        if (((v2_2 & 5851) == 1170) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1398382386, v2_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.DescCard (HostingEmployeeEditScreen.kt:450)");
            }
            boolean v0_1 = p14.r();
            v11.startReplaceableGroup(1157296644);
            boolean v0_2 = v11.changed(v0_1);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v3_14 = v11.rememberedValue();
            if ((v0_2) || (v3_14 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v3_14 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$DescCard$onFull$1$1(p16, p14);
                v11.updateRememberedValue(v3_14);
            }
            v11.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11, 868217940, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$DescCard$1(p17, v2_2, p14, ((kotlin.jvm.functions.Function0) v3_14), p15)), v11, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v8_3 = v11.endRestartGroup();
        if (v8_3 != 0) {
            v8_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$DescCard$2(p14, p15, p16, p17, p19));
            return;
        } else {
            return;
        }
    }

    private static final void EditDivider(androidx.compose.runtime.Composer p8, int p9)
    {
        androidx.compose.runtime.ScopeUpdateScope v8_1 = p8.startRestartGroup(1381818667);
        if ((p9 == 0) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1381818667, p9, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EditDivider (HostingEmployeeEditScreen.kt:357)");
            }
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), com.yunke.helper.compose.theme.AppDimensions.a.C()), com.yunke.helper.compose.theme.AppColors.a.d(), 0, 2, 0), v8_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v8_2 = v8_1.endRestartGroup();
        if (v8_2 != null) {
            v8_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$EditDivider$1(p9));
            return;
        } else {
            return;
        }
    }

    private static final void EditFieldRow-CBfj69M(String p73, boolean p74, boolean p75, String p76, String p77, boolean p78, kotlin.jvm.functions.Function1 p79, int p80, androidx.compose.runtime.Composer p81, int p82, int p83)
    {
        String v11_0;
        int v4_1;
        androidx.compose.foundation.layout.BoxScopeInstance v1_11 = p81.startRestartGroup(164022639);
        if ((p83 & 1) == 0) {
            v11_0 = p73;
            if ((p82 & 14) != 0) {
                v4_1 = p82;
            } else {
                int v4_3;
                if (!v1_11.changed(p73)) {
                    v4_3 = 2;
                } else {
                    v4_3 = 4;
                }
                v4_1 = (v4_3 | p82);
            }
        } else {
            v4_1 = (p82 | 6);
            v11_0 = p73;
        }
        if ((p83 & 2) == 0) {
            if ((p82 & 112) == 0) {
                String v5_3;
                if (!v1_11.changed(p74)) {
                    v5_3 = 16;
                } else {
                    v5_3 = 32;
                }
                v4_1 |= v5_3;
            }
        } else {
            v4_1 |= 48;
        }
        if ((p83 & 4) == 0) {
            if ((p82 & 896) == 0) {
                String v5_7;
                if (!v1_11.changed(p75)) {
                    v5_7 = 128;
                } else {
                    v5_7 = 256;
                }
                v4_1 |= v5_7;
            }
        } else {
            v4_1 |= 384;
        }
        String v5_10;
        if ((p83 & 8) == 0) {
            if ((p82 & 7168) != 0) {
                v5_10 = p76;
            } else {
                boolean v6_1;
                v5_10 = p76;
                if (!v1_11.changed(p76)) {
                    v6_1 = 1024;
                } else {
                    v6_1 = 2048;
                }
                v4_1 |= v6_1;
            }
        } else {
            v4_1 |= 3072;
        }
        boolean v6_5;
        if ((p83 & 16) == 0) {
            if ((57344 & p82) != 0) {
                v6_5 = p77;
            } else {
                kotlin.jvm.functions.Function1 v7_1;
                v6_5 = p77;
                if (!v1_11.changed(p77)) {
                    v7_1 = 8192;
                } else {
                    v7_1 = 16384;
                }
                v4_1 |= v7_1;
            }
        } else {
            v4_1 |= 24576;
        }
        kotlin.jvm.functions.Function1 v7_6;
        if ((p83 & 32) == 0) {
            if ((458752 & p82) != 0) {
                v7_6 = p78;
            } else {
                int v8_3;
                v7_6 = p78;
                if (!v1_11.changed(p78)) {
                    v8_3 = 65536;
                } else {
                    v8_3 = 131072;
                }
                v4_1 |= v8_3;
            }
        } else {
            v4_1 |= 196608;
        }
        int v8_0;
        if ((p83 & 64) == 0) {
            if ((3670016 & p82) != 0) {
                v8_0 = p79;
            } else {
                androidx.compose.ui.Modifier v12_33;
                v8_0 = p79;
                if (!v1_11.changedInstance(p79)) {
                    v12_33 = 524288;
                } else {
                    v12_33 = 1048576;
                }
                v4_1 |= v12_33;
            }
        } else {
            v4_1 |= 1572864;
        }
        long v13_2;
        androidx.compose.ui.Modifier v12_0 = (p83 & 128);
        if (v12_0 == null) {
            if ((29360128 & p82) != 0) {
                v13_2 = p80;
            } else {
                kotlin.jvm.functions.Function1 v14_1;
                v13_2 = p80;
                if (!v1_11.changed(p80)) {
                    v14_1 = 4194304;
                } else {
                    v14_1 = 8388608;
                }
                v4_1 |= v14_1;
            }
        } else {
            v4_1 |= 12582912;
        }
        if (((23967451 & v4_1) == 4793490) && (v1_11.getSkipping())) {
            v1_11.skipToGroupEnd();
            String v11_1 = v1_11;
            int v8_1 = v13_2;
        } else {
            int v36;
            if (v12_0 == null) {
                v36 = v13_2;
            } else {
                v36 = androidx.compose.ui.text.input.KeyboardType.Companion.getText-PjHm6EE();
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(164022639, v4_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EditFieldRow (HostingEmployeeEditScreen.kt:373)");
            }
            boolean v0_0 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.Modifier v12_5 = v0_0.getCenterVertically();
            long v13_5 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Alignment$Companion v80_1 = v0_0;
            com.yunke.helper.compose.theme.AppDimensions v37 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier$Companion v2_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v13_5, 0, 1, 0), 0, v37.D(), 1, 0);
            v1_11.startReplaceableGroup(693286680);
            androidx.compose.ui.text.TextStyle v16_0 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Modifier v12_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_0.getStart(), v12_5, v1_11, 48);
            v1_11.startReplaceableGroup(-1323940314);
            boolean v0_4 = ((androidx.compose.ui.unit.Density) v1_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function1 v14_10 = ((androidx.compose.ui.unit.LayoutDirection) v1_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v15_5 = ((androidx.compose.ui.platform.ViewConfiguration) v1_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v38 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v3_3 = v38.getConstructor();
            androidx.compose.ui.Modifier$Companion v2_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_2);
            if (v1_11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_11.startReusableNode();
            if (!v1_11.getInserting()) {
                v1_11.useNode();
            } else {
                v1_11.createNode(v3_3);
            }
            v1_11.disableReusing();
            int v3_4 = androidx.compose.runtime.Updater.constructor-impl(v1_11);
            String v39 = v4_1;
            androidx.compose.runtime.Updater.set-impl(v3_4, v12_6, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_4, v0_4, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_4, v14_10, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_4, v15_5, v38.getSetViewConfiguration());
            v1_11.enableReusing();
            v2_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_11)), v1_11, Integer.valueOf(0));
            v1_11.startReplaceableGroup(2058660585);
            int v4_7 = v80_1.getCenterVertically();
            v1_11.startReplaceableGroup(693286680);
            int v4_8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v16_0.getStart(), v4_7, v1_11, 48);
            v1_11.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v14_14 = ((androidx.compose.ui.unit.Density) v1_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v15_8 = ((androidx.compose.ui.unit.LayoutDirection) v1_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v12_12 = ((androidx.compose.ui.platform.ViewConfiguration) v1_11.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v3_6 = v38.getConstructor();
            boolean v0_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_5);
            if (v1_11.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v1_11.startReusableNode();
            if (!v1_11.getInserting()) {
                v1_11.useNode();
            } else {
                v1_11.createNode(v3_6);
            }
            v1_11.disableReusing();
            int v3_7 = androidx.compose.runtime.Updater.constructor-impl(v1_11);
            androidx.compose.runtime.Updater.set-impl(v3_7, v4_8, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v3_7, v14_14, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v3_7, v15_8, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v3_7, v12_12, v38.getSetViewConfiguration());
            v1_11.enableReusing();
            v0_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v1_11)), v1_11, Integer.valueOf(0));
            v1_11.startReplaceableGroup(2058660585);
            boolean v0_12 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.Modifier$Companion v2_11 = v13_5;
            int v3_9 = androidx.compose.ui.text.font.FontWeight.Companion;
            String v32_0 = v1_11;
            androidx.compose.material3.TextKt.Text--4IGK_g(v11_0, 0, v0_12.O3(), v37.E(), 0, v3_9.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v32_0, ((v39 & 14) | 200064), 0, 65490);
            String v11_2 = v32_0;
            v11_2.startReplaceableGroup(1469935948);
            if (p74) {
                String v32_1 = v11_2;
                androidx.compose.material3.TextKt.Text--4IGK_g("*", 0, v0_12.h(), v37.E(), 0, v3_9.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v32_1, 200070, 0, 65490);
                v11_2 = v32_1;
            }
            v11_2.endReplaceableGroup();
            v11_2.startReplaceableGroup(510119743);
            if (p75) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v2_11, v37.O()), v11_2, 6);
                int v18_2 = v11_2;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231280, v11_2, 0), "锁定", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v2_11, v37.N()), 0, 0, 0, 0, v18_2, 440, 120);
                v11_2 = v18_2;
            }
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            v11_2.endNode();
            v11_2.endReplaceableGroup();
            v11_2.endReplaceableGroup();
            int v3_17 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v2_11, v37.Se(), 0, 0, 0, 14, 0), 1065353216, 0, 2, 0);
            v11_2.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v12_25 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v80_1.getTopStart(), 0, v11_2, 0);
            v11_2.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.BoxScopeInstance v1_3 = ((androidx.compose.ui.unit.Density) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v13_13 = ((androidx.compose.ui.unit.LayoutDirection) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v14_19 = ((androidx.compose.ui.platform.ViewConfiguration) v11_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v15_13 = v38.getConstructor();
            int v3_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_17);
            if (v11_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_2.startReusableNode();
            if (!v11_2.getInserting()) {
                v11_2.useNode();
            } else {
                v11_2.createNode(v15_13);
            }
            v11_2.disableReusing();
            long v15_14 = androidx.compose.runtime.Updater.constructor-impl(v11_2);
            androidx.compose.runtime.Updater.set-impl(v15_14, v12_25, v38.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_14, v1_3, v38.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_14, v13_13, v38.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_14, v14_19, v38.getSetViewConfiguration());
            v11_2.enableReusing();
            v3_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_2)), v11_2, Integer.valueOf(0));
            v11_2.startReplaceableGroup(2058660585);
            androidx.compose.ui.text.TextStyle v16_7 = v36;
            int v3_19 = v16_7;
            int v27_3 = v11_2;
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(v5_10, v8_0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_11, 0, 1, 0), v7_6, 0, new androidx.compose.ui.text.TextStyle(v0_12.s0(), v37.F(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getEnd-e0LSkKk()), 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3915772, 0), new androidx.compose.foundation.text.KeyboardOptions(0, 0, v16_7, 0, 11, 0), 0, 1, 0, 0, 0, 0, 0, new androidx.compose.ui.graphics.SolidColor(v0_12.g(), 0), 0, v27_3, (((((v39 >> 9) & 14) | 100663680) | ((v39 >> 15) & 112)) | ((v39 >> 6) & 7168)), 24576, 48784);
            v11_1 = v27_3;
            v11_1.startReplaceableGroup(510121062);
            if (p76.length() == 0) {
                String v32_2 = v11_1;
                androidx.compose.material3.TextKt.Text--4IGK_g(v6_5, androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v2_11, v80_1.getCenterEnd()), v0_12.f(), v37.F(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v32_2, (((v39 >> 12) & 14) | 3456), 0, 65520);
                v11_1 = v32_2;
            }
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            v11_1.endNode();
            v11_1.endReplaceableGroup();
            v11_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v8_1 = v3_19;
        }
        String v11_7 = v11_1.endRestartGroup();
        if (v11_7 != null) {
            v11_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$EditFieldRow$2(p73, p74, p75, p76, p77, p78, p79, v8_1, p82, p83));
            return;
        } else {
            return;
        }
    }

    private static final void FixedAvatarHeader(androidx.compose.runtime.Composer p18, int p19)
    {
        androidx.compose.runtime.Composer v9 = p18.startRestartGroup(1002896352);
        if ((p19 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1002896352, p19, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.FixedAvatarHeader (HostingEmployeeEditScreen.kt:279)");
            }
            boolean v1_5 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.graphics.painter.Painter v2_3 = v1_5.getCenter();
            int v3_2 = androidx.compose.ui.Modifier.Companion;
            int v7_7 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v8_4 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0), 0, 0, 0, v7_7.df(), 7, 0);
            v9.startReplaceableGroup(733328855);
            androidx.compose.ui.graphics.painter.Painter v2_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_3, 0, v9, 6);
            v9.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v13_3 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v14_3 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v15_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v4_7 = v16_1.getConstructor();
            int v8_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_4);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v4_7);
            }
            v9.disableReusing();
            androidx.compose.ui.Modifier v4_8 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v4_8, v2_7, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_8, v13_3, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_8, v14_3, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_8, v15_3, v16_1.getSetViewConfiguration());
            v9.enableReusing();
            v8_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v4_2 = androidx.compose.foundation.BorderKt.border(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_2, v7_7.t()), androidx.compose.foundation.BorderStrokeKt.BorderStroke-cXLIe8U(v7_7.u(), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            v9.startReplaceableGroup(733328855);
            boolean v1_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_5.getTopStart(), 0, v9, 0);
            v9.startReplaceableGroup(-1323940314);
            int v5_4 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_5 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = v16_1.getConstructor();
            androidx.compose.ui.Modifier v4_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_2);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v10_0);
            }
            v9.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v10_1, v1_2, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v5_4, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_5, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_2, v16_1.getSetViewConfiguration());
            v9.enableReusing();
            v4_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231270, v9, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v3_2, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getCrop(), 0, 0, v9, 25016, 104);
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_13 = v9.endRestartGroup();
        if (v1_13) {
            v1_13.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$FixedAvatarHeader$2(p19));
            return;
        } else {
            return;
        }
    }

    private static final void HostingEmployeeEditContent(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p50, kotlin.jvm.functions.Function0 p51, kotlin.jvm.functions.Function0 p52, kotlin.jvm.functions.Function1 p53, kotlin.jvm.functions.Function1 p54, kotlin.jvm.functions.Function1 p55, kotlin.jvm.functions.Function1 p56, kotlin.jvm.functions.Function0 p57, kotlin.jvm.functions.Function0 p58, kotlin.jvm.functions.Function1 p59, kotlin.jvm.functions.Function1 p60, kotlin.jvm.functions.Function1 p61, kotlin.jvm.functions.Function1 p62, kotlin.jvm.functions.Function1 p63, kotlin.jvm.functions.Function0 p64, androidx.compose.runtime.Composer p65, int p66, int p67)
    {
        boolean v16_0;
        Object v2_1 = p65.startRestartGroup(-1772834701);
        kotlin.jvm.functions.Function0 v17_0 = 4;
        if ((p66 & 14) != 0) {
            v16_0 = p66;
        } else {
            boolean v16_7;
            if (!v2_1.changed(p50)) {
                v16_7 = 2;
            } else {
                v16_7 = 4;
            }
            v16_0 = (p66 | v16_7);
        }
        kotlin.jvm.functions.Function0 v20_0 = 16;
        if ((p66 & 112) == 0) {
            kotlin.jvm.functions.Function0 v19_3;
            if (!v2_1.changedInstance(p51)) {
                v19_3 = 16;
            } else {
                v19_3 = 32;
            }
            v16_0 |= v19_3;
        }
        kotlin.jvm.functions.Function0 v19_0 = 128;
        if ((p66 & 896) == 0) {
            kotlin.jvm.functions.Function1 v3_26;
            if (!v2_1.changedInstance(p52)) {
                v3_26 = 128;
            } else {
                v3_26 = 256;
            }
            v16_0 |= v3_26;
        }
        int v23_0 = 1024;
        if ((p66 & 7168) == 0) {
            kotlin.jvm.functions.Function1 v3_30;
            if (!v2_1.changedInstance(p53)) {
                v3_30 = 1024;
            } else {
                v3_30 = 2048;
            }
            v16_0 |= v3_30;
        }
        if ((57344 & p66) == 0) {
            kotlin.jvm.functions.Function1 v3_35;
            if (!v2_1.changedInstance(p54)) {
                v3_35 = 8192;
            } else {
                v3_35 = 16384;
            }
            v16_0 |= v3_35;
        }
        if ((458752 & p66) == 0) {
            kotlin.jvm.functions.Function1 v3_42;
            if (!v2_1.changedInstance(p55)) {
                v3_42 = 65536;
            } else {
                v3_42 = 131072;
            }
            v16_0 |= v3_42;
        }
        if ((3670016 & p66) == 0) {
            kotlin.jvm.functions.Function1 v3_51;
            if (!v2_1.changedInstance(p56)) {
                v3_51 = 524288;
            } else {
                v3_51 = 1048576;
            }
            v16_0 |= v3_51;
        }
        if ((29360128 & p66) == 0) {
            kotlin.jvm.functions.Function1 v3_58;
            if (!v2_1.changedInstance(p57)) {
                v3_58 = 4194304;
            } else {
                v3_58 = 8388608;
            }
            v16_0 |= v3_58;
        }
        if ((234881024 & p66) == 0) {
            kotlin.jvm.functions.Function1 v3_0;
            if (!v2_1.changedInstance(p58)) {
                v3_0 = 33554432;
            } else {
                v3_0 = 67108864;
            }
            v16_0 |= v3_0;
        }
        if ((1879048192 & p66) == 0) {
            kotlin.jvm.functions.Function1 v3_4;
            if (!v2_1.changedInstance(p59)) {
                v3_4 = 268435456;
            } else {
                v3_4 = 536870912;
            }
            v16_0 |= v3_4;
        }
        boolean v16_2;
        kotlin.jvm.functions.Function1 v3_5 = v16_0;
        if ((p67 & 14) != 0) {
            v16_2 = p67;
        } else {
            if (!v2_1.changedInstance(p60)) {
                v17_0 = 2;
            }
            v16_2 = (p67 | v17_0);
        }
        if ((p67 & 112) == 0) {
            if (v2_1.changedInstance(p61)) {
                v20_0 = 32;
            }
            v16_2 |= v20_0;
        }
        if ((p67 & 896) == 0) {
            if (v2_1.changedInstance(p62)) {
                v19_0 = 256;
            }
            v16_2 |= v19_0;
        }
        if ((p67 & 7168) == 0) {
            if (v2_1.changedInstance(p63)) {
                v23_0 = 2048;
            }
            v16_2 |= v23_0;
        }
        if ((p67 & 57344) == 0) {
            kotlin.jvm.functions.Function0 v17_8;
            if (!v2_1.changedInstance(p64)) {
                v17_8 = 8192;
            } else {
                v17_8 = 16384;
            }
            v16_2 |= v17_8;
        }
        kotlin.jvm.functions.Function0 v4_3;
        kotlin.jvm.functions.Function0 v4_2 = v16_2;
        if (((v3_5 & 1533916891) == 306783378) && (((46811 & v4_2) == 9362) && (v2_1.getSkipping()))) {
            v2_1.skipToGroupEnd();
            v4_3 = v2_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1772834701, v3_5, v4_2, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditContent (HostingEmployeeEditScreen.kt:157)");
            }
            v2_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v4_4 = v2_1.rememberedValue();
            androidx.compose.runtime.Composer$Companion v26 = androidx.compose.runtime.Composer.Companion;
            if (v4_4 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p51);
                v4_4 = p51;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v27_1 = ((kotlin.jvm.functions.Function0) v4_4);
            v2_1.startReplaceableGroup(1157296644);
            kotlin.jvm.functions.Function0 v4_6 = v2_1.changed(p52);
            androidx.compose.ui.unit.LayoutDirection v5_7 = v2_1.rememberedValue();
            if ((v4_6 != null) || (v5_7 == v26.getEmpty())) {
                v2_1.updateRememberedValue(p52);
                v5_7 = p52;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v28_1 = ((kotlin.jvm.functions.Function0) v5_7);
            v2_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function0 v4_8 = v2_1.rememberedValue();
            if (v4_8 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p53);
                v4_8 = p53;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v4_9 = ((kotlin.jvm.functions.Function1) v4_8);
            v2_1.startReplaceableGroup(-492369756);
            androidx.compose.ui.unit.LayoutDirection v5_9 = v2_1.rememberedValue();
            if (v5_9 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p54);
                v5_9 = p54;
            }
            v2_1.endReplaceableGroup();
            androidx.compose.ui.unit.LayoutDirection v5_10 = ((kotlin.jvm.functions.Function1) v5_9);
            v2_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_12 = v2_1.rememberedValue();
            kotlin.jvm.functions.Function0 v30 = v3_5;
            if (v0_12 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p55);
                v0_12 = p55;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v3_9 = ((kotlin.jvm.functions.Function1) v0_12);
            v2_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_14 = v2_1.rememberedValue();
            kotlin.jvm.functions.Function1 v31 = v3_9;
            if (v0_14 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p56);
                v0_14 = p56;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v32_1 = ((kotlin.jvm.functions.Function1) v0_14);
            v2_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_11 = v2_1.rememberedValue();
            if (v3_11 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p57);
                v3_11 = p57;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v33_1 = ((kotlin.jvm.functions.Function0) v3_11);
            v2_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_12 = v2_1.rememberedValue();
            if (v3_12 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p58);
                v3_12 = p58;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v34_1 = ((kotlin.jvm.functions.Function0) v3_12);
            v2_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_13 = v2_1.rememberedValue();
            if (v3_13 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p59);
                v3_13 = p59;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v3_14 = ((kotlin.jvm.functions.Function1) v3_13);
            v2_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_22 = v2_1.rememberedValue();
            androidx.compose.ui.Modifier v35_0 = v3_14;
            if (v0_22 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p60);
                v0_22 = p60;
            }
            v2_1.endReplaceableGroup();
            int v36_1 = ((kotlin.jvm.functions.Function1) v0_22);
            v2_1.startReplaceableGroup(-492369756);
            kotlin.jvm.functions.Function1 v3_16 = v2_1.rememberedValue();
            if (v3_16 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p61);
                v3_16 = p61;
            }
            v2_1.endReplaceableGroup();
            kotlin.jvm.functions.Function1 v3_17 = ((kotlin.jvm.functions.Function1) v3_16);
            v2_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_26 = v2_1.rememberedValue();
            if (v0_26 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p62);
                v0_26 = p62;
            }
            v2_1.endReplaceableGroup();
            int v37_1 = ((kotlin.jvm.functions.Function1) v0_26);
            v2_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_28 = v2_1.rememberedValue();
            if (v0_28 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p63);
                v0_28 = p63;
            }
            v2_1.endReplaceableGroup();
            int v38_1 = ((kotlin.jvm.functions.Function1) v0_28);
            v2_1.startReplaceableGroup(-492369756);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_30 = v2_1.rememberedValue();
            if (v0_30 == v26.getEmpty()) {
                v2_1.updateRememberedValue(p64);
                v0_30 = p64;
            }
            v2_1.endReplaceableGroup();
            float v39_1 = ((kotlin.jvm.functions.Function0) v0_30);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_31 = androidx.compose.ui.Modifier.Companion;
            boolean v16_9 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_31, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
            v2_1.startReplaceableGroup(733328855);
            androidx.compose.ui.platform.ViewConfiguration v6_3 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.runtime.Composer v7_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_3.getTopStart(), 0, v2_1, 0);
            v2_1.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function2 v8_6 = ((androidx.compose.ui.unit.Density) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            boolean v1_9 = ((androidx.compose.ui.unit.LayoutDirection) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function1 v43 = v3_17;
            kotlin.jvm.functions.Function1 v3_21 = ((androidx.compose.ui.platform.ViewConfiguration) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v44 = androidx.compose.ui.node.ComposeUiNode.Companion;
            kotlin.jvm.functions.Function1 v45 = v4_9;
            kotlin.jvm.functions.Function0 v4_10 = v44.getConstructor();
            kotlin.jvm.functions.Function1 v46 = v5_10;
            androidx.compose.ui.unit.LayoutDirection v5_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_9);
            if (v2_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_1.startReusableNode();
            if (!v2_1.getInserting()) {
                v2_1.useNode();
            } else {
                v2_1.createNode(v4_10);
            }
            v2_1.disableReusing();
            kotlin.jvm.functions.Function0 v4_11 = androidx.compose.runtime.Updater.constructor-impl(v2_1);
            androidx.compose.ui.Alignment$Companion v47 = v6_3;
            androidx.compose.runtime.Updater.set-impl(v4_11, v7_3, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_11, v8_6, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_11, v1_9, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_11, v3_21, v44.getSetViewConfiguration());
            v2_1.enableReusing();
            v5_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_1)), v2_1, Integer.valueOf(0));
            v2_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v2_1, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_31, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v2_1, 25016, 104);
            boolean v1_15 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_31, 0, 1, 0), v2_1, 6);
            v2_1.startReplaceableGroup(-483455358);
            kotlin.jvm.functions.Function1 v3_27 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            kotlin.jvm.functions.Function0 v4_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_27.getTop(), v47.getStart(), v2_1, 0);
            v2_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.LayoutDirection v5_18 = ((androidx.compose.ui.unit.Density) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v7_8 = ((androidx.compose.ui.unit.LayoutDirection) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function2 v8_10 = ((androidx.compose.ui.platform.ViewConfiguration) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.platform.ViewConfiguration v6_8 = v44.getConstructor();
            boolean v1_16 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_15);
            if (v2_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_1.startReusableNode();
            if (!v2_1.getInserting()) {
                v2_1.useNode();
            } else {
                v2_1.createNode(v6_8);
            }
            v2_1.disableReusing();
            androidx.compose.ui.platform.ViewConfiguration v6_9 = androidx.compose.runtime.Updater.constructor-impl(v2_1);
            kotlin.jvm.functions.Function0 v17_12 = v0_31;
            androidx.compose.runtime.Updater.set-impl(v6_9, v4_14, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_9, v5_18, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_9, v7_8, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_9, v8_10, v44.getSetViewConfiguration());
            v2_1.enableReusing();
            v1_16.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_1)), v2_1, Integer.valueOf(0));
            v2_1.startReplaceableGroup(2058660585);
            androidx.compose.ui.platform.ViewConfiguration v6_10 = v17_12;
            androidx.compose.runtime.Composer v7_10 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_42 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.imePadding(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v17_12, 1065353216, 0, 2, 0)), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v2_1, 0, 1), 0, 0, 0, 14, 0), v7_10.U(), 0, 2, 0);
            boolean v1_19 = v3_27.spacedBy-0680j_4(v7_10.m());
            v2_1.startReplaceableGroup(-483455358);
            boolean v1_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v1_19, v47.getStart(), v2_1, 6);
            v2_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.LayoutDirection v5_25 = ((androidx.compose.ui.unit.Density) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            kotlin.jvm.functions.Function2 v8_15 = ((androidx.compose.ui.unit.LayoutDirection) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function0 v4_19 = ((androidx.compose.ui.platform.ViewConfiguration) v2_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            boolean v16_17 = v0_42;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_43 = v44.getConstructor();
            kotlin.jvm.functions.Function0 v17_14 = v3_27;
            kotlin.jvm.functions.Function1 v3_33 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_17);
            if (v2_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_1.startReusableNode();
            if (!v2_1.getInserting()) {
                v2_1.useNode();
            } else {
                v2_1.createNode(v0_43);
            }
            v2_1.disableReusing();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_44 = androidx.compose.runtime.Updater.constructor-impl(v2_1);
            boolean v16_20 = v7_10;
            androidx.compose.runtime.Updater.set-impl(v0_44, v1_20, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v0_44, v5_25, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v0_44, v8_15, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v0_44, v4_19, v44.getSetViewConfiguration());
            v2_1.enableReusing();
            v3_33.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_1)), v2_1, Integer.valueOf(0));
            v2_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_10, v16_20.Yf()), v2_1, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.FixedAvatarHeader(v2_1, 0);
            androidx.compose.runtime.Composer v7_13 = (v30 & 14);
            androidx.compose.ui.unit.LayoutDirection v5_26 = (v7_13 | 3504);
            v4_3 = v2_1;
            androidx.compose.foundation.layout.Arrangement v29 = v17_14;
            kotlin.jvm.functions.Function1 v48 = v35_0;
            kotlin.jvm.functions.Function2 v8_17 = v43;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.InfoCard(p50, v45, v46, v31, v4_3, v5_26);
            v4_3.startReplaceableGroup(-1937573591);
            if (p50.A()) {
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.DescCard(p50, v32_1, v37_1, v39_1, v4_3, v5_26);
            }
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v0_56;
            v4_3.endReplaceableGroup();
            v4_3.startReplaceableGroup(-1937573291);
            if (!p50.B()) {
                v0_56 = p50;
            } else {
                v0_56 = p50;
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.KnowledgeCard(p50, v33_1, v36_1, v38_1, v4_3, v5_26);
            }
            v4_3.endReplaceableGroup();
            v4_3.startReplaceableGroup(-1937572986);
            if (v0_56.D()) {
                boolean v1_31 = v0_56.v().g();
                v4_3.startReplaceableGroup(1157296644);
                boolean v1_32 = v4_3.changed(v1_31);
                Object v2_6 = v4_3.rememberedValue();
                if ((v1_32) || (v2_6 == v26.getEmpty())) {
                    v2_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditContent$1$1$1$1$1(v8_17, v0_56);
                    v4_3.updateRememberedValue(v2_6);
                }
                v4_3.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.ModelCard(v0_56, ((kotlin.jvm.functions.Function0) v2_6), v4_3, v7_13);
            }
            Object v2_11;
            v4_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_10, v16_20.a0()), v4_3, 6);
            v4_3.endReplaceableGroup();
            v4_3.endNode();
            v4_3.endReplaceableGroup();
            v4_3.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v19_8 = (v0_56.y() ^ 1);
            boolean v1_39 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v6_10, v16_20.Z(), 0, 2, 0)), 0, 0, 0, v16_20.T5(), 7, 0);
            if (v0_56.s()) {
                v2_11 = v6_10;
            } else {
                v2_11 = androidx.compose.ui.draw.AlphaKt.alpha(v6_10, 1051931443);
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingGradientButtonKt.HostingGradientButton("保存设置", v28_1, v1_39.then(v2_11), v19_8, v4_3, 6, 0);
            v4_3.endReplaceableGroup();
            v4_3.endNode();
            v4_3.endReplaceableGroup();
            v4_3.endReplaceableGroup();
            boolean v1_40 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(v6_10, v4_3, 6);
            v4_3.startReplaceableGroup(-483455358);
            Object v2_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v29.getTop(), v47.getStart(), v4_3, 0);
            v4_3.startReplaceableGroup(-1323940314);
            kotlin.jvm.functions.Function1 v3_47 = ((androidx.compose.ui.unit.Density) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v5_32 = ((androidx.compose.ui.unit.LayoutDirection) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v6_13 = ((androidx.compose.ui.platform.ViewConfiguration) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v7_15 = v44.getConstructor();
            boolean v1_41 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_40);
            if (v4_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_3.startReusableNode();
            if (!v4_3.getInserting()) {
                v4_3.useNode();
            } else {
                v4_3.createNode(v7_15);
            }
            kotlin.jvm.functions.Function1 v3_53;
            v4_3.disableReusing();
            androidx.compose.runtime.Composer v7_16 = androidx.compose.runtime.Updater.constructor-impl(v4_3);
            androidx.compose.runtime.Updater.set-impl(v7_16, v2_14, v44.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_16, v3_47, v44.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_16, v5_32, v44.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_16, v6_13, v44.getSetViewConfiguration());
            v4_3.enableReusing();
            v1_41.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_3)), v4_3, Integer.valueOf(0));
            v4_3.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("", v27_1, 2131231884, 0, 0, 0, v4_3, 54, 56);
            v4_3.endReplaceableGroup();
            v4_3.endNode();
            v4_3.endReplaceableGroup();
            v4_3.endReplaceableGroup();
            boolean v16_23 = v0_56.C();
            v4_3.startReplaceableGroup(-492369756);
            Object v2_20 = v4_3.rememberedValue();
            if (v2_20 != v26.getEmpty()) {
                v3_53 = v48;
            } else {
                v3_53 = v48;
                v2_20 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditContent$1$3$1(v3_53);
                v4_3.updateRememberedValue(v2_20);
            }
            v4_3.endReplaceableGroup();
            kotlin.jvm.functions.Function0 v18_6 = ((kotlin.jvm.functions.Function0) v2_20);
            v4_3.startReplaceableGroup(-492369756);
            boolean v1_44 = v4_3.rememberedValue();
            if (v1_44 == v26.getEmpty()) {
                v1_44 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditContent$1$4$1(v3_53);
                v4_3.updateRememberedValue(v1_44);
            }
            v4_3.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingKnowledgeSheetKt.HostingKnowledgeSheet(v16_23, v34_1, v18_6, ((kotlin.jvm.functions.Function0) v1_44), v4_3, 3504);
            v4_3.endReplaceableGroup();
            v4_3.endNode();
            v4_3.endReplaceableGroup();
            v4_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_47 = v4_3.endRestartGroup();
        if (v1_47) {
            v1_47.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditContent$2(p50, p51, p52, p53, p54, p55, p56, p57, p58, p59, p60, p61, p62, p63, p64, p66, p67));
            return;
        } else {
            return;
        }
    }

    private static final void HostingEmployeeEditCreatePreview(androidx.compose.runtime.Composer p13, int p14)
    {
        androidx.compose.runtime.Composer v11 = p13.startRestartGroup(-1980197244);
        if ((p14 == 0) && (v11.getSkipping())) {
            v11.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1980197244, p14, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditCreatePreview (HostingEmployeeEditScreen.kt:838)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditScreen(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$7.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$8.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$9.a, v11, 920350136);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v13_3 = v11.endRestartGroup();
        if (v13_3 != null) {
            v13_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditCreatePreview$10(p14));
            return;
        } else {
            return;
        }
    }

    private static final void HostingEmployeeEditDetailPreview(androidx.compose.runtime.Composer p20, int p21)
    {
        androidx.compose.runtime.Composer v17 = p20.startRestartGroup(1543328217);
        if ((p21 == 0) && (v17.getSkipping())) {
            v17.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1543328217, p21, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditDetailPreview (HostingEmployeeEditScreen.kt:856)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditContent(com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.previewDetailState(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$7.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$8.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$9.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$10.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$11.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$12.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$13.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$14.a, v17, 920350128, 28086);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v17.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditDetailPreview$15(p21));
            return;
        } else {
            return;
        }
    }

    private static final void HostingEmployeeEditLockedPreview(androidx.compose.runtime.Composer p35, int p36)
    {
        androidx.compose.runtime.Composer v17 = p35.startRestartGroup(1893073042);
        if ((p36 == 0) && (v17.getSkipping())) {
            v17.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1893073042, p36, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditLockedPreview (HostingEmployeeEditScreen.kt:878)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditContent(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState.p(com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.previewDetailState(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 14207, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$7.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$8.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$9.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$10.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$11.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$12.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$13.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$14.a, v17, 920350128, 28086);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_2 = v17.endRestartGroup();
        if (v1_2 != null) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditLockedPreview$15(p36));
            return;
        } else {
            return;
        }
    }

    public static final void HostingEmployeeEditScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeEditViewModel p34, kotlin.jvm.functions.Function0 p35, kotlin.jvm.functions.Function0 p36, kotlin.jvm.functions.Function0 p37, kotlin.jvm.functions.Function1 p38, kotlin.jvm.functions.Function1 p39, kotlin.jvm.functions.Function1 p40, kotlin.jvm.functions.Function0 p41, kotlin.jvm.functions.Function1 p42, kotlin.jvm.functions.Function0 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p34, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onPickLocalFile");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "onOpenCloud");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "onOpenModelChoose");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "onOpenFullScreen");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "onOpenFileDetails");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onPolish");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onShowToast");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "onSaved");
        androidx.compose.runtime.Composer v20_4 = p44.startRestartGroup(-907299906);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-907299906, p45, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreen (HostingEmployeeEditScreen.kt:78)");
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$9 v0_18 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p34.r(), 0, 0, 0, v20_4, 8, 7);
        kotlin.jvm.functions.Function0 v2_12 = v20_4;
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v5_15 = v2_12.rememberedValue();
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v16_2 = androidx.compose.runtime.Composer.Companion;
        if (v5_15 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p35);
            v5_15 = p35;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v17_2 = ((kotlin.jvm.functions.Function0) v5_15);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v5_16 = v2_12.rememberedValue();
        if (v5_16 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p36);
            v5_16 = p36;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v5_17 = ((kotlin.jvm.functions.Function0) v5_16);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v6_4 = v2_12.rememberedValue();
        if (v6_4 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p37);
            v6_4 = p37;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v6_5 = ((kotlin.jvm.functions.Function0) v6_4);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v3_25 = v2_12.rememberedValue();
        if (v3_25 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p38);
            v3_25 = p38;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v27_1 = ((kotlin.jvm.functions.Function1) v3_25);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_0 = v2_12.rememberedValue();
        if (v4_0 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p39);
            v4_0 = p39;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v28_1 = ((kotlin.jvm.functions.Function1) v4_0);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_1 = v2_12.rememberedValue();
        if (v4_1 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p40);
            v4_1 = p40;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v29_1 = ((kotlin.jvm.functions.Function1) v4_1);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_2 = v2_12.rememberedValue();
        if (v4_2 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p41);
            v4_2 = p41;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v30_1 = ((kotlin.jvm.functions.Function0) v4_2);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_3 = v2_12.rememberedValue();
        if (v4_3 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p42);
            v4_3 = p42;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v4_4 = ((kotlin.jvm.functions.Function1) v4_3);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v3_8 = v2_12.rememberedValue();
        kotlin.jvm.functions.Function0 v18_0 = v5_17;
        if (v3_8 == v16_2.getEmpty()) {
            v2_12.updateRememberedValue(p43);
            v3_8 = p43;
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v3_9 = ((kotlin.jvm.functions.Function0) v3_8);
        kotlin.jvm.functions.Function1 v5_3 = Boolean.valueOf(com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditScreen$lambda$0(v0_18).s());
        kotlin.jvm.functions.Function1 v19_0 = v3_9;
        v2_12.startReplaceableGroup(1157296644);
        kotlin.jvm.functions.Function0 v3_11 = v2_12.changed(v5_3);
        kotlin.jvm.functions.Function1 v5_4 = v2_12.rememberedValue();
        if ((v3_11 != null) || (v5_4 == v16_2.getEmpty())) {
            v5_4 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$onSave$1$1(p34, v4_4, v0_18);
            v2_12.updateRememberedValue(v5_4);
        }
        v2_12.endReplaceableGroup();
        androidx.compose.runtime.Composer v20_1 = ((kotlin.jvm.functions.Function0) v5_4);
        v2_12.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v5_6 = v2_12.rememberedValue();
        if (v5_6 == v16_2.getEmpty()) {
            v5_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$onDismissSheet$1$1(p34);
            v2_12.updateRememberedValue(v5_6);
        }
        v2_12.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v24_1 = ((kotlin.jvm.functions.Function0) v5_6);
        kotlin.jvm.functions.Function1 v21_0 = v0_18;
        kotlin.jvm.functions.Function1 v7_1 = v2_12;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$1(p34, v4_4, v19_0, v18_0, v6_5, 0), v7_1, 70);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$9 v0_8 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditScreen$lambda$0(v21_0);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_2 = v7_1.rememberedValue();
        if (v2_2 == v16_2.getEmpty()) {
            v2_2 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$2$1(p34);
            v7_1.updateRememberedValue(v2_2);
        }
        v7_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v19_2 = ((kotlin.jvm.functions.Function1) v2_2);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_4 = v7_1.rememberedValue();
        if (v2_4 == v16_2.getEmpty()) {
            v2_4 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$3$1(p34);
            v7_1.updateRememberedValue(v2_4);
        }
        v7_1.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_6 = ((kotlin.jvm.functions.Function1) v2_4);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_8 = v7_1.rememberedValue();
        if (v4_8 == v16_2.getEmpty()) {
            v4_8 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$4$1(p34);
            v7_1.updateRememberedValue(v4_8);
        }
        v7_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v21_2 = ((kotlin.jvm.functions.Function1) v4_8);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_10 = v7_1.rememberedValue();
        if (v4_10 == v16_2.getEmpty()) {
            v4_10 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$5$1(p34);
            v7_1.updateRememberedValue(v4_10);
        }
        v7_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v22_1 = ((kotlin.jvm.functions.Function1) v4_10);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_12 = v7_1.rememberedValue();
        if (v4_12 == v16_2.getEmpty()) {
            v4_12 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$6$1(p34);
            v7_1.updateRememberedValue(v4_12);
        }
        v7_1.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v23_1 = ((kotlin.jvm.functions.Function0) v4_12);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_14 = v7_1.rememberedValue();
        if (v4_14 == v16_2.getEmpty()) {
            v4_14 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$7$1(p34);
            v7_1.updateRememberedValue(v4_14);
        }
        v7_1.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v25_1 = ((kotlin.jvm.functions.Function1) v4_14);
        v7_1.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v3_18 = v7_1.rememberedValue();
        if (v3_18 == v16_2.getEmpty()) {
            v3_18 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$8$1(p34);
            v7_1.updateRememberedValue(v3_18);
        }
        v7_1.endReplaceableGroup();
        androidx.compose.runtime.Composer v31 = v7_1;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditContent(v0_8, v17_2, v20_1, v19_2, v2_6, v21_2, v22_1, v23_1, v24_1, v25_1, ((kotlin.jvm.functions.Function1) v3_18), v27_1, v28_1, v29_1, v30_1, v31, 920349744, 28086);
        androidx.compose.runtime.Composer v20_3 = v31;
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$9 v0_15 = v20_3.endRestartGroup();
        if (v0_15 != null) {
            v0_15.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$HostingEmployeeEditScreen$9(p34, p35, p36, p37, p38, p39, p40, p41, p42, p43, p45));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState HostingEmployeeEditScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState) p0.getValue());
    }

    private static final void InfoCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p7, kotlin.jvm.functions.Function1 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, androidx.compose.runtime.Composer p11, int p12)
    {
        boolean v11_2;
        kotlin.jvm.functions.Function1 v4_1 = p11.startRestartGroup(1170895826);
        if ((p12 & 14) != 0) {
            v11_2 = p12;
        } else {
            boolean v11_1;
            if (!v4_1.changed(p7)) {
                v11_1 = 2;
            } else {
                v11_1 = 4;
            }
            v11_2 = (v11_1 | p12);
        }
        if ((p12 & 112) == 0) {
            int v1_3;
            if (!v4_1.changedInstance(p8)) {
                v1_3 = 16;
            } else {
                v1_3 = 32;
            }
            v11_2 |= v1_3;
        }
        if ((p12 & 896) == 0) {
            int v1_6;
            if (!v4_1.changedInstance(p9)) {
                v1_6 = 128;
            } else {
                v1_6 = 256;
            }
            v11_2 |= v1_6;
        }
        if ((p12 & 7168) == 0) {
            int v1_9;
            if (!v4_1.changedInstance(p10)) {
                v1_9 = 1024;
            } else {
                v1_9 = 2048;
            }
            v11_2 |= v1_9;
        }
        if (((v11_2 & 5851) == 1170) && (v4_1.getSkipping())) {
            v4_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1170895826, p12, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.InfoCard (HostingEmployeeEditScreen.kt:308)");
            }
            v4_1.startReplaceableGroup(-492369756);
            int v0_2 = v4_1.rememberedValue();
            int v1_12 = androidx.compose.runtime.Composer.Companion;
            if (v0_2 == v1_12.getEmpty()) {
                v4_1.updateRememberedValue(p8);
                v0_2 = p8;
            }
            v4_1.endReplaceableGroup();
            int v0_3 = ((kotlin.jvm.functions.Function1) v0_2);
            v4_1.startReplaceableGroup(-492369756);
            if (v4_1.rememberedValue() == v1_12.getEmpty()) {
                v4_1.updateRememberedValue(p9);
            }
            v4_1.endReplaceableGroup();
            v4_1.startReplaceableGroup(-492369756);
            if (v4_1.rememberedValue() == v1_12.getEmpty()) {
                v4_1.updateRememberedValue(p10);
            }
            v4_1.endReplaceableGroup();
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4_1, -857471144, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$InfoCard$1(p7, v0_3)), v4_1, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v11_14 = v4_1.endRestartGroup();
        if (v11_14) {
            v11_14.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$InfoCard$2(p7, p8, p9, p10, p12));
            return;
        } else {
            return;
        }
    }

    private static final void KnowledgeCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p16, kotlin.jvm.functions.Function0 p17, kotlin.jvm.functions.Function1 p18, kotlin.jvm.functions.Function1 p19, androidx.compose.runtime.Composer p20, int p21)
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v1_2;
        androidx.compose.runtime.Composer v9 = p20.startRestartGroup(1318756509);
        if ((p21 & 14) != 0) {
            v1_2 = p21;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState v1_1;
            if (!v9.changed(p16)) {
                v1_1 = 2;
            } else {
                v1_1 = 4;
            }
            v1_2 = (v1_1 | p21);
        }
        if ((p21 & 112) == 0) {
            kotlin.jvm.functions.Function0 v2_2;
            if (!v9.changedInstance(p17)) {
                v2_2 = 16;
            } else {
                v2_2 = 32;
            }
            v1_2 |= v2_2;
        }
        if ((p21 & 896) == 0) {
            kotlin.jvm.functions.Function0 v2_5;
            if (!v9.changedInstance(p18)) {
                v2_5 = 128;
            } else {
                v2_5 = 256;
            }
            v1_2 |= v2_5;
        }
        if ((p21 & 7168) == 0) {
            kotlin.jvm.functions.Function0 v2_8;
            if (!v9.changedInstance(p19)) {
                v2_8 = 1024;
            } else {
                v2_8 = 2048;
            }
            v1_2 |= v2_8;
        }
        int v13 = v1_2;
        if (((v13 & 5851) == 1170) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1318756509, v13, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.KnowledgeCard (HostingEmployeeEditScreen.kt:580)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9, 204361943, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$KnowledgeCard$1(p16, p17, v13, p18, p19)), v9, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v6_1 = v9.endRestartGroup();
        if (v6_1 != null) {
            v6_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$KnowledgeCard$2(p16, p17, p18, p19, p21));
            return;
        } else {
            return;
        }
    }

    private static final void KnowledgeFileRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p95, boolean p96, kotlin.jvm.functions.Function0 p97, kotlin.jvm.functions.Function0 p98, androidx.compose.runtime.Composer p99, int p100)
    {
        androidx.compose.ui.graphics.painter.Painter v6_0;
        float v1_0;
        androidx.compose.runtime.Composer v13_4 = p99.startRestartGroup(791263411);
        if ((p100 & 14) != 0) {
            v1_0 = p95;
            v6_0 = p100;
        } else {
            androidx.compose.ui.graphics.painter.Painter v6_2;
            v1_0 = p95;
            if (!v13_4.changed(p95)) {
                v6_2 = 2;
            } else {
                v6_2 = 4;
            }
            v6_0 = (v6_2 | p100);
        }
        if ((p100 & 112) == 0) {
            String v7_11;
            if (!v13_4.changed(p96)) {
                v7_11 = 16;
            } else {
                v7_11 = 32;
            }
            v6_0 |= v7_11;
        }
        if ((p100 & 896) == 0) {
            String v7_15;
            if (!v13_4.changedInstance(p97)) {
                v7_15 = 128;
            } else {
                v7_15 = 256;
            }
            v6_0 |= v7_15;
        }
        if ((p100 & 7168) == 0) {
            String v7_22;
            if (!v13_4.changedInstance(p98)) {
                v7_22 = 1024;
            } else {
                v7_22 = 2048;
            }
            v6_0 |= v7_22;
        }
        if (((v6_0 & 5851) == 1170) && (v13_4.getSkipping())) {
            v13_4.skipToGroupEnd();
            androidx.compose.runtime.Composer v27_3 = v13_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(791263411, v6_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.KnowledgeFileRow (HostingEmployeeEditScreen.kt:630)");
            }
            int v10_18;
            boolean v0_8 = androidx.compose.ui.Alignment.Companion;
            String v7_33 = v0_8.getCenterVertically();
            androidx.compose.ui.Modifier v8_17 = androidx.compose.ui.Modifier.Companion;
            int v9_20 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_17, 0, 1, 0);
            v13_4.startReplaceableGroup(543642889);
            if (v1_0.n().length() <= 0) {
                v10_18 = v8_17;
            } else {
                v10_18 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v8_17, p98, v13_4, (((v6_0 >> 6) & 112) | 6));
            }
            v13_4.endReplaceableGroup();
            int v9_21 = v9_20.then(v10_18);
            v13_4.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier$Companion v20_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            String v7_34 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v20_1.getStart(), v7_33, v13_4, 48);
            v13_4.startReplaceableGroup(-1323940314);
            int v12_15 = ((androidx.compose.ui.unit.Density) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_1 = ((androidx.compose.ui.unit.LayoutDirection) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_2 = ((androidx.compose.ui.platform.ViewConfiguration) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v31 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_0 = v31.getConstructor();
            int v9_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v9_21);
            if (v13_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_4.startReusableNode();
            if (!v13_4.getInserting()) {
                v13_4.useNode();
            } else {
                v13_4.createNode(v10_0);
            }
            v13_4.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v13_4);
            androidx.compose.runtime.Updater.set-impl(v10_1, v7_34, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v12_15, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v14_1, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v15_2, v31.getSetViewConfiguration());
            v13_4.enableReusing();
            v9_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_4)), v13_4, Integer.valueOf(0));
            v13_4.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v32 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$KnowledgeFileRow$2 v99_1 = v0_8;
            androidx.compose.runtime.ScopeUpdateScope v33 = v6_0;
            boolean v0_0 = v8_17;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditModelsKt.knowledgeFileIcon(v1_0.o()), v13_4, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_17, v32.H()), 0, 0, 0, 0, v13_4, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v0_0, v32.Se()), v13_4, 6);
            int v15_4 = v0_0;
            boolean v0_1 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v15_4, 1065353216, 0, 2, 0);
            v13_4.startReplaceableGroup(-483455358);
            androidx.compose.ui.graphics.painter.Painter v6_8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v20_1.getTop(), v99_1.getStart(), v13_4, 0);
            v13_4.startReplaceableGroup(-1323940314);
            int v9_7 = ((androidx.compose.ui.unit.Density) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_6 = ((androidx.compose.ui.unit.LayoutDirection) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_7 = ((androidx.compose.ui.platform.ViewConfiguration) v13_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_2 = v31.getConstructor();
            boolean v0_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_1);
            if (v13_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_4.startReusableNode();
            if (!v13_4.getInserting()) {
                v13_4.useNode();
            } else {
                v13_4.createNode(v12_2);
            }
            v13_4.disableReusing();
            int v12_3 = androidx.compose.runtime.Updater.constructor-impl(v13_4);
            androidx.compose.runtime.Updater.set-impl(v12_3, v6_8, v31.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_3, v9_7, v31.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_3, v10_6, v31.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_3, v11_7, v31.getSetViewConfiguration());
            v13_4.enableReusing();
            v0_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_4)), v13_4, Integer.valueOf(0));
            v13_4.startReplaceableGroup(2058660585);
            androidx.compose.ui.graphics.painter.Painter v6_14 = p95.o();
            com.yunke.helper.compose.theme.AppColors v34 = com.yunke.helper.compose.theme.AppColors.a;
            long v16_3 = v34.O3();
            int v10_7 = v32.I();
            int v21_1 = androidx.compose.ui.text.style.TextOverflow.Companion.getEllipsis-gIe3tQ8();
            androidx.compose.ui.text.TextStyle v26_0 = new androidx.compose.ui.text.TextStyle;
            v26_0(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
            androidx.compose.runtime.Composer v27_0 = v13_4;
            boolean v0_5 = v15_4;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_14, 0, v16_3, v10_7, 0, 0, 0, 0, 0, 0, 0, v21_1, 0, 1, 0, 0, v26_0, v27_0, 3456, 3120, 55282);
            androidx.compose.runtime.Composer v13_1 = v27_0;
            if (!p95.q()) {
                if (!p95.r()) {
                    v13_1.startReplaceableGroup(120737248);
                    v13_1.endReplaceableGroup();
                } else {
                    v13_1.startReplaceableGroup(120736894);
                    androidx.compose.ui.graphics.painter.Painter v6_19 = p95.m();
                    if (kotlin.text.StringsKt.isBlank(v6_19)) {
                        v6_19 = "文件上传失败，请重试";
                    }
                    androidx.compose.ui.Modifier v8_3 = v34.e();
                    int v10_8 = v32.e0();
                    androidx.compose.ui.text.TextStyle v26_1 = new androidx.compose.ui.text.TextStyle;
                    v26_1(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
                    androidx.compose.runtime.Composer v27_1 = v13_1;
                    androidx.compose.material3.TextKt.Text--4IGK_g(v6_19, 0, v8_3, v10_8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_1, v27_1, 3456, 0, 65522);
                    v13_1 = v27_1;
                    v13_1.endReplaceableGroup();
                }
            } else {
                v13_1.startReplaceableGroup(120736536);
                androidx.compose.ui.Modifier v8_4 = v34.i();
                int v10_9 = v32.e0();
                androidx.compose.ui.text.TextStyle v26_2 = new androidx.compose.ui.text.TextStyle;
                v26_2(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
                androidx.compose.runtime.Composer v27_2 = v13_1;
                androidx.compose.material3.TextKt.Text--4IGK_g("正在上传解析，请耐心等待…", 0, v8_4, v10_9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26_2, v27_2, 3462, 0, 65522);
                v13_1 = v27_2;
                v13_1.endReplaceableGroup();
            }
            v13_1.endReplaceableGroup();
            v13_1.endNode();
            v13_1.endReplaceableGroup();
            v13_1.endReplaceableGroup();
            v13_1.startReplaceableGroup(543644465);
            if (!p96) {
                v27_3 = v13_1;
            } else {
                androidx.compose.ui.graphics.painter.Painter v6_25 = v99_1.getCenter();
                String v7_28 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_5, v32.K()), p97, v13_1, (((v33 >> 3) & 112) | 6));
                v13_1.startReplaceableGroup(733328855);
                androidx.compose.ui.graphics.painter.Painter v6_26 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v6_25, 0, v13_1, 6);
                v13_1.startReplaceableGroup(-1323940314);
                androidx.compose.ui.Modifier v8_13 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v9_17 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v10_12 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v11_8 = v31.getConstructor();
                String v7_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v7_28);
                if (v13_1.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v13_1.startReusableNode();
                if (!v13_1.getInserting()) {
                    v13_1.useNode();
                } else {
                    v13_1.createNode(v11_8);
                }
                v13_1.disableReusing();
                int v11_9 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
                androidx.compose.runtime.Updater.set-impl(v11_9, v6_26, v31.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_9, v8_13, v31.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_9, v9_17, v31.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_9, v10_12, v31.getSetViewConfiguration());
                v13_1.enableReusing();
                v7_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(0));
                v13_1.startReplaceableGroup(2058660585);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231316, v13_1, 0), "删除", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_5, v32.J()), 0, 0, 0, 0, v13_1, 440, 120);
                v27_3 = v13_1;
                v27_3.endReplaceableGroup();
                v27_3.endNode();
                v27_3.endReplaceableGroup();
                v27_3.endReplaceableGroup();
            }
            v27_3.endReplaceableGroup();
            v27_3.endReplaceableGroup();
            v27_3.endNode();
            v27_3.endReplaceableGroup();
            v27_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.ui.graphics.painter.Painter v6_34 = v27_3.endRestartGroup();
        if (v6_34 != null) {
            v6_34.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$KnowledgeFileRow$2(p95, p96, p97, p98, p100));
            return;
        } else {
            return;
        }
    }

    private static final void ModelCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p7, kotlin.jvm.functions.Function0 p8, androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2;
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(859453688);
        if ((p10 & 14) != 0) {
            v9_2 = p10;
        } else {
            androidx.compose.runtime.ScopeUpdateScope v9_1;
            if (!v4.changed(p7)) {
                v9_1 = 2;
            } else {
                v9_1 = 4;
            }
            v9_2 = (v9_1 | p10);
        }
        if ((p10 & 112) == 0) {
            int v1_2;
            if (!v4.changedInstance(p8)) {
                v1_2 = 16;
            } else {
                v1_2 = 32;
            }
            v9_2 |= v1_2;
        }
        if (((v9_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(859453688, v9_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.ModelCard (HostingEmployeeEditScreen.kt:744)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingCardKt.HostingCard(0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v4, 2134275890, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$ModelCard$1(p7, p8, v9_2)), v4, 384, 3);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_6 = v4.endRestartGroup();
        if (v9_6 != null) {
            v9_6.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$ModelCard$2(p7, p8, p10));
            return;
        } else {
            return;
        }
    }

    private static final void UploadDashedButton(boolean p42, kotlin.jvm.functions.Function0 p43, androidx.compose.runtime.Composer p44, int p45)
    {
        String v4_0;
        int v11_1 = p44.startRestartGroup(337476386);
        if ((p45 & 14) != 0) {
            v4_0 = p45;
        } else {
            String v4_3;
            if (!v11_1.changed(p42)) {
                v4_3 = 2;
            } else {
                v4_3 = 4;
            }
            v4_0 = (v4_3 | p45);
        }
        if ((p45 & 112) == 0) {
            long v6_5;
            if (!v11_1.changedInstance(p43)) {
                v6_5 = 16;
            } else {
                v6_5 = 32;
            }
            v4_0 |= v6_5;
        }
        if (((v4_0 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
            androidx.compose.runtime.Composer v25_1 = v11_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(337476386, v4_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.UploadDashedButton (HostingEmployeeEditScreen.kt:697)");
            }
            boolean v3_13 = androidx.compose.foundation.layout.Arrangement.INSTANCE.getCenter();
            long v6_11 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            androidx.compose.ui.Modifier$Companion v14 = androidx.compose.ui.Modifier.Companion;
            int v15_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v4_12 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.ui.draw.DrawModifierKt.drawBehind(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 4612811918334230528)), 0, 2, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$UploadDashedButton$1.a), p43, v11_1, (v4_0 & 112)), 0, v15_2.f0(), 1, 0);
            v11_1.startReplaceableGroup(693286680);
            boolean v3_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v3_13, v6_11, v11_1, 54);
            v11_1.startReplaceableGroup(-1323940314);
            int v5_15 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_14 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_6 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v8_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_3 = v8_3.getConstructor();
            String v4_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_12);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v9_3);
            }
            String v4_6;
            v11_1.disableReusing();
            int v9_0 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v9_0, v3_14, v8_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_0, v5_15, v8_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_0, v6_14, v8_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_0, v7_6, v8_3.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231317, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14, v15_2.m6()), 0, 0, 0, 0, v11_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14, v15_2.n6()), v11_1, 6);
            if (!p42) {
                v4_6 = "上传单个 pdf/doc文件，不超过20MB";
            } else {
                v4_6 = "继续上传单个 pdf/doc文件，不超过20MB";
            }
            v25_1 = v11_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_6, 0, com.yunke.helper.compose.theme.AppColors.a.j(), v15_2.g0(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(long v13_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25_1, 3456, 0, 65522);
            v25_1.endReplaceableGroup();
            v25_1.endNode();
            v25_1.endReplaceableGroup();
            v25_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_10 = v25_1.endRestartGroup();
        if (v3_10) {
            v3_10.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt$UploadDashedButton$3(p42, p43, p45));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$DescCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.DescCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$EditDivider(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.EditDivider(p0, p1);
        return;
    }

    public static final synthetic void access$EditFieldRow-CBfj69M(String p0, boolean p1, boolean p2, String p3, String p4, boolean p5, kotlin.jvm.functions.Function1 p6, int p7, androidx.compose.runtime.Composer p8, int p9, int p10)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.EditFieldRow-CBfj69M(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static final synthetic void access$FixedAvatarHeader(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.FixedAvatarHeader(p0, p1);
        return;
    }

    public static final synthetic void access$HostingEmployeeEditContent(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function1 p3, kotlin.jvm.functions.Function1 p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6, kotlin.jvm.functions.Function0 p7, kotlin.jvm.functions.Function0 p8, kotlin.jvm.functions.Function1 p9, kotlin.jvm.functions.Function1 p10, kotlin.jvm.functions.Function1 p11, kotlin.jvm.functions.Function1 p12, kotlin.jvm.functions.Function1 p13, kotlin.jvm.functions.Function0 p14, androidx.compose.runtime.Composer p15, int p16, int p17)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditContent(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16, p17);
        return;
    }

    public static final synthetic void access$HostingEmployeeEditCreatePreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditCreatePreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingEmployeeEditDetailPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditDetailPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingEmployeeEditLockedPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditLockedPreview(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState access$HostingEmployeeEditScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.HostingEmployeeEditScreen$lambda$0(p0);
    }

    public static final synthetic void access$InfoCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.InfoCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$KnowledgeCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function1 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.KnowledgeCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$KnowledgeFileRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel p0, boolean p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.runtime.Composer p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.KnowledgeFileRow(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$ModelCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.ModelCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$UploadDashedButton(boolean p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeEditScreenKt.UploadDashedButton(p0, p1, p2, p3);
        return;
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState previewDetailState()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeEditUiState(0, "智能小娜", "销售经理", "15211029983", "#人设身份\n你是酒店客服，一个充满热情和乐观精神的客服经理，在连锁酒店四季春的北京朝阳区百子湾路门店任职", kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel[] {new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel("云客工作平板电脑.PPT", "1001", 0, 0, 0, 0, 0, 0, 252, 0), new com.yunke.helper.ui.newMain.aiHosting.model.HostingKnowledgeFileUiModel("云客工作平板电脑.pdf", 0, 0, 0, 0, 1, 0, 0, 222, 0)})), new com.yunke.helper.ui.newMain.aiHosting.model.HostingModelUiModel("1", "豆包pro_32k", 0, 4, 0), 0, 0, 0, 0, 0, 0, 0, 16257, 0);
    }
}
