package com.yunke.aioutbound.databinding;
public final class ItemSkbSelectCountBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox cbOption;
    public final android.widget.LinearLayout rootView;
    private final android.widget.LinearLayout rootView_;
    public final android.widget.TextView tvLabel;

    private ItemSkbSelectCountBinding(android.widget.LinearLayout p1, android.widget.CheckBox p2, android.widget.LinearLayout p3, android.widget.TextView p4)
    {
        this.rootView_ = p1;
        this.cbOption = p2;
        this.rootView = p3;
        this.tvLabel = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.cbOption;
        android.widget.CheckBox v1_1 = ((android.widget.CheckBox) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tvLabel;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding(((android.widget.LinearLayout) p4), v1_1, ((android.widget.LinearLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding v2_1 = p2.inflate(ap3.item_skb_select_count, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ItemSkbSelectCountBinding.bind(v2_1);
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
