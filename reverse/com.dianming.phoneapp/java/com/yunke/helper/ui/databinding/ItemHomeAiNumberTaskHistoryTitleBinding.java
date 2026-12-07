package com.yunke.helper.ui.databinding;
public final class ItemHomeAiNumberTaskHistoryTitleBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopDataAll;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.YunkeNumberTextView tvTopTimeDay;
    public final com.yunke.view.YunkeNumberTextView tvTopTimeMoth;
    public final com.yunke.view.YunkeNumberTextView tvTopTimeYear;
    public final android.view.View vAllTopEmpty;

    private ItemHomeAiNumberTaskHistoryTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.view.YunkeNumberTextView p3, com.yunke.view.YunkeNumberTextView p4, com.yunke.view.YunkeNumberTextView p5, android.view.View p6)
    {
        this.rootView = p1;
        this.clTopDataAll = p2;
        this.tvTopTimeDay = p3;
        this.tvTopTimeMoth = p4;
        this.tvTopTimeYear = p5;
        this.vAllTopEmpty = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362721;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362721));
        if (v4_1 != null) {
            v0_0 = 2131366082;
            com.yunke.view.YunkeNumberTextView v5_0 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366082));
            if (v5_0 != null) {
                v0_0 = 2131366083;
                com.yunke.view.YunkeNumberTextView v6_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366083));
                if (v6_1 != null) {
                    v0_0 = 2131366084;
                    com.yunke.view.YunkeNumberTextView v7_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366084));
                    if (v7_1 != null) {
                        v0_0 = 2131366255;
                        android.view.View v8 = androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366255);
                        if (v8 != null) {
                            return new com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding v2_1 = p2.inflate(2131559601, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeAiNumberTaskHistoryTitleBinding.bind(v2_1);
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
