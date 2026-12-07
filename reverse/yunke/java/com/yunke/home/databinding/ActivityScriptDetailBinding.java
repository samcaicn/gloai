package com.yunke.home.databinding;
public final class ActivityScriptDetailBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnSave;
    public final android.widget.EditText etContent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;

    private ActivityScriptDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.EditText p3, com.hjq.bar.TitleBar p4)
    {
        this.rootView = p1;
        this.btnSave = p2;
        this.etContent = p3;
        this.titleBar = p4;
        return;
    }

    public static com.yunke.home.databinding.ActivityScriptDetailBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.ActivityScriptDetailBinding v0_0 = com.yunke.home.R$id.btn_save;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.et_content;
            android.widget.EditText v2_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.title_bar;
                com.hjq.bar.TitleBar v3_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.ActivityScriptDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ActivityScriptDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityScriptDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityScriptDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityScriptDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_script_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityScriptDetailBinding.bind(v2_1);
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
