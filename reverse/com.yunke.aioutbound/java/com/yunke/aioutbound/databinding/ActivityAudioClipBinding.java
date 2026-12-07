package com.yunke.aioutbound.databinding;
public final class ActivityAudioClipBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ibPlay;
    public final com.yunke.aioutbound.view.timbre.AudioClipRangeView rangeView;
    public final android.widget.RadioButton rbLeftChannel;
    public final android.widget.RadioButton rbRightChannel;
    public final android.widget.RadioGroup rgChannelSwitch;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvClipRange;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvCurrentTime;
    public final android.widget.TextView tvRangeDuration;
    public final android.widget.TextView tvRangeTime;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvTotalTime;
    public final com.yunke.aioutbound.view.VoiceButton vbRecord;

    private ActivityAudioClipBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, com.yunke.aioutbound.view.timbre.AudioClipRangeView p3, android.widget.RadioButton p4, android.widget.RadioButton p5, android.widget.RadioGroup p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, com.yunke.aioutbound.view.VoiceButton p14)
    {
        this.rootView = p1;
        this.ibPlay = p2;
        this.rangeView = p3;
        this.rbLeftChannel = p4;
        this.rbRightChannel = p5;
        this.rgChannelSwitch = p6;
        this.tvClipRange = p7;
        this.tvConfirm = p8;
        this.tvCurrentTime = p9;
        this.tvRangeDuration = p10;
        this.tvRangeTime = p11;
        this.tvTips = p12;
        this.tvTotalTime = p13;
        this.vbRecord = p14;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityAudioClipBinding bind(android.view.View p18)
    {
        int v1_0 = jo3.ibPlay;
        android.widget.ImageButton v5_1 = ((android.widget.ImageButton) ww4.a(v1_0, p18));
        if (v5_1 != null) {
            v1_0 = jo3.rangeView;
            com.yunke.aioutbound.view.timbre.AudioClipRangeView v6_1 = ((com.yunke.aioutbound.view.timbre.AudioClipRangeView) ww4.a(v1_0, p18));
            if (v6_1 != null) {
                v1_0 = jo3.rbLeftChannel;
                android.widget.RadioButton v7_1 = ((android.widget.RadioButton) ww4.a(v1_0, p18));
                if (v7_1 != null) {
                    v1_0 = jo3.rbRightChannel;
                    android.widget.RadioButton v8_1 = ((android.widget.RadioButton) ww4.a(v1_0, p18));
                    if (v8_1 != null) {
                        v1_0 = jo3.rgChannelSwitch;
                        android.widget.RadioGroup v9_1 = ((android.widget.RadioGroup) ww4.a(v1_0, p18));
                        if (v9_1 != null) {
                            v1_0 = jo3.tvClipRange;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                            if (v10_1 != null) {
                                v1_0 = jo3.tvConfirm;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                if (v11_1 != null) {
                                    v1_0 = jo3.tvCurrentTime;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.tvRangeDuration;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.tvRangeTime;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tvTips;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvTotalTime;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p18));
                                                    if (v16_1 != null) {
                                                        v1_0 = jo3.vbRecord;
                                                        com.yunke.aioutbound.view.VoiceButton v17_1 = ((com.yunke.aioutbound.view.VoiceButton) ww4.a(v1_0, p18));
                                                        if (v17_1 != null) {
                                                            return new com.yunke.aioutbound.databinding.ActivityAudioClipBinding(((androidx.constraintlayout.widget.ConstraintLayout) p18), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1);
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
        mv4.b("Missing required view with ID: ".concat(p18.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityAudioClipBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityAudioClipBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityAudioClipBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityAudioClipBinding v2_1 = p2.inflate(ap3.activity_audio_clip, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityAudioClipBinding.bind(v2_1);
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
