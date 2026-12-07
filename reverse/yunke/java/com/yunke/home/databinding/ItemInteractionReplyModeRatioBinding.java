package com.yunke.home.databinding;
public final class ItemInteractionReplyModeRatioBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clOption;
    public final android.widget.ImageView ivCheck;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutRatioSlider;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatSeekBar seekBarRatio;
    public final android.widget.TextView tvDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvScreenLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvScreenPercent;
    public final android.widget.TextView tvTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvVoiceLabel;
    public final androidx.appcompat.widget.AppCompatTextView tvVoicePercent;

    private ItemInteractionReplyModeRatioBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.appcompat.widget.AppCompatSeekBar p5, android.widget.TextView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8, android.widget.TextView p9, androidx.appcompat.widget.AppCompatTextView p10, androidx.appcompat.widget.AppCompatTextView p11)
    {
        this.rootView = p1;
        this.clOption = p2;
        this.ivCheck = p3;
        this.layoutRatioSlider = p4;
        this.seekBarRatio = p5;
        this.tvDesc = p6;
        this.tvScreenLabel = p7;
        this.tvScreenPercent = p8;
        this.tvTitle = p9;
        this.tvVoiceLabel = p10;
        this.tvVoicePercent = p11;
        return;
    }

    public static com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding bind(android.view.View p12)
    {
        com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding v0_0 = com.yunke.home.R$id.iv_check;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.layout_ratio_slider;
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.seek_bar_ratio;
                androidx.appcompat.widget.AppCompatSeekBar v5_1 = ((androidx.appcompat.widget.AppCompatSeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_desc;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_screen_label;
                        androidx.appcompat.widget.AppCompatTextView v7_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v7_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_screen_percent;
                            androidx.appcompat.widget.AppCompatTextView v8_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v8_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_title;
                                android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v9_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_voice_label;
                                    androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v10_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_voice_percent;
                                        androidx.appcompat.widget.AppCompatTextView v11_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                        if (v11_1 != null) {
                                            return new com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), ((androidx.constraintlayout.widget.ConstraintLayout) p12), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_interaction_reply_mode_ratio, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding.bind(v2_1);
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
