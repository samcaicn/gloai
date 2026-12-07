package com.yunke.home.databinding;
public final class FragmentInteractionReplyRatioBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding actionOptionBoth;
    public final com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding actionOptionRatio;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding actionOptionScreenOnly;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding actionOptionVoiceOnly;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding optionBoth;
    public final com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding optionRatio;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding optionScreenOnly;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding optionVoiceOnly;
    public final androidx.constraintlayout.widget.ConstraintLayout root;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollContent;
    public final com.lihang.ShadowLayout slBtn;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.view.View top;
    public final androidx.appcompat.widget.AppCompatTextView tvActionTitle;
    public final androidx.appcompat.widget.AppCompatTextView tvDesc;
    public final androidx.appcompat.widget.AppCompatTextView tvReplyTitle;

    private FragmentInteractionReplyRatioBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p2, com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding p3, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p4, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p5, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p6, com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding p7, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p8, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p9, androidx.constraintlayout.widget.ConstraintLayout p10, android.widget.ScrollView p11, com.lihang.ShadowLayout p12, com.hjq.bar.TitleBar p13, android.view.View p14, androidx.appcompat.widget.AppCompatTextView p15, androidx.appcompat.widget.AppCompatTextView p16, androidx.appcompat.widget.AppCompatTextView p17)
    {
        this.rootView = p1;
        this.actionOptionBoth = p2;
        this.actionOptionRatio = p3;
        this.actionOptionScreenOnly = p4;
        this.actionOptionVoiceOnly = p5;
        this.optionBoth = p6;
        this.optionRatio = p7;
        this.optionScreenOnly = p8;
        this.optionVoiceOnly = p9;
        this.root = p10;
        this.scrollContent = p11;
        this.slBtn = p12;
        this.titleBar = p13;
        this.top = p14;
        this.tvActionTitle = p15;
        this.tvDesc = p16;
        this.tvReplyTitle = p17;
        return;
    }

    public static com.yunke.home.databinding.FragmentInteractionReplyRatioBinding bind(android.view.View p21)
    {
        int v1_0 = com.yunke.home.R$id.action_option_both;
        android.view.View v2_3 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
        if (v2_3 != null) {
            com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v5 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_3);
            v1_0 = com.yunke.home.R$id.action_option_ratio;
            android.view.View v2_13 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
            if (v2_13 != null) {
                com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding v6 = com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding.bind(v2_13);
                v1_0 = com.yunke.home.R$id.action_option_screen_only;
                android.view.View v2_0 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                if (v2_0 != null) {
                    com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v7 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_0);
                    v1_0 = com.yunke.home.R$id.action_option_voice_only;
                    android.view.View v2_1 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                    if (v2_1 != null) {
                        com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v8 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_1);
                        v1_0 = com.yunke.home.R$id.option_both;
                        android.view.View v2_2 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                        if (v2_2 != null) {
                            com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v9 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_2);
                            v1_0 = com.yunke.home.R$id.option_ratio;
                            android.view.View v2_4 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                            if (v2_4 != null) {
                                com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding v10 = com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding.bind(v2_4);
                                v1_0 = com.yunke.home.R$id.option_screen_only;
                                android.view.View v2_5 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                                if (v2_5 != null) {
                                    com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v11 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_5);
                                    v1_0 = com.yunke.home.R$id.option_voice_only;
                                    android.view.View v2_6 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                                    if (v2_6 != null) {
                                        com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v12 = com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_6);
                                        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) p21);
                                        v1_0 = com.yunke.home.R$id.scroll_content;
                                        android.widget.ScrollView v14_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                        if (v14_1 != null) {
                                            v1_0 = com.yunke.home.R$id.sl_btn;
                                            com.lihang.ShadowLayout v15_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                            if (v15_1 != null) {
                                                v1_0 = com.yunke.home.R$id.title_bar;
                                                com.hjq.bar.TitleBar v16_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                if (v16_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.top;
                                                    android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0);
                                                    if (v17 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_action_title;
                                                        androidx.appcompat.widget.AppCompatTextView v18_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                        if (v18_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_desc;
                                                            androidx.appcompat.widget.AppCompatTextView v19_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                            if (v19_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_reply_title;
                                                                androidx.appcompat.widget.AppCompatTextView v20_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p21, v1_0));
                                                                if (v20_1 != null) {
                                                                    return new com.yunke.home.databinding.FragmentInteractionReplyRatioBinding(v4_1, v5, v6, v7, v8, v9, v10, v11, v12, v4_1, v14_1, v15_1, v16_1, v17, v18_1, v19_1, v20_1);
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

    public static com.yunke.home.databinding.FragmentInteractionReplyRatioBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentInteractionReplyRatioBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentInteractionReplyRatioBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentInteractionReplyRatioBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_interaction_reply_ratio, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentInteractionReplyRatioBinding.bind(v2_1);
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
