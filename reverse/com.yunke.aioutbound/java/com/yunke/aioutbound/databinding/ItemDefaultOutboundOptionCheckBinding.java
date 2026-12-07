package com.yunke.aioutbound.databinding;
public final class ItemDefaultOutboundOptionCheckBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLabel;

    private ItemDefaultOutboundOptionCheckBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.tvLabel = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding v0_0 = jo3.iv_check;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tv_label;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding v2_1 = p2.inflate(ap3.item_default_outbound_option_check, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemDefaultOutboundOptionCheckBinding.bind(v2_1);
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
