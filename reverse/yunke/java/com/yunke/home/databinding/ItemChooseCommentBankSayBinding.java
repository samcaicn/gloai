package com.yunke.home.databinding;
public final class ItemChooseCommentBankSayBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBase;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlayIndex;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlayType;
    public final com.lihang.ShadowLayout clSearch;
    public final android.widget.ImageView ivChildLeft;
    public final android.widget.ImageView ivChildRight;
    public final android.widget.ImageView ivChildTime;
    public final android.widget.ImageView ivChoose;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivPlayType;
    public final androidx.appcompat.widget.AppCompatSeekBar linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChildLeftMsg;
    public final android.widget.TextView tvChildName;
    public final android.widget.TextView tvChildRightMsg;
    public final android.widget.TextView tvChildTime;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPlayType;

    private ItemChooseCommentBankSayBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.lihang.ShadowLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.ImageView p11, androidx.appcompat.widget.AppCompatSeekBar p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, com.yunke.home.view.flow.TagFlowLayout p17, android.widget.TextView p18, android.widget.TextView p19)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.clPlayIndex = p3;
        this.clPlayType = p4;
        this.clSearch = p5;
        this.ivChildLeft = p6;
        this.ivChildRight = p7;
        this.ivChildTime = p8;
        this.ivChoose = p9;
        this.ivNameImg = p10;
        this.ivPlayType = p11;
        this.linearProgress = p12;
        this.tvChildLeftMsg = p13;
        this.tvChildName = p14;
        this.tvChildRightMsg = p15;
        this.tvChildTime = p16;
        this.tvCommentWords = p17;
        this.tvName = p18;
        this.tvPlayType = p19;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseCommentBankSayBinding bind(android.view.View p23)
    {
        int v1_0 = com.yunke.home.R$id.cl_base;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.clPlayIndex;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_play_type;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_search;
                    com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_child_left;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_child_right;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_child_time;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.iv_choose;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.iv_name_img;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.iv_play_type;
                                            android.widget.ImageView v14_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.linear_progress;
                                                androidx.appcompat.widget.AppCompatSeekBar v15_1 = ((androidx.appcompat.widget.AppCompatSeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_child_left_msg;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_child_name;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_child_right_msg;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_child_time;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_comment_words;
                                                                    com.yunke.home.view.flow.TagFlowLayout v20_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_name;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_play_type;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                            if (v22_1 != null) {
                                                                                return new com.yunke.home.databinding.ItemChooseCommentBankSayBinding(((androidx.constraintlayout.widget.ConstraintLayout) p23), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p23.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemChooseCommentBankSayBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseCommentBankSayBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseCommentBankSayBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseCommentBankSayBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_comment_bank_say, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseCommentBankSayBinding.bind(v2_1);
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
