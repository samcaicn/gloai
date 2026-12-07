package com.yunke.login.databinding;
public final class ActivityWechatLoginBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText editCode;
    public final android.widget.EditText editCodePhone;
    public final android.widget.ImageView ivLink;
    public final android.widget.ImageView ivPhone;
    public final android.widget.ImageView ivWw;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCode;
    public final com.lihang.ShadowLayout slPhone;
    public final android.widget.TextView tvErrorMessage;
    public final android.widget.TextView tvGetCode;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvLogin;
    public final android.widget.TextView tvTitle;

    private ActivityWechatLoginBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.EditText p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, com.lihang.ShadowLayout p7, com.lihang.ShadowLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.editCode = p2;
        this.editCodePhone = p3;
        this.ivLink = p4;
        this.ivPhone = p5;
        this.ivWw = p6;
        this.slCode = p7;
        this.slPhone = p8;
        this.tvErrorMessage = p9;
        this.tvGetCode = p10;
        this.tvHint = p11;
        this.tvLogin = p12;
        this.tvTitle = p13;
        return;
    }

    public static com.yunke.login.databinding.ActivityWechatLoginBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.login.R$id.edit_code;
        android.widget.EditText v5_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.login.R$id.edit_code_phone;
            android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.login.R$id.iv_link;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.login.R$id.iv_phone;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.login.R$id.iv_ww;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.login.R$id.sl_code;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.login.R$id.sl_phone;
                                com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.login.R$id.tv_error_message;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.login.R$id.tv_get_code;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.login.R$id.tv_hint;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.login.R$id.tv_login;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.login.R$id.tv_title;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.login.databinding.ActivityWechatLoginBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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

    public static com.yunke.login.databinding.ActivityWechatLoginBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityWechatLoginBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityWechatLoginBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityWechatLoginBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_wechat_login, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityWechatLoginBinding.bind(v2_1);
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
