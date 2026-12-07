package com.yunke.helper.ui.home.frag;
public final class SystemMsgFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.FragmentSystemMsgBinding b;
    private com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter c;
    private final kotlin.Lazy d;

    static SystemMsgFragment()
    {
        return;
    }

    public SystemMsgFragment()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.home.frag.SystemMsgFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel), new com.yunke.helper.ui.home.frag.SystemMsgFragment$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.home.frag.SystemMsgFragment$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.home.frag.SystemMsgFragment p0)
    {
        com.yunke.helper.ui.home.frag.SystemMsgFragment.u(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentSystemMsgBinding n(com.yunke.helper.ui.home.frag.SystemMsgFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter o(com.yunke.helper.ui.home.frag.SystemMsgFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel p(com.yunke.helper.ui.home.frag.SystemMsgFragment p0)
    {
        return p0.s();
    }

    private final void q()
    {
        return;
    }

    private final void r()
    {
        com.yunke.helper.utils.MutableLiveDataStatus v0_3 = this.s().a();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "viewLifecycleOwner");
        v0_3.observeStatus(v1_1, new com.yunke.helper.ui.home.frag.SystemMsgFragment$bindLiveData$1(this));
        this.s().a().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.SystemMsgFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.SystemMsgFragment$bindLiveData$2(this)));
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel s()
    {
        return ((com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel) this.d.getValue());
    }

    private static final void u(com.yunke.helper.ui.home.frag.SystemMsgFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.home.viewmodel.SystemMsgViewModel.c(p3.s(), 0, 1, 0);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentSystemMsgBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.t();
        this.r();
        this.q();
        return;
    }

    public final void t()
    {
        com.jeremyliao.liveeventbus.core.Observable v0_1 = new com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        com.jeremyliao.liveeventbus.core.Observable v0_2 = this.c;
        com.yunke.helper.ui.databinding.FragmentSystemMsgBinding v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.jeremyliao.liveeventbus.core.Observable v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rvMsg.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireActivity()));
        com.jeremyliao.liveeventbus.core.Observable v0_6 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireActivity(), 1);
        androidx.lifecycle.LifecycleOwner v1_2 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), 2131232647);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_6.setDrawable(v1_2);
        androidx.lifecycle.LifecycleOwner v1_3 = this.b;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvMsg.addItemDecoration(v0_6);
        com.jeremyliao.liveeventbus.core.Observable v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        com.jeremyliao.liveeventbus.core.Observable v0_8 = v0_7.rvMsg;
        androidx.lifecycle.LifecycleOwner v1_5 = this.c;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_8.setAdapter(v1_5);
        com.jeremyliao.liveeventbus.core.Observable v0_9 = this.b;
        if (v0_9 != null) {
            v3 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.home.frag.u(this));
        com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_sys_refresh").observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.SystemMsgFragment$initView$2(this));
        return;
    }
}
