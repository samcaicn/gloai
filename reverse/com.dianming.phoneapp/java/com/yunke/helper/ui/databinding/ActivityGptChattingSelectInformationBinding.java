package com.yunke.helper.ui.databinding;
public final class ActivityGptChattingSelectInformationBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout btn;
    public final androidx.constraintlayout.widget.ConstraintLayout clClose;
    public final androidx.constraintlayout.widget.ConstraintLayout clHistory;
    public final android.widget.ImageView image;
    public final android.widget.ImageView ivHistory;
    public final android.widget.ImageView ivNews;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvHistory;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvTitle;

    private ActivityGptChattingSelectInformationBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.btn = p2;
        this.clClose = p3;
        this.clHistory = p4;
        this.image = p5;
        this.ivHistory = p6;
        this.ivNews = p7;
        this.tvHistory = p8;
        this.tvMessage = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding bind(android.view.View p13)
    {
        int v0_0 = 2131361952;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131361952));
        if (v4_1 != null) {
            v0_0 = 2131362294;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362294));
            if (v5_0 != null) {
                v0_0 = 2131362416;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362416));
                if (v6_1 != null) {
                    v0_0 = 2131363351;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363351));
                    if (v7_1 != null) {
                        v0_0 = 2131363580;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363580));
                        if (v8_1 != null) {
                            v0_0 = 2131363651;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363651));
                            if (v9_1 != null) {
                                v0_0 = 2131365402;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365402));
                                if (v10_1 != null) {
                                    v0_0 = 2131365517;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365517));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366050;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366050));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding v2_1 = p2.inflate(2131558562, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityGptChattingSelectInformationBinding.bind(v2_1);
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
