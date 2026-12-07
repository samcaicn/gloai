package com.yunke.home.databinding;
public final class FragmentRemoteTtsTabBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final android.widget.TextView btnSearch;
    public final android.widget.EditText etSearch;
    public final androidx.appcompat.widget.AppCompatImageView ivClear;
    public final android.widget.ImageView ivSearch;
    public final com.lihang.ShadowLayout llSearchArea;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private FragmentRemoteTtsTabBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, android.widget.TextView p5, android.widget.EditText p6, androidx.appcompat.widget.AppCompatImageView p7, android.widget.ImageView p8, com.lihang.ShadowLayout p9, com.hjq.bar.TitleBar p10)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.btnSearch = p5;
        this.etSearch = p6;
        this.ivClear = p7;
        this.ivSearch = p8;
        this.llSearchArea = p9;
        this.titleBar = p10;
        return;
    }

    public static com.yunke.home.databinding.FragmentRemoteTtsTabBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v5_0 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v6_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.btnSearch;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.et_search;
                        android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.ivClear;
                            androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.iv_search;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.llSearchArea;
                                    com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.titleBar;
                                        com.hjq.bar.TitleBar v12_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.FragmentRemoteTtsTabBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.home.databinding.FragmentRemoteTtsTabBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentRemoteTtsTabBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentRemoteTtsTabBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentRemoteTtsTabBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_remote_tts_tab, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentRemoteTtsTabBinding.bind(v2_1);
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
