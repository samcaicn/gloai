package com.yunke.material.databinding;
public final class ActivityMarketingMaterialSearchBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.EditText etSearch;
    public final android.widget.ImageView ivLeft;
    public final android.view.View line;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterial;
    public final com.yunke.view.PTRefresh srlArticle;
    public final android.widget.TextView tvSearch;
    public final androidx.constraintlayout.widget.ConstraintLayout uiRelativeLayout;

    private ActivityMarketingMaterialSearchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.EditText p2, android.widget.ImageView p3, android.view.View p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.PTRefresh p6, android.widget.TextView p7, androidx.constraintlayout.widget.ConstraintLayout p8)
    {
        this.rootView = p1;
        this.etSearch = p2;
        this.ivLeft = p3;
        this.line = p4;
        this.rvMaterial = p5;
        this.srlArticle = p6;
        this.tvSearch = p7;
        this.uiRelativeLayout = p8;
        return;
    }

    public static com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.material.R$id.et_search;
        android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.iv_left;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.line;
                android.view.View v6 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                if (v6 != null) {
                    v0_0 = com.yunke.material.R$id.rv_material;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.srl_article;
                        com.yunke.view.PTRefresh v8_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.tv_search;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.material.R$id.ui_RelativeLayout;
                                androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding v2_1 = p2.inflate(com.yunke.material.R$layout.activity_marketing_material_search, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding.bind(v2_1);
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
