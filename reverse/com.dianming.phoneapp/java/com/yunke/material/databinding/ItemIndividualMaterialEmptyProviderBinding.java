package com.yunke.material.databinding;
public final class ItemIndividualMaterialEmptyProviderBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemIndividualMaterialEmptyProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1)
    {
        this.rootView = p1;
        return;
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p1));
        }
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_individual_material_empty_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemIndividualMaterialEmptyProviderBinding.bind(v2_1);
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
