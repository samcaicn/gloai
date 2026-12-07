package com.yunke.enterprise.databinding;
public final class ItemLoadMoreBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llLoading;
    private final android.widget.RelativeLayout rootView;
    public final android.widget.TextView tvNoData;
    public final android.widget.TextView tvNoNet;

    private ItemLoadMoreBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.llLoading = p2;
        this.tvNoData = p3;
        this.tvNoNet = p4;
        return;
    }

    public static com.yunke.enterprise.databinding.ItemLoadMoreBinding bind(android.view.View p4)
    {
        com.yunke.enterprise.databinding.ItemLoadMoreBinding v0_0 = com.yunke.enterprise.R$id.ll_loading;
        String v1_2 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.enterprise.R$id.tv_no_data;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.enterprise.R$id.tv_no_net;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.enterprise.databinding.ItemLoadMoreBinding(((android.widget.RelativeLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.ItemLoadMoreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ItemLoadMoreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ItemLoadMoreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ItemLoadMoreBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.item_load_more, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ItemLoadMoreBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.RelativeLayout getRoot()
    {
        return this.rootView;
    }
}
