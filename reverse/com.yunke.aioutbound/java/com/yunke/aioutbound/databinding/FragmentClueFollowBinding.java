package com.yunke.aioutbound.databinding;
public final class FragmentClueFollowBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout bottomBar;
    public final android.widget.CheckBox cbAllSelect;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCreateTask;
    public final android.widget.TextView tvNull;
    public final android.widget.TextView tvSelectedCount;

    private FragmentClueFollowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.LinearLayout p2, android.widget.CheckBox p3, androidx.recyclerview.widget.RecyclerView p4, com.scwang.smart.refresh.layout.SmartRefreshLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.bottomBar = p2;
        this.cbAllSelect = p3;
        this.recyclerView = p4;
        this.refreshLayout = p5;
        this.tvCreateTask = p6;
        this.tvNull = p7;
        this.tvSelectedCount = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentClueFollowBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.bottomBar;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.cbAllSelect;
            android.widget.CheckBox v5_0 = ((android.widget.CheckBox) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.recyclerView;
                androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.refreshLayout;
                    com.scwang.smart.refresh.layout.SmartRefreshLayout v7_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvCreateTask;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvNull;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvSelectedCount;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.FragmentClueFollowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentClueFollowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentClueFollowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentClueFollowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentClueFollowBinding v2_1 = p2.inflate(ap3.fragment_clue_follow, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentClueFollowBinding.bind(v2_1);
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
