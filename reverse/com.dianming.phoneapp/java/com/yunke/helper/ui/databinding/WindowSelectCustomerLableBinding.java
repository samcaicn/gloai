package com.yunke.helper.ui.databinding;
public final class WindowSelectCustomerLableBinding implements androidx.viewbinding.ViewBinding {
    public final com.liuguangqiang.swipeback.SwipeBackLayout container;
    public final android.widget.FrameLayout flContainer;
    public final android.widget.LinearLayout llAllContainer;
    public final android.widget.LinearLayout llSyncLable;
    public final android.widget.RelativeLayout rlOverlay;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.ScrollView sv;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvReset;
    public final android.widget.TextView updateMessage;

    private WindowSelectCustomerLableBinding(android.widget.RelativeLayout p1, com.liuguangqiang.swipeback.SwipeBackLayout p2, android.widget.FrameLayout p3, android.widget.LinearLayout p4, android.widget.LinearLayout p5, android.widget.RelativeLayout p6, android.widget.ScrollView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.container = p2;
        this.flContainer = p3;
        this.llAllContainer = p4;
        this.llSyncLable = p5;
        this.rlOverlay = p6;
        this.sv = p7;
        this.tvConfirm = p8;
        this.tvReset = p9;
        this.updateMessage = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362831;
        com.liuguangqiang.swipeback.SwipeBackLayout v4_1 = ((com.liuguangqiang.swipeback.SwipeBackLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362831));
        if (v4_1 != null) {
            v0_0 = 2131363202;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363202));
            if (v5_0 != null) {
                v0_0 = 2131363933;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363933));
                if (v6_1 != null) {
                    v0_0 = 2131364013;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364013));
                    if (v7_1 != null) {
                        v0_0 = 2131364363;
                        android.widget.RelativeLayout v8_1 = ((android.widget.RelativeLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364363));
                        if (v8_1 != null) {
                            v0_0 = 2131364731;
                            android.widget.ScrollView v9_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364731));
                            if (v9_1 != null) {
                                v0_0 = 2131365199;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365199));
                                if (v10_1 != null) {
                                    v0_0 = 2131365789;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365789));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366238;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366238));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding(((android.widget.RelativeLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding v2_1 = p2.inflate(2131560551, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowSelectCustomerLableBinding.bind(v2_1);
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
