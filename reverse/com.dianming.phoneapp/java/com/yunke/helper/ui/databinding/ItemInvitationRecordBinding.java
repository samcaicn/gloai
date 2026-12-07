package com.yunke.helper.ui.databinding;
public final class ItemInvitationRecordBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCreateTime;
    public final android.widget.TextView tvMoney;
    public final android.widget.TextView tvName;

    private ItemInvitationRecordBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clParent = p2;
        this.tvCreateTime = p3;
        this.tvMoney = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemInvitationRecordBinding bind(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.ItemInvitationRecordBinding v0_0 = 2131365247;
        android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131365247));
        if (v3_1 != null) {
            v0_0 = 2131365549;
            android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131365549));
            if (v4_1 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131365595));
                if (v5_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemInvitationRecordBinding(((androidx.constraintlayout.widget.ConstraintLayout) p6), ((androidx.constraintlayout.widget.ConstraintLayout) p6), v3_1, v4_1, v5_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemInvitationRecordBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemInvitationRecordBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemInvitationRecordBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemInvitationRecordBinding v2_1 = p2.inflate(2131559636, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemInvitationRecordBinding.bind(v2_1);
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
