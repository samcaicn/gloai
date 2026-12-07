package com.yunke.helper.ui.materialHome.aiWork.fragment;
public final class HomeIntelligentAssistantBottomHistoryFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding b;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionBottomHistoryAdapter c;
    private final kotlin.Lazy d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static HomeIntelligentAssistantBottomHistoryFragment()
    {
        return;
    }

    public HomeIntelligentAssistantBottomHistoryFragment()
    {
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment$special$$inlined$activityViewModels$default$2(this));
        this.e = new com.yunke.helper.ui.materialHome.aiWork.fragment.q(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.x(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment.w(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding o(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionBottomHistoryAdapter p(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel q(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0)
    {
        return p0.u();
    }

    public static final synthetic void r(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p0, String p1, boolean p2)
    {
        p0.y(p1, p2);
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel u()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.d.getValue());
    }

    private static final void w(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_1 = p2.u();
        int v2_3 = p2.c;
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        v0_1.m(1, v2_3.getData().size());
        return;
    }

    private static final void x(com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        kotlin.Unit v0_2 = 0;
        switch (p5.getId()) {
            case 2131363551:
                if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                    String v4_37 = p3.c;
                    if (v4_37 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_37 = 0;
                    }
                    String v4_40 = ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) v4_37.getData().get(p6));
                    if (v4_40.getAIWeChatFriendVerificationLocalityEntity() != null) {
                        com.yunke.util.j.a("aIWeChatFriendVerificationLocalityEntity===", com.yunke.util.GsonUtils.a.d(v4_40));
                        if (!android.text.TextUtils.isEmpty(v4_40.getThirdUserId())) {
                            String v6_2 = p3.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext()");
                            String v5_8 = com.yunke.repository.db.AppDB.Companion.get(v6_2).getAppInstanceDao().getAccountsByCategorySelectOnly("微信", v4_40.getThirdUserId());
                            if (v5_8 != null) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_8.getAccount(), v4_40.getThirdUserId())) {
                                    String v5_9 = v4_40.getAIWeChatFriendVerificationLocalityEntity();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_9);
                                    p3 = p3.y(v5_9.getThirdFriendName(), 1);
                                } else {
                                    String v6_6 = v4_40.getAIWeChatFriendVerificationLocalityEntity();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v6_6);
                                    p3 = p3.z(v5_8, v6_6.getThirdFriendName());
                                }
                                v0_2 = kotlin.Unit.INSTANCE;
                            }
                            if (v0_2 != null) {
                            } else {
                                String v4_2 = v4_40.getAIWeChatFriendVerificationLocalityEntity();
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
                                p3.y(v4_2.getThirdFriendName(), 1);
                            }
                        } else {
                            String v4_4 = v4_40.getAIWeChatFriendVerificationLocalityEntity();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
                            p3.y(v4_4.getThirdFriendName(), 1);
                            return;
                        }
                    } else {
                    }
                } else {
                    String v5_12 = Boolean.FALSE;
                    String v4_11 = new com.lxj.xpopup.XPopup$Builder(p3.requireContext()).M(v5_12).N(v5_12).Z(1);
                    void v3_1 = p3.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext()");
                    v4_11.r(new com.yunke.helper.dialog.PermissionDialog(v3_1)).P();
                    return;
                }
            case 2131364579:
                String v4_25 = p3.c;
                if (v4_25 != null) {
                    v0_2 = v4_25;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                String v4_29 = ((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) v0_2.getData().get(p6)).getCustomerList();
                String v5_21 = new android.content.Intent();
                v5_21.putExtra("id", ((com.yunke.common.net.entity.CustomerProfileInfoEntity) v4_29.get(0)).getId());
                v5_21.setClass(p3.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileInfoActivity);
                p3.startActivity(v5_21);
                return;
            case 2131364580:
                p3.startActivity(new android.content.Intent(p3.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity));
                return;
            case 2131364644:
                String v4_22 = new android.content.Intent();
                v4_22.setClass(p3.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity);
                p3.startActivity(v4_22);
                return;
            case 2131364653:
                String v4_1 = p3.c;
                if (v4_1 != null) {
                    v0_2 = v4_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.AiHomeIntelligentAssistantFunctionHistoryModel) v0_2.getData().get(p6)).getType(), "expansion_xhs")) {
                    p3.startActivity(new android.content.Intent(p3.requireContext(), com.yunke.helper.ui.tiktok.TokerRecordActivity));
                    return;
                } else {
                    p3.startActivity(new android.content.Intent(p3.requireContext(), com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity));
                    return;
                }
            default:
        }
        return;
    }

    private final void y(String p2, boolean p3)
    {
        com.yunke.helper.task.m4.q4(0, p2, p3);
        return;
    }

    private final void z(com.yunke.repository.db.table.AppInstanceModel p8, String p9)
    {
        com.yunke.util.j.a("aIWeChatFriendVerificationLocalityEntity===", com.yunke.util.GsonUtils.a.d(p8));
        kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment$openWxSearchNickNameMore$1(p8, this, p9, 0), 3, 0);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantBottomHistoryBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        return v1_2.getRoot();
    }

    public void onResume()
    {
        super.onResume();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.v();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v2_1 = this.u();
        int v3_1 = this.c;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_1 = 0;
        }
        v2_1.m(1, v3_1.getData().size());
        return;
    }

    public final void s()
    {
        com.hjq.window.n.m("task_execute_log");
        com.hjq.window.n.J("task_execute_log");
        com.hjq.window.n.m("task_execute_suspend");
        com.hjq.window.n.J("task_execute_suspend");
        com.hjq.window.n.m("script_task_cancel");
        com.hjq.window.n.J("script_task_cancel");
        com.hjq.window.n.m("msg_deposit_ai");
        com.hjq.window.n.J("msg_deposit_ai");
        com.yunke.helper.script.Script.a.y(0);
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener t()
    {
        return this.e;
    }

    public final void v()
    {
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_1 = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionBottomHistoryAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_2 = this.c;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.history.AiHomeIntelligentAssistantFunctionBottomHistoryAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 1, 0));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_6 = v0_5.rv;
        int[] v1_1 = this.c;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_1 = 0;
        }
        v0_6.setAdapter(v1_1);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.fragment.p(this));
        this.u().l().observe(this, new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.fragment.HomeIntelligentAssistantBottomHistoryFragment$initRv$2(this)));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_11 = this.c;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_11 = 0;
        }
        v0_11.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this.requireContext(), 2131233174, "暂无记录"));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_12 = this.c;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_12 = 0;
        }
        v0_12.addChildClickViewIds(new int[] {2131363551, 2131364653, 2131364580, 2131364579, 2131364644}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_13 = this.c;
        if (v0_13 != null) {
            v3 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.setOnItemChildClickListener(this.e);
        return;
    }
}
