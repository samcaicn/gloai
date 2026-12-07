package com.yunke.aioutbound.databinding;
public final class DialogPayQrcodeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibClose;
    public final android.widget.ImageView ivQrCode;
    public final androidx.constraintlayout.widget.ConstraintLayout rootView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView_;
    public final android.widget.TextView tvAmount;
    public final android.widget.TextView tvEffectiveTip;
    public final android.widget.TextView tvHint;
    public final android.widget.TextView tvPaid;
    public final android.widget.TextView tvProblem;
    public final android.widget.TextView tvTitle;

    private DialogPayQrcodeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageButton p3, android.widget.ImageView p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView_ = p1;
        this.contentLayout = p2;
        this.ibClose = p3;
        this.ivQrCode = p4;
        this.rootView = p5;
        this.tvAmount = p6;
        this.tvEffectiveTip = p7;
        this.tvHint = p8;
        this.tvPaid = p9;
        this.tvProblem = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogPayQrcodeBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.contentLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.ibClose;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.ivQrCode;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.tvAmount;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                    if (v8_1 != null) {
                        v0_0 = jo3.tvEffectiveTip;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                        if (v9_1 != null) {
                            v0_0 = jo3.tvHint;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvPaid;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tvProblem;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v12_1 != null) {
                                        v0_0 = jo3.tvTitle;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v13_1 != null) {
                                            return new com.yunke.aioutbound.databinding.DialogPayQrcodeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogPayQrcodeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogPayQrcodeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogPayQrcodeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogPayQrcodeBinding v2_1 = p2.inflate(ap3.dialog_pay_qrcode, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogPayQrcodeBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView_;
    }
}
