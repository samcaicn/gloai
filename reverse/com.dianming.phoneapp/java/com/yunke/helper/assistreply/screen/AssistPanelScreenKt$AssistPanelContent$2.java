package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$AssistPanelContent$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.compose.runtime.State a;
    final synthetic com.yunke.helper.assistreply.viewModel.AssistPanelViewModel b;

    AssistPanelScreenKt$AssistPanelContent$2(androidx.compose.runtime.State p1, com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p18, int p19)
    {
        if (((p19 & 11) == 2) && (p18.getSkipping())) {
            p18.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(1628886336, p19, -1, "com.yunke.helper.assistreply.screen.AssistPanelContent.<anonymous> (AssistPanelScreen.kt:96)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2$1$5 v2_0 = androidx.compose.ui.Modifier.Companion;
            int v3_6 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(v2_0, androidx.compose.ui.unit.Dp.constructor-impl(1111228416));
            com.yunke.helper.floating.PanelWindowHandle v4_4 = this.a;
            kotlin.jvm.functions.Function3 v5_4 = this.b;
            p18.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment$Companion v7 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v8_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7.getTopStart(), 0, p18, 0);
            p18.startReplaceableGroup(-1323940314);
            int v11_14 = ((androidx.compose.ui.unit.Density) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v12_11 = ((androidx.compose.ui.unit.LayoutDirection) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v13_5 = ((androidx.compose.ui.platform.ViewConfiguration) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            float v14_1 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v15_4 = v14_1.getConstructor();
            int v3_8 = androidx.compose.ui.layout.LayoutKt.materializerOf(v3_6);
            if (p18.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p18.startReusableNode();
            if (!p18.getInserting()) {
                p18.useNode();
            } else {
                p18.createNode(v15_4);
            }
            p18.disableReusing();
            int v15_5 = androidx.compose.runtime.Updater.constructor-impl(p18);
            androidx.compose.runtime.Updater.set-impl(v15_5, v8_1, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v15_5, v11_14, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v15_5, v12_11, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v15_5, v13_5, v14_1.getSetViewConfiguration());
            p18.enableReusing();
            v3_8.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p18)), p18, Integer.valueOf(0));
            p18.startReplaceableGroup(2058660585);
            androidx.compose.foundation.layout.BoxScopeInstance v8_7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE;
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistPanelContent$lambda$0(v4_4).h(), new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2$a(v5_4), p18, 0, 0);
            com.yunke.helper.floating.PanelWindowHandle v4_2 = ((com.yunke.helper.floating.PanelWindowHandle) p18.consume(com.yunke.helper.floating.PanelWindowHandleKt.getLocalFloatingPanelWindow()));
            kotlin.jvm.functions.Function3 v5_1 = com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$slideBarGesture-d8LSEHM(androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(androidx.compose.foundation.layout.SizeKt.size-VpY3zN4(v8_7.align(v2_0, v7.getBottomCenter()), androidx.compose.ui.unit.Dp.constructor-impl(((float) 64)), androidx.compose.ui.unit.Dp.constructor-impl(((float) 22))), new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2$b(v4_2)), 1, androidx.compose.ui.unit.Dp.constructor-impl(((float) 12)), new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2$c(v5_4));
            p18.startReplaceableGroup(733328855);
            androidx.compose.runtime.SkippableUpdater v6_1 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v7.getTopStart(), 0, p18, 0);
            p18.startReplaceableGroup(-1323940314);
            androidx.compose.ui.Modifier v10_7 = ((androidx.compose.ui.unit.Density) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            int v11_10 = ((androidx.compose.ui.unit.LayoutDirection) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v12_7 = ((androidx.compose.ui.platform.ViewConfiguration) p18.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v13_0 = v14_1.getConstructor();
            kotlin.jvm.functions.Function3 v5_2 = androidx.compose.ui.layout.LayoutKt.materializerOf(v5_1);
            if (p18.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p18.startReusableNode();
            if (!p18.getInserting()) {
                p18.useNode();
            } else {
                p18.createNode(v13_0);
            }
            p18.disableReusing();
            int v13_1 = androidx.compose.runtime.Updater.constructor-impl(p18);
            androidx.compose.runtime.Updater.set-impl(v13_1, v6_1, v14_1.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v13_1, v10_7, v14_1.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v13_1, v11_10, v14_1.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v13_1, v12_7, v14_1.getSetViewConfiguration());
            p18.enableReusing();
            v5_2.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p18)), p18, Integer.valueOf(0));
            p18.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.HandleBar(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(v8_7.align(v2_0, v7.getBottomCenter()), 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 7, 0), p18, 0, 0);
            p18.endReplaceableGroup();
            p18.endNode();
            p18.endReplaceableGroup();
            p18.endReplaceableGroup();
            androidx.compose.runtime.EffectsKt.DisposableEffect(v4_2, new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2$1$5(v4_2), p18, com.yunke.helper.floating.PanelWindowHandle.l);
            p18.endReplaceableGroup();
            p18.endNode();
            p18.endReplaceableGroup();
            p18.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
