package com.yunke.helper.ui.databinding;
public final class ItemChooseAiWorksLibBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkboxWxyy;
    public final androidx.constraintlayout.widget.ConstraintLayout clWxyy;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivLogo;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemChooseAiWorksLibBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.checkboxWxyy = p2;
        this.clWxyy = p3;
        this.item = p4;
        this.ivLogo = p5;
        this.tvName = p6;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding bind(android.view.View p9)
    {
        int v0_0 = 2131362080;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362080));
        if (v4_1 != null) {
            v0_0 = 2131362780;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131362780));
            if (v5_0 != null) {
                v0_0 = 2131363625;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131363625));
                if (v7_1 != null) {
                    v0_0 = 2131365595;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, 2131365595));
                    if (v8_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p9), v7_1, v8_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding v2_1 = p2.inflate(2131559569, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemChooseAiWorksLibBinding.bind(v2_1);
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
