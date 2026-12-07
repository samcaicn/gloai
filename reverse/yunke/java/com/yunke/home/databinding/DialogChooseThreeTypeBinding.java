package com.yunke.home.databinding;
public final class DialogChooseThreeTypeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnCommit;
    public final androidx.constraintlayout.widget.ConstraintLayout clType1;
    public final androidx.constraintlayout.widget.ConstraintLayout clType2;
    public final androidx.constraintlayout.widget.ConstraintLayout clType3;
    public final android.widget.ImageView ivClosed;
    public final android.widget.ImageView ivType1;
    public final android.widget.ImageView ivType2;
    public final android.widget.ImageView ivType3;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvType1;
    public final android.widget.TextView tvType2;
    public final android.widget.TextView tvType3;
    public final android.widget.TextView tvTypeDesc1;
    public final android.widget.TextView tvTypeDesc2;
    public final android.widget.TextView tvTypeDesc3;

    private DialogChooseThreeTypeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, androidx.constraintlayout.widget.ConstraintLayout p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.btnCommit = p2;
        this.clType1 = p3;
        this.clType2 = p4;
        this.clType3 = p5;
        this.ivClosed = p6;
        this.ivType1 = p7;
        this.ivType2 = p8;
        this.ivType3 = p9;
        this.root = p10;
        this.tvTitle = p11;
        this.tvType1 = p12;
        this.tvType2 = p13;
        this.tvType3 = p14;
        this.tvTypeDesc1 = p15;
        this.tvTypeDesc2 = p16;
        this.tvTypeDesc3 = p17;
        return;
    }

    public static com.yunke.home.databinding.DialogChooseThreeTypeBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_type_1;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_type_2;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_type_3;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_closed;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_type_1;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_type_2;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.iv_type_3;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_title;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_type_1;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_type_2;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_type_3;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_type_desc_1;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_type_desc_2;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_type_desc_3;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v20_1 != null) {
                                                                    return new com.yunke.home.databinding.DialogChooseThreeTypeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, ((androidx.constraintlayout.widget.ConstraintLayout) p21), v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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

    public static com.yunke.home.databinding.DialogChooseThreeTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChooseThreeTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChooseThreeTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChooseThreeTypeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_choose_three_type, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChooseThreeTypeBinding.bind(v2_1);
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
