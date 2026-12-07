package com.yunke.helper.ui.contactAddress.fragment;
public final class ContactAddressNotAddedFragment extends com.yunke.helper.ui.base.BaseFragment implements com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity$OnClickActivityListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.FragmentContactAddressBinding b;
    private final kotlin.Lazy c;
    private com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter d;
    private com.chad.library.adapter.base.listener.OnItemClickListener e;

    static ContactAddressNotAddedFragment()
    {
        return;
    }

    public ContactAddressNotAddedFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel), new com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment$special$$inlined$activityViewModels$default$2(this));
        this.e = new com.yunke.helper.ui.contactAddress.fragment.e(this);
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p0)
    {
        com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.w(p0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment.x(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentContactAddressBinding o(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter p(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel q(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p0)
    {
        return p0.u();
    }

    private final void r()
    {
        this.u().e().observe(this, new com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment$bindLiveData$1(this)));
        return;
    }

    private final java.util.ArrayList t()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v1_0 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
        java.util.Iterator v1_2 = v1_0.getData().iterator();
        while (v1_2.hasNext()) {
            com.yunke.repository.db.table.PhoneAddressBookModel v2_1 = ((com.yunke.repository.db.table.PhoneAddressBookModel) v1_2.next());
            if (v2_1.getSelect()) {
                v0_1.add(v2_1);
            }
        }
        return v0_1;
    }

    private final com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel u()
    {
        return ((com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel) this.c.getValue());
    }

    private static final void w(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel.j(p3.u(), 0, 1, 0);
        return;
    }

    private static final void x(com.yunke.helper.ui.contactAddress.fragment.ContactAddressNotAddedFragment p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel v2_1 = p1.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel v2_14 = ((com.yunke.repository.db.table.PhoneAddressBookModel) v2_1.getData().get(p4));
        if ((v2_14.getSelect()) || (p1.u().d() < 20)) {
            com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel v2_5;
            v2_14.setSelect((v2_14.getSelect() ^ 1));
            int v3_5 = com.yunke.util.LogUtils.a;
            v3_5.c(Integer.valueOf(p1.u().d()));
            com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel v0_4 = p1.u();
            if (!v2_14.getSelect()) {
                v2_5 = (p1.u().d() - 1);
            } else {
                v2_5 = (p1.u().d() + 1);
            }
            v0_4.m(v2_5);
            v3_5.c(Integer.valueOf(p1.u().d()));
            p1.u().n(p1.u().d());
            com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v1_1 = p1.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            v1_1.notifyItemChanged(p4);
            return;
        } else {
            com.yunke.helper.util.f.a("最多选择20个内容");
            return;
        }
    }

    public void b()
    {
        android.content.Context v0_0 = this.t();
        if (v0_0.isEmpty()) {
            com.yunke.common.util.a.b(this.requireContext(), "请选择数据");
            return;
        } else {
            String v1_1 = new android.content.Intent();
            v1_1.putExtra("data", v0_0);
            v1_1.setClass(this.requireActivity(), com.yunke.helper.ui.contactAddress.ContactAddressAddActivity);
            this.startActivity(v1_1);
            this.requireActivity().finish();
            return;
        }
    }

    public void c(boolean p5)
    {
        int v0_0 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
        int v0_7 = v0_0.getData();
        int v2 = 0;
        while (v2 < 20) {
            if (v2 < v0_7.size()) {
                ((com.yunke.repository.db.table.PhoneAddressBookModel) v0_7.get(v2)).setSelect(p5);
            }
            v2++;
        }
        if (p5 == null) {
            this.u().m(0);
        } else {
            com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v5_2 = this.u();
            int v0_1 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            v5_2.m(Integer.min(20, v0_1.getData().size()));
        }
        this.u().n(this.u().d());
        com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v5_4 = this.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
        v5_4.notifyDataSetChanged();
        return;
    }

    public void d()
    {
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setRefreshing(1);
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel.j(this.u(), 0, 1, 0);
        return;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentContactAddressBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel v0_0 = this.getActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0, "null cannot be cast to non-null type com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity");
        ((com.yunke.helper.ui.contactAddress.ContactAddressHomeActivity) v0_0).V(this);
        this.u().n(this.u().d());
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.v();
        this.r();
        com.yunke.helper.ui.contactAddress.viewModel.ContactAddressViewModel.j(this.u(), 0, 1, 0);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener s()
    {
        return this.e;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void v()
    {
        this.d = new com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter();
        com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_6 = this.b;
        com.chad.library.adapter.base.listener.OnItemClickListener v1_0 = 0;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext(), 1, 0));
        com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rv.setAdapter(this.d);
        com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_4 = this.b;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.contactAddress.fragment.d(this));
        com.yunke.helper.ui.contactAddress.adapter.ContactAddressAdapter v0_7 = this.d;
        if (v0_7 != null) {
            v0_7.setOnItemClickListener(this.e);
        }
        return;
    }
}
