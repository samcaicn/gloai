package com.yunke.material.databinding;
public final class ActivityIndividualMaterialSearchBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final androidx.constraintlayout.widget.ConstraintLayout clType;
    public final android.widget.EditText etSearch;
    public final android.widget.ImageView ivCancel;
    public final androidx.constraintlayout.widget.ConstraintLayout rlBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterial;
    public final com.yunke.view.PTRefresh srlArticle;
    public final android.widget.TextView tvSearch;
    public final android.widget.TextView tvText;
    public final android.widget.TextView tvTypeFile;
    public final android.widget.TextView tvTypeLink;
    public final android.widget.TextView tvTypeText;
    public final android.view.View viewLine;
    public final android.view.View viewLine2;
    public final android.view.View viewLine3;

    private ActivityIndividualMaterialSearchBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.EditText p4, android.widget.ImageView p5, androidx.constraintlayout.widget.ConstraintLayout p6, androidx.recyclerview.widget.RecyclerView p7, com.yunke.view.PTRefresh p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.view.View p14, android.view.View p15, android.view.View p16)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.clType = p3;
        this.etSearch = p4;
        this.ivCancel = p5;
        this.rlBack = p6;
        this.rvMaterial = p7;
        this.srlArticle = p8;
        this.tvSearch = p9;
        this.tvText = p10;
        this.tvTypeFile = p11;
        this.tvTypeLink = p12;
        this.tvTypeText = p13;
        this.viewLine = p14;
        this.viewLine2 = p15;
        this.viewLine3 = p16;
        return;
    }

    public static com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding bind(android.view.View p20)
    {
        int v1_0 = com.yunke.material.R$id.cl_title;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
        if (v5_1 != null) {
            v1_0 = com.yunke.material.R$id.cl_type;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
            if (v6_1 != null) {
                v1_0 = com.yunke.material.R$id.et_search;
                android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                if (v7_1 != null) {
                    v1_0 = com.yunke.material.R$id.iv_cancel;
                    android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                    if (v8_1 != null) {
                        v1_0 = com.yunke.material.R$id.rl_back;
                        androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                        if (v9_1 != null) {
                            v1_0 = com.yunke.material.R$id.rv_material;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                            if (v10_1 != null) {
                                v1_0 = com.yunke.material.R$id.srl_article;
                                com.yunke.view.PTRefresh v11_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                if (v11_1 != null) {
                                    v1_0 = com.yunke.material.R$id.tv_search;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                    if (v12_1 != null) {
                                        v1_0 = com.yunke.material.R$id.tv_text;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                        if (v13_1 != null) {
                                            v1_0 = com.yunke.material.R$id.tv_type_file;
                                            android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                            if (v14_1 != null) {
                                                v1_0 = com.yunke.material.R$id.tv_type_link;
                                                android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                if (v15_1 != null) {
                                                    v1_0 = com.yunke.material.R$id.tv_type_text;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0));
                                                    if (v16_1 != null) {
                                                        v1_0 = com.yunke.material.R$id.view_line;
                                                        android.view.View v17 = androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0);
                                                        if (v17 != null) {
                                                            v1_0 = com.yunke.material.R$id.view_line2;
                                                            android.view.View v18 = androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0);
                                                            if (v18 != null) {
                                                                v1_0 = com.yunke.material.R$id.view_line3;
                                                                android.view.View v19 = androidx.viewbinding.ViewBindings.findChildViewById(p20, v1_0);
                                                                if (v19 != null) {
                                                                    return new com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding(((androidx.constraintlayout.widget.ConstraintLayout) p20), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17, v18, v19);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p20.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v2_1 = p2.inflate(com.yunke.material.R$layout.activity_individual_material_search, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding.bind(v2_1);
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
