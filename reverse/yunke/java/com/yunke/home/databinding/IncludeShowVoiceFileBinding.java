package com.yunke.home.databinding;
public final class IncludeShowVoiceFileBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clUpVoice;
    public final android.widget.ImageView ivChooseFileDel;
    public final android.widget.ImageView ivUpFileImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChooseFilePlay;
    public final android.widget.TextView tvUpFileMsg;
    public final android.widget.TextView tvUpFileName;
    public final android.widget.TextView tvUpName;

    private IncludeShowVoiceFileBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clUpVoice = p2;
        this.ivChooseFileDel = p3;
        this.ivUpFileImg = p4;
        this.tvChooseFilePlay = p5;
        this.tvUpFileMsg = p6;
        this.tvUpFileName = p7;
        this.tvUpName = p8;
        return;
    }

    public static com.yunke.home.databinding.IncludeShowVoiceFileBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.cl_up_voice;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_choose_file_del;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_up_file_img;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_choose_file_play;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_up_file_msg;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_up_file_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_up_name;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.IncludeShowVoiceFileBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.IncludeShowVoiceFileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.IncludeShowVoiceFileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.IncludeShowVoiceFileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.IncludeShowVoiceFileBinding v2_1 = p2.inflate(com.yunke.home.R$layout.include_show_voice_file, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.IncludeShowVoiceFileBinding.bind(v2_1);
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
