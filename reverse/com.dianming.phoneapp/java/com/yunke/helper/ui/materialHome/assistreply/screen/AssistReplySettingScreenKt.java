package com.yunke.helper.ui.materialHome.assistreply.screen;
public final class AssistReplySettingScreenKt {
    private static final androidx.compose.ui.graphics.Brush AssistBrandGradientBrush;
    private static final androidx.compose.ui.text.TextStyle AssistChangeTextStyle;
    private static final androidx.compose.foundation.shape.RoundedCornerShape AssistEmployeeCardShape;
    private static final androidx.compose.ui.text.TextStyle AssistReadoutTextStyle;
    private static final androidx.compose.ui.graphics.Brush AssistSettingBgBrush;
    private static final androidx.compose.ui.graphics.Brush AssistSliderGradientBrush;
    private static final com.yunke.helper.assistreply.timeline.Suggestion PreviewSuggestion;

    static AssistReplySettingScreenKt()
    {
        com.yunke.helper.accessibility.chatdetect.VisibleMessage[] v0_0 = androidx.compose.ui.graphics.Brush.Companion;
        int v7_0 = com.yunke.helper.compose.theme.AppColors.a;
        String v9_3 = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7_0.w0()), androidx.compose.ui.graphics.Color.box-impl(v7_0.v0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistBrandGradientBrush = v9_3;
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistSettingBgBrush = androidx.compose.ui.graphics.Brush$Companion.verticalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7_0.A0()), androidx.compose.ui.graphics.Color.box-impl(v7_0.z0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.assistreply.timeline.Suggestion v1_10 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCardShape = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(v1_10.u7());
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistReadoutTextStyle = new androidx.compose.ui.text.TextStyle(v9_3, 0, v1_10.h7(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505850, 0);
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistChangeTextStyle = new androidx.compose.ui.text.TextStyle(v9_3, 0, v1_10.A7(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 0, 32505850, 0);
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistSliderGradientBrush = androidx.compose.ui.graphics.Brush$Companion.horizontalGradient-8A-3gB4$default(v0_0, kotlin.collections.CollectionsKt.listOf(new androidx.compose.ui.graphics.Color[] {androidx.compose.ui.graphics.Color.box-impl(v7_0.C0()), androidx.compose.ui.graphics.Color.box-impl(v7_0.B0())})), 0, 0, 0, 14, 0);
        com.yunke.helper.assistreply.timeline.SuggestionStatus v12_0 = Boolean.TRUE;
        int v13_2 = v12_0;
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.PreviewSuggestion = new com.yunke.helper.assistreply.timeline.Suggestion("preview", "preview", "预览", com.yunke.helper.assistreply.aggregate.TriggerSource.a, kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.accessibility.chatdetect.VisibleMessage[] {new com.yunke.helper.accessibility.chatdetect.VisibleMessage("p1", 0, "你们和同行最大的优势是什么?", 0, 0, v12_0, 24, 0), new com.yunke.helper.accessibility.chatdetect.VisibleMessage("p2", 0, "你们服务费怎么收?", 0, 0, v13_2, 24, 0), new com.yunke.helper.accessibility.chatdetect.VisibleMessage("p3", 0, "合作流程复杂吗?", 0, 0, v13_2, 24, 0), new com.yunke.helper.accessibility.chatdetect.VisibleMessage("p4", 0, "多久能见效?", 0, 0, v13_2, 24, 0), new com.yunke.helper.accessibility.chatdetect.VisibleMessage("p5", 0, "你们和别家有什么区别?", 0, 0, v13_2, 24, 0)})), 1, 0, "和同行比，我们最大的优势是真正让销售少做重复工作、多签单。\n\n1、自动记录沟通内容：电话、微信聊天自动沉淀到客户档案，销售不用手动录入 CRM，节省大量时间\n\n2、智能推荐下一步行动：系统会告诉销售哪个客户意向高、该什么时候跟进、用什么话术，新人也能快速上手。\n\n3、数据本地存储：支持私有化部署，客户数据掌握在自己手里", 0, com.yunke.helper.assistreply.timeline.SuggestionStatus.c, 0, 1024, 0);
        return;
    }

    private static final void AlphaSliderRow(androidx.compose.runtime.State p29, kotlin.jvm.functions.Function1 p30, androidx.compose.runtime.Composer p31, int p32)
    {
        String v4_0;
        androidx.compose.runtime.Composer v8_1 = p31.startRestartGroup(-2098889692);
        if ((p32 & 14) != 0) {
            v4_0 = p32;
        } else {
            String v4_2;
            if (!v8_1.changed(p29)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_0 = (v4_2 | p32);
        }
        if ((p32 & 112) == 0) {
            long v6_8;
            if (!v8_1.changedInstance(p30)) {
                v6_8 = 16;
            } else {
                v6_8 = 32;
            }
            v4_0 |= v6_8;
        }
        if (((v4_0 & 91) == 18) && (v8_1.getSkipping())) {
            v8_1.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-2098889692, v4_0, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AlphaSliderRow (AssistReplySettingScreen.kt:372)");
            }
            boolean v3_6 = ((Number) p29.getValue()).intValue();
            v8_1.startReplaceableGroup(-492369756);
            String v4_14 = v8_1.rememberedValue();
            long v6_13 = androidx.compose.runtime.Composer.Companion;
            if (v4_14 == v6_13.getEmpty()) {
                v4_14 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Float.valueOf((((float) v3_6) / 1120403456)), 0, 2, 0);
                v8_1.updateRememberedValue(v4_14);
            }
            v8_1.endReplaceableGroup();
            String v4_18 = ((androidx.compose.runtime.MutableState) v4_14);
            int v5_13 = androidx.compose.ui.Alignment.Companion.getCenterVertically();
            v8_1.startReplaceableGroup(693286680);
            int v11_1 = androidx.compose.ui.Modifier.Companion;
            int v5_14 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getStart(), v5_13, v8_1, 48);
            v8_1.startReplaceableGroup(-1323940314);
            androidx.compose.runtime.internal.ComposableLambda v7_16 = ((androidx.compose.ui.unit.Density) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_10 = ((androidx.compose.ui.unit.LayoutDirection) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_5 = ((androidx.compose.ui.platform.ViewConfiguration) v8_1.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v13_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v14_2 = v13_2.getConstructor();
            int v15_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v11_1);
            if (v8_1.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8_1.startReusableNode();
            if (!v8_1.getInserting()) {
                v8_1.useNode();
            } else {
                v8_1.createNode(v14_2);
            }
            v8_1.disableReusing();
            int v14_0 = androidx.compose.runtime.Updater.constructor-impl(v8_1);
            androidx.compose.runtime.Updater.set-impl(v14_0, v5_14, v13_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_0, v7_16, v13_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_0, v10_10, v13_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_0, v12_5, v13_2.getSetViewConfiguration());
            v8_1.enableReusing();
            v15_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8_1)), v8_1, Integer.valueOf(0));
            v8_1.startReplaceableGroup(2058660585);
            int v12_1 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v5_7 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v11_1, 1065353216, 0, 2, 0), v12_1.j7());
            v8_1.startReplaceableGroup(511388516);
            int v9_3 = (v8_1.changed(v4_18) | v8_1.changed(p30));
            int v10_2 = v8_1.rememberedValue();
            if ((v9_3 != 0) || (v10_2 == v6_13.getEmpty())) {
                v10_2 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$1$1(p30, v4_18, 0);
                v8_1.updateRememberedValue(v10_2);
            }
            v8_1.endReplaceableGroup();
            androidx.compose.foundation.layout.BoxWithConstraintsKt.BoxWithConstraints(androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(v5_7, kotlin.Unit.INSTANCE, ((kotlin.jvm.functions.Function2) v10_2)), 0, 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v8_1, 270925226, 1, new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$1$2(v4_18)), v8_1, 3072, 6);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v11_1, v12_1.g7()), v8_1, 6);
            String v4_8 = new StringBuilder();
            v4_8.append(v3_6);
            v4_8.append("%");
            androidx.compose.runtime.Composer v25 = v8_1;
            androidx.compose.material3.TextKt.Text--4IGK_g(v4_8.toString(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistReadoutTextStyle, v25, 0, 1572864, 65534);
            v8_1 = v25;
            v8_1.endReplaceableGroup();
            v8_1.endNode();
            v8_1.endReplaceableGroup();
            v8_1.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v3_2 = v8_1.endRestartGroup();
        if (v3_2) {
            v3_2.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRow$2(p29, p30, p32));
            return;
        } else {
            return;
        }
    }

    private static final float AlphaSliderRow$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final void AlphaSliderRow$lambda$14(androidx.compose.runtime.MutableState p0, float p1)
    {
        p0.setValue(Float.valueOf(p1));
        return;
    }

    private static final void AlphaSliderRowPreview(androidx.compose.runtime.Composer p9, int p10)
    {
        androidx.compose.runtime.ScopeUpdateScope v9_2 = p9.startRestartGroup(1295690382);
        if ((p10 == 0) && (v9_2.getSkipping())) {
            v9_2.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1295690382, p10, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AlphaSliderRowPreview (AssistReplySettingScreen.kt:563)");
            }
            boolean v0_8 = androidx.compose.foundation.layout.PaddingKt.padding-3ABfNKs(androidx.compose.ui.Modifier.Companion, androidx.compose.ui.unit.Dp.constructor-impl(((float) 16)));
            v9_2.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRowPreview$1$2 v1_9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v9_2, 0);
            v9_2.startReplaceableGroup(-1323940314);
            int v2_8 = ((androidx.compose.ui.unit.Density) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v4_2 = ((androidx.compose.ui.unit.LayoutDirection) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v5_2 = ((androidx.compose.ui.platform.ViewConfiguration) v9_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v6 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.runtime.Composer v7_0 = v6.getConstructor();
            boolean v0_9 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_8);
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
            androidx.compose.runtime.Updater.set-impl(v7_1, v1_9, v6.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_1, v2_8, v6.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_1, v4_2, v6.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_1, v5_2, v6.getSetViewConfiguration());
            v9_2.enableReusing();
            v0_9.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v9_2)), v9_2, Integer.valueOf(0));
            v9_2.startReplaceableGroup(2058660585);
            v9_2.startReplaceableGroup(-492369756);
            boolean v0_2 = v9_2.rememberedValue();
            if (v0_2 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v0_2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(80), 0, 2, 0);
                v9_2.updateRememberedValue(v0_2);
            }
            v9_2.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AlphaSliderRow(((androidx.compose.runtime.State) v0_2), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRowPreview$1$2.a, v9_2, 54);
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
            v9_1.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AlphaSliderRowPreview$2(p10));
            return;
        } else {
            return;
        }
    }

    private static final void AssistAlphaCard(androidx.compose.runtime.State p65, kotlin.jvm.functions.Function1 p66, androidx.compose.runtime.Composer p67, int p68)
    {
        Object v5_2;
        int v4_3 = p67.startRestartGroup(-480753486);
        if ((p68 & 14) != 0) {
            v5_2 = p68;
        } else {
            Object v5_1;
            if (!v4_3.changed(p65)) {
                v5_1 = 2;
            } else {
                v5_1 = 4;
            }
            v5_2 = (p68 | v5_1);
        }
        if ((p68 & 112) == 0) {
            int v7_8;
            if (!v4_3.changedInstance(p66)) {
                v7_8 = 16;
            } else {
                v7_8 = 32;
            }
            v5_2 |= v7_8;
        }
        if (((v5_2 & 91) == 18) && (v4_3.getSkipping())) {
            v4_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-480753486, v5_2, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AssistAlphaCard (AssistReplySettingScreen.kt:307)");
            }
            int v3_4 = androidx.compose.ui.Modifier.Companion;
            int v12_4 = com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCardShape;
            com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            kotlin.jvm.functions.Function0 v6_10 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_4, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), v12_4, 1, v29.x0(), v29.x0()), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v12_4), v30.b7(), 0, 2, 0);
            v4_3.startReplaceableGroup(-483455358);
            int v7_21 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(androidx.compose.foundation.layout.Arrangement.INSTANCE.getTop(), androidx.compose.ui.Alignment.Companion.getStart(), v4_3, 0);
            v4_3.startReplaceableGroup(-1323940314);
            long v8_13 = ((androidx.compose.ui.unit.Density) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v10_8 = ((androidx.compose.ui.unit.LayoutDirection) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v11_6 = ((androidx.compose.ui.platform.ViewConfiguration) v4_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v12_5 = androidx.compose.ui.node.ComposeUiNode.Companion;
            long v13_4 = v12_5.getConstructor();
            kotlin.jvm.functions.Function0 v6_12 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_10);
            if (v4_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_3.startReusableNode();
            if (!v4_3.getInserting()) {
                v4_3.useNode();
            } else {
                v4_3.createNode(v13_4);
            }
            v4_3.disableReusing();
            long v13_0 = androidx.compose.runtime.Updater.constructor-impl(v4_3);
            androidx.compose.runtime.Updater.set-impl(v13_0, v7_21, v12_5.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_0, v8_13, v12_5.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_0, v10_8, v12_5.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_0, v11_6, v12_5.getSetViewConfiguration());
            v4_3.enableReusing();
            v6_12.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_3)), v4_3, Integer.valueOf(0));
            v4_3.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_4, v30.m7()), v4_3, 6);
            int v32_1 = v5_2;
            int v25_1 = v4_3;
            androidx.compose.material3.TextKt.Text--4IGK_g("浮层透明度", 0, v29.y1(), v30.l7(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25_1, 200070, 0, 65490);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_4, v30.c7()), v25_1, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g("调节新助回复浮层的透明度，下方为微信聊天中的效果预览", 0, v29.N3(), v30.C7(), 0, 0, 0, 0, 0, 0, v30.d7(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25_1, 3462, 6, 64498);
            v4_3 = v25_1;
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_4, v30.i7()), v4_3, 6);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AlphaSliderRow(p65, p66, v4_3, (v32_1 & 126));
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_4, v30.f7()), v4_3, 6);
            v4_3.startReplaceableGroup(1157296644);
            Object v5_15 = v4_3.changed(p65);
            kotlin.jvm.functions.Function0 v6_7 = v4_3.rememberedValue();
            if ((v5_15 != null) || (v6_7 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v6_7 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistAlphaCard$1$1$1(p65);
                v4_3.updateRememberedValue(v6_7);
            }
            v4_3.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistPreviewBlock(((kotlin.jvm.functions.Function0) v6_7), v4_3, 0);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_4, v30.e7()), v4_3, 6);
            v4_3.endReplaceableGroup();
            v4_3.endNode();
            v4_3.endReplaceableGroup();
            v4_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_4 = v4_3.endRestartGroup();
        if (v2_4) {
            v2_4.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistAlphaCard$2(p65, p66, p68));
            return;
        } else {
            return;
        }
    }

    private static final void AssistEmployeeCard(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState p65, kotlin.jvm.functions.Function0 p66, androidx.compose.runtime.Composer p67, int p68)
    {
        int v4_4;
        androidx.compose.runtime.Composer v11_3 = p67.startRestartGroup(1036233356);
        if ((p68 & 14) != 0) {
            v4_4 = p68;
        } else {
            int v4_2;
            if (!v11_3.changed(p65)) {
                v4_2 = 2;
            } else {
                v4_2 = 4;
            }
            v4_4 = (v4_2 | p68);
        }
        if ((p68 & 112) == 0) {
            int v5_13;
            if (!v11_3.changedInstance(p66)) {
                v5_13 = 16;
            } else {
                v5_13 = 32;
            }
            v4_4 |= v5_13;
        }
        int v15_0 = v4_4;
        if (((v15_0 & 91) == 18) && (v11_3.getSkipping())) {
            v11_3.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1036233356, v15_0, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AssistEmployeeCard (AssistReplySettingScreen.kt:215)");
            }
            int v3_16 = androidx.compose.ui.Modifier.Companion;
            int v18_2 = com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCardShape;
            com.yunke.helper.compose.theme.AppColors v29 = com.yunke.helper.compose.theme.AppColors.a;
            com.yunke.helper.compose.theme.AppDimensions v30 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v4_30 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.foundation.BackgroundKt.background-bw27NRU(androidx.compose.ui.draw.ShadowKt.shadow-s4CzXII(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v3_16, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)), v18_2, 1, v29.x0(), v29.x0()), androidx.compose.ui.graphics.Color.Companion.getWhite-0d7_KjU(), v18_2), v30.s7(), v30.t7());
            v11_3.startReplaceableGroup(-483455358);
            int v22_3 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v23_2 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.ui.platform.ViewConfiguration v7_20 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v22_3.getTop(), v23_2.getStart(), v11_3, 0);
            v11_3.startReplaceableGroup(-1323940314);
            int v10_13 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_11 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_8 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.text.TextStyle v24_3 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v5_0 = v24_3.getConstructor();
            int v4_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_30);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v5_0);
            }
            v11_3.disableReusing();
            int v5_1 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v5_1, v7_20, v24_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_1, v10_13, v24_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_1, v12_11, v24_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_1, v13_8, v24_3.getSetViewConfiguration());
            v11_3.enableReusing();
            v4_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            int v5_4 = v23_2.getCenterVertically();
            v11_3.startReplaceableGroup(693286680);
            int v5_5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v22_3.getStart(), v5_4, v11_3, 48);
            v11_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v7_3 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_2 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            long v13_2 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistEmployeeCard$2 v14_0 = v24_3.getConstructor();
            kotlin.jvm.functions.Function3 v9_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_16);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v14_0);
            }
            v11_3.disableReusing();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistEmployeeCard$2 v14_1 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v14_1, v5_5, v24_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v14_1, v7_3, v24_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v14_1, v12_2, v24_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v14_1, v13_2, v24_3.getSetViewConfiguration());
            v11_3.enableReusing();
            v9_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            long v17_0 = v3_16;
            int v3_0 = androidx.compose.foundation.layout.RowScope.weight$default(androidx.compose.foundation.layout.RowScopeInstance.INSTANCE, v17_0, 1065353216, 0, 2, 0);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistEmployeeCard$2 v14_2 = v17_0;
            int v5_14 = v23_2.getCenterVertically();
            v11_3.startReplaceableGroup(693286680);
            int v5_15 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(v22_3.getStart(), v5_14, v11_3, 48);
            v11_3.startReplaceableGroup(-1323940314);
            androidx.compose.ui.platform.ViewConfiguration v7_7 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v8_3 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            kotlin.jvm.functions.Function3 v9_3 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v10_1 = v24_3.getConstructor();
            int v3_1 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_0);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v10_1);
            }
            v11_3.disableReusing();
            int v10_2 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v10_2, v5_15, v24_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_2, v7_7, v24_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_2, v8_3, v24_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_2, v9_3, v24_3.getSetViewConfiguration());
            v11_3.enableReusing();
            v3_1.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            int v16_5 = v15_0;
            androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131231270, v11_3, 0), 0, androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.size-3ABfNKs(v14_2, v30.p7()), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), 0, 0, 0, 0, v11_3, 56, 120);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v14_2, v30.o7()), v11_3, 6);
            v11_3.startReplaceableGroup(-483455358);
            int v3_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v22_3.getTop(), v23_2.getStart(), v11_3, 0);
            v11_3.startReplaceableGroup(-1323940314);
            int v4_13 = ((androidx.compose.ui.unit.Density) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            long v6_12 = ((androidx.compose.ui.unit.LayoutDirection) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v7_15 = ((androidx.compose.ui.platform.ViewConfiguration) v11_3.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            long v8_6 = v24_3.getConstructor();
            kotlin.jvm.functions.Function3 v9_5 = androidx.compose.ui.layout.LayoutKt.materializerOf(v14_2);
            if (v11_3.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v11_3.startReusableNode();
            if (!v11_3.getInserting()) {
                v11_3.useNode();
            } else {
                v11_3.createNode(v8_6);
            }
            v11_3.disableReusing();
            long v8_7 = androidx.compose.runtime.Updater.constructor-impl(v11_3);
            androidx.compose.runtime.Updater.set-impl(v8_7, v3_7, v24_3.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v8_7, v4_13, v24_3.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v8_7, v6_12, v24_3.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v8_7, v7_15, v24_3.getSetViewConfiguration());
            v11_3.enableReusing();
            v9_5.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_3)), v11_3, Integer.valueOf(0));
            v11_3.startReplaceableGroup(2058660585);
            int v34 = 2;
            int v3_17 = v14_2;
            androidx.compose.runtime.Composer v25_1 = v11_3;
            int v31_2 = v16_5;
            androidx.compose.material3.TextKt.Text--4IGK_g(p65.j(), 0, v29.y1(), v30.v7(), 0, androidx.compose.ui.text.font.FontWeight.Companion.getMedium(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25_1, 200064, 0, 65490);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v3_17, v30.D7()), v25_1, 6);
            androidx.compose.material3.TextKt.Text--4IGK_g(p65.h(), 0, v29.C3(), v30.C7(), 0, 0, 0, 0, 0, 0, v30.B7(), 0, 0, 0, 0, 0, new androidx.compose.ui.text.TextStyle(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, new androidx.compose.ui.text.PlatformTextStyle(0), 0, 0, 0, 3932159, 0), v25_1, 3456, 6, 64498);
            v11_3 = v25_1;
            v11_3.endReplaceableGroup();
            v11_3.endNode();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            v11_3.endNode();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.width-3ABfNKs(v3_17, v30.x7()), v11_3, 6);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.ChangeAssistantChip(p66, 0, v11_3, ((v31_2 >> 3) & 14), 2);
            v11_3.endReplaceableGroup();
            v11_3.endNode();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            v11_3.endNode();
            v11_3.endReplaceableGroup();
            v11_3.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v0_7 = v11_3.endRestartGroup();
        if (v0_7) {
            v0_7.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistEmployeeCard$2(p65, p66, p68));
            return;
        } else {
            return;
        }
    }

    private static final void AssistPreviewBlock(kotlin.jvm.functions.Function0 p25, androidx.compose.runtime.Composer p26, int p27)
    {
        int v3_3;
        androidx.compose.runtime.Composer v10 = p26.startRestartGroup(-459888111);
        if ((p27 & 14) != 0) {
            v3_3 = p27;
        } else {
            int v3_2;
            if (!v10.changedInstance(p25)) {
                v3_2 = 2;
            } else {
                v3_2 = 4;
            }
            v3_3 = (v3_2 | p27);
        }
        if (((v3_3 & 11) == 2) && (v10.getSkipping())) {
            v10.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(-459888111, v3_3, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AssistPreviewBlock (AssistReplySettingScreen.kt:482)");
            }
            boolean v2_1 = androidx.compose.ui.Modifier.Companion;
            v10.startReplaceableGroup(1157296644);
            int v3_11 = v10.changed(p25);
            int v5_20 = v10.rememberedValue();
            if ((v3_11 != 0) || (v5_20 == androidx.compose.runtime.Composer.Companion.getEmpty())) {
                v5_20 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$1$1(p25);
                v10.updateRememberedValue(v5_20);
            }
            v10.endReplaceableGroup();
            int v3_16 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(v2_1, ((kotlin.jvm.functions.Function1) v5_20));
            v10.startReplaceableGroup(733328855);
            int v5_24 = androidx.compose.ui.Alignment.Companion;
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$2$1$2$1 v6_18 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v5_24.getTopStart(), 0, v10, 0);
            v10.startReplaceableGroup(-1323940314);
            int v9_12 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_6 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_10 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.node.ComposeUiNode$Companion v14 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.unit.LayoutDirection v15_6 = v14.getConstructor();
            int v3_18 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_16);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v15_6);
            }
            v10.disableReusing();
            androidx.compose.ui.unit.LayoutDirection v15_7 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v15_7, v6_18, v14.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_7, v9_12, v14.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_7, v11_6, v14.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_7, v12_10, v14.getSetViewConfiguration());
            v10.enableReusing();
            v3_18.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$2$1$2$1 v6_5 = com.yunke.helper.assistreply.screen.AssistPanelTokens.a;
            androidx.compose.ui.Alignment$Companion v17_1 = v5_24;
            int v4_3 = androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.BorderKt.border-xT4_qwU(androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.ui.draw.ClipKt.clip(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v2_1, 0, 1, 0), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)))), v6_5.u(), 0, 0, 6, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 2)), v6_5.v(), androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(androidx.compose.ui.unit.Dp.constructor-impl(((float) 15)))), 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 10)), 7, 0);
            v10.startReplaceableGroup(-483455358);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$2$1$2$1 v6_8 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v12_3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_8.getTop(), v17_1.getStart(), v10, 0);
            v10.startReplaceableGroup(-1323940314);
            androidx.compose.ui.unit.Density v13_6 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v15_5 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_2 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v5_2 = v14.getConstructor();
            int v4_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_3);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v5_2);
            }
            v10.disableReusing();
            int v5_4 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v5_4, v12_3, v14.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v5_4, v13_6, v14.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v5_4, v15_5, v14.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v5_4, v8_2, v14.getSetViewConfiguration());
            v10.enableReusing();
            v4_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(0, com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$2$1$1.a, v10, 54, 0);
            int v4_9 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v2_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), 0, 2, 0);
            v10.startReplaceableGroup(-483455358);
            int v5_12 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v6_8.getTop(), v17_1.getStart(), v10, 0);
            v10.startReplaceableGroup(-1323940314);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$2$1$2$1 v6_13 = ((androidx.compose.ui.unit.Density) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v8_7 = ((androidx.compose.ui.unit.LayoutDirection) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v9_8 = ((androidx.compose.ui.platform.ViewConfiguration) v10.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_1 = v14.getConstructor();
            int v4_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v4_9);
            if (v10.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v10.startReusableNode();
            if (!v10.getInserting()) {
                v10.useNode();
            } else {
                v10.createNode(v11_1);
            }
            v10.disableReusing();
            int v11_2 = androidx.compose.runtime.Updater.constructor-impl(v10);
            androidx.compose.runtime.Updater.set-impl(v11_2, v5_12, v14.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v11_2, v6_13, v14.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v11_2, v8_7, v14.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v11_2, v9_8, v14.getSetViewConfiguration());
            v10.enableReusing();
            v4_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10)), v10, Integer.valueOf(0));
            v10.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistSuggestionCardKt.AssistSuggestionCard(com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.PreviewSuggestion, 0, 1, com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$2$1$2$1.a, 0, 0, 0, v10, 3510, 112);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4))), v10, 6);
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            v10.endNode();
            v10.endReplaceableGroup();
            v10.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v2_4 = v10.endRestartGroup();
        if (v2_4) {
            v2_4.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistPreviewBlock$3(p25, p27));
            return;
        } else {
            return;
        }
    }

    private static final void AssistReplySettingEmptyPreview(androidx.compose.runtime.Composer p20, int p21)
    {
        androidx.compose.runtime.Composer v8 = p20.startRestartGroup(837445813);
        if ((p21 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(837445813, p21, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingEmptyPreview (AssistReplySettingScreen.kt:541)");
            }
            boolean v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$1$1$2$2 v2_9 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_1, 0, 1, 0), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistSettingBgBrush, 0, 0, 6, 0);
            v8.startReplaceableGroup(733328855);
            com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState v13_3 = androidx.compose.ui.Alignment.Companion;
            int v3_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v13_3.getTopStart(), 0, v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v4_7 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_17 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_14 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.unit.LayoutDirection v7_8 = v16_2.getConstructor();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$1$1$2$2 v2_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_9);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v7_8);
            }
            v8.disableReusing();
            androidx.compose.ui.unit.LayoutDirection v7_9 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v7_9, v3_17, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_9, v4_7, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_9, v5_17, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_9, v6_14, v16_2.getSetViewConfiguration());
            v8.enableReusing();
            v2_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            v8.startReplaceableGroup(-483455358);
            int v17_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v4_0 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_2.getTop(), v13_3.getStart(), v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v5_3 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.unit.LayoutDirection v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.platform.ViewConfiguration v9_0 = v16_2.getConstructor();
            androidx.compose.runtime.Composer v10_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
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
            androidx.compose.ui.platform.ViewConfiguration v9_1 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v9_1, v4_0, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_3, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v16_2.getSetViewConfiguration());
            v8.enableReusing();
            v10_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("辅助回复", com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$1$1$1.a, 2131231884, 0, 0, 0, v8, 54, 56);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$1$1$2$2 v2_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v3_9 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_1, v2_4.r7(), 0, 2, 0);
            v8.startReplaceableGroup(-483455358);
            int v5_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_2.getTop(), v13_3.getStart(), v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v6_9 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v10_2 = v16_2.getConstructor();
            int v3_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_9);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v10_2);
            }
            v8.disableReusing();
            androidx.compose.runtime.Composer v10_3 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v10_3, v5_7, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_3, v6_9, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_3, v7_7, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_3, v9_5, v16_2.getSetViewConfiguration());
            v8.enableReusing();
            v3_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, v2_4.w7()), v8, 6);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCard(new com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState(0, 0, 0, 0, 15, 0), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$1$1$2$1.a, v8, 48);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, v2_4.q7()), v8, 6);
            v8.startReplaceableGroup(-492369756);
            boolean v1_4 = v8.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v1_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(80), 0, 2, 0);
                v8.updateRememberedValue(v1_4);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistAlphaCard(((androidx.compose.runtime.MutableState) v1_4), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$1$1$2$2.a, v8, 54);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_9 = v8.endRestartGroup();
        if (v1_9) {
            v1_9.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingEmptyPreview$2(p21));
            return;
        } else {
            return;
        }
    }

    private static final void AssistReplySettingPreview(androidx.compose.runtime.Composer p20, int p21)
    {
        androidx.compose.runtime.Composer v8 = p20.startRestartGroup(199615522);
        if ((p21 == 0) && (v8.getSkipping())) {
            v8.skipToGroupEnd();
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(199615522, p21, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingPreview (AssistReplySettingScreen.kt:515)");
            }
            boolean v1_1 = androidx.compose.ui.Modifier.Companion;
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$1$1$2$2 v2_9 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v1_1, 0, 1, 0), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistSettingBgBrush, 0, 0, 6, 0);
            v8.startReplaceableGroup(733328855);
            com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState v13_3 = androidx.compose.ui.Alignment.Companion;
            int v3_17 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v13_3.getTopStart(), 0, v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v4_7 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v5_17 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v6_14 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            String v16_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            androidx.compose.ui.unit.LayoutDirection v7_8 = v16_2.getConstructor();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$1$1$2$2 v2_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v2_9);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v7_8);
            }
            v8.disableReusing();
            androidx.compose.ui.unit.LayoutDirection v7_9 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v7_9, v3_17, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v7_9, v4_7, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v7_9, v5_17, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v7_9, v6_14, v16_2.getSetViewConfiguration());
            v8.enableReusing();
            v2_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            v8.startReplaceableGroup(-483455358);
            int v17_2 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
            int v4_0 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_2.getTop(), v13_3.getStart(), v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v5_3 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v6_2 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.unit.LayoutDirection v7_2 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.ui.platform.ViewConfiguration v9_0 = v16_2.getConstructor();
            androidx.compose.runtime.Composer v10_0 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_1);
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
            androidx.compose.ui.platform.ViewConfiguration v9_1 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v9_1, v4_0, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v9_1, v5_3, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v9_1, v6_2, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v9_1, v7_2, v16_2.getSetViewConfiguration());
            v8.enableReusing();
            v10_0.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("辅助回复", com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$1$1$1.a, 2131231884, 0, 0, 0, v8, 54, 56);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$1$1$2$2 v2_4 = com.yunke.helper.compose.theme.AppDimensions.a;
            int v3_9 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(v1_1, v2_4.r7(), 0, 2, 0);
            v8.startReplaceableGroup(-483455358);
            int v5_7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v17_2.getTop(), v13_3.getStart(), v8, 0);
            v8.startReplaceableGroup(-1323940314);
            int v6_9 = ((androidx.compose.ui.unit.Density) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v7_7 = ((androidx.compose.ui.unit.LayoutDirection) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            androidx.compose.ui.platform.ViewConfiguration v9_5 = ((androidx.compose.ui.platform.ViewConfiguration) v8.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            androidx.compose.runtime.Composer v10_2 = v16_2.getConstructor();
            int v3_10 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_9);
            if (v8.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v8.startReusableNode();
            if (!v8.getInserting()) {
                v8.useNode();
            } else {
                v8.createNode(v10_2);
            }
            v8.disableReusing();
            androidx.compose.runtime.Composer v10_3 = androidx.compose.runtime.Updater.constructor-impl(v8);
            androidx.compose.runtime.Updater.set-impl(v10_3, v5_7, v16_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_3, v6_9, v16_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_3, v7_7, v16_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_3, v9_5, v16_2.getSetViewConfiguration());
            v8.enableReusing();
            v3_10.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v8)), v8, Integer.valueOf(0));
            v8.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, v2_4.w7()), v8, 6);
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCard(new com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState("r1", "智能小助", "通用销售助理，负责客户接待、话术调用与日常问候", 0, 8, 0), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$1$1$2$1.a, v8, 48);
            androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v1_1, v2_4.q7()), v8, 6);
            v8.startReplaceableGroup(-492369756);
            boolean v1_4 = v8.rememberedValue();
            if (v1_4 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
                v1_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Integer.valueOf(80), 0, 2, 0);
                v8.updateRememberedValue(v1_4);
            }
            v8.endReplaceableGroup();
            com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistAlphaCard(((androidx.compose.runtime.MutableState) v1_4), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$1$1$2$2.a, v8, 54);
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            v8.endNode();
            v8.endReplaceableGroup();
            v8.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v1_9 = v8.endRestartGroup();
        if (v1_9) {
            v1_9.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingPreview$2(p21));
            return;
        } else {
            return;
        }
    }

    public static final void AssistReplySettingScreen(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel p35, kotlin.jvm.functions.Function0 p36, kotlin.jvm.functions.Function0 p37, kotlin.jvm.functions.Function1 p38, androidx.compose.runtime.Composer p39, int p40, int p41)
    {
        kotlin.jvm.functions.Function1 v4_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "viewModel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p36, "onBack");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p37, "onChangeAssistantClick");
        androidx.compose.runtime.Composer v10_0 = p39.startRestartGroup(-1373756800);
        if ((p41 & 8) == 0) {
            v4_2 = p38;
        } else {
            v4_2 = com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$1.a;
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(-1373756800, p40, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreen (AssistReplySettingScreen.kt:145)");
        }
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$4 v0_3 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p35.k(), 0, 0, 0, v10_0, 8, 7);
        int v6_11 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p35.i(), 0, 0, 0, v10_0, 8, 7);
        v10_0.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v7_18 = v10_0.rememberedValue();
        if (v7_18 == androidx.compose.runtime.Composer.Companion.getEmpty()) {
            v7_18 = new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$onAlphaChange$1$1(p35);
            v10_0.updateRememberedValue(v7_18);
        }
        v10_0.endReplaceableGroup();
        kotlin.reflect.KFunction v16_1 = ((kotlin.reflect.KFunction) v7_18);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(p35, new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$2(p35, v4_2, 0), v10_0, 72);
        androidx.compose.runtime.ScopeUpdateScope v7_22 = androidx.compose.ui.Modifier.Companion;
        androidx.compose.runtime.Composer v12_7 = androidx.compose.foundation.BackgroundKt.background$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v7_22, 0, 1, 0), com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistSettingBgBrush, 0, 0, 6, 0);
        v10_0.startReplaceableGroup(733328855);
        androidx.compose.ui.Alignment$Companion v17_1 = androidx.compose.ui.Alignment.Companion;
        int v13_10 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v17_1.getTopStart(), 0, v10_0, 0);
        v10_0.startReplaceableGroup(-1323940314);
        int v15_8 = ((androidx.compose.ui.unit.Density) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.ui.platform.ViewConfiguration v8_19 = ((androidx.compose.ui.unit.LayoutDirection) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.runtime.Composer v9_15 = ((androidx.compose.ui.platform.ViewConfiguration) v10_0.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.ui.node.ComposeUiNode$Companion v19_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
        kotlin.jvm.functions.Function2 v11_12 = v19_1.getConstructor();
        androidx.compose.runtime.Composer v12_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v12_7);
        if (v10_0.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v10_0.startReusableNode();
        if (!v10_0.getInserting()) {
            v10_0.useNode();
        } else {
            v10_0.createNode(v11_12);
        }
        v10_0.disableReusing();
        kotlin.jvm.functions.Function2 v11_0 = androidx.compose.runtime.Updater.constructor-impl(v10_0);
        androidx.compose.runtime.Updater.set-impl(v11_0, v13_10, v19_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v11_0, v15_8, v19_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v11_0, v8_19, v19_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v11_0, v9_15, v19_1.getSetViewConfiguration());
        v10_0.enableReusing();
        v12_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_0)), v10_0, Integer.valueOf(0));
        v10_0.startReplaceableGroup(2058660585);
        androidx.compose.runtime.State v22_0 = v6_11;
        int v13_3 = v10_0;
        androidx.compose.runtime.State v39_1 = v0_3;
        kotlin.jvm.functions.Function1 v18_0 = v4_2;
        kotlin.jvm.functions.Function0 v2_0 = v7_22;
        androidx.compose.foundation.ImageKt.Image(androidx.compose.ui.res.PainterResources_androidKt.painterResource(2131230971, v10_0, 0), 0, androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v7_22, 0, 1, 0), 0, 0, 0, 0, v13_3, 440, 120);
        androidx.compose.runtime.Composer v10_2 = v13_3;
        int v6_2 = com.yunke.helper.compose.components.AppStatusBarPaddingKt.appStatusBarPadding(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_0, 0, 1, 0), v10_2, 6);
        v10_2.startReplaceableGroup(-483455358);
        androidx.compose.foundation.layout.Arrangement v20_1 = androidx.compose.foundation.layout.Arrangement.INSTANCE;
        androidx.compose.ui.platform.ViewConfiguration v8_6 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v20_1.getTop(), v17_1.getStart(), v10_2, 0);
        v10_2.startReplaceableGroup(-1323940314);
        kotlin.jvm.functions.Function2 v11_5 = ((androidx.compose.ui.unit.Density) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.Composer v12_4 = ((androidx.compose.ui.unit.LayoutDirection) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        int v13_6 = ((androidx.compose.ui.platform.ViewConfiguration) v10_2.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v14_3 = v19_1.getConstructor();
        int v6_4 = androidx.compose.ui.layout.LayoutKt.materializerOf(v6_2);
        if (v10_2.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v10_2.startReusableNode();
        if (!v10_2.getInserting()) {
            v10_2.useNode();
        } else {
            v10_2.createNode(v14_3);
        }
        v10_2.disableReusing();
        int v14_4 = androidx.compose.runtime.Updater.constructor-impl(v10_2);
        androidx.compose.runtime.Updater.set-impl(v14_4, v8_6, v19_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v14_4, v11_5, v19_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v14_4, v12_4, v19_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v14_4, v13_6, v19_1.getSetViewConfiguration());
        v10_2.enableReusing();
        v6_4.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_2)), v10_2, Integer.valueOf(0));
        v10_2.startReplaceableGroup(2058660585);
        androidx.compose.runtime.Composer v12_5 = v10_2;
        com.yunke.helper.compose.components.CommonTopBarKt.CommonTopBar-WH-ejsw("辅助回复", p36, 2131231884, 0, 0, 0, v12_5, ((p40 & 112) | 6), 56);
        androidx.compose.runtime.Composer v10_4 = v12_5;
        int v6_9 = com.yunke.helper.compose.theme.AppDimensions.a;
        com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel v1_2 = androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4$default(androidx.compose.foundation.ScrollKt.verticalScroll$default(androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(v2_0, 0, 1, 0), androidx.compose.foundation.ScrollKt.rememberScrollState(0, v10_4, 0, 1), 0, 0, 0, 14, 0), v6_9.r7(), 0, 2, 0);
        v10_4.startReplaceableGroup(-483455358);
        kotlin.jvm.functions.Function1 v4_5 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(v20_1.getTop(), v17_1.getStart(), v10_4, 0);
        v10_4.startReplaceableGroup(-1323940314);
        int v5_6 = ((androidx.compose.ui.unit.Density) v10_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        androidx.compose.runtime.ScopeUpdateScope v7_15 = ((androidx.compose.ui.unit.LayoutDirection) v10_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        androidx.compose.ui.platform.ViewConfiguration v8_13 = ((androidx.compose.ui.platform.ViewConfiguration) v10_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        androidx.compose.runtime.Composer v9_8 = v19_1.getConstructor();
        com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingViewModel v1_3 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_2);
        if (v10_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v10_4.startReusableNode();
        if (!v10_4.getInserting()) {
            v10_4.useNode();
        } else {
            v10_4.createNode(v9_8);
        }
        v10_4.disableReusing();
        androidx.compose.runtime.Composer v9_10 = androidx.compose.runtime.Updater.constructor-impl(v10_4);
        androidx.compose.runtime.Updater.set-impl(v9_10, v4_5, v19_1.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v9_10, v5_6, v19_1.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v9_10, v7_15, v19_1.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v9_10, v8_13, v19_1.getSetViewConfiguration());
        v10_4.enableReusing();
        v1_3.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v10_4)), v10_4, Integer.valueOf(0));
        v10_4.startReplaceableGroup(2058660585);
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_0, v6_9.w7()), v10_4, 6);
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCard(com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistReplySettingScreen$lambda$0(v39_1), p37, v10_4, ((p40 >> 3) & 112));
        androidx.compose.foundation.layout.SpacerKt.Spacer(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_0, v6_9.q7()), v10_4, 6);
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistAlphaCard(v22_0, ((kotlin.jvm.functions.Function1) v16_1), v10_4, 48);
        v10_4.endReplaceableGroup();
        v10_4.endNode();
        v10_4.endReplaceableGroup();
        v10_4.endReplaceableGroup();
        v10_4.endReplaceableGroup();
        v10_4.endNode();
        v10_4.endReplaceableGroup();
        v10_4.endReplaceableGroup();
        v10_4.endReplaceableGroup();
        v10_4.endNode();
        v10_4.endReplaceableGroup();
        v10_4.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v7_17 = v10_4.endRestartGroup();
        if (v7_17 != null) {
            v7_17.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$AssistReplySettingScreen$4(p35, p36, p37, v18_0, p40, p41));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState AssistReplySettingScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState) p0.getValue());
    }

    private static final void ChangeAssistantChip(kotlin.jvm.functions.Function0 p29, androidx.compose.ui.Modifier p30, androidx.compose.runtime.Composer p31, int p32, int p33)
    {
        androidx.compose.ui.Modifier v5_0;
        boolean v4_4 = p31.startRestartGroup(1806097004);
        if ((p33 & 1) == 0) {
            if ((p32 & 14) != 0) {
                v5_0 = p32;
            } else {
                androidx.compose.ui.Modifier v5_5;
                if (!v4_4.changedInstance(p29)) {
                    v5_5 = 2;
                } else {
                    v5_5 = 4;
                }
                v5_0 = (v5_5 | p32);
            }
        } else {
            v5_0 = (p32 | 6);
        }
        float v7_3;
        long v6_1 = (p33 & 2);
        if (v6_1 == 0) {
            if ((p32 & 112) != 0) {
                v7_3 = p30;
            } else {
                long v8_2;
                v7_3 = p30;
                if (!v4_4.changed(p30)) {
                    v8_2 = 16;
                } else {
                    v8_2 = 32;
                }
                v5_0 |= v8_2;
            }
        } else {
            v5_0 |= 48;
        }
        if (((v5_0 & 91) == 18) && (v4_4.getSkipping())) {
            v4_4.skipToGroupEnd();
            androidx.compose.runtime.ScopeUpdateScope v25 = v4_4;
            androidx.compose.ui.Modifier v3_7 = v7_3;
        } else {
            long v6_2;
            if (v6_1 == 0) {
                v6_2 = v7_3;
            } else {
                v6_2 = androidx.compose.ui.Modifier.Companion;
            }
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1806097004, v5_0, -1, "com.yunke.helper.ui.materialHome.assistreply.screen.ChangeAssistantChip (AssistReplySettingScreen.kt:278)");
            }
            androidx.compose.ui.Modifier v3_10 = androidx.compose.ui.Alignment.Companion.getCenter();
            androidx.compose.ui.Modifier v5_10 = com.yunke.helper.compose.components.ClickablesKt.noRippleClickable(androidx.compose.foundation.BackgroundKt.background-bw27NRU(v6_2, com.yunke.helper.compose.theme.AppColors.a.y0(), androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()), p29, v4_4, ((v5_0 << 3) & 112));
            v4_4.startReplaceableGroup(733328855);
            androidx.compose.ui.Modifier v3_11 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v3_10, 0, v4_4, 6);
            v4_4.startReplaceableGroup(-1323940314);
            long v8_10 = ((androidx.compose.ui.unit.Density) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.unit.LayoutDirection v9_4 = ((androidx.compose.ui.unit.LayoutDirection) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v10_3 = ((androidx.compose.ui.platform.ViewConfiguration) v4_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v11_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v12_2 = v11_1.getConstructor();
            androidx.compose.ui.Modifier v5_13 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_10);
            if (v4_4.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            v4_4.startReusableNode();
            if (!v4_4.getInserting()) {
                v4_4.useNode();
            } else {
                v4_4.createNode(v12_2);
            }
            v4_4.disableReusing();
            int v12_0 = androidx.compose.runtime.Updater.constructor-impl(v4_4);
            androidx.compose.runtime.Updater.set-impl(v12_0, v3_11, v11_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v12_0, v8_10, v11_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v12_0, v9_4, v11_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v12_0, v10_3, v11_1.getSetViewConfiguration());
            v4_4.enableReusing();
            v5_13.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v4_4)), v4_4, Integer.valueOf(0));
            v4_4.startReplaceableGroup(2058660585);
            androidx.compose.ui.Modifier v5_2 = com.yunke.helper.compose.theme.AppDimensions.a;
            v25 = v4_4;
            v3_7 = v6_2;
            androidx.compose.material3.TextKt.Text--4IGK_g("更换", androidx.compose.foundation.layout.PaddingKt.padding-VpY3zN4(androidx.compose.ui.Modifier.Companion, v5_2.y7(), v5_2.z7()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistChangeTextStyle, v25, 54, 1572864, 65532);
            v25.endReplaceableGroup();
            v25.endNode();
            v25.endReplaceableGroup();
            v25.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
        }
        boolean v4_2 = v25.endRestartGroup();
        if (v4_2) {
            v4_2.updateScope(new com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt$ChangeAssistantChip$2(p29, v3_7, p32, p33));
            return;
        } else {
            return;
        }
    }

    public static final synthetic void access$AlphaSliderRow(androidx.compose.runtime.State p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AlphaSliderRow(p0, p1, p2, p3);
        return;
    }

    public static final synthetic float access$AlphaSliderRow$lambda$13(androidx.compose.runtime.MutableState p0)
    {
        return com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AlphaSliderRow$lambda$13(p0);
    }

    public static final synthetic void access$AlphaSliderRow$lambda$14(androidx.compose.runtime.MutableState p0, float p1)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AlphaSliderRow$lambda$14(p0, p1);
        return;
    }

    public static final synthetic void access$AlphaSliderRowPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AlphaSliderRowPreview(p0, p1);
        return;
    }

    public static final synthetic void access$AssistAlphaCard(androidx.compose.runtime.State p0, kotlin.jvm.functions.Function1 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistAlphaCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$AssistEmployeeCard(com.yunke.helper.ui.materialHome.assistreply.viewModel.AssistReplySettingUiState p0, kotlin.jvm.functions.Function0 p1, androidx.compose.runtime.Composer p2, int p3)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistEmployeeCard(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void access$AssistPreviewBlock(kotlin.jvm.functions.Function0 p0, androidx.compose.runtime.Composer p1, int p2)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistPreviewBlock(p0, p1, p2);
        return;
    }

    public static final synthetic void access$AssistReplySettingEmptyPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistReplySettingEmptyPreview(p0, p1);
        return;
    }

    public static final synthetic void access$AssistReplySettingPreview(androidx.compose.runtime.Composer p0, int p1)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistReplySettingPreview(p0, p1);
        return;
    }

    public static final synthetic void access$ChangeAssistantChip(kotlin.jvm.functions.Function0 p0, androidx.compose.ui.Modifier p1, androidx.compose.runtime.Composer p2, int p3, int p4)
    {
        com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.ChangeAssistantChip(p0, p1, p2, p3, p4);
        return;
    }

    public static final synthetic androidx.compose.ui.graphics.Brush access$getAssistSliderGradientBrush$p()
    {
        return com.yunke.helper.ui.materialHome.assistreply.screen.AssistReplySettingScreenKt.AssistSliderGradientBrush;
    }
}
