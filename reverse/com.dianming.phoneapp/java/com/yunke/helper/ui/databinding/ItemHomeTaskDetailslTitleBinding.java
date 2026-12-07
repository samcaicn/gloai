package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskDetailslTitleBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clMore;
    public final com.yunke.helper.widget.RoundCornerImageView ivImage;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvRemark;
    public final android.widget.TextView tvTopic;
    public final android.widget.TextView tvXhsTitle;

    private ItemHomeTaskDetailslTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.helper.widget.RoundCornerImageView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clMore = p2;
        this.ivImage = p3;
        this.tvName = p4;
        this.tvRemark = p5;
        this.tvTopic = p6;
        this.tvXhsTitle = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362500;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362500));
        if (v4_1 != null) {
            v0_0 = 2131363584;
            com.yunke.helper.widget.RoundCornerImageView v5_0 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363584));
            if (v5_0 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365595));
                if (v6_1 != null) {
                    v0_0 = 2131365770;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365770));
                    if (v7_1 != null) {
                        v0_0 = 2131366086;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366086));
                        if (v8_1 != null) {
                            v0_0 = 2131366208;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366208));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding v2_1 = p2.inflate(2131559615, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskDetailslTitleBinding.bind(v2_1);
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
