package com.yunke.home.databinding;
public final class FragmentShowInteractionCommentListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final com.lihang.ShadowLayout clSearch;
    public final android.widget.ImageView ivSearch;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTokerRecord;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvSearchBtn;

    private FragmentShowInteractionCommentListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.lihang.ShadowLayout p3, android.widget.ImageView p4, androidx.recyclerview.widget.RecyclerView p5, com.hjq.bar.TitleBar p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clSearch = p3;
        this.ivSearch = p4;
        this.rvTokerRecord = p5;
        this.titleBar = p6;
        this.tvAdd = p7;
        this.tvSearchBtn = p8;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowInteractionCommentListBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_search;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_search;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.rv_toker_record;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.title_bar;
                        com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_add;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_search_btn;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.FragmentShowInteractionCommentListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShowInteractionCommentListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowInteractionCommentListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowInteractionCommentListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowInteractionCommentListBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_interaction_comment_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowInteractionCommentListBinding.bind(v2_1);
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
