package com.yunke.home.databinding;
public final class ActivityScriptGenerateBackupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout bottomBar;
    public final android.widget.TextView btnCancel;
    public final android.widget.TextView btnCopy;
    public final android.widget.TextView btnRegenerate;
    public final android.widget.TextView btnSave;
    public final android.widget.FrameLayout contentContainer;
    public final androidx.cardview.widget.CardView llLoading;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ScrollView scrollContent;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvWordCount;

    private ActivityScriptGenerateBackupBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.FrameLayout p7, androidx.cardview.widget.CardView p8, android.widget.ScrollView p9, com.hjq.bar.TitleBar p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.bottomBar = p2;
        this.btnCancel = p3;
        this.btnCopy = p4;
        this.btnRegenerate = p5;
        this.btnSave = p6;
        this.contentContainer = p7;
        this.llLoading = p8;
        this.scrollContent = p9;
        this.titleBar = p10;
        this.tvContent = p11;
        this.tvWordCount = p12;
        return;
    }

    public static com.yunke.home.databinding.ActivityScriptGenerateBackupBinding bind(android.view.View p15)
    {
        int v0_0 = com.yunke.home.R$id.bottom_bar;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.btn_cancel;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.btn_copy;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.btn_regenerate;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.btn_save;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.content_container;
                            android.widget.FrameLayout v9_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.ll_loading;
                                androidx.cardview.widget.CardView v10_1 = ((androidx.cardview.widget.CardView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.scroll_content;
                                    android.widget.ScrollView v11_1 = ((android.widget.ScrollView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.home.R$id.title_bar;
                                        com.hjq.bar.TitleBar v12_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.home.R$id.tv_content;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                            if (v13_1 != null) {
                                                v0_0 = com.yunke.home.R$id.tv_word_count;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, v0_0));
                                                if (v14_1 != null) {
                                                    return new com.yunke.home.databinding.ActivityScriptGenerateBackupBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityScriptGenerateBackupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityScriptGenerateBackupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityScriptGenerateBackupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityScriptGenerateBackupBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_script_generate_backup, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityScriptGenerateBackupBinding.bind(v2_1);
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
