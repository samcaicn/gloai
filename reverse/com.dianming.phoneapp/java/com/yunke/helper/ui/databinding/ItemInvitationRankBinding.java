package com.yunke.helper.ui.databinding;
public final class ItemInvitationRankBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    public final com.yunke.common.widget.CircleImageView ivHead;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.view.YunkeNumberTextView tvMoney;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNumber;

    private ItemInvitationRankBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.common.widget.CircleImageView p3, com.yunke.view.YunkeNumberTextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clParent = p2;
        this.ivHead = p3;
        this.tvMoney = p4;
        this.tvName = p5;
        this.tvNumber = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemInvitationRankBinding bind(android.view.View p7)
    {
        com.yunke.helper.ui.databinding.ItemInvitationRankBinding v0_0 = 2131363571;
        com.yunke.common.widget.CircleImageView v3_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363571));
        if (v3_1 != null) {
            v0_0 = 2131365549;
            com.yunke.view.YunkeNumberTextView v4_1 = ((com.yunke.view.YunkeNumberTextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131365549));
            if (v4_1 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131365595));
                if (v5_1 != null) {
                    v0_0 = 2131365642;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131365642));
                    if (v6_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemInvitationRankBinding(((androidx.constraintlayout.widget.ConstraintLayout) p7), ((androidx.constraintlayout.widget.ConstraintLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemInvitationRankBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemInvitationRankBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemInvitationRankBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemInvitationRankBinding v2_1 = p2.inflate(2131559635, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemInvitationRankBinding.bind(v2_1);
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
