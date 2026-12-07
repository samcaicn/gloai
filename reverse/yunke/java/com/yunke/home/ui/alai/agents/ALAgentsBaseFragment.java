package com.yunke.home.ui.alai.agents;
public final class ALAgentsBaseFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$Companion Companion;
    public com.yunke.home.ui.newai.agents.AgentAdapter a;
    public String b;
    public final kotlin.c c;
    public boolean d;

    static ALAgentsBaseFragment()
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.Companion = new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$Companion(0);
        return;
    }

    public ALAgentsBaseFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.alai.agents.ALAgentsViewModel), new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.Y(p0, p1, p2);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.T(p0);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.Q(p0, p1, p2, p3);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.R(p0, p1, p2, p3);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.S(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.home.ui.newai.agents.AgentAdapter F(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0)
    {
        return p0.a;
    }

    public static final synthetic void G(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0)
    {
        p0.N();
        return;
    }

    public static final synthetic boolean H(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void I(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, java.util.List p1)
    {
        p0.U(p1);
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, String p1)
    {
        p0.b = p1;
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, boolean p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, String p1)
    {
        p0.Z(p1);
        return;
    }

    private final void P()
    {
        com.yunke.home.ui.newai.agents.AgentAdapter v3 = 0;
        this.a = new com.yunke.home.ui.newai.agents.AgentAdapter(0, 1, 0);
        ((com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding) this.getVb()).rv.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 2));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_3 = ((com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding) this.getVb()).rv;
        androidx.recyclerview.widget.RecyclerView$Adapter v5_1 = this.M();
        int v7 = this.a;
        if (v7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v7 = 0;
        }
        androidx.recyclerview.widget.RecyclerView$Adapter[] v6_1 = new androidx.recyclerview.widget.RecyclerView$Adapter[2];
        v6_1[0] = v5_1;
        v6_1[1] = v7;
        v0_3.setAdapter(new androidx.recyclerview.widget.ConcatAdapter(v6_1));
        this.O().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$a(new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$initRv$1(this)));
        this.O().j().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$a(new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$initRv$2(this)));
        this.O().l().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$a(new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$initRv$3(this)));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v0_11 = 0;
        }
        v0_11.addOnItemChildClickListener(com.yunke.home.R$id.iv_choose, new com.yunke.home.ui.alai.agents.b(this));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v0_13 = 0;
        }
        v0_13.addOnItemChildClickListener(com.yunke.home.R$id.tv_chat, new com.yunke.home.ui.alai.agents.c(this));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_15 = this.a;
        if (v0_15 != null) {
            v3 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        v3.addOnItemChildClickListener(com.yunke.home.R$id.sl_setting, new com.yunke.home.ui.alai.agents.d(this));
        ((com.yunke.home.databinding.FragmentAiNumericalEmployeesBinding) this.getVb()).srlRefresh.setOnRefreshListener(new com.yunke.home.ui.alai.agents.e(this));
        return;
    }

    public static final void Q(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        com.yunke.home.model.response.Agent v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v2_1 = 0;
        }
        com.yunke.home.model.response.Agent v2_3 = ((com.yunke.home.model.response.Agent) v2_1.getItem(p4));
        if (v2_3 != null) {
            p1.O().d(v2_3);
        }
        return;
    }

    public static final void R(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        String v2_3 = ((com.yunke.home.model.response.Agent) p2.getItem(p4));
        if (v2_3 != null) {
            android.content.Context v1_1 = p1.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            com.yunke.home.ui.newai.agents.chat.DigitalEmployeeChatActivity.Companion.start(v1_1, v2_3.getId(), v2_3.getName(), v2_3.getAvatar());
            return;
        } else {
            return;
        }
    }

    public static final void S(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 1>");
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment v2_1 = p1.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v2_1 = 0;
        }
        com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment v2_3 = ((com.yunke.home.model.response.Agent) v2_1.getItem(p4));
        if (v2_3 != null) {
            com.yunke.home.ui.newai.agents.AgentOptionBottomSheetFragment.Companion.newInstance(v2_3.getId(), p4).show(p1.getParentFragmentManager(), "ALAgentOptionBottomSheet");
            return;
        } else {
            return;
        }
    }

    public static final void T(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.N();
        return;
    }

    public static final void W(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p1, String p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "bundle");
        String v2_3 = p3.getString("agent_id");
        if (v2_3 != null) {
            boolean v3_1 = p1.b;
            if (!v3_1) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseId");
                v3_1 = 0;
            }
            boolean v3_3 = kotlin.jvm.internal.Intrinsics.areEqual(v2_3, v3_1);
            p1.d = v3_3;
            p1.O().f(v2_3, v3_3);
            return;
        } else {
            return;
        }
    }

    public static final void Y(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p4, String p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "bundle");
        String v5_6 = p6.getInt("position", -1);
        if (v5_6 >= null) {
            com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity$Companion v6_1 = p4.a;
            String v0_1 = 0;
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v6_1 = 0;
            }
            String v5_2 = ((com.yunke.home.model.response.Agent) v6_1.getItem(v5_6));
            if (v5_2 != null) {
                android.content.Context v1 = p4.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
                String v2_1 = com.blankj.utilcode.util.i.g(v5_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "toJson(...)");
                String v5_3 = v5_2.getId();
                boolean v4_1 = p4.b;
                if (v4_1) {
                    v0_1 = v4_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseId");
                }
                com.yunke.home.ui.newai.agents.create.ALCreateAgentActivity.Companion.startForEdit(v1, v2_1, kotlin.jvm.internal.Intrinsics.areEqual(v5_3, v0_1));
                return;
            }
        }
        return;
    }

    public static synthetic void z(com.yunke.home.ui.alai.agents.ALAgentsBaseFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.alai.agents.ALAgentsBaseFragment.W(p0, p1, p2);
        return;
    }

    public final androidx.recyclerview.widget.RecyclerView$Adapter M()
    {
        return new com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$buildCreateCardAdapter$1(this);
    }

    public final void N()
    {
        this.O().h();
        return;
    }

    public final com.yunke.home.ui.alai.agents.ALAgentsViewModel O()
    {
        return ((com.yunke.home.ui.alai.agents.ALAgentsViewModel) this.c.getValue());
    }

    public final void U(java.util.List p6)
    {
        com.yunke.home.model.response.Agent v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseId");
            v0_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            java.util.Iterator v6_1 = p6.iterator();
            while (v6_1.hasNext()) {
                com.yunke.home.model.response.Agent v0_3 = ((com.yunke.home.model.response.Agent) v6_1.next());
                boolean v3_0 = this.b;
                if (!v3_0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("chooseId");
                    v3_0 = 0;
                }
                v0_3.setChoose(kotlin.jvm.internal.Intrinsics.areEqual(v3_0, v0_3.getId()));
            }
        }
        return;
    }

    public final void V()
    {
        this.getParentFragmentManager().setFragmentResultListener("agent_option_request_delete", this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.agents.f(this));
        return;
    }

    public final void X()
    {
        this.getParentFragmentManager().setFragmentResultListener("agent_option_request_edit", this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.agents.a(this));
        return;
    }

    public final void Z(String p14)
    {
        com.yunke.home.ui.dialog.CommonDialog v1_3 = Boolean.FALSE;
        y1.a$a v0_1 = new y1.a$a(this.requireContext()).i(v1_3).p(v1_3).h(0);
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        v0_1.d(new com.yunke.home.ui.dialog.CommonDialog(v2, "提示", p14, 0, 0, "确定", 0, com.yunke.home.ui.alai.agents.ALAgentsBaseFragment$showErrorDialog$1.INSTANCE, 0, 336, 0)).J();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        String v2_2;
        super.onCreate(p2);
        String v2_1 = this.getArguments();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getString("id");
        }
        if (v2_2 == null) {
            v2_2 = "";
        }
        this.b = v2_2;
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.N();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.P();
        this.V();
        this.X();
        return;
    }
}
