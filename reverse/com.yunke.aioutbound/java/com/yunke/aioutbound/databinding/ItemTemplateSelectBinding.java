package com.yunke.aioutbound.databinding;
public final class ItemTemplateSelectBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cardLayout;
    public final android.widget.CheckBox cbSelect;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvTags;
    public final android.widget.TextView tvEmptyTags;
    public final android.widget.TextView tvName;

    private ItemTemplateSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.CheckBox p3, androidx.recyclerview.widget.RecyclerView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.cardLayout = p2;
        this.cbSelect = p3;
        this.rvTags = p4;
        this.tvEmptyTags = p5;
        this.tvName = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateSelectBinding bind(android.view.View p7)
    {
        com.yunke.aioutbound.databinding.ItemTemplateSelectBinding v0_0 = jo3.cbSelect;
        android.widget.CheckBox v3_1 = ((android.widget.CheckBox) ww4.a(v0_0, p7));
        if (v3_1 != null) {
            v0_0 = jo3.rvTags;
            androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p7));
            if (v4_1 != null) {
                v0_0 = jo3.tvEmptyTags;
                android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                if (v5_1 != null) {
                    v0_0 = jo3.tvName;
                    android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p7));
                    if (v6_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemTemplateSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p7), ((androidx.constraintlayout.widget.ConstraintLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemTemplateSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemTemplateSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemTemplateSelectBinding v2_1 = p2.inflate(ap3.item_template_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemTemplateSelectBinding.bind(v2_1);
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
