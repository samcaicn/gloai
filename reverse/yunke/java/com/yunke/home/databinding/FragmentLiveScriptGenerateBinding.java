package com.yunke.home.databinding;
public final class FragmentLiveScriptGenerateBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clParamsArea;
    public final androidx.constraintlayout.widget.ConstraintLayout clResultArea;
    public final android.widget.EditText etAudience;
    public final android.widget.EditText etNum;
    public final android.widget.EditText etPrompt;
    public final android.widget.EditText etScriptTitle;
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollContent;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slBtnRetry;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAnchorFeature;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvLabelAnchor;
    public final android.widget.TextView tvLabelAudience;
    public final android.widget.TextView tvLabelNum;
    public final android.widget.TextView tvLabelRewrite;
    public final android.widget.TextView tvLabelStyle;
    public final android.widget.TextView tvParamsTitle;
    public final android.widget.TextView tvPromptLabel;
    public final android.widget.TextView tvResultLabel;
    public final android.widget.TextView tvRewriteProportion;
    public final android.widget.EditText tvScriptResult;
    public final android.widget.TextView tvScriptTitleLabel;
    public final android.widget.TextView tvStep1;
    public final android.widget.TextView tvStep2;
    public final android.widget.TextView tvStyle;
    public final android.widget.TextView tvWordCount;
    public final android.view.View viewStepLine;

    private FragmentLiveScriptGenerateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.EditText p5, android.widget.EditText p6, android.widget.EditText p7, android.widget.ProgressBar p8, androidx.core.widget.NestedScrollView p9, com.lihang.ShadowLayout p10, com.lihang.ShadowLayout p11, com.hjq.bar.TitleBar p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.EditText p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.view.View p30)
    {
        this.rootView = p1;
        this.clParamsArea = p2;
        this.clResultArea = p3;
        this.etAudience = p4;
        this.etNum = p5;
        this.etPrompt = p6;
        this.etScriptTitle = p7;
        this.progressBar = p8;
        this.scrollContent = p9;
        this.slBtn = p10;
        this.slBtnRetry = p11;
        this.titleBar = p12;
        this.tvAnchorFeature = p13;
        this.tvBtn = p14;
        this.tvLabelAnchor = p15;
        this.tvLabelAudience = p16;
        this.tvLabelNum = p17;
        this.tvLabelRewrite = p18;
        this.tvLabelStyle = p19;
        this.tvParamsTitle = p20;
        this.tvPromptLabel = p21;
        this.tvResultLabel = p22;
        this.tvRewriteProportion = p23;
        this.tvScriptResult = p24;
        this.tvScriptTitleLabel = p25;
        this.tvStep1 = p26;
        this.tvStep2 = p27;
        this.tvStyle = p28;
        this.tvWordCount = p29;
        this.viewStepLine = p30;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveScriptGenerateBinding bind(android.view.View p34)
    {
        int v1_0 = com.yunke.home.R$id.cl_params_area;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_result_area;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.et_audience;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.et_num;
                    android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.et_prompt;
                        android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.et_script_title;
                            android.widget.EditText v10_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.progress_bar;
                                android.widget.ProgressBar v11_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.scroll_content;
                                    androidx.core.widget.NestedScrollView v12_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.sl_btn;
                                        com.lihang.ShadowLayout v13_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.sl_btn_retry;
                                            com.lihang.ShadowLayout v14_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.title_bar;
                                                com.hjq.bar.TitleBar v15_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_anchor_feature;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_btn;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_label_anchor;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_label_audience;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_label_num;
                                                                    android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_label_rewrite;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_label_style;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_params_title;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tv_prompt_label;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.tv_result_label;
                                                                                        android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                        if (v25_1 != null) {
                                                                                            v1_0 = com.yunke.home.R$id.tv_rewrite_proportion;
                                                                                            android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                            if (v26_1 != null) {
                                                                                                v1_0 = com.yunke.home.R$id.tv_script_result;
                                                                                                android.widget.EditText v27_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                if (v27_1 != null) {
                                                                                                    v1_0 = com.yunke.home.R$id.tv_script_title_label;
                                                                                                    android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                    if (v28_1 != null) {
                                                                                                        v1_0 = com.yunke.home.R$id.tv_step1;
                                                                                                        android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                        if (v29_1 != null) {
                                                                                                            v1_0 = com.yunke.home.R$id.tv_step2;
                                                                                                            android.widget.TextView v30_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                            if (v30_1 != null) {
                                                                                                                v1_0 = com.yunke.home.R$id.tv_style;
                                                                                                                android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                                if (v31_1 != null) {
                                                                                                                    v1_0 = com.yunke.home.R$id.tv_word_count;
                                                                                                                    android.widget.TextView v32_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0));
                                                                                                                    if (v32_1 != null) {
                                                                                                                        v1_0 = com.yunke.home.R$id.view_step_line;
                                                                                                                        android.view.View v33 = androidx.viewbinding.ViewBindings.findChildViewById(p34, v1_0);
                                                                                                                        if (v33 != null) {
                                                                                                                            return new com.yunke.home.databinding.FragmentLiveScriptGenerateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p34), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33);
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

    public static com.yunke.home.databinding.FragmentLiveScriptGenerateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveScriptGenerateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveScriptGenerateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveScriptGenerateBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_script_generate, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveScriptGenerateBinding.bind(v2_1);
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
