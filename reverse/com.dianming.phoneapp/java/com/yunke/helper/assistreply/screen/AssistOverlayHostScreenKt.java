package com.yunke.helper.assistreply.screen;
public final class AssistOverlayHostScreenKt {
    private static final int OVERLAY_SLIDE_DURATION_MS = 200;

    public static final void AssistOverlayHostScreen(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p24, androidx.compose.runtime.Composer p25, int p26)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p24, "viewModel");
        androidx.compose.runtime.Composer v11_2 = p25.startRestartGroup(1104273633);
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(1104273633, p26, -1, "com.yunke.helper.assistreply.screen.AssistOverlayHostScreen (AssistOverlayHostScreen.kt:50)");
        }
        androidx.compose.runtime.ScopeUpdateScope v0_3 = com.yunke.helper.assistreply.AssistOverlayCoordinator.a;
        androidx.compose.runtime.State v17 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(v0_3.n(), 0, 0, 0, v11_2, 8, 7);
        androidx.compose.runtime.State v18 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(p24.b(), 0, 0, 0, v11_2, 8, 7);
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i v2_20 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(v0_3.q(), 0, 0, 0, v11_2, 8, 7);
        v11_2.startReplaceableGroup(-492369756);
        kotlin.jvm.functions.Function0 v4_4 = v11_2.rememberedValue();
        kotlin.jvm.functions.Function0 v5_9 = androidx.compose.runtime.Composer.Companion;
        if (v4_4 == v5_9.getEmpty()) {
            v4_4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(Boolean.FALSE, 0, 2, 0);
            v11_2.updateRememberedValue(v4_4);
        }
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i v2_26;
        v11_2.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v4_6 = ((androidx.compose.runtime.MutableState) v4_4);
        if (com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$0(v17) != com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.b) {
            v2_26 = 1065353216;
        } else {
            v2_26 = (((float) com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$2(v2_20)) / 1120403456);
        }
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v7_25;
        if (!com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$4(v4_6)) {
            v7_25 = 0;
        } else {
            v7_25 = 1065353216;
        }
        int v14_5;
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e v9_15;
        androidx.compose.runtime.internal.ComposableLambda v12_8 = v11_2;
        androidx.compose.runtime.Composer v11_4 = v12_8;
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i v2_29 = (v2_26 + ((1065353216 - v2_26) * com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$6(androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(v7_25, androidx.compose.animation.core.AnimationSpecKt.tween$default(200, 0, 0, 6, 0), 0, 0, 0, v12_8, 48, 28))));
        v11_4.startReplaceableGroup(-492369756);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v7_0 = v11_4.rememberedValue();
        if (v7_0 != v5_9.getEmpty()) {
            v9_15 = 0;
            v14_5 = 0;
        } else {
            v9_15 = 0;
            v14_5 = 0;
            v7_0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(1065353216, 0, 2, 0);
            v11_4.updateRememberedValue(v7_0);
        }
        v11_4.endReplaceableGroup();
        int v15_1 = ((androidx.compose.animation.core.Animatable) v7_0);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v7_1 = kotlin.Unit.INSTANCE;
        androidx.compose.runtime.EffectsKt.LaunchedEffect(v7_1, new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$a(v15_1, v14_5), v11_4, 70);
        kotlin.Unit v22 = v7_1;
        androidx.compose.runtime.ScopeUpdateScope v0_1 = v9_15;
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v7_3 = androidx.lifecycle.compose.FlowExtKt.collectAsStateWithLifecycle(v0_3.p(), 0, 0, 0, v11_4, 8, 7);
        v11_4.startReplaceableGroup(-492369756);
        int v8_3 = v11_4.rememberedValue();
        if (v8_3 == v5_9.getEmpty()) {
            v8_3 = androidx.compose.animation.core.AnimatableKt.Animatable$default(v0_1, v0_1, 2, v14_5);
            v11_4.updateRememberedValue(v8_3);
        }
        v11_4.endReplaceableGroup();
        int v8_4 = ((androidx.compose.animation.core.Animatable) v8_3);
        androidx.compose.runtime.EffectsKt.LaunchedEffect(com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$8(v7_3), new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$b(v8_4, v7_3, v14_5), v11_4, 64);
        androidx.compose.runtime.ScopeUpdateScope v0_5 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(androidx.compose.ui.Modifier.Companion, new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$c(v2_29, v15_1, v8_4));
        v11_4.startReplaceableGroup(1157296644);
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i v2_2 = v11_4.changed(v4_6);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v7_7 = v11_4.rememberedValue();
        if ((v2_2 != null) || (v7_7 == v5_9.getEmpty())) {
            v7_7 = new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$d(v4_6, v14_5);
            v11_4.updateRememberedValue(v7_7);
        }
        v11_4.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v0_6 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(v0_5, v22, ((kotlin.jvm.functions.Function2) v7_7));
        v11_4.startReplaceableGroup(733328855);
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i v2_8 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(androidx.compose.ui.Alignment.Companion.getTopStart(), 0, v11_4, 0);
        v11_4.startReplaceableGroup(-1323940314);
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v7_14 = ((androidx.compose.ui.unit.Density) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
        int v8_7 = ((androidx.compose.ui.unit.LayoutDirection) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e v9_7 = ((androidx.compose.ui.platform.ViewConfiguration) v11_4.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
        int v10_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
        androidx.compose.runtime.internal.ComposableLambda v12_2 = v10_2.getConstructor();
        androidx.compose.runtime.ScopeUpdateScope v0_7 = androidx.compose.ui.layout.LayoutKt.materializerOf(v0_6);
        if (v11_4.getApplier() == null) {
            androidx.compose.runtime.ComposablesKt.invalidApplier();
        }
        v11_4.startReusableNode();
        if (!v11_4.getInserting()) {
            v11_4.useNode();
        } else {
            v11_4.createNode(v12_2);
        }
        v11_4.disableReusing();
        androidx.compose.runtime.internal.ComposableLambda v12_3 = androidx.compose.runtime.Updater.constructor-impl(v11_4);
        androidx.compose.runtime.Updater.set-impl(v12_3, v2_8, v10_2.getSetMeasurePolicy());
        androidx.compose.runtime.Updater.set-impl(v12_3, v7_14, v10_2.getSetDensity());
        androidx.compose.runtime.Updater.set-impl(v12_3, v8_7, v10_2.getSetLayoutDirection());
        androidx.compose.runtime.Updater.set-impl(v12_3, v9_7, v10_2.getSetViewConfiguration());
        v11_4.enableReusing();
        v0_7.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(v11_4)), v11_4, Integer.valueOf(0));
        v11_4.startReplaceableGroup(2058660585);
        v11_4.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v0_10 = v11_4.rememberedValue();
        if (v0_10 == v5_9.getEmpty()) {
            v0_10 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$g.a;
            v11_4.updateRememberedValue(v0_10);
        }
        v11_4.endReplaceableGroup();
        kotlin.jvm.functions.Function0 v4_3 = ((kotlin.jvm.functions.Function0) v0_10);
        v11_4.startReplaceableGroup(-492369756);
        androidx.compose.runtime.ScopeUpdateScope v0_11 = v11_4.rememberedValue();
        if (v0_11 == v5_9.getEmpty()) {
            v0_11 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$f.a;
            v11_4.updateRememberedValue(v0_11);
        }
        v11_4.endReplaceableGroup();
        androidx.compose.runtime.ScopeUpdateScope v0_12 = ((kotlin.jvm.functions.Function0) v0_11);
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i v2_19 = (com.yunke.helper.assistreply.AssistReplyManager.a.Y().contains(com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$1(v18).k()) ^ 1);
        v11_4.startReplaceableGroup(-492369756);
        int v3_1 = v11_4.rememberedValue();
        if (v3_1 == v5_9.getEmpty()) {
            v3_1 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$h.a;
            v11_4.updateRememberedValue(v3_1);
        }
        v11_4.endReplaceableGroup();
        int v3_2 = ((kotlin.jvm.functions.Function1) v3_1);
        int v15_3 = ((com.yunke.helper.floating.PanelWindowHandle) v11_4.consume(com.yunke.helper.floating.PanelWindowHandleKt.getLocalFloatingPanelWindow()));
        kotlin.jvm.functions.Function0 v5_7 = ((android.view.View) v11_4.consume(androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView())).getResources().getDisplayMetrics();
        androidx.compose.runtime.EffectsKt.LaunchedEffect(com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$0(v17), com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$1(v18).i(), Integer.valueOf(v5_7.widthPixels), new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$1(v15_3, v5_7, v17, v18, 0), v11_4, 4096);
        androidx.compose.runtime.Composer v13_6 = v11_4;
        androidx.compose.animation.AnimatedContentKt.AnimatedContent(com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$0(v17), 0, com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$e.a, 0, "overlayRoute", androidx.compose.runtime.internal.ComposableLambdaKt.composableLambda(v11_4, 452474284, 1, new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$3(p24, v3_2, v2_19, v4_3, v0_12)), v13_6, 221568, 10);
        androidx.compose.runtime.Composer v11_1 = v13_6;
        v11_1.endReplaceableGroup();
        v11_1.endNode();
        v11_1.endReplaceableGroup();
        v11_1.endReplaceableGroup();
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        androidx.compose.runtime.ScopeUpdateScope v0_16 = v11_1.endRestartGroup();
        if (v0_16 != null) {
            v0_16.updateScope(new com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$i(p24, p26));
            return;
        } else {
            return;
        }
    }

    private static final com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind AssistOverlayHostScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind) p0.getValue());
    }

    private static final com.yunke.helper.assistreply.model.AssistUiState AssistOverlayHostScreen$lambda$1(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.assistreply.model.AssistUiState) p0.getValue());
    }

    private static final int AssistOverlayHostScreen$lambda$2(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).intValue();
    }

    private static final boolean AssistOverlayHostScreen$lambda$4(androidx.compose.runtime.MutableState p0)
    {
        return ((Boolean) p0.getValue()).booleanValue();
    }

    private static final void AssistOverlayHostScreen$lambda$5(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        p0.setValue(Boolean.valueOf(p1));
        return;
    }

    private static final float AssistOverlayHostScreen$lambda$6(androidx.compose.runtime.State p0)
    {
        return ((Number) p0.getValue()).floatValue();
    }

    private static final com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest AssistOverlayHostScreen$lambda$8(androidx.compose.runtime.State p0)
    {
        return ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) p0.getValue());
    }

    public static final synthetic com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind access$AssistOverlayHostScreen$lambda$0(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$0(p0);
    }

    public static final synthetic com.yunke.helper.assistreply.model.AssistUiState access$AssistOverlayHostScreen$lambda$1(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$1(p0);
    }

    public static final synthetic void access$AssistOverlayHostScreen$lambda$5(androidx.compose.runtime.MutableState p0, boolean p1)
    {
        com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$5(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest access$AssistOverlayHostScreen$lambda$8(androidx.compose.runtime.State p0)
    {
        return com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt.AssistOverlayHostScreen$lambda$8(p0);
    }
}
