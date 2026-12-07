package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressSyncProgressDialog extends androidx.fragment.app.DialogFragment {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.DialogAddressSyncBinding a;
    private final kotlin.Lazy b;
    private long c;
    private com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$DialogCallBack d;

    static AddressSyncProgressDialog()
    {
        return;
    }

    public AddressSyncProgressDialog()
    {
        kotlin.Lazy v0_2 = new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$special$$inlined$viewModels$default$1(this);
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel), new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$special$$inlined$viewModels$default$2(v0_2), new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$special$$inlined$viewModels$default$3(v0_2, this));
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog.t(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.DialogAddressSyncBinding n(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$DialogCallBack o(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0)
    {
        return p0.d;
    }

    public static final synthetic long p(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p2)
    {
        return p2.c;
    }

    public static final synthetic com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel q(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0)
    {
        return p0.r();
    }

    private final com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel r()
    {
        return ((com.yunke.helper.ui.wxcontacts.viewmodel.AddressSyncViewModel) this.b.getValue());
    }

    private static final void t(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog p0, android.view.View p1)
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
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.DialogAddressSyncBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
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
        androidx.lifecycle.MutableLiveData v3_9 = this.requireArguments().getLong("syncTime", 0);
        this.c = v3_9;
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$onViewCreated$2 v0_2 = new StringBuilder();
        v0_2.append("---AddressSyncProgressDialog---syncStartTime:");
        v0_2.append(v3_9);
        com.yunke.util.j.c("wxz", v0_2.toString());
        androidx.lifecycle.MutableLiveData v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        v3_2.clClose.setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.m(this));
        this.r().k(this.c);
        this.r().f().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$onViewCreated$2(this)));
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog s(long p3)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putLong("syncTime", p3);
        com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog v3_2 = new com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog();
        v3_2.setArguments(v0_1);
        return v3_2;
    }

    public final void u(com.yunke.helper.ui.wxcontacts.dialog.AddressSyncProgressDialog$DialogCallBack p1)
    {
        this.d = p1;
        return;
    }
}
