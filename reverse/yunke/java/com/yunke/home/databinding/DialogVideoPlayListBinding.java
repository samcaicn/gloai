package com.yunke.home.databinding;
public final class DialogVideoPlayListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final android.widget.FrameLayout fRv;
    public final android.widget.ImageView ivClosed;
    public final android.widget.ImageView ivSequentialPlay;
    public final android.widget.ImageView ivSequentialPlayChoose;
    public final android.widget.ImageView ivShufflePlay;
    public final android.widget.ImageView ivShufflePlayChoose;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final androidx.constraintlayout.widget.ConstraintLayout sequentialPlayBase;
    public final androidx.constraintlayout.widget.ConstraintLayout shufflePlayBase;
    public final com.lihang.ShadowLayout slCancel;
    public final com.lihang.ShadowLayout slOk;
    public final android.widget.TextView tvChooseVoice;
    public final android.widget.TextView tvPlayType;
    public final android.widget.TextView tvSequentialPlay;
    public final android.widget.TextView tvShufflePlay;
    public final android.widget.TextView tvTitle;

    private DialogVideoPlayListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.FrameLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, androidx.recyclerview.widget.RecyclerView p9, androidx.constraintlayout.widget.ConstraintLayout p10, androidx.constraintlayout.widget.ConstraintLayout p11, com.lihang.ShadowLayout p12, com.lihang.ShadowLayout p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.fRv = p3;
        this.ivClosed = p4;
        this.ivSequentialPlay = p5;
        this.ivSequentialPlayChoose = p6;
        this.ivShufflePlay = p7;
        this.ivShufflePlayChoose = p8;
        this.rv = p9;
        this.sequentialPlayBase = p10;
        this.shufflePlayBase = p11;
        this.slCancel = p12;
        this.slOk = p13;
        this.tvChooseVoice = p14;
        this.tvPlayType = p15;
        this.tvSequentialPlay = p16;
        this.tvShufflePlay = p17;
        this.tvTitle = p18;
        return;
    }

    public static com.yunke.home.databinding.DialogVideoPlayListBinding bind(android.view.View p22)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.f_rv;
            android.widget.FrameLayout v6_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.iv_closed;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.iv_sequential_play;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_sequential_play_choose;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.iv_shuffle_play;
                            android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.iv_shuffle_play_choose;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.rv;
                                    androidx.recyclerview.widget.RecyclerView v12_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.sequential_play_base;
                                        androidx.constraintlayout.widget.ConstraintLayout v13_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.shuffle_play_base;
                                            androidx.constraintlayout.widget.ConstraintLayout v14_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.sl_cancel;
                                                com.lihang.ShadowLayout v15_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.sl_ok;
                                                    com.lihang.ShadowLayout v16_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_choose_voice;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_play_type;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_sequential_play;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_shuffle_play;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_title;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p22, v1_0));
                                                                        if (v21_1 != null) {
                                                                            return new com.yunke.home.databinding.DialogVideoPlayListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p22), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p22.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogVideoPlayListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogVideoPlayListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogVideoPlayListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogVideoPlayListBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_video_play_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogVideoPlayListBinding.bind(v2_1);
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
