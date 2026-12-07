package com.yunke.home.databinding;
public final class FragmentLiveScriptCloudPickBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout barConfirm;
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final com.lihang.ShadowLayout btnConfirm;
    public final android.widget.LinearLayout llContent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvCategories;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvSelectedCount;

    private FragmentLiveScriptCloudPickBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p4, com.android.lib.base.widget.SimpleMultiStateView p5, com.lihang.ShadowLayout p6, android.widget.LinearLayout p7, androidx.recyclerview.widget.RecyclerView p8, com.hjq.bar.TitleBar p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.barConfirm = p2;
        this.baseListLayout = p3;
        this.baseRefreshLayout = p4;
        this.baseStateLayout = p5;
        this.btnConfirm = p6;
        this.llContent = p7;
        this.rvCategories = p8;
        this.titleBar = p9;
        this.tvSelectedCount = p10;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.bar_confirm;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.base_list_layout;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.base_refresh_layout;
                com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v6_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.base_state_layout;
                    com.android.lib.base.widget.SimpleMultiStateView v7_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.btn_confirm;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.ll_content;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.rv_categories;
                                androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.title_bar;
                                    com.hjq.bar.TitleBar v11_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_selected_count;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_script_cloud_pick, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveScriptCloudPickBinding.bind(v2_1);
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
