package com.yunke.aioutbound.databinding;
public final class ActivityScriptGroupBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btClear;
    public final com.yunke.aioutbound.databinding.ViewNullBinding clNullLayout;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;

    private ActivityScriptGroupBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, android.widget.Button p2, com.yunke.aioutbound.databinding.ViewNullBinding p3, androidx.recyclerview.widget.RecyclerView p4, com.scwang.smart.refresh.layout.SmartRefreshLayout p5)
    {
        this.rootView = p1;
        this.btClear = p2;
        this.clNullLayout = p3;
        this.recyclerView = p4;
        this.refreshLayout = p5;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptGroupBinding bind(android.view.View p8)
    {
        int v0_0 = jo3.btClear;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p8));
        if (v4_1 != null) {
            v0_0 = jo3.clNullLayout;
            android.view.View v1_2 = ww4.a(v0_0, p8);
            if (v1_2 != null) {
                com.yunke.aioutbound.databinding.ViewNullBinding v5 = com.yunke.aioutbound.databinding.ViewNullBinding.bind(v1_2);
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p8));
                if (v6_1 != null) {
                    return new com.yunke.aioutbound.databinding.ActivityScriptGroupBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p8), v4_1, v5, v6_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p8));
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityScriptGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityScriptGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityScriptGroupBinding v2_1 = p2.inflate(ap3.activity_script_group, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityScriptGroupBinding.bind(v2_1);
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
