package com.yunke.home.databinding;
public final class DialogLocalVideoSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final android.widget.FrameLayout fRv;
    public final android.widget.ImageView ivClosed;
    public final android.widget.ImageView ivKeywordPlay;
    public final android.widget.ImageView ivKeywordPlayChoose;
    public final android.widget.ImageView ivSequentialPlay;
    public final android.widget.ImageView ivSequentialPlayChoose;
    public final android.widget.ImageView ivShufflePlay;
    public final android.widget.ImageView ivShufflePlayChoose;
    public final androidx.constraintlayout.widget.ConstraintLayout keywordPlayBase;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView rvKeyword;
    public final androidx.constraintlayout.widget.ConstraintLayout sequentialPlayBase;
    public final androidx.constraintlayout.widget.ConstraintLayout shufflePlayBase;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvChooseVoice;
    public final android.widget.TextView tvKeywordPlay;
    public final android.widget.TextView tvPlayType;
    public final android.widget.TextView tvSequentialPlay;
    public final android.widget.TextView tvShufflePlay;
    public final android.widget.TextView tvTitle;

    private DialogLocalVideoSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.FrameLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, androidx.constraintlayout.widget.ConstraintLayout p11, androidx.recyclerview.widget.RecyclerView p12, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView p13, androidx.constraintlayout.widget.ConstraintLayout p14, androidx.constraintlayout.widget.ConstraintLayout p15, com.lihang.ShadowLayout p16, com.lihang.ShadowLayout p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.fRv = p3;
        this.ivClosed = p4;
        this.ivKeywordPlay = p5;
        this.ivKeywordPlayChoose = p6;
        this.ivSequentialPlay = p7;
        this.ivSequentialPlayChoose = p8;
        this.ivShufflePlay = p9;
        this.ivShufflePlayChoose = p10;
        this.keywordPlayBase = p11;
        this.rv = p12;
        this.rvKeyword = p13;
        this.sequentialPlayBase = p14;
        this.shufflePlayBase = p15;
        this.slCancel = p16;
        this.slOk = p17;
        this.tvChooseVoice = p18;
        this.tvKeywordPlay = p19;
        this.tvPlayType = p20;
        this.tvSequentialPlay = p21;
        this.tvShufflePlay = p22;
        this.tvTitle = p23;
        return;
    }

    public static com.yunke.home.databinding.DialogLocalVideoSettingBinding bind(android.view.View p27)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.f_rv;
            android.widget.FrameLayout v6_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_closed;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_keyword_play;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_keyword_play_choose;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_sequential_play;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_sequential_play_choose;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.iv_shuffle_play;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.iv_shuffle_play_choose;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.keyword_play_base;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.rv;
                                                androidx.recyclerview.widget.RecyclerView v15_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.rvKeyword;
                                                    com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView v16_1 = ((com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.sequential_play_base;
                                                        androidx.constraintlayout.widget.ConstraintLayout v17_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.shuffle_play_base;
                                                            androidx.constraintlayout.widget.ConstraintLayout v18_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.sl_cancel;
                                                                com.lihang.ShadowLayout v19_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.sl_ok;
                                                                    com.lihang.ShadowLayout v20_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_choose_voice;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_keyword_play;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_play_type;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tv_sequential_play;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tv_shuffle_play;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_title;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                return new com.yunke.home.databinding.DialogLocalVideoSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p27), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p27.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogLocalVideoSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogLocalVideoSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogLocalVideoSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogLocalVideoSettingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_local_video_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogLocalVideoSettingBinding.bind(v2_1);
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
