package com.yunke.home.databinding;
public final class ItemInteractionVoiceBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clBase;
    public final android.widget.ImageView ivDown;
    public final android.widget.ImageView ivPlayType;
    public final android.widget.ImageView ivShowChange;
    public final android.widget.ImageView ivTimeImg;
    public final android.widget.ImageView ivUp;
    public final androidx.appcompat.widget.AppCompatSeekBar linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChildTime;
    public final android.widget.TextView tvName;
    public final android.view.View vLine;
    public final android.view.View vLine02;

    private ItemInteractionVoiceBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, androidx.appcompat.widget.AppCompatSeekBar p8, android.widget.TextView p9, android.widget.TextView p10, android.view.View p11, android.view.View p12)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.ivDown = p3;
        this.ivPlayType = p4;
        this.ivShowChange = p5;
        this.ivTimeImg = p6;
        this.ivUp = p7;
        this.linearProgress = p8;
        this.tvChildTime = p9;
        this.tvName = p10;
        this.vLine = p11;
        this.vLine02 = p12;
        return;
    }

    public static com.yunke.home.databinding.ItemInteractionVoiceBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.cl_base;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_down;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_play_type;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_show_change;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_time_img;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.iv_up;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.linear_progress;
                                androidx.appcompat.widget.AppCompatSeekBar v10_1 = ((androidx.appcompat.widget.AppCompatSeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_child_time;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_name;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.v_line;
                                            android.view.View v13 = androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0);
                                            if (v13 != null) {
                                                v0_0 = com.yunke.home.R$id.v_line_02;
                                                android.view.View v14 = androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0);
                                                if (v14 != null) {
                                                    return new com.yunke.home.databinding.ItemInteractionVoiceBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13, v14);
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

    public static com.yunke.home.databinding.ItemInteractionVoiceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemInteractionVoiceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemInteractionVoiceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemInteractionVoiceBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_interaction_voice, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemInteractionVoiceBinding.bind(v2_1);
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
