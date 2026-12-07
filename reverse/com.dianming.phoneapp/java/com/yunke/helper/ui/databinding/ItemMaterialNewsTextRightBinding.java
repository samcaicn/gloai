package com.yunke.helper.ui.databinding;
public final class ItemMaterialNewsTextRightBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTextBase;
    public final android.widget.LinearLayout item;
    public final android.widget.ImageView ivHead;
    public final android.widget.ImageView ivType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvNewsText;

    private ItemMaterialNewsTextRightBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clTextBase = p2;
        this.item = p3;
        this.ivHead = p4;
        this.ivType = p5;
        this.tvNewsText = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding bind(android.view.View p7)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding v0_0 = 2131363389;
        android.widget.LinearLayout v3_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363389));
        if (v3_1 != null) {
            v0_0 = 2131363571;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363571));
            if (v4_1 != null) {
                v0_0 = 2131363816;
                android.widget.ImageView v5_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131363816));
                if (v5_1 != null) {
                    v0_0 = 2131365606;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p7, 2131365606));
                    if (v6_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding(((androidx.constraintlayout.widget.ConstraintLayout) p7), ((androidx.constraintlayout.widget.ConstraintLayout) p7), v3_1, v4_1, v5_1, v6_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p7.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding v2_1 = p2.inflate(2131559669, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemMaterialNewsTextRightBinding.bind(v2_1);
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
