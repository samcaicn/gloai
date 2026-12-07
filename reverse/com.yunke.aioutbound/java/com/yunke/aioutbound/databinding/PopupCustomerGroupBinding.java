package com.yunke.aioutbound.databinding;
public final class PopupCustomerGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout llBootom;
    private final android.widget.RelativeLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvList;
    public final android.widget.TextView tvQueding;
    public final android.widget.TextView tvQuxiao;

    private PopupCustomerGroupBinding(android.widget.RelativeLayout p1, android.widget.LinearLayout p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.llBootom = p2;
        this.rvList = p3;
        this.tvQueding = p4;
        this.tvQuxiao = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerGroupBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.ll_bootom;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.rv_list;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.tv_queding;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    v0_0 = jo3.tv_quxiao;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                    if (v7_1 != null) {
                        return new com.yunke.aioutbound.databinding.PopupCustomerGroupBinding(((android.widget.RelativeLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.PopupCustomerGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.PopupCustomerGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.PopupCustomerGroupBinding v2_1 = p2.inflate(ap3.popup_customer_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.PopupCustomerGroupBinding.bind(v2_1);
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
