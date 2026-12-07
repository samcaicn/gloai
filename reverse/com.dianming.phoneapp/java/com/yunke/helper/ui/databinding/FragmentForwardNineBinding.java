package com.yunke.helper.ui.databinding;
public final class FragmentForwardNineBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    public final androidx.constraintlayout.widget.ConstraintLayout clSendCount;
    public final androidx.constraintlayout.widget.ConstraintLayout clStartIndex;
    public final android.widget.EditText editSendCount;
    public final com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding layoutBottom;
    public final com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding layoutLabel;
    public final com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding layoutStartIndex;
    public final com.yunke.helper.ui.databinding.LayoutFunctionTabBinding layoutTab;
    public final com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding layoutTime;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvHelp;
    public final android.widget.TextView tvSendCountLeft;
    public final android.widget.TextView tvSendCountSetting;
    public final android.widget.TextView tvSendCountTitle;

    private FragmentForwardNineBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.EditText p7, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding p8, com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding p9, com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding p10, com.yunke.helper.ui.databinding.LayoutFunctionTabBinding p11, com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clLabel = p3;
        this.clParent = p4;
        this.clSendCount = p5;
        this.clStartIndex = p6;
        this.editSendCount = p7;
        this.layoutBottom = p8;
        this.layoutLabel = p9;
        this.layoutStartIndex = p10;
        this.layoutTab = p11;
        this.layoutTime = p12;
        this.tvHelp = p13;
        this.tvSendCountLeft = p14;
        this.tvSendCountSetting = p15;
        this.tvSendCountTitle = p16;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentForwardNineBinding bind(android.view.View p20)
    {
        int v1_0 = 2131362270;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362270));
        if (v5_1 != null) {
            v1_0 = 2131362451;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362451));
            if (v6_1 != null) {
                v1_0 = 2131362535;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362535));
                if (v7_1 != null) {
                    v1_0 = 2131362608;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362608));
                    if (v8_1 != null) {
                        v1_0 = 2131362645;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362645));
                        if (v9_1 != null) {
                            v1_0 = 2131362988;
                            android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362988));
                            if (v10_1 != null) {
                                v1_0 = 2131363878;
                                android.view.View v2_5 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363878);
                                if (v2_5 != null) {
                                    com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding v11 = com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v2_5);
                                    v1_0 = 2131363885;
                                    android.view.View v2_6 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363885);
                                    if (v2_6 != null) {
                                        com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding v12 = com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding.bind(v2_6);
                                        v1_0 = 2131363893;
                                        android.view.View v2_7 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363893);
                                        if (v2_7 != null) {
                                            com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding v13 = com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding.bind(v2_7);
                                            v1_0 = 2131363894;
                                            android.view.View v2_8 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363894);
                                            if (v2_8 != null) {
                                                com.yunke.helper.ui.databinding.LayoutFunctionTabBinding v14 = com.yunke.helper.ui.databinding.LayoutFunctionTabBinding.bind(v2_8);
                                                v1_0 = 2131363895;
                                                android.view.View v2_9 = androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363895);
                                                if (v2_9 != null) {
                                                    com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding v15 = com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding.bind(v2_9);
                                                    v1_0 = 2131365396;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365396));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365852;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365852));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131365853;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365853));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131365854;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365854));
                                                                if (v19_1 != null) {
                                                                    return new com.yunke.helper.ui.databinding.FragmentForwardNineBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12, v13, v14, v15, v16_1, v17_1, v18_1, v19_1);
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
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentForwardNineBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentForwardNineBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentForwardNineBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentForwardNineBinding v2_1 = p2.inflate(2131559184, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentForwardNineBinding.bind(v2_1);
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
