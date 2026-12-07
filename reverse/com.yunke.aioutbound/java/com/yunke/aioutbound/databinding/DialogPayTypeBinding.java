package com.yunke.aioutbound.databinding;
public final class DialogPayTypeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout aliLayout;
    public final android.widget.CheckBox cbAli;
    public final android.widget.CheckBox cbScan;
    public final android.widget.CheckBox cbWx;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final android.widget.ImageButton ibClose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout scanLayout;
    public final android.widget.TextView tvAmount;
    public final android.widget.TextView tvEffectiveTip;
    public final android.widget.TextView tvPackageTag;
    public final android.widget.TextView tvPay;
    public final android.widget.TextView tvSymbol;
    public final androidx.constraintlayout.widget.ConstraintLayout wxLayout;

    private DialogPayTypeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.CheckBox p3, android.widget.CheckBox p4, android.widget.CheckBox p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.ImageButton p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, androidx.constraintlayout.widget.ConstraintLayout p14)
    {
        this.rootView = p1;
        this.aliLayout = p2;
        this.cbAli = p3;
        this.cbScan = p4;
        this.cbWx = p5;
        this.contentLayout = p6;
        this.ibClose = p7;
        this.scanLayout = p8;
        this.tvAmount = p9;
        this.tvEffectiveTip = p10;
        this.tvPackageTag = p11;
        this.tvPay = p12;
        this.tvSymbol = p13;
        this.wxLayout = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogPayTypeBinding bind(android.view.View p18)
    {
        int v1_0 = jo3.aliLayout;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = jo3.cbAli;
            android.widget.CheckBox v6_1 = ((android.widget.CheckBox) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = jo3.cbScan;
                android.widget.CheckBox v7_1 = ((android.widget.CheckBox) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = jo3.cbWx;
                    android.widget.CheckBox v8_1 = ((android.widget.CheckBox) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = jo3.contentLayout;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = jo3.ibClose;
                            android.widget.ImageButton v10_1 = ((android.widget.ImageButton) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = jo3.scanLayout;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p18));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvAmount;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvEffectiveTip;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvPackageTag;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvPay;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvSymbol;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.wxLayout;
                                                        androidx.constraintlayout.widget.ConstraintLayout v17_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v1_0, p18));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.DialogPayTypeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        mv4.b("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.DialogPayTypeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogPayTypeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogPayTypeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogPayTypeBinding v2_1 = p2.inflate(ap3.dialog_pay_type, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogPayTypeBinding.bind(v2_1);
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
