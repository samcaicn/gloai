package com.yunke.material.databinding;
public final class FragmentMarketingMaterialBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clLabel;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterial;
    public final com.yunke.view.PTRefresh srlArticle;

    private FragmentMarketingMaterialBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.recyclerview.widget.RecyclerView p3, com.yunke.view.PTRefresh p4)
    {
        this.rootView = p1;
        this.clLabel = p2;
        this.rvMaterial = p3;
        this.srlArticle = p4;
        return;
    }

    public static com.yunke.material.databinding.FragmentMarketingMaterialBinding bind(android.view.View p4)
    {
        com.yunke.material.databinding.FragmentMarketingMaterialBinding v0_0 = com.yunke.material.R$id.cl_label;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.material.R$id.rv_material;
            androidx.recyclerview.widget.RecyclerView v2_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.material.R$id.srl_article;
                com.yunke.view.PTRefresh v3_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.material.databinding.FragmentMarketingMaterialBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.FragmentMarketingMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.FragmentMarketingMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.FragmentMarketingMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.FragmentMarketingMaterialBinding v2_1 = p2.inflate(com.yunke.material.R$layout.fragment_marketing_material, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.FragmentMarketingMaterialBinding.bind(v2_1);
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
