package com.yunke.home.databinding;
public final class LayoutTabEmptyLocalBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatButton baseRetryBtn;
    public final android.widget.ImageView baseRetryIcon;
    public final android.widget.TextView baseRetryTv;
    public final android.widget.TextView retryDesc;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;

    private LayoutTabEmptyLocalBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.appcompat.widget.AppCompatButton p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.baseRetryBtn = p2;
        this.baseRetryIcon = p3;
        this.baseRetryTv = p4;
        this.retryDesc = p5;
        return;
    }

    public static com.yunke.home.databinding.LayoutTabEmptyLocalBinding bind(android.view.View p8)
    {
        int v0_0 = com.android.lib.base.R$id.base_retry_btn;
        androidx.appcompat.widget.AppCompatButton v4_1 = ((androidx.appcompat.widget.AppCompatButton) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.android.lib.base.R$id.base_retry_icon;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.android.lib.base.R$id.base_retry_tv;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.retry_desc;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.LayoutTabEmptyLocalBinding(((androidx.appcompat.widget.LinearLayoutCompat) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutTabEmptyLocalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutTabEmptyLocalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutTabEmptyLocalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutTabEmptyLocalBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_tab_empty_local, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutTabEmptyLocalBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
