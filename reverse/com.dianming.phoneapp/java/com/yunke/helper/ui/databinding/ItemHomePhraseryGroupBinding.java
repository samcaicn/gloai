package com.yunke.helper.ui.databinding;
public final class ItemHomePhraseryGroupBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivStatus;
    public final android.widget.LinearLayout newsGroup;
    private final com.lihang.ShadowLayout rootView;

    private ItemHomePhraseryGroupBinding(com.lihang.ShadowLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.LinearLayout p4)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.ivStatus = p3;
        this.newsGroup = p4;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding bind(android.view.View p4)
    {
        com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding v0_0 = 2131362703;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131362703));
        if (v1_2 != null) {
            v0_0 = 2131363770;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131363770));
            if (v2_1 != null) {
                v0_0 = 2131364175;
                android.widget.LinearLayout v3_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, 2131364175));
                if (v3_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding(((com.lihang.ShadowLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding v2_1 = p2.inflate(2131559612, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemHomePhraseryGroupBinding.bind(v2_1);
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
