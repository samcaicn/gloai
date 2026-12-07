package com.yunke.home.databinding;
public final class DialogEditScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivClose;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutContent;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutParagraphPause;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutSentencePause;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutSpeechRate;
    public final androidx.constraintlayout.widget.ConstraintLayout layoutVoice;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvScriptList;
    public final android.widget.SeekBar seekBarParagraphPause;
    public final android.widget.SeekBar seekBarSentencePause;
    public final android.widget.SeekBar seekBarSpeechRate;
    public final android.widget.TextView tvAutoPolishLabel;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvChooseVoice;
    public final android.widget.TextView tvDeleteAll;
    public final android.widget.TextView tvLabelParagraphPause;
    public final android.widget.TextView tvLabelSentencePause;
    public final android.widget.TextView tvLabelSpeechRate;
    public final android.widget.TextView tvLoopLabel;
    public final android.widget.TextView tvParagraphPauseValue;
    public final android.widget.TextView tvPlayOriginalLabel;
    public final android.widget.TextView tvScriptDetailLabel;
    public final android.widget.TextView tvScriptLabel;
    public final android.widget.TextView tvSentencePauseValue;
    public final android.widget.TextView tvSpeechRateValue;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvVoiceLabel;
    public final android.widget.TextView tvVoiceName;
    public final android.view.View vHeaderDivider;
    public final android.view.View vSheetHandle;

    private DialogEditScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.recyclerview.widget.RecyclerView p8, android.widget.SeekBar p9, android.widget.SeekBar p10, android.widget.SeekBar p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.view.View p29, android.view.View p30)
    {
        this.rootView = p1;
        this.ivClose = p2;
        this.layoutContent = p3;
        this.layoutParagraphPause = p4;
        this.layoutSentencePause = p5;
        this.layoutSpeechRate = p6;
        this.layoutVoice = p7;
        this.rvScriptList = p8;
        this.seekBarParagraphPause = p9;
        this.seekBarSentencePause = p10;
        this.seekBarSpeechRate = p11;
        this.tvAutoPolishLabel = p12;
        this.tvBtn = p13;
        this.tvChooseVoice = p14;
        this.tvDeleteAll = p15;
        this.tvLabelParagraphPause = p16;
        this.tvLabelSentencePause = p17;
        this.tvLabelSpeechRate = p18;
        this.tvLoopLabel = p19;
        this.tvParagraphPauseValue = p20;
        this.tvPlayOriginalLabel = p21;
        this.tvScriptDetailLabel = p22;
        this.tvScriptLabel = p23;
        this.tvSentencePauseValue = p24;
        this.tvSpeechRateValue = p25;
        this.tvTitle = p26;
        this.tvVoiceLabel = p27;
        this.tvVoiceName = p28;
        this.vHeaderDivider = p29;
        this.vSheetHandle = p30;
        return;
    }

    public static com.yunke.home.databinding.DialogEditScriptBinding bind(android.view.View p34)
    {
        int v1_0 = com.yunke.home.R$id.ivClose;
        android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.layoutContent;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.layoutParagraphPause;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.layoutSentencePause;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.layoutSpeechRate;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.layoutVoice;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.rvScriptList;
                                androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.seekBarParagraphPause;
                                    android.widget.SeekBar v12_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.seekBarSentencePause;
                                        android.widget.SeekBar v13_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.seekBarSpeechRate;
                                            android.widget.SeekBar v14_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tvAutoPolishLabel;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_btn;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tvChooseVoice;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tvDeleteAll;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tvLabelParagraphPause;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tvLabelSentencePause;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tvLabelSpeechRate;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tvLoopLabel;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tvParagraphPauseValue;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tvPlayOriginalLabel;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tvScriptDetailLabel;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tvScriptLabel;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tvSentencePauseValue;
                                                                                                android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tvSpeechRateValue;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tvTitle;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tvVoiceLabel;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tvVoiceName;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.vHeaderDivider;
                                                                                                                    android.view.View v32 = androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0);
                                                                                                                    if (v32 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.vSheetHandle;
                                                                                                                        android.view.View v33 = androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0);
                                                                                                                        if (v33 != null) {
                                                                                                                            return new com.yunke.home.databinding.DialogEditScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p34), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32, v33);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p34.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.DialogEditScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.DialogEditScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.DialogEditScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.DialogEditScriptBinding v2_1 = p2.inflate(com.yunke.home.R$layout.dialog_edit_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.DialogEditScriptBinding.bind(v2_1);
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
