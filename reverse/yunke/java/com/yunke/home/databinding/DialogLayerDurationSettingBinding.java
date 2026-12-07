package com.yunke.home.databinding;
public final class DialogLayerDurationSettingBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomSheet;
    public final android.widget.Button btnCommit;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlayDurationType;
    public final android.widget.CheckedTextView ctvPlayByCustom;
    public final android.widget.CheckedTextView ctvPlayByLayer;
    public final android.widget.ImageView ivClosed;
    public final androidx.appcompat.widget.LinearLayoutCompat llPlayDuration;
    public final com.shawnlin.numberpicker.NumberPicker npStartHour;
    public final com.shawnlin.numberpicker.NumberPicker npStartMinute;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvPlayDuration;
    public final android.widget.TextView tvSelectedMaterial;
    public final android.widget.TextView tvSelectedMaterialTs;
    public final android.widget.TextView tvTitle;

    private DialogLayerDurationSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.Button p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.CheckedTextView p5, android.widget.CheckedTextView p6, android.widget.ImageView p7, androidx.appcompat.widget.LinearLayoutCompat p8, com.shawnlin.numberpicker.NumberPicker p9, com.shawnlin.numberpicker.NumberPicker p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14)
    {
        this.rootView = p1;
        this.bottomSheet = p2;
        this.btnCommit = p3;
        this.clPlayDurationType = p4;
        this.ctvPlayByCustom = p5;
        this.ctvPlayByLayer = p6;
        this.ivClosed = p7;
        this.llPlayDuration = p8;
        this.npStartHour = p9;
        this.npStartMinute = p10;
        this.tvPlayDuration = p11;
        this.tvSelectedMaterial = p12;
        this.tvSelectedMaterialTs = p13;
        this.tvTitle = p14;
        return;
    }

    public static com.yunke.home.databinding.DialogLayerDurationSettingBinding bind(android.view.View p15)
    {
        com.yunke.home.databinding.DialogLayerDurationSettingBinding v0_0 = com.yunke.home.R$id.btn_commit;
        android.widget.Button v3_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_play_duration_type;
            androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.ctv_play_by_custom;
                android.widget.CheckedTextView v5_1 = ((android.widget.CheckedTextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v5_1 != null) {
                    v0_0 = com.yunke.home.R$id.ctv_play_by_layer;
                    android.widget.CheckedTextView v6_1 = ((android.widget.CheckedTextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v6_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_closed;
                        android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v7_1 != null) {
                            v0_0 = com.yunke.home.R$id.ll_play_duration;
                            androidx.appcompat.widget.LinearLayoutCompat v8_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v8_1 != null) {
                                v0_0 = com.yunke.home.R$id.npStartHour;
                                com.shawnlin.numberpicker.NumberPicker v9_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v9_1 != null) {
                                    v0_0 = com.yunke.home.R$id.npStartMinute;
                                    com.shawnlin.numberpicker.NumberPicker v10_1 = ((com.shawnlin.numberpicker.NumberPicker) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v10_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_play_duration;
                                        android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v11_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_selected_material;
                                            android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v12_1 != null) {
                                                v0_0 = com.yunke.home.R$id.tv_selected_material_ts;
                                                android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v13_1 != null) {
                                                    v0_0 = com.yunke.home.R$id.tv_title;
                                                    android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                    if (v14_1 != null) {
                                                        return new com.yunke.home.databinding.DialogLayerDurationSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), ((androidx.constraintlayout.widget.ConstraintLayout) p15), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogLayerDurationSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogLayerDurationSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogLayerDurationSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogLayerDurationSettingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_layer_duration_setting, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogLayerDurationSettingBinding.bind(v2_1);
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
