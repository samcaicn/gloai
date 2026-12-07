package com.yunke.helper.ui.databinding;
public final class ItemGptChattingCustomerProfileBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCard;
    public final androidx.constraintlayout.widget.ConstraintLayout clFill;
    public final androidx.constraintlayout.widget.ConstraintLayout clFillBtn;
    public final android.widget.ImageView ivFill;
    public final android.widget.ImageView ivHeard;
    public final android.widget.LinearLayout llItem;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvMessage;

    private ItemGptChattingCustomerProfileBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.LinearLayout p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clCard = p2;
        this.clFill = p3;
        this.clFillBtn = p4;
        this.ivFill = p5;
        this.ivHeard = p6;
        this.llItem = p7;
        this.tvMessage = p8;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding bind(android.view.View p11)
    {
        int v0_0 = 2131362280;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362280));
        if (v4_1 != null) {
            v0_0 = 2131362377;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362377));
            if (v5_0 != null) {
                v0_0 = 2131362378;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131362378));
                if (v6_1 != null) {
                    v0_0 = 2131363550;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363550));
                    if (v7_1 != null) {
                        v0_0 = 2131363577;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363577));
                        if (v8_1 != null) {
                            v0_0 = 2131363977;
                            android.widget.LinearLayout v9_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131363977));
                            if (v9_1 != null) {
                                v0_0 = 2131365517;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, 2131365517));
                                if (v10_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding v2_1 = p2.inflate(2131559589, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemGptChattingCustomerProfileBinding.bind(v2_1);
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
