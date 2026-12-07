package com.yunke.helper.ui.databinding;
public final class ItemHomeMaterialNewsGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clShareBottom;
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.LinearLayout newsGroup;
    private final com.lihang.ShadowLayout rootView;

    private ItemHomeMaterialNewsGroupBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.LinearLayout p4)
    {
        this.rootView = p1;
        this.clShareBottom = p2;
        this.clTitle = p3;
        this.newsGroup = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding v0_0 = 2131362621;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362621));
        if (v1_2 != null) {
            v0_0 = 2131362703;
            androidx.constraintlayout.widget.ConstraintLayout v2_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362703));
            if (v2_1 != null) {
                v0_0 = 2131364175;
                android.widget.LinearLayout v3_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364175));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding(((com.lihang.ShadowLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding v2_1 = p2.inflate(2131559609, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeMaterialNewsGroupBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public com.lihang.ShadowLayout getRoot()
    {
        return this.rootView;
    }
}
