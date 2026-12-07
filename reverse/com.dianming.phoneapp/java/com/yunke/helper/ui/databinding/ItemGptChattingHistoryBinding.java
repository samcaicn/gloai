package com.yunke.helper.ui.databinding;
public final class ItemGptChattingHistoryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCard;
    public final android.widget.ImageView ivBg;
    public final android.widget.ImageView ivHeard;
    public final android.widget.ImageView ivNew;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvResult;

    private ItemGptChattingHistoryBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clCard = p2;
        this.ivBg = p3;
        this.ivHeard = p4;
        this.ivNew = p5;
        this.tvMessage = p6;
        this.tvResult = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362280;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362280));
        if (v4_1 != null) {
            v0_0 = 2131363459;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363459));
            if (v5_0 != null) {
                v0_0 = 2131363577;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363577));
                if (v6_1 != null) {
                    v0_0 = 2131363650;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363650));
                    if (v7_1 != null) {
                        v0_0 = 2131365517;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365517));
                        if (v8_1 != null) {
                            v0_0 = 2131365790;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365790));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding v2_1 = p2.inflate(2131559590, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemGptChattingHistoryBinding.bind(v2_1);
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
