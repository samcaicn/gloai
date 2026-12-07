package com.yunke.home.databinding;
public final class ItemChooseVoiceBankSayBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBase;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlayType;
    public final com.lihang.ShadowLayout clSearch;
    public final android.widget.ImageView ivChildLeft;
    public final android.widget.ImageView ivChildRight;
    public final android.widget.ImageView ivChoose;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivPlayType;
    public final com.yunke.home.view.CustomProgressBar linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChildLeftMsg;
    public final android.widget.TextView tvChildName;
    public final android.widget.TextView tvChildRightMsg;
    public final android.widget.TextView tvChildTime;
    public final android.widget.TextView tvDetails;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPlayType;

    private ItemChooseVoiceBankSayBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.lihang.ShadowLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, com.yunke.home.view.CustomProgressBar p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.clPlayType = p3;
        this.clSearch = p4;
        this.ivChildLeft = p5;
        this.ivChildRight = p6;
        this.ivChoose = p7;
        this.ivNameImg = p8;
        this.ivPlayType = p9;
        this.linearProgress = p10;
        this.tvChildLeftMsg = p11;
        this.tvChildName = p12;
        this.tvChildRightMsg = p13;
        this.tvChildTime = p14;
        this.tvDetails = p15;
        this.tvName = p16;
        this.tvPlayType = p17;
        return;
    }

    public static com.yunke.home.databinding.ItemChooseVoiceBankSayBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.home.R$id.cl_base;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_play_type;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_search;
                com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_child_left;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_child_right;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_choose;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_name_img;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.iv_play_type;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.linear_progress;
                                        com.yunke.home.view.CustomProgressBar v13_1 = ((com.yunke.home.view.CustomProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_child_left_msg;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_child_name;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_child_right_msg;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_child_time;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_details;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_name;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_play_type;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.home.databinding.ItemChooseVoiceBankSayBinding(((androidx.constraintlayout.widget.ConstraintLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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

    public static com.yunke.home.databinding.ItemChooseVoiceBankSayBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemChooseVoiceBankSayBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemChooseVoiceBankSayBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemChooseVoiceBankSayBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_choose_voice_bank_say, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemChooseVoiceBankSayBinding.bind(v2_1);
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
