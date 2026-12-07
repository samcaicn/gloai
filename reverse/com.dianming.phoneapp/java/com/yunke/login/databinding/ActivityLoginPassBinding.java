package com.yunke.login.databinding;
public final class ActivityLoginPassBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout clAgreement;
    public final androidx.constraintlayout.widget.ConstraintLayout codeRela;
    public final android.widget.EditText editPass;
    public final android.widget.EditText editPassPhone;
    public final androidx.constraintlayout.widget.Group groupWechatLogin;
    public final android.widget.CheckBox isshow;
    public final android.widget.ImageView ivClear;
    public final android.widget.ImageView ivLogo;
    public final android.widget.ImageView ivWechatLogin;
    public final android.widget.TextView passLogin;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCode;
    public final com.lihang.ShadowLayout slPhone;
    public final android.widget.TextView tvForgotPassword;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvLogin;
    public final android.widget.TextView tvLoginText;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvText;
    public final android.view.View viewLeft;
    public final android.view.View viewRight;

    private ActivityLoginPassBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.EditText p5, android.widget.EditText p6, androidx.constraintlayout.widget.Group p7, android.widget.CheckBox p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.ImageView p11, android.widget.TextView p12, com.lihang.ShadowLayout p13, com.lihang.ShadowLayout p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.view.View p21, android.view.View p22)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.clAgreement = p3;
        this.codeRela = p4;
        this.editPass = p5;
        this.editPassPhone = p6;
        this.groupWechatLogin = p7;
        this.isshow = p8;
        this.ivClear = p9;
        this.ivLogo = p10;
        this.ivWechatLogin = p11;
        this.passLogin = p12;
        this.slCode = p13;
        this.slPhone = p14;
        this.tvForgotPassword = p15;
        this.tvHint = p16;
        this.tvLogin = p17;
        this.tvLoginText = p18;
        this.tvName = p19;
        this.tvText = p20;
        this.viewLeft = p21;
        this.viewRight = p22;
        return;
    }

    public static com.yunke.login.databinding.ActivityLoginPassBinding bind(android.view.View p26)
    {
        int v1_0 = com.yunke.login.R$id.checkbox;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.login.R$id.cl_agreement;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.login.R$id.edit_pass;
                android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                if (v8_1 != null) {
                    v1_0 = com.yunke.login.R$id.edit_pass_phone;
                    android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                    if (v9_1 != null) {
                        v1_0 = com.yunke.login.R$id.group_wechat_login;
                        androidx.constraintlayout.widget.Group v10_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                        if (v10_1 != null) {
                            v1_0 = com.yunke.login.R$id.isshow;
                            android.widget.CheckBox v11_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                            if (v11_1 != null) {
                                v1_0 = com.yunke.login.R$id.iv_clear;
                                android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                if (v12_1 != null) {
                                    v1_0 = com.yunke.login.R$id.iv_logo;
                                    android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.login.R$id.iv_wechat_login;
                                        android.widget.ImageView v14_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.login.R$id.pass_login;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.login.R$id.sl_code;
                                                com.lihang.ShadowLayout v16_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.login.R$id.sl_phone;
                                                    com.lihang.ShadowLayout v17_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.login.R$id.tv_forgot_password;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.login.R$id.tv_hint;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.login.R$id.tv_login;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.login.R$id.tv_login_text;
                                                                    android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.login.R$id.tv_name;
                                                                        android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                        if (v22_1 != null) {
                                                                            v1_0 = com.yunke.login.R$id.tv_text;
                                                                            android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                            if (v23_1 != null) {
                                                                                v1_0 = com.yunke.login.R$id.view_left;
                                                                                android.view.View v24 = androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0);
                                                                                if (v24 != null) {
                                                                                    v1_0 = com.yunke.login.R$id.view_right;
                                                                                    android.view.View v25 = androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0);
                                                                                    if (v25 != null) {
                                                                                        return new com.yunke.login.databinding.ActivityLoginPassBinding(((androidx.constraintlayout.widget.ConstraintLayout) p26), v5_1, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p26), v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24, v25);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p26.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.login.databinding.ActivityLoginPassBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityLoginPassBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityLoginPassBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityLoginPassBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_login_pass, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityLoginPassBinding.bind(v2_1);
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
