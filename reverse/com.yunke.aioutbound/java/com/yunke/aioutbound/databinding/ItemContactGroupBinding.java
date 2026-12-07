package com.yunke.aioutbound.databinding;
public final class ItemContactGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivArrow;
    public final android.widget.FrameLayout layoutDelete;
    public final android.widget.RelativeLayout layoutItemRoot;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvGroup;
    public final android.view.View viewDivider;

    private ItemContactGroupBinding(android.widget.LinearLayout p1, android.widget.ImageView p2, android.widget.FrameLayout p3, android.widget.RelativeLayout p4, android.widget.TextView p5, android.view.View p6)
    {
        this.rootView = p1;
        this.ivArrow = p2;
        this.layoutDelete = p3;
        this.layoutItemRoot = p4;
        this.tvGroup = p5;
        this.viewDivider = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemContactGroupBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.ivArrow;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.layoutDelete;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.layoutItemRoot;
                android.widget.RelativeLayout v6_1 = ((android.widget.RelativeLayout) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvGroup;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.viewDivider;
                        android.view.View v8 = ww4.a(v0_0, p9);
                        if (v8 != null) {
                            return new com.yunke.aioutbound.databinding.ItemContactGroupBinding(((android.widget.LinearLayout) p9), v4_1, v5_0, v6_1, v7_1, v8);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemContactGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemContactGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemContactGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemContactGroupBinding v2_1 = p2.inflate(ap3.item_contact_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemContactGroupBinding.bind(v2_1);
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
