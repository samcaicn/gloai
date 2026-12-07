package com.yunke.helper.ui.newMain.material.match;
public final class MatchResultController {
    public static final com.yunke.helper.ui.newMain.material.match.MatchResultController a = None;
    private static final String b = "MatchResult";
    private static final kotlinx.coroutines.flow.MutableStateFlow c;
    private static final kotlinx.coroutines.flow.StateFlow d;
    private static final kotlinx.coroutines.CoroutineScope e;
    public static final int f;

    static MatchResultController()
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultController.a = new com.yunke.helper.ui.newMain.material.match.MatchResultController();
        int v0_2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState(0, 0, 0, 7, 0));
        com.yunke.helper.ui.newMain.material.match.MatchResultController.c = v0_2;
        com.yunke.helper.ui.newMain.material.match.MatchResultController.d = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_2);
        com.yunke.helper.ui.newMain.material.match.MatchResultController.e = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain().getImmediate()));
        com.yunke.helper.ui.newMain.material.match.MatchResultController.f = 8;
        return;
    }

    private MatchResultController()
    {
        return;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow a()
    {
        return com.yunke.helper.ui.newMain.material.match.MatchResultController.c;
    }

    public final void b()
    {
        com.yunke.helper.ui.newMain.material.match.MatchResultController.c.setValue(new com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState(0, 0, 0, 7, 0));
        return;
    }

    public final void c(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p2, kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onConsumed");
        if (com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.f(p2)) {
            p3.invoke();
        }
        return;
    }

    public final void d(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p2, kotlin.jvm.functions.Function0 p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onConsumed");
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.h(p2, p3);
        return;
    }

    public final kotlinx.coroutines.flow.StateFlow e()
    {
        return com.yunke.helper.ui.newMain.material.match.MatchResultController.d;
    }

    public final void f(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "hits");
        com.yunke.helper.ui.newMain.material.match.MatchResultController.c.setValue(new com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState(0, 0, 0, 7, 0));
        if (!p8.isEmpty()) {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.newMain.material.match.MatchResultController.e, 0, 0, new com.yunke.helper.ui.newMain.material.match.MatchResultController$load$1(p8, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void g(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "rows");
        com.yunke.helper.ui.newMain.material.match.MatchResultController.c.setValue(new com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState(p5, 0, 1));
        String v5_2 = p5.size();
        String v0_2 = new StringBuilder();
        v0_2.append("命中浮层直载 rows=");
        v0_2.append(v5_2);
        com.yunke.util.j.c("MatchResult", v0_2.toString());
        return;
    }

    public final void h(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "id");
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = com.yunke.helper.ui.newMain.material.match.MatchResultController.c;
        if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) v0_1.getValue()).f(), p9)) {
            p9 = 0;
        }
        v0_1.setValue(com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState.e(((com.yunke.helper.ui.newMain.material.match.MatchResultController$UiState) v0_1.getValue()), 0, p9, 0, 5, 0));
        return;
    }
}
