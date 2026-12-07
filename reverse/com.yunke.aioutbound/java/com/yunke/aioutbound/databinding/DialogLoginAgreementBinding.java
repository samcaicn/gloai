package com.yunke.aioutbound.databinding;
public final class DialogLoginAgreementBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.FrameLayout slBtn;
    public final android.widget.FrameLayout slCancel;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvTitle;

    private DialogLoginAgreementBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.FrameLayout p2, android.widget.FrameLayout p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.slBtn = p2;
        this.slCancel = p3;
        this.tvContent = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogLoginAgreementBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.sl_btn;
        android.widget.FrameLayout v4_1 = ((android.widget.FrameLayout) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.sl_cancel;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tv_content;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.DialogLoginAgreementBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogLoginAgreementBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogLoginAgreementBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogLoginAgreementBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogLoginAgreementBinding v2_1 = p2.inflate(ap3.dialog_login_agreement, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogLoginAgreementBinding.bind(v2_1);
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
