package com.yunke.helper.ui.databinding;
public final class ItemVipGradeRadioBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clParent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvRewardMonthLeft;
    public final android.widget.TextView tvRewardMonthRight;

    private ItemVipGradeRadioBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.clParent = p2;
        this.tvRewardMonthLeft = p3;
        this.tvRewardMonthRight = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding bind(android.view.View p4)
    {
        String v1_1 = 2131365798;
        android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365798));
        if (v2_1 != null) {
            v1_1 = 2131365799;
            android.widget.TextView v3_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131365799));
            if (v3_0 != null) {
                return new com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), ((androidx.constraintlayout.widget.ConstraintLayout) p4), v2_1, v3_0);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v1_1)));
    }

    public static com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding v2_1 = p2.inflate(2131559738, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemVipGradeRadioBinding.bind(v2_1);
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
