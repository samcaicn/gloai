package com.yunke.material.databinding;
public final class ActivityMyMaterialListBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvMaterial;
    public final com.yunke.view.PTRefresh srlArticle;
    public final com.yunke.view.TitlebarUI titleBar;

    private ActivityMyMaterialListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, com.yunke.view.PTRefresh p3, com.yunke.view.TitlebarUI p4)
    {
        this.rootView = p1;
        this.rvMaterial = p2;
        this.srlArticle = p3;
        this.titleBar = p4;
        return;
    }

    public static com.yunke.material.databinding.ActivityMyMaterialListBinding bind(android.view.View p4)
    {
        com.yunke.material.databinding.ActivityMyMaterialListBinding v0_0 = com.yunke.material.R$id.rv_material;
        String v1_2 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.material.R$id.srl_article;
            com.yunke.view.PTRefresh v2_1 = ((com.yunke.view.PTRefresh) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.material.R$id.title_bar;
                com.yunke.view.TitlebarUI v3_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.material.databinding.ActivityMyMaterialListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ActivityMyMaterialListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ActivityMyMaterialListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ActivityMyMaterialListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ActivityMyMaterialListBinding v2_1 = p2.inflate(com.yunke.material.R$layout.activity_my_material_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ActivityMyMaterialListBinding.bind(v2_1);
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
