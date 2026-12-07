package com.yunke.aioutbound.databinding;
public final class ItemClueFollowTabBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvTab;
    public final android.view.View viewIndicator;

    private ItemClueFollowTabBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.view.View p3)
    {
        this.rootView = p1;
        this.tvTab = p2;
        this.viewIndicator = p3;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemClueFollowTabBinding bind(android.view.View p3)
    {
        com.yunke.aioutbound.databinding.ItemClueFollowTabBinding v0_0 = jo3.tvTab;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p3));
        if (v1_1 != null) {
            v0_0 = jo3.viewIndicator;
            android.view.View v2 = ww4.a(v0_0, p3);
            if (v2 != null) {
                return new com.yunke.aioutbound.databinding.ItemClueFollowTabBinding(((android.widget.LinearLayout) p3), v1_1, v2);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemClueFollowTabBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemClueFollowTabBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemClueFollowTabBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemClueFollowTabBinding v2_1 = p2.inflate(ap3.item_clue_follow_tab, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemClueFollowTabBinding.bind(v2_1);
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
