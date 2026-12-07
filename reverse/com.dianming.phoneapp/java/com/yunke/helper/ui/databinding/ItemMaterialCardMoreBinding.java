package com.yunke.helper.ui.databinding;
public final class ItemMaterialCardMoreBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clDelete;
    public final android.widget.ImageView ivDelete;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemMaterialCardMoreBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3)
    {
        this.rootView = p1;
        this.clDelete = p2;
        this.ivDelete = p3;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding bind(android.view.View p3)
    {
        com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding v0_0 = 2131362348;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131362348));
        if (v1_2 != null) {
            v0_0 = 2131363534;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p3, 2131363534));
            if (v2_1 != null) {
                return new com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding(((androidx.constraintlayout.widget.ConstraintLayout) p3), v1_2, v2_1);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p3.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding v2_1 = p2.inflate(2131559646, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialCardMoreBinding.bind(v2_1);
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
