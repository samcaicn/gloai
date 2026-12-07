package com.yunke.helper.ui.databinding;
public final class ItemAiHomeHistorySocialMediaBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTopAllView;
    public final android.widget.ImageView ivLeftLineBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvSendTitle;
    public final com.yunke.view.YunkeNumberTextView tvTimeLeftHour;

    private ItemAiHomeHistorySocialMediaBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, com.yunke.view.YunkeNumberTextView p5)
    {
        this.rootView = p1;
        this.clTopAllView = p2;
        this.ivLeftLineBg = p3;
        this.tvSendTitle = p4;
        this.tvTimeLeftHour = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362718;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362718));
        if (v4_1 != null) {
            v0_0 = 2131363614;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363614));
            if (v5_0 != null) {
                v0_0 = 2131365856;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365856));
                if (v6_1 != null) {
                    v0_0 = 2131366038;
                    com.yunke.view.YunkeNumberTextView v7_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131366038));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding v2_1 = p2.inflate(2131559534, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiHomeHistorySocialMediaBinding.bind(v2_1);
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
