package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskPhraseryBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clNewGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivStatus;
    public final android.widget.LinearLayout newsGroup;
    private final com.lihang.ShadowLayout rootView;
    public final android.widget.TextView tvMoreBtn;

    private ItemHomeTaskPhraseryBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.LinearLayout p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clNewGroup = p2;
        this.clTitle = p3;
        this.ivStatus = p4;
        this.newsGroup = p5;
        this.tvMoreBtn = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362510;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362510));
        if (v4_1 != null) {
            v0_0 = 2131362703;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362703));
            if (v5_0 != null) {
                v0_0 = 2131363770;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363770));
                if (v6_1 != null) {
                    v0_0 = 2131364175;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131364175));
                    if (v7_1 != null) {
                        v0_0 = 2131365573;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365573));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding(((com.lihang.ShadowLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding v2_1 = p2.inflate(2131559620, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskPhraseryBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.lihang.ShadowLayout getRoot()
    {
        return this.rootView;
    }
}
