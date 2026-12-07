package com.yunke.aioutbound.databinding;
public final class ItemRechargeTabBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView text1;

    private ItemRechargeTabBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2)
    {
        this.rootView = p1;
        this.text1 = p2;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeTabBinding bind(android.view.View p2)
    {
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(16908308, p2));
        if (v1_1 == null) {
            mv4.b("Missing required view with ID: ".concat(p2.getResources().getResourceName(16908308)));
            return 0;
        } else {
            return new com.yunke.aioutbound.databinding.ItemRechargeTabBinding(((androidx.constraintlayout.widget.ConstraintLayout) p2), v1_1);
        }
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeTabBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemRechargeTabBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemRechargeTabBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemRechargeTabBinding v2_1 = p2.inflate(ap3.item_recharge_tab, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemRechargeTabBinding.bind(v2_1);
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
