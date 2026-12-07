package com.yunke.home.databinding;
public final class FragmentChoosePasterLayerBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView baseListLayout;
    public final com.android.lib.base.widget.ScrollChildSwipeRefreshLayout baseRefreshLayout;
    public final com.android.lib.base.widget.SimpleMultiStateView baseStateLayout;
    public final androidx.appcompat.widget.AppCompatTextView btnAddPlayList;
    public final androidx.appcompat.widget.AppCompatTextView btnSearch;
    public final androidx.appcompat.widget.AppCompatTextView btnSelectAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlayList;
    public final androidx.appcompat.widget.AppCompatEditText etSearch;
    public final androidx.appcompat.widget.AppCompatImageView ivClear;
    public final androidx.appcompat.widget.AppCompatImageView ivSearch;
    public final android.widget.LinearLayout layoutBreadcrumb;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutSearch;
    public final com.yunke.home.databinding.LayoutTabEmptyLocalBinding layoutTabEmpty;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final androidx.appcompat.widget.AppCompatTextView tvBreadcrumbInfo;
    public final android.widget.TextView tvCount;
    public final androidx.appcompat.widget.AppCompatTextView tvReturn;
    public final androidx.appcompat.widget.AppCompatTextView tvSelectedInfo;

    private FragmentChoosePasterLayerBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.android.lib.base.widget.ScrollChildSwipeRefreshLayout p3, com.android.lib.base.widget.SimpleMultiStateView p4, androidx.appcompat.widget.AppCompatTextView p5, androidx.appcompat.widget.AppCompatTextView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.appcompat.widget.AppCompatEditText p9, androidx.appcompat.widget.AppCompatImageView p10, androidx.appcompat.widget.AppCompatImageView p11, android.widget.LinearLayout p12, androidx.constraintlayout.widget.ConstraintLayout p13, com.yunke.home.databinding.LayoutTabEmptyLocalBinding p14, com.hjq.bar.TitleBar p15, androidx.appcompat.widget.AppCompatTextView p16, android.widget.TextView p17, androidx.appcompat.widget.AppCompatTextView p18, androidx.appcompat.widget.AppCompatTextView p19)
    {
        this.rootView = p1;
        this.baseListLayout = p2;
        this.baseRefreshLayout = p3;
        this.baseStateLayout = p4;
        this.btnAddPlayList = p5;
        this.btnSearch = p6;
        this.btnSelectAll = p7;
        this.clPlayList = p8;
        this.etSearch = p9;
        this.ivClear = p10;
        this.ivSearch = p11;
        this.layoutBreadcrumb = p12;
        this.layoutSearch = p13;
        this.layoutTabEmpty = p14;
        this.titleBar = p15;
        this.tvBreadcrumbInfo = p16;
        this.tvCount = p17;
        this.tvReturn = p18;
        this.tvSelectedInfo = p19;
        return;
    }

    public static com.yunke.home.databinding.FragmentChoosePasterLayerBinding bind(android.view.View p23)
    {
        int v1_0 = com.yunke.home.R$id.base_list_layout;
        androidx.recyclerview.widget.RecyclerView v5_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.base_refresh_layout;
            com.android.lib.base.widget.ScrollChildSwipeRefreshLayout v6_1 = ((com.android.lib.base.widget.ScrollChildSwipeRefreshLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.base_state_layout;
                com.android.lib.base.widget.SimpleMultiStateView v7_1 = ((com.android.lib.base.widget.SimpleMultiStateView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btnAddPlayList;
                    androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.btn_search;
                        androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.btnSelectAll;
                            androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.clPlayList;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.et_search;
                                    androidx.appcompat.widget.AppCompatEditText v12_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.iv_clear;
                                        androidx.appcompat.widget.AppCompatImageView v13_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.iv_search;
                                            androidx.appcompat.widget.AppCompatImageView v14_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.layout_breadcrumb;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.layout_search;
                                                    androidx.constraintlayout.widget.ConstraintLayout v16_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.layout_tab_empty;
                                                        android.view.View v2_13 = androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0);
                                                        if (v2_13 != null) {
                                                            com.yunke.home.databinding.LayoutTabEmptyLocalBinding v17 = com.yunke.home.databinding.LayoutTabEmptyLocalBinding.bind(v2_13);
                                                            v1_0 = com.yunke.home.R$id.title_bar;
                                                            com.hjq.bar.TitleBar v18_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_breadcrumb_info;
                                                                androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvCount;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_return;
                                                                        androidx.appcompat.widget.AppCompatTextView v21_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_selected_info;
                                                                            androidx.appcompat.widget.AppCompatTextView v22_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p23, v1_0));
                                                                            if (v22_1 != null) {
                                                                                return new com.yunke.home.databinding.FragmentChoosePasterLayerBinding(((androidx.constraintlayout.widget.ConstraintLayout) p23), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17, v18_1, v19_1, v20_1, v21_1, v22_1);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p23.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentChoosePasterLayerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChoosePasterLayerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChoosePasterLayerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChoosePasterLayerBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_paster_layer, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChoosePasterLayerBinding.bind(v2_1);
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
