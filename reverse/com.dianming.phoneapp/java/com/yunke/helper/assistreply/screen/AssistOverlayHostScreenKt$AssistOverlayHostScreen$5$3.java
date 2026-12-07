package com.yunke.helper.assistreply.screen;
final class AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function4 {
    final synthetic com.yunke.helper.assistreply.viewModel.AssistPanelViewModel a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic kotlin.jvm.functions.Function0 e;

    AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$3(com.yunke.helper.assistreply.viewModel.AssistPanelViewModel p1, kotlin.jvm.functions.Function1 p2, boolean p3, kotlin.jvm.functions.Function0 p4, kotlin.jvm.functions.Function0 p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(4);
        return;
    }

    public final void a(androidx.compose.animation.AnimatedVisibilityScope p3, com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind p4, androidx.compose.runtime.Composer p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$this$AnimatedContent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "kind");
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventStart(452474284, p6, -1, "com.yunke.helper.assistreply.screen.AssistOverlayHostScreen.<anonymous>.<anonymous> (AssistOverlayHostScreen.kt:171)");
        }
        kotlin.jvm.functions.Function0 v3_2 = com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$3$WhenMappings.a[p4.ordinal()];
        if (v3_2 == 1) {
            p5.startReplaceableGroup(-2085955597);
            androidx.compose.foundation.layout.BoxKt.Box(androidx.compose.ui.Modifier.Companion, p5, 6);
            p5.endReplaceableGroup();
        } else {
            if (v3_2 == 2) {
                p5.startReplaceableGroup(-2085955505);
                com.yunke.helper.assistreply.screen.AssistPanelScreenKt.AssistPanelContent(this.a, this.b, p5, 56, 0);
                p5.endReplaceableGroup();
            } else {
                if (v3_2 == 3) {
                    p5.startReplaceableGroup(-2085955393);
                    com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.MaterialPanelContent(com.yunke.helper.assistreply.screen.AssistOverlayHostScreenKt$AssistOverlayHostScreen$5$3$a.a, p5, 6);
                    p5.endReplaceableGroup();
                } else {
                    if (v3_2 == 4) {
                        p5.startReplaceableGroup(-2085954602);
                        if (!this.c) {
                            p5.startReplaceableGroup(-2085954462);
                            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchResultContent(this.d, 0, p5, 54, 0);
                            p5.endReplaceableGroup();
                        } else {
                            p5.startReplaceableGroup(-2085954584);
                            com.yunke.helper.ui.newMain.material.match.MatchResultContentKt.MatchResultContent(this.d, this.e, p5, 54, 0);
                            p5.endReplaceableGroup();
                        }
                        p5.endReplaceableGroup();
                    } else {
                        p5.startReplaceableGroup(-2085954345);
                        p5.endReplaceableGroup();
                    }
                }
            }
        }
        if (androidx.compose.runtime.ComposerKt.isTraceInProgress()) {
            androidx.compose.runtime.ComposerKt.traceEventEnd();
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3, Object p4)
    {
        this.a(((androidx.compose.animation.AnimatedVisibilityScope) p1), ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind) p2), ((androidx.compose.runtime.Composer) p3), ((Number) p4).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
