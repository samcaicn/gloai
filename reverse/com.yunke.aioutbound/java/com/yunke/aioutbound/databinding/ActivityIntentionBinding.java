package com.yunke.aioutbound.databinding;
public final class ActivityIntentionBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;
    public final android.widget.TextView tvNull;

    private ActivityIntentionBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.scwang.smart.refresh.layout.SmartRefreshLayout p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.refreshLayout = p3;
        this.tvNull = p4;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityIntentionBinding bind(android.view.View p4)
    {
        int v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p4));
        if (v1_1 != null) {
            int v2 = jo3.tvNull;
            android.widget.TextView v3_0 = ((android.widget.TextView) ww4.a(v2, p4));
            if (v3_0 == null) {
                v0_0 = v2;
            } else {
                return new com.yunke.aioutbound.databinding.ActivityIntentionBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p4), v1_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p4), v3_0);
            }
        }
        mv4.b("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityIntentionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityIntentionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityIntentionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityIntentionBinding v2_1 = p2.inflate(ap3.activity_intention, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityIntentionBinding.bind(v2_1);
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
