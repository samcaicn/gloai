package com.yunke.home.databinding;
public final class IncludeChooseVoiceFileBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clReplyVoice;
    public final android.widget.ImageView ivReplyUpImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvPostFileChoose;
    public final android.widget.TextView tvReplyMsg;
    public final android.widget.TextView tvReplyName;

    private IncludeChooseVoiceFileBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clReplyVoice = p2;
        this.ivReplyUpImg = p3;
        this.tvPostFileChoose = p4;
        this.tvReplyMsg = p5;
        this.tvReplyName = p6;
        return;
    }

    public static com.yunke.home.databinding.IncludeChooseVoiceFileBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.home.R$id.cl_reply_voice;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_reply_up_img;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tv_post_file_choose;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_reply_msg;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_reply_name;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.home.databinding.IncludeChooseVoiceFileBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.IncludeChooseVoiceFileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.IncludeChooseVoiceFileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.IncludeChooseVoiceFileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.IncludeChooseVoiceFileBinding v2_1 = p2.inflate(com.yunke.home.R$layout.include_choose_voice_file, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.IncludeChooseVoiceFileBinding.bind(v2_1);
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
