package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingEmployeeChooseScreenKt {
    private static final androidx.compose.ui.graphics.Brush HostingEmployeeCardSelectedBrush;
    private static final androidx.compose.foundation.shape.RoundedCornerShape HostingEmployeeCardShape;

    static HostingEmployeeChooseScreenKt()
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.o());
        kotlin.Pair[] v2_0 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeCardSelectedBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(androidx.compose.ui.graphics.Brush.Companion, new kotlin.Pair[] {kotlin.TuplesKt.to(Float.valueOf(0), androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.copy-wmQWz5c$default(v2_0.l(), 1008981770, 0, 0, 0, 14, 0))), kotlin.TuplesKt.to(Float.valueOf(1050253722), androidx.compose.ui.graphics.Color.box-impl(v2_0.k())), kotlin.TuplesKt.to(Float.valueOf(1065353216), androidx.compose.ui.graphics.Color.box-impl(androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU()))}), 0, 0, 0, 14, 0);
        return;
    }

    private static final void CreateAction(kotlin.jvm.functions.Function0 p11, androidx.compose.ui.Modifier p12, androidx.compose.runtime.Composer p13, int p14, int p15)
    {
        boolean v13_4;
        androidx.compose.runtime.Composer v8 = p13.startRestartGroup(-356078262);
        if ((p15 & 1) == 0) {
            if ((p14 & 14) != 0) {
                v13_4 = p14;
            } else {
                boolean v13_1;
                if (!v8.changedInstance(p11)) {
                    v13_1 = 2;
                } else {
                    v13_1 = 4;
                }
                v13_4 = (v13_1 | p14);
            }
        } else {
            v13_4 = (p14 | 6);
        }
        androidx.compose.ui.graphics.painter.Painter v1_2 = (p15 & 2);
        if (v1_2 == null) {
            if ((p14 & 112) == 0) {
                String v2_3;
                if (!v8.changed(p12)) {
                    v2_3 = 16;
                } else {
                    v2_3 = 32;
                }
                v13_4 |= v2_3;
            }
        } else {
            v13_4 |= 48;
        }
        if (((v13_4 & 91) == 18) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (v1_2 != null) {
                p12 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-356078262, p14, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.CreateAction (HostingEmployeeChooseScreen.kt:162)");
            }
            v8.startReplaceableGroup(-492369756);
            boolean v13_14 = v8.rememberedValue();
            if (v13_14 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v8.updateRememberedValue(p11);
                v13_14 = p11;
            }
            v8.endReplaceableGroup();
            boolean v13_16 = ((kotlin.jvm.functions.Function0) v13_14);
            androidx.compose.ui.Modifier$Companion v0_12 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.graphics.painter.Painter v1_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v13_17 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(p12, v1_4.pf()), v13_16, v8, 48);
            v8.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier$Companion v0_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_12, 0, v8, 6);
            v8.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v3_7 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v4_3 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v5_3 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v7_2 = v6_1.getConstructor();
            boolean v13_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_17);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v7_2);
            }
            v8.disableReusing();
            int v7_0 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v7_0, v0_13, v6_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_0, v3_7, v6_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_0, v4_3, v6_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_0, v5_3, v6_1.getSetViewConfiguration());
            v8.enableReusing();
            v13_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231267, v8, 0), "创建数智员工", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.ui.Modifier.Companion, v1_4.u0()), 0, 0, 0, 0, v8, 440, 120);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v13_7 = v8.endRestartGroup();
        if (v13_7) {
            v13_7.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$CreateAction$2(p11, p12, p14, p15));
            return;
        } else {
            return;
        }
    }

    private static final void EmployeeCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p69, kotlin.jvm.functions.Function0 p70, kotlin.jvm.functions.Function0 p71, androidx.compose.ui.Modifier p72, androidx.compose.runtime.Composer p73, int p74, int p75)
    {
        String v1_0;
        boolean v6_1;
        androidx.compose.runtime.Composer v13_3 = p73.startRestartGroup(244248089);
        if ((p75 & 1) == 0) {
            if ((p74 & 14) != 0) {
                v1_0 = p69;
                v6_1 = p74;
            } else {
                boolean v6_8;
                v1_0 = p69;
                if (!v13_3.changed(p69)) {
                    v6_8 = 2;
                } else {
                    v6_8 = 4;
                }
                v6_1 = (v6_8 | p74);
            }
        } else {
            v6_1 = (p74 | 6);
            v1_0 = p69;
        }
        if ((p75 & 2) == 0) {
            if ((p74 & 112) == 0) {
                androidx.compose.ui.Modifier v7_6;
                if (!v13_3.changedInstance(p70)) {
                    v7_6 = 16;
                } else {
                    v7_6 = 32;
                }
                v6_1 |= v7_6;
            }
        } else {
            v6_1 |= 48;
        }
        if ((p75 & 4) == 0) {
            if ((p74 & 896) == 0) {
                androidx.compose.ui.Modifier v7_14;
                if (!v13_3.changedInstance(p71)) {
                    v7_14 = 128;
                } else {
                    v7_14 = 256;
                }
                v6_1 |= v7_14;
            }
        } else {
            v6_1 |= 384;
        }
        long v8_25;
        androidx.compose.ui.Modifier v7_20 = (p75 & 8);
        if (v7_20 == null) {
            if ((p74 & 7168) != 0) {
                v8_25 = p72;
            } else {
                androidx.compose.ui.unit.LayoutDirection v9_15;
                v8_25 = p72;
                if (!v13_3.changed(p72)) {
                    v9_15 = 1024;
                } else {
                    v9_15 = 2048;
                }
                v6_1 |= v9_15;
            }
        } else {
            v6_1 |= 3072;
        }
        if (((v6_1 & 5851) == 1170) && (v13_3.getSkipping())) {
            v13_3.skipToGroupEnd();
            float v4_6 = v8_25;
        } else {
            androidx.compose.ui.Modifier v7_31;
            if (v7_20 == null) {
                v7_31 = v8_25;
            } else {
                v7_31 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(244248089, v6_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EmployeeCard (HostingEmployeeChooseScreen.kt:352)");
            }
            int v12_30;
            boolean v0_9 = androidx.compose.ui.Alignment.Companion;
            long v8_29 = v0_9.getCenterHorizontally();
            int v14_15 = androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(v7_31, 0, 1, 0);
            if (!v1_0.p()) {
                v12_30 = new androidx.compose.ui.graphics.SolidColor(androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), 0);
            } else {
                v12_30 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeCardSelectedBrush;
            }
            int v5_0;
            boolean v16_2 = com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeCardShape;
            float v4_8 = androidx.compose.foundation.BackgroundKt.background$default(v14_15, v12_30, v16_2, 0, 4, 0);
            if (!v1_0.p()) {
                v5_0 = androidx.compose.ui.Modifier.Companion;
            } else {
                v5_0 = androidx.compose.foundation.BorderKt.border-ziNgDLE(androidx.compose.ui.Modifier.Companion, com.yunke.helper.compose.theme.AppDimensions.a.s0(), com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), v16_2);
            }
            int v5_1 = (v6_1 >> 3);
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            float v4_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v4_8.then(v5_0), p71, v13_3, (v5_1 & 112)), v31.q0(), 0, 2, 0);
            v13_3.startReplaceableGroup(-483455358);
            boolean v6_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v8_29, v13_3, 48);
            v13_3.startReplaceableGroup(-1323940314);
            int v12_6 = ((androidx.compose.ui.unit.Density) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v14_4 = ((androidx.compose.ui.unit.LayoutDirection) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v15_3 = ((androidx.compose.ui.platform.ViewConfiguration) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v32 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v8_1 = v32.getConstructor();
            float v4_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_2);
            if (v13_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_3.startReusableNode();
            if (!v13_3.getInserting()) {
                v13_3.useNode();
            } else {
                v13_3.createNode(v8_1);
            }
            v13_3.disableReusing();
            long v8_2 = androidx.compose.runtime.Updater.constructor-impl(v13_3);
            androidx.compose.runtime.Updater.set-impl(v8_2, v6_6, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_2, v12_6, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_2, v14_4, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_2, v15_3, v32.getSetViewConfiguration());
            v13_3.enableReusing();
            v4_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_3)), v13_3, Integer.valueOf(0));
            v13_3.startReplaceableGroup(2058660585);
            boolean v6_14 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v6_14, v31.r0()), v13_3, 6);
            androidx.compose.ui.unit.LayoutDirection v9_4 = v0_9.getCenter();
            int v15_4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_14, 0, 1, 0);
            v13_3.startReplaceableGroup(733328855);
            androidx.compose.ui.unit.LayoutDirection v9_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v9_4, 0, v13_3, 6);
            v13_3.startReplaceableGroup(-1323940314);
            long v10_3 = ((androidx.compose.ui.unit.Density) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.runtime.Composer v11_3 = ((androidx.compose.ui.unit.LayoutDirection) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_10 = ((androidx.compose.ui.platform.ViewConfiguration) v13_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_6 = v32.getConstructor();
            int v15_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v15_4);
            if (v13_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v13_3.startReusableNode();
            if (!v13_3.getInserting()) {
                v13_3.useNode();
            } else {
                v13_3.createNode(v14_6);
            }
            String v1_2;
            int v34;
            boolean v0_0;
            float v33;
            float v4_5;
            v13_3.disableReusing();
            int v14_7 = androidx.compose.runtime.Updater.constructor-impl(v13_3);
            androidx.compose.runtime.Updater.set-impl(v14_7, v9_5, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_7, v10_3, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_7, v11_3, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_7, v12_10, v32.getSetViewConfiguration());
            v13_3.enableReusing();
            v15_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_3)), v13_3, Integer.valueOf(0));
            v13_3.startReplaceableGroup(2058660585);
            if (kotlin.text.StringsKt.isBlank(v1_0.j())) {
                v34 = v0_9;
                v1_2 = v6_14;
                v33 = v7_31;
                v0_0 = 0;
                v4_5 = 6;
                v13_3.startReplaceableGroup(1281553696);
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231604, v13_3, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v1_2, v31.j0()), 0, 0, 0, 0, v13_3, 440, 120);
                v13_3.endReplaceableGroup();
            } else {
                v13_3.startReplaceableGroup(1281553396);
                v34 = v0_9;
                v33 = v7_31;
                v1_2 = v6_14;
                v0_0 = 0;
                v4_5 = 6;
                com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(v1_0.j(), v31.j0(), 0, 2131231604, androidx.compose.ui.unit.Dp.constructor-impl(((float) 0)), 0, v13_3, 24624, 36);
                v13_3.endReplaceableGroup();
            }
            v13_3.endReplaceableGroup();
            v13_3.endNode();
            v13_3.endReplaceableGroup();
            v13_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_2, v31.L0()), v13_3, v4_5);
            com.yunke.helper.compose.theme.AppColors v35 = com.yunke.helper.compose.theme.AppColors.a;
            androidx.compose.ui.text.style.TextOverflow$Companion v36 = androidx.compose.ui.text.style.TextOverflow.Companion;
            androidx.compose.runtime.Composer v27_0 = v13_3;
            androidx.compose.ui.text.style.TextAlign$Companion v38_1 = androidx.compose.ui.text.style.TextAlign.Companion;
            androidx.compose.material3.TextKt.Text--4IGK_g(p69.l(), androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_2, 0, 1, 0), v35.O3(), v31.K0(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v38_1.getCenter-e0LSkKk()), 0, v36.getEllipsis-gIe3tQ8(), 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v0_0), 0, 0, 0, 3932159, 0), v27_0, 200112, 3120, 54736);
            androidx.compose.runtime.Composer v13_1 = v27_0;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_2, v31.x0()), v13_1, v4_5);
            boolean v6_26 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v7_13 = v31.w0();
            androidx.compose.ui.unit.TextUnitKt.checkArithmetic--R2X_6o(v7_13);
            boolean v6_27 = v6_26.toDp-GaN1DYA(androidx.compose.ui.unit.TextUnitKt.pack(androidx.compose.ui.unit.TextUnit.getRawType-impl(v7_13), (androidx.compose.ui.unit.TextUnit.getValue-impl(v7_13) * ((float) 2))));
            androidx.compose.ui.Modifier v7_18 = v34.getCenter();
            boolean v6_28 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_2, 0, 1, 0), v6_27);
            v13_1.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v7_19 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7_18, v0_0, v13_1, v4_5);
            v13_1.startReplaceableGroup(-1323940314);
            long v8_22 = ((androidx.compose.ui.unit.Density) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v9_13 = ((androidx.compose.ui.unit.LayoutDirection) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v10_11 = ((androidx.compose.ui.platform.ViewConfiguration) v13_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v11_8 = v32.getConstructor();
            boolean v6_29 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_28);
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
            androidx.compose.runtime.Composer v11_9 = androidx.compose.runtime.Updater.constructor-impl(v13_1);
            androidx.compose.runtime.Updater.set-impl(v11_9, v7_19, v32.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_9, v8_22, v32.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_9, v9_13, v32.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_9, v10_11, v32.getSetViewConfiguration());
            v13_1.enableReusing();
            v6_29.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v13_1)), v13_1, Integer.valueOf(v0_0));
            v13_1.startReplaceableGroup(2058660585);
            boolean v6_31 = p69.k();
            if (kotlin.text.StringsKt.isBlank(v6_31)) {
                v6_31 = "暂无描述";
            }
            long v8_26 = v35.O();
            long v10_12 = v31.v0();
            long v19_1 = v31.w0();
            int v21_5 = v36.getEllipsis-gIe3tQ8();
            androidx.compose.ui.text.TextStyle v26_1 = new androidx.compose.ui.text.TextStyle;
            v26_1(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v0_0), 0, 0, 0, 3932159, 0);
            androidx.compose.runtime.Composer v27_1 = v13_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_31, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_2, 0, 1, 0), v8_26, v10_12, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(v38_1.getCenter-e0LSkKk()), v19_1, v21_5, 0, 2, 0, 0, v26_1, v27_1, 3504, 3126, 53744);
            v13_3 = v27_1;
            v13_3.endReplaceableGroup();
            v13_3.endNode();
            v13_3.endReplaceableGroup();
            v13_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_2, v31.i0()), v13_3, v4_5);
            if (!p69.p()) {
                v13_3.startReplaceableGroup(134572996);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EnableButton(p70, 0, v13_3, (v5_1 & 14), 2);
                v13_3.endReplaceableGroup();
            } else {
                v13_3.startReplaceableGroup(134572954);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.UsingBadge(0, v13_3, v0_0, 1);
                v13_3.endReplaceableGroup();
            }
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_2, v31.p0()), v13_3, v4_5);
            v13_3.endReplaceableGroup();
            v13_3.endNode();
            v13_3.endReplaceableGroup();
            v13_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_6 = v33;
        }
        androidx.compose.ui.Modifier v7_30 = v13_3.endRestartGroup();
        if (v7_30 != null) {
            v7_30.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCard$2(p69, p70, p71, v4_6, p74, p75));
            return;
        } else {
            return;
        }
    }

    private static final void EmployeeCardGrid(java.util.List p24, kotlin.jvm.functions.Function1 p25, kotlin.jvm.functions.Function1 p26, androidx.compose.runtime.Composer p27, int p28)
    {
        androidx.compose.runtime.Composer v9 = p27.startRestartGroup(-2027144827);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-2027144827, p28, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EmployeeCardGrid (HostingEmployeeChooseScreen.kt:318)");
        }
        androidx.compose.runtime.ScopeUpdateScope v4_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.M0());
        v9.startReplaceableGroup(-483455358);
        int v12_3 = 6;
        androidx.compose.runtime.ScopeUpdateScope v4_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v4_3, androidx.compose.ui.Alignment.Companion.getStart(), v9, 6);
        int v13_1 = -1323940314;
        v9.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function0 v6_17 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function0 v7_16 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.Modifier v8_11 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v10_4 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v11_2 = v10_4.getConstructor();
        androidx.compose.ui.Modifier v5_24 = androidx.compose.ui.layout.LayoutKt.materializerOf(androidx.compose.ui.Modifier.Companion);
        if (v9.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v9.startReusableNode();
        if (!v9.getInserting()) {
            v9.useNode();
        } else {
            v9.createNode(v11_2);
        }
        v9.disableReusing();
        int v11_3 = androidx.compose.runtime.Updater.constructor-impl(v9);
        androidx.compose.runtime.Updater.set-impl(v11_3, v4_4, v10_4.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_3, v6_17, v10_4.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_3, v7_16, v10_4.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_3, v8_11, v10_4.getSetViewConfiguration());
        v9.enableReusing();
        v5_24.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
        v9.startReplaceableGroup(2058660585);
        v9.startReplaceableGroup(577477747);
        java.util.Iterator v15 = kotlin.collections.CollectionsKt.chunked(p24, 2).iterator();
        while (v15.hasNext()) {
            java.util.List v16_1 = ((java.util.List) v15.next());
            androidx.compose.ui.Modifier v5_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(com.yunke.helper.compose.theme.AppDimensions.a.t0());
            kotlin.jvm.functions.Function0 v6_4 = androidx.compose.foundation.layout.IntrinsicKt.height(androidx.compose.ui.Modifier.Companion, androidx.compose.foundation.layout.IntrinsicSize.Min);
            v9.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v5_6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_5, androidx.compose.ui.Alignment.Companion.getTop(), v9, v12_3);
            v9.startReplaceableGroup(v13_1);
            kotlin.jvm.functions.Function0 v7_6 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v8_2 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_0 = v11_0.getConstructor();
            kotlin.jvm.functions.Function0 v6_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_4);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v12_0);
            }
            v9.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v12_1, v5_6, v11_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v7_6, v11_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_2, v11_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v10_2, v11_0.getSetViewConfiguration());
            v9.enableReusing();
            v6_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v18 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v9.startReplaceableGroup(-612962992);
            int v12_2 = v16_1.iterator();
            while (v12_2.hasNext()) {
                androidx.compose.ui.Modifier v5_22 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel) v12_2.next());
                kotlin.jvm.functions.Function0 v6_7 = v5_22.n();
                v9.startReplaceableGroup(1157296644);
                kotlin.jvm.functions.Function0 v6_8 = v9.changed(v6_7);
                androidx.compose.ui.Modifier v8_3 = v9.rememberedValue();
                if ((v6_8 != null) || (v8_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v8_3 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardGrid$1$1$1$1$onEnableCard$1$1(p25, v5_22);
                    v9.updateRememberedValue(v8_3);
                }
                v9.endReplaceableGroup();
                kotlin.jvm.functions.Function0 v6_13 = ((kotlin.jvm.functions.Function0) v8_3);
                androidx.compose.ui.Modifier v8_5 = v5_22.n();
                v9.startReplaceableGroup(1157296644);
                kotlin.jvm.functions.Function0 v7_9 = v9.changed(v8_5);
                androidx.compose.ui.Modifier v8_6 = v9.rememberedValue();
                if ((v7_9 != null) || (v8_6 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v8_6 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardGrid$1$1$1$1$onCardClick$1$1(p26, v5_22);
                    v9.updateRememberedValue(v8_6);
                }
                v9.endReplaceableGroup();
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCard(v5_22, v6_13, ((kotlin.jvm.functions.Function0) v8_6), androidx.compose.foundation.layout.RowScope.weight$default(v18, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v9, 0, 0);
            }
            v9.endReplaceableGroup();
            v9.startReplaceableGroup(1773544286);
            if (v16_1.size() == 1) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v18, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v9, 0);
            }
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            v12_3 = 6;
            v13_1 = -1323940314;
        }
        v9.endReplaceableGroup();
        v9.endReplaceableGroup();
        v9.endNode();
        v9.endReplaceableGroup();
        v9.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v4_1 = v9.endRestartGroup();
        if (v4_1 != null) {
            v4_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardGrid$2(p24, p25, p26, p28));
            return;
        } else {
            return;
        }
    }

    private static final void EmployeeCardPreview(androidx.compose.runtime.Composer p18, int p19)
    {
        androidx.compose.runtime.Composer v6 = p18.startRestartGroup(-305826557);
        if ((p19 == 0) && (v6.getSkipping())) {
            v6.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-305826557, p19, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EmployeeCardPreview (HostingEmployeeChooseScreen.kt:583)");
            }
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v2_6 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v1_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v2_6.t0());
            int v8_3 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v2_10 = androidx.compose.foundation.layout.IntrinsicKt.height(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v8_3, 0, 1, 0), v2_6.s(), 0, 2, 0), androidx.compose.foundation.layout.IntrinsicSize.Min);
            v6.startReplaceableGroup(693286680);
            boolean v1_7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v1_6, androidx.compose.ui.Alignment.Companion.getTop(), v6, 6);
            v6.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$1$3 v3_13 = ((androidx.compose.ui.unit.Density) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$1$4 v4_6 = ((androidx.compose.ui.unit.LayoutDirection) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v5_5 = ((androidx.compose.ui.platform.ViewConfiguration) v6.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_4 = v7_5.getConstructor();
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v2_11 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_10);
            if (v6.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v6.startReusableNode();
            if (!v6.getInserting()) {
                v6.useNode();
            } else {
                v6.createNode(v9_4);
            }
            v6.disableReusing();
            int v9_5 = androidx.compose.runtime.Updater.constructor-impl(v6);
            androidx.compose.runtime.Updater.set-impl(v9_5, v1_7, v7_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_5, v3_13, v7_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_5, v4_6, v7_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_5, v5_5, v7_5.getSetViewConfiguration());
            v6.enableReusing();
            v2_11.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v6)), v6, Integer.valueOf(0));
            v6.startReplaceableGroup(2058660585);
            int v7_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v2_0 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel;
            v2_0("1", "云小智客服", "负责微信客户自动回复", "", "5", 1, 1);
            int v9_2 = v7_0;
            boolean v1_2 = v8_3;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCard(v2_0, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$1$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$1$2.a, androidx.compose.foundation.layout.RowScope.weight$default(v7_0, v8_3, 1065353216, 0, 2, 0), v6, 438, 0);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel v2_2 = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel;
            v2_2("2", "售后助手", "", "", "5", 1, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCard(v2_2, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$1$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$1$4.a, androidx.compose.foundation.layout.RowScope.weight$default(v9_2, v1_2, 1065353216, 0, 2, 0), v6, 438, 0);
            v6.endReplaceableGroup();
            v6.endNode();
            v6.endReplaceableGroup();
            v6.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v6.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeCardPreview$2(p19));
            return;
        } else {
            return;
        }
    }

    private static final void EmployeeInnerTabRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p67, kotlin.jvm.functions.Function1 p68, androidx.compose.runtime.Composer p69, int p70)
    {
        int v5_0;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeInnerTabRow$2 v4_4 = p69.startRestartGroup(-864041598);
        if ((p70 & 14) != 0) {
            v5_0 = p70;
        } else {
            int v5_2;
            if (!v4_4.changed(p67)) {
                v5_2 = 2;
            } else {
                v5_2 = 4;
            }
            v5_0 = (v5_2 | p70);
        }
        if ((p70 & 112) == 0) {
            int v7_2;
            if (!v4_4.changedInstance(p68)) {
                v7_2 = 16;
            } else {
                v7_2 = 32;
            }
            v5_0 |= v7_2;
        }
        if (((v5_0 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeInnerTabRow$2 v25_0 = v4_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-864041598, p70, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EmployeeInnerTabRow (HostingEmployeeChooseScreen.kt:256)");
            }
            int v5_18 = 0;
            int v7_15 = 1;
            int v8_7 = 0;
            int v9_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v3_12 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), v9_3.F0(), 0, 2, 0), v9_3.E0()), com.yunke.helper.compose.theme.AppColors.a.n(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
            v4_4.startReplaceableGroup(693286680);
            int v10_1 = 0;
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] v6_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v4_4, 0);
            v4_4.startReplaceableGroup(-1323940314);
            androidx.compose.foundation.layout.RowScopeInstance v11_15 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_6 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_8 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v14_11 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_10 = v14_11.getConstructor();
            int v3_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_12);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v15_10);
            }
            v4_4.disableReusing();
            int v15_0 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v15_0, v6_14, v14_11.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_0, v11_15, v14_11.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_0, v12_6, v14_11.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_0, v13_8, v14_11.getSetViewConfiguration());
            v4_4.enableReusing();
            v3_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v11_0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            v4_4.startReplaceableGroup(591222446);
            com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] v6_6 = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.values();
            int v9_2 = v6_6.length;
            int v12_0 = 0;
            while (v12_0 < v9_2) {
                long v17_0;
                long v13_0 = v6_6[v12_0];
                if (v13_0 != p67) {
                    v17_0 = v10_1;
                } else {
                    v17_0 = v7_15;
                }
                v4_4.startReplaceableGroup(1157296644);
                int v14_1 = v4_4.changed(v13_0);
                int v15_1 = v4_4.rememberedValue();
                if ((v14_1 != 0) || (v15_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                    v15_1 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeInnerTabRow$1$1$onTab$1$1(p68, v13_0);
                    v4_4.updateRememberedValue(v15_1);
                }
                v4_4.endReplaceableGroup();
                int v12_1 = androidx.compose.ui.Modifier.Companion;
                int v20_0 = v13_0;
                int v29 = v12_0;
                androidx.compose.foundation.layout.RowScopeInstance v32 = v11_0;
                int v3_4 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.fillMaxHeight$default(androidx.compose.foundation.layout.RowScope.weight$default(v11_0, v12_1, 1065353216, 0, 2, 0), v5_18, v7_15, v8_7), ((kotlin.jvm.functions.Function0) v15_1), v4_4, v10_1);
                v4_4.startReplaceableGroup(733328855);
                androidx.compose.foundation.layout.RowScopeInstance v11_4 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getCenter(), v10_1, v4_4, 6);
                v4_4.startReplaceableGroup(-1323940314);
                int v14_9 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v15_7 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v5_5 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v16_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v7_3 = v16_3.getConstructor();
                int v3_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_4);
                if (v4_4.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v4_4.startReusableNode();
                if (!v4_4.getInserting()) {
                    v4_4.useNode();
                } else {
                    v4_4.createNode(v7_3);
                }
                v4_4.disableReusing();
                int v7_4 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
                androidx.compose.runtime.Updater.set-impl(v7_4, v11_4, v16_3.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v7_4, v14_9, v16_3.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v7_4, v15_7, v16_3.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v7_4, v5_5, v16_3.getSetViewConfiguration());
                v4_4.enableReusing();
                v3_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(v10_1));
                v4_4.startReplaceableGroup(2058660585);
                v4_4.startReplaceableGroup(-781266714);
                if (v17_0 != 0) {
                    int v7_8 = com.yunke.helper.compose.theme.AppDimensions.a;
                    androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.matchParentSize(v12_1), v7_8.I0(), v7_8.J0()), com.yunke.helper.compose.theme.AppColors.a.o(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), v4_4, v10_1);
                }
                androidx.compose.ui.text.TextStyle v24;
                v4_4.endReplaceableGroup();
                int v5_13 = v20_0.b();
                int v7_13 = com.yunke.helper.compose.theme.AppDimensions.a.G0();
                if (v17_0 == 0) {
                    v24 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.p(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v10_1), 0, 0, 0, 3932158, 0);
                } else {
                    v24 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v10_1), 0, 0, 0, 0, 32505854, 0);
                }
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeInnerTabRow$2 v25_1 = v4_4;
                com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] v34_3 = v6_6;
                int v36_1 = v10_1;
                int v37_1 = v9_2;
                androidx.compose.material3.TextKt.Text--4IGK_g(v5_13, 0, 0, v7_13, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, v25_1, 3072, 0, 65526);
                v25_1.endReplaceableGroup();
                v25_1.endNode();
                v25_1.endReplaceableGroup();
                v25_1.endReplaceableGroup();
                v12_0 = (v29 + 1);
                v4_4 = v25_1;
                v5_18 = 0;
                v8_7 = 0;
                v11_0 = v32;
                v6_6 = v34_3;
                v7_15 = 1;
                v10_1 = v36_1;
                v9_2 = v37_1;
            }
            v25_0 = v4_4;
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            v25_0.endNode();
            v25_0.endReplaceableGroup();
            v25_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        int v3_2 = v25_0.endRestartGroup();
        if (v3_2 != 0) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeInnerTabRow$2(p67, p68, p70));
            return;
        } else {
            return;
        }
    }

    private static final void EmployeeTabRow(java.util.List p63, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p64, kotlin.jvm.functions.Function1 p65, androidx.compose.runtime.Composer p66, int p67)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeTabRow$2 v4_4 = p66.startRestartGroup(2101205720);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(2101205720, p67, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EmployeeTabRow (HostingEmployeeChooseScreen.kt:188)");
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = androidx.compose.ui.Alignment.Companion;
        java.util.List v5_1 = v3_2.getCenterHorizontally();
        androidx.compose.ui.Modifier v6_2 = androidx.compose.ui.Modifier.Companion;
        androidx.compose.ui.graphics.Brush v7_13 = com.yunke.helper.compose.theme.AppDimensions.a;
        int v8_7 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v6_2, 0, 1, 0), 0, v7_13.V0(), 0, v7_13.N0(), 5, 0);
        v4_4.startReplaceableGroup(-483455358);
        int v11_5 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        java.util.List v5_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v11_5.getTop(), v5_1, v4_4, 48);
        int v12_13 = -1323940314;
        v4_4.startReplaceableGroup(-1323940314);
        androidx.compose.ui.Modifier$Companion v14_12 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v15_7 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v13_11 = v16_2.getConstructor();
        int v8_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v8_7);
        if (v4_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v4_4.startReusableNode();
        if (!v4_4.getInserting()) {
            v4_4.useNode();
        } else {
            v4_4.createNode(v13_11);
        }
        v4_4.disableReusing();
        int v13_12 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
        androidx.compose.runtime.Updater.set-impl(v13_12, v5_4, v16_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v13_12, v14_12, v16_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v13_12, v15_7, v16_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v13_12, v9_5, v16_2.getSetViewConfiguration());
        v4_4.enableReusing();
        int v9_2 = 0;
        v8_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
        java.util.List v5_8 = 2058660585;
        v4_4.startReplaceableGroup(2058660585);
        androidx.compose.ui.graphics.Brush v7_1 = v11_5.spacedBy-0680j_4(v7_13.P0());
        v4_4.startReplaceableGroup(693286680);
        int v8_1 = 6;
        androidx.compose.runtime.ScopeUpdateScope v3_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_1, v3_2.getTop(), v4_4, 6);
        v4_4.startReplaceableGroup(-1323940314);
        androidx.compose.ui.graphics.Brush v7_4 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v10_2 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v13_0 = v16_2.getConstructor();
        androidx.compose.ui.Modifier v6_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_2);
        if (v4_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v4_4.startReusableNode();
        if (!v4_4.getInserting()) {
            v4_4.useNode();
        } else {
            v4_4.createNode(v13_0);
        }
        v4_4.disableReusing();
        int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
        androidx.compose.runtime.Updater.set-impl(v13_1, v3_1, v16_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v13_1, v7_4, v16_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v13_1, v10_2, v16_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v13_1, v11_2, v16_2.getSetViewConfiguration());
        v4_4.enableReusing();
        v6_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
        v4_4.startReplaceableGroup(2058660585);
        v4_4.startReplaceableGroup(849693598);
        androidx.compose.runtime.ScopeUpdateScope v3_9 = p63.iterator();
        while (v3_9.hasNext()) {
            int v29;
            androidx.compose.ui.Modifier v6_5 = ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) v3_9.next());
            if (v6_5 != p64) {
                v29 = v9_2;
            } else {
                v29 = 1;
            }
            v4_4.startReplaceableGroup(1157296644);
            androidx.compose.ui.graphics.Brush v7_8 = v4_4.changed(v6_5);
            int v10_3 = v4_4.rememberedValue();
            if ((v7_8 != null) || (v10_3 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v10_3 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeTabRow$1$1$1$onTab$1$1(p65, v6_5);
                v4_4.updateRememberedValue(v10_3);
            }
            v4_4.endReplaceableGroup();
            int v10_6 = ((kotlin.jvm.functions.Function0) v10_3);
            androidx.compose.ui.graphics.Brush v7_12 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            int v11_3 = androidx.compose.ui.Modifier.Companion;
            int v10_7 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v11_3, v10_6, v4_4, v8_1);
            v4_4.startReplaceableGroup(-483455358);
            androidx.compose.ui.graphics.Brush v7_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v7_12, v4_4, 48);
            v4_4.startReplaceableGroup(v12_13);
            androidx.compose.ui.Modifier$Companion v14_7 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v18_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_3 = v18_0.getConstructor();
            int v10_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_7);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v13_3);
            }
            int v10_10;
            v4_4.disableReusing();
            int v13_4 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v13_4, v7_14, v18_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_4, v14_7, v18_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_4, v8_5, v18_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_4, v12_3, v18_0.getSetViewConfiguration());
            v4_4.enableReusing();
            v10_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(v9_2));
            v4_4.startReplaceableGroup(v5_8);
            androidx.compose.ui.Modifier v6_6 = v6_5.b();
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.Brush v7_20 = v30.U0();
            int v10_9 = androidx.compose.ui.text.font.FontWeight.Companion;
            if (v29 == 0) {
                v10_10 = v10_9.getNormal();
            } else {
                v10_10 = v10_9.getMedium();
            }
            androidx.compose.ui.text.TextStyle v24;
            if (v29 == 0) {
                v24 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.compose.theme.AppColors.a.q(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v9_2), 0, 0, 0, 3932158, 0);
            } else {
                v24 = new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v9_2), 0, 0, 0, 0, 32505854, 0);
            }
            int v13_10;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeTabRow$2 v25 = v4_4;
            int v32 = -483455358;
            java.util.List v35_1 = v5_8;
            androidx.compose.runtime.ScopeUpdateScope v66_1 = v3_9;
            androidx.compose.runtime.ScopeUpdateScope v3_13 = v11_3;
            androidx.compose.material3.TextKt.Text--4IGK_g(v6_6, androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(v11_3, v30.S0(), v30.T0()), 0, v7_20, 0, v10_10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24, v25, 3120, 0, 65492);
            v4_4 = v25;
            v4_4.startReplaceableGroup(-256099566);
            if (v29 == 0) {
                v13_10 = 0;
            } else {
                v13_10 = 0;
                androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_13, v30.R0()), v30.Q0()), com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape(), 0, 4, 0), v4_4, 0);
            }
            v4_4.endReplaceableGroup();
            v4_4.endReplaceableGroup();
            v4_4.endNode();
            v4_4.endReplaceableGroup();
            v4_4.endReplaceableGroup();
            v3_9 = v66_1;
            v9_2 = v13_10;
            v5_8 = v35_1;
            v8_1 = 6;
            v12_13 = -1323940314;
        }
        v4_4.endReplaceableGroup();
        v4_4.endReplaceableGroup();
        v4_4.endNode();
        v4_4.endReplaceableGroup();
        v4_4.endReplaceableGroup();
        v4_4.endReplaceableGroup();
        v4_4.endNode();
        v4_4.endReplaceableGroup();
        v4_4.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v3_11 = v4_4.endRestartGroup();
        if (v3_11 != null) {
            v3_11.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmployeeTabRow$2(p63, p64, p65, p67));
            return;
        } else {
            return;
        }
    }

    private static final void EmptyPlaceholder(androidx.compose.runtime.Composer p38, int p39)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmptyPlaceholder$2 v23_0;
        String v2_4 = p38.startRestartGroup(-1206685941);
        if ((p39 == 0) && (v2_4.getSkipping())) {
            v2_4.skipToGroupEnd();
            v23_0 = v2_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1206685941, p39, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EmptyPlaceholder (HostingEmployeeChooseScreen.kt:535)");
            }
            boolean v1_6 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v3_5 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 200)));
            v2_4.startReplaceableGroup(733328855);
            boolean v1_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_6, 0, v2_4, 6);
            v2_4.startReplaceableGroup(-1323940314);
            long v4_11 = ((androidx.compose.ui.unit.Density) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_4 = ((androidx.compose.ui.unit.LayoutDirection) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_2 = v8_3.getConstructor();
            int v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_5);
            if (v2_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_4.startReusableNode();
            if (!v2_4.getInserting()) {
                v2_4.useNode();
            } else {
                v2_4.createNode(v9_2);
            }
            v2_4.disableReusing();
            int v9_3 = androidx.compose.runtime.Updater.constructor-impl(v2_4);
            androidx.compose.runtime.Updater.set-impl(v9_3, v1_7, v8_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_3, v4_11, v8_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_3, v6_4, v8_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_3, v7_2, v8_3.getSetViewConfiguration());
            v2_4.enableReusing();
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_4)), v2_4, Integer.valueOf(0));
            v2_4.startReplaceableGroup(2058660585);
            v23_0 = v2_4;
            androidx.compose.material3.TextKt.Text--4IGK_g("暂无创建", 0, com.yunke.helper.compose.theme.AppColors.a.O(), com.yunke.helper.compose.theme.AppDimensions.a.B0(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, long v11, int v13, int v14, 0, 0, 0, 0, 0, int v21, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v23_0, 3462, 0, 65522);
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v23_0.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EmptyPlaceholder$2(p39));
            return;
        } else {
            return;
        }
    }

    private static final void EnableButton(kotlin.jvm.functions.Function0 p52, androidx.compose.ui.Modifier p53, androidx.compose.runtime.Composer p54, int p55, int p56)
    {
        boolean v4_1;
        androidx.compose.runtime.Composer v11_1 = p54.startRestartGroup(-1937479193);
        if ((p56 & 1) == 0) {
            if ((p55 & 14) != 0) {
                v4_1 = p55;
            } else {
                boolean v4_4;
                if (!v11_1.changedInstance(p52)) {
                    v4_4 = 2;
                } else {
                    v4_4 = 4;
                }
                v4_1 = (v4_4 | p55);
            }
        } else {
            v4_1 = (p55 | 6);
        }
        long v6_7;
        int v5_10 = (p56 & 2);
        if (v5_10 == 0) {
            if ((p55 & 112) != 0) {
                v6_7 = p53;
            } else {
                int v7_5;
                v6_7 = p53;
                if (!v11_1.changed(p53)) {
                    v7_5 = 16;
                } else {
                    v7_5 = 32;
                }
                v4_1 |= v7_5;
            }
        } else {
            v4_1 |= 48;
        }
        if (((v4_1 & 91) == 18) && (v11_1.getSkipping())) {
            v11_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_10 = v6_7;
        } else {
            androidx.compose.ui.Modifier v14;
            if (v5_10 == 0) {
                v14 = v6_7;
            } else {
                v14 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1937479193, v4_1, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.EnableButton (HostingEmployeeChooseScreen.kt:477)");
            }
            androidx.compose.ui.Modifier v3_12 = androidx.compose.ui.Alignment.Companion;
            int v5_19 = v3_12.getCenter();
            int v15_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v4_17 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BorderKt.border-ziNgDLE(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14, v15_1.o0()), v15_1.m0(), com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), p52, v11_1, ((v4_1 << 3) & 112)), 0, v15_1.l0(), 1, 0);
            v11_1.startReplaceableGroup(733328855);
            int v5_20 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_19, 0, v11_1, 6);
            v11_1.startReplaceableGroup(-1323940314);
            long v8_11 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_4 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_0 = v12_0.getConstructor();
            boolean v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_17);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v13_0);
            }
            v11_1.disableReusing();
            long v13_1 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v13_1, v5_20, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v8_11, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v9_7, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_4, v12_0.getSetViewConfiguration());
            v11_1.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v3_0 = v3_12.getCenterVertically();
            int v5_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE.spacedBy-0680j_4(v15_1.z0());
            v11_1.startReplaceableGroup(693286680);
            long v6_4 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v3_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v5_6, v3_0, v11_1, 54);
            v11_1.startReplaceableGroup(-1323940314);
            int v5_9 = ((androidx.compose.ui.unit.Density) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v8_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_0 = v12_0.getConstructor();
            int v10_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_4);
            if (v11_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_1.startReusableNode();
            if (!v11_1.getInserting()) {
                v11_1.useNode();
            } else {
                v11_1.createNode(v9_0);
            }
            v11_1.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v11_1);
            androidx.compose.runtime.Updater.set-impl(v9_1, v3_1, v12_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_9, v12_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v12_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v8_3, v12_0.getSetViewConfiguration());
            v11_1.enableReusing();
            v10_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_1)), v11_1, Integer.valueOf(0));
            v11_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231268, v11_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v6_4, v15_1.y0()), 0, 0, 0, 0, v11_1, 440, 120);
            androidx.compose.runtime.Composer v25_1 = v11_1;
            v3_10 = v14;
            androidx.compose.material3.TextKt.Text--4IGK_g("启用", 0, 0, v15_1.n0(), 0, 0, 0, 0, 0, 0, v15_1.k0(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0), v25_1, 3078, 6, 64502);
            v11_1 = v25_1;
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
        }
        boolean v4_11 = v11_1.endRestartGroup();
        if (v4_11) {
            v4_11.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$EnableButton$2(p52, v3_10, p55, p56));
            return;
        } else {
            return;
        }
    }

    private static final void HostingEmployeeChoosePreview(androidx.compose.runtime.Composer p11, int p12)
    {
        androidx.compose.runtime.Composer v9 = p11.startRestartGroup(-1749435512);
        if ((p12 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1749435512, p12, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChoosePreview (HostingEmployeeChooseScreen.kt:566)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen(new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$1.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$2.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$3.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$4.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$5.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$6.a, com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$7.a, v9, 14380472);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v11_3 = v9.endRestartGroup();
        if (v11_3 != null) {
            v11_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChoosePreview$8(p12));
            return;
        } else {
            return;
        }
    }

    public static final void HostingEmployeeChooseScreen(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel p38, kotlin.jvm.functions.Function0 p39, kotlin.jvm.functions.Function0 p40, kotlin.jvm.functions.Function1 p41, kotlin.jvm.functions.Function1 p42, kotlin.jvm.functions.Function1 p43, kotlin.jvm.functions.Function0 p44, kotlin.jvm.functions.Function4 p45, androidx.compose.runtime.Composer p46, int p47)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p38, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p39, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p40, "onCreateClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p41, "onEnableClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p42, "onCardClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p43, "onShowToast");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p44, "onShowModifyBlocked");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p45, "onChosen");
        int v17_3 = p46.startRestartGroup(-53087646);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-53087646, p47, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreen (HostingEmployeeChooseScreen.kt:64)");
        }
        androidx.compose.runtime.ScopeUpdateScope v13_7 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p38.s(), 0, 0, 0, v17_3, 8, 7);
        androidx.compose.runtime.Composer v14_5 = v17_3;
        v14_5.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_24 = v14_5.rememberedValue();
        kotlin.jvm.functions.Function0 v3_18 = androidx.compose.runtime.Composer.Companion;
        if (v2_24 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p39);
            v2_24 = p39;
        }
        v14_5.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v23_1 = ((kotlin.jvm.functions.Function0) v2_24);
        v14_5.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_26 = v14_5.rememberedValue();
        if (v2_26 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p40);
            v2_26 = p40;
        }
        v14_5.endReplaceableGroup();
        kotlin.jvm.functions.Function2 v15_12 = ((kotlin.jvm.functions.Function0) v2_26);
        v14_5.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_27 = v14_5.rememberedValue();
        if (v2_27 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p41);
            v2_27 = p41;
        }
        v14_5.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_28 = ((kotlin.jvm.functions.Function1) v2_27);
        v14_5.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function1 v5_23 = v14_5.rememberedValue();
        if (v5_23 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p42);
            v5_23 = p42;
        }
        v14_5.endReplaceableGroup();
        kotlin.jvm.functions.Function1 v5_24 = ((kotlin.jvm.functions.Function1) v5_23);
        v14_5.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_52 = v14_5.rememberedValue();
        int v16_11 = v2_28;
        if (v0_52 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p43);
            v0_52 = p43;
        }
        v14_5.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_1 = ((kotlin.jvm.functions.Function1) v0_52);
        v14_5.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_2 = v14_5.rememberedValue();
        int v17_0 = v2_1;
        if (v0_2 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p44);
            v0_2 = p44;
        }
        v14_5.endReplaceableGroup();
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_3 = ((kotlin.jvm.functions.Function0) v0_2);
        v14_5.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v2_4 = v14_5.rememberedValue();
        int v18_0 = v0_3;
        if (v2_4 == v3_18.getEmpty()) {
            v14_5.updateRememberedValue(p45);
            v2_4 = p45;
        }
        v14_5.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v2_5 = ((kotlin.jvm.functions.Function4) v2_4);
        v14_5.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_7 = v14_5.rememberedValue();
        float v19_0 = v2_5;
        if (v0_7 == v3_18.getEmpty()) {
            v0_7 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$onSelectTab$1$1(p38);
            v14_5.updateRememberedValue(v0_7);
        }
        v14_5.endReplaceableGroup();
        kotlin.reflect.KFunction v24_1 = ((kotlin.reflect.KFunction) v0_7);
        v14_5.startReplaceableGroup(-492369756);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_11 = v14_5.rememberedValue();
        if (v0_11 == v3_18.getEmpty()) {
            v0_11 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$onSelectInnerTab$1$1(p38);
            v14_5.updateRememberedValue(v0_11);
        }
        v14_5.endReplaceableGroup();
        kotlin.reflect.KFunction v25_1 = ((kotlin.reflect.KFunction) v0_11);
        kotlin.jvm.functions.Function0 v7_0 = v5_24;
        kotlin.jvm.functions.Function1 v6_1 = v16_11;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(kotlin.Unit.INSTANCE, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$1(p38, v17_0, v18_0, v19_0, 0), v14_5, 70);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_17 = androidx.compose.ui.Modifier.Companion;
        kotlin.jvm.functions.Function1 v4_2 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_17, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.b3(), 0, 2, 0);
        v14_5.startReplaceableGroup(733328855);
        kotlin.jvm.functions.Function1 v5_2 = androidx.compose.ui.Alignment.Companion;
        kotlin.jvm.functions.Function4 v8_2 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_2.getTopStart(), 0, v14_5, 0);
        v14_5.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function0 v2_14 = ((androidx.compose.ui.unit.Density) v14_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function0 v3_5 = ((androidx.compose.ui.unit.LayoutDirection) v14_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v1_6 = ((androidx.compose.ui.platform.ViewConfiguration) v14_5.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v27 = androidx.compose.ui.node.ComposeUiNode.Companion;
        int v16_1 = v4_2;
        kotlin.jvm.functions.Function1 v4_3 = v27.getConstructor();
        androidx.compose.ui.Alignment$Companion v28 = v5_2;
        kotlin.jvm.functions.Function1 v5_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v16_1);
        if (v14_5.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v14_5.startReusableNode();
        if (!v14_5.getInserting()) {
            v14_5.useNode();
        } else {
            v14_5.createNode(v4_3);
        }
        v14_5.disableReusing();
        kotlin.jvm.functions.Function1 v4_4 = androidx.compose.runtime.Updater.constructor-impl(v14_5);
        androidx.compose.runtime.Updater.set-impl(v4_4, v8_2, v27.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v4_4, v2_14, v27.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v4_4, v3_5, v27.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v4_4, v1_6, v27.getSetViewConfiguration());
        v14_5.enableReusing();
        v5_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_5)), v14_5, Integer.valueOf(0));
        v14_5.startReplaceableGroup(2058660585);
        kotlin.jvm.functions.Function4 v8_4 = v15_12;
        int v20_1 = v14_5;
        kotlin.jvm.functions.Function0 v2_21 = v13_7;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v14_5, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_17, 0, 1, 0), 0, androidx.compose.ui.layout.ContentScale.Companion.getFillWidth(), 0, 0, v20_1, 25016, 104);
        androidx.compose.runtime.Composer v14_1 = v20_1;
        kotlin.jvm.functions.Function1 v4_6 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v0_17, 0, 1, 0), v14_1, 6);
        v14_1.startReplaceableGroup(-483455358);
        int v9_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        androidx.compose.runtime.ScopeUpdateScope v13_2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v9_3.getTop(), v28.getStart(), v14_1, 0);
        v14_1.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function0 v3_13 = ((androidx.compose.ui.unit.Density) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function2 v15_4 = ((androidx.compose.ui.unit.LayoutDirection) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        kotlin.jvm.functions.Function1 v5_8 = ((androidx.compose.ui.platform.ViewConfiguration) v14_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v1_10 = v27.getConstructor();
        kotlin.jvm.functions.Function1 v4_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_6);
        if (v14_1.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v14_1.startReusableNode();
        if (!v14_1.getInserting()) {
            v14_1.useNode();
        } else {
            v14_1.createNode(v1_10);
        }
        v14_1.disableReusing();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v1_11 = androidx.compose.runtime.Updater.constructor-impl(v14_1);
        androidx.compose.ui.Modifier$Companion v29 = v0_17;
        androidx.compose.runtime.Updater.set-impl(v1_11, v13_2, v27.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v1_11, v3_13, v27.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v1_11, v15_4, v27.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v1_11, v5_8, v27.getSetViewConfiguration());
        v14_1.enableReusing();
        v4_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_1)), v14_1, Integer.valueOf(0));
        v14_1.startReplaceableGroup(2058660585);
        float v19_4 = v14_1;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("选择数智员工", v23_1, 2131231884, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v14_1, -1181795157, 1, new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$2$1$1(v8_4, v2_21)), v19_4, 196662, 24);
        androidx.compose.runtime.Composer v14_3 = v19_4;
        int v17_5 = v29;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3 v0_30 = v17_5;
        kotlin.jvm.functions.Function0 v3_17 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v1_17 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.WindowInsetsPadding_androidKt.navigationBarsPadding(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.ColumnScope.weight$default(androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE, v17_5, 1065353216, 0, 2, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v14_3, 0, 1), 0, 0, 0, 14, 0), v3_17.M5(), 0, 2, 0)), 0, 0, 0, v3_17.T5(), 7, 0);
        v14_3.startReplaceableGroup(-483455358);
        kotlin.jvm.functions.Function1 v4_14 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v9_3.getTop(), v28.getStart(), v14_3, 0);
        v14_3.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function1 v5_14 = ((androidx.compose.ui.unit.Density) v14_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        kotlin.jvm.functions.Function4 v8_10 = ((androidx.compose.ui.unit.LayoutDirection) v14_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v9_7 = ((androidx.compose.ui.platform.ViewConfiguration) v14_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.ScopeUpdateScope v13_6 = v27.getConstructor();
        com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseViewModel v1_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_17);
        if (v14_3.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v14_3.startReusableNode();
        if (!v14_3.getInserting()) {
            v14_3.useNode();
        } else {
            v14_3.createNode(v13_6);
        }
        v14_3.disableReusing();
        androidx.compose.runtime.ScopeUpdateScope v13_8 = androidx.compose.runtime.Updater.constructor-impl(v14_3);
        androidx.compose.runtime.Updater.set-impl(v13_8, v4_14, v27.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v13_8, v5_14, v27.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v13_8, v8_10, v27.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v13_8, v9_7, v27.getSetViewConfiguration());
        v14_3.enableReusing();
        v1_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v14_3)), v14_3, Integer.valueOf(0));
        v14_3.startReplaceableGroup(2058660585);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeTabRow(com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).r(), com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).p(), ((kotlin.jvm.functions.Function1) v24_1), v14_3, 392);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_30, v3_17.O0()), v14_3, 6);
        v14_3.startReplaceableGroup(1381951263);
        if ((com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).p() == com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c) && (com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).q())) {
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeInnerTabRow(com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).n(), ((kotlin.jvm.functions.Function1) v25_1), v14_3, 48);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_30, v3_17.D0()), v14_3, 6);
        }
        v14_3.endReplaceableGroup();
        if ((!com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).o()) || (!com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).k().isEmpty())) {
            if (!com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).k().isEmpty()) {
                v14_3.startReplaceableGroup(1381951825);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCardGrid(com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(v2_21).k(), v6_1, v7_0, v14_3, 440);
                v14_3.endReplaceableGroup();
            } else {
                v14_3.startReplaceableGroup(1381951778);
                com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmptyPlaceholder(v14_3, 0);
                v14_3.endReplaceableGroup();
            }
        } else {
            v14_3.startReplaceableGroup(1381951712);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.LoadingPlaceholder(v14_3, 0);
            v14_3.endReplaceableGroup();
        }
        v14_3.endReplaceableGroup();
        v14_3.endNode();
        v14_3.endReplaceableGroup();
        v14_3.endReplaceableGroup();
        v14_3.endReplaceableGroup();
        v14_3.endNode();
        v14_3.endReplaceableGroup();
        v14_3.endReplaceableGroup();
        v14_3.endReplaceableGroup();
        v14_3.endNode();
        v14_3.endReplaceableGroup();
        v14_3.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v13_9 = v14_3.endRestartGroup();
        if (v13_9 != null) {
            v13_9.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$HostingEmployeeChooseScreen$3(p38, p39, p40, p41, p42, p43, p44, p45, p47));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState HostingEmployeeChooseScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState) p0.getValue());
    }

    private static final void LoadingPlaceholder(androidx.compose.runtime.Composer p38, int p39)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$LoadingPlaceholder$2 v23_0;
        String v2_4 = p38.startRestartGroup(1262979898);
        if ((p39 == 0) && (v2_4.getSkipping())) {
            v2_4.skipToGroupEnd();
            v23_0 = v2_4;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1262979898, p39, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.LoadingPlaceholder (HostingEmployeeChooseScreen.kt:519)");
            }
            boolean v1_6 = androidx.compose.ui.Alignment.Companion.getCenter();
            int v3_5 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 200)));
            v2_4.startReplaceableGroup(733328855);
            boolean v1_7 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v1_6, 0, v2_4, 6);
            v2_4.startReplaceableGroup(-1323940314);
            long v4_11 = ((androidx.compose.ui.unit.Density) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_4 = ((androidx.compose.ui.unit.LayoutDirection) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v2_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_2 = v8_3.getConstructor();
            int v3_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_5);
            if (v2_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v2_4.startReusableNode();
            if (!v2_4.getInserting()) {
                v2_4.useNode();
            } else {
                v2_4.createNode(v9_2);
            }
            v2_4.disableReusing();
            int v9_3 = androidx.compose.runtime.Updater.constructor-impl(v2_4);
            androidx.compose.runtime.Updater.set-impl(v9_3, v1_7, v8_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_3, v4_11, v8_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_3, v6_4, v8_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_3, v7_2, v8_3.getSetViewConfiguration());
            v2_4.enableReusing();
            v3_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v2_4)), v2_4, Integer.valueOf(0));
            v2_4.startReplaceableGroup(2058660585);
            v23_0 = v2_4;
            androidx.compose.material3.TextKt.Text--4IGK_g("加载中…", 0, com.yunke.helper.compose.theme.AppColors.a.O(), com.yunke.helper.compose.theme.AppDimensions.a.B0(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, long v11, int v13, int v14, 0, 0, 0, 0, 0, int v21, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v23_0, 3462, 0, 65522);
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_4 = v23_0.endRestartGroup();
        if (v1_4) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$LoadingPlaceholder$2(p39));
            return;
        } else {
            return;
        }
    }

    private static final void UsingBadge(androidx.compose.ui.Modifier p48, androidx.compose.runtime.Composer p49, int p50, int p51)
    {
        long v7_0;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2 v6_0;
        boolean v3_4 = p49.startRestartGroup(-1678711159);
        int v4_4 = (p51 & 1);
        if (v4_4 == 0) {
            if ((p50 & 14) != 0) {
                v6_0 = p48;
                v7_0 = p50;
            } else {
                long v7_2;
                v6_0 = p48;
                if (!v3_4.changed(p48)) {
                    v7_2 = 2;
                } else {
                    v7_2 = 4;
                }
                v7_0 = (v7_2 | p50);
            }
        } else {
            v7_0 = (p50 | 6);
            v6_0 = p48;
        }
        if (((v7_0 & 11) == 2) && (v3_4.getSkipping())) {
            v3_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v24_1 = v3_4;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2 v2_9 = v6_0;
        } else {
            int v4_3;
            if (v4_4 == 0) {
                v4_3 = v6_0;
            } else {
                v4_3 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1678711159, p50, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.UsingBadge (HostingEmployeeChooseScreen.kt:455)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2 v2_12 = androidx.compose.ui.Alignment.Companion.getCenter();
            long v5_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2 v6_7 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_3, v5_4.o0()), com.yunke.helper.compose.theme.AppColors.a.r(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), 0, v5_4.l0(), 1, 0);
            v3_4.startReplaceableGroup(733328855);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2 v2_13 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_12, 0, v3_4, 6);
            v3_4.startReplaceableGroup(-1323940314);
            long v8_7 = ((androidx.compose.ui.unit.Density) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_5 = ((androidx.compose.ui.unit.LayoutDirection) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_5 = ((androidx.compose.ui.platform.ViewConfiguration) v3_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v12_2 = v11_1.getConstructor();
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2 v6_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_7);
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
            long v12_0 = androidx.compose.runtime.Updater.constructor-impl(v3_4);
            androidx.compose.runtime.Updater.set-impl(v12_0, v2_13, v11_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_0, v8_7, v11_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_0, v9_5, v11_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_0, v10_5, v11_1.getSetViewConfiguration());
            v3_4.enableReusing();
            v6_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v3_4)), v3_4, Integer.valueOf(0));
            v3_4.startReplaceableGroup(2058660585);
            v24_1 = v3_4;
            v2_9 = v4_3;
            androidx.compose.material3.TextKt.Text--4IGK_g("使用中", 0, androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v5_4.n0(), 0, 0, 0, 0, 0, 0, v5_4.k0(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v24_1, 3462, 6, 64498);
            v24_1.endReplaceableGroup();
            v24_1.endNode();
            v24_1.endReplaceableGroup();
            v24_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_2 = v24_1.endRestartGroup();
        if (v3_2) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt$UsingBadge$2(v2_9, p50, p51));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$CreateAction(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.CreateAction(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$EmployeeCard(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeUiModel p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, androidx.compose.ui.Modifier p3, androidx.compose.runtime.Composer p4, int p5, int p6)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCard(p0, p1, p2, p3, p4, p5, p6);
        return;
    }

    public static final synthetic void access$EmployeeCardGrid(java.util.List p0, kotlin.jvm.functions.Function1 p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCardGrid(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$EmployeeCardPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeCardPreview(p0, p1);
        return;
    }

    public static final synthetic void access$EmployeeInnerTabRow(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeInnerTabRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$EmployeeTabRow(java.util.List p0, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab p1, kotlin.jvm.functions.Function1 p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmployeeTabRow(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$EmptyPlaceholder(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EmptyPlaceholder(p0, p1);
        return;
    }

    public static final synthetic void access$EnableButton(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.EnableButton(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingEmployeeChoosePreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChoosePreview(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingEmployeeChooseUiState access$HostingEmployeeChooseScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.HostingEmployeeChooseScreen$lambda$0(p0);
    }

    public static final synthetic void access$LoadingPlaceholder(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.LoadingPlaceholder(p0, p1);
        return;
    }

    public static final synthetic void access$UsingBadge(androidx.compose.ui.Modifier p0, androidx.compose.runtime.Composer p1, int p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingEmployeeChooseScreenKt.UsingBadge(p0, p1, p2, p3);
        return;
    }
}
