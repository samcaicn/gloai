package com.yunke.helper.ui.materialHome.windowReply;
public final class WindowNotificationAnswerSchemeFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentWindowNotificationAnswerSchemeBinding b;
    private com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter c;
    private final kotlin.Lazy d;
    private kotlinx.coroutines.Job e;
    private com.chad.library.adapter.base.listener.OnItemClickListener f;

    static WindowNotificationAnswerSchemeFragment()
    {
        return;
    }

    public WindowNotificationAnswerSchemeFragment()
    {
        com.yunke.helper.ui.materialHome.windowReply.d v0_4 = new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.f = new com.yunke.helper.ui.materialHome.windowReply.d(this);
        return;
    }

    private static final void B(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.content.Intent v4_2 = new android.content.Intent(p3.requireActivity(), com.yunke.helper.ui.materialHome.windowReply.AddWindowNotificationReplyGroupActivity);
        java.io.Serializable v5_0 = p3.c;
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter v1 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_0 = 0;
        }
        String v2_4;
        java.io.Serializable v5_4 = ((com.yunke.common.net.entity.AutoReplyEntity) v5_0.getData().get(p6)).getId();
        String v2_3 = ((com.yunke.common.net.entity.AutoReplyEntity) p3.w().a().getValue());
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getId();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_4, v2_4)) {
            v4_2.putExtra("type", "2");
        }
        java.io.Serializable v5_13;
        java.io.Serializable v5_11 = ((Integer) p3.w().b().getValue());
        if ((v5_11 == null) || (v5_11.intValue() != 2)) {
            v5_13 = 0;
        } else {
            v5_13 = 1;
        }
        v4_2.putExtra("enterprise", v5_13);
        java.io.Serializable v5_14 = p3.c;
        if (v5_14 != null) {
            v1 = v5_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v4_2.putExtra("data", ((java.io.Serializable) v1.getData().get(p6)));
        p3.startActivity(v4_2);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.z(p0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment.B(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0, kotlin.jvm.functions.Function0 p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3)
    {
        p0.t(p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentWindowNotificationAnswerSchemeBinding p(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0)
    {
        return p0.b;
    }

    public static final synthetic String q(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0)
    {
        return p0.u();
    }

    public static final synthetic com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter r(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel s(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p0)
    {
        return p0.w();
    }

    private final void t(kotlin.jvm.functions.Function0 p9, kotlin.jvm.functions.Function0 p10, kotlin.jvm.functions.Function0 p11)
    {
        p9.invoke();
        kotlinx.coroutines.Job v9_1 = this.e;
        if (v9_1 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v9_1, 0, 1, 0);
        }
        this.e = kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$callUpdateStatusFlow$1(p11, p10, this, 0), 3, 0);
        return;
    }

    private final String u()
    {
        String v0_0 = this.c;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        String v0_6 = v0_0.getData().iterator();
        while (v0_6.hasNext()) {
            String v4_4;
            com.yunke.common.net.entity.AutoReplyEntity v2_2 = ((com.yunke.common.net.entity.AutoReplyEntity) v0_6.next());
            StringBuilder v3_0 = v2_2.getId();
            String v4_3 = ((com.yunke.common.net.entity.AutoReplyEntity) this.w().a().getValue());
            if (v4_3 == null) {
                v4_4 = 0;
            } else {
                v4_4 = v4_3.getId();
            }
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_0, v4_4)) && (v2_2.getStatus() == 1)) {
                String v1_1 = v2_2.getName();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("---修改之前的开启item---");
                v3_4.append(v1_1);
                com.yunke.util.LogUtils.a.c(v3_4.toString());
                String v0_4 = v2_2.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "it.id");
                return v0_4;
            }
        }
        return "";
    }

    private final com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel w()
    {
        return ((com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel) this.d.getValue());
    }

    private static final void z(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.w().d(1);
        return;
    }

    public final com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment A(int p4)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("----newInstance--");
        v1_2.append(p4);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putInt("type", p4);
        com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment v4_2 = new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment();
        v4_2.setArguments(v0_1);
        return v4_2;
    }

    public final void C(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        java.util.Iterator v0_2 = this.c;
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter v2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        java.util.Iterator v0_1 = v0_2.getData().iterator();
        while (v0_1.hasNext()) {
            int v5_4;
            com.yunke.common.net.entity.AutoReplyEntity v3_2 = ((com.yunke.common.net.entity.AutoReplyEntity) v0_1.next());
            boolean v4_0 = v3_2.getId();
            int v5_3 = ((com.yunke.common.net.entity.AutoReplyEntity) this.w().a().getValue());
            if (v5_3 == 0) {
                v5_4 = 0;
            } else {
                v5_4 = v5_3.getId();
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_0, v5_4)) {
                v3_2.setStatus(kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_2.getId()));
            }
        }
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter v7_1 = this.c;
        if (v7_1 != null) {
            v2 = v7_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.notifyDataSetChanged();
        return;
    }

    public final void D(int p7)
    {
        String v1_2 = new StringBuilder();
        v1_2.append("---updateDefStatus--");
        v1_2.append(p7);
        com.yunke.util.LogUtils.a.c(v1_2.toString());
        com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel v0_1 = this.c;
        com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter v2_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        com.yunke.helper.ui.materialHome.windowReply.viewModel.WindowNotificationAnswerSchemeViewModel v0_3 = v0_1.getData().iterator();
        while (v0_3.hasNext()) {
            int v5_4;
            com.yunke.common.net.entity.AutoReplyEntity v3_1 = v0_3.next();
            boolean v4_2 = ((com.yunke.common.net.entity.AutoReplyEntity) v3_1).getId();
            int v5_3 = ((com.yunke.common.net.entity.AutoReplyEntity) this.w().a().getValue());
            if (v5_3 == 0) {
                v5_4 = 0;
            } else {
                v5_4 = v5_3.getId();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v4_2, v5_4)) {
            }
            com.yunke.common.net.entity.AutoReplyEntity v3_2 = ((com.yunke.common.net.entity.AutoReplyEntity) v3_1);
            if (v3_2 != null) {
                v3_2.setStatus(p7);
            }
            this.w().f(p7);
            com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter v7_1 = this.c;
            if (v7_1 != null) {
                v2_0 = v7_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2_0.notifyDataSetChanged();
            return;
        }
        v3_1 = 0;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentWindowNotificationAnswerSchemeBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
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
        this.w().d(1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.w().extras(this.getArguments());
        this.y();
        this.x();
        return;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener v()
    {
        return this.f;
    }

    public final void x()
    {
        this.w().c().observe(this, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initLiveData$1(this)));
        this.w().a().observe(this, new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initLiveData$2(this)));
        return;
    }

    public final void y()
    {
        this.c = new com.yunke.helper.ui.materialHome.windowReply.adapter.WindowNotificationAnswerSchemeAdapter(new com.yunke.helper.ui.materialHome.windowReply.WindowNotificationAnswerSchemeFragment$initRv$1(this));
        com.yunke.material.ui.PTRefresh v0_1 = this.b;
        com.yunke.helper.ui.databinding.FragmentWindowNotificationAnswerSchemeBinding v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireActivity()));
        com.yunke.material.ui.PTRefresh v0_4 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireActivity(), 1);
        int v3_4 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_4.setDrawable(v3_4);
        int v3_5 = this.c;
        if (v3_5 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.setOnItemClickListener(this.f);
        int v3_6 = this.b;
        if (v3_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.rv.addItemDecoration(v0_4);
        com.yunke.material.ui.PTRefresh v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        com.yunke.material.ui.PTRefresh v0_7 = v0_6.rv;
        int v3_8 = this.c;
        if (v3_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_8 = 0;
        }
        v0_7.setAdapter(v3_8);
        com.yunke.material.ui.PTRefresh v0_8 = this.b;
        if (v0_8 != null) {
            v2 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.windowReply.c(this));
        return;
    }
}
