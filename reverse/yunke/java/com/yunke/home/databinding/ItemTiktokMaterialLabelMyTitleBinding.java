package com.yunke.home.databinding;
public final class ItemTiktokMaterialLabelMyTitleBinding implements androidx.viewbinding.ViewBinding {
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEdit;
    public final android.widget.TextView tvMessage;
    public final android.widget.TextView tvMyText;

    private ItemTiktokMaterialLabelMyTitleBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4)
    {
        this.rootView = p1;
        this.tvEdit = p2;
        this.tvMessage = p3;
        this.tvMyText = p4;
        return;
    }

    public static com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding bind(android.view.View p4)
    {
        com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding v0_0 = com.yunke.home.R$id.tv_edit;
        String v1_2 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.home.R$id.tv_message;
            android.widget.TextView v2_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_my_text;
                android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_tiktok_material_label_my_title, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding.bind(v2_1);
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
