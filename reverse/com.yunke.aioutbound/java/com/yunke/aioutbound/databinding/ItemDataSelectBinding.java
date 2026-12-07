package com.yunke.aioutbound.databinding;
public final class ItemDataSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivSelect;
    public final androidx.constraintlayout.widget.ConstraintLayout rootRow;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemDataSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.ivSelect = p2;
        this.rootRow = p3;
        this.tvName = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemDataSelectBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.ivSelect;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tvName;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ItemDataSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, ((androidx.constraintlayout.widget.ConstraintLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemDataSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemDataSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemDataSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemDataSelectBinding v2_1 = p2.inflate(ap3.item_data_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemDataSelectBinding.bind(v2_1);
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
