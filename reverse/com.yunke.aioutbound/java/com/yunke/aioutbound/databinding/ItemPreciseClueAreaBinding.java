package com.yunke.aioutbound.databinding;
public final class ItemPreciseClueAreaBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageButton ivDelete;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvArea;

    private ItemPreciseClueAreaBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageButton p2, android.widget.TextView p3)
    {
        this.rootView = p1;
        this.ivDelete = p2;
        this.tvArea = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding v0_0 = jo3.ivDelete;
        android.widget.ImageButton v1_1 = ((android.widget.ImageButton) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.tvArea;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
            if (v2_1 != null) {
                return new com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_1, v2_1);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding v2_1 = p2.inflate(ap3.item_precise_clue_area, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemPreciseClueAreaBinding.bind(v2_1);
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
