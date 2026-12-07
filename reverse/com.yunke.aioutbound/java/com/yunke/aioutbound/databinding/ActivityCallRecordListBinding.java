package com.yunke.aioutbound.databinding;
public final class ActivityCallRecordListBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etSearch;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.ImageView searchIcon;
    public final androidx.constraintlayout.widget.ConstraintLayout searchView;
    public final android.widget.TextView tvNull;

    private ActivityCallRecordListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, androidx.recyclerview.widget.RecyclerView p3, com.scwang.smart.refresh.layout.SmartRefreshLayout p4, android.widget.ImageView p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.etSearch = p2;
        this.recyclerView = p3;
        this.refreshLayout = p4;
        this.searchIcon = p5;
        this.searchView = p6;
        this.tvNull = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityCallRecordListBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.etSearch;
        android.widget.EditText v4_1 = ((android.widget.EditText) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.refreshLayout;
                com.scwang.smart.refresh.layout.SmartRefreshLayout v6_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.search_icon;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.searchView;
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvNull;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivityCallRecordListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityCallRecordListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityCallRecordListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityCallRecordListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityCallRecordListBinding v2_1 = p2.inflate(ap3.activity_call_record_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityCallRecordListBinding.bind(v2_1);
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
