package com.yunke.home.databinding;
public final class FragmentTimbreTabContentBinding implements androidx.viewbinding.ViewBinding {
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTimbre;
    public final android.widget.TextView tvEmpty;

    private FragmentTimbreTabContentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.baseRefreshLayout = p2;
        this.rvTimbre = p3;
        this.tvEmpty = p4;
        return;
    }

    public static com.yunke.home.databinding.FragmentTimbreTabContentBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.FragmentTimbreTabContentBinding v0_0 = com.yunke.home.R$id.base_refresh_layout;
        String v1_2 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.rv_timbre;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_empty;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.FragmentTimbreTabContentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentTimbreTabContentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentTimbreTabContentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentTimbreTabContentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentTimbreTabContentBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_timbre_tab_content, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentTimbreTabContentBinding.bind(v2_1);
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
