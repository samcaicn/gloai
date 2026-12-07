package com.yunke.home.databinding;
public final class DialogEditBackgroundMusicBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContent;
    public final android.widget.RadioGroup layoutPlayMode;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutVolume;
    public final android.widget.RadioButton rbPlayRandom;
    public final android.widget.RadioButton rbPlaySequence;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvPlayList;
    public final android.widget.SeekBar seekBarVolume;
    public final android.widget.TextView tvAddMusic;
    public final android.widget.TextView tvPlayListTitle;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvVolumeValue;

    private DialogEditBackgroundMusicBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.RadioGroup p4, androidx.appcompat.widget.LinearLayoutCompat p5, android.widget.RadioButton p6, android.widget.RadioButton p7, androidx.recyclerview.widget.RecyclerView p8, android.widget.SeekBar p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.layoutContent = p3;
        this.layoutPlayMode = p4;
        this.layoutVolume = p5;
        this.rbPlayRandom = p6;
        this.rbPlaySequence = p7;
        this.rvPlayList = p8;
        this.seekBarVolume = p9;
        this.tvAddMusic = p10;
        this.tvPlayListTitle = p11;
        this.tvTitle = p12;
        this.tvVolumeValue = p13;
        return;
    }

    public static com.yunke.home.databinding.DialogEditBackgroundMusicBinding bind(android.view.View p17)
    {
        int v1_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.layoutContent;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.layout_play_mode;
                android.widget.RadioGroup v7_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.layoutVolume;
                    androidx.appcompat.widget.LinearLayoutCompat v8_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.rbPlayRandom;
                        android.widget.RadioButton v9_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.rbPlaySequence;
                            android.widget.RadioButton v10_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.rvPlayList;
                                androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.seekBarVolume;
                                    android.widget.SeekBar v12_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.tvAddMusic;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.tvPlayListTitle;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvTitle;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tvVolumeValue;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p17, v1_0));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.home.databinding.DialogEditBackgroundMusicBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogEditBackgroundMusicBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditBackgroundMusicBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditBackgroundMusicBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditBackgroundMusicBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_background_music, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditBackgroundMusicBinding.bind(v2_1);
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
