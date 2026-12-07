package com.yunke.aioutbound.databinding;
public final class ItemMineBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivIcon;
    public final android.widget.ImageView ivNext;
    public final android.widget.LinearLayout rootView;
    private final android.widget.LinearLayout rootView_;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvValue;

    private ItemMineBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView_ = p1;
        this.ivIcon = p2;
        this.ivNext = p3;
        this.rootView = p4;
        this.tvName = p5;
        this.tvValue = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemMineBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ivIcon;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.ivNext;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvName;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v7_1 != null) {
                    v0_0 = jo3.tvValue;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v8_1 != null) {
                        return new com.yunke.aioutbound.databinding.ItemMineBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, ((android.widget.LinearLayout) p9), v7_1, v8_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemMineBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemMineBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemMineBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemMineBinding v2_1 = p2.inflate(ap3.item_mine, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemMineBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView_;
    }
}
