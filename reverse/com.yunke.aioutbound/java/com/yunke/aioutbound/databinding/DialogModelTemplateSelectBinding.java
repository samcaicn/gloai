package com.yunke.aioutbound.databinding;
public final class DialogModelTemplateSelectBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btConfirm;
    public final androidx.constraintlayout.widget.ConstraintLayout contentLayout;
    public final com.yunke.lib_common.view.ClassicsTextFooter footerView;
    public final android.view.View lineView;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    public final com.scwang.smart.refresh.layout.SmartRefreshLayout refreshLayout;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.constraintlayout.widget.ConstraintLayout topLayout;
    public final android.widget.TextView tvTitle;

    private DialogModelTemplateSelectBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.lib_common.view.ClassicsTextFooter p4, android.view.View p5, androidx.recyclerview.widget.RecyclerView p6, com.scwang.smart.refresh.layout.SmartRefreshLayout p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.btConfirm = p2;
        this.contentLayout = p3;
        this.footerView = p4;
        this.lineView = p5;
        this.recyclerView = p6;
        this.refreshLayout = p7;
        this.topLayout = p8;
        this.tvTitle = p9;
        return;
    }

    public static com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding bind(android.view.View p12)
    {
        int v0_0 = jo3.btConfirm;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p12));
        if (v4_1 != null) {
            v0_0 = jo3.contentLayout;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
            if (v5_0 != null) {
                v0_0 = jo3.footerView;
                com.yunke.lib_common.view.ClassicsTextFooter v6_1 = ((com.yunke.lib_common.view.ClassicsTextFooter) ww4.a(v0_0, p12));
                if (v6_1 != null) {
                    v0_0 = jo3.lineView;
                    android.view.View v7 = ww4.a(v0_0, p12);
                    if (v7 != null) {
                        v0_0 = jo3.recyclerView;
                        androidx.recyclerview.widget.RecyclerView v8_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p12));
                        if (v8_1 != null) {
                            v0_0 = jo3.refreshLayout;
                            com.scwang.smart.refresh.layout.SmartRefreshLayout v9_1 = ((com.scwang.smart.refresh.layout.SmartRefreshLayout) ww4.a(v0_0, p12));
                            if (v9_1 != null) {
                                v0_0 = jo3.topLayout;
                                androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p12));
                                if (v10_1 != null) {
                                    v0_0 = jo3.tvTitle;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p12));
                                    if (v11_1 != null) {
                                        return new com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7, v8_1, v9_1, v10_1, v11_1);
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

    public static com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding v2_1 = p2.inflate(ap3.dialog_model_template_select, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding.bind(v2_1);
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
