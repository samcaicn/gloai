package com.yunke.helper.ui.databinding;
public final class FragmentSettingGroupRemarkBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    public final androidx.compose.ui.platform.ComposeView composeInputView;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding layoutBottom;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentSettingGroupRemarkBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.compose.ui.platform.ComposeView p4, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding p5)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clParent = p3;
        this.composeInputView = p4;
        this.layoutBottom = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362270;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362270));
        if (v4_1 != null) {
            v0_0 = 2131362535;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362535));
            if (v5_0 != null) {
                v0_0 = 2131362824;
                androidx.compose.ui.platform.ComposeView v6_1 = ((androidx.compose.ui.platform.ComposeView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362824));
                if (v6_1 != null) {
                    v0_0 = 2131363878;
                    android.view.View v1_2 = androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363878);
                    if (v1_2 != null) {
                        return new com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v1_2));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding v2_1 = p2.inflate(2131559217, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentSettingGroupRemarkBinding.bind(v2_1);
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
