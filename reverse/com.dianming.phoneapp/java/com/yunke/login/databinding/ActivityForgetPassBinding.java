package com.yunke.login.databinding;
public final class ActivityForgetPassBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout centent;
    public final android.widget.EditText editPass;
    public final android.widget.EditText editPassAgain;
    public final android.widget.TextView error;
    public final android.widget.TextView errorAgain;
    public final android.widget.ImageView errorPassImage;
    public final android.widget.ImageView errorPassImageAgain;
    public final android.widget.Button forgetCodeLogin;
    public final com.yunke.login.ClearableEditText forgetEditCodePhone;
    public final android.widget.TextView forgetError;
    public final android.widget.RelativeLayout forgetPhoneRel;
    public final android.widget.TextView forgetTitle;
    public final android.widget.TextView forgetTitleSize;
    public final android.widget.TextView forgetTitleSizePhone;
    public final com.yunke.login.VerifyEditText forgetVerifyEditText;
    public final android.widget.TextView forgetVerifyTime;
    public final android.widget.TextView forgetVerifyYuying;
    public final android.widget.RelativeLayout forgetYzmRel;
    public final android.widget.CheckBox isshow;
    public final android.widget.CheckBox isshowAgain;
    public final android.widget.ImageView ivLoginLogo;
    public final android.widget.Button passLoginAgain;
    public final android.widget.RelativeLayout phoneRelPass;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView titleBar;
    public final android.widget.LinearLayout updateLinear;

    private ActivityForgetPassBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.EditText p3, android.widget.EditText p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.Button p9, com.yunke.login.ClearableEditText p10, android.widget.TextView p11, android.widget.RelativeLayout p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, com.yunke.login.VerifyEditText p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.RelativeLayout p19, android.widget.CheckBox p20, android.widget.CheckBox p21, android.widget.ImageView p22, android.widget.Button p23, android.widget.RelativeLayout p24, android.widget.TextView p25, android.widget.LinearLayout p26)
    {
        this.rootView = p1;
        this.centent = p2;
        this.editPass = p3;
        this.editPassAgain = p4;
        this.error = p5;
        this.errorAgain = p6;
        this.errorPassImage = p7;
        this.errorPassImageAgain = p8;
        this.forgetCodeLogin = p9;
        this.forgetEditCodePhone = p10;
        this.forgetError = p11;
        this.forgetPhoneRel = p12;
        this.forgetTitle = p13;
        this.forgetTitleSize = p14;
        this.forgetTitleSizePhone = p15;
        this.forgetVerifyEditText = p16;
        this.forgetVerifyTime = p17;
        this.forgetVerifyYuying = p18;
        this.forgetYzmRel = p19;
        this.isshow = p20;
        this.isshowAgain = p21;
        this.ivLoginLogo = p22;
        this.passLoginAgain = p23;
        this.phoneRelPass = p24;
        this.titleBar = p25;
        this.updateLinear = p26;
        return;
    }

    public static com.yunke.login.databinding.ActivityForgetPassBinding bind(android.view.View p30)
    {
        int v1_0 = com.yunke.login.R$id.centent;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.login.R$id.edit_pass;
            android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.login.R$id.edit_pass_again;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.login.R$id.error;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.login.R$id.error_again;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.login.R$id.error_pass_image;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.login.R$id.error_pass_image_again;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.login.R$id.forget_code_login;
                                    android.widget.Button v12_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.login.R$id.forget_edit_code_phone;
                                        com.yunke.login.ClearableEditText v13_1 = ((com.yunke.login.ClearableEditText) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.login.R$id.forget_error;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.login.R$id.forget_phone_rel;
                                                android.widget.RelativeLayout v15_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.login.R$id.forget_title;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.login.R$id.forget_title_size;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.login.R$id.forget_title_size_phone;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.login.R$id.forget_verify_edit_text;
                                                                com.yunke.login.VerifyEditText v19_1 = ((com.yunke.login.VerifyEditText) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.login.R$id.forget_verify_time;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.login.R$id.forget_verify_yuying;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.login.R$id.forget_yzm_rel;
                                                                            android.widget.RelativeLayout v22_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.login.R$id.isshow;
                                                                                android.widget.CheckBox v23_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.login.R$id.isshow_again;
                                                                                    android.widget.CheckBox v24_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.login.R$id.iv_login_logo;
                                                                                        android.widget.ImageView v25_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.login.R$id.pass_login_again;
                                                                                            android.widget.Button v26_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.login.R$id.phone_rel_pass;
                                                                                                android.widget.RelativeLayout v27_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.login.R$id.title_bar;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.login.R$id.update_linear;
                                                                                                        android.widget.LinearLayout v29_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p30, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            return new com.yunke.login.databinding.ActivityForgetPassBinding(((android.widget.RelativeLayout) p30), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p30.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.login.databinding.ActivityForgetPassBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityForgetPassBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityForgetPassBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityForgetPassBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_forget_pass, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityForgetPassBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
