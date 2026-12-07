package com.yunke.home.databinding;
public final class ActivityScriptGenerateBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomBar;
    public final android.widget.TextView btnCancel;
    public final android.widget.TextView btnCopy;
    public final android.widget.TextView btnRegenerate;
    public final android.widget.TextView btnSave;
    public final androidx.constraintlayout.widget.ConstraintLayout contentContainer;
    public final android.view.View divider;
    public final androidx.cardview.widget.CardView llLoading;
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollContent;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvLoadingText;
    public final android.widget.TextView tvWordCount;

    private ActivityScriptGenerateBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, androidx.constraintlayout.widget.ConstraintLayout p7, android.view.View p8, androidx.cardview.widget.CardView p9, android.widget.ProgressBar p10, androidx.core.widget.NestedScrollView p11, com.hjq.bar.TitleBar p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.bottomBar = p2;
        this.btnCancel = p3;
        this.btnCopy = p4;
        this.btnRegenerate = p5;
        this.btnSave = p6;
        this.contentContainer = p7;
        this.divider = p8;
        this.llLoading = p9;
        this.progressBar = p10;
        this.scrollContent = p11;
        this.titleBar = p12;
        this.tvContent = p13;
        this.tvLoadingText = p14;
        this.tvWordCount = p15;
        return;
    }

    public static com.yunke.home.databinding.ActivityScriptGenerateBinding bind(android.view.View p19)
    {
        int v1_0 = com.yunke.home.R$id.bottom_bar;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.home.R$id.btn_cancel;
            android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.home.R$id.btn_copy;
                android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.home.R$id.btn_regenerate;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.home.R$id.btn_save;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.home.R$id.content_container;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.home.R$id.divider;
                                android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0);
                                if (v11 != null) {
                                    v1_0 = com.yunke.home.R$id.ll_loading;
                                    androidx.cardview.widget.CardView v12_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.home.R$id.progress_bar;
                                        android.widget.ProgressBar v13_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.home.R$id.scroll_content;
                                            androidx.core.widget.NestedScrollView v14_1 = ((androidx.core.widget.NestedScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.home.R$id.title_bar;
                                                com.hjq.bar.TitleBar v15_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.home.R$id.tv_content;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.home.R$id.tv_loading_text;
                                                        android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                        if (v17_1 != null) {
                                                            v1_0 = com.yunke.home.R$id.tv_word_count;
                                                            android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v1_0));
                                                            if (v18_1 != null) {
                                                                return new com.yunke.home.databinding.ActivityScriptGenerateBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.home.databinding.ActivityScriptGenerateBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityScriptGenerateBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityScriptGenerateBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityScriptGenerateBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_script_generate, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityScriptGenerateBinding.bind(v2_1);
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
