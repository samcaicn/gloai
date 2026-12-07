package com.yunke.aioutbound.databinding;
public final class ItemClueFlowParentBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.widget.ImageView ivNext;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvText;

    private ItemClueFlowParentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.ivNext = p3;
        this.recyclerView = p4;
        this.tvText = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemClueFlowParentBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ivIcon;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.ivNext;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvText;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemClueFlowParentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemClueFlowParentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemClueFlowParentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemClueFlowParentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemClueFlowParentBinding v2_1 = p2.inflate(ap3.item_clue_flow_parent, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemClueFlowParentBinding.bind(v2_1);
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
