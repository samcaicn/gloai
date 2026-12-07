package com.yunke.home.databinding;
public final class FragmentChooseInteractionLibraryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clChooseAll;
    public final com.lihang.ShadowLayout clSearch;
    public final android.widget.EditText etSearch;
    public final android.widget.CheckBox image;
    public final android.widget.ImageView ivSearch;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvBottomMsg;
    public final android.widget.ImageView tvConfirm;
    public final android.widget.TextView tvSearchBtn;

    private FragmentChooseInteractionLibraryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, com.lihang.ShadowLayout p7, android.widget.EditText p8, android.widget.CheckBox p9, android.widget.ImageView p10, androidx.constraintlayout.widget.ConstraintLayout p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.ImageView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.clBottom = p5;
        this.clChooseAll = p6;
        this.clSearch = p7;
        this.etSearch = p8;
        this.image = p9;
        this.ivSearch = p10;
        this.root = p11;
        this.tvAll = p12;
        this.tvBottomMsg = p13;
        this.tvConfirm = p14;
        this.tvSearchBtn = p15;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v6_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v7_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_bottom;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.cl_choose_all;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.cl_search;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.et_search;
                                android.widget.EditText v11_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.image;
                                    android.widget.CheckBox v12_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.iv_search;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_all;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_bottom_msg;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_confirm;
                                                    android.widget.ImageView v17_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_search_btn;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v18_1 != null) {
                                                            return new com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, ((androidx.constraintlayout.widget.ConstraintLayout) p19), v15_1, v16_1, v17_1, v18_1);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_interaction_library, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseInteractionLibraryBinding.bind(v2_1);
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
