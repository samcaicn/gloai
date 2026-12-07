package com.yunke.aioutbound.databinding;
public final class FragmentTaskListBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.aioutbound.databinding.ViewNullBinding clNullLayout;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final android.widget.ImageButton ibAddTask;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final com.scwang.smart.refresh.layout.SmartRefreshLayout rootView;
    public final com.yunke.aioutbound.databinding.ViewStatisticsBinding statisticsView;
    public final androidx.constraintlayout.widget.ConstraintLayout tabLayout;
    public final android.widget.TextView tvAll;
    public final android.widget.TextView tvTime;
    public final android.widget.TextView tvTips;
    public final android.widget.TextView tvTitle;

    private FragmentTaskListBinding(com.scwang.smart.refresh.layout.SmartRefreshLayout p1, com.yunke.aioutbound.databinding.ViewNullBinding p2, com.yunke.lib_common.view.ClassicsTextFooter p3, android.widget.ImageButton p4, androidx.recyclerview.widget.RecyclerView p5, com.scwang.smart.refresh.layout.SmartRefreshLayout p6, com.yunke.aioutbound.databinding.ViewStatisticsBinding p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.clNullLayout = p2;
        this.footerView = p3;
        this.ibAddTask = p4;
        this.recyclerView = p5;
        this.refreshLayout = p6;
        this.statisticsView = p7;
        this.tabLayout = p8;
        this.tvAll = p9;
        this.tvTime = p10;
        this.tvTips = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentTaskListBinding bind(android.view.View p15)
    {
        int v0_0 = jo3.clNullLayout;
        android.view.View v1_1 = ww4.a(v0_0, p15);
        if (v1_1 != null) {
            com.yunke.aioutbound.databinding.ViewNullBinding v4 = com.yunke.aioutbound.databinding.ViewNullBinding.bind(v1_1);
            v0_0 = jo3.footerView;
            com.yunke.lib_common.view.ClassicsTextFooter v5_0 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p15));
            if (v5_0 != null) {
                v0_0 = jo3.ibAddTask;
                android.widget.ImageButton v6_1 = ((android.widget.ImageButton) ww4.a(v0_0, p15));
                if (v6_1 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p15));
                    if (v7_1 != null) {
                        v0_0 = jo3.statisticsView;
                        android.view.View v1_3 = ww4.a(v0_0, p15);
                        if (v1_3 != null) {
                            com.yunke.aioutbound.databinding.ViewStatisticsBinding v9 = com.yunke.aioutbound.databinding.ViewStatisticsBinding.bind(v1_3);
                            v0_0 = jo3.tabLayout;
                            androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p15));
                            if (v10_1 != null) {
                                v0_0 = jo3.tvAll;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tvTime;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                    if (v12_1 != null) {
                                        v0_0 = jo3.tvTips;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                        if (v13_1 != null) {
                                            v0_0 = jo3.tvTitle;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) ww4.a(v0_0, p15));
                                            if (v14_1 != null) {
                                                return new com.yunke.aioutbound.databinding.FragmentTaskListBinding(((com.scwang.smart.refresh.layout.SmartRefreshLayout) p15), v4, v5_0, v6_1, v7_1, ((com.scwang.smart.refresh.layout.SmartRefreshLayout) p15), v9, v10_1, v11_1, v12_1, v13_1, v14_1);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentTaskListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentTaskListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentTaskListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentTaskListBinding v2_1 = p2.inflate(ap3.fragment_task_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentTaskListBinding.bind(v2_1);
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
