package com.yunke.home.ui.newai.dataset;
public final class CreateDatasetFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public com.yunke.home.model.response.Dataset b;

    public CreateDatasetFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.dataset.DatesetViewModel), new com.yunke.home.ui.newai.dataset.CreateDatasetFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.newai.dataset.CreateDatasetFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.newai.dataset.CreateDatasetFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    private final com.yunke.home.ui.newai.dataset.DatesetViewModel B()
    {
        return ((com.yunke.home.ui.newai.dataset.DatesetViewModel) this.a.getValue());
    }

    public static final void C(com.yunke.home.ui.newai.dataset.CreateDatasetFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.D();
        return;
    }

    private final void D()
    {
        com.android.lib.base.utils.l v0_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).etName.getText().toString()).toString();
        String v1_6 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).etDescription.getText().toString()).toString();
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            if (!android.text.TextUtils.isEmpty(v1_6)) {
                if (this.b != null) {
                    com.yunke.home.ui.newai.dataset.DatesetViewModel v2_3 = this.B();
                    String v4_1 = this.b;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
                    v2_3.k(v4_1.getId(), v0_1, v1_6);
                    return;
                } else {
                    this.B().d(v0_1, v1_6);
                    return;
                }
            } else {
                String v4_4 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v4_4, "请输入知识库描述");
                return;
            }
        } else {
            String v4_5 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v4_5, "请输入知识库名称");
            return;
        }
    }

    private final void E()
    {
        androidx.lifecycle.LiveData v0_1 = this.B().f();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.dataset.CreateDatasetFragment$b v3_1 = new com.yunke.home.ui.newai.dataset.CreateDatasetFragment$b;
        v3_1(new com.yunke.home.ui.newai.dataset.CreateDatasetFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        com.yunke.home.ui.newai.dataset.a v1_5;
        com.lihang.ShadowLayout v0_0 = this.getVb();
        if (this.b != null) {
            v1_5 = "编辑知识库";
        } else {
            v1_5 = "创建知识库";
        }
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) v0_0).titleBar.H(v1_5);
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.dataset.CreateDatasetFragment$a(this));
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.newai.dataset.a(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.newai.dataset.CreateDatasetFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.dataset.CreateDatasetFragment.C(p0, p1);
        return;
    }

    public final void A(com.yunke.home.model.response.Dataset p3)
    {
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).etName.setText(p3.getName());
        ((com.yunke.home.databinding.FragmentCreateDatasetBinding) this.getVb()).etDescription.setText(p3.getDescription());
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        com.yunke.home.model.response.Dataset v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        com.yunke.home.model.response.Dataset v2_3 = this.getArguments();
        if (v2_3 == null) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.home.model.response.Dataset) v2_3.getParcelable("key_dataset"));
        }
        this.b = v2_1;
        this.initView();
        this.E();
        com.yunke.home.model.response.Dataset v2_2 = this.b;
        if (v2_2 != null) {
            this.A(v2_2);
        }
        return;
    }
}
