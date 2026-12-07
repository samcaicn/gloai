package com.yunke.enterprise.databinding;
public final class UiTitlebarSearchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etSearch;
    public final android.widget.ImageView ivLeft;
    public final android.view.View line;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvSearch;
    public final android.widget.RelativeLayout uiRelativeLayout;

    private UiTitlebarSearchBinding(android.widget.RelativeLayout p1, android.widget.EditText p2, android.widget.ImageView p3, android.view.View p4, android.widget.TextView p5, android.widget.RelativeLayout p6)
    {
        this.rootView = p1;
        this.etSearch = p2;
        this.ivLeft = p3;
        this.line = p4;
        this.tvSearch = p5;
        this.uiRelativeLayout = p6;
        return;
    }

    public static com.yunke.enterprise.databinding.UiTitlebarSearchBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.enterprise.R$id.et_search;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.enterprise.R$id.iv_left;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.enterprise.R$id.line;
                android.view.View v6 = androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0);
                if (v6 != null) {
                    v0_0 = com.yunke.enterprise.R$id.tv_search;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.enterprise.databinding.UiTitlebarSearchBinding(((android.widget.RelativeLayout) p9), v4_1, v5_0, v6, v7_1, ((android.widget.RelativeLayout) p9));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.UiTitlebarSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.UiTitlebarSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.UiTitlebarSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.UiTitlebarSearchBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.ui_titlebar_search, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.UiTitlebarSearchBinding.bind(v2_1);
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
