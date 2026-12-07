package com.yunke.home.databinding;
public final class DialogChooseTwoTypeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnCommit;
    public final androidx.constraintlayout.widget.ConstraintLayout clType1;
    public final androidx.constraintlayout.widget.ConstraintLayout clType2;
    public final android.widget.ImageView ivClosed;
    public final android.widget.ImageView ivType1;
    public final android.widget.ImageView ivType2;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvType1;
    public final android.widget.TextView tvType2;
    public final android.widget.TextView tvTypeDesc1;
    public final android.widget.TextView tvTypeDesc2;

    private DialogChooseTwoTypeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.btnCommit = p2;
        this.clType1 = p3;
        this.clType2 = p4;
        this.ivClosed = p5;
        this.ivType1 = p6;
        this.ivType2 = p7;
        this.root = p8;
        this.tvTitle = p9;
        this.tvType1 = p10;
        this.tvType2 = p11;
        this.tvTypeDesc1 = p12;
        this.tvTypeDesc2 = p13;
        return;
    }

    public static com.yunke.home.databinding.DialogChooseTwoTypeBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_type_1;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_type_2;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_closed;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_type_1;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_type_2;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.tv_title;
                                android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                if (v12_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tv_type_1;
                                    android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_type_2;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_type_desc_1;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_type_desc_2;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                if (v16_1 != null) {
                                                    return new com.yunke.home.databinding.DialogChooseTwoTypeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, ((androidx.constraintlayout.widget.ConstraintLayout) p17), v12_1, v13_1, v14_1, v15_1, v16_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogChooseTwoTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogChooseTwoTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogChooseTwoTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogChooseTwoTypeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_choose_two_type, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogChooseTwoTypeBinding.bind(v2_1);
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
