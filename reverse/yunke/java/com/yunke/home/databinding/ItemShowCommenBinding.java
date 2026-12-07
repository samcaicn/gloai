package com.yunke.home.databinding;
public final class ItemShowCommenBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBase;
    public final android.widget.ImageView ivMore;
    public final android.widget.ImageView ivNameImg;
    public final android.view.View line;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvAudioLabel;
    public final android.widget.TextView tvAudioValue;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final android.widget.TextView tvKeywordLabel;
    public final android.widget.TextView tvKeywordValue;
    public final android.widget.TextView tvName;

    private ItemShowCommenBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.view.View p5, android.widget.TextView p6, android.widget.TextView p7, com.yunke.home.view.flow.TagFlowLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.ivMore = p3;
        this.ivNameImg = p4;
        this.line = p5;
        this.tvAudioLabel = p6;
        this.tvAudioValue = p7;
        this.tvCommentWords = p8;
        this.tvKeywordLabel = p9;
        this.tvKeywordValue = p10;
        this.tvName = p11;
        return;
    }

    public static com.yunke.home.databinding.ItemShowCommenBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.cl_base;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivMore;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_name_img;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.line;
                    android.view.View v7 = androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0);
                    if (v7 != null) {
                        v0_0 = com.yunke.home.R$id.tv_audio_label;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_audio_value;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_comment_words;
                                com.yunke.home.view.flow.TagFlowLayout v10_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_keyword_label;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_keyword_value;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_name;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                            if (v13_1 != null) {
                                                return new com.yunke.home.databinding.ItemShowCommenBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemShowCommenBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShowCommenBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShowCommenBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShowCommenBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_show_commen, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShowCommenBinding.bind(v2_1);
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
