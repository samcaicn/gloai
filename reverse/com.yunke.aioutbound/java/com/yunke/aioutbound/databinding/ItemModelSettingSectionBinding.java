package com.yunke.aioutbound.databinding;
public final class ItemModelSettingSectionBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView itemRecyclerView;
    public final android.widget.ImageView ivIcon;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvTitle;

    private ItemModelSettingSectionBinding(android.widget.LinearLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.ImageView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.itemRecyclerView = p2;
        this.ivIcon = p3;
        this.tvTitle = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding v0_0 = jo3.itemRecyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.ivIcon;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvTitle;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding v2_1 = p2.inflate(ap3.item_model_setting_section, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemModelSettingSectionBinding.bind(v2_1);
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
