package com.yunke.home.databinding;
public final class FragmentTimbreListBinding implements androidx.viewbinding.ViewBinding {
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTimbre;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvEmpty;

    private FragmentTimbreListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.baseRefreshLayout = p2;
        this.rvTimbre = p3;
        this.titleBar = p4;
        this.tvEmpty = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentTimbreListBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.base_refresh_layout;
        com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v4_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.rv_timbre;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.title_bar;
                com.hjq.bar.TitleBar v6_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_empty;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentTimbreListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentTimbreListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentTimbreListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentTimbreListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentTimbreListBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_timbre_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentTimbreListBinding.bind(v2_1);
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
