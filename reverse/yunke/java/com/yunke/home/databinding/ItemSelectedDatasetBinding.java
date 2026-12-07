package com.yunke.home.databinding;
public final class ItemSelectedDatasetBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivIcon;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemSelectedDatasetBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivDelete = p3;
        this.ivIcon = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.home.databinding.ItemSelectedDatasetBinding bind(android.view.View p6)
    {
        com.yunke.home.databinding.ItemSelectedDatasetBinding v0_0 = com.yunke.home.R$id.iv_delete;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_icon;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_name;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
                if (v5_1 != null) {
                    return new com.yunke.home.databinding.ItemSelectedDatasetBinding(((androidx.constraintlayout.widget.ConstraintLayout) p6), ((androidx.constraintlayout.widget.ConstraintLayout) p6), v3_1, v4_1, v5_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemSelectedDatasetBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemSelectedDatasetBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemSelectedDatasetBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemSelectedDatasetBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_selected_dataset, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemSelectedDatasetBinding.bind(v2_1);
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
