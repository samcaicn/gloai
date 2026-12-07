package com.yunke.aioutbound.databinding;
public final class ActivityKnowledgeBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btUpload;
    public final com.yunke.aioutbound.databinding.ViewNullBinding clNullLayout;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;
    public final android.widget.TextView tvTips;

    private ActivityKnowledgeBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, android.widget.Button p2, com.yunke.aioutbound.databinding.ViewNullBinding p3, com.yunke.lib_common.view.ClassicsTextFooter p4, androidx.recyclerview.widget.RecyclerView p5, com.scwang.smart.refresh.layout.SmartRefreshLayout p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btUpload = p2;
        this.clNullLayout = p3;
        this.footerView = p4;
        this.recyclerView = p5;
        this.refreshLayout = p6;
        this.tvTips = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityKnowledgeBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btUpload;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.clNullLayout;
            android.view.View v1_4 = ww4.a(v0_0, p10);
            if (v1_4 != null) {
                com.yunke.aioutbound.databinding.ViewNullBinding v5 = com.yunke.aioutbound.databinding.ViewNullBinding.bind(v1_4);
                v0_0 = jo3.footerView;
                com.yunke.lib_common.view.ClassicsTextFooter v6_1 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTips;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v9_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityKnowledgeBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p10), v4_1, v5, v6_1, v7_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p10), v9_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityKnowledgeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityKnowledgeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityKnowledgeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityKnowledgeBinding v2_1 = p2.inflate(ap3.activity_knowledge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityKnowledgeBinding.bind(v2_1);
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
