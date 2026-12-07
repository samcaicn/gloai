package com.yunke.helper.ui.materialHome.aiWork;
public final class AutoSendGroupSyncProgressDialog extends androidx.fragment.app.DialogFragment {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$DialogCallBack c;

    static AutoSendGroupSyncProgressDialog()
    {
        return;
    }

    public AutoSendGroupSyncProgressDialog()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$special$$inlined$viewModels$default$1(this);
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel), new com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.u(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog.r(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding o(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel p(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p0)
    {
        return p0.s();
    }

    private static final void r(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$DialogCallBack v0_1 = p1.c;
        if (v0_1 != null) {
            v0_1.a();
        }
        p1.dismiss();
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel s()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendGroupSyncViewModel) this.b.getValue());
    }

    private static final void u(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.dismiss();
        return;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p6)
    {
        android.app.Dialog v6_1 = super.onCreateDialog(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v6_1.getWindow();
        if (v0_5 != null) {
            v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v2_0 = 0;
        v6_1.addContentView(android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559078, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_4 = v6_1.getWindow();
        if (v0_4 != null) {
            v2_0 = v0_4.getAttributes();
        }
        if (v2_0 != null) {
            v2_0.width = -1;
        }
        if (v2_0 != null) {
            v2_0.height = -2;
        }
        if (v0_4 != null) {
            v0_4.setAttributes(v2_0);
        }
        if (v0_4 != null) {
            v0_4.setGravity(17);
        }
        return v6_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.DialogAutoSendGroupSyncBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        androidx.lifecycle.MutableLiveData v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.clClose.setOnClickListener(new com.yunke.helper.ui.materialHome.aiWork.d5(this));
        this.s().i().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$onViewCreated$2(this)));
        return;
    }

    public final void q()
    {
        new android.os.Handler().postDelayed(new com.yunke.helper.ui.materialHome.aiWork.e5(this), 500);
        return;
    }

    public final com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog t()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog v1_1 = new com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog();
        v1_1.setArguments(v0_1);
        return v1_1;
    }

    public final void v(com.yunke.helper.ui.materialHome.aiWork.AutoSendGroupSyncProgressDialog$DialogCallBack p1)
    {
        this.c = p1;
        return;
    }
}
