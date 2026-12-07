package com.yunke.home.databinding;
public final class LayoutAddInteractionVoiceItemBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clUpFileInfo;
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivUpFileImg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvPlay;
    public final android.widget.TextView tvUpFileMsg;
    public final android.widget.TextView tvUpFileName;

    private LayoutAddInteractionVoiceItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clUpFileInfo = p2;
        this.ivDelete = p3;
        this.ivUpFileImg = p4;
        this.tvPlay = p5;
        this.tvUpFileMsg = p6;
        this.tvUpFileName = p7;
        return;
    }

    public static com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.cl_up_file_info;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_delete;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_up_file_img;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_play;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_up_file_msg;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_up_file_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_add_interaction_voice_item, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding.bind(v2_1);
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
