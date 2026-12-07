package com.yunke.helper.ui.databinding;
public final class ActivityAddScriptLibraryVoiceBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.view.AudioWaveView audioWaveView;
    public final androidx.constraintlayout.widget.ConstraintLayout clDelete;
    public final androidx.constraintlayout.widget.ConstraintLayout clPlay;
    public final androidx.constraintlayout.widget.ConstraintLayout clRecording;
    public final androidx.constraintlayout.widget.ConstraintLayout clRest;
    public final androidx.constraintlayout.widget.ConstraintLayout clResult;
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivPlay;
    public final android.widget.ImageView ivRecording;
    public final android.widget.ImageView ivRest;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvPlay;
    public final android.widget.TextView tvRecording;
    public final android.widget.TextView tvTime;

    private ActivityAddScriptLibraryVoiceBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.view.AudioWaveView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.ImageView p11, com.hjq.bar.TitleBar p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16)
    {
        this.rootView = p1;
        this.audioWaveView = p2;
        this.clDelete = p3;
        this.clPlay = p4;
        this.clRecording = p5;
        this.clRest = p6;
        this.clResult = p7;
        this.ivDelete = p8;
        this.ivPlay = p9;
        this.ivRecording = p10;
        this.ivRest = p11;
        this.titleBar = p12;
        this.tvBtn = p13;
        this.tvPlay = p14;
        this.tvRecording = p15;
        this.tvTime = p16;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding bind(android.view.View p20)
    {
        int v1_0 = 2131361922;
        com.yunke.view.AudioWaveView v5_1 = ((com.yunke.view.AudioWaveView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131361922));
        if (v5_1 != null) {
            v1_0 = 2131362348;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362348));
            if (v6_1 != null) {
                v1_0 = 2131362544;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362544));
                if (v7_1 != null) {
                    v1_0 = 2131362571;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362571));
                    if (v8_1 != null) {
                        v1_0 = 2131362590;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362590));
                        if (v9_1 != null) {
                            v1_0 = 2131362591;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131362591));
                            if (v10_1 != null) {
                                v1_0 = 2131363534;
                                android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363534));
                                if (v11_1 != null) {
                                    v1_0 = 2131363692;
                                    android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363692));
                                    if (v12_1 != null) {
                                        v1_0 = 2131363714;
                                        android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363714));
                                        if (v13_1 != null) {
                                            v1_0 = 2131363726;
                                            android.widget.ImageView v14_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131363726));
                                            if (v14_1 != null) {
                                                v1_0 = 2131364887;
                                                com.hjq.bar.TitleBar v15_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131364887));
                                                if (v15_1 != null) {
                                                    v1_0 = 2131365102;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365102));
                                                    if (v16_1 != null) {
                                                        v1_0 = 2131365697;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365697));
                                                        if (v17_1 != null) {
                                                            v1_0 = 2131365752;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131365752));
                                                            if (v18_1 != null) {
                                                                v1_0 = 2131366034;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, 2131366034));
                                                                if (v19_1 != null) {
                                                                    return new com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding v2_1 = p2.inflate(2131558456, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAddScriptLibraryVoiceBinding.bind(v2_1);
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
