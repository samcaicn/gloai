package com.yunke.home.databinding;
public final class ActivityTtsTestBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnAddPrefix;
    public final android.widget.Button btnAddSuffix;
    public final android.widget.Button btnAnnouncement;
    public final android.widget.Button btnAnswer;
    public final android.widget.Button btnApplyEmotion;
    public final android.widget.Button btnCleanCache;
    public final android.widget.Button btnClearCache;
    public final android.widget.Button btnInterruptHalf;
    public final android.widget.Button btnInterruptImmediate;
    public final android.widget.Button btnInterruptSentence;
    public final android.widget.Button btnPause;
    public final android.widget.Button btnPlay;
    public final android.widget.Button btnRefreshCache;
    public final android.widget.Button btnStop;
    public final android.widget.Button btnWelcome;
    public final android.widget.CheckBox cbEnableEmotionScale;
    public final android.widget.CheckBox cbUsePrefix;
    public final android.widget.CheckBox cbUseSuffix;
    public final android.widget.EditText etInterruptText;
    public final android.widget.EditText etNewPhrase;
    public final android.widget.EditText etScript;
    public final android.widget.EditText etUserName;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.SeekBar sbEmotionScale;
    public final android.widget.Spinner spEmotion;
    public final android.widget.Spinner spVoiceCategory;
    public final androidx.appcompat.widget.Toolbar titleBar;
    public final android.widget.TextView tvCacheStats;
    public final android.widget.TextView tvEmotionScale;
    public final android.widget.TextView tvPrefixList;
    public final android.widget.TextView tvProgress;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvSuffixList;

    private ActivityTtsTestBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.Button p4, android.widget.Button p5, android.widget.Button p6, android.widget.Button p7, android.widget.Button p8, android.widget.Button p9, android.widget.Button p10, android.widget.Button p11, android.widget.Button p12, android.widget.Button p13, android.widget.Button p14, android.widget.Button p15, android.widget.Button p16, android.widget.CheckBox p17, android.widget.CheckBox p18, android.widget.CheckBox p19, android.widget.EditText p20, android.widget.EditText p21, android.widget.EditText p22, android.widget.EditText p23, android.widget.SeekBar p24, android.widget.Spinner p25, android.widget.Spinner p26, androidx.appcompat.widget.Toolbar p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31, android.widget.TextView p32, android.widget.TextView p33)
    {
        this.rootView = p1;
        this.btnAddPrefix = p2;
        this.btnAddSuffix = p3;
        this.btnAnnouncement = p4;
        this.btnAnswer = p5;
        this.btnApplyEmotion = p6;
        this.btnCleanCache = p7;
        this.btnClearCache = p8;
        this.btnInterruptHalf = p9;
        this.btnInterruptImmediate = p10;
        this.btnInterruptSentence = p11;
        this.btnPause = p12;
        this.btnPlay = p13;
        this.btnRefreshCache = p14;
        this.btnStop = p15;
        this.btnWelcome = p16;
        this.cbEnableEmotionScale = p17;
        this.cbUsePrefix = p18;
        this.cbUseSuffix = p19;
        this.etInterruptText = p20;
        this.etNewPhrase = p21;
        this.etScript = p22;
        this.etUserName = p23;
        this.sbEmotionScale = p24;
        this.spEmotion = p25;
        this.spVoiceCategory = p26;
        this.titleBar = p27;
        this.tvCacheStats = p28;
        this.tvEmotionScale = p29;
        this.tvPrefixList = p30;
        this.tvProgress = p31;
        this.tvStatus = p32;
        this.tvSuffixList = p33;
        return;
    }

    public static com.yunke.home.databinding.ActivityTtsTestBinding bind(android.view.View p37)
    {
        int v1_0 = com.yunke.home.R$id.btnAddPrefix;
        android.widget.Button v5_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.btnAddSuffix;
            android.widget.Button v6_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.btnAnnouncement;
                android.widget.Button v7_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btnAnswer;
                    android.widget.Button v8_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.btnApplyEmotion;
                        android.widget.Button v9_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.btnCleanCache;
                            android.widget.Button v10_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.btnClearCache;
                                android.widget.Button v11_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.btnInterruptHalf;
                                    android.widget.Button v12_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.btnInterruptImmediate;
                                        android.widget.Button v13_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.btnInterruptSentence;
                                            android.widget.Button v14_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.btnPause;
                                                android.widget.Button v15_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.btnPlay;
                                                    android.widget.Button v16_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.btnRefreshCache;
                                                        android.widget.Button v17_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.btnStop;
                                                            android.widget.Button v18_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.btnWelcome;
                                                                android.widget.Button v19_1 = ((android.widget.Button) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.cbEnableEmotionScale;
                                                                    android.widget.CheckBox v20_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.cbUsePrefix;
                                                                        android.widget.CheckBox v21_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.cbUseSuffix;
                                                                            android.widget.CheckBox v22_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.etInterruptText;
                                                                                android.widget.EditText v23_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.etNewPhrase;
                                                                                    android.widget.EditText v24_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.etScript;
                                                                                        android.widget.EditText v25_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.etUserName;
                                                                                            android.widget.EditText v26_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.sbEmotionScale;
                                                                                                android.widget.SeekBar v27_1 = ((android.widget.SeekBar) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.spEmotion;
                                                                                                    android.widget.Spinner v28_1 = ((android.widget.Spinner) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.spVoiceCategory;
                                                                                                        android.widget.Spinner v29_1 = ((android.widget.Spinner) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.titleBar;
                                                                                                            androidx.appcompat.widget.Toolbar v30_1 = ((androidx.appcompat.widget.Toolbar) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tvCacheStats;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tvEmotionScale;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.tvPrefixList;
                                                                                                                        android.widget.TextView v33_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                                        if (v33_1 != null) {
                                                                                                                            v1_0 = com.yunke.home.R$id.tvProgress;
                                                                                                                            android.widget.TextView v34_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                                            if (v34_1 != null) {
                                                                                                                                v1_0 = com.yunke.home.R$id.tvStatus;
                                                                                                                                android.widget.TextView v35_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                                                if (v35_1 != null) {
                                                                                                                                    v1_0 = com.yunke.home.R$id.tvSuffixList;
                                                                                                                                    android.widget.TextView v36_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p37, v1_0));
                                                                                                                                    if (v36_1 != null) {
                                                                                                                                        return new com.yunke.home.databinding.ActivityTtsTestBinding(((androidx.constraintlayout.widget.ConstraintLayout) p37), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1, v36_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p37.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ActivityTtsTestBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityTtsTestBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityTtsTestBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityTtsTestBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_tts_test, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityTtsTestBinding.bind(v2_1);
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
