package com.yunke.home.databinding;
public final class FragmentChooseLocalMediaTabBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clChooseAll;
    public final android.view.View divider;
    public final android.view.View dividerV;
    public final androidx.fragment.app.FragmentContainerView fragmentContainer;
    public final android.widget.CheckBox image;
    public final androidx.appcompat.widget.AppCompatImageView ivAddGroupArrow;
    public final com.yunke.home.databinding.LayoutTabEmptyLocalBinding layoutTabEmpty;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvGroupList;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAddGroupTips;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvBottomMsg;
    public final android.widget.ImageView tvConfirm;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvTitle;

    private FragmentChooseLocalMediaTabBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.view.View p4, android.view.View p5, androidx.fragment.app.FragmentContainerView p6, android.widget.CheckBox p7, androidx.appcompat.widget.AppCompatImageView p8, com.yunke.home.databinding.LayoutTabEmptyLocalBinding p9, androidx.recyclerview.widget.RecyclerView p10, com.hjq.bar.TitleBar p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.ImageView p15, android.widget.TextView p16, android.widget.TextView p17)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clChooseAll = p3;
        this.divider = p4;
        this.dividerV = p5;
        this.fragmentContainer = p6;
        this.image = p7;
        this.ivAddGroupArrow = p8;
        this.layoutTabEmpty = p9;
        this.rvGroupList = p10;
        this.titleBar = p11;
        this.tvAddGroupTips = p12;
        this.tvAll = p13;
        this.tvBottomMsg = p14;
        this.tvConfirm = p15;
        this.tvCount = p16;
        this.tvTitle = p17;
        return;
    }

    public static com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_choose_all;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.divider;
                android.view.View v7 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                if (v7 != null) {
                    v1_0 = com.yunke.home.R$id.dividerV;
                    android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                    if (v8 != null) {
                        v1_0 = com.yunke.home.R$id.fragment_container;
                        androidx.fragment.app.FragmentContainerView v9_1 = ((androidx.fragment.app.FragmentContainerView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.image;
                            android.widget.CheckBox v10_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.ivAddGroupArrow;
                                androidx.appcompat.widget.AppCompatImageView v11_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.layout_tab_empty;
                                    android.view.View v2_4 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                                    if (v2_4 != null) {
                                        com.yunke.home.databinding.LayoutTabEmptyLocalBinding v12 = com.yunke.home.databinding.LayoutTabEmptyLocalBinding.bind(v2_4);
                                        v1_0 = com.yunke.home.R$id.rv_group_list;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.title_bar;
                                            com.hjq.bar.TitleBar v14_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvAddGroupTips;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_all;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_bottom_msg;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_confirm;
                                                            android.widget.ImageView v18_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvCount;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvTitle;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                    if (v20_1 != null) {
                                                                        return new com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding(((androidx.constraintlayout.widget.ConstraintLayout) p21), v5_1, v6_1, v7, v8, v9_1, v10_1, v11_1, v12, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p21.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_choose_local_media_tab, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding.bind(v2_1);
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
