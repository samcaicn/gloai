package com.yunke.helper.ui.databinding;
public final class ActivityAiNumberLearningSettingWindowBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clData;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvList;
    public final android.widget.TextView tvBtn;
    public final android.widget.TextView tvRvTitle;
    public final android.widget.TextView tvTopTitle;

    private ActivityAiNumberLearningSettingWindowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clClose = p3;
        this.clData = p4;
        this.rvList = p5;
        this.tvBtn = p6;
        this.tvRvTitle = p7;
        this.tvTopTitle = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding bind(android.view.View p11)
    {
        int v0_0 = 2131361952;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362294;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362294));
            if (v5_0 != null) {
                v0_0 = 2131362340;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362340));
                if (v6_1 != null) {
                    v0_0 = 2131364413;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131364413));
                    if (v7_1 != null) {
                        v0_0 = 2131365102;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365102));
                        if (v8_1 != null) {
                            v0_0 = 2131365809;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365809));
                            if (v9_1 != null) {
                                v0_0 = 2131366085;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131366085));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding v2_1 = p2.inflate(2131558477, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityAiNumberLearningSettingWindowBinding.bind(v2_1);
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
