package com.yunke.live.databinding;
public final class FloatWindowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnAudioFaster;
    public final android.widget.TextView btnAudioSlower;
    public final android.widget.Button btnPostDanmu;
    public final androidx.constraintlayout.widget.ConstraintLayout clLive;
    public final androidx.constraintlayout.widget.ConstraintLayout clLiving;
    public final android.widget.EditText etInputDanmu;
    public final androidx.appcompat.widget.LinearLayoutCompat ivExpand;
    public final androidx.appcompat.widget.AppCompatImageView ivPlayState;
    public final android.widget.LinearLayout layoutContent;
    public final android.widget.LinearLayout layoutContentLive;
    public final androidx.constraintlayout.widget.ConstraintLayout llContrast;
    public final androidx.appcompat.widget.LinearLayoutCompat llMicVolume;
    public final androidx.appcompat.widget.LinearLayoutCompat llPostDanmu;
    public final androidx.appcompat.widget.LinearLayoutCompat llSpeakerDelay;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollView;
    public final android.widget.SeekBar seekBarContrast;
    public final android.widget.SeekBar seekBarVolume;
    public final android.widget.TextView tvClose;
    public final android.widget.TextView tvCloseLive;
    public final android.widget.CheckBox tvContrast;
    public final android.widget.TextView tvContrastProgress;
    public final android.widget.TextView tvContrastRestore;
    public final android.widget.CheckBox tvDanmu;
    public final android.widget.TextView tvFineHint;
    public final android.widget.TextView tvFineStatus;
    public final android.widget.CheckBox tvMic;
    public final android.widget.CheckBox tvMic2;
    public final android.widget.TextView tvMsg;
    public final android.widget.TextView tvOpenLive;
    public final android.widget.CheckBox tvPauseDigitalPerson;
    public final android.widget.TextView tvReCreatePlayer;
    public final android.widget.TextView tvSaveBaselineK;
    public final android.widget.TextView tvScriptTtsControl;
    public final android.widget.CheckBox tvSpeakerDelay;
    public final android.widget.TextView tvSpeed;
    public final android.widget.TextView tvStopLive;
    public final android.widget.CheckBox tvTestDanmu;
    public final android.widget.CheckBox tvVoicePause;
    public final android.widget.TextView tvVolume;

    private FloatWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.Button p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.EditText p7, androidx.appcompat.widget.LinearLayoutCompat p8, androidx.appcompat.widget.AppCompatImageView p9, android.widget.LinearLayout p10, android.widget.LinearLayout p11, androidx.constraintlayout.widget.ConstraintLayout p12, androidx.appcompat.widget.LinearLayoutCompat p13, androidx.appcompat.widget.LinearLayoutCompat p14, androidx.appcompat.widget.LinearLayoutCompat p15, android.widget.ScrollView p16, android.widget.SeekBar p17, android.widget.SeekBar p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.CheckBox p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.CheckBox p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.CheckBox p27, android.widget.CheckBox p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.CheckBox p31, android.widget.TextView p32, android.widget.TextView p33, android.widget.TextView p34, android.widget.CheckBox p35, android.widget.TextView p36, android.widget.TextView p37, android.widget.CheckBox p38, android.widget.CheckBox p39, android.widget.TextView p40)
    {
        this.rootView = p1;
        this.btnAudioFaster = p2;
        this.btnAudioSlower = p3;
        this.btnPostDanmu = p4;
        this.clLive = p5;
        this.clLiving = p6;
        this.etInputDanmu = p7;
        this.ivExpand = p8;
        this.ivPlayState = p9;
        this.layoutContent = p10;
        this.layoutContentLive = p11;
        this.llContrast = p12;
        this.llMicVolume = p13;
        this.llPostDanmu = p14;
        this.llSpeakerDelay = p15;
        this.scrollView = p16;
        this.seekBarContrast = p17;
        this.seekBarVolume = p18;
        this.tvClose = p19;
        this.tvCloseLive = p20;
        this.tvContrast = p21;
        this.tvContrastProgress = p22;
        this.tvContrastRestore = p23;
        this.tvDanmu = p24;
        this.tvFineHint = p25;
        this.tvFineStatus = p26;
        this.tvMic = p27;
        this.tvMic2 = p28;
        this.tvMsg = p29;
        this.tvOpenLive = p30;
        this.tvPauseDigitalPerson = p31;
        this.tvReCreatePlayer = p32;
        this.tvSaveBaselineK = p33;
        this.tvScriptTtsControl = p34;
        this.tvSpeakerDelay = p35;
        this.tvSpeed = p36;
        this.tvStopLive = p37;
        this.tvTestDanmu = p38;
        this.tvVoicePause = p39;
        this.tvVolume = p40;
        return;
    }

    public static com.yunke.live.databinding.FloatWindowBinding bind(android.view.View p44)
    {
        int v1_0 = com.yunke.live.R$id.btnAudioFaster;
        android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.live.R$id.btnAudioSlower;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.live.R$id.btnPostDanmu;
                android.widget.Button v7_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.live.R$id.cl_live;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.live.R$id.cl_living;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.live.R$id.etInputDanmu;
                            android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.live.R$id.ivExpand;
                                androidx.appcompat.widget.LinearLayoutCompat v11_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.live.R$id.iv_play_state;
                                    androidx.appcompat.widget.AppCompatImageView v12_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.live.R$id.layoutContent;
                                        android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.live.R$id.layoutContentLive;
                                            android.widget.LinearLayout v14_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.live.R$id.llContrast;
                                                androidx.constraintlayout.widget.ConstraintLayout v15_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.live.R$id.llMicVolume;
                                                    androidx.appcompat.widget.LinearLayoutCompat v16_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.live.R$id.llPostDanmu;
                                                        androidx.appcompat.widget.LinearLayoutCompat v17_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.live.R$id.llSpeakerDelay;
                                                            androidx.appcompat.widget.LinearLayoutCompat v18_1 = ((androidx.appcompat.widget.LinearLayoutCompat) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.live.R$id.scrollView;
                                                                android.widget.ScrollView v19_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.live.R$id.seekBarContrast;
                                                                    android.widget.SeekBar v20_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.live.R$id.seekBarVolume;
                                                                        android.widget.SeekBar v21_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.live.R$id.tvClose;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.live.R$id.tvCloseLive;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.live.R$id.tvContrast;
                                                                                    android.widget.CheckBox v24_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.live.R$id.tvContrastProgress;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.live.R$id.tvContrastRestore;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.live.R$id.tvDanmu;
                                                                                                android.widget.CheckBox v27_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.live.R$id.tvFineHint;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.live.R$id.tvFineStatus;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.live.R$id.tvMic;
                                                                                                            android.widget.CheckBox v30_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.live.R$id.tvMic2;
                                                                                                                android.widget.CheckBox v31_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.live.R$id.tv_msg;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.live.R$id.tvOpenLive;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.live.R$id.tvPauseDigitalPerson;
                                                                                                                            android.widget.CheckBox v34_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.live.R$id.tvReCreatePlayer;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.live.R$id.tvSaveBaselineK;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        v1_0 = com.yunke.live.R$id.tvScriptTtsControl;
                                                                                                                                        android.widget.TextView v37_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                        if (v37_1 != null) {
                                                                                                                                            v1_0 = com.yunke.live.R$id.tvSpeakerDelay;
                                                                                                                                            android.widget.CheckBox v38_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                            if (v38_1 != null) {
                                                                                                                                                v1_0 = com.yunke.live.R$id.tv_speed;
                                                                                                                                                android.widget.TextView v39_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                if (v39_1 != null) {
                                                                                                                                                    v1_0 = com.yunke.live.R$id.tvStopLive;
                                                                                                                                                    android.widget.TextView v40_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                    if (v40_1 != null) {
                                                                                                                                                        v1_0 = com.yunke.live.R$id.tvTestDanmu;
                                                                                                                                                        android.widget.CheckBox v41_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                        if (v41_1 != null) {
                                                                                                                                                            v1_0 = com.yunke.live.R$id.tvVoicePause;
                                                                                                                                                            android.widget.CheckBox v42_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                            if (v42_1 != null) {
                                                                                                                                                                v1_0 = com.yunke.live.R$id.tvVolume;
                                                                                                                                                                android.widget.TextView v43_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p44, v1_0));
                                                                                                                                                                if (v43_1 != null) {
                                                                                                                                                                    return new com.yunke.live.databinding.FloatWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p44), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1, v37_1, v38_1, v39_1, v40_1, v41_1, v42_1, v43_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p44.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.live.databinding.FloatWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.live.databinding.FloatWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.live.databinding.FloatWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.live.databinding.FloatWindowBinding v2_1 = p2.inflate(com.yunke.live.R$layout.float_window, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.live.databinding.FloatWindowBinding.bind(v2_1);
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
