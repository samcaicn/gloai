package com.yunke.aioutbound.databinding;
public final class ActivitySelectCustomerBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomLayout;
    public final android.widget.Button btImport;
    public final android.widget.CheckBox cbSelect;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCount;

    private ActivitySelectCustomerBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.Button p3, android.widget.CheckBox p4, androidx.recyclerview.widget.RecyclerView p5, com.scwang.smart.refresh.layout.SmartRefreshLayout p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.bottomLayout = p2;
        this.btImport = p3;
        this.cbSelect = p4;
        this.recyclerView = p5;
        this.refreshLayout = p6;
        this.tvCount = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.bottomLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.btImport;
            android.widget.Button v5_0 = ((android.widget.Button) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.cbSelect;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.recyclerView;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.refreshLayout;
                        com.scwang.smart.refresh.layout.SmartRefreshLayout v8_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvCount;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding v2_1 = p2.inflate(ap3.activity_select_customer, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySelectCustomerBinding.bind(v2_1);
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
