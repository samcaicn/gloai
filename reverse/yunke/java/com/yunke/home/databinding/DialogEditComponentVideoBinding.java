package com.yunke.home.databinding;
public final class DialogEditComponentVideoBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContent;
    public final com.yunke.home.databinding.IncludeGreenMattingParamsBinding layoutGreenMattingParams;
    public final android.widget.RadioGroup layoutPlayMode;
    public final com.yunke.home.databinding.IncludePlayerParamsBinding layoutPlayerParams;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutVolume;
    public final android.widget.RadioButton rbPlayRandom;
    public final android.widget.RadioButton rbPlaySequence;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvPlayList;
    public final android.widget.SeekBar seekBarVolume;
    public final android.widget.TextView tvAddVideo;
    public final android.widget.TextView tvDelete;
    public final android.widget.TextView tvFullScreen;
    public final android.widget.TextView tvGreenMatting;
    public final android.widget.TextView tvOrientation;
    public final android.widget.TextView tvPlayListTitle;
    public final android.widget.TextView tvRotationLeft;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvVolumeValue;

    private DialogEditComponentVideoBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.home.databinding.IncludeGreenMattingParamsBinding p4, android.widget.RadioGroup p5, com.yunke.home.databinding.IncludePlayerParamsBinding p6, androidx.appcompat.widget.LinearLayoutCompat p7, android.widget.RadioButton p8, android.widget.RadioButton p9, androidx.recyclerview.widget.RecyclerView p10, android.widget.SeekBar p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.layoutContent = p3;
        this.layoutGreenMattingParams = p4;
        this.layoutPlayMode = p5;
        this.layoutPlayerParams = p6;
        this.layoutVolume = p7;
        this.rbPlayRandom = p8;
        this.rbPlaySequence = p9;
        this.rvPlayList = p10;
        this.seekBarVolume = p11;
        this.tvAddVideo = p12;
        this.tvDelete = p13;
        this.tvFullScreen = p14;
        this.tvGreenMatting = p15;
        this.tvOrientation = p16;
        this.tvPlayListTitle = p17;
        this.tvRotationLeft = p18;
        this.tvTitle = p19;
        this.tvVolumeValue = p20;
        return;
    }

    public static com.yunke.home.databinding.DialogEditComponentVideoBinding bind(android.view.View p24)
    {
        int v1_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.layoutContent;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.layoutGreenMattingParams;
                android.view.View v2_3 = androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0);
                if (v2_3 != null) {
                    com.yunke.home.databinding.IncludeGreenMattingParamsBinding v7 = com.yunke.home.databinding.IncludeGreenMattingParamsBinding.bind(v2_3);
                    v1_0 = com.yunke.home.R$id.layout_play_mode;
                    android.widget.RadioGroup v8_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.layoutPlayerParams;
                        android.view.View v2_5 = androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0);
                        if (v2_5 != null) {
                            com.yunke.home.databinding.IncludePlayerParamsBinding v9 = com.yunke.home.databinding.IncludePlayerParamsBinding.bind(v2_5);
                            v1_0 = com.yunke.home.R$id.layoutVolume;
                            androidx.appcompat.widget.LinearLayoutCompat v10_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.rbPlayRandom;
                                android.widget.RadioButton v11_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.rbPlaySequence;
                                    android.widget.RadioButton v12_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.rvPlayList;
                                        androidx.recyclerview.widget.RecyclerView v13_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.seekBarVolume;
                                            android.widget.SeekBar v14_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvAddVideo;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvDelete;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvFullScreen;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvGreenMatting;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvOrientation;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvPlayListTitle;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvRotationLeft;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvTitle;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvVolumeValue;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p24, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    return new com.yunke.home.databinding.DialogEditComponentVideoBinding(((androidx.constraintlayout.widget.ConstraintLayout) p24), v5_1, v6_1, v7, v8_1, v9, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p24.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogEditComponentVideoBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditComponentVideoBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditComponentVideoBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditComponentVideoBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_component_video, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditComponentVideoBinding.bind(v2_1);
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
