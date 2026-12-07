package com.yunke.aioutbound.databinding;
public final class ItemProvSavedBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvBadgeCurrent;
    public final android.widget.TextView tvBadgePreferred;
    public final android.widget.TextView tvSsid;

    private ItemProvSavedBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvBadgeCurrent = p2;
        this.tvBadgePreferred = p3;
        this.tvSsid = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemProvSavedBinding bind(android.view.View p4)
    {
        com.yunke.aioutbound.databinding.ItemProvSavedBinding v0_0 = jo3.tvBadgeCurrent;
        android.widget.TextView v1_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            v0_0 = jo3.tvBadgePreferred;
            android.widget.TextView v2_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
            if (v2_1 != null) {
                v0_0 = jo3.tvSsid;
                android.widget.TextView v3_1 = ((android.widget.TextView) ww4.a(v0_0, p4));
                if (v3_1 != null) {
                    return new com.yunke.aioutbound.databinding.ItemProvSavedBinding(((android.widget.LinearLayout) p4), v1_1, v2_1, v3_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemProvSavedBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemProvSavedBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemProvSavedBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemProvSavedBinding v2_1 = p2.inflate(ap3.item_prov_saved, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemProvSavedBinding.bind(v2_1);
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
