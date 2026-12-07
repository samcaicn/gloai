package com.yunke.aioutbound.databinding;
public final class ItemWorkerModelBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.widget.ImageView rbSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout rootRow;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemWorkerModelBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivIcon = p2;
        this.rbSelect = p3;
        this.rootRow = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemWorkerModelBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ivIcon;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.rbSelect;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvName;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v7_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemWorkerModelBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p8), v7_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemWorkerModelBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemWorkerModelBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemWorkerModelBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemWorkerModelBinding v2_1 = p2.inflate(ap3.item_worker_model, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemWorkerModelBinding.bind(v2_1);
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
