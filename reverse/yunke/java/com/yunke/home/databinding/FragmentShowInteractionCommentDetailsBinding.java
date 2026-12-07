package com.yunke.home.databinding;
public final class FragmentShowInteractionCommentDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clReply;
    public final com.lihang.ShadowLayout clReplyVoice;
    public final com.lihang.ShadowLayout clWords;
    public final androidx.constraintlayout.widget.ConstraintLayout llChooseLabel;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final androidx.recyclerview.widget.RecyclerView rvReplyText;
    public final androidx.recyclerview.widget.RecyclerView rvReplyVoice;
    public final com.hjq.bar.TitleBar titleBar;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final android.widget.TextView tvReplyLabel;
    public final android.widget.TextView tvReplyName;
    public final android.widget.TextView tvWordName;

    private FragmentShowInteractionCommentDetailsBinding(androidx.appcompat.widget.LinearLayoutCompat p1, com.lihang.ShadowLayout p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.recyclerview.widget.RecyclerView p6, androidx.recyclerview.widget.RecyclerView p7, com.hjq.bar.TitleBar p8, com.yunke.home.view.flow.TagFlowLayout p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.clReply = p2;
        this.clReplyVoice = p3;
        this.clWords = p4;
        this.llChooseLabel = p5;
        this.rvReplyText = p6;
        this.rvReplyVoice = p7;
        this.titleBar = p8;
        this.tvCommentWords = p9;
        this.tvReplyLabel = p10;
        this.tvReplyName = p11;
        this.tvWordName = p12;
        return;
    }

    public static com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.cl_reply;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_reply_voice;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.cl_words;
                com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.llChooseLabel;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.rv_reply_text;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.rv_reply_voice;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.title_bar;
                                com.hjq.bar.TitleBar v10_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_comment_words;
                                    com.yunke.home.view.flow.TagFlowLayout v11_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_reply_label;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_reply_name;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.home.R$id.tv_word_name;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding(((androidx.appcompat.widget.LinearLayoutCompat) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_show_interaction_comment_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShowInteractionCommentDetailsBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.appcompat.widget.LinearLayoutCompat getRoot()
    {
        return this.rootView;
    }
}
