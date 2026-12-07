package com.yunke.helper.ui.home.frag;
public final class TaskMsgFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int f = 8;
    private com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter b;
    private com.yunke.helper.ui.databinding.FragmentTaskMsgBinding c;
    private final kotlin.Lazy d;
    private com.chad.library.adapter.base.listener.OnItemClickListener e;

    static TaskMsgFragment()
    {
        return;
    }

    public TaskMsgFragment()
    {
        com.yunke.helper.ui.home.frag.w v0_4 = new com.yunke.helper.ui.home.frag.TaskMsgFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel), new com.yunke.helper.ui.home.frag.TaskMsgFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.home.frag.TaskMsgFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.e = new com.yunke.helper.ui.home.frag.w(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.home.frag.TaskMsgFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.home.frag.TaskMsgFragment.x(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.home.frag.TaskMsgFragment p0)
    {
        com.yunke.helper.ui.home.frag.TaskMsgFragment.w(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentTaskMsgBinding o(com.yunke.helper.ui.home.frag.TaskMsgFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter p(com.yunke.helper.ui.home.frag.TaskMsgFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel q(com.yunke.helper.ui.home.frag.TaskMsgFragment p0)
    {
        return p0.u();
    }

    private final void r()
    {
        return;
    }

    private final void s()
    {
        com.jeremyliao.liveeventbus.core.Observable v0_5 = this.u().a();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "viewLifecycleOwner");
        v0_5.observeStatus(v1_2, new com.yunke.helper.ui.home.frag.TaskMsgFragment$bindLiveData$1(this));
        this.u().a().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.TaskMsgFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.home.frag.TaskMsgFragment$bindLiveData$2(this)));
        com.jeremyliao.liveeventbus.LiveEventBus.get("push_msg_task_refresh").observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.home.frag.TaskMsgFragment$bindLiveData$3(this));
        return;
    }

    private final com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel u()
    {
        return ((com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel) this.d.getValue());
    }

    private static final void w(com.yunke.helper.ui.home.frag.TaskMsgFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.home.viewmodel.TaskMsgViewModel.c(p3.u(), 0, 1, 0);
        return;
    }

    private static final void x(com.yunke.helper.ui.home.frag.TaskMsgFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (com.yunke.helper.j.c().h()) {
            android.content.Intent v2_1 = new android.content.Intent(p1.requireActivity(), com.yunke.helper.ui.task.TaskDetailsActivity);
            String v3_0 = p1.b;
            String v0_1 = 0;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            String v3_4 = ((com.yunke.common.net.entity.TaskSystemMsgEntity) v3_0.getData().get(p4));
            if (v3_4 != null) {
                v0_1 = v3_4.getTaskKey();
            }
            v2_1.putExtra("task_key", v0_1);
            p1.startActivity(v2_1);
        }
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentTaskMsgBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.c = v1_2;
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
        this.v();
        this.s();
        this.r();
        return;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener t()
    {
        return this.e;
    }

    public final void v()
    {
        com.yunke.view.PTRefresh v0_1 = new com.yunke.helper.ui.home.adapter.TaskSystemMsgAdapter();
        this.b = v0_1;
        v0_1.setAnimationEnable(1);
        com.yunke.view.PTRefresh v0_2 = this.b;
        com.yunke.helper.ui.databinding.FragmentTaskMsgBinding v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemClickListener(this.e);
        com.yunke.view.PTRefresh v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.view.PTRefresh v0_4 = this.c;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMsg.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireActivity()));
        com.yunke.view.PTRefresh v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireActivity(), 1);
        com.yunke.helper.ui.home.frag.x v1_2 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), 2131232647);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_7.setDrawable(v1_2);
        com.yunke.helper.ui.home.frag.x v1_3 = this.c;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rvMsg.addItemDecoration(v0_7);
        com.yunke.view.PTRefresh v0_8 = this.c;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        com.yunke.view.PTRefresh v0_9 = v0_8.rvMsg;
        com.yunke.helper.ui.home.frag.x v1_5 = this.b;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_9.setAdapter(v1_5);
        com.yunke.view.PTRefresh v0_10 = this.c;
        if (v0_10 != null) {
            v3 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.home.frag.x(this));
        return;
    }
}
