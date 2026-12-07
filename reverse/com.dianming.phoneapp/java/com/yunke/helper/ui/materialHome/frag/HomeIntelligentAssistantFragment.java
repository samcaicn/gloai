package com.yunke.helper.ui.materialHome.frag;
public final class HomeIntelligentAssistantFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    private static final com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$Companion l = None;
    public static final int m = 0;
    private static final long n = 60000;
    private com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantNewBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private final kotlin.Lazy e;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiHomeIntelligentAssistantFuntionAdapter f;
    private boolean g;
    private com.chad.library.adapter.base.listener.OnItemClickListener h;
    private int i;
    private com.yunke.repository.model.GetChooseEnterpriseBodyModel j;
    private boolean k;

    static HomeIntelligentAssistantFragment()
    {
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.l = new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$Companion(0);
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.m = 8;
        return;
    }

    public HomeIntelligentAssistantFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$activityViewModels$default$2(this));
        com.yunke.helper.ui.materialHome.frag.a v0_2 = new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$viewModels$default$3(v0_2, this));
        com.yunke.helper.ui.materialHome.frag.a v0_5 = new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$viewModels$default$4(this);
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$viewModels$default$5(v0_5), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$special$$inlined$viewModels$default$6(v0_5, this));
        this.h = new com.yunke.helper.ui.materialHome.frag.a(this);
        return;
    }

    public static final synthetic void A(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void B(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, boolean p1)
    {
        p0.X(p1);
        return;
    }

    public static final synthetic void C(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, com.yunke.repository.model.GetChooseEnterpriseBodyModel p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void D(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void E(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void F(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, int p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void G(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        p0.g0();
        return;
    }

    private final void H()
    {
        this.M().e0(0);
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel I()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel) this.e.getValue());
    }

    private final void J(String p4)
    {
        android.widget.TextView v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.TextView v0_2 = v0_0.tvChooseTechnical;
        kotlin.text.Regex v1_3 = new StringBuilder();
        v1_3.append("已选择");
        v1_3.append(p4);
        v0_2.setText(new kotlin.text.Regex("(.{9})").replace(v1_3.toString(), "$1\n"));
        return;
    }

    private final void L()
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiTaskQueueListViewModel v0_0 = com.yunke.helper.autoTask.AiTaskAutoUtil.a;
        if ((v0_0.Z0()) && (!v0_0.R0())) {
            com.yunke.util.j.a("AutoTaskQueueService==", "获取视频号互动配置，接口调用");
            this.I().g();
        }
        if ((v0_0.X0()) && (!v0_0.Q0())) {
            com.yunke.util.j.a("AutoTaskQueueService==", "获取视频号互动配置，接口调用2");
            this.I().f();
        }
        if ((v0_0.a1()) && (!v0_0.S0())) {
            com.yunke.util.j.a("AutoTaskQueueService==", "获取视频号互动配置，接口调用1");
            this.I().h();
        }
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel M()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.c.getValue());
    }

    private final com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel N()
    {
        return ((com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel) this.d.getValue());
    }

    private final void P()
    {
        this.f = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiHomeIntelligentAssistantFuntionAdapter();
        com.chad.library.adapter.base.listener.OnItemClickListener v0_5 = this.b;
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiHomeIntelligentAssistantFuntionAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvFuntion.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 0, 0));
        com.chad.library.adapter.base.listener.OnItemClickListener v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_3 = v0_2.treeIndicator;
        String v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        String v3_3 = v3_2.rvFuntion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.rvFuntion");
        v0_3.b(v3_3);
        com.chad.library.adapter.base.listener.OnItemClickListener v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_6 = v0_4.rvFuntion;
        int v1_0 = this.f;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_6.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemClickListener v0_7 = this.f;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemClickListener(this.h);
        return;
    }

    private final void R()
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vpBottom.setAdapter(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initVp$1(this));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vpBottom.setUserInputEnabled(0);
        return;
    }

    private final void T()
    {
        this.M().t().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$1(this)));
        this.N().N().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$2(this)));
        this.N().X().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$3(this)));
        this.M().T().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$4(this)));
        this.M().N().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$5(this)));
        this.M().I().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$6(this)));
        this.M().q().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$7(this)));
        this.M().R().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$initliveData$8(this)));
        return;
    }

    private final boolean U(boolean p6)
    {
        if (((p6 == null) || ((com.hjq.permissions.g0.j(this.requireContext(), new String[] {"android.permission.SYSTEM_ALERT_WINDOW"}))) && (com.hjq.permissions.g0.j(this.requireContext(), new String[] {"android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"}))))) && (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            if (this.M().Y()) {
                return 1;
            } else {
                com.yunke.util.j.a("isAccordWith", "2");
                return 0;
            }
        } else {
            if (p6 != null) {
                androidx.fragment.app.FragmentActivity v3_6 = Boolean.FALSE;
                String v6_8 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity()).M(v3_6).N(v3_6).Z(1);
                androidx.fragment.app.FragmentActivity v3_7 = this.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "requireActivity()");
                v6_8.r(new com.yunke.helper.dialog.PermissionDialog(v3_7)).P();
            }
            com.yunke.util.j.a("isAccordWith", "1");
            return 0;
        }
    }

    private static final void V(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        android.content.Intent v1_14 = p0.f;
        if (v1_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_14 = 0;
        }
        switch (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$WhenMappings.a[((com.yunke.helper.enums.HomeIntelligentAssistantFunctionModel) v1_14.getItem(p3)).j().ordinal()]) {
            case 1:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.k0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity));
                }
                break;
            case 2:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.k0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiSnsActivity));
                    return;
                }
            case 3:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentActivity));
                    return;
                }
            case 4:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentActivity));
                    return;
                }
            case 5:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentActivity));
                    return;
                }
            case 6:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.k0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiCustomerProfileAnalysisActivity));
                    return;
                }
            case 7:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowUpNewActivity));
                    return;
                }
            case 8:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.k0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiWeChatAutoFriendVerificationActivity));
                    return;
                }
            case 9:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiXHSGrowUpActivity));
                    return;
                }
            case 10:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity));
                    return;
                }
            case 11:
                if (com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.i0(p0, 0, 1, 0)) {
                } else {
                    p0.startActivity(new android.content.Intent(p0.requireContext(), com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity));
                    return;
                }
            default:
        }
        return;
    }

    private final void W()
    {
        this.M().e0(1);
        return;
    }

    private final void X(boolean p6)
    {
        int v0_5 = com.yunke.common.utils.b0.h("key_custody_time", "");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v2_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_5)) {
            int v0_1 = com.yunke.util.GsonUtils.a.a(v0_5, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v2_1 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v0_1);
        }
        v2_1.p(Boolean.valueOf(p6));
        v2_1.q(Boolean.valueOf(p6));
        if (p6 == null) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
        } else {
            v2_1.j(System.currentTimeMillis());
        }
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v2_1));
        return;
    }

    private final void Z(android.view.View p7, long p8, kotlin.jvm.functions.Function0 p10)
    {
        p7.setOnClickListener(new com.yunke.helper.ui.materialHome.frag.b(new kotlin.jvm.internal.Ref$LongRef(), p8, this, p10));
        return;
    }

    static synthetic void a0(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, android.view.View p1, long p2, kotlin.jvm.functions.Function0 p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 2000;
        }
        p0.Z(p1, p2, p4);
        return;
    }

    private static final void b0(kotlin.jvm.internal.Ref$LongRef p4, long p5, com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p7, kotlin.jvm.functions.Function0 p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$lastClickTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$action");
        long v0 = System.currentTimeMillis();
        if ((v0 - p4.element) >= p5) {
            p4.element = v0;
            p8.invoke();
            return;
        } else {
            com.yunke.common.util.a.b(p7.requireContext(), "操作过于频繁，请稍后再试");
            return;
        }
    }

    private final void e0(boolean p5)
    {
        String v1_3 = new StringBuilder();
        v1_3.append("---startWork--");
        v1_3.append(p5);
        com.yunke.util.LogUtils.a.c(v1_3.toString());
        this.M().a0(1);
        String v2_0 = com.yunke.common.utils.b0.h("key_custody_time", "");
        Object v3_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (p5 == 0) {
            if (!android.text.TextUtils.isEmpty(v2_0)) {
                v3_1 = com.yunke.util.GsonUtils.a.a(v2_0, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
            }
        } else {
            v3_1.k("");
        }
        int v5_3 = this.j;
        if ((v5_3 != 0) && (v5_3 != 0)) {
            String v1_6 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v3_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
            v1_6.r(v5_3.getType());
        }
        int v5_6 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v3_1);
        v5_6.j(System.currentTimeMillis());
        String v1_8 = Boolean.TRUE;
        v5_6.p(v1_8);
        v5_6.q(v1_8);
        String v1_9 = this.j;
        if (v1_9 != null) {
            String v1_10;
            String v2_2 = 0;
            if (v1_9 == null) {
                v1_10 = 0;
            } else {
                v1_10 = v1_9.getRobotId();
            }
            String v1_13;
            v5_6.l(String.valueOf(v1_10));
            String v1_12 = this.j;
            if (v1_12 == null) {
                v1_13 = 0;
            } else {
                v1_13 = v1_12.getRobotName();
            }
            v5_6.m(String.valueOf(v1_13));
            String v1_15 = this.j;
            if (v1_15 != null) {
                v2_2 = v1_15.getRobotType();
            }
            v5_6.n(String.valueOf(v2_2));
        }
        int v5_9;
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v3_1));
        String v1_20 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_20, "requireContext()");
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.l(v1_20);
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel v0_4 = this.N();
        String v1_21 = v5_6.c();
        int v5_8 = kotlin.text.StringsKt.toIntOrNull(v5_6.e());
        if (v5_8 == 0) {
            v5_9 = 2;
        } else {
            v5_9 = v5_8.intValue();
        }
        v0_4.M(v1_21, v5_9);
        return;
    }

    static synthetic void f0(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.e0(p1);
        return;
    }

    private final void g0()
    {
        this.M().a0(0);
        int v0_12 = com.yunke.common.utils.b0.h("key_custody_time", "");
        int v3_1 = new com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity();
        if (!android.text.TextUtils.isEmpty(v0_12)) {
            v3_1 = com.yunke.util.GsonUtils.a.a(v0_12, com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_1);
        }
        int v0_1 = this.j;
        if ((v0_1 != 0) && (v0_1 != 0)) {
            com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v4_3 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v3_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v4_3.r(v0_1.getType());
        }
        int v0_4 = ((com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity) v3_1);
        com.yunke.helper.ui.automaticHosting.AutomaticHostingEntity v4_4 = Boolean.FALSE;
        v0_4.p(v4_4);
        v0_4.q(v4_4);
        v0_4.j(System.currentTimeMillis());
        com.yunke.common.utils.b0.s("key_custody_time", com.yunke.util.GsonUtils.a.d(v3_1));
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.b(com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a, 0, 1, 0);
        com.yunke.helper.ui.windows.Windows.a.w("msg_deposit_ai");
        int v0_10 = com.yunke.helper.script.Script.a;
        v0_10.x(0);
        v0_10.y(0);
        com.yunke.util.TaskAutoManager.a.v(0);
        return;
    }

    public static synthetic boolean i0(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, Boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = Boolean.FALSE;
        }
        return p0.h0(p1);
    }

    public static synthetic boolean k0(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, Boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = Boolean.FALSE;
        }
        return p0.j0(p1);
    }

    public static synthetic void m(kotlin.jvm.internal.Ref$LongRef p0, long p1, com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p3, kotlin.jvm.functions.Function0 p4, android.view.View p5)
    {
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.b0(p0, p1, p3, p4, p5);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment.V(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        p0.H();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantNewBinding p(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.b;
    }

    public static final synthetic void q(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, String p1)
    {
        p0.J(p1);
        return;
    }

    public static final synthetic com.yunke.repository.model.GetChooseEnterpriseBodyModel r(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiHomeIntelligentAssistantFuntionAdapter s(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void t(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        p0.L();
        return;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel u(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.M();
    }

    public static final synthetic int v(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.viewModel.AiNetModel w(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.N();
    }

    public static final synthetic boolean x(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0, boolean p1)
    {
        return p0.U(p1);
    }

    public static final synthetic boolean y(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.g;
    }

    public static final synthetic boolean z(com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment p0)
    {
        return p0.k;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener K()
    {
        return this.h;
    }

    public final void O()
    {
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_0 = this.b;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clVip.setVisibility(4);
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_5 = this.b;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.ivBg.setImageResource(2131231527);
        com.yunke.util.j.d("--forceStopWork--111");
        this.M().d();
        return;
    }

    public final void Q(int p7)
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBg.setImageResource(2131231526);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivSleep.setVisibility(0);
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivOpen.setVisibility(4);
        int v0_5 = this.b;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvOpenMsg.setText("关闭中");
        int v0_7 = this.b;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvOpenOrClosedBtn.setText("开始工作");
        int v0_9 = this.b;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvOpenOrClosedBtn.setTextColor(this.getResources().getColor(2131100601));
        int v0_11 = this.b;
        if (v0_11 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        int v0_12 = v0_11.tvOpenOrClosedTime;
        StringBuilder v4_6 = new StringBuilder();
        v4_6.append("已休息");
        v4_6.append(p7);
        v4_6.append("小时");
        v0_12.setText(v4_6.toString());
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v7_3 = this.b;
        if (v7_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_3 = 0;
        }
        v7_3.tvOpenOrClosedBtn.setBackgroundResource(2131230851);
        this.M().u(0, 0);
        return;
    }

    public final void S(int p6)
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivBg.setImageResource(2131231525);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivSleep.setVisibility(8);
        int v0_3 = this.b;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.ivOpen.setVisibility(0);
        int v0_5 = this.b;
        if (v0_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvOpenOrClosedBtn.setText("暂停工作");
        int v0_7 = this.b;
        if (v0_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvOpenMsg.setText("开启中");
        int v0_9 = this.b;
        if (v0_9 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        int v0_10 = v0_9.tvOpenOrClosedTime;
        int v3_5 = new StringBuilder();
        v3_5.append("已工作");
        v3_5.append(p6);
        v3_5.append("小时");
        v0_10.setText(v3_5.toString());
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v6_3 = this.b;
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        v6_3.tvOpenOrClosedBtn.setTextColor(this.getResources().getColor(2131100721));
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v6_5 = this.b;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        v6_5.tvOpenOrClosedBtn.setBackgroundResource(2131230859);
        this.M().u(1, 0);
        return;
    }

    public final void Y(int p4, int p5, android.widget.ImageView p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "imageView");
        try {
            android.content.Context v1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext()");
            com.yunke.common.util.GlideUtils.a.j(v1, p4, p6);
            return;
        } catch (Exception) {
            p6.setImageResource(p5);
            return;
        }
    }

    public final void c0(android.app.Activity p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.AiPointReminderDialog(p3, p4).a0(new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$showAiDialog$1(p3))).P();
        return;
    }

    public final void d0(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.EnterpriseVipDialog(p3, p4)).P();
        return;
    }

    public final boolean h0(Boolean p5)
    {
        int v1_5 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.M().N().getValue(), v1_5)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.M().I().getValue(), Boolean.FALSE)) {
                android.content.Context v5_5 = this.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "requireActivity()");
                this.c0(v5_5, 6);
                return 1;
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, v1_5)) {
                if (com.yunke.helper.ui.home.viewmodel.MainShareViewModel.D.a(((String) this.M().q().getValue()))) {
                    android.content.Context v5_9 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "requireContext()");
                    this.d0(v5_9, 7);
                    return 1;
                }
            } else {
                if (!kotlin.jvm.internal.Intrinsics.areEqual("smartHosting", this.M().q().getValue())) {
                    int v1_7 = 8;
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.M().q().getValue())) && (kotlin.jvm.internal.Intrinsics.areEqual("senior", this.M().q().getValue()))) {
                        v1_7 = 9;
                    }
                    android.content.Context v5_23 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_23, "requireContext()");
                    this.d0(v5_23, v1_7);
                    return 1;
                }
            }
        }
        return 0;
    }

    public final boolean j0(Boolean p2)
    {
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.M().N().getValue(), Boolean.TRUE)) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.M().I().getValue(), Boolean.FALSE))) {
            return 0;
        } else {
            int v2_6 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireActivity()");
            this.c0(v2_6, 6);
            return 1;
        }
    }

    public void onClick(android.view.View p7)
    {
        String v7_13;
        String v0_0 = 0;
        if (p7 == null) {
            v7_13 = 0;
        } else {
            v7_13 = Integer.valueOf(p7.getId());
        }
        android.content.Intent v1_1 = this.b;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        android.content.Intent v1_7 = v1_1.clToTechnical.getId();
        if ((v7_13 == null) || (v7_13.intValue() != v1_7)) {
            android.content.Intent v1_12 = this.b;
            if (v1_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_12 = 0;
            }
            android.content.Intent v1_14 = v1_12.ivNotVip.getId();
            if ((v7_13 == null) || (v7_13.intValue() != v1_14)) {
                android.content.Intent v1_16 = this.b;
                if (v1_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_16 = 0;
                }
                android.content.Intent v1_18 = v1_16.clToLogPage.getId();
                if ((v7_13 == null) || (v7_13.intValue() != v1_18)) {
                    android.content.Intent v1_20 = this.b;
                    if (v1_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_20 = 0;
                    }
                    android.content.Intent v1_22 = v1_20.ivHead.getId();
                    if ((v7_13 == null) || (v7_13.intValue() != v1_22)) {
                        android.content.Intent v1_23 = this.b;
                        if (v1_23 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_23 = 0;
                        }
                        android.content.Intent v1_0 = v1_23.ivSwitch.getId();
                        if ((v7_13 == null) || (v7_13.intValue() != v1_0)) {
                            android.content.Intent v1_6 = this.b;
                            if (v1_6 != null) {
                                v0_0 = v1_6;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            String v0_9 = v0_0.ivPlay.getId();
                            if ((v7_13 == null) || (v7_13.intValue() != v0_9)) {
                                return;
                            } else {
                                String v0_11 = com.yunke.login.m1.a().getToken();
                                android.content.Intent v1_9 = new android.content.Intent(this.requireContext(), com.yunke.helper.ui.web.WebActivity);
                                v1_9.putExtra("title", "充值");
                                String v2_2 = com.yunke.common.net.d.a();
                                StringBuilder v3_5 = new StringBuilder();
                                v3_5.append(v2_2);
                                v3_5.append("userId=");
                                v3_5.append(com.yunke.login.m1.a().userId);
                                v3_5.append("&token=");
                                v3_5.append(v0_11);
                                v3_5.append("&source=wxz");
                                v1_9.putExtra("url", v3_5.toString());
                                this.startActivity(v1_9);
                                return;
                            }
                        }
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.M().R().getValue(), Boolean.TRUE)) {
                        String v7_6 = new android.content.Intent();
                        v7_6.setClass(this.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
                        v7_6.putExtra("userId", com.yunke.common.i.d().getUserId());
                        v7_6.putExtra("phone", com.yunke.common.i.d().getPhone());
                        v7_6.putExtra("type", 1);
                        this.startActivity(v7_6);
                        return;
                    }
                } else {
                    String v7_24 = new android.content.Intent();
                    v7_24.setClass(this.requireActivity(), com.yunke.helper.ui.logsummary.activity.LogSummaryActivity);
                    this.startActivity(v7_24);
                    return;
                }
            } else {
                if (!this.h0(Boolean.TRUE)) {
                    String v7_22 = new android.content.Intent();
                    v7_22.putExtra("type", "2");
                    v7_22.setClass(this.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
                    this.startActivity(v7_22);
                    return;
                }
            }
            return;
        } else {
            com.yunke.util.j.a("clToTechnical", "1");
            String v7_16 = new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumericalEmployeesChooseActivity);
            com.yunke.util.j.a("clToTechnical", "2");
            android.content.Intent v1_11 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
            if (v1_11 != null) {
                v1_11.c(v7_16, 0, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$onClick$$inlined$forActivityResult$default$1(this));
            }
            com.yunke.util.j.a("clToTechnical", "3");
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_10 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "requireActivity().window.decorView");
        v1_10.setSystemUiVisibility(1280);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        androidx.constraintlayout.widget.ConstraintLayout v1_5 = com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantNewBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_5;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_8 = v1_5.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "binding.root");
        return v1_8;
    }

    public void onResume()
    {
        super.onResume();
        this.g = 0;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.M().I().getValue(), Boolean.TRUE)) {
            com.yunke.util.LogUtils.a.c("---当前是SVIP--去看看需不需要开启");
            this.M().b0();
        }
        com.yunke.helper.ui.automaticHosting.AutomaticHostingReminderAlarm.a.m();
        this.N().o();
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_6 = this.M();
        boolean v1_1 = this.b;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v0_6.u(kotlin.jvm.internal.Intrinsics.areEqual(v1_1.tvOpenMsg.getText().toString(), "开启中"), 0);
        this.L();
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        com.yunke.util.j.a("widget-----", "11111111111111111111111");
        this.g = 0;
        String v3_1 = this.b;
        int v4_2 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.ivHead.setOnClickListener(this);
        String v3_3 = this.b;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.ivSwitch.setOnClickListener(this);
        String v3_5 = this.b;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.ivNotVip.setOnClickListener(this);
        String v3_7 = this.b;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.ivPlay.setOnClickListener(this);
        String v3_10 = this.b;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_10 = 0;
        }
        v3_10.clToLogPage.setOnClickListener(this);
        String v3_12 = this.b;
        if (v3_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_12 = 0;
        }
        v3_12.clToTechnical.setOnClickListener(this);
        this.P();
        this.T();
        this.R();
        String v3_14 = this.b;
        if (v3_14 != null) {
            v4_2 = v3_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v3_15 = v4_2.clOpenOrClosedBtn;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_15, "binding.clOpenOrClosedBtn");
        this.Z(v3_15, 2000, new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$onViewCreated$1(this));
        String v3_18 = com.yunke.common.utils.b0.h("KEY_GET_MORE_APP_INFO_OLD_HISTORY", "");
        com.yunke.common.utils.b0.s("KEY_GET_MORE_APP_INFO_OLD_HISTORY", "has");
        if (android.text.TextUtils.isEmpty(v3_18)) {
            int v4_7 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "mContext");
            String v3_23 = com.yunke.repository.db.AppDB.Companion.get(v4_7).getAppInstanceDao().getAccountsAll();
            if ((v3_23 == null) || (v3_23.isEmpty())) {
                com.yunke.common.utils.b0.p("KEY_GET_MORE_APP_INFO", 1);
            }
        }
        com.jeremyliao.liveeventbus.LiveEventBus.get("HOME_WIDGET_TO_OPEN_AI").observe(this.requireActivity(), new com.yunke.helper.ui.materialHome.frag.HomeIntelligentAssistantFragment$onViewCreated$2(this));
        return;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }
}
