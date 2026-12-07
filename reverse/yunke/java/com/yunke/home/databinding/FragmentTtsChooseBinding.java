package com.yunke.home.databinding;
public final class FragmentTtsChooseBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final android.widget.TextView btnConfirm;
    public final androidx.appcompat.widget.AppCompatTextView btnSearch;
    public final androidx.appcompat.widget.AppCompatEditText etSearch;
    public final androidx.appcompat.widget.AppCompatImageView ivClear;
    public final androidx.appcompat.widget.AppCompatImageView ivSearch;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutSearch;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvSelectedInfo;

    private FragmentTtsChooseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, android.widget.TextView p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatEditText p7, androidx.appcompat.widget.AppCompatImageView p8, androidx.appcompat.widget.AppCompatImageView p9, androidx.constraintlayout.widget.ConstraintLayout p10, androidx.constraintlayout.widget.ConstraintLayout p11, com.hjq.bar.TitleBar p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.btnConfirm = p5;
        this.btnSearch = p6;
        this.etSearch = p7;
        this.ivClear = p8;
        this.ivSearch = p9;
        this.layoutBottom = p10;
        this.layoutSearch = p11;
        this.titleBar = p12;
        this.tvCount = p13;
        this.tvSelectedInfo = p14;
        return;
    }

    public static com.yunke.home.databinding.FragmentTtsChooseBinding bind(android.view.View p18)
    {
        int v1_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v6_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v7_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btn_confirm;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.btn_search;
                        androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.et_search;
                            androidx.appcompat.widget.AppCompatEditText v10_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_clear;
                                androidx.appcompat.widget.AppCompatImageView v11_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.iv_search;
                                    androidx.appcompat.widget.AppCompatImageView v12_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.layout_bottom;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.layout_search;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.titleBar;
                                                com.hjq.bar.TitleBar v15_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvCount;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_selected_info;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p18, v1_0));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.home.databinding.FragmentTtsChooseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentTtsChooseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentTtsChooseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentTtsChooseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentTtsChooseBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_tts_choose, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentTtsChooseBinding.bind(v2_1);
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
