package com.yunke.material.databinding;
public final class ItemIndividualMaterialVideoProviderBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final android.widget.ImageView imageVideo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemIndividualMaterialVideoProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.imageVideo = p3;
        return;
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding bind(android.view.View p3)
    {
        com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding v0_0 = com.yunke.material.R$id.checkbox;
        String v1_2 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.material.R$id.image_video;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, v0_0));
            if (v2_1 != null) {
                return new com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_individual_material_video_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemIndividualMaterialVideoProviderBinding.bind(v2_1);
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
