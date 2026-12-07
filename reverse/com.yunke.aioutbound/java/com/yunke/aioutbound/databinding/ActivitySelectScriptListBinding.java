package com.yunke.aioutbound.databinding;
public final class ActivitySelectScriptListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btCreateScript;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;

    private ActivitySelectScriptListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, com.yunke.lib_common.view.ClassicsTextFooter p3, androidx.recyclerview.widget.RecyclerView p4, com.scwang.smart.refresh.layout.SmartRefreshLayout p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.btCreateScript = p2;
        this.footerView = p3;
        this.recyclerView = p4;
        this.refreshLayout = p5;
        this.tvTitle = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.btCreateScript;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.footerView;
            com.yunke.lib_common.view.ClassicsTextFooter v5_0 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.refreshLayout;
                    com.scwang.smart.refresh.layout.SmartRefreshLayout v7_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvTitle;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding v2_1 = p2.inflate(ap3.activity_select_script_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySelectScriptListBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
