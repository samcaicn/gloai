package com.yunke.home.ui.alai.dataset;
public final class ALDatasetChooseFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public com.yunke.home.ui.newai.adapter.DatasetChooseAdapter b;
    public boolean c;
    public boolean d;

    public ALDatasetChooseFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel), new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$special$$inlined$activityViewModels$default$3(this));
        this.c = 1;
        return;
    }

    public static final synthetic com.yunke.home.ui.newai.adapter.DatasetChooseAdapter A(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0)
    {
        return p0.b;
    }

    public static final synthetic boolean B(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel C(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0)
    {
        return p0.G();
    }

    public static final synthetic boolean D(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void E(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0, boolean p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0, boolean p1)
    {
        p0.d = p1;
        return;
    }

    public static final void H(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        androidx.fragment.app.FragmentActivity v6_1 = p5.b;
        android.content.Intent v0_0 = 0;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v6_1 = 0;
        }
        androidx.fragment.app.FragmentActivity v6_6 = v6_1.A();
        java.util.ArrayList v2_0 = p5.b;
        if (v2_0 != null) {
            v0_0 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        android.content.Intent v0_1 = v0_0.g();
        int v1_1 = new java.util.ArrayList();
        android.content.Intent v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            java.util.ArrayList v2_4 = v0_2.next();
            if (kotlin.collections.CollectionsKt___CollectionsKt.J0(v6_6).contains(((com.yunke.home.model.response.Dataset) v2_4).getId())) {
                v1_1.add(v2_4);
            }
        }
        android.content.Intent v0_4 = new android.content.Intent();
        v0_4.putStringArrayListExtra("result_dataset_ids", new java.util.ArrayList(v6_6));
        v0_4.putParcelableArrayListExtra("result_datasets", new java.util.ArrayList(v1_1));
        p5.requireActivity().setResult(-1, v0_4);
        p5.requireActivity().finish();
        return;
    }

    private final void initView()
    {
        com.lihang.ShadowLayout v0_3;
        ((com.yunke.home.databinding.FragmentDatasetChooseBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$a(this));
        this.b = new com.yunke.home.ui.newai.adapter.DatasetChooseAdapter();
        com.lihang.ShadowLayout v0_2 = this.requireActivity().getIntent();
        com.yunke.home.ui.alai.dataset.b v1_0 = 0;
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getStringArrayListExtra("preselected_dataset_ids");
        }
        if ((v0_3 != null) && (!v0_3.isEmpty())) {
            com.yunke.home.ui.newai.adapter.DatasetChooseAdapter v3_1 = this.b;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v3_1 = 0;
            }
            v3_1.C(kotlin.collections.CollectionsKt___CollectionsKt.J0(v0_3));
        }
        ((com.yunke.home.databinding.FragmentDatasetChooseBinding) this.getVb()).baseListLayout.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        com.lihang.ShadowLayout v0_12 = ((com.yunke.home.databinding.FragmentDatasetChooseBinding) this.getVb()).baseListLayout;
        com.yunke.home.ui.newai.adapter.DatasetChooseAdapter v3_4 = this.b;
        if (v3_4 != null) {
            v1_0 = v3_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        v0_12.setAdapter(v1_0);
        ((com.yunke.home.databinding.FragmentDatasetChooseBinding) this.getVb()).baseListLayout.addOnScrollListener(new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$initView$2(this));
        ((com.yunke.home.databinding.FragmentDatasetChooseBinding) this.getVb()).tvBtn.setOnClickListener(new com.yunke.home.ui.alai.dataset.b(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment.H(p0, p1);
        return;
    }

    public final com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel G()
    {
        return ((com.yunke.home.ui.alai.dataset.ALDatasetChooseViewModel) this.a.getValue());
    }

    public final void I()
    {
        this.G().i().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.alai.dataset.c(new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$observeLoadMoreState$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.G().k();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.alai.dataset.c v4_1 = new com.yunke.home.ui.alai.dataset.c;
        v4_1(new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$observeLoadMoreState$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public final void observeList()
    {
        androidx.lifecycle.LiveData v0_1 = this.G().h();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.alai.dataset.c v3_1 = new com.yunke.home.ui.alai.dataset.c;
        v3_1(new com.yunke.home.ui.alai.dataset.ALDatasetChooseFragment$observeList$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.observeList();
        this.I();
        this.G().l();
        return;
    }
}
