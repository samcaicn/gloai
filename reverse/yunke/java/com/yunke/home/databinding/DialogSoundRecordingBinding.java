package com.yunke.home.databinding;
public final class DialogSoundRecordingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivBottomBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDuration;
    public final com.yunke.home.view.VoiceButton vb;

    private DialogSoundRecordingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, com.yunke.home.view.VoiceButton p4)
    {
        this.rootView = p1;
        this.ivBottomBg = p2;
        this.tvDuration = p3;
        this.vb = p4;
        return;
    }

    public static com.yunke.home.databinding.DialogSoundRecordingBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.DialogSoundRecordingBinding v0_0 = com.yunke.home.R$id.iv_bottom_bg;
        String v1_2 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_duration;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.vb;
                com.yunke.home.view.VoiceButton v3_1 = ((com.yunke.home.view.VoiceButton) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.DialogSoundRecordingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.DialogSoundRecordingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogSoundRecordingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogSoundRecordingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogSoundRecordingBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_sound_recording, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogSoundRecordingBinding.bind(v2_1);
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
