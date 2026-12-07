package com.yunke.helper.ui.databinding;
public final class WindowTaskToastBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivRedEnvelopes;
    public final android.widget.ImageView ivTaskStatus;
    public final android.widget.LinearLayout llPerBtn;
    public final android.widget.RelativeLayout rlContainer;
    public final android.widget.RelativeLayout rlRedEnvelopes;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvMessageTitle;
    public final android.widget.TextView tvOk;
    public final android.widget.TextView tvPerText;
    public final android.widget.TextView tvReadMessage;
    public final android.widget.TextView tvRelieve;
    public final android.widget.TextView tvRight;

    private WindowTaskToastBinding(android.widget.RelativeLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.RelativeLayout p5, android.widget.RelativeLayout p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.ivRedEnvelopes = p2;
        this.ivTaskStatus = p3;
        this.llPerBtn = p4;
        this.rlContainer = p5;
        this.rlRedEnvelopes = p6;
        this.tvLeft = p7;
        this.tvMessage = p8;
        this.tvMessageTitle = p9;
        this.tvOk = p10;
        this.tvPerText = p11;
        this.tvReadMessage = p12;
        this.tvRelieve = p13;
        this.tvRight = p14;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowTaskToastBinding bind(android.view.View p18)
    {
        int v1_0 = 2131363716;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363716));
        if (v5_1 != null) {
            v1_0 = 2131363787;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363787));
            if (v6_1 != null) {
                v1_0 = 2131363999;
                android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131363999));
                if (v7_1 != null) {
                    v1_0 = 2131364356;
                    android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364356));
                    if (v8_1 != null) {
                        v1_0 = 2131364366;
                        android.widget.RelativeLayout v9_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131364366));
                        if (v9_1 != null) {
                            v1_0 = 2131365468;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365468));
                            if (v10_1 != null) {
                                v1_0 = 2131365517;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365517));
                                if (v11_1 != null) {
                                    v1_0 = 2131365546;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365546));
                                    if (v12_1 != null) {
                                        v1_0 = 2131365649;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365649));
                                        if (v13_1 != null) {
                                            v1_0 = 2131365680;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365680));
                                            if (v14_1 != null) {
                                                v1_0 = 2131365740;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365740));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365769;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365769));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365801;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, 2131365801));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.helper.ui.databinding.WindowTaskToastBinding(((android.widget.RelativeLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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

    public static com.yunke.helper.ui.databinding.WindowTaskToastBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowTaskToastBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowTaskToastBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowTaskToastBinding v2_1 = p2.inflate(2131560562, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowTaskToastBinding.bind(v2_1);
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
