package com.yunke.helper.ui.databinding;
public final class FragmentShareMaterialBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clComment;
    public final androidx.constraintlayout.widget.ConstraintLayout clFirst;
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding layoutBottom;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding layoutComment;
    public final com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding layoutFirst;
    public final com.yunke.helper.ui.databinding.LayoutFunctionTabBinding layoutTab;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentShareMaterialBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding p6, com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding p7, com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding p8, com.yunke.helper.ui.databinding.LayoutFunctionTabBinding p9)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clComment = p3;
        this.clFirst = p4;
        this.clParent = p5;
        this.layoutBottom = p6;
        this.layoutComment = p7;
        this.layoutFirst = p8;
        this.layoutTab = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentShareMaterialBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362270;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362270));
        if (v4_1 != null) {
            v0_0 = 2131362296;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362296));
            if (v5_0 != null) {
                v0_0 = 2131362380;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362380));
                if (v6_1 != null) {
                    v0_0 = 2131362535;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362535));
                    if (v7_1 != null) {
                        v0_0 = 2131363878;
                        android.view.View v1_3 = androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363878);
                        if (v1_3 != null) {
                            com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding v8 = com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v1_3);
                            v0_0 = 2131363879;
                            android.view.View v1_4 = androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363879);
                            if (v1_4 != null) {
                                com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding v9 = com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding.bind(v1_4);
                                v0_0 = 2131363882;
                                android.view.View v1_5 = androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363882);
                                if (v1_5 != null) {
                                    com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding v10 = com.yunke.helper.ui.databinding.LayoutFunctionFirstHintBinding.bind(v1_5);
                                    v0_0 = 2131363894;
                                    android.view.View v1_6 = androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363894);
                                    if (v1_6 != null) {
                                        return new com.yunke.helper.ui.databinding.FragmentShareMaterialBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8, v9, v10, com.yunke.helper.ui.databinding.LayoutFunctionTabBinding.bind(v1_6));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentShareMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentShareMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentShareMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentShareMaterialBinding v2_1 = p2.inflate(2131559218, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentShareMaterialBinding.bind(v2_1);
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
