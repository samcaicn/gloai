package com.yunke.home.databinding;
public final class FragmentShowVoiceLibraryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final com.lihang.ShadowLayout clSearch;
    public final android.widget.EditText etSearch;
    public final android.widget.ImageView ivSearch;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvSearchBtn;

    private FragmentShowVoiceLibraryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, androidx.constraintlayout.widget.ConstraintLayout p5, com.lihang.ShadowLayout p6, android.widget.EditText p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.clBottom = p5;
        this.clSearch = p6;
        this.etSearch = p7;
        this.ivSearch = p8;
        this.tvAdd = p9;
        this.tvSearchBtn = p10;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowVoiceLibraryBinding bind(android.view.View p13)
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
                    v0_0 = com.yunke.home.R$id.cl_bottom;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.cl_search;
                        com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.et_search;
                            android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.iv_search;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_add;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_search_btn;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                        if (v12_1 != null) {
                                            return new com.yunke.home.databinding.FragmentShowVoiceLibraryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.home.databinding.FragmentShowVoiceLibraryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowVoiceLibraryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowVoiceLibraryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowVoiceLibraryBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_voice_library, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowVoiceLibraryBinding.bind(v2_1);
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
