package com.yunke.helper.ui.databinding;
public final class ItemRedenvelopesListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clShareFriend;
    public final androidx.constraintlayout.widget.ConstraintLayout clShareGroup;
    public final androidx.constraintlayout.widget.ConstraintLayout clShareSns;
    public final com.yunke.helper.widget.RoundCornerImageView ivCover;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDate;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvPeopleCount;
    public final android.widget.TextView tvRedType;
    public final android.widget.TextView tvShareGroup;

    private ItemRedenvelopesListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, com.yunke.helper.widget.RoundCornerImageView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clShareFriend = p2;
        this.clShareGroup = p3;
        this.clShareSns = p4;
        this.ivCover = p5;
        this.tvDate = p6;
        this.tvMoney = p7;
        this.tvPeopleCount = p8;
        this.tvRedType = p9;
        this.tvShareGroup = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362623;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362623));
        if (v4_1 != null) {
            v0_0 = 2131362624;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362624));
            if (v5_0 != null) {
                v0_0 = 2131362626;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362626));
                if (v6_1 != null) {
                    v0_0 = 2131363521;
                    com.yunke.helper.widget.RoundCornerImageView v7_1 = ((com.yunke.helper.widget.RoundCornerImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363521));
                    if (v7_1 != null) {
                        v0_0 = 2131365267;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365267));
                        if (v8_1 != null) {
                            v0_0 = 2131365549;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365549));
                            if (v9_1 != null) {
                                v0_0 = 2131365675;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365675));
                                if (v10_1 != null) {
                                    v0_0 = 2131365757;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365757));
                                    if (v11_1 != null) {
                                        v0_0 = 2131365895;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365895));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding v2_1 = p2.inflate(2131559697, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemRedenvelopesListBinding.bind(v2_1);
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
