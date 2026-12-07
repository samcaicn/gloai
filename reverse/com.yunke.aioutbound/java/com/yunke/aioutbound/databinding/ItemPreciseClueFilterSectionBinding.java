package com.yunke.aioutbound.databinding;
public final class ItemPreciseClueFilterSectionBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvFilterTags;
    public final android.widget.TextView tvFilterDesc;
    public final android.widget.TextView tvFilterRequired;
    public final android.widget.TextView tvFilterTitle;

    private ItemPreciseClueFilterSectionBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.rvFilterTags = p2;
        this.tvFilterDesc = p3;
        this.tvFilterRequired = p4;
        this.tvFilterTitle = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.rvFilterTags;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvFilterDesc;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tvFilterRequired;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tvFilterTitle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding v2_1 = p2.inflate(ap3.item_precise_clue_filter_section, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemPreciseClueFilterSectionBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
