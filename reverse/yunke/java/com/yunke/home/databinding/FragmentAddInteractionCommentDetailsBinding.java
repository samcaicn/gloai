package com.yunke.home.databinding;
public final class FragmentAddInteractionCommentDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final com.lihang.ShadowLayout clChooseGroup;
    public final com.lihang.ShadowLayout clEdit;
    public final com.lihang.ShadowLayout clReply;
    public final com.lihang.ShadowLayout clReplyVoice;
    public final com.lihang.ShadowLayout clType;
    public final com.lihang.ShadowLayout clWords;
    public final android.widget.TextView etGroupName;
    public final android.widget.EditText etVoiceName;
    public final android.widget.HorizontalScrollView hsvTypeList;
    public final android.widget.LinearLayout llAddText;
    public final android.widget.LinearLayout llAddVoiceFile;
    public final androidx.constraintlayout.widget.ConstraintLayout llChooseLabel;
    public final android.widget.RadioGroup rgTypeGroup;
    private final androidx.appcompat.widget.LinearLayoutCompat rootView;
    public final androidx.recyclerview.widget.RecyclerView rvReplyText;
    public final androidx.recyclerview.widget.RecyclerView rvReplyVoice;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvAddText;
    public final android.widget.TextView tvAddVoiceFile;
    public final android.widget.TextView tvChoosePlatform;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final android.widget.TextView tvGroupName;
    public final android.widget.TextView tvInitName;
    public final android.widget.TextView tvPlatformName;
    public final android.widget.TextView tvReplyLabel;
    public final android.widget.TextView tvReplyName;
    public final android.widget.RadioButton tvTypeComment;
    public final android.widget.RadioButton tvTypeDuration;
    public final android.widget.RadioButton tvTypeEnter;
    public final android.widget.RadioButton tvTypeFollow;
    public final android.widget.RadioButton tvTypeLike;
    public final android.widget.TextView tvTypeName;
    public final android.widget.RadioButton tvTypeStop;
    public final android.widget.TextView tvWordName;

    private FragmentAddInteractionCommentDetailsBinding(androidx.appcompat.widget.LinearLayoutCompat p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.lihang.ShadowLayout p3, com.lihang.ShadowLayout p4, com.lihang.ShadowLayout p5, com.lihang.ShadowLayout p6, com.lihang.ShadowLayout p7, com.lihang.ShadowLayout p8, android.widget.TextView p9, android.widget.EditText p10, android.widget.HorizontalScrollView p11, android.widget.LinearLayout p12, android.widget.LinearLayout p13, androidx.constraintlayout.widget.ConstraintLayout p14, android.widget.RadioGroup p15, androidx.recyclerview.widget.RecyclerView p16, androidx.recyclerview.widget.RecyclerView p17, com.hjq.bar.TitleBar p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, com.yunke.home.view.flow.TagFlowLayout p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.RadioButton p29, android.widget.RadioButton p30, android.widget.RadioButton p31, android.widget.RadioButton p32, android.widget.RadioButton p33, android.widget.TextView p34, android.widget.RadioButton p35, android.widget.TextView p36)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clChooseGroup = p3;
        this.clEdit = p4;
        this.clReply = p5;
        this.clReplyVoice = p6;
        this.clType = p7;
        this.clWords = p8;
        this.etGroupName = p9;
        this.etVoiceName = p10;
        this.hsvTypeList = p11;
        this.llAddText = p12;
        this.llAddVoiceFile = p13;
        this.llChooseLabel = p14;
        this.rgTypeGroup = p15;
        this.rvReplyText = p16;
        this.rvReplyVoice = p17;
        this.titleBar = p18;
        this.tvAdd = p19;
        this.tvAddText = p20;
        this.tvAddVoiceFile = p21;
        this.tvChoosePlatform = p22;
        this.tvCommentWords = p23;
        this.tvGroupName = p24;
        this.tvInitName = p25;
        this.tvPlatformName = p26;
        this.tvReplyLabel = p27;
        this.tvReplyName = p28;
        this.tvTypeComment = p29;
        this.tvTypeDuration = p30;
        this.tvTypeEnter = p31;
        this.tvTypeFollow = p32;
        this.tvTypeLike = p33;
        this.tvTypeName = p34;
        this.tvTypeStop = p35;
        this.tvWordName = p36;
        return;
    }

    public static com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding bind(android.view.View p40)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_choose_group;
            com.lihang.ShadowLayout v6_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.cl_edit;
                com.lihang.ShadowLayout v7_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.cl_reply;
                    com.lihang.ShadowLayout v8_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.cl_reply_voice;
                        com.lihang.ShadowLayout v9_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.cl_type;
                            com.lihang.ShadowLayout v10_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.cl_words;
                                com.lihang.ShadowLayout v11_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.etGroupName;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.etVoiceName;
                                        android.widget.EditText v13_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.hsv_type_list;
                                            android.widget.HorizontalScrollView v14_1 = ((android.widget.HorizontalScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.ll_add_text;
                                                android.widget.LinearLayout v15_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.ll_add_voice_file;
                                                    android.widget.LinearLayout v16_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.llChooseLabel;
                                                        androidx.constraintlayout.widget.ConstraintLayout v17_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.rg_type_group;
                                                            android.widget.RadioGroup v18_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.rv_reply_text;
                                                                androidx.recyclerview.widget.RecyclerView v19_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.rv_reply_voice;
                                                                    androidx.recyclerview.widget.RecyclerView v20_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.title_bar;
                                                                        com.hjq.bar.TitleBar v21_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_add;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_add_text;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tv_add_voice_file;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tvChoosePlatform;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_comment_words;
                                                                                            com.yunke.home.view.flow.TagFlowLayout v26_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tv_group_name;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tv_init_name;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tv_platform_name;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tv_reply_label;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tv_reply_name;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tv_type_comment;
                                                                                                                    android.widget.RadioButton v32_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tv_type_duration;
                                                                                                                        android.widget.RadioButton v33_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.home.R$id.tv_type_enter;
                                                                                                                            android.widget.RadioButton v34_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.home.R$id.tv_type_follow;
                                                                                                                                android.widget.RadioButton v35_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.home.R$id.tv_type_like;
                                                                                                                                    android.widget.RadioButton v36_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = com.yunke.home.R$id.tv_type_name;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = com.yunke.home.R$id.tv_type_stop;
                                                                                                                                            android.widget.RadioButton v38_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = com.yunke.home.R$id.tv_word_name;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p40, v1_0));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    return new com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding(((androidx.appcompat.widget.LinearLayoutCompat) p40), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p40.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_add_interaction_comment_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentAddInteractionCommentDetailsBinding.bind(v2_1);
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
