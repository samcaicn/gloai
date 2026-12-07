package com.yunke.home.databinding;
public final class FragmentShowInteractionTabLocalBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clChooseAll;
    public final android.view.View divider;
    public final android.view.View dividerV;
    public final androidx.fragment.app.FragmentContainerView fragmentContainer;
    public final com.yunke.home.databinding.LayoutTabEmptyLocalBinding layoutTabEmpty;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvGroupList;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvBottomMsg;
    public final androidx.appcompat.widget.AppCompatTextView tvConfirm;

    private FragmentShowInteractionTabLocalBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.view.View p5, android.view.View p6, androidx.fragment.app.FragmentContainerView p7, com.yunke.home.databinding.LayoutTabEmptyLocalBinding p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.recyclerview.widget.RecyclerView p10, com.hjq.bar.TitleBar p11, android.widget.TextView p12, androidx.appcompat.widget.AppCompatTextView p13)
    {
        this.rootView = p1;
        this.cbAll = p2;
        this.clBottom = p3;
        this.clChooseAll = p4;
        this.divider = p5;
        this.dividerV = p6;
        this.fragmentContainer = p7;
        this.layoutTabEmpty = p8;
        this.root = p9;
        this.rvGroupList = p10;
        this.titleBar = p11;
        this.tvBottomMsg = p12;
        this.tvConfirm = p13;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.home.R$id.cb_all;
        android.widget.CheckBox v5_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_bottom;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_choose_all;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.divider;
                    android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                    if (v8 != null) {
                        v1_0 = com.yunke.home.R$id.dividerV;
                        android.view.View v9 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                        if (v9 != null) {
                            v1_0 = com.yunke.home.R$id.fragment_container;
                            androidx.fragment.app.FragmentContainerView v10_1 = ((androidx.fragment.app.FragmentContainerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.layout_tab_empty;
                                android.view.View v2_3 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                                if (v2_3 != null) {
                                    com.yunke.home.databinding.LayoutTabEmptyLocalBinding v11 = com.yunke.home.databinding.LayoutTabEmptyLocalBinding.bind(v2_3);
                                    androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) p17);
                                    v1_0 = com.yunke.home.R$id.rv_group_list;
                                    androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v13_1 != null) {
                                        v1_0 = com.yunke.home.R$id.title_bar;
                                        com.hjq.bar.TitleBar v14_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tv_bottom_msg;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_confirm;
                                                androidx.appcompat.widget.AppCompatTextView v16_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                if (v16_1 != null) {
                                                    return new com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding(v4_1, v5_1, v6_1, v7_1, v8, v9, v10_1, v11, v4_1, v13_1, v14_1, v15_1, v16_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_interaction_tab_local, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding.bind(v2_1);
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
