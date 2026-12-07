package com.yunke.material.databinding;
public final class ItemMaterialLabelsFlowBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clFlow;
    public final androidx.constraintlayout.widget.ConstraintLayout clRv;
    public final com.zhy.view.flowlayout.TagFlowLayout glLable;
    public final android.widget.ImageView iv;
    public final android.widget.ImageView ivArrow;
    public final androidx.recyclerview.widget.RecyclerView labelRv;
    public final androidx.constraintlayout.widget.ConstraintLayout llCollsp;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvTitle;
    public final android.view.View vFade;

    private ItemMaterialLabelsFlowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.zhy.view.flowlayout.TagFlowLayout p4, android.widget.ImageView p5, android.widget.ImageView p6, androidx.recyclerview.widget.RecyclerView p7, androidx.constraintlayout.widget.ConstraintLayout p8, android.widget.TextView p9, android.view.View p10)
    {
        this.rootView = p1;
        this.clFlow = p2;
        this.clRv = p3;
        this.glLable = p4;
        this.iv = p5;
        this.ivArrow = p6;
        this.labelRv = p7;
        this.llCollsp = p8;
        this.tvTitle = p9;
        this.vFade = p10;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialLabelsFlowBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.material.R$id.cl_flow;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.cl_rv;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.gl_lable;
                com.zhy.view.flowlayout.TagFlowLayout v6_1 = ((com.zhy.view.flowlayout.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.iv;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.iv_arrow;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.label_rv;
                            androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.material.R$id.ll_collsp;
                                androidx.constraintlayout.widget.ConstraintLayout v10_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.material.R$id.tv_title;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.material.R$id.v_fade;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                                        if (v12 != null) {
                                            return new com.yunke.material.databinding.ItemMaterialLabelsFlowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemMaterialLabelsFlowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialLabelsFlowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialLabelsFlowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialLabelsFlowBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_labels_flow, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialLabelsFlowBinding.bind(v2_1);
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
