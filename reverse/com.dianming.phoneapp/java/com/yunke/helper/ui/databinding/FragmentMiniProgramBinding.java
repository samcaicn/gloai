package com.yunke.helper.ui.databinding;
public final class FragmentMiniProgramBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clComment;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    public final androidx.constraintlayout.widget.ConstraintLayout clStartIndex;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding layoutBottom;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding layoutComment;
    public final com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding layoutLabel;
    public final com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding layoutStartIndex;
    public final com.yunke.helper.ui.databinding.LayoutFunctionTabBinding layoutTab;
    public final com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding layoutTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private FragmentMiniProgramBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding p7, com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding p8, com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding p9, com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding p10, com.yunke.helper.ui.databinding.LayoutFunctionTabBinding p11, com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding p12)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clComment = p3;
        this.clLabel = p4;
        this.clParent = p5;
        this.clStartIndex = p6;
        this.layoutBottom = p7;
        this.layoutComment = p8;
        this.layoutLabel = p9;
        this.layoutStartIndex = p10;
        this.layoutTab = p11;
        this.layoutTime = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentMiniProgramBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362270;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362270));
        if (v4_1 != null) {
            v0_0 = 2131362296;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362296));
            if (v5_0 != null) {
                v0_0 = 2131362451;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362451));
                if (v6_1 != null) {
                    v0_0 = 2131362535;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362535));
                    if (v7_1 != null) {
                        v0_0 = 2131362645;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362645));
                        if (v8_1 != null) {
                            v0_0 = 2131363878;
                            android.view.View v1_4 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363878);
                            if (v1_4 != null) {
                                com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding v9 = com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v1_4);
                                v0_0 = 2131363879;
                                android.view.View v1_5 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363879);
                                if (v1_5 != null) {
                                    com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding v10 = com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding.bind(v1_5);
                                    v0_0 = 2131363885;
                                    android.view.View v1_6 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363885);
                                    if (v1_6 != null) {
                                        com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding v11 = com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding.bind(v1_6);
                                        v0_0 = 2131363893;
                                        android.view.View v1_7 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363893);
                                        if (v1_7 != null) {
                                            com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding v12 = com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding.bind(v1_7);
                                            v0_0 = 2131363894;
                                            android.view.View v1_8 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363894);
                                            if (v1_8 != null) {
                                                com.yunke.helper.ui.databinding.LayoutFunctionTabBinding v13 = com.yunke.helper.ui.databinding.LayoutFunctionTabBinding.bind(v1_8);
                                                v0_0 = 2131363895;
                                                android.view.View v1_9 = androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363895);
                                                if (v1_9 != null) {
                                                    return new com.yunke.helper.ui.databinding.FragmentMiniProgramBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9, v10, v11, v12, v13, com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding.bind(v1_9));
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentMiniProgramBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentMiniProgramBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentMiniProgramBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentMiniProgramBinding v2_1 = p2.inflate(2131559201, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentMiniProgramBinding.bind(v2_1);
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
