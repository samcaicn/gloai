package com.yunke.helper.ui.databinding;
public final class ItemChooseAiNumericalEmployeesBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkboxWxyy;
    public final androidx.constraintlayout.widget.ConstraintLayout clWxyy;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivWxyy;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvWxyy;

    private ItemChooseAiNumericalEmployeesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, android.widget.ImageView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.checkboxWxyy = p2;
        this.clWxyy = p3;
        this.item = p4;
        this.ivWxyy = p5;
        this.tvContent = p6;
        this.tvWxyy = p7;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding bind(android.view.View p10)
    {
        int v0_0 = 2131362080;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362080));
        if (v4_1 != null) {
            v0_0 = 2131362780;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131362780));
            if (v5_0 != null) {
                v0_0 = 2131363851;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363851));
                if (v7_1 != null) {
                    v0_0 = 2131365207;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365207));
                    if (v8_1 != null) {
                        v0_0 = 2131366203;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366203));
                        if (v9_1 != null) {
                            return new com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p10), v7_1, v8_1, v9_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding v2_1 = p2.inflate(2131559568, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemChooseAiNumericalEmployeesBinding.bind(v2_1);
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
