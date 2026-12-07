package com.yunke.helper.ui.databinding;
public final class ActivityAiModelTemplateSettingBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clData;
    public final com.yunke.view.NonScrollableEditText etInit;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvRvTitle;

    private ActivityAiModelTemplateSettingBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.yunke.view.NonScrollableEditText p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clClose = p3;
        this.clData = p4;
        this.etInit = p5;
        this.tvBtn = p6;
        this.tvRvTitle = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding bind(android.view.View p10)
    {
        int v0_0 = 2131361952;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362294;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362294));
            if (v5_0 != null) {
                v0_0 = 2131362340;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362340));
                if (v6_1 != null) {
                    v0_0 = 2131363072;
                    com.yunke.view.NonScrollableEditText v7_1 = ((com.yunke.view.NonScrollableEditText) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363072));
                    if (v7_1 != null) {
                        v0_0 = 2131365102;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365102));
                        if (v8_1 != null) {
                            v0_0 = 2131365809;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365809));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding v2_1 = p2.inflate(2131558475, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiModelTemplateSettingBinding.bind(v2_1);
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
