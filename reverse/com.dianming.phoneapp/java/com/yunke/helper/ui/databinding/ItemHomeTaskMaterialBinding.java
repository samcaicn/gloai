package com.yunke.helper.ui.databinding;
public final class ItemHomeTaskMaterialBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivMb;
    public final android.widget.LinearLayout newsGroup;
    private final com.lihang.ShadowLayout rootView;
    public final android.widget.TextView tvNewsCount;

    private ItemHomeTaskMaterialBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.LinearLayout p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.ivMb = p3;
        this.newsGroup = p4;
        this.tvNewsCount = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362703;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362703));
        if (v4_1 != null) {
            v0_0 = 2131363634;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363634));
            if (v5_0 != null) {
                v0_0 = 2131364175;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364175));
                if (v6_1 != null) {
                    v0_0 = 2131365604;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365604));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding(((com.lihang.ShadowLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding v2_1 = p2.inflate(2131559618, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomeTaskMaterialBinding.bind(v2_1);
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
