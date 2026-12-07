package com.yunke.aioutbound.databinding;
public final class ItemAreaSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivCheck;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.view.View viewIndicator;

    private ItemAreaSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.TextView p3, android.view.View p4)
    {
        this.rootView = p1;
        this.ivCheck = p2;
        this.tvName = p3;
        this.viewIndicator = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemAreaSelectBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemAreaSelectBinding v0_0 = jo3.ivCheck;
        android.widget.ImageView v1_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tvName;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.viewIndicator;
                android.view.View v3 = ww4.a(v0_0, p4);
                if (v3 != null) {
                    return new com.yunke.aioutbound.databinding.ItemAreaSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_1, v2_1, v3);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemAreaSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemAreaSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemAreaSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemAreaSelectBinding v2_1 = p2.inflate(ap3.item_area_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemAreaSelectBinding.bind(v2_1);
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
