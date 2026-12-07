package com.yunke.login.databinding;
public final class ActivityPassLoginBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout centent;
    public final android.widget.EditText editPass;
    public final com.yunke.login.ClearableEditText editPassPhone;
    public final android.widget.TextView errorPass;
    public final android.widget.ImageView errorPassImage;
    public final android.widget.TextView errorPhone;
    public final android.widget.TextView forgetPass;
    public final android.widget.CheckBox isshow;
    public final android.widget.ImageView ivLoginLogo;
    public final android.widget.RadioGroup llCompanyContainer;
    public final android.widget.Button passLogin;
    public final android.widget.RelativeLayout passRela;
    public final android.widget.TextView passTitle;
    public final android.widget.RelativeLayout phoneRel;
    public final android.widget.RelativeLayout phoneRelPass;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView titleBar;
    public final android.widget.TextView yzmLogin;

    private ActivityPassLoginBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.EditText p3, com.yunke.login.ClearableEditText p4, android.widget.TextView p5, android.widget.ImageView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.CheckBox p9, android.widget.ImageView p10, android.widget.RadioGroup p11, android.widget.Button p12, android.widget.RelativeLayout p13, android.widget.TextView p14, android.widget.RelativeLayout p15, android.widget.RelativeLayout p16, android.widget.TextView p17, android.widget.TextView p18)
    {
        this.rootView = p1;
        this.centent = p2;
        this.editPass = p3;
        this.editPassPhone = p4;
        this.errorPass = p5;
        this.errorPassImage = p6;
        this.errorPhone = p7;
        this.forgetPass = p8;
        this.isshow = p9;
        this.ivLoginLogo = p10;
        this.llCompanyContainer = p11;
        this.passLogin = p12;
        this.passRela = p13;
        this.passTitle = p14;
        this.phoneRel = p15;
        this.phoneRelPass = p16;
        this.titleBar = p17;
        this.yzmLogin = p18;
        return;
    }

    public static com.yunke.login.databinding.ActivityPassLoginBinding bind(android.view.View p22)
    {
        int v1_0 = com.yunke.login.R$id.centent;
        android.widget.LinearLayout v5_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.login.R$id.edit_pass;
            android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.login.R$id.edit_pass_phone;
                com.yunke.login.ClearableEditText v7_1 = ((com.yunke.login.ClearableEditText) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.login.R$id.error_pass;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.login.R$id.error_pass_image;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.login.R$id.error_phone;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.login.R$id.forget_pass;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.login.R$id.isshow;
                                    android.widget.CheckBox v12_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.login.R$id.iv_login_logo;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.login.R$id.ll_company_container;
                                            android.widget.RadioGroup v14_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.login.R$id.pass_login;
                                                android.widget.Button v15_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.login.R$id.pass_title;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.login.R$id.phone_rel;
                                                        android.widget.RelativeLayout v18_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.login.R$id.phone_rel_pass;
                                                            android.widget.RelativeLayout v19_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.login.R$id.title_bar;
                                                                android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                if (v20_1 != null) {
                                                                    v1_0 = com.yunke.login.R$id.yzm_login;
                                                                    android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                    if (v21_1 != null) {
                                                                        return new com.yunke.login.databinding.ActivityPassLoginBinding(((android.widget.RelativeLayout) p22), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, ((android.widget.RelativeLayout) p22), v17_1, v18_1, v19_1, v20_1, v21_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p22.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.login.databinding.ActivityPassLoginBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.ActivityPassLoginBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.ActivityPassLoginBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.ActivityPassLoginBinding v2_1 = p2.inflate(com.yunke.login.R$layout.activity_pass_login, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.ActivityPassLoginBinding.bind(v2_1);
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
