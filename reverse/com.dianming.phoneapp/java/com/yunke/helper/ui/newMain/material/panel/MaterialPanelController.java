package com.yunke.helper.ui.newMain.material.panel;
public final class MaterialPanelController {
    public static final com.yunke.helper.ui.newMain.material.panel.MaterialPanelController a = None;
    private static final kotlinx.coroutines.flow.MutableStateFlow b = None;
    private static final kotlinx.coroutines.flow.StateFlow c = None;
    private static final com.yunke.helper.ui.newMain.material.repository.MaterialRepository d = None;
    private static final kotlinx.coroutines.CoroutineScope e = None;
    private static final kotlinx.coroutines.flow.Flow f = None;
    private static final kotlinx.coroutines.flow.Flow g = None;
    private static int h = 0;
    private static final String i = "MaterialPanel";
    public static final int j;

    static MaterialPanelController()
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a = new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController();
        int v0_2 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4095, 0));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b = v0_2;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c = kotlinx.coroutines.flow.FlowKt.asStateFlow(v0_2);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.d = new com.yunke.helper.ui.newMain.material.repository.MaterialRepository();
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.e = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain().getImmediate()));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.f = kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$1(v0_2)), new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$flatMapLatest$1(0));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.g = kotlinx.coroutines.flow.FlowKt.transformLatest(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$map$2(v0_2)), new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$special$$inlined$flatMapLatest$2(0));
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.j = 8;
        return;
    }

    private MaterialPanelController()
    {
        return;
    }

    public static final synthetic int a()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.h;
    }

    public static final synthetic com.yunke.helper.ui.newMain.material.repository.MaterialRepository b()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.d;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow c()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
    }

    public static final synthetic androidx.paging.PagingConfig d(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController p0)
    {
        return p0.p();
    }

    private final void l()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v0_3 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b.getValue()).z();
        if (v0_3 != com.yunke.helper.ui.newMain.material.model.MaterialViewType.j) {
            int v1_2 = (com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.h + 1);
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.h = v1_2;
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.e, 0, 0, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$loadGroups$1(v0_3, v1_2, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    private final androidx.paging.PagingConfig p()
    {
        return new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 54, 0);
    }

    public final void e()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v2_1 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue());
        if (v2_1.q()) {
            v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v2_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3967, 0));
        }
        return;
    }

    public final boolean f(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "row");
        int v0_1 = com.yunke.helper.UiApp.mContext;
        String v2_5 = p17.p();
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController v3_8 = new java.util.ArrayList();
        String v2_7 = v2_5.iterator();
        while (v2_7.hasNext()) {
            String v4_2 = v2_7.next();
            if (((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v4_2).p() == com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c) {
                v3_8.add(v4_2);
            }
        }
        java.util.ArrayList v7_1 = new java.util.ArrayList();
        String v2_0 = v3_8.iterator();
        while(true) {
            String v4_1 = 0;
            if (!v2_0.hasNext()) {
                break;
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController v3_10 = kotlin.text.StringsKt.trim(((com.yunke.helper.ui.newMain.material.model.MaterialMsgUiModel) v2_0.next()).o()).toString();
            if (v3_10.length() > 0) {
                v4_1 = v3_10;
            }
            if (v4_1 != null) {
                v7_1.add(v4_1);
            }
        }
        String v2_1 = kotlin.collections.CollectionsKt.joinToString$default(v7_1, "\n", 0, 0, 0, 0, 0, 62, 0);
        if (kotlin.text.StringsKt.isBlank(v2_1)) {
            String v2_2 = p17.q();
            if (v2_2 != null) {
                String v2_3 = v2_2.l();
                if (v2_3 != null) {
                    v4_1 = kotlin.text.StringsKt.trim(v2_3).toString();
                }
            }
            if (v4_1 != null) {
                v2_1 = v4_1;
            } else {
                v2_1 = "";
            }
        }
        if (!kotlin.text.StringsKt.isBlank(v2_1)) {
            com.blankj.utilcode.util.v.b(v2_1);
            this.q(p17.m(), 3);
            com.yunke.common.util.a.b(v0_1, "已复制，请确认后发送");
            return 1;
        } else {
            com.yunke.common.util.a.b(v0_1, "暂无可复制的文本内容");
            return 0;
        }
    }

    public final void g()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v2_1 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue());
        if (v2_1.u()) {
            v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v2_1, 0, 0, 0, "", 0, 0, 0, 0, 0, 0, 0, 0, 4035, 0));
            return;
        } else {
            return;
        }
    }

    public final void h(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p5, kotlin.jvm.functions.Function0 p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onConsumed");
        this.q(p5.m(), 1);
        android.app.Application v0_3 = com.yunke.helper.UiApp.mContext;
        if (!((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c.getValue()).o()) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "context");
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.l(v0_3, p5.p(), p5.q());
            p6.invoke();
            return;
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "context");
            com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.p(v0_3, p5.p(), p5.q(), new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$forwardAction$1(p6));
            return;
        }
    }

    public final kotlinx.coroutines.flow.Flow i()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.f;
    }

    public final kotlinx.coroutines.flow.Flow j()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.g;
    }

    public final kotlinx.coroutines.flow.StateFlow k()
    {
        return com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.c;
    }

    public final void m(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p4, kotlin.jvm.functions.Function0 p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "row");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onConsumed");
        this.q(p4.m(), 2);
        android.app.Application v1_1 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "mContext");
        com.yunke.helper.ui.newMain.material.MaterialDownloadBridge.a.r(v1_1, p4.p(), p4.q());
        p5.invoke();
        return;
    }

    public final void n(String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "query");
        kotlinx.coroutines.flow.MutableStateFlow v0_1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v1_3 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0_1.getValue());
        if (!kotlin.text.StringsKt.isBlank(p18)) {
            v0_1.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v1_3, 0, 0, 0, p18, 0, 0, 0, 0, 0, 0, 0, 0, 4087, 0));
            return;
        } else {
            v0_1.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v1_3, 0, 0, 0, "", 0, 0, 0, 0, 0, 0, 0, 0, 4051, 0));
            return;
        }
    }

    public final void o()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        if (!((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue()).u()) {
            v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue()), 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 3947, 0));
            return;
        } else {
            return;
        }
    }

    public final void q(String p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.e, 0, 0, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$recordUse$1(p8, p9, 0), 3, 0);
        return;
    }

    public final void r()
    {
        this.l();
        return;
    }

    public final void s(Integer p18)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        do {
            boolean v1_0 = v0.getValue();
        } while(!v0.compareAndSet(v1_0, com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v1_0), 0, 0, 0, 0, 0, 0, 0, 0, p18, 0, 0, 0, 3195, 0)));
        return;
    }

    public final void t(com.yunke.helper.ui.newMain.material.model.MaterialViewType p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "viewType");
        kotlinx.coroutines.flow.MutableStateFlow v15 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v0_3 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v15.getValue());
        if (v0_3.z() != p17) {
            v15.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v0_3, 0, p17, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.collections.CollectionsKt.emptyList(), 0, 249, 0));
            this.l();
            return;
        } else {
            return;
        }
    }

    public final void u(com.yunke.helper.ui.newMain.material.model.MaterialViewType p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "viewType");
        kotlinx.coroutines.flow.MutableStateFlow v15 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v0_3 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v15.getValue());
        if (v0_3.z() != p17) {
            v15.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v0_3, 0, p17, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3193, 0));
            return;
        } else {
            return;
        }
    }

    public final void v(boolean p18)
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue()), p18, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4094, 0));
        return;
    }

    public final void w()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v2_1 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue());
        String v8 = kotlin.text.StringsKt.trim(v2_1.t()).toString();
        if (v8.length() != 0) {
            v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v2_1, 0, 0, 0, 0, 0, v8, (v2_1.v() + 1), 0, 0, 0, 0, 0, 3995, 0));
            return;
        } else {
            return;
        }
    }

    public final void x(String p19)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v0_0 = p19;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "id");
        kotlinx.coroutines.flow.MutableStateFlow v1_1 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v3_1 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v1_1.getValue());
        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_1.p(), p19)) {
            v0_0 = 0;
        }
        v1_1.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v3_1, 0, 0, v0_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4091, 0));
        return;
    }

    public final void y()
    {
        kotlinx.coroutines.flow.MutableStateFlow v0 = com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.b;
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState v2_1 = ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) v0.getValue());
        if (!v2_1.q()) {
            v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v2_1, 0, 0, 0, "", 0, 0, 0, 1, 0, 0, kotlin.collections.CollectionsKt.emptyList(), 0, 839, 0));
            this.l();
            return;
        } else {
            v0.setValue(com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState.n(v2_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3967, 0));
            return;
        }
    }
}
