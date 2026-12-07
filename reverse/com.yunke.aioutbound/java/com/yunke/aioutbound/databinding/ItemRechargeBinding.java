package com.yunke.aioutbound.databinding;
public final class ItemRechargeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;
    public final android.widget.TextView tvTitleTips;

    private ItemRechargeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.tvTitle = p3;
        this.tvTitleTips = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargeBinding v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tvTitle;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvTitleTips;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemRechargeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRechargeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargeBinding v2_1 = p2.inflate(ap3.item_recharge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRechargeBinding.bind(v2_1);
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
