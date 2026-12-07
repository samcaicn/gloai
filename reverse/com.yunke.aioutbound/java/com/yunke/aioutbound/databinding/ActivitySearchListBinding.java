package com.yunke.aioutbound.databinding;
public final class ActivitySearchListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomLayout;
    public final android.widget.Button btCancel;
    public final android.widget.CheckBox cbSelect;
    public final android.widget.EditText etSearch;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.FrameLayout searchView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvNull;

    private ActivitySearchListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.Button p3, android.widget.CheckBox p4, android.widget.EditText p5, com.yunke.lib_common.view.ClassicsTextFooter p6, androidx.recyclerview.widget.RecyclerView p7, com.scwang.smart.refresh.layout.SmartRefreshLayout p8, android.widget.FrameLayout p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.bottomLayout = p2;
        this.btCancel = p3;
        this.cbSelect = p4;
        this.etSearch = p5;
        this.footerView = p6;
        this.recyclerView = p7;
        this.refreshLayout = p8;
        this.searchView = p9;
        this.tvCount = p10;
        this.tvNull = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySearchListBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.bottomLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.btCancel;
            android.widget.Button v5_0 = ((android.widget.Button) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.cbSelect;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.etSearch;
                    android.widget.EditText v7_1 = ((android.widget.EditText) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.footerView;
                        com.yunke.lib_common.view.ClassicsTextFooter v8_1 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.recyclerView;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p14));
                            if (v9_1 != null) {
                                v0_0 = jo3.refreshLayout;
                                com.scwang.smart.refresh.layout.SmartRefreshLayout v10_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p14));
                                if (v10_1 != null) {
                                    v0_0 = jo3.searchView;
                                    android.widget.FrameLayout v11_1 = ((android.widget.FrameLayout) ww4.a(v0_0, p14));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.tvCount;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvNull;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                            if (v13_1 != null) {
                                                return new com.yunke.aioutbound.databinding.ActivitySearchListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySearchListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySearchListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySearchListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySearchListBinding v2_1 = p2.inflate(ap3.activity_search_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySearchListBinding.bind(v2_1);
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
