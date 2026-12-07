package com.yunke.home.databinding;
public final class DialogDurationSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomSheet;
    public final android.widget.Button btnCommit;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlayDurationType;
    public final android.widget.CheckedTextView ctvPlayByAudio;
    public final android.widget.CheckedTextView ctvPlayByFrontVideo;
    public final android.widget.CheckedTextView ctvPlayByMaterial;
    public final android.widget.CheckedTextView ctvPlayByUser;
    public final android.widget.ImageView ivClosed;
    public final androidx.appcompat.widget.LinearLayoutCompat llPlayDuration;
    public final com.shawnlin.numberpicker.NumberPicker npStartHour;
    public final com.shawnlin.numberpicker.NumberPicker npStartMinute;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvPlayDuration;
    public final android.widget.TextView tvPlayDurationLabel;
    public final android.widget.TextView tvTitle;

    private DialogDurationSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.Button p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.CheckedTextView p5, android.widget.CheckedTextView p6, android.widget.CheckedTextView p7, android.widget.CheckedTextView p8, android.widget.ImageView p9, androidx.appcompat.widget.LinearLayoutCompat p10, com.shawnlin.numberpicker.NumberPicker p11, com.shawnlin.numberpicker.NumberPicker p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.btnCommit = p3;
        this.clPlayDurationType = p4;
        this.ctvPlayByAudio = p5;
        this.ctvPlayByFrontVideo = p6;
        this.ctvPlayByMaterial = p7;
        this.ctvPlayByUser = p8;
        this.ivClosed = p9;
        this.llPlayDuration = p10;
        this.npStartHour = p11;
        this.npStartMinute = p12;
        this.tvPlayDuration = p13;
        this.tvPlayDurationLabel = p14;
        this.tvTitle = p15;
        return;
    }

    public static com.yunke.home.databinding.DialogDurationSettingBinding bind(android.view.View p16)
    {
        NullPointerException v2_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v3_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
        if (v3_1 != null) {
            v2_0 = com.yunke.home.R$id.cl_play_duration_type;
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
            if (v4_1 != null) {
                v2_0 = com.yunke.home.R$id.ctv_play_by_audio;
                android.widget.CheckedTextView v5_1 = ((android.widget.CheckedTextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                if (v5_1 != null) {
                    v2_0 = com.yunke.home.R$id.ctv_play_by_front_video;
                    android.widget.CheckedTextView v6_1 = ((android.widget.CheckedTextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                    if (v6_1 != null) {
                        v2_0 = com.yunke.home.R$id.ctv_play_by_material;
                        android.widget.CheckedTextView v7_1 = ((android.widget.CheckedTextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                        if (v7_1 != null) {
                            v2_0 = com.yunke.home.R$id.ctv_play_by_user;
                            android.widget.CheckedTextView v8_1 = ((android.widget.CheckedTextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                            if (v8_1 != null) {
                                v2_0 = com.yunke.home.R$id.iv_closed;
                                android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                if (v9_1 != null) {
                                    v2_0 = com.yunke.home.R$id.ll_play_duration;
                                    androidx.appcompat.widget.LinearLayoutCompat v10_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                    if (v10_1 != null) {
                                        v2_0 = com.yunke.home.R$id.npStartHour;
                                        com.shawnlin.numberpicker.NumberPicker v11_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                        if (v11_1 != null) {
                                            v2_0 = com.yunke.home.R$id.npStartMinute;
                                            com.shawnlin.numberpicker.NumberPicker v12_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                            if (v12_1 != null) {
                                                v2_0 = com.yunke.home.R$id.tv_play_duration;
                                                android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                                if (v13_1 != null) {
                                                    v2_0 = com.yunke.home.R$id.tv_play_duration_label;
                                                    android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                                    if (v14_1 != null) {
                                                        v2_0 = com.yunke.home.R$id.tv_title;
                                                        android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p16, v2_0));
                                                        if (v15_1 != null) {
                                                            return new com.yunke.home.databinding.DialogDurationSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p16), ((androidx.constraintlayout.widget.ConstraintLayout) p16), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p16.getResources().getResourceName(v2_0)));
    }

    public static com.yunke.home.databinding.DialogDurationSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogDurationSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogDurationSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogDurationSettingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_duration_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogDurationSettingBinding.bind(v2_1);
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
