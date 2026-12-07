package com.yunke.home.databinding;
public final class FragmentBindRoomBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.appcompat.widget.AppCompatEditText etLink;
    public final androidx.appcompat.widget.AppCompatImageView ivBindBg;
    public final androidx.appcompat.widget.AppCompatImageView ivBindStatus;
    public final androidx.appcompat.widget.AppCompatImageView ivCover;
    public final androidx.appcompat.widget.AppCompatImageView ivCoverMask;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutInput;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutResult;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.lihang.ShadowLayout slLiveSetting;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.view.View top;
    public final android.widget.TextView tvAdd;
    public final androidx.appcompat.widget.AppCompatTextView tvLiveTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvSync;
    public final androidx.appcompat.widget.AppCompatTextView tvTitle;

    private FragmentBindRoomBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.appcompat.widget.AppCompatEditText p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatImageView p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatImageView p7, androidx.constraintlayout.widget.ConstraintLayout p8, androidx.constraintlayout.widget.ConstraintLayout p9, androidx.constraintlayout.widget.ConstraintLayout p10, com.lihang.ShadowLayout p11, com.hjq.bar.TitleBar p12, android.view.View p13, android.widget.TextView p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.etLink = p3;
        this.ivBindBg = p4;
        this.ivBindStatus = p5;
        this.ivCover = p6;
        this.ivCoverMask = p7;
        this.layoutInput = p8;
        this.layoutResult = p9;
        this.root = p10;
        this.slLiveSetting = p11;
        this.titleBar = p12;
        this.top = p13;
        this.tvAdd = p14;
        this.tvLiveTitle = p15;
        this.tvSync = p16;
        this.tvTitle = p17;
        return;
    }

    public static com.yunke.home.databinding.FragmentBindRoomBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.et_link;
            androidx.appcompat.widget.AppCompatEditText v6_1 = ((androidx.appcompat.widget.AppCompatEditText) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_bind_bg;
                androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_bind_status;
                    androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_cover;
                        androidx.appcompat.widget.AppCompatImageView v9_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_cover_mask;
                            androidx.appcompat.widget.AppCompatImageView v10_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.layoutInput;
                                androidx.constraintlayout.widget.ConstraintLayout v11_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.layoutResult;
                                    androidx.constraintlayout.widget.ConstraintLayout v12_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.sl_live_setting;
                                        com.lihang.ShadowLayout v14_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.title_bar;
                                            com.hjq.bar.TitleBar v15_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.top;
                                                android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                                                if (v16 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_add;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                    if (v17_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_live_title;
                                                        androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvSync;
                                                            androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_title;
                                                                androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v20_1 != null) {
                                                                    return new com.yunke.home.databinding.FragmentBindRoomBinding(((androidx.constraintlayout.widget.ConstraintLayout) p21), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, ((androidx.constraintlayout.widget.ConstraintLayout) p21), v14_1, v15_1, v16, v17_1, v18_1, v19_1, v20_1);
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

    public static com.yunke.home.databinding.FragmentBindRoomBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentBindRoomBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentBindRoomBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentBindRoomBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_bind_room, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentBindRoomBinding.bind(v2_1);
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
