package com.yunke.helper.dialog;
public final class HomeGuideDialogFragment extends androidx.fragment.app.DialogFragment {
    public static final int c = 8;
    private com.yunke.helper.ui.databinding.FragmentDialogHomeGuideBinding a;
    private com.yunke.helper.dialog.HomeGuideDialogFragment$OnSelectListener b;

    static HomeGuideDialogFragment()
    {
        return;
    }

    public HomeGuideDialogFragment()
    {
        return;
    }

    public static synthetic void m(com.yunke.helper.dialog.HomeGuideDialogFragment p0, android.view.View p1)
    {
        com.yunke.helper.dialog.HomeGuideDialogFragment.o(p0, p1);
        return;
    }

    private static final void o(com.yunke.helper.dialog.HomeGuideDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.helper.dialog.HomeGuideDialogFragment$OnSelectListener v1_1 = p0.b;
        if (v1_1 != null) {
            v1_1.a();
        }
        p0.dismiss();
        return;
    }

    public final com.yunke.helper.dialog.HomeGuideDialogFragment n()
    {
        com.yunke.helper.dialog.HomeGuideDialogFragment v0_1 = new com.yunke.helper.dialog.HomeGuideDialogFragment();
        v0_1.setArguments(new android.os.Bundle());
        return v0_1;
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p5)
    {
        android.app.Dialog v5_1 = super.onCreateDialog(p5);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "super.onCreateDialog(savedInstanceState)");
        android.view.Window v0_5 = v5_1.getWindow();
        if (v0_5 != null) {
            v0_5.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
        }
        android.view.WindowManager$LayoutParams v2_0 = 0;
        v5_1.addContentView(android.view.LayoutInflater.from(this.requireActivity()).inflate(2131559177, 0), new android.view.ViewGroup$LayoutParams(-1, -1));
        android.view.Window v0_4 = v5_1.getWindow();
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
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
            v0_4.setSoftInputMode(v2_0.softInputMode);
        }
        if (v0_4 != null) {
            v0_4.setGravity(48);
        }
        return v5_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentDialogHomeGuideBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        return v1_2.getRoot();
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        android.widget.ImageView v2_1 = this.a;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.ivClose.setOnClickListener(new com.yunke.helper.dialog.q0(this));
        return;
    }

    public final void setDialogListener(com.yunke.helper.dialog.HomeGuideDialogFragment$OnSelectListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }
}
