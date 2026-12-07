package com.yunke.helper.ui.databinding;
public final class DialogLaunchAgreementBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clAgree;
    public final com.lihang.ShadowLayout clDisagree;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAgree;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvContentTitle;
    public final android.widget.TextView tvDisagree;
    public final android.widget.TextView tvTitle;

    private DialogLaunchAgreementBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, com.lihang.ShadowLayout p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clAgree = p2;
        this.clDisagree = p3;
        this.tvAgree = p4;
        this.tvContent = p5;
        this.tvContentTitle = p6;
        this.tvDisagree = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362225;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362225));
        if (v4_1 != null) {
            v0_0 = 2131362349;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362349));
            if (v5_0 != null) {
                v0_0 = 2131365011;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365011));
                if (v6_1 != null) {
                    v0_0 = 2131365207;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365207));
                    if (v7_1 != null) {
                        v0_0 = 2131365216;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365216));
                        if (v8_1 != null) {
                            v0_0 = 2131365290;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365290));
                            if (v9_1 != null) {
                                v0_0 = 2131366050;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366050));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding v2_1 = p2.inflate(2131559110, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.DialogLaunchAgreementBinding.bind(v2_1);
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
