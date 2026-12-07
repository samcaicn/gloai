package com.yunke.login.databinding;
public final class ActivityVerifyPhoneBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Group codeGroup;
    public final android.widget.EditText editCodePhone;
    public final androidx.constraintlayout.widget.Group phoneGroup;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slPhone;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvAgain;
    public final android.widget.TextView tvAgainLeft;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvCodeHint;
    public final android.widget.TextView tvCodeTitle;
    public final android.widget.TextView tvPhone;
    public final android.widget.TextView tvSend;
    public final android.widget.TextView tvTitle;
    public final com.yunke.view.verificationEditView.VerificationCodeView verifyEditText;

    private ActivityVerifyPhoneBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Group p2, android.widget.EditText p3, androidx.constraintlayout.widget.Group p4, com.lihang.ShadowLayout p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, com.yunke.view.verificationEditView.VerificationCodeView p15)
    {
        this.rootView = p1;
        this.codeGroup = p2;
        this.editCodePhone = p3;
        this.phoneGroup = p4;
        this.slPhone = p5;
        this.titleBar = p6;
        this.tvAgain = p7;
        this.tvAgainLeft = p8;
        this.tvBtn = p9;
        this.tvCodeHint = p10;
        this.tvCodeTitle = p11;
        this.tvPhone = p12;
        this.tvSend = p13;
        this.tvTitle = p14;
        this.verifyEditText = p15;
        return;
    }

    public static com.yunke.login.databinding.ActivityVerifyPhoneBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.login.R$id.code_group;
        androidx.constraintlayout.widget.Group v5_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.login.R$id.edit_code_phone;
            android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.login.R$id.phone_group;
                androidx.constraintlayout.widget.Group v7_1 = ((androidx.constraintlayout.widget.Group) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.login.R$id.sl_phone;
                    com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.login.R$id.title_bar;
                        com.yunke.view.TitlebarUI v9_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.login.R$id.tv_again;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.login.R$id.tv_again_left;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.login.R$id.tv_btn;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.login.R$id.tv_code_hint;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.login.R$id.tv_code_title;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.login.R$id.tv_phone;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.login.R$id.tv_send;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.login.R$id.tv_title;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.login.R$id.verify_edit_text;
                                                            com.yunke.view.verificationEditView.VerificationCodeView v18_1 = ((com.yunke.view.verificationEditView.VerificationCodeView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.login.databinding.ActivityVerifyPhoneBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.login.databinding.ActivityVerifyPhoneBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityVerifyPhoneBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityVerifyPhoneBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityVerifyPhoneBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_verify_phone, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityVerifyPhoneBinding.bind(v2_1);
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
