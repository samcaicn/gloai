package com.yunke.helper.ui.databinding;
public final class WindowVipSharePopBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView message;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvOpening;
    public final android.widget.TextView tvShare;

    private WindowVipSharePopBinding(android.widget.RelativeLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.message = p2;
        this.tvOpening = p3;
        this.tvShare = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.WindowVipSharePopBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.WindowVipSharePopBinding v0_0 = 2131364097;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364097));
        if (v1_2 != null) {
            v0_0 = 2131365662;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365662));
            if (v2_1 != null) {
                v0_0 = 2131365892;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365892));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.WindowVipSharePopBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.WindowVipSharePopBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.WindowVipSharePopBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.WindowVipSharePopBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.WindowVipSharePopBinding v2_1 = p2.inflate(2131560565, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.WindowVipSharePopBinding.bind(v2_1);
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
