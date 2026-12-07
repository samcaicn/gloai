package com.yunke.home.databinding;
public final class ItemAddVideoShiftBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivDown;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivPostUp;
    public final android.widget.ImageView ivShowChange;
    public final android.widget.ImageView ivTime;
    public final android.widget.ImageView ivUp;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPostUp;
    public final android.widget.TextView tvTime;
    public final android.view.View vLine;
    public final android.view.View vLine02;

    private ItemAddVideoShiftBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.view.View p12, android.view.View p13)
    {
        this.rootView_ = p1;
        this.ivDown = p2;
        this.ivNameImg = p3;
        this.ivPostUp = p4;
        this.ivShowChange = p5;
        this.ivTime = p6;
        this.ivUp = p7;
        this.rootView = p8;
        this.tvName = p9;
        this.tvPostUp = p10;
        this.tvTime = p11;
        this.vLine = p12;
        this.vLine02 = p13;
        return;
    }

    public static com.yunke.home.databinding.ItemAddVideoShiftBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.home.R$id.iv_down;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.iv_name_img;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_post_up;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_show_change;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_time;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_up;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.rootView;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tv_name;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_post_up;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_time;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.v_line;
                                                android.view.View v15 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                                                if (v15 != null) {
                                                    v1_0 = com.yunke.home.R$id.v_line_02;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                                                    if (v16 != null) {
                                                        return new com.yunke.home.databinding.ItemAddVideoShiftBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15, v16);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemAddVideoShiftBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAddVideoShiftBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAddVideoShiftBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAddVideoShiftBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_add_video_shift, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAddVideoShiftBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
