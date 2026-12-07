package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskTitleBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvStatus;
    public final android.widget.TextView tvTkTitle;

    private ItemHomeTaskTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.helper.widget.RoundCornerImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.ivImage = p2;
        this.tvContent = p3;
        this.tvName = p4;
        this.tvStatus = p5;
        this.tvTkTitle = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363584;
        com.yunke.helper.widget.RoundCornerImageView v4_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363584));
        if (v4_1 != null) {
            v0_0 = 2131365207;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365207));
            if (v5_0 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365595));
                if (v6_1 != null) {
                    v0_0 = 2131365944;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365944));
                    if (v7_1 != null) {
                        v0_0 = 2131366066;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131366066));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding v2_1 = p2.inflate(2131559622, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskTitleBinding.bind(v2_1);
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
