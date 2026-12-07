package com.yunke.material.databinding;
public final class ItemMaterialLableFlowCardBinding implements androidx.viewbinding.ViewBinding {
    private final android.widget.CheckedTextView rootView;
    public final android.widget.CheckedTextView tvName;

    private ItemMaterialLableFlowCardBinding(android.widget.CheckedTextView p1, android.widget.CheckedTextView p2)
    {
        this.rootView = p1;
        this.tvName = p2;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialLableFlowCardBinding bind(android.view.View p1)
    {
        if (p1 == null) {
            throw new NullPointerException("rootView");
        } else {
            return new com.yunke.material.databinding.ItemMaterialLableFlowCardBinding(((android.widget.CheckedTextView) p1), ((android.widget.CheckedTextView) p1));
        }
    }

    public static com.yunke.material.databinding.ItemMaterialLableFlowCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialLableFlowCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialLableFlowCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialLableFlowCardBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_lable_flow_card, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialLableFlowCardBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.CheckedTextView getRoot()
    {
        return this.rootView;
    }
}
