package com.yunke.helper.ui.databinding;
public final class ItemMaterialNewsFileRightBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout item;
    public final android.widget.ImageView ivFile;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvFileName;

    private ItemMaterialNewsFileRightBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivFile = p3;
        this.ivHead = p4;
        this.ivType = p5;
        this.tvFileName = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding bind(android.view.View p9)
    {
        int v0_0 = 2131363389;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363389));
        if (v4_1 != null) {
            v0_0 = 2131363549;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363549));
            if (v5_0 != null) {
                v0_0 = 2131363571;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363571));
                if (v6_1 != null) {
                    v0_0 = 2131363816;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363816));
                    if (v7_1 != null) {
                        v0_0 = 2131365328;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365328));
                        if (v8_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding v2_1 = p2.inflate(2131559665, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialNewsFileRightBinding.bind(v2_1);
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
