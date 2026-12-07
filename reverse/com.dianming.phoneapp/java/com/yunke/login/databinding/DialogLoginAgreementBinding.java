package com.yunke.login.databinding;
public final class DialogLoginAgreementBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slCancel;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;

    private DialogLoginAgreementBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, com.lihang.ShadowLayout p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.slBtn = p2;
        this.slCancel = p3;
        this.tvContent = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.login.databinding.DialogLoginAgreementBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.login.R$id.sl_btn;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.login.R$id.sl_cancel;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.login.R$id.tv_content;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.login.R$id.tv_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.login.databinding.DialogLoginAgreementBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.login.databinding.DialogLoginAgreementBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.login.databinding.DialogLoginAgreementBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.login.databinding.DialogLoginAgreementBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.login.databinding.DialogLoginAgreementBinding v2_1 = p2.inflate(com.yunke.login.R$layout.dialog_login_agreement, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.login.databinding.DialogLoginAgreementBinding.bind(v2_1);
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
