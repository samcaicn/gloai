package com.yunke.helper.ui.databinding;
public final class FragmentSendFileBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clAddFile;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clComment;
    public final androidx.constraintlayout.widget.ConstraintLayout clFile;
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
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvAddFileBtn;
    public final android.widget.TextView tvFileTitle;

    private FragmentSendFileBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.constraintlayout.widget.ConstraintLayout p8, com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding p9, com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding p10, com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding p11, com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding p12, com.yunke.helper.ui.databinding.LayoutFunctionTabBinding p13, com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding p14, androidx.recyclerview.widget.RecyclerView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.clAddFile = p2;
        this.clBottom = p3;
        this.clComment = p4;
        this.clFile = p5;
        this.clLabel = p6;
        this.clParent = p7;
        this.clStartIndex = p8;
        this.layoutBottom = p9;
        this.layoutComment = p10;
        this.layoutLabel = p11;
        this.layoutStartIndex = p12;
        this.layoutTab = p13;
        this.layoutTime = p14;
        this.rv = p15;
        this.tvAddFileBtn = p16;
        this.tvFileTitle = p17;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentSendFileBinding bind(android.view.View p21)
    {
        int v1_0 = 2131362208;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362208));
        if (v5_1 != null) {
            v1_0 = 2131362270;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362270));
            if (v6_1 != null) {
                v1_0 = 2131362296;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362296));
                if (v7_1 != null) {
                    v1_0 = 2131362376;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362376));
                    if (v8_1 != null) {
                        v1_0 = 2131362451;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362451));
                        if (v9_1 != null) {
                            v1_0 = 2131362535;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362535));
                            if (v10_1 != null) {
                                v1_0 = 2131362645;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131362645));
                                if (v11_1 != null) {
                                    v1_0 = 2131363878;
                                    android.view.View v2_7 = androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131363878);
                                    if (v2_7 != null) {
                                        com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding v12 = com.yunke.helper.ui.databinding.LayoutFunctionBottomBtnBinding.bind(v2_7);
                                        v1_0 = 2131363879;
                                        android.view.View v2_8 = androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131363879);
                                        if (v2_8 != null) {
                                            com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding v13 = com.yunke.helper.ui.databinding.LayoutFunctionBigEditBinding.bind(v2_8);
                                            v1_0 = 2131363885;
                                            android.view.View v2_9 = androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131363885);
                                            if (v2_9 != null) {
                                                com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding v14 = com.yunke.helper.ui.databinding.LayoutFunctionLabelBinding.bind(v2_9);
                                                v1_0 = 2131363893;
                                                android.view.View v2_10 = androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131363893);
                                                if (v2_10 != null) {
                                                    com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding v15 = com.yunke.helper.ui.databinding.LayoutFunctionStartIndexBinding.bind(v2_10);
                                                    v1_0 = 2131363894;
                                                    android.view.View v2_11 = androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131363894);
                                                    if (v2_11 != null) {
                                                        com.yunke.helper.ui.databinding.LayoutFunctionTabBinding v16 = com.yunke.helper.ui.databinding.LayoutFunctionTabBinding.bind(v2_11);
                                                        v1_0 = 2131363895;
                                                        android.view.View v2_12 = androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131363895);
                                                        if (v2_12 != null) {
                                                            com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding v17 = com.yunke.helper.ui.databinding.LayoutFunctionTimeBinding.bind(v2_12);
                                                            v1_0 = 2131364389;
                                                            androidx.recyclerview.widget.RecyclerView v18_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131364389));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131364975;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131364975));
                                                                if (v19_1 != null) {
                                                                    v1_0 = 2131365330;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, 2131365330));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.helper.ui.databinding.FragmentSendFileBinding(((androidx.constraintlayout.widget.ConstraintLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12, v13, v14, v15, v16, v17, v18_1, v19_1, v20_1);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p21.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.FragmentSendFileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentSendFileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentSendFileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentSendFileBinding v2_1 = p2.inflate(2131559213, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentSendFileBinding.bind(v2_1);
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
