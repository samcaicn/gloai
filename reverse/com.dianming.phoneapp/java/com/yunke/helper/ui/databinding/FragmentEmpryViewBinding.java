package com.yunke.helper.ui.databinding;
public final class FragmentEmpryViewBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.compose.ui.platform.ComposeView composeInputView;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding layoutBottom;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentEmpryViewBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.compose.ui.platform.ComposeView p3, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding p4)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.composeInputView = p3;
        this.layoutBottom = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentEmpryViewBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding v0_0 = 2131362270;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362270));
        if (v1_2 != null) {
            v0_0 = 2131362824;
            androidx.compose.ui.platform.ComposeView v2_1 = ((androidx.compose.ui.platform.ComposeView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362824));
            if (v2_1 != null) {
                v0_0 = 2131363878;
                com.yunke.helper.ui.databinding.FragmentEmpryViewBinding v3_0 = androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363878);
                if (v3_0 != null) {
                    return new com.yunke.helper.ui.databinding.FragmentEmpryViewBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v3_0));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentEmpryViewBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentEmpryViewBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentEmpryViewBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentEmpryViewBinding v2_1 = p2.inflate(2131559183, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentEmpryViewBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
