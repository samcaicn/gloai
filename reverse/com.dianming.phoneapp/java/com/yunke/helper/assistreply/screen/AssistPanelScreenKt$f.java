package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.assistreply.viewModel.AssistPanelViewModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic int c;
    final synthetic androidx.compose.runtime.State d;
    final synthetic androidx.compose.runtime.State e;

    AssistPanelScreenKt$f(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p1, kotlin.jvm.functions.Function1 p2, int p3, androidx.compose.runtime.State p4, androidx.compose.runtime.State p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p15, int p16)
    {
        if (((p16 & 11) == 2) && (p15.getSkipping())) {
            p15.skipToGroupEnd();
            return;
        } else {
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventStart(656261623, p16, -1, "com.yunke.helper.assistreply.screen.AssistPanelContent.<anonymous> (AssistPanelScreen.kt:140)");
            }
            com.yunke.helper.assistreply.screen.AssistPanelHeaderKt.AssistPanelHeader(com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistPanelContent$lambda$0(this.d).h(), new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$f$a(this.a), p15, 0, 0);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistSuggestionList(com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistPanelContent$lambda$1(this.e), com.yunke.helper.assistreply.screen.AssistPanelScreenKt.access$AssistPanelContent$lambda$0(this.d), this.a, this.b, p15, (((this.c << 6) & 7168) | 520));
            boolean v0_10 = androidx.compose.ui.Modifier.Companion;
            androidx.compose.foundation.layout.BoxScopeInstance v1_13 = com.yunke.helper.assistreply.screen.AssistPanelScreenKt.slideBarGesture-d8LSEHM$default(androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(v0_10, 0, 1, 0), androidx.compose.ui.unit.Dp.constructor-impl(((float) 20))), 0, 0, new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$f$b(this.a), 2, 0);
            p15.startReplaceableGroup(733328855);
            androidx.compose.ui.Alignment v2_10 = androidx.compose.ui.Alignment.Companion;
            androidx.compose.runtime.SkippableUpdater v3_9 = androidx.compose.foundation.layout.BoxKt.rememberBoxMeasurePolicy(v2_10.getTopStart(), 0, p15, 0);
            p15.startReplaceableGroup(-1323940314);
            Integer v5_8 = ((androidx.compose.ui.unit.Density) p15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()));
            androidx.compose.ui.Modifier v7_4 = ((androidx.compose.ui.unit.LayoutDirection) p15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()));
            int v8_4 = ((androidx.compose.ui.platform.ViewConfiguration) p15.consume(androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()));
            int v9_2 = androidx.compose.ui.node.ComposeUiNode.Companion;
            int v10_4 = v9_2.getConstructor();
            androidx.compose.foundation.layout.BoxScopeInstance v1_14 = androidx.compose.ui.layout.LayoutKt.materializerOf(v1_13);
            if (p15.getApplier() == null) {
                androidx.compose.runtime.ComposablesKt.invalidApplier();
            }
            p15.startReusableNode();
            if (!p15.getInserting()) {
                p15.useNode();
            } else {
                p15.createNode(v10_4);
            }
            p15.disableReusing();
            int v10_0 = androidx.compose.runtime.Updater.constructor-impl(p15);
            androidx.compose.runtime.Updater.set-impl(v10_0, v3_9, v9_2.getSetMeasurePolicy());
            androidx.compose.runtime.Updater.set-impl(v10_0, v5_8, v9_2.getSetDensity());
            androidx.compose.runtime.Updater.set-impl(v10_0, v7_4, v9_2.getSetLayoutDirection());
            androidx.compose.runtime.Updater.set-impl(v10_0, v8_4, v9_2.getSetViewConfiguration());
            p15.enableReusing();
            v1_14.invoke(androidx.compose.runtime.SkippableUpdater.box-impl(androidx.compose.runtime.SkippableUpdater.constructor-impl(p15)), p15, Integer.valueOf(0));
            p15.startReplaceableGroup(2058660585);
            com.yunke.helper.assistreply.screen.AssistPanelScreenKt.FoldSlideIcon(androidx.compose.foundation.layout.PaddingKt.padding-qDBjuR0$default(androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE.align(v0_10, v2_10.getBottomCenter()), 0, 0, 0, androidx.compose.ui.unit.Dp.constructor-impl(((float) 4)), 7, 0), p15, 0, 0);
            p15.endReplaceableGroup();
            p15.endNode();
            p15.endReplaceableGroup();
            p15.endReplaceableGroup();
            if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
                androidx.compose.runtime.ComposerKt.traceEventEnd();
            }
            return;
        }
    }
}
