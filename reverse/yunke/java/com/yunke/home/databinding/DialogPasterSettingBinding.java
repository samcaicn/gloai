package com.yunke.home.databinding;
public final class DialogPasterSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clTime;
    public final android.widget.EditText etTime;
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
    public final android.widget.TextView tvPlayWithMaterialTips;
    public final android.widget.TextView tvSequentialPlay;
    public final android.widget.TextView tvShufflePlay;
    public final android.widget.TextView tvTime01;
    public final android.widget.TextView tvTime02;
    public final android.widget.TextView tvTitle;

    private DialogPasterSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.FrameLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, androidx.recyclerview.widget.RecyclerView p11, androidx.constraintlayout.widget.ConstraintLayout p12, androidx.constraintlayout.widget.ConstraintLayout p13, com.lihang.ShadowLayout p14, com.lihang.ShadowLayout p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.clTime = p3;
        this.etTime = p4;
        this.fRv = p5;
        this.ivClosed = p6;
        this.ivSequentialPlay = p7;
        this.ivSequentialPlayChoose = p8;
        this.ivShufflePlay = p9;
        this.ivShufflePlayChoose = p10;
        this.rv = p11;
        this.sequentialPlayBase = p12;
        this.shufflePlayBase = p13;
        this.slCancel = p14;
        this.slOk = p15;
        this.tvChooseVoice = p16;
        this.tvPlayType = p17;
        this.tvPlayWithMaterialTips = p18;
        this.tvSequentialPlay = p19;
        this.tvShufflePlay = p20;
        this.tvTime01 = p21;
        this.tvTime02 = p22;
        this.tvTitle = p23;
        return;
    }

    public static com.yunke.home.databinding.DialogPasterSettingBinding bind(android.view.View p27)
    {
        int v1_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_time;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.et_time;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.f_rv;
                    android.widget.FrameLayout v8_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.iv_closed;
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
                                            v1_0 = com.yunke.home.R$id.rv;
                                            androidx.recyclerview.widget.RecyclerView v14_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.sequential_play_base;
                                                androidx.constraintlayout.widget.ConstraintLayout v15_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.shuffle_play_base;
                                                    androidx.constraintlayout.widget.ConstraintLayout v16_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.sl_cancel;
                                                        com.lihang.ShadowLayout v17_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.sl_ok;
                                                            com.lihang.ShadowLayout v18_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_choose_voice;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_play_type;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvPlayWithMaterialTips;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_sequential_play;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_shuffle_play;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tv_time_01;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tv_time_02;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_title;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p27, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                return new com.yunke.home.databinding.DialogPasterSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p27), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1);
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

    public static com.yunke.home.databinding.DialogPasterSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogPasterSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogPasterSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogPasterSettingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_paster_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogPasterSettingBinding.bind(v2_1);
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
