package com.yunke.aioutbound.databinding;
public final class ItemClueFlowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView cbSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvHead;
    public final android.widget.TextView tvMajor;
    public final android.widget.TextView tvName;

    private ItemClueFlowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.cbSelect = p2;
        this.tvHead = p3;
        this.tvMajor = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemClueFlowBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.cbSelect;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvHead;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvMajor;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemClueFlowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemClueFlowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemClueFlowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemClueFlowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemClueFlowBinding v2_1 = p2.inflate(ap3.item_clue_flow, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemClueFlowBinding.bind(v2_1);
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
