package com.yunke.aioutbound.databinding;
public final class ActivityConsumptionDetailsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvSelect;

    private ActivityConsumptionDetailsBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.scwang.smart.refresh.layout.SmartRefreshLayout p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.refreshLayout = p3;
        this.tvNull = p4;
        this.tvSelect = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.tvNull;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
            if (v6_1 != null) {
                v0_0 = jo3.tvSelect;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p8));
                if (v7_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p8), v4_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p8), v6_1, v7_1);
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding v2_1 = p2.inflate(ap3.activity_consumption_details, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRoot()
    {
        return this.rootView;
    }
}
