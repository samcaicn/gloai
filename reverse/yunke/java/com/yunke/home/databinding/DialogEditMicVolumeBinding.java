package com.yunke.home.databinding;
public final class DialogEditMicVolumeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContent;
    public final androidx.appcompat.widget.LinearLayoutCompat layoutVolume;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.SeekBar seekBarVolume;
    public final android.widget.TextView tvMicSwitch;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvVolumeValue;

    private DialogEditMicVolumeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.appcompat.widget.LinearLayoutCompat p4, android.widget.SeekBar p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.layoutContent = p3;
        this.layoutVolume = p4;
        this.seekBarVolume = p5;
        this.tvMicSwitch = p6;
        this.tvTitle = p7;
        this.tvVolumeValue = p8;
        return;
    }

    public static com.yunke.home.databinding.DialogEditMicVolumeBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.layoutContent;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.layoutVolume;
                androidx.appcompat.widget.LinearLayoutCompat v6_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.seekBarVolume;
                    android.widget.SeekBar v7_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tvMicSwitch;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvVolumeValue;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.DialogEditMicVolumeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogEditMicVolumeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditMicVolumeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditMicVolumeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditMicVolumeBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_mic_volume, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditMicVolumeBinding.bind(v2_1);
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
