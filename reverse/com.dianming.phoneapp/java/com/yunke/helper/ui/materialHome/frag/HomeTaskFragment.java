package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener, com.haibin.calendarview.CalendarView$l, com.haibin.calendarview.CalendarView$r {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.FragmentHomeTaskBinding b;
    private final kotlin.Lazy c;
    private final kotlin.Lazy d;
    private com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter e;
    private String f;
    private com.chad.library.adapter.base.listener.OnItemClickListener g;

    static HomeTaskFragment()
    {
        return;
    }

    public HomeTaskFragment()
    {
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onItemClickListener$1 v0_4 = new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$special$$inlined$viewModels$default$1(this);
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel), new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$special$$inlined$activityViewModels$default$2(this));
        this.f = "";
        this.g = new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onItemClickListener$1(this);
        return;
    }

    private final void A()
    {
        this.e = new com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter();
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_4 = this.b;
        com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvTask.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0));
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        int v3_4 = androidx.core.content.ContextCompat.getDrawable(this.requireContext(), 2131232651);
        if (v3_4 != 0) {
            v0_3.setDrawable(v3_4);
        }
        int v3_5 = this.e;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.setOnItemClickListener(this.g);
        int v3_6 = this.b;
        if (v3_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.rvTask.addItemDecoration(v0_3);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_6 = v0_5.rvTask;
        int v3_8 = this.e;
        if (v3_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_8 = 0;
        }
        v0_6.setAdapter(v3_8);
        androidx.swiperefreshlayout.widget.SwipeRefreshLayout v0_7 = this.b;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlTask.setOnRefreshListener(new com.yunke.helper.ui.materialHome.frag.i(this));
        return;
    }

    private static final void B(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel v0_1 = p2.z();
        String v2_1 = p2.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        v0_1.k(1, v2_1);
        return;
    }

    private final void C()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.z();
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$7 v1_1 = this.b;
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$sam$androidx_lifecycle_Observer$0 v2_0 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$7 v1_0 = v1_1.calendarView.getCurYear();
        com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v4 = this.b;
        if (v4 != null) {
            v2_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_0.f(v1_0, v2_0.calendarView.getCurMonth());
        com.jeremyliao.liveeventbus.LiveEventBus.get("home_task_refresh", Boolean.TYPE).observe(this, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$1(this));
        androidx.lifecycle.MutableLiveData v0_4 = this.z().h();
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$7 v1_5 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "viewLifecycleOwner");
        v0_4.observeStatus(v1_5, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$2(this));
        this.z().h().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$3(this)));
        this.y().K().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$4(this)));
        this.z().g().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$5(this)));
        this.y().N().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$6(this)));
        this.y().R().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$initliveData$7(this)));
        return;
    }

    private final boolean D()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.y().N().getValue(), Boolean.TRUE)) || (!com.yunke.helper.ui.home.viewmodel.MainShareViewModel.D.a(((String) this.y().q().getValue())))) {
            return 1;
        } else {
            return 0;
        }
    }

    private static final void E(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v1_2 = new StringBuilder();
        v1_2.append("-----it:");
        v1_2.append(p4);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v0_1 = 0;
        if (p4 == 0) {
            android.widget.TextView v3_1 = p3.b;
            if (v3_1 != null) {
                v0_1 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.tvData.setVisibility(8);
            return;
        } else {
            android.widget.TextView v3_3 = p3.b;
            if (v3_3 != null) {
                v0_1 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_1.tvData.setVisibility(0);
            return;
        }
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0, boolean p1)
    {
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.E(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.B(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeTaskBinding o(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeTaskAdapter p(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.haibin.calendarview.c r(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0, int p1, int p2, int p3)
    {
        return p0.x(p1, p2, p3);
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel s(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        return p0.y();
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel t(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        return p0.z();
    }

    public static final synthetic boolean u(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0)
    {
        return p0.D();
    }

    public static final synthetic void v(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    private final com.haibin.calendarview.c x(int p2, int p3, int p4)
    {
        com.haibin.calendarview.c v0_1 = new com.haibin.calendarview.c();
        v0_1.b0(p2);
        v0_1.T(p3);
        v0_1.N(p4);
        v0_1.U("");
        return v0_1;
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel y()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.d.getValue());
    }

    private final com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel z()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.HomeTaskViewModel) this.c.getValue());
    }

    public final void F(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.EnterpriseVipDialog(p3, p4)).P();
        return;
    }

    public void e(int p1)
    {
        return;
    }

    public void g(com.haibin.calendarview.c p1, boolean p2)
    {
        return;
    }

    public void i(com.haibin.calendarview.c p1)
    {
        return;
    }

    public void onClick(android.view.View p8)
    {
        int v1_7;
        Class v0_0 = 0;
        if (p8 == null) {
            v1_7 = 0;
        } else {
            v1_7 = Integer.valueOf(p8.getId());
        }
        android.content.Intent v2_0 = this.b;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        android.content.Intent v2_7 = v2_0.ivHead.getId();
        int v5 = 1;
        if ((v1_7 == 0) || (v1_7.intValue() != v2_7)) {
            android.content.Intent v2_13 = this.b;
            if (v2_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_13 = 0;
            }
            android.content.Intent v2_15 = v2_13.ivSwitch.getId();
            if ((v1_7 == 0) || (v1_7.intValue() != v2_15)) {
                android.content.Intent v2_16 = this.b;
                if (v2_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_16 = 0;
                }
                android.content.Intent v2_18 = v2_16.ivAdd.getId();
                if ((v1_7 == 0) || (v1_7.intValue() != v2_18)) {
                    android.content.Intent v2_4 = this.b;
                    if (v2_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_4 = 0;
                    }
                    android.content.Intent v2_6 = v2_4.clLeftTask.getId();
                    if ((v1_7 == 0) || (v1_7.intValue() != v2_6)) {
                        android.content.Intent v2_8 = this.b;
                        if (v2_8 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_8 = 0;
                        }
                        android.content.Intent v2_10 = v2_8.clRightTask.getId();
                        if ((v1_7 != 0) && (v1_7.intValue() == v2_10)) {
                            int v1_6 = this.requireActivity();
                            android.content.Intent v2_12 = new android.content.Intent();
                            androidx.fragment.app.FragmentActivity v8_5 = p8.getId();
                            com.yunke.helper.ui.databinding.FragmentHomeTaskBinding v6_1 = this.b;
                            if (v6_1 != null) {
                                v0_0 = v6_1;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            if (v8_5 == v0_0.clRightTask.getId()) {
                                v5 = 3;
                            }
                            v2_12.putExtra("type", v5);
                            v2_12.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.HomeTaskListActivity);
                            v1_6.startActivity(v2_12);
                        }
                    }
                    return;
                } else {
                    Class v0_17 = Boolean.FALSE;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.y().I().getValue(), v0_17)) {
                        androidx.fragment.app.FragmentActivity v8_21 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity()).M(v0_17);
                        int v1_13 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_13, "requireContext()");
                        v8_21.r(new com.yunke.helper.dialog.AddTaskDialog(v1_13).X(1).W(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2(this))).P();
                        return;
                    } else {
                        androidx.fragment.app.FragmentActivity v8_3 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity());
                        int v1_2 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireActivity()");
                        v8_3.r(new com.yunke.helper.dialog.AiPointReminderDialog(v1_2, 6).a0(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$1(this))).P();
                        return;
                    }
                }
            }
        }
        if ((!com.yunke.helper.u0.a(0)) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.y().R().getValue(), Boolean.TRUE))) {
            androidx.fragment.app.FragmentActivity v8_14 = new android.content.Intent();
            v8_14.setClass(this.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
            v8_14.putExtra("userId", com.yunke.common.i.d().getUserId());
            v8_14.putExtra("phone", com.yunke.common.i.d().getPhone());
            v8_14.putExtra("type", 1);
            this.startActivity(v8_14);
            return;
        } else {
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        android.widget.RelativeLayout v1_10 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "requireActivity().window.decorView");
        v1_10.setSystemUiVisibility(1280);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        android.widget.RelativeLayout v1_5 = com.yunke.helper.ui.databinding.FragmentHomeTaskBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_5;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        return v1_5.getRoot();
    }

    public void onResume()
    {
        com.yunke.util.LogUtils.a.c("---onResume");
        super.onResume();
        this.y().getVipInfo();
        android.widget.ImageView v0_7 = this.z();
        int v1_2 = this.f;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_7.k(1, v1_2);
        if (com.yunke.helper.u0.a(0)) {
            android.widget.ImageView v0_3 = this.b;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            v0_3.ivAdd.setVisibility(8);
        }
        return;
    }

    public void onViewCreated(android.view.View p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        super.onViewCreated(p5, p6);
        com.haibin.calendarview.CalendarView v5_11 = this.b;
        com.yunke.helper.ui.materialHome.frag.h v6_1 = 0;
        if (v5_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_11 = 0;
        }
        com.haibin.calendarview.CalendarView v5_5 = v5_11.calendarView.getCurYear();
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onViewCreated$2 v1_4 = this.b;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_4 = 0;
        }
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onViewCreated$2 v1_6 = v1_4.calendarView.getCurMonth();
        int v2_0 = this.b;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_2 = v2_0.calendarView.getCurDay();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append(v5_5);
        v3_1.append("-");
        v3_1.append(v1_6);
        v3_1.append("-");
        v3_1.append(v2_2);
        this.f = v3_1.toString();
        com.haibin.calendarview.CalendarView v5_13 = this.b;
        if (v5_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_13 = 0;
        }
        com.haibin.calendarview.CalendarView v5_14 = v5_13.tvData;
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onViewCreated$2 v1_7 = this.b;
        if (v1_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_7 = 0;
        }
        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onViewCreated$2 v1_9 = v1_7.calendarView.getCurYear();
        int v2_3 = this.b;
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        int v2_5 = v2_3.calendarView.getCurMonth();
        StringBuilder v3_3 = new StringBuilder();
        v3_3.append(v1_9);
        v3_3.append("年");
        v3_3.append(v2_5);
        v3_3.append("月");
        v5_14.setText(v3_3.toString());
        this.A();
        this.C();
        com.haibin.calendarview.CalendarView v5_15 = this.b;
        if (v5_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_15 = 0;
        }
        v5_15.ivHead.setOnClickListener(this);
        com.haibin.calendarview.CalendarView v5_17 = this.b;
        if (v5_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_17 = 0;
        }
        v5_17.ivSwitch.setOnClickListener(this);
        com.haibin.calendarview.CalendarView v5_19 = this.b;
        if (v5_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_19 = 0;
        }
        v5_19.ivAdd.setOnClickListener(this);
        com.haibin.calendarview.CalendarView v5_21 = this.b;
        if (v5_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_21 = 0;
        }
        v5_21.calendarView.z();
        com.haibin.calendarview.CalendarView v5_24 = this.b;
        if (v5_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_24 = 0;
        }
        v5_24.clLeftTask.setOnClickListener(this);
        com.haibin.calendarview.CalendarView v5_1 = this.b;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        v5_1.clRightTask.setOnClickListener(this);
        com.haibin.calendarview.CalendarView v5_3 = this.b;
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_3 = 0;
        }
        v5_3.calendarView.setOnCalendarSelectListener(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onViewCreated$1(this));
        com.haibin.calendarview.CalendarView v5_6 = this.b;
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_6 = 0;
        }
        v5_6.calendarView.setOnMonthChangeListener(new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onViewCreated$2(this));
        com.haibin.calendarview.CalendarView v5_8 = this.b;
        if (v5_8 != null) {
            v6_1 = v5_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v6_1.calendarView.setOnViewChangeListener(new com.yunke.helper.ui.materialHome.frag.h(this));
        return;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener w()
    {
        return this.g;
    }
}
