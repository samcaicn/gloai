package com.yunke.helper.ui.databinding;
public final class ItemTaskDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView civAvater;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCommunicate;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvReadingCount;
    public final android.widget.TextView tvReadingTime;
    public final android.widget.TextView tvVisitTime;

    private ItemTaskDetailsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.civAvater = p2;
        this.tvCommunicate = p3;
        this.tvName = p4;
        this.tvReadingCount = p5;
        this.tvReadingTime = p6;
        this.tvVisitTime = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362180;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362180));
        if (v4_1 != null) {
            v0_0 = 2131365176;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365176));
            if (v5_0 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365595));
                if (v6_1 != null) {
                    v0_0 = 2131365742;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365742));
                    if (v7_1 != null) {
                        v0_0 = 2131365744;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365744));
                        if (v8_1 != null) {
                            v0_0 = 2131366129;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366129));
                            if (v9_1 != null) {
                                return new com.yunke.helper.ui.databinding.ItemTaskDetailsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemTaskDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemTaskDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemTaskDetailsBinding v2_1 = p2.inflate(2131559707, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemTaskDetailsBinding.bind(v2_1);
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
