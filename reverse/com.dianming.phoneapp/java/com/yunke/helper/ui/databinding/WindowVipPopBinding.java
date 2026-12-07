package com.yunke.helper.ui.databinding;
public final class WindowVipPopBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView message;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvOpening;
    public final android.widget.TextView tvUnderstandVip;
    public final android.widget.TextView tvVipMessage;

    private WindowVipPopBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.message = p2;
        this.tvOpening = p3;
        this.tvUnderstandVip = p4;
        this.tvVipMessage = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowVipPopBinding bind(android.view.View p8)
    {
        int v0_0 = 2131364097;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364097));
        if (v4_1 != null) {
            v0_0 = 2131365662;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365662));
            if (v5_0 != null) {
                v0_0 = 2131366103;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366103));
                if (v6_1 != null) {
                    v0_0 = 2131366125;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366125));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.WindowVipPopBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowVipPopBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowVipPopBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowVipPopBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowVipPopBinding v2_1 = p2.inflate(2131560564, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowVipPopBinding.bind(v2_1);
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
