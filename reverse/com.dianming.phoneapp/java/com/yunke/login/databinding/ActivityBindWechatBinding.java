package com.yunke.login.databinding;
public final class ActivityBindWechatBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivLink;
    public final android.widget.ImageView ivPhone;
    public final android.widget.ImageView ivWw;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slPhone;
    public final com.lihang.ShadowLayout slWechat;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvWxid;

    private ActivityBindWechatBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, com.lihang.ShadowLayout p7, com.yunke.view.TitlebarUI p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.ivLink = p2;
        this.ivPhone = p3;
        this.ivWw = p4;
        this.slBtn = p5;
        this.slPhone = p6;
        this.slWechat = p7;
        this.titleBar = p8;
        this.tvHint = p9;
        this.tvPhone = p10;
        this.tvTitle = p11;
        this.tvWxid = p12;
        return;
    }

    public static com.yunke.login.databinding.ActivityBindWechatBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.login.R$id.iv_link;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.login.R$id.iv_phone;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.login.R$id.iv_ww;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.login.R$id.sl_btn;
                    com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.login.R$id.sl_phone;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.login.R$id.sl_wechat;
                            com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.login.R$id.title_bar;
                                com.yunke.view.TitlebarUI v10_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.login.R$id.tv_hint;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.login.R$id.tv_phone;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.login.R$id.tv_title;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.login.R$id.tv_wxid;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.login.databinding.ActivityBindWechatBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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

    public static com.yunke.login.databinding.ActivityBindWechatBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityBindWechatBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityBindWechatBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityBindWechatBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_bind_wechat, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityBindWechatBinding.bind(v2_1);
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
