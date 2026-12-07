package com.yunke.home.databinding;
public final class ItemScriptListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ProgressBar pbPreview;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvContentOmit;
    public final android.widget.TextView tvGoodsName;
    public final android.widget.TextView tvPreview;

    private ItemScriptListBinding(android.widget.LinearLayout p1, android.widget.ProgressBar p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.pbPreview = p2;
        this.tvContentOmit = p3;
        this.tvGoodsName = p4;
        this.tvPreview = p5;
        return;
    }

    public static com.yunke.home.databinding.ItemScriptListBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.home.R$id.pbPreview;
        android.widget.ProgressBar v4_1 = ((android.widget.ProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.tvContentOmit;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.tvGoodsName;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tvPreview;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.home.databinding.ItemScriptListBinding(((android.widget.LinearLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemScriptListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemScriptListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemScriptListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemScriptListBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_script_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemScriptListBinding.bind(v2_1);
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
