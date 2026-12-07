package com.yunke.home.databinding;
public final class FragmentChooseScriptForStudioBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private FragmentChooseScriptForStudioBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, com.hjq.bar.TitleBar p5)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.titleBar = p5;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseScriptForStudioBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v5_0 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v6_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.title_bar;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.FragmentChooseScriptForStudioBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseScriptForStudioBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseScriptForStudioBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseScriptForStudioBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseScriptForStudioBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_script_for_studio, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseScriptForStudioBinding.bind(v2_1);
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
