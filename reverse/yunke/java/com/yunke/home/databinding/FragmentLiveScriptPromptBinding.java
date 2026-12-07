package com.yunke.home.databinding;
public final class FragmentLiveScriptPromptBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clInputArea;
    public final androidx.constraintlayout.widget.ConstraintLayout clResultArea;
    public final android.widget.EditText etGoodsExtra;
    public final android.widget.EditText etPrice;
    public final android.widget.EditText etSaleGoods;
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollContent;
    public final com.lihang.ShadowLayout slBtn;
    public final com.lihang.ShadowLayout slBtnRetry;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvChooseGoods;
    public final android.widget.TextView tvLabelGoodsExtra;
    public final android.widget.TextView tvLabelSaleGoods;
    public final android.widget.TextView tvPriceLabel;
    public final android.widget.EditText tvPromptResult;
    public final android.widget.TextView tvResultLabel;
    public final android.widget.TextView tvSectionTitle;
    public final android.widget.TextView tvStep1;
    public final android.widget.TextView tvStep2;
    public final android.view.View viewStepLine;

    private FragmentLiveScriptPromptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.EditText p5, android.widget.EditText p6, android.widget.ProgressBar p7, androidx.core.widget.NestedScrollView p8, com.lihang.ShadowLayout p9, com.lihang.ShadowLayout p10, com.hjq.bar.TitleBar p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.EditText p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.view.View p22)
    {
        this.rootView = p1;
        this.clInputArea = p2;
        this.clResultArea = p3;
        this.etGoodsExtra = p4;
        this.etPrice = p5;
        this.etSaleGoods = p6;
        this.progressBar = p7;
        this.scrollContent = p8;
        this.slBtn = p9;
        this.slBtnRetry = p10;
        this.titleBar = p11;
        this.tvBtn = p12;
        this.tvChooseGoods = p13;
        this.tvLabelGoodsExtra = p14;
        this.tvLabelSaleGoods = p15;
        this.tvPriceLabel = p16;
        this.tvPromptResult = p17;
        this.tvResultLabel = p18;
        this.tvSectionTitle = p19;
        this.tvStep1 = p20;
        this.tvStep2 = p21;
        this.viewStepLine = p22;
        return;
    }

    public static com.yunke.home.databinding.FragmentLiveScriptPromptBinding bind(android.view.View p26)
    {
        int v1_0 = com.yunke.home.R$id.cl_input_area;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.cl_result_area;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.et_goods_extra;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.et_price;
                    android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.et_sale_goods;
                        android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.progress_bar;
                            android.widget.ProgressBar v10_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.scroll_content;
                                androidx.core.widget.NestedScrollView v11_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.home.R$id.sl_btn;
                                    com.lihang.ShadowLayout v12_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.sl_btn_retry;
                                        com.lihang.ShadowLayout v13_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.title_bar;
                                            com.hjq.bar.TitleBar v14_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.tv_btn;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_choose_goods;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_label_goods_extra;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_label_sale_goods;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                            if (v18_1 != null) {
                                                                v1_0 = com.yunke.home.R$id.tv_price_label;
                                                                android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                if (v19_1 != null) {
                                                                    v1_0 = com.yunke.home.R$id.tv_prompt_result;
                                                                    android.widget.EditText v20_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                    if (v20_1 != null) {
                                                                        v1_0 = com.yunke.home.R$id.tv_result_label;
                                                                        android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                        if (v21_1 != null) {
                                                                            v1_0 = com.yunke.home.R$id.tv_section_title;
                                                                            android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                            if (v22_1 != null) {
                                                                                v1_0 = com.yunke.home.R$id.tv_step1;
                                                                                android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                                if (v23_1 != null) {
                                                                                    v1_0 = com.yunke.home.R$id.tv_step2;
                                                                                    android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0));
                                                                                    if (v24_1 != null) {
                                                                                        v1_0 = com.yunke.home.R$id.view_step_line;
                                                                                        android.view.View v25 = androidx.viewbinding.ViewBindings.findChildViewById(p26, v1_0);
                                                                                        if (v25 != null) {
                                                                                            return new com.yunke.home.databinding.FragmentLiveScriptPromptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p26), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p26.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.FragmentLiveScriptPromptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentLiveScriptPromptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentLiveScriptPromptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentLiveScriptPromptBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_live_script_prompt, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentLiveScriptPromptBinding.bind(v2_1);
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
