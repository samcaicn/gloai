package com.yunke.material.databinding;
public final class FragmentIndividualMaterialBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout all;
    public final android.widget.TextView cancel;
    public final android.widget.CheckBox checkbox;
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    public final android.widget.TextView delete;
    public final androidx.constraintlayout.widget.ConstraintLayout moreDown;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterial;
    public final com.yunke.view.PTRefresh srlArticle;

    private FragmentIndividualMaterialBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.CheckBox p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.TextView p6, androidx.constraintlayout.widget.ConstraintLayout p7, androidx.recyclerview.widget.RecyclerView p8, com.yunke.view.PTRefresh p9)
    {
        this.rootView = p1;
        this.all = p2;
        this.cancel = p3;
        this.checkbox = p4;
        this.clLabel = p5;
        this.delete = p6;
        this.moreDown = p7;
        this.rvMaterial = p8;
        this.srlArticle = p9;
        return;
    }

    public static com.yunke.material.databinding.FragmentIndividualMaterialBinding bind(android.view.View p12)
    {
        int v0_0 = com.yunke.material.R$id.all;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.cancel;
            android.widget.TextView v5_0 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.checkbox;
                android.widget.CheckBox v6_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.cl_label;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.delete;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.material.R$id.more_down;
                            androidx.constraintlayout.widget.ConstraintLayout v9_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.material.R$id.rv_material;
                                androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.material.R$id.srl_article;
                                    com.yunke.view.PTRefresh v11_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p12, v0_0));
                                    if (v11_1 != null) {
                                        return new com.yunke.material.databinding.FragmentIndividualMaterialBinding(((androidx.constraintlayout.widget.ConstraintLayout) p12), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p12.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.FragmentIndividualMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.FragmentIndividualMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.FragmentIndividualMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.FragmentIndividualMaterialBinding v2_1 = p2.inflate(com.yunke.material.R$layout.fragment_individual_material, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.FragmentIndividualMaterialBinding.bind(v2_1);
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
