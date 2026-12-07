package com.yunke.aioutbound.databinding;
public final class PopupCustomerRemarkBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView bvKey;
    public final android.widget.ImageView ivAnzhu;
    public final android.widget.ImageView ivLeft;
    public final android.widget.RelativeLayout llBeizhu;
    public final android.widget.LinearLayout llBeizhuSpeed;
    public final android.widget.RelativeLayout llBottom;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvDianji;
    public final android.widget.TextView tvKey;
    public final android.widget.TextView tvQueding;
    public final android.widget.TextView tvQueding1;
    public final android.widget.TextView tvQuxiao;
    public final android.widget.EditText tvValue;

    private PopupCustomerRemarkBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.RelativeLayout p5, android.widget.LinearLayout p6, android.widget.RelativeLayout p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.EditText p13)
    {
        this.rootView = p1;
        this.bvKey = p2;
        this.ivAnzhu = p3;
        this.ivLeft = p4;
        this.llBeizhu = p5;
        this.llBeizhuSpeed = p6;
        this.llBottom = p7;
        this.tvDianji = p8;
        this.tvKey = p9;
        this.tvQueding = p10;
        this.tvQueding1 = p11;
        this.tvQuxiao = p12;
        this.tvValue = p13;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding bind(android.view.View p17)
    {
        int v1_0 = jo3.bv_key;
        android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
        if (v5_1 != null) {
            v1_0 = jo3.iv_anzhu;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v1_0, p17));
            if (v6_1 != null) {
                v1_0 = jo3.iv_left;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v1_0, p17));
                if (v7_1 != null) {
                    v1_0 = jo3.ll_beizhu;
                    android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p17));
                    if (v8_1 != null) {
                        v1_0 = jo3.ll_beizhu_speed;
                        android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) ww4.a(v1_0, p17));
                        if (v9_1 != null) {
                            v1_0 = jo3.ll_bottom;
                            android.widget.RelativeLayout v10_1 = ((android.widget.RelativeLayout) ww4.a(v1_0, p17));
                            if (v10_1 != null) {
                                v1_0 = jo3.tv_dianji;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tv_key;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tv_queding;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tv_queding1;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tv_quxiao;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tv_value;
                                                    android.widget.EditText v16_1 = ((android.widget.EditText) ww4.a(v1_0, p17));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding(((android.widget.LinearLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        mv4.b("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding v2_1 = p2.inflate(ap3.popup_customer_remark, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerRemarkBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
