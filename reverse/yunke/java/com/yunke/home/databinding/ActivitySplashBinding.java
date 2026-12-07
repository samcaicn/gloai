package com.yunke.home.databinding;
public final class ActivitySplashBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.Barrier barrierInputs;
    public final androidx.appcompat.widget.AppCompatEditText etCode;
    public final androidx.appcompat.widget.AppCompatEditText etPassword;
    public final androidx.appcompat.widget.AppCompatEditText etPhone;
    public final android.widget.ImageView iv;
    public final android.widget.ImageView ivLogo;
    public final androidx.constraintlayout.widget.ConstraintLayout loginCard;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.FrameLayout slBtn;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvSendCode;
    public final android.widget.TextView tvSwitchType;
    public final android.widget.TextView tvSwitchWorkbench;
    public final androidx.appcompat.widget.AppCompatTextView tvWorkbenchPhone;

    private ActivitySplashBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.Barrier p2, androidx.appcompat.widget.AppCompatEditText p3, androidx.appcompat.widget.AppCompatEditText p4, androidx.appcompat.widget.AppCompatEditText p5, android.widget.ImageView p6, android.widget.ImageView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.FrameLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, androidx.appcompat.widget.AppCompatTextView p14)
    {
        this.rootView = p1;
        this.barrierInputs = p2;
        this.etCode = p3;
        this.etPassword = p4;
        this.etPhone = p5;
        this.iv = p6;
        this.ivLogo = p7;
        this.loginCard = p8;
        this.slBtn = p9;
        this.tvBtn = p10;
        this.tvSendCode = p11;
        this.tvSwitchType = p12;
        this.tvSwitchWorkbench = p13;
        this.tvWorkbenchPhone = p14;
        return;
    }

    public static com.yunke.home.databinding.ActivitySplashBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.home.R$id.barrier_inputs;
        androidx.constraintlayout.widget.Barrier v5_1 = ((androidx.constraintlayout.widget.Barrier) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.et_code;
            androidx.appcompat.widget.AppCompatEditText v6_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.et_password;
                androidx.appcompat.widget.AppCompatEditText v7_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.et_phone;
                    androidx.appcompat.widget.AppCompatEditText v8_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_logo;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.login_card;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.sl_btn;
                                    android.widget.FrameLayout v12_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tv_btn;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_send_code;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_switch_type;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_switch_workbench;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_workbench_phone;
                                                        androidx.appcompat.widget.AppCompatTextView v17_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.home.databinding.ActivitySplashBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ActivitySplashBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivitySplashBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivitySplashBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivitySplashBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_splash, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivitySplashBinding.bind(v2_1);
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
