package com.yunke.aioutbound.databinding;
public final class ActivityCompanyKnowledgeBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewNullBinding clNullLayout;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;

    private ActivityCompanyKnowledgeBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, com.yunke.aioutbound.databinding.ViewNullBinding p2, com.yunke.lib_common.view.ClassicsTextFooter p3, androidx.recyclerview.widget.RecyclerView p4, com.scwang.smart.refresh.layout.SmartRefreshLayout p5)
    {
        this.rootView = p1;
        this.clNullLayout = p2;
        this.footerView = p3;
        this.recyclerView = p4;
        this.refreshLayout = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.clNullLayout;
        android.view.View v1_1 = ww4.a(v0_0, p8);
        if (v1_1 != null) {
            com.yunke.aioutbound.databinding.ViewNullBinding v4 = com.yunke.aioutbound.databinding.ViewNullBinding.bind(v1_1);
            v0_0 = jo3.footerView;
            com.yunke.lib_common.view.ClassicsTextFooter v5_0 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p8));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p8), v4, v5_0, v6_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p8));
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding v2_1 = p2.inflate(ap3.activity_company_knowledge, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCompanyKnowledgeBinding.bind(v2_1);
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
