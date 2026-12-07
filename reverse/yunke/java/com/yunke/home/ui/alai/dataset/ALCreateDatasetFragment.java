package com.yunke.home.ui.alai.dataset;
public final class ALCreateDatasetFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;

    public ALCreateDatasetFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel), new com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static final void B(com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.C();
        return;
    }

    private final void D()
    {
        androidx.lifecycle.MutableLiveData v0_1 = this.A().c();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$b v3_1 = new com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$b;
        v3_1(new com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).titleBar.H("创建知识库");
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment$a(this));
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.alai.dataset.a(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment.B(p0, p1);
        return;
    }

    public final com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel A()
    {
        return ((com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel) this.a.getValue());
    }

    public final void C()
    {
        com.android.lib.base.utils.l v0_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).etName.getText().toString()).toString();
        String v1_6 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).etDescription.getText().toString()).toString();
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            if (!android.text.TextUtils.isEmpty(v1_6)) {
                this.A().b(v0_1, v1_6);
                return;
            } else {
                com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel v4_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v4_2, "请输入知识库描述");
                return;
            }
        } else {
            com.yunke.home.ui.alai.dataset.ALCreateDatasetViewModel v4_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v4_3, "请输入知识库名称");
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.D();
        return;
    }
}
