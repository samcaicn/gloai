package com.yunke.home.ui.newai.model;
public final class NewAiModelChooseFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.newai.model.NewAiModelChooseFragment$Companion Companion = None;
    private static final String MODEL_TYPE = "agent";
    private com.yunke.home.ui.newai.model.NewAiModelListAdapter adapter;
    private String selectedId;
    private final kotlin.c viewModel$delegate;

    static NewAiModelChooseFragment()
    {
        com.yunke.home.ui.newai.model.NewAiModelChooseFragment.Companion = new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$Companion(0);
        return;
    }

    public NewAiModelChooseFragment()
    {
        this.viewModel$delegate = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.model.NewAiModelChooseViewModel), new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.model.NewAiModelChooseFragment.initView$lambda$3(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.newai.model.NewAiModelListAdapter access$getAdapter$p(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p0)
    {
        return p0.adapter;
    }

    public static final synthetic String access$getSelectedId$p(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p0)
    {
        return p0.selectedId;
    }

    private final com.yunke.home.model.response.Model getSelectedModel()
    {
        java.util.Iterator v0_0 = this.selectedId;
        Object v1 = 0;
        if ((v0_0 != null) && (v0_0.length() != 0)) {
            java.util.Iterator v0_1 = this.adapter;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v0_1 = 0;
            }
            java.util.Iterator v0_3 = v0_1.getItems().iterator();
            while (v0_3.hasNext()) {
                Object v2_1 = v0_3.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.response.Model) v2_1).getId(), this.selectedId)) {
                    v1 = v2_1;
                    break;
                }
            }
            v1 = ((com.yunke.home.model.response.Model) v1);
        }
        return v1;
    }

    private final com.yunke.home.ui.newai.model.NewAiModelChooseViewModel getViewModel()
    {
        return ((com.yunke.home.ui.newai.model.NewAiModelChooseViewModel) this.viewModel$delegate.getValue());
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.ActivityAiModelChooseBinding) this.getVb()).titleBar.H("大模型选择");
        ((com.yunke.home.databinding.ActivityAiModelChooseBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$initView$1(this));
        this.adapter = new com.yunke.home.ui.newai.model.NewAiModelListAdapter(this.selectedId);
        ((com.yunke.home.databinding.ActivityAiModelChooseBinding) this.getVb()).rv.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 2));
        com.lihang.ShadowLayout v0_10 = ((com.yunke.home.databinding.ActivityAiModelChooseBinding) this.getVb()).rv;
        com.yunke.home.ui.newai.model.b v1_5 = this.adapter;
        com.yunke.home.ui.newai.model.NewAiModelListAdapter v2_1 = 0;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v1_5 = 0;
        }
        v0_10.setAdapter(v1_5);
        com.lihang.ShadowLayout v0_11 = this.adapter;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v0_11 = 0;
        }
        v0_11.setStateView(new com.yunke.home.view.EmptyView(this.requireContext(), com.yunke.home.R$drawable.task_empty_bg, w.d.d(com.yunke.home.R$string.empty_msg), 300));
        com.lihang.ShadowLayout v0_12 = this.adapter;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v0_12 = 0;
        }
        v0_12.setStateViewEnable(1);
        com.lihang.ShadowLayout v0_13 = this.adapter;
        if (v0_13 != null) {
            v2_1 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        v2_1.setOnItemClickListener(new com.yunke.home.ui.newai.model.a(this));
        ((com.yunke.home.databinding.ActivityAiModelChooseBinding) this.getVb()).tvBtn.setOnClickListener(new com.yunke.home.ui.newai.model.b(this));
        return;
    }

    private static final void initView$lambda$0(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p1, com.chad.library.adapter4.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.newai.model.NewAiModelListAdapter v2_5 = p1.adapter;
        p3 = 0;
        if (v2_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v2_5 = 0;
        }
        if (!v2_5.getItems().isEmpty()) {
            com.yunke.home.ui.newai.model.NewAiModelListAdapter v2_2 = p1.adapter;
            if (v2_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                v2_2 = 0;
            }
            com.yunke.home.ui.newai.model.NewAiModelListAdapter v2_4 = ((com.yunke.home.model.response.Model) v2_2.getItem(p4));
            if (v2_4 != null) {
                p1.selectedId = v2_4.getId();
                com.yunke.home.ui.newai.model.NewAiModelListAdapter v2_7 = p1.adapter;
                if (v2_7 != null) {
                    p3 = v2_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                }
                p3.setSelectedId(p1.selectedId);
                return;
            }
        }
        return;
    }

    private static final void initView$lambda$3(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        androidx.fragment.app.FragmentActivity v4_3 = p3.getSelectedModel();
        if (v4_3 != null) {
            androidx.fragment.app.FragmentActivity v4_1;
            android.content.Intent v0_3 = new android.content.Intent();
            v0_3.putExtra("model_id", v4_3.getId());
            v0_3.putExtra("model_name", v4_3.getModel_name());
            if (!android.text.TextUtils.isEmpty(v4_3.getLogo())) {
                v4_1 = v4_3.getLogo();
            } else {
                v4_1 = "";
            }
            v0_3.putExtra("model_logo", v4_1);
            p3.requireActivity().setResult(-1, v0_3);
            p3.requireActivity().finish();
            return;
        } else {
            androidx.fragment.app.FragmentActivity v3_2 = p3.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
            com.yunke.base.utils.s.a.a(v3_2, "请选择大模型");
            return;
        }
    }

    private final void observeList()
    {
        androidx.lifecycle.MutableLiveData v0_1 = this.getViewModel().getModelList();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.model.NewAiModelChooseFragment$sam$androidx_lifecycle_Observer$0 v3_1 = new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$sam$androidx_lifecycle_Observer$0;
        v3_1(new com.yunke.home.ui.newai.model.NewAiModelChooseFragment$observeList$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.newai.model.NewAiModelChooseFragment p0, com.chad.library.adapter4.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.home.ui.newai.model.NewAiModelChooseFragment.initView$lambda$0(p0, p1, p2, p3);
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_3;
        super.onCreate(p2);
        int v2_2 = this.requireActivity().getIntent();
        if (v2_2 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.getStringExtra("selected_model_id");
        }
        this.selectedId = v2_3;
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.observeList();
        this.getViewModel().loadModels("agent");
        return;
    }
}
