package com.yunke.home.databinding;
public final class FragmentShowMediaTabLocalBgmusicLandBinding implements androidx.viewbinding.ViewBinding {
    public final android.view.View divider;
    public final android.view.View dividerV;
    public final androidx.fragment.app.FragmentContainerView fragmentContainer;
    public final androidx.appcompat.widget.AppCompatImageView ivAddGroupArrow;
    public final com.yunke.home.databinding.LayoutTabEmptyLocalBinding layoutTabEmpty;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvGroupList;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddGroupTips;

    private FragmentShowMediaTabLocalBgmusicLandBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.view.View p2, android.view.View p3, androidx.fragment.app.FragmentContainerView p4, androidx.appcompat.widget.AppCompatImageView p5, com.yunke.home.databinding.LayoutTabEmptyLocalBinding p6, androidx.recyclerview.widget.RecyclerView p7, com.hjq.bar.TitleBar p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.divider = p2;
        this.dividerV = p3;
        this.fragmentContainer = p4;
        this.ivAddGroupArrow = p5;
        this.layoutTabEmpty = p6;
        this.rvGroupList = p7;
        this.titleBar = p8;
        this.tvAddGroupTips = p9;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.divider;
        android.view.View v3 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
        if (v3 != null) {
            v0_0 = com.yunke.home.R$id.dividerV;
            android.view.View v4 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
            if (v4 != null) {
                v0_0 = com.yunke.home.R$id.fragment_container;
                androidx.fragment.app.FragmentContainerView v5_1 = ((androidx.fragment.app.FragmentContainerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.ivAddGroupArrow;
                    androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.layout_tab_empty;
                        com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding v1_2 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                        if (v1_2 != null) {
                            com.yunke.home.databinding.LayoutTabEmptyLocalBinding v7 = com.yunke.home.databinding.LayoutTabEmptyLocalBinding.bind(v1_2);
                            v0_0 = com.yunke.home.R$id.rv_group_list;
                            androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v8_1 != null) {
                                v0_0 = com.yunke.home.R$id.title_bar;
                                com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v9_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tvAddGroupTips;
                                    android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                    if (v10_1 != null) {
                                        return new com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v3, v4, v5_1, v6_1, v7, v8_1, v9_1, v10_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_media_tab_local_bgmusic_land, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding.bind(v2_1);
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
