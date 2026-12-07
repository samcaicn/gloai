package com.yunke.helper.ui.databinding;
public final class ViewAiReplyBlockChooseItemBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBlockNo;
    public final androidx.constraintlayout.widget.ConstraintLayout clBlockOptions;
    public final androidx.constraintlayout.widget.ConstraintLayout clBlockYes;
    public final android.widget.ImageView ivBlockNo;
    public final android.widget.ImageView ivBlockYes;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvBlockNo;
    public final android.widget.TextView tvBlockTitle;
    public final android.widget.TextView tvBlockYes;

    private ViewAiReplyBlockChooseItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.clBlockNo = p2;
        this.clBlockOptions = p3;
        this.clBlockYes = p4;
        this.ivBlockNo = p5;
        this.ivBlockYes = p6;
        this.tvBlockNo = p7;
        this.tvBlockTitle = p8;
        this.tvBlockYes = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding bind(android.view.View p12)
    {
        int v0_0 = 2131362263;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362263));
        if (v4_1 != null) {
            v0_0 = 2131362264;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362264));
            if (v5_0 != null) {
                v0_0 = 2131362265;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131362265));
                if (v6_1 != null) {
                    v0_0 = 2131363462;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363462));
                    if (v7_1 != null) {
                        v0_0 = 2131363463;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131363463));
                        if (v8_1 != null) {
                            v0_0 = 2131365094;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365094));
                            if (v9_1 != null) {
                                v0_0 = 2131365095;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365095));
                                if (v10_1 != null) {
                                    v0_0 = 2131365096;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, 2131365096));
                                    if (v11_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding v2_1 = p2.inflate(2131560459, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewAiReplyBlockChooseItemBinding.bind(v2_1);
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
