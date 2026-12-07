package com.yunke.login.databinding;
public final class ActivityCodeLoginBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout clAgreement;
    public final androidx.constraintlayout.widget.ConstraintLayout codeRela;
    public final android.widget.EditText editCode;
    public final android.widget.EditText editCodePhone;
    public final androidx.constraintlayout.widget.Group groupWechatLogin;
    public final android.widget.ImageView ivLogo;
    public final android.widget.ImageView ivWechatLogin;
    public final android.widget.TextView passLogin;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slCode;
    public final com.lihang.ShadowLayout slPhone;
    public final android.widget.TextView tvGetCode;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvLogin;
    public final android.widget.TextView tvLoginText;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvText;
    public final android.view.View viewLeft;
    public final android.view.View viewRight;

    private ActivityCodeLoginBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.EditText p5, android.widget.EditText p6, androidx.constraintlayout.widget.Group p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.TextView p10, com.lihang.ShadowLayout p11, com.lihang.ShadowLayout p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.view.View p19, android.view.View p20)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.clAgreement = p3;
        this.codeRela = p4;
        this.editCode = p5;
        this.editCodePhone = p6;
        this.groupWechatLogin = p7;
        this.ivLogo = p8;
        this.ivWechatLogin = p9;
        this.passLogin = p10;
        this.slCode = p11;
        this.slPhone = p12;
        this.tvGetCode = p13;
        this.tvHint = p14;
        this.tvLogin = p15;
        this.tvLoginText = p16;
        this.tvName = p17;
        this.tvText = p18;
        this.viewLeft = p19;
        this.viewRight = p20;
        return;
    }

    public static com.yunke.login.databinding.ActivityCodeLoginBinding bind(android.view.View p24)
    {
        int v1_0 = com.yunke.login.R$id.checkbox;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.login.R$id.cl_agreement;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.login.R$id.edit_code;
                android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                if (v8_1 != null) {
                    v1_0 = com.yunke.login.R$id.edit_code_phone;
                    android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                    if (v9_1 != null) {
                        v1_0 = com.yunke.login.R$id.group_wechat_login;
                        androidx.constraintlayout.widget.Group v10_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                        if (v10_1 != null) {
                            v1_0 = com.yunke.login.R$id.iv_logo;
                            android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                            if (v11_1 != null) {
                                v1_0 = com.yunke.login.R$id.iv_wechat_login;
                                android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                if (v12_1 != null) {
                                    v1_0 = com.yunke.login.R$id.pass_login;
                                    android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.login.R$id.sl_code;
                                        com.lihang.ShadowLayout v14_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.login.R$id.sl_phone;
                                            com.lihang.ShadowLayout v15_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.login.R$id.tv_get_code;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.login.R$id.tv_hint;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.login.R$id.tv_login;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.login.R$id.tv_login_text;
                                                            android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.login.R$id.tv_name;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.login.R$id.tv_text;
                                                                    android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                    if (v21_1 != null) {
                                                                        v1_0 = com.yunke.login.R$id.view_left;
                                                                        android.view.View v22 = androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0);
                                                                        if (v22 != null) {
                                                                            v1_0 = com.yunke.login.R$id.view_right;
                                                                            android.view.View v23 = androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0);
                                                                            if (v23 != null) {
                                                                                return new com.yunke.login.databinding.ActivityCodeLoginBinding(((androidx.constraintlayout.widget.ConstraintLayout) p24), v5_1, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p24), v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22, v23);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p24.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.login.databinding.ActivityCodeLoginBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityCodeLoginBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityCodeLoginBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityCodeLoginBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_code_login, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityCodeLoginBinding.bind(v2_1);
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
