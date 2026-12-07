package com.yunke.aioutbound.databinding;
public final class ItemCallLogBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibAddWx;
    public final android.widget.ImageButton ibCall;
    public final android.widget.ImageButton ibSms;
    public final android.widget.ImageButton ibWhatsApp;
    public final android.widget.ImageView ivCallType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvIntention;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPersonnel;
    public final android.widget.TextView tvSim;
    public final android.widget.TextView tvTime;

    private ItemCallLogBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.ImageButton p3, android.widget.ImageButton p4, android.widget.ImageButton p5, android.widget.ImageView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.ibAddWx = p2;
        this.ibCall = p3;
        this.ibSms = p4;
        this.ibWhatsApp = p5;
        this.ivCallType = p6;
        this.tvIntention = p7;
        this.tvName = p8;
        this.tvPersonnel = p9;
        this.tvSim = p10;
        this.tvTime = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemCallLogBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.ibAddWx;
        android.widget.ImageButton v4_1 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.ibCall;
            android.widget.ImageButton v5_0 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.ibSms;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.ibWhatsApp;
                    android.widget.ImageButton v7_1 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.ivCallType;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvIntention;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvName;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvPersonnel;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvSim;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvTime;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                            if (v13_1 != null) {
                                                return new com.yunke.aioutbound.databinding.ItemCallLogBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemCallLogBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemCallLogBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemCallLogBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemCallLogBinding v2_1 = p2.inflate(ap3.item_call_log, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemCallLogBinding.bind(v2_1);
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
