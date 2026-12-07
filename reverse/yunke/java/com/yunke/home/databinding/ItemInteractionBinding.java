package com.yunke.home.databinding;
public final class ItemInteractionBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivDown;
    public final androidx.appcompat.widget.AppCompatImageView ivRename;
    public final androidx.appcompat.widget.AppCompatImageView ivShowChange;
    public final androidx.appcompat.widget.AppCompatImageView ivUp;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final androidx.appcompat.widget.AppCompatTextView tvDetail;
    public final androidx.appcompat.widget.AppCompatTextView tvDuration;
    public final androidx.appcompat.widget.AppCompatTextView tvLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvName;
    public final androidx.appcompat.widget.AppCompatTextView tvReplyContent;
    public final android.view.View vLine;
    public final android.view.View vLine02;

    private ItemInteractionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatImageView p5, com.yunke.home.view.flow.TagFlowLayout p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8, androidx.appcompat.widget.AppCompatTextView p9, androidx.appcompat.widget.AppCompatTextView p10, androidx.appcompat.widget.AppCompatTextView p11, android.view.View p12, android.view.View p13)
    {
        this.rootView = p1;
        this.ivDown = p2;
        this.ivRename = p3;
        this.ivShowChange = p4;
        this.ivUp = p5;
        this.tvCommentWords = p6;
        this.tvDetail = p7;
        this.tvDuration = p8;
        this.tvLabel = p9;
        this.tvName = p10;
        this.tvReplyContent = p11;
        this.vLine = p12;
        this.vLine02 = p13;
        return;
    }

    public static com.yunke.home.databinding.ItemInteractionBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.home.R$id.iv_down;
        androidx.appcompat.widget.AppCompatImageView v5_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.ivRename;
            androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_show_change;
                androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_up;
                    androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.tv_comment_words;
                        com.yunke.home.view.flow.TagFlowLayout v9_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.tvDetail;
                            androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.tvDuration;
                                androidx.appcompat.widget.AppCompatTextView v11_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.tvLabel;
                                    androidx.appcompat.widget.AppCompatTextView v12_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tvName;
                                        androidx.appcompat.widget.AppCompatTextView v13_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvReplyContent;
                                            androidx.appcompat.widget.AppCompatTextView v14_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.v_line;
                                                android.view.View v15 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                                                if (v15 != null) {
                                                    v1_0 = com.yunke.home.R$id.v_line_02;
                                                    android.view.View v16 = androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0);
                                                    if (v16 != null) {
                                                        return new com.yunke.home.databinding.ItemInteractionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15, v16);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ItemInteractionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemInteractionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemInteractionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemInteractionBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_interaction, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemInteractionBinding.bind(v2_1);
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
