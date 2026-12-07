package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingNonVipScreenKt {
    private static final androidx.compose.ui.graphics.Brush HostingNonVipBenefitCardBrush;
    private static final androidx.compose.ui.graphics.Brush HostingNonVipItemTitleBrush;
    private static final androidx.compose.ui.graphics.Brush HostingNonVipOpenCardBrush;

    static HostingNonVipScreenKt()
    {
        androidx.compose.ui.graphics.Brush v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        com.yunke.helper.compose.theme.AppColors v7 = com.yunke.helper.compose.theme.AppColors.a;
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipItemTitleBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.i0()), androidx.compose.ui.graphics.Color.box-impl(v7.h0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipBenefitCardBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.j0()), androidx.compose.ui.graphics.Color.box-impl(v7.f0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipOpenCardBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7.k0()), androidx.compose.ui.graphics.Color.box-impl(v7.f0())})), 0, 0, 0, 14, 0);
        return;
    }

    private static final void HostingNonVipBenefitCard(androidx.compose.ui.Modifier p64, androidx.compose.runtime.Composer p65, int p66, int p67)
    {
        androidx.compose.ui.Modifier v4_0;
        androidx.compose.ui.platform.ViewConfiguration v5_0;
        androidx.compose.runtime.Composer v10_1 = p65.startRestartGroup(-94590080);
        int v3_16 = (p67 & 1);
        if (v3_16 == 0) {
            if ((p66 & 14) != 0) {
                v4_0 = p64;
                v5_0 = p66;
            } else {
                androidx.compose.ui.platform.ViewConfiguration v5_7;
                v4_0 = p64;
                if (!v10_1.changed(p64)) {
                    v5_7 = 2;
                } else {
                    v5_7 = 4;
                }
                v5_0 = (v5_7 | p66);
            }
        } else {
            v5_0 = (p66 | 6);
            v4_0 = p64;
        }
        if (((v5_0 & 11) == 2) && (v10_1.getSkipping())) {
            v10_1.skipToGroupEnd();
        } else {
            int v14_0;
            if (v3_16 == 0) {
                v14_0 = v4_0;
            } else {
                v14_0 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-94590080, p66, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipBenefitCard (HostingNonVipScreen.kt:138)");
            }
            int v2_7 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.runtime.Composer v6_9 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v2_7.y4());
            int v3_18 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v14_0, 0, 1, 0), v2_7.x4(), 0, 2, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipBenefitCardBrush, v6_9, 0, 4, 0), v2_7.z4(), com.yunke.helper.compose.theme.AppColors.a.g0(), v6_9);
            v10_1.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v28 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.platform.ViewConfiguration v5_19 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v28.getTop(), v29.getStart(), v10_1, 0);
            v10_1.startReplaceableGroup(-1323940314);
            int v8_13 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v9_12 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_9 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v30 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.Modifier v4_21 = v30.getConstructor();
            int v3_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_18);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v4_21);
            }
            v10_1.disableReusing();
            androidx.compose.ui.Modifier v4_1 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v4_1, v5_19, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v4_1, v8_13, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v4_1, v9_12, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v4_1, v12_9, v30.getSetViewConfiguration());
            v10_1.enableReusing();
            v3_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            long v16_1 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.ui.Modifier v4_4 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v16_1, v2_7.s4(), v2_7.t4(), 0, 0, 12, 0);
            androidx.compose.ui.platform.ViewConfiguration v5_6 = v16_1;
            int v8_0 = v29.getCenterVertically();
            v10_1.startReplaceableGroup(693286680);
            int v8_1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v28.getStart(), v8_0, v10_1, 48);
            v10_1.startReplaceableGroup(-1323940314);
            int v9_4 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_4 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v6_0 = v30.getConstructor();
            androidx.compose.ui.Modifier v4_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_4);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v6_0);
            }
            v10_1.disableReusing();
            androidx.compose.runtime.Composer v6_1 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v6_1, v8_1, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v9_4, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v11_4, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v12_2, v30.getSetViewConfiguration());
            v10_1.enableReusing();
            v4_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier$Companion v13_1 = v5_6;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231301, v10_1, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v5_6, v2_7.r4(), v2_7.Y4()), 0, 0, 0, 0, v10_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v13_1, v2_7.q4()), v10_1, 6);
            androidx.compose.runtime.Composer v24 = v10_1;
            androidx.compose.ui.Modifier v35 = v14_0;
            com.yunke.helper.compose.theme.AppDimensions v64_1 = v2_7;
            androidx.compose.ui.Modifier$Companion v63 = v13_1;
            androidx.compose.material.TextKt.Text--4IGK_g("升级旗舰版能获得什么", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeTitleBrush(), 0, v2_7.a5(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v2_7.Z4(), 0, 0, 0, 0, 0, 0, 33292282, 0), v24, 6, 0, 65534);
            v10_1 = v24;
            v10_1.endReplaceableGroup();
            v10_1.endNode();
            v10_1.endReplaceableGroup();
            v10_1.endReplaceableGroup();
            androidx.compose.ui.Modifier$Companion v13_2 = v63;
            boolean v0_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v13_2, v64_1.L4(), 0, 2, 0);
            v10_1.startReplaceableGroup(-483455358);
            String v1_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v28.getTop(), v29.getStart(), v10_1, 0);
            v10_1.startReplaceableGroup(-1323940314);
            int v2_6 = ((androidx.compose.ui.unit.Density) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v4_14 = ((androidx.compose.ui.unit.LayoutDirection) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_15 = ((androidx.compose.ui.platform.ViewConfiguration) v10_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v6_7 = v30.getConstructor();
            boolean v0_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_2);
            if (v10_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10_1.startReusableNode();
            if (!v10_1.getInserting()) {
                v10_1.useNode();
            } else {
                v10_1.createNode(v6_7);
            }
            v10_1.disableReusing();
            androidx.compose.runtime.Composer v6_8 = androidx.compose.runtime.Updater.constructor-impl(v10_1);
            androidx.compose.runtime.Updater.set-impl(v6_8, v1_3, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_8, v2_6, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_8, v4_14, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_8, v5_15, v30.getSetViewConfiguration());
            v10_1.enableReusing();
            v0_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_1)), v10_1, Integer.valueOf(0));
            v10_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13_2, v64_1.K4()), v10_1, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipInnerCard(2131231303, "自动对话・多平台智能接待", "一个人手里多个微信号，客户消息再多也接得住；按设定角色与对话上下文回复，私聊、群聊都接。", v10_1, 432);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13_2, v64_1.J4()), v10_1, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipInnerCard(2131231302, "自动化执行・全流程自动化运营", "边和客户对话，边把对话外的活做掉：SOP 营销、加客户微信并首次打招呼、 朋友圈维护、活动宣发等按优先级自动执行。", v10_1, 432);
            v10_1.endReplaceableGroup();
            v10_1.endNode();
            v10_1.endReplaceableGroup();
            v10_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v13_2, v64_1.M4()), v10_1, 6);
            v10_1.endReplaceableGroup();
            v10_1.endNode();
            v10_1.endReplaceableGroup();
            v10_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v4_0 = v35;
        }
        boolean v0_13 = v10_1.endRestartGroup();
        if (v0_13) {
            v0_13.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipBenefitCard$2(v4_0, p66, p67));
            return;
        } else {
            return;
        }
    }

    private static final void HostingNonVipHowCard(androidx.compose.runtime.Composer p65, int p66)
    {
        androidx.compose.runtime.Composer v5_2 = p65.startRestartGroup(-408531088);
        if ((p66 == 0) && (v5_2.getSkipping())) {
            v5_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-408531088, p66, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipHowCard (HostingNonVipScreen.kt:307)");
            }
            androidx.compose.ui.Modifier v1_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v8_0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v1_1.y4());
            int v2_6 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppColors v27 = com.yunke.helper.compose.theme.AppColors.a;
            int v6_17 = androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_6, 0, 1, 0), v1_1.x4(), 0, 2, 0), com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipOpenCardBrush, v8_0, 0, 4, 0), v1_1.z4(), v27.g0(), v8_0);
            v5_2.startReplaceableGroup(-483455358);
            androidx.compose.foundation.layout.Arrangement v28 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            androidx.compose.ui.Alignment$Companion v29 = androidx.compose.ui.Alignment.Companion;
            int v7_24 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v28.getTop(), v29.getStart(), v5_2, 0);
            v5_2.startReplaceableGroup(-1323940314);
            int v10_17 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_15 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v14_6 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v30 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_8 = v30.getConstructor();
            int v6_19 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_17);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v15_8);
            }
            v5_2.disableReusing();
            int v15_9 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v15_9, v7_24, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_9, v10_17, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_9, v11_15, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_9, v14_6, v30.getSetViewConfiguration());
            v5_2.enableReusing();
            v6_19.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.RowScopeInstance v9_0 = v2_6;
            int v10_1 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v9_0, v1_1.H4(), v1_1.t4(), 0, 0, 12, 0);
            int v12_1 = v9_0;
            androidx.compose.foundation.layout.RowScopeInstance v9_1 = v29.getCenterVertically();
            v5_2.startReplaceableGroup(693286680);
            androidx.compose.foundation.layout.RowScopeInstance v9_2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v28.getStart(), v9_1, v5_2, 48);
            v5_2.startReplaceableGroup(-1323940314);
            int v11_4 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v15_3 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.Modifier v4_2 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v6_0 = v30.getConstructor();
            int v10_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v10_1);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v6_0);
            }
            v5_2.disableReusing();
            int v6_1 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v6_1, v9_2, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v6_1, v11_4, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v6_1, v15_3, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v6_1, v4_2, v30.getSetViewConfiguration());
            v5_2.enableReusing();
            v10_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            int v19 = -1323940314;
            androidx.compose.foundation.layout.RowScopeInstance v9_3 = v5_2;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231304, v5_2, 0), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v12_1, v1_1.Y4()), 0, 0, 0, 0, v9_3, 440, 120);
            androidx.compose.runtime.Composer v5_1 = v9_3;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v12_1, v1_1.G4()), v5_1, 6);
            androidx.compose.runtime.Composer v23_1 = v5_1;
            int v36 = 693286680;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipHowCard$2 v65_1 = v1_1;
            androidx.compose.ui.Modifier v1_2 = v12_1;
            androidx.compose.material.TextKt.Text--4IGK_g("如何开通", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeTitleBrush(), 0, v1_1.a5(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v1_1.Z4(), 0, 0, 0, 0, 0, 0, 33292282, 0), v23_1, 6, 0, 65534);
            v5_2 = v23_1;
            v5_2.endReplaceableGroup();
            v5_2.endNode();
            v5_2.endReplaceableGroup();
            v5_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_2, v65_1.U4()), v5_2, 6);
            int v2_14 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_2, v65_1.L4(), 0, 2, 0), v27.g0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v65_1.P4())), 0, v65_1.W4(), 0, v65_1.V4(), 5, 0);
            v5_2.startReplaceableGroup(733328855);
            String v3_12 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v29.getTopStart(), 0, v5_2, 0);
            v5_2.startReplaceableGroup(-1323940314);
            int v7_14 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.foundation.layout.RowScopeInstance v9_10 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_10 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_10 = v30.getConstructor();
            int v2_15 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_14);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v11_10);
            }
            v5_2.disableReusing();
            int v11_11 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v11_11, v3_12, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_11, v7_14, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_11, v9_10, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_11, v10_10, v30.getSetViewConfiguration());
            v5_2.enableReusing();
            v2_15.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            int v2_17 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_2, 0, 1, 0);
            String v3_19 = v29.getTop();
            v5_2.startReplaceableGroup(693286680);
            String v3_20 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v28.getStart(), v3_19, v5_2, 48);
            v5_2.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v4_14 = ((androidx.compose.ui.unit.Density) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_16 = ((androidx.compose.ui.unit.LayoutDirection) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_20 = ((androidx.compose.ui.platform.ViewConfiguration) v5_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.foundation.layout.RowScopeInstance v9_12 = v30.getConstructor();
            int v2_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_17);
            if (v5_2.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v5_2.startReusableNode();
            if (!v5_2.getInserting()) {
                v5_2.useNode();
            } else {
                v5_2.createNode(v9_12);
            }
            v5_2.disableReusing();
            androidx.compose.foundation.layout.RowScopeInstance v9_13 = androidx.compose.runtime.Updater.constructor-impl(v5_2);
            androidx.compose.runtime.Updater.set-impl(v9_13, v3_20, v30.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_13, v4_14, v30.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_13, v6_16, v30.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_13, v7_20, v30.getSetViewConfiguration());
            v5_2.enableReusing();
            v2_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v5_2)), v5_2, Integer.valueOf(0));
            v5_2.startReplaceableGroup(2058660585);
            int v10_14 = v1_2;
            androidx.compose.foundation.layout.RowScopeInstance v9_14 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStep(2131231308, "联系销售\n购买旗舰版", androidx.compose.foundation.layout.RowScope.weight$default(v9_14, v10_14, 1065353216, 0, 2, 0), v5_2, 48, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStepArrow(v5_2, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStep(2131231305, "由企业管理员\n统一开通", androidx.compose.foundation.layout.RowScope.weight$default(v9_14, v10_14, 1065353216, 0, 2, 0), v5_2, 48, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStepArrow(v5_2, 0);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStep(2131231307, "员工无需单独\n操作", androidx.compose.foundation.layout.RowScope.weight$default(v9_14, v10_14, 1065353216, 0, 2, 0), v5_2, 48, 0);
            v5_2.endReplaceableGroup();
            v5_2.endNode();
            v5_2.endReplaceableGroup();
            v5_2.endReplaceableGroup();
            v5_2.endReplaceableGroup();
            v5_2.endNode();
            v5_2.endReplaceableGroup();
            v5_2.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v10_14, v65_1.w4()), v5_2, 6);
            v5_2.endReplaceableGroup();
            v5_2.endNode();
            v5_2.endReplaceableGroup();
            v5_2.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_3 = v5_2.endRestartGroup();
        if (v0_3) {
            v0_3.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipHowCard$2(p66));
            return;
        } else {
            return;
        }
    }

    private static final void HostingNonVipInnerCard(int p60, String p61, String p62, androidx.compose.runtime.Composer p63, int p64)
    {
        long v5_0;
        androidx.compose.runtime.Composer v12_1 = p63.startRestartGroup(1884619933);
        if ((p64 & 14) != 0) {
            v5_0 = p64;
        } else {
            long v5_3;
            if (!v12_1.changed(p60)) {
                v5_3 = 2;
            } else {
                v5_3 = 4;
            }
            v5_0 = (v5_3 | p64);
        }
        if ((p64 & 112) == 0) {
            int v6_12;
            if (!v12_1.changed(p61)) {
                v6_12 = 16;
            } else {
                v6_12 = 32;
            }
            v5_0 |= v6_12;
        }
        if ((p64 & 896) == 0) {
            int v6_22;
            if (!v12_1.changed(p62)) {
                v6_22 = 128;
            } else {
                v6_22 = 256;
            }
            v5_0 |= v6_22;
        }
        String v3_3;
        int v15 = v5_0;
        if (((v15 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            v3_3 = p62;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1884619933, v15, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipInnerCard (HostingNonVipScreen.kt:200)");
            }
            int v4_2 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v26 = com.yunke.helper.compose.theme.AppDimensions.a;
            long v5_36 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v4_2, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.g0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v26.P4())), v26.N4(), v26.O4(), v26.N4(), v26.M4());
            v12_1.startReplaceableGroup(693286680);
            int v7_6 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v9_8 = androidx.compose.ui.Alignment.Companion;
            int v8_21 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_6.getStart(), v9_8.getTop(), v12_1, 0);
            v12_1.startReplaceableGroup(-1323940314);
            int v13_11 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v14_6 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_1 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_0 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_0 = v16_0.getConstructor();
            long v5_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_36);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v10_0);
            }
            v12_1.disableReusing();
            int v10_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v10_1, v8_21, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_1, v13_11, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_1, v14_6, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_1, v6_1, v16_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v5_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            v12_1.startReplaceableGroup(-483455358);
            int v6_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v7_6.getTop(), v9_8.getStart(), v12_1, 0);
            v12_1.startReplaceableGroup(-1323940314);
            int v8_8 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_5 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_3 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_0 = v16_0.getConstructor();
            long v14_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_2);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v13_0);
            }
            v12_1.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v13_1, v6_6, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v8_8, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_5, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_3, v16_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v14_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            long v5_12 = v9_8.getCenterVertically();
            v12_1.startReplaceableGroup(693286680);
            long v5_13 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v7_6.getStart(), v5_12, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            int v6_15 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_12 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_2 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_6 = v16_0.getConstructor();
            int v11_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_2);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v10_6);
            }
            v12_1.disableReusing();
            int v10_7 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v10_7, v5_13, v16_0.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_7, v6_15, v16_0.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_7, v8_12, v16_0.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_7, v9_2, v16_0.getSetViewConfiguration());
            v12_1.enableReusing();
            v11_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p60, v12_1, (v15 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v4_2, v26.A4()), 0, 0, 0, 0, v12_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v4_2, v26.B4()), v12_1, 6);
            int v22_0 = v12_1;
            int v30_1 = v15;
            boolean v0_1 = v4_2;
            androidx.compose.material.TextKt.Text--4IGK_g(p61, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipItemTitleBrush, 0, v26.a5(), androidx.compose.ui.text.font.FontWeight.Companion.getSemiBold(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v26.Z4(), 0, 0, 0, 0, 0, 0, 33292274, 0), v22_0, ((v15 >> 3) & 14), 0, 65534);
            v12_1 = v22_0;
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_1, v26.X4()), v12_1, 6);
            v3_3 = p62;
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipJustifiedBody(p62, androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v0_1, androidx.compose.ui.unit.Dp.constructor-impl((v26.A4() + v26.B4())), 0, 0, 0, 14, 0), v12_1, (((v30_1 >> 6) & 14) | 48), 0);
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            v12_1.endNode();
            v12_1.endReplaceableGroup();
            v12_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_4 = v12_1.endRestartGroup();
        if (v0_4) {
            v0_4.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipInnerCard$2(p60, p61, v3_3, p64));
            return;
        } else {
            return;
        }
    }

    private static final void HostingNonVipJustifiedBody(String p7, androidx.compose.ui.Modifier p8, androidx.compose.runtime.Composer p9, int p10, int p11)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2;
        androidx.compose.runtime.Composer v4 = p9.startRestartGroup(816499611);
        if ((p11 & 1) == 0) {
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
        } else {
            v9_2 = (p10 | 6);
        }
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$1 v1_0 = (p11 & 2);
        if (v1_0 == null) {
            if ((p10 & 112) == 0) {
                androidx.compose.ui.Modifier$Companion v2_2;
                if (!v4.changed(p8)) {
                    v2_2 = 16;
                } else {
                    v2_2 = 32;
                }
                v9_2 |= v2_2;
            }
        } else {
            v9_2 |= 48;
        }
        if (((v9_2 & 91) == 18) && (v4.getSkipping())) {
            v4.skipToGroupEnd();
        } else {
            if (v1_0 != null) {
                p8 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(816499611, v9_2, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipJustifiedBody (HostingNonVipScreen.kt:261)");
            }
            v4.startReplaceableGroup(1157296644);
            androidx.compose.ui.Modifier$Companion v8_4 = v4.changed(p7);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$2$1 v0_1 = v4.rememberedValue();
            if ((v8_4 != null) || (v0_1 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v0_1 = new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$2$1(p7);
                v4.updateRememberedValue(v0_1);
            }
            v4.endReplaceableGroup();
            androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$1.a, p8, ((kotlin.jvm.functions.Function1) v0_1), v4, ((v9_2 & 112) | 6), 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v9_5 = v4.endRestartGroup();
        if (v9_5 != null) {
            v9_5.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipJustifiedBody$3(p7, p8, p10, p11));
            return;
        } else {
            return;
        }
    }

    public static final void HostingNonVipScreen(androidx.compose.runtime.Composer p28, int p29)
    {
        androidx.compose.runtime.Composer v9 = p28.startRestartGroup(-1430356660);
        if ((p29 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1430356660, p29, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreen (HostingNonVipScreen.kt:80)");
            }
            boolean v1_1 = androidx.compose.ui.Modifier.Companion;
            float v2_16 = androidx.compose.foundation.BackgroundKt.background-bw27NRU$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_1, 0, 1, 0), com.yunke.helper.compose.theme.AppColors.a.u(), 0, 2, 0);
            v9.startReplaceableGroup(733328855);
            int v15_3 = androidx.compose.ui.Alignment.Companion;
            int v3_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v15_3.getTopStart(), 0, v9, 0);
            v9.startReplaceableGroup(-1323940314);
            androidx.compose.ui.layout.ContentScale v6_11 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v7_12 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_12 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_6 = v16_1.getConstructor();
            float v2_17 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_16);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v10_6);
            }
            v9.disableReusing();
            int v10_7 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v10_7, v3_8, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_7, v6_11, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_7, v7_12, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_7, v8_12, v16_1.getSetViewConfiguration());
            v9.enableReusing();
            v2_17.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            androidx.compose.ui.layout.ContentScale$Companion v17 = androidx.compose.ui.layout.ContentScale.Companion;
            androidx.compose.ui.Alignment$Companion v28_1 = v15_3;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230861, v9, 0), 0, androidx.compose.foundation.layout.AspectRatioKt.aspectRatio$default(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v1_1, 0, 1, 0), 1055683589, 0, 2, 0), v15_3.getTopStart(), v17.getFillBounds(), 0, 0, v9, 28088, 96);
            float v2_4 = androidx.compose.foundation.ScrollKt.verticalScroll$default(com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_1, 0, 1, 0), v9, 6), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v9, 0, 1), 0, 0, 0, 14, 0);
            v9.startReplaceableGroup(-483455358);
            androidx.compose.ui.Modifier v4_4 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v28_1.getStart(), v9, 0);
            v9.startReplaceableGroup(-1323940314);
            int v5_4 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.layout.ContentScale v6_5 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_5 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_4 = v16_1.getConstructor();
            float v2_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_4);
            if (v9.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v9.startReusableNode();
            if (!v9.getInserting()) {
                v9.useNode();
            } else {
                v9.createNode(v8_4);
            }
            v9.disableReusing();
            int v8_5 = androidx.compose.runtime.Updater.constructor-impl(v9);
            androidx.compose.runtime.Updater.set-impl(v8_5, v4_4, v16_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_5, v5_4, v16_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_5, v6_5, v16_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_5, v7_5, v16_1.getSetViewConfiguration());
            v9.enableReusing();
            v2_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.theme.AppDimensions v18 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v10_4 = v1_1;
            androidx.compose.runtime.ScopeUpdateScope v12_2 = v10_4;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230867, v9, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v10_4, v18.D4(), v18.E4(), 0, 0, 12, 0), v18.F4(), v18.C4()), 0, v17.getFillBounds(), 0, 0, v9, 25016, 104);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipBenefitCard(androidx.compose.foundation.layout.OffsetKt.offset-VpY3zN4$default(v12_2, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) -9)), 1, 0), v9, 6, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_2, v18.Q4()), v9, 6);
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipHowCard(v9, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v12_2, v18.Bf()), v9, 6);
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
        boolean v1_9 = v9.endRestartGroup();
        if (v1_9) {
            v1_9.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipScreen$2(p29));
            return;
        } else {
            return;
        }
    }

    private static final void HostingNonVipScreenPreview(androidx.compose.runtime.Composer p3, int p4)
    {
        androidx.compose.runtime.ScopeUpdateScope v3_1 = p3.startRestartGroup(-1308190028);
        if ((p4 == 0) && (v3_1.getSkipping())) {
            v3_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1308190028, p4, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenPreview (HostingNonVipScreen.kt:44)");
            }
            com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipScreen(v3_1, 0);
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        androidx.compose.runtime.ScopeUpdateScope v3_2 = v3_1.endRestartGroup();
        if (v3_2 != null) {
            v3_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipScreenPreview$1(p4));
            return;
        } else {
            return;
        }
    }

    private static final void HostingNonVipStep(int p63, String p64, androidx.compose.ui.Modifier p65, androidx.compose.runtime.Composer p66, int p67, int p68)
    {
        String v2_0;
        int v12_1 = p66.startRestartGroup(-1939164575);
        if ((p68 & 1) == 0) {
            if ((p67 & 14) != 0) {
                v2_0 = p67;
            } else {
                String v2_2;
                if (!v12_1.changed(p63)) {
                    v2_2 = 2;
                } else {
                    v2_2 = 4;
                }
                v2_0 = (v2_2 | p67);
            }
        } else {
            v2_0 = (p67 | 6);
        }
        androidx.compose.ui.Modifier v3_2;
        if ((p68 & 2) == 0) {
            if ((p67 & 112) != 0) {
                v3_2 = p64;
            } else {
                androidx.compose.ui.Modifier v5_8;
                v3_2 = p64;
                if (!v12_1.changed(p64)) {
                    v5_8 = 16;
                } else {
                    v5_8 = 32;
                }
                v2_0 |= v5_8;
            }
        } else {
            v2_0 |= 48;
        }
        int v6_4;
        androidx.compose.ui.Modifier v5_9 = (p68 & 4);
        if (v5_9 == null) {
            if ((p67 & 896) != 0) {
                v6_4 = p65;
            } else {
                long v7_3;
                v6_4 = p65;
                if (!v12_1.changed(p65)) {
                    v7_3 = 128;
                } else {
                    v7_3 = 256;
                }
                v2_0 |= v7_3;
            }
        } else {
            v2_0 |= 384;
        }
        if (((v2_0 & 731) == 146) && (v12_1.getSkipping())) {
            v12_1.skipToGroupEnd();
            androidx.compose.ui.Modifier v3_3 = v6_4;
            androidx.compose.runtime.Composer v26 = v12_1;
        } else {
            androidx.compose.ui.Modifier v30;
            if (v5_9 == null) {
                v30 = v6_4;
            } else {
                v30 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-1939164575, v2_0, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipStep (HostingNonVipScreen.kt:380)");
            }
            boolean v0_17 = androidx.compose.ui.Alignment.Companion.getCenterHorizontally();
            v12_1.startReplaceableGroup(-483455358);
            boolean v0_18 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), v0_17, v12_1, 48);
            v12_1.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v5_19 = ((androidx.compose.ui.unit.Density) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_9 = ((androidx.compose.ui.unit.LayoutDirection) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v7_8 = ((androidx.compose.ui.platform.ViewConfiguration) v12_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v9_3 = v8_2.getConstructor();
            int v10_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v30);
            if (v12_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v12_1.startReusableNode();
            if (!v12_1.getInserting()) {
                v12_1.useNode();
            } else {
                v12_1.createNode(v9_3);
            }
            v12_1.disableReusing();
            long v9_0 = androidx.compose.runtime.Updater.constructor-impl(v12_1);
            androidx.compose.runtime.Updater.set-impl(v9_0, v0_18, v8_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_0, v5_19, v8_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_0, v6_9, v8_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_0, v7_8, v8_2.getSetViewConfiguration());
            v12_1.enableReusing();
            v10_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v12_1)), v12_1, Integer.valueOf(0));
            v12_1.startReplaceableGroup(2058660585);
            boolean v0_7 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.compose.theme.AppDimensions v15 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(p63, v12_1, (v2_0 & 14)), 0, androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v0_7, v15.R4()), 0, 0, 0, 0, v12_1, 440, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v0_7, v15.S4()), v12_1, 6);
            v26 = v12_1;
            androidx.compose.material.TextKt.Text--4IGK_g(v3_2, 0, 0, 0, 0, 0, 0, 0, 0, androidx.compose.ui.text.style.TextAlign.box-impl(androidx.compose.ui.text.style.TextAlign.Companion.getCenter-e0LSkKk()), 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(com.yunke.helper.ui.newMain.aiHosting.screen.HostingHomeScreenKt.getHostingHomeTitleBrush(), 0, v15.v4(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, v15.T4(), 0, 0, 0, 0, 0, 0, 33292282, 0), v26, ((v2_0 >> 3) & 14), 0, 65022);
            v26.endReplaceableGroup();
            v26.endNode();
            v26.endReplaceableGroup();
            v26.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            v3_3 = v30;
        }
        int v6_2 = v26.endRestartGroup();
        if (v6_2 != 0) {
            v6_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipStep$2(p63, p64, v3_3, p67, p68));
            return;
        } else {
            return;
        }
    }

    private static final void HostingNonVipStepArrow(androidx.compose.runtime.Composer p17, int p18)
    {
        androidx.compose.runtime.Composer v9 = p17.startRestartGroup(141985843);
        if ((p18 == 0) && (v9.getSkipping())) {
            v9.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(141985843, p18, -1, "com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipStepArrow (HostingNonVipScreen.kt:407)");
            }
            int v10_1 = androidx.compose.ui.Modifier.Companion;
            boolean v1_3 = com.yunke.helper.compose.theme.AppDimensions.a;
            androidx.compose.ui.graphics.painter.Painter v2_5 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v10_1, 0, v1_3.o4(), 0, 0, 13, 0);
            v9.startReplaceableGroup(733328855);
            int v3_5 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v9, 0);
            v9.startReplaceableGroup(-1323940314);
            int v5_4 = ((androidx.compose.ui.unit.Density) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_3 = ((androidx.compose.ui.unit.LayoutDirection) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v7_3 = ((androidx.compose.ui.platform.ViewConfiguration) v9.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v8_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v11_2 = v8_1.getConstructor();
            androidx.compose.ui.graphics.painter.Painter v2_6 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_5);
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
            androidx.compose.runtime.Updater.set-impl(v11_3, v3_5, v8_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_3, v5_4, v8_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_3, v6_3, v8_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_3, v7_3, v8_1.getSetViewConfiguration());
            v9.enableReusing();
            v2_6.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9)), v9, Integer.valueOf(0));
            v9.startReplaceableGroup(2058660585);
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231306, v9, 0), 0, androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v10_1, v1_3.p4(), v1_3.n4()), 0, 0, 0, 0, v9, 440, 120);
            v9.endReplaceableGroup();
            v9.endNode();
            v9.endReplaceableGroup();
            v9.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_2 = v9.endRestartGroup();
        if (v1_2) {
            v1_2.updateScope(new com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt$HostingNonVipStepArrow$2(p18));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$HostingNonVipBenefitCard(androidx.compose.ui.Modifier p0, androidx.compose.runtime.Composer p1, int p2, int p3)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipBenefitCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$HostingNonVipHowCard(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipHowCard(p0, p1);
        return;
    }

    public static final synthetic void access$HostingNonVipInnerCard(int p0, String p1, String p2, androidx.compose.runtime.Composer p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipInnerCard(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingNonVipJustifiedBody(String p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipJustifiedBody(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$HostingNonVipScreenPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipScreenPreview(p0, p1);
        return;
    }

    public static final synthetic void access$HostingNonVipStep(int p0, String p1, androidx.compose.ui.Modifier p2, androidx.compose.runtime.Composer p3, int p4, int p5)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStep(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static final synthetic void access$HostingNonVipStepArrow(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.HostingNonVipStepArrow(p0, p1);
        return;
    }

    public static final synthetic String access$insertCjkZeroWidthSpace(String p0)
    {
        return com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.insertCjkZeroWidthSpace(p0);
    }

    private static final String insertCjkZeroWidthSpace(String p5)
    {
        String v0_1 = new StringBuilder();
        int v1 = 0;
        int v2 = 0;
        while (v1 < p5.length()) {
            int v3_0 = p5.charAt(v1);
            v2++;
            v0_1.append(v3_0);
            char v4_0 = kotlin.text.StringsKt.getOrNull(p5, v2);
            if (v4_0 != 0) {
                char v4_1 = v4_0.charValue();
                if ((com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.isCjkJustifyScope(v3_0)) && (com.yunke.helper.ui.newMain.aiHosting.screen.HostingNonVipScreenKt.isCjkJustifyScope(v4_1))) {
                    v0_1.append(8203);
                }
            }
            v1++;
        }
        String v5_1 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "StringBuilder().apply(builderAction).toString()");
        return v5_1;
    }

    private static final boolean isCjkJustifyScope(char p1)
    {
        if (((11904 > p1) || (p1 >= 40960)) && (((12288 > p1) || (p1 >= 12352)) && (((65280 > p1) || (p1 >= 65520)) && ((8208 > p1) || (p1 >= 8232))))) {
            return 0;
        } else {
            return 1;
        }
    }
}
