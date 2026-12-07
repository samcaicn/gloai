package com.yunke.helper.assistreply;
public final class AssistOverlayCoordinator {
    public static final com.yunke.helper.assistreply.AssistOverlayCoordinator a = None;
    private static final String b = "AssistReply";
    private static final android.os.Handler c = None;
    private static final kotlinx.coroutines.CoroutineScope d = None;
    private static final kotlinx.coroutines.flow.MutableStateFlow e = None;
    private static final kotlinx.coroutines.flow.StateFlow f = None;
    private static final kotlinx.coroutines.flow.MutableStateFlow g = None;
    private static final kotlinx.coroutines.flow.StateFlow h = None;
    private static final kotlinx.coroutines.flow.MutableStateFlow i = None;
    private static final kotlinx.coroutines.flow.StateFlow j = None;
    private static long k = 0;
    private static kotlinx.coroutines.Job l = None;
    private static final long m = 500;
    private static final kotlinx.coroutines.flow.StateFlow n = None;
    private static final String o = "被素材库面板替换";
    public static final int p = 100;
    public static final int q = 30;
    private static final kotlinx.coroutines.flow.MutableStateFlow r;
    private static final kotlinx.coroutines.flow.StateFlow s;
    public static final int t;

    static AssistOverlayCoordinator()
    {
        int v0_1 = new com.yunke.helper.assistreply.AssistOverlayCoordinator();
        com.yunke.helper.assistreply.AssistOverlayCoordinator.a = v0_1;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.c = new android.os.Handler(android.os.Looper.getMainLooper());
        kotlinx.coroutines.CoroutineScope v3_2 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0).plus(kotlinx.coroutines.Dispatchers.getMain().getImmediate()));
        com.yunke.helper.assistreply.AssistOverlayCoordinator.d = v3_2;
        int v1_2 = Boolean.FALSE;
        int v4_0 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(v1_2);
        com.yunke.helper.assistreply.AssistOverlayCoordinator.e = v4_0;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.f = v4_0;
        int v1_3 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(v1_2);
        com.yunke.helper.assistreply.AssistOverlayCoordinator.g = v1_3;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.h = v1_3;
        int v5_0 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(0);
        com.yunke.helper.assistreply.AssistOverlayCoordinator.i = v5_0;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.j = v5_0;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.n = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.combine(v0_1.o().a0(), v4_0, v1_3, v5_0, new com.yunke.helper.assistreply.AssistOverlayCoordinator$b(0)), v3_2, kotlinx.coroutines.flow.SharingStarted.Companion.getEagerly(), com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.a);
        kotlinx.coroutines.BuildersKt.launch$default(v3_2, 0, 0, new com.yunke.helper.assistreply.AssistOverlayCoordinator$a(0), 3, 0);
        int v0_10 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(kotlin.ranges.RangesKt.coerceIn(com.yunke.common.utils.b0.e("key_assist_panel_alpha", 100), 30, 100)));
        com.yunke.helper.assistreply.AssistOverlayCoordinator.r = v0_10;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.s = v0_10;
        com.yunke.helper.assistreply.AssistOverlayCoordinator.t = 8;
        return;
    }

    private AssistOverlayCoordinator()
    {
        return;
    }

    public static synthetic void A(com.yunke.helper.assistreply.AssistOverlayCoordinator p0, boolean p1, kotlin.jvm.functions.Function0 p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.z(p1, p2);
        return;
    }

    private static final void B(kotlin.jvm.functions.Function0 p13, boolean p14)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "$action");
        int v0_1 = com.yunke.helper.assistreply.AssistOverlayCoordinator.i;
        if (v0_1.getValue() == null) {
            if (com.yunke.helper.floating.FloatingPanelManager.a.i("assist_overlay_panel")) {
                com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind v1_8;
                if (!((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.g.getValue()).booleanValue()) {
                    if (!((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.e.getValue()).booleanValue()) {
                        v1_8 = com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.b;
                    } else {
                        v1_8 = com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.c;
                    }
                } else {
                    v1_8 = com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayKind.d;
                }
                boolean v5 = v1_8;
                long v3_1 = (com.yunke.helper.assistreply.AssistOverlayCoordinator.k + 1);
                com.yunke.helper.assistreply.AssistOverlayCoordinator.k = v3_1;
                com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest v2_1 = new com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest(v3_1, v5, p14, p13);
                v0_1.setValue(v2_1);
                String v13_1 = com.yunke.helper.assistreply.AssistOverlayCoordinator.l;
                if (v13_1 != null) {
                    kotlinx.coroutines.Job$DefaultImpls.cancel$default(v13_1, 0, 1, 0);
                }
                com.yunke.helper.assistreply.AssistOverlayCoordinator.l = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.helper.assistreply.AssistOverlayCoordinator.d, 0, 0, new com.yunke.helper.assistreply.AssistOverlayCoordinator$g(v2_1, 0), 3, 0);
                String v13_4 = new StringBuilder();
                v13_4.append("AssistReply [OVERLAY] 退出门请求 kind=");
                v13_4.append(v5);
                v13_4.append(" cancellable=");
                v13_4.append(p14);
                com.yunke.util.j.d(v13_4.toString());
                return;
            } else {
                p13.invoke();
                return;
            }
        } else {
            return;
        }
    }

    public static synthetic void a()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.y();
        return;
    }

    public static synthetic void b(kotlin.jvm.functions.Function0 p0, boolean p1)
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.B(p0, p1);
        return;
    }

    public static synthetic void c()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.w();
        return;
    }

    public static synthetic void d()
    {
        com.yunke.helper.assistreply.AssistOverlayCoordinator.u();
        return;
    }

    public static final synthetic void e(com.yunke.helper.assistreply.AssistOverlayCoordinator p0)
    {
        p0.j();
        return;
    }

    public static final synthetic com.yunke.helper.assistreply.AssistReplyManager f(com.yunke.helper.assistreply.AssistOverlayCoordinator p0)
    {
        return p0.o();
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow g()
    {
        return com.yunke.helper.assistreply.AssistOverlayCoordinator.g;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow h()
    {
        return com.yunke.helper.assistreply.AssistOverlayCoordinator.e;
    }

    public static final synthetic kotlinx.coroutines.flow.MutableStateFlow i()
    {
        return com.yunke.helper.assistreply.AssistOverlayCoordinator.i;
    }

    private final void j()
    {
        String v0_0 = com.yunke.helper.assistreply.AssistOverlayCoordinator.i;
        int v1_1 = ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) v0_0.getValue());
        if ((v1_1 != 0) && (v1_1.b())) {
            v0_0.setValue(0);
            String v0_1 = com.yunke.helper.assistreply.AssistOverlayCoordinator.l;
            if (v0_1 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_1, 0, 1, 0);
            }
            com.yunke.helper.assistreply.AssistOverlayCoordinator.l = 0;
            com.yunke.util.j.d("AssistReply [OVERLAY] 退出门撤销（关闭动作丢弃，滑出中断回位）");
            return;
        } else {
            return;
        }
    }

    private final com.yunke.helper.assistreply.AssistReplyManager o()
    {
        return com.yunke.helper.assistreply.AssistReplyManager.a;
    }

    private static final void u()
    {
        com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.assistreply.AssistReplyPanelKt.getAssistOverlayPanel());
        return;
    }

    private static final void w()
    {
        com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.assistreply.AssistReplyPanelKt.getAssistOverlayPanel());
        return;
    }

    private static final void y()
    {
        com.yunke.helper.floating.FloatingPanelManager.a.m(com.yunke.helper.assistreply.AssistReplyPanelKt.getAssistOverlayPanel());
        return;
    }

    public final void C(int p3)
    {
        String v3_3 = kotlin.ranges.RangesKt.coerceIn(p3, 30, 100);
        StringBuilder v0_5 = com.yunke.helper.assistreply.AssistOverlayCoordinator.r;
        if (((Number) v0_5.getValue()).intValue() != v3_3) {
            v0_5.setValue(Integer.valueOf(v3_3));
            com.yunke.common.utils.b0.q("key_assist_panel_alpha", v3_3);
            if ((v3_3 % 10) == 0) {
                StringBuilder v0_4 = new StringBuilder();
                v0_4.append("AssistReply [OVERLAY] panelAlpha=");
                v0_4.append(v3_3);
                v0_4.append("%");
                com.yunke.util.j.d(v0_4.toString());
            }
        }
        return;
    }

    public final void k()
    {
        if (((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.g.getValue()).booleanValue()) {
            com.yunke.helper.assistreply.AssistOverlayCoordinator.A(this, 0, com.yunke.helper.assistreply.AssistOverlayCoordinator$c.a, 1, 0);
            return;
        } else {
            return;
        }
    }

    public final void l()
    {
        String v0_0 = com.yunke.helper.assistreply.AssistOverlayCoordinator.g;
        if (((Boolean) v0_0.getValue()).booleanValue()) {
            v0_0.setValue(Boolean.FALSE);
            com.yunke.helper.ui.newMain.material.match.MatchResultController.a.b();
            com.yunke.util.j.d("AssistReply [OVERLAY] closeMatchBackToAssist（清命中态，派流回落 ASSIST 不拆窗）");
            return;
        } else {
            return;
        }
    }

    public final void m()
    {
        if (((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.e.getValue()).booleanValue()) {
            com.yunke.helper.assistreply.AssistOverlayCoordinator.A(this, 0, com.yunke.helper.assistreply.AssistOverlayCoordinator$d.a, 1, 0);
            return;
        } else {
            return;
        }
    }

    public final kotlinx.coroutines.flow.StateFlow n()
    {
        return com.yunke.helper.assistreply.AssistOverlayCoordinator.n;
    }

    public final kotlinx.coroutines.flow.StateFlow p()
    {
        return com.yunke.helper.assistreply.AssistOverlayCoordinator.j;
    }

    public final kotlinx.coroutines.flow.StateFlow q()
    {
        return com.yunke.helper.assistreply.AssistOverlayCoordinator.s;
    }

    public final void r(long p5)
    {
        int v0_0 = com.yunke.helper.assistreply.AssistOverlayCoordinator.i;
        com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest v1_1 = ((com.yunke.helper.assistreply.AssistOverlayCoordinator$OverlayExitRequest) v0_0.getValue());
        if ((v1_1 != null) && (v1_1.c() == p5)) {
            v0_0.setValue(0);
            kotlinx.coroutines.Job v6 = com.yunke.helper.assistreply.AssistOverlayCoordinator.l;
            if (v6 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v6, 0, 1, 0);
            }
            com.yunke.helper.assistreply.AssistOverlayCoordinator.l = 0;
            v1_1.a().invoke();
            return;
        } else {
            return;
        }
    }

    public final void s()
    {
        if (((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.e.getValue()).booleanValue()) {
            this.z(0, com.yunke.helper.assistreply.AssistOverlayCoordinator$e.a);
        }
        if (((Boolean) com.yunke.helper.assistreply.AssistOverlayCoordinator.g.getValue()).booleanValue()) {
            this.z(0, com.yunke.helper.assistreply.AssistOverlayCoordinator$f.a);
        }
        com.yunke.helper.assistreply.AssistReplyManager.T(this.o(), "无障碍脚本执行", 0, 2, 0);
        return;
    }

    public final void t(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hits");
        this.j();
        com.yunke.helper.assistreply.AssistOverlayCoordinator.g.setValue(Boolean.TRUE);
        com.yunke.helper.ui.newMain.material.match.MatchResultController.a.f(p3);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.v(1);
        com.yunke.helper.assistreply.AssistOverlayCoordinator.c.post(new com.yunke.helper.assistreply.c());
        String v3_1 = p3.size();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("AssistReply [OVERLAY] openMatch hits=");
        v0_3.append(v3_1);
        com.yunke.util.j.d(v0_3.toString());
        return;
    }

    public final void v(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "rows");
        this.j();
        com.yunke.helper.assistreply.AssistOverlayCoordinator.g.setValue(Boolean.TRUE);
        com.yunke.helper.ui.newMain.material.match.MatchResultController.a.g(p3);
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.v(1);
        com.yunke.helper.assistreply.AssistOverlayCoordinator.c.post(new com.yunke.helper.assistreply.a());
        String v3_1 = p3.size();
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("AssistReply [OVERLAY] openMatchFromAssist rows=");
        v0_3.append(v3_1);
        com.yunke.util.j.d(v0_3.toString());
        return;
    }

    public final void x(boolean p4)
    {
        this.j();
        StringBuilder v0_0 = com.yunke.helper.assistreply.AssistOverlayCoordinator.e;
        if (!((Boolean) v0_0.getValue()).booleanValue()) {
            String v1_11 = com.yunke.helper.assistreply.AssistOverlayCoordinator.g;
            if (((Boolean) v1_11.getValue()).booleanValue()) {
                v1_11.setValue(Boolean.FALSE);
                com.yunke.helper.ui.newMain.material.match.MatchResultController.a.b();
                com.yunke.util.j.d("AssistReply [OVERLAY] openMaterial：命中浮层让位（后开者胜，命中集清态）");
            }
            com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.v(p4);
            v0_0.setValue(Boolean.TRUE);
            com.yunke.helper.assistreply.AssistOverlayCoordinator.c.post(new com.yunke.helper.assistreply.d());
            if (this.o().h0()) {
                this.o().S("被素材库面板替换", 0);
            }
            StringBuilder v0_6 = new StringBuilder();
            v0_6.append("AssistReply [OVERLAY] openMaterial chatDirectSend=");
            v0_6.append(p4);
            com.yunke.util.j.d(v0_6.toString());
            return;
        } else {
            com.yunke.util.j.d("AssistReply [OVERLAY] openMaterial 幂等跳过（面板已开启）");
            return;
        }
    }

    public final void z(boolean p3, kotlin.jvm.functions.Function0 p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "action");
        com.yunke.helper.assistreply.AssistOverlayCoordinator.c.post(new com.yunke.helper.assistreply.b(p4, p3));
        return;
    }
}
