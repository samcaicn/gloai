package com.yunke.home.databinding;
public final class ActivityManualInputScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnSave;
    public final android.widget.EditText etScriptContent;
    public final android.widget.EditText etScriptTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvScriptContentLabel;
    public final android.widget.TextView tvScriptTitleLabel;

    private ActivityManualInputScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.EditText p3, android.widget.EditText p4, com.hjq.bar.TitleBar p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btnSave = p2;
        this.etScriptContent = p3;
        this.etScriptTitle = p4;
        this.titleBar = p5;
        this.tvScriptContentLabel = p6;
        this.tvScriptTitleLabel = p7;
        return;
    }

    public static com.yunke.home.databinding.ActivityManualInputScriptBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.btn_save;
        android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.et_script_content;
            android.widget.EditText v5_0 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.et_script_title;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.title_bar;
                    com.hjq.bar.TitleBar v7_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_script_content_label;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_script_title_label;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.ActivityManualInputScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityManualInputScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityManualInputScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityManualInputScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityManualInputScriptBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_manual_input_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityManualInputScriptBinding.bind(v2_1);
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
