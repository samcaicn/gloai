package com.yunke.helper.ui.newMain.aiHosting.components;
public final class HostingMultiOpenSheetKt {
    private static final String MULTI_OPEN_GROUP_TYPE = "aihosting_multiopen_group";
    private static final int MULTI_OPEN_SHEET_TOP_RESERVE = 90;

    public static final void HostingMultiOpenSheet(boolean p10, java.util.List p11, boolean p12, kotlin.jvm.functions.Function0 p13, kotlin.jvm.functions.Function2 p14, kotlin.jvm.functions.Function0 p15, kotlin.jvm.functions.Function0 p16, androidx.compose.runtime.Composer p17, int p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "groups");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "onDismiss");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "onToggleAccount");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "onUpdateClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "onSaveClick");
        androidx.compose.runtime.ScopeUpdateScope v9_0 = p17.startRestartGroup(282780006);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(282780006, p18, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheet (HostingMultiOpenSheet.kt:64)");
        }
        kotlin.jvm.functions.Function0 v6_1 = v9_0;
        com.yunke.helper.ui.newMain.aiHosting.components.HostingOverlayKt.HostingOverlay(p10, p13, 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v9_0, -1701854145, 1, new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$1(p13, p18, p12, p11, p14, p15, p16)), v6_1, (((p18 & 14) | 27648) | ((p18 >> 6) & 112)), 4);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v9_1 = v6_1.endRestartGroup();
        if (v9_1 != null) {
            v9_1.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheet$2(p10, p11, p12, p13, p14, p15, p16, p18));
            return;
        } else {
            return;
        }
    }

    private static final void HostingMultiOpenSheetPreview(androidx.compose.runtime.Composer p18, int p19)
    {
        androidx.compose.runtime.Composer v9 = p18.startRestartGroup(1495477278);
        if ((p19 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1495477278, p19, -1, "com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetPreview (HostingMultiOpenSheet.kt:379)");
            }
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.HostingMultiOpenSheet(1, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel[] {new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel("微信", 2131232177, 2, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel[] {new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(1, "用户名称", "", 1, 0, 0), new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(2, "用户名称", "", 0, 0, 0), new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(3, "未登录", "", 0, 1, 0)}))), new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel("小红书", 2131232181, 0, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel(-1, "暂无", "", 0, 3, 1)))})), 0, com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheetPreview$1.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheetPreview$2.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheetPreview$3.a, com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheetPreview$4.a, v9, 1797510);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_5 = v9.endRestartGroup();
        if (v1_5 != null) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$HostingMultiOpenSheetPreview$5(p19));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenAccountCard(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel p47, kotlin.jvm.functions.Function0 p48, androidx.compose.ui.Modifier p49, androidx.compose.runtime.Composer p50, int p51, int p52)
    {
        androidx.compose.ui.Modifier v3_0;
        com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel v1_0;
        androidx.compose.runtime.Composer v12_1 = p50.startRestartGroup(464514242);
        if ((p52 & 1) == 0) {
            if ((p51 & 14) != 0) {
                v1_0 = p47;
                v3_0 = p51;
            } else {
                androidx.compose.ui.Modifier v3_4;
                v1_0 = p47;
                if (!v12_1.changed(p47)) {
                    v3_4 = 2;
                } else {
                    v3_4 = 4;
                }
                v3_0 = (v3_4 | p51);
            }
        } else {
            v3_0 = (p51 | 6);
            v1_0 = p47;
        }
        if ((p52 & 2) == 0) {
            if ((p51 & 112) == 0) {
                String v5_17;
                if (!v12_1.changedInstance(p48)) {
                    v5_17 = 16;
                } else {
                    v5_17 = 32;
                }
                v3_0 |= v5_17;
            }
        } else {
            v3_0 |= 48;
        }
        int v6_21;
        String v5_22 = (p52 & 4);
        if (v5_22 == null) {
            if ((p51 & 896) != 0) {
                v6_21 = p49;
            } else {
                long v7_11;
                v6_21 = p49;
                if (!v12_1.changed(p49)) {
                    v7_11 = 128;
                } else {
                    v7_11 = 256;
                }
                v3_0 |= v7_11;
            }
        } else {
            v3_0 |= 384;
        }
        if (((v3_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_16 = v6_21;
        } else {
            androidx.compose.ui.Modifier v15;
            if (v5_22 == null) {
                v15 = v6_21;
            } else {
                v15 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(464514242, v3_0, -1, "com.yunke.helper.ui.newMain.aiHosting.components.MultiOpenAccountCard (HostingMultiOpenSheet.kt:316)");
            }
            androidx.compose.ui.Modifier v0_5 = androidx.compose.ui.Alignment.Companion;
            String v5_27 = v0_5.getCenterHorizontally();
            int v16_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.Modifier v3_20 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(v15, p48, v12_1, ((v3_0 & 112) | ((v3_0 >> 6) & 14))), 0, v16_3.C3(), 1, 0);
            v12_1.startReplaceableGroup(-483455358);
            String v5_28 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v5_27, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            long v7_18 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_0 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_0 = v10_0.getConstructor();
            androidx.compose.ui.Modifier v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_20);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v11_0);
            }
            v12_1.disableReusing();
            int v11_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v11_1, v5_28, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_1, v7_18, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_1, v8_0, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_1, v9_2, v10_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            v12_1.startReplaceableGroup(733328855);
            String v5_6 = androidx.compose.ui.Modifier.Companion;
            int v8_3 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v0_5.getTopStart(), 0, v12_1, 0);
            v12_1.startReplaceableGroup(-1323940314);
            int v6_2 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v9_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_4 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_3 = v10_0.getConstructor();
            long v14_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_6);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v13_3);
            }
            int v49_2;
            androidx.compose.ui.Modifier v0_1;
            long v31_0;
            v12_1.disableReusing();
            int v13_4 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v13_4, v8_3, v10_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_4, v6_2, v10_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_4, v9_5, v10_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_4, v11_4, v10_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v14_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            long v7_4 = 1065353216;
            if (kotlin.text.StringsKt.isBlank(v1_0.i())) {
                v0_1 = 0;
                v49_2 = v0_5;
                int v30_1 = v5_6;
                v12_1.startReplaceableGroup(1106320564);
                String v5_10 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231604, v12_1, 0);
                int v8_4 = v30_1;
                int v6_10 = androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v8_4, v16_3.D3());
                if (!v1_0.m()) {
                    v7_4 = v16_3.h4();
                }
                v31_0 = v8_4;
                androidx.compose.foundation.ImageKt.Image(v5_10, 0, androidx.compose.ui.draw.AlphaKt.alpha(v6_10, v7_4), 0, 0, 0, 0, v12_1, 56, 120);
                v12_1.endReplaceableGroup();
            } else {
                v12_1.startReplaceableGroup(1106320131);
                int v8_6 = v1_0.i();
                int v6_14 = v16_3.D3();
                int v10_3 = androidx.compose.ui.unit.Dp.constructor-impl(((float) 0));
                if (!v1_0.m()) {
                    v7_4 = v16_3.h4();
                }
                v49_2 = v0_5;
                int v30_3 = v5_6;
                v0_1 = 0;
                com.yunke.helper.compose.components.GlideCircleAvatarKt.GlideCircleAvatar-GQHYyFg(v8_6, v6_14, androidx.compose.ui.draw.AlphaKt.alpha(v5_6, v7_4), 2131231604, v10_3, 0, v12_1, 24624, 32);
                v12_1.endReplaceableGroup();
                v31_0 = v30_3;
            }
            androidx.compose.ui.Modifier v3_6;
            v12_1.startReplaceableGroup(-1464282611);
            if (!v1_0.m()) {
                v3_6 = v31_0;
            } else {
                long v7_7 = v31_0;
                v3_6 = v7_7;
                androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231298, v12_1, v0_1), "已选择", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v7_7, v49_2.getBottomEnd()), v16_3.J3()), 0, 0, 0, 0, v12_1, 56, 120);
            }
            int v6_18;
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_6, v16_3.E3()), v12_1, 6);
            String v5_21 = v1_0.j();
            if (!v1_0.m()) {
                v6_18 = com.yunke.helper.compose.theme.AppColors.a.c0();
            } else {
                v6_18 = com.yunke.helper.compose.theme.AppColors.a.O3();
            }
            androidx.compose.runtime.Composer v26_1 = v12_1;
            androidx.compose.ui.Modifier v0_2 = v15;
            androidx.compose.material3.TextKt.Text--4IGK_g(v5_21, 0, v6_18, v16_3.B3(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, int v24, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(v0_1), 0, 0, 0, 3932159, 0), v26_1, 3072, 3072, 57330);
            v12_1 = v26_1;
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_16 = v0_2;
        }
        int v6_22 = v12_1.endRestartGroup();
        if (v6_22 != 0) {
            v6_22.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$MultiOpenAccountCard$2(v1_0, p48, v3_16, p51, p52));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenCloseButton(androidx.compose.foundation.layout.BoxScope p11, kotlin.jvm.functions.Function0 p12, androidx.compose.runtime.Composer p13, int p14)
    {
        boolean v13_3;
        androidx.compose.runtime.Composer v8 = p13.startRestartGroup(809688868);
        if ((p14 & 14) != 0) {
            v13_3 = p14;
        } else {
            boolean v13_1;
            if (!v8.changed(p11)) {
                v13_1 = 2;
            } else {
                v13_1 = 4;
            }
            v13_3 = (v13_1 | p14);
        }
        if ((p14 & 112) == 0) {
            String v2_4;
            if (!v8.changedInstance(p12)) {
                v2_4 = 16;
            } else {
                v2_4 = 32;
            }
            v13_3 |= v2_4;
        }
        if (((v13_3 & 91) == 18) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(809688868, p14, -1, "com.yunke.helper.ui.newMain.aiHosting.components.MultiOpenCloseButton (HostingMultiOpenSheet.kt:204)");
            }
            v8.startReplaceableGroup(-492369756);
            boolean v13_15 = v8.rememberedValue();
            if (v13_15 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v8.updateRememberedValue(p12);
                v13_15 = p12;
            }
            v8.endReplaceableGroup();
            boolean v13_16 = ((kotlin.jvm.functions.Function0) v13_15);
            androidx.compose.runtime.SkippableUpdater v0_10 = androidx.compose.ui.Alignment.Companion;
            String v2_7 = v0_10.getCenter();
            androidx.compose.ui.Modifier v3_1 = androidx.compose.ui.Modifier.Companion;
            int v4_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            boolean v13_18 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4(p11.align(v3_1, v0_10.getTopStart()), androidx.compose.ui.unit.Dp.constructor-impl((v4_1.K3() - androidx.compose.ui.unit.Dp.constructor-impl((v4_1.e6() / ((float) 2))))), androidx.compose.ui.unit.Dp.constructor-impl((- androidx.compose.ui.unit.Dp.constructor-impl((v4_1.e6() / ((float) 2)))))), v4_1.e6()), v13_16, v8, 48);
            v8.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v0_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_7, 0, v8, 6);
            v8.startReplaceableGroup(-1323940314);
            String v2_11 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_0 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v7_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v9_0 = v7_0.getConstructor();
            boolean v13_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v13_18);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v9_0);
            }
            v8.disableReusing();
            int v9_1 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v9_1, v0_17, v7_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v2_11, v7_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_0, v7_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v7_0.getSetViewConfiguration());
            v8.enableReusing();
            v13_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231968, v8, 0), "关闭", androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_1, v4_1.c6()), 0, 0, 0, 0, v8, 440, 120);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v13_8 = v8.endRestartGroup();
        if (v13_8) {
            v13_8.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$MultiOpenCloseButton$2(p11, p12, p14));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenGroupSection(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel p70, kotlin.jvm.functions.Function2 p71, androidx.compose.runtime.Composer p72, int p73)
    {
        int v4_6;
        androidx.compose.runtime.Composer v7_2 = p72.startRestartGroup(525133616);
        if ((p73 & 14) != 0) {
            v4_6 = p73;
        } else {
            int v4_5;
            if (!v7_2.changed(p70)) {
                v4_5 = 2;
            } else {
                v4_5 = 4;
            }
            v4_6 = (v4_5 | p73);
        }
        if ((p73 & 112) == 0) {
            androidx.compose.ui.Modifier v5_8;
            if (!v7_2.changedInstance(p71)) {
                v5_8 = 16;
            } else {
                v5_8 = 32;
            }
            v4_6 |= v5_8;
        }
        if (((v4_6 & 91) == 18) && (v7_2.getSkipping())) {
            v7_2.skipToGroupEnd();
            int v3_1 = p70;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(525133616, p73, -1, "com.yunke.helper.ui.newMain.aiHosting.components.MultiOpenGroupSection (HostingMultiOpenSheet.kt:250)");
            }
            int v3_2 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v5_19 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_2, 0, 1, 0);
            v7_2.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v6_11 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            int v8_19 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_11.getTop(), v29.getStart(), v7_2, 0);
            v7_2.startReplaceableGroup(-1323940314);
            java.util.Iterator v11_13 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_12 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_8 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v30 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v4_52 = v30.getConstructor();
            androidx.compose.ui.Modifier v5_34 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_19);
            if (v7_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_2.startReusableNode();
            if (!v7_2.getInserting()) {
                v7_2.useNode();
            } else {
                v7_2.createNode(v4_52);
            }
            v7_2.disableReusing();
            int v4_53 = androidx.compose.runtime.Updater.constructor-impl(v7_2);
            androidx.compose.runtime.Updater.set-impl(v4_53, v8_19, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_53, v11_13, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_53, v12_12, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_53, v13_8, v30.getSetViewConfiguration());
            v7_2.enableReusing();
            v5_34.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
            v7_2.startReplaceableGroup(2058660585);
            int v4_3 = v29.getCenterVertically();
            v7_2.startReplaceableGroup(693286680);
            int v4_4 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v6_11.getStart(), v4_3, v7_2, 48);
            v7_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v6_3 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_5 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            java.util.Iterator v11_2 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_0 = v30.getConstructor();
            long v13_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_2);
            if (v7_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v7_2.startReusableNode();
            if (!v7_2.getInserting()) {
                v7_2.useNode();
            } else {
                v7_2.createNode(v12_0);
            }
            v7_2.disableReusing();
            int v12_1 = androidx.compose.runtime.Updater.constructor-impl(v7_2);
            androidx.compose.runtime.Updater.set-impl(v12_1, v4_4, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_1, v6_3, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_1, v8_5, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_1, v11_2, v30.getSetViewConfiguration());
            v7_2.enableReusing();
            v13_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
            v7_2.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v31 = com.yunke.helper.compose.theme.AppDimensions.a;
            java.util.Iterator v11_3 = v7_2;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p70.i(), v7_2, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_2, v31.N3()), 0, 0, 0, 0, v11_3, 440, 120);
            androidx.compose.runtime.Composer v7_1 = v11_3;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_2, v31.O3()), v7_1, 6);
            com.yunke.helper.compose.theme.AppColors v33 = com.yunke.helper.compose.theme.AppColors.a;
            int v25_1 = v7_1;
            androidx.compose.ui.text.font.FontWeight$Companion v34 = androidx.compose.ui.text.font.FontWeight.Companion;
            androidx.compose.material3.TextKt.Text--4IGK_g(p70.h(), 0, v33.O3(), v31.P3(), 0, v34.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25_1, 200064, 0, 65490);
            v7_2 = v25_1;
            v7_2.startReplaceableGroup(276672100);
            if (p70.j() > 0) {
                androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_2, v31.G3()), v7_2, 6);
                int v4_23 = v29.getCenter();
                androidx.compose.ui.Modifier v5_13 = androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v3_2, v31.F3()), v33.Y(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape());
                v7_2.startReplaceableGroup(733328855);
                int v4_24 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v4_23, 0, v7_2, 6);
                v7_2.startReplaceableGroup(-1323940314);
                int v8_11 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v9_3 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v10_7 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                java.util.Iterator v11_5 = v30.getConstructor();
                androidx.compose.ui.Modifier v5_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_13);
                if (v7_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v7_2.startReusableNode();
                if (!v7_2.getInserting()) {
                    v7_2.useNode();
                } else {
                    v7_2.createNode(v11_5);
                }
                v7_2.disableReusing();
                java.util.Iterator v11_6 = androidx.compose.runtime.Updater.constructor-impl(v7_2);
                androidx.compose.runtime.Updater.set-impl(v11_6, v4_24, v30.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v11_6, v8_11, v30.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v11_6, v9_3, v30.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v11_6, v10_7, v30.getSetViewConfiguration());
                v7_2.enableReusing();
                v5_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
                v7_2.startReplaceableGroup(2058660585);
                int v4_34 = String.valueOf(p70.j());
                int v25_2 = v7_2;
                androidx.compose.ui.Modifier v6_9 = v33.Z();
                int v8_14 = v31.H3();
                java.util.Iterator v11_7 = v34.getMedium();
                int v24_1 = new androidx.compose.ui.text.TextStyle;
                v24_1(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0);
                androidx.compose.material3.TextKt.Text--4IGK_g(v4_34, 0, v6_9, v8_14, 0, v11_7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v24_1, v25_2, 200064, 0, 65490);
                v7_2 = v25_2;
                v7_2.endReplaceableGroup();
                v7_2.endNode();
                v7_2.endReplaceableGroup();
                v7_2.endReplaceableGroup();
            }
            v7_2.endReplaceableGroup();
            v7_2.endReplaceableGroup();
            v7_2.endNode();
            v7_2.endReplaceableGroup();
            v7_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_2, v31.L3()), v7_2, 6);
            v7_2.startReplaceableGroup(-478390225);
            int v3_4 = 3;
            java.util.Iterator v2_5 = kotlin.collections.CollectionsKt.chunked(p70.g(), 3).iterator();
            while (v2_5.hasNext()) {
                int v10_10 = ((java.util.List) v2_5.next());
                int v4_42 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(androidx.compose.ui.Modifier.Companion, 0, 1, 0);
                v7_2.startReplaceableGroup(693286680);
                androidx.compose.ui.Modifier v5_22 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), androidx.compose.ui.Alignment.Companion.getTop(), v7_2, 0);
                v7_2.startReplaceableGroup(-1323940314);
                androidx.compose.ui.Modifier v6_16 = ((androidx.compose.ui.unit.Density) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
                int v8_18 = ((androidx.compose.ui.unit.LayoutDirection) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
                int v9_6 = ((androidx.compose.ui.platform.ViewConfiguration) v7_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
                int v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
                int v72_1 = v3_4;
                int v3_5 = v16_2.getConstructor();
                int v4_43 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_42);
                if (v7_2.getApplier() == null) {
                    androidx.compose.runtime.ComposablesKt.invalidApplier();
                }
                v7_2.startReusableNode();
                if (!v7_2.getInserting()) {
                    v7_2.useNode();
                } else {
                    v7_2.createNode(v3_5);
                }
                v7_2.disableReusing();
                int v3_6 = androidx.compose.runtime.Updater.constructor-impl(v7_2);
                androidx.compose.runtime.Updater.set-impl(v3_6, v5_22, v16_2.getSetMeasurePolicy());
                androidx.compose.runtime.Updater.set-impl(v3_6, v6_16, v16_2.getSetDensity());
                androidx.compose.runtime.Updater.set-impl(v3_6, v8_18, v16_2.getSetLayoutDirection());
                androidx.compose.runtime.Updater.set-impl(v3_6, v9_6, v16_2.getSetViewConfiguration());
                v7_2.enableReusing();
                v4_43.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v7_2)), v7_2, Integer.valueOf(0));
                v7_2.startReplaceableGroup(2058660585);
                androidx.compose.foundation.layout.RowScopeInstance v22_3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
                v7_2.startReplaceableGroup(1814227965);
                java.util.Iterator v11_10 = v10_10.iterator();
                while (v11_10.hasNext()) {
                    int v4_50 = ((com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel) v11_10.next());
                    v7_2.startReplaceableGroup(1157296644);
                    androidx.compose.ui.Modifier v5_29 = v7_2.changed(v4_50);
                    androidx.compose.ui.Modifier v6_17 = v7_2.rememberedValue();
                    if ((v5_29 != null) || (v6_17 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                        v6_17 = new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$MultiOpenGroupSection$1$2$1$1$onToggle$1$1(p71, p70, v4_50);
                        v7_2.updateRememberedValue(v6_17);
                    }
                    v7_2.endReplaceableGroup();
                    com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiOpenAccountCard(v4_50, ((kotlin.jvm.functions.Function0) v6_17), androidx.compose.foundation.layout.RowScope.weight$default(v22_3, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v7_2, 0, 0);
                }
                v7_2.endReplaceableGroup();
                v7_2.startReplaceableGroup(276673877);
                int v4_48 = (3 - v10_10.size());
                int v10_12 = 0;
                while (v10_12 < v4_48) {
                    androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.RowScope.weight$default(v22_3, androidx.compose.ui.Modifier.Companion, 1065353216, 0, 2, 0), v7_2, 0);
                    v10_12++;
                }
                v7_2.endReplaceableGroup();
                v7_2.endReplaceableGroup();
                v7_2.endNode();
                v7_2.endReplaceableGroup();
                v7_2.endReplaceableGroup();
                v3_4 = v72_1;
            }
            v3_1 = p70;
            v7_2.endReplaceableGroup();
            v7_2.endReplaceableGroup();
            v7_2.endNode();
            v7_2.endReplaceableGroup();
            v7_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_3 = v7_2.endRestartGroup();
        if (v0_3) {
            v0_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$MultiOpenGroupSection$2(v3_1, p71, p73));
            return;
        } else {
            return;
        }
    }

    private static final void MultiOpenSheetHeader(androidx.compose.runtime.Composer p44, int p45)
    {
        androidx.compose.runtime.Composer v23_0;
        int v9_1 = p44.startRestartGroup(1985387367);
        if ((p45 == 0) && (v9_1.getSkipping())) {
            v9_1.skipToGroupEnd();
            v23_0 = v9_1;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1985387367, p45, -1, "com.yunke.helper.ui.newMain.aiHosting.components.MultiOpenSheetHeader (HostingMultiOpenSheet.kt:169)");
            }
            int v10_2 = androidx.compose.ui.Modifier.Companion;
            boolean v1_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            String v2_14 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v10_2, 0, 1, 0), v1_2.f4(), 0, 0, 0, 14, 0);
            v9_1.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v3_14 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v5_3 = androidx.compose.ui.Alignment.Companion;
            long v4_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v3_14.getTop(), v5_3.getStart(), v9_1, 0);
            v9_1.startReplaceableGroup(-1323940314);
            int v8_9 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v11_10 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            float v12_6 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v17_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v13_5 = v17_3.getConstructor();
            String v2_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_14);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v13_5);
            }
            v9_1.disableReusing();
            int v13_6 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v13_6, v4_9, v17_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_6, v8_9, v17_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_6, v11_10, v17_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_6, v12_6, v17_3.getSetViewConfiguration());
            v9_1.enableReusing();
            v2_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            long v4_0 = v5_3.getCenterVertically();
            int v5_0 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v10_2, 0, v1_2.g4(), 0, 0, 13, 0);
            float v12_1 = v10_2;
            v9_1.startReplaceableGroup(693286680);
            androidx.compose.ui.Modifier v3_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v3_14.getStart(), v4_0, v9_1, 48);
            v9_1.startReplaceableGroup(-1323940314);
            long v4_3 = ((androidx.compose.ui.unit.Density) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) v9_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_0 = v17_3.getConstructor();
            int v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_0);
            if (v9_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9_1.startReusableNode();
            if (!v9_1.getInserting()) {
                v9_1.useNode();
            } else {
                v9_1.createNode(v10_0);
            }
            v9_1.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v9_1);
            androidx.compose.runtime.Updater.set-impl(v10_1, v3_1, v17_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v4_3, v17_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_2, v17_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_4, v17_3.getSetViewConfiguration());
            v9_1.enableReusing();
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_1)), v9_1, Integer.valueOf(0));
            v9_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231299, v9_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v12_1, v1_2.e4(), v1_2.d4()), 0, 0, 0, 0, v9_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v12_1, v1_2.V3()), v9_1, 6);
            com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiSelectTag(v9_1, 0);
            v9_1.endReplaceableGroup();
            v9_1.endNode();
            v9_1.endReplaceableGroup();
            v9_1.endReplaceableGroup();
            v23_0 = v9_1;
            androidx.compose.material3.TextKt.Text--4IGK_g("开启后数智员工将自动对多开App执行托管任务", androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v12_1, 0, v1_2.U3(), 0, 0, 13, 0), com.yunke.helper.compose.theme.AppColors.a.a0(), v1_2.T3(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, int v21, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v23_0, 3510, 0, 65520);
            v23_0.endReplaceableGroup();
            v23_0.endNode();
            v23_0.endReplaceableGroup();
            v23_0.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_5 = v23_0.endRestartGroup();
        if (v1_5) {
            v1_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$MultiOpenSheetHeader$2(p45));
            return;
        } else {
            return;
        }
    }

    private static final void MultiSelectTag(androidx.compose.runtime.Composer p56, int p57)
    {
        androidx.compose.runtime.Composer v23 = p56.startRestartGroup(54275659);
        if ((p57 == 0) && (v23.getSkipping())) {
            v23.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(54275659, p57, -1, "com.yunke.helper.ui.newMain.aiHosting.components.MultiSelectTag (HostingMultiOpenSheet.kt:229)");
            }
            androidx.compose.runtime.ScopeUpdateScope v1_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v6 = v1_1.a4();
            androidx.compose.ui.text.TextStyle v22 = new androidx.compose.ui.text.TextStyle;
            v22(com.yunke.helper.ui.newMain.aiHosting.components.HostingBrandGradientKt.getHostingBrandGradientBrush(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505854, 0);
            androidx.compose.material3.TextKt.Text--4IGK_g("支持多选", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.ui.Modifier.Companion, v1_1.Z3(), com.yunke.helper.compose.theme.AppColors.a.b0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v1_1.Y3())), v1_1.W3(), v1_1.X3()), 0, v6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v22, v23, 3078, 0, 65524);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v1_4 = v23.endRestartGroup();
        if (v1_4 != null) {
            v1_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt$MultiSelectTag$1(p57));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingMultiOpenSheetPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.HostingMultiOpenSheetPreview(p0, p1);
        return;
    }

    public static final synthetic void access$MultiOpenAccountCard(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenAccountUiModel p0, kotlin.jvm.functions.Function0 p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiOpenAccountCard(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$MultiOpenCloseButton(androidx.compose.foundation.layout.BoxScope p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiOpenCloseButton(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MultiOpenGroupSection(com.yunke.helper.ui.newMain.aiHosting.model.MultiOpenGroupUiModel p0, kotlin.jvm.functions.Function2 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiOpenGroupSection(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$MultiOpenSheetHeader(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiOpenSheetHeader(p0, p1);
        return;
    }

    public static final synthetic void access$MultiSelectTag(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.components.HostingMultiOpenSheetKt.MultiSelectTag(p0, p1);
        return;
    }
}
