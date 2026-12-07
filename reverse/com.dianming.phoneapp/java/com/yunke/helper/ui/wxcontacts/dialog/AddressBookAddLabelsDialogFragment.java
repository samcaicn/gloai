package com.yunke.helper.ui.wxcontacts.dialog;
public final class AddressBookAddLabelsDialogFragment extends androidx.fragment.app.DialogFragment {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding a;
    private com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment$OnClickListener b;

    static AddressBookAddLabelsDialogFragment()
    {
        return;
    }

    public AddressBookAddLabelsDialogFragment()
    {
        return;
    }

    public static synthetic void m(com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment.q(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment.p(p0, p1);
        return;
    }

    private static final void p(com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment$OnClickListener v2_1 = p1.b;
        if (v2_1 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
            String v0_3 = p1.a;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_3 = 0;
            }
            v2_1.a(v0_3.edit.getText().toString());
            p1.dismiss();
        }
        return;
    }

    private static final void q(com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.dismiss();
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment o()
    {
        return new com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment();
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_4 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
        v0_4.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        v5_1.addContentView(android.view.View.inflate(this.requireContext(), 2131559167, 0), new android.view.ViewGroup$LayoutParams(-1, -2));
        android.view.Window v0_3 = v5_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
        int v1_3 = v0_3.getAttributes();
        v1_3.width = -1;
        v1_3.height = -2;
        v0_3.setAttributes(v1_3);
        v0_3.setGravity(17);
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentAddressBookAddLabelsDialogBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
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
        android.widget.TextView v3_3 = this.a;
        com.yunke.helper.ui.wxcontacts.dialog.b v4_1 = 0;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.tvAdd.setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.a(this));
        android.widget.TextView v3_1 = this.a;
        if (v3_1 != null) {
            v4_1 = v3_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_1.tvCancel.setOnClickListener(new com.yunke.helper.ui.wxcontacts.dialog.b(this));
        return;
    }

    public final com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment r(com.yunke.helper.ui.wxcontacts.dialog.AddressBookAddLabelsDialogFragment$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clickListener");
        this.b = p2;
        return this;
    }
}
