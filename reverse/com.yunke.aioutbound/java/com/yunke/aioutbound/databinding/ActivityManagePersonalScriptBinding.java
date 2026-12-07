package com.yunke.aioutbound.databinding;
public final class ActivityManagePersonalScriptBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout bottomLayout;
    public final android.widget.TextView btDelete;
    public final android.widget.CheckBox cbSelect;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCount;
    public final android.widget.TextView tvNull;

    private ActivityManagePersonalScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.CheckBox p4, com.yunke.lib_common.view.ClassicsTextFooter p5, androidx.recyclerview.widget.RecyclerView p6, com.scwang.smart.refresh.layout.SmartRefreshLayout p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.bottomLayout = p2;
        this.btDelete = p3;
        this.cbSelect = p4;
        this.footerView = p5;
        this.recyclerView = p6;
        this.refreshLayout = p7;
        this.tvCount = p8;
        this.tvNull = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.bottomLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.btDelete;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.cbSelect;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.footerView;
                    com.yunke.lib_common.view.ClassicsTextFooter v7_1 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p12));
                    if (v7_1 != null) {
                        v0_0 = jo3.recyclerView;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.refreshLayout;
                            com.scwang.smart.refresh.layout.SmartRefreshLayout v9_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvCount;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvNull;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding v2_1 = p2.inflate(ap3.activity_manage_personal_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityManagePersonalScriptBinding.bind(v2_1);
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
