package com.yunke.aioutbound.databinding;
public final class ItemRechargeDetailBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvText;
    public final android.widget.TextView tvValue;

    private ItemRechargeDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.tvText = p2;
        this.tvValue = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeDetailBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemRechargeDetailBinding v0_0 = jo3.tvText;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvValue;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemRechargeDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRechargeDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargeDetailBinding v2_1 = p2.inflate(ap3.item_recharge_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRechargeDetailBinding.bind(v2_1);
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
