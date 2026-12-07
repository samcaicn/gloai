package com.yunke.helper.ui.databinding;
public final class ItemAnswerLabelCardBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clItem;
    public final android.widget.ImageView ivDelete;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.EditText tvAdd;
    public final android.widget.TextView tvName;

    private ItemAnswerLabelCardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.EditText p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clItem = p2;
        this.ivDelete = p3;
        this.tvAdd = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362433;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362433));
        if (v4_1 != null) {
            v0_0 = 2131363534;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363534));
            if (v5_0 != null) {
                v0_0 = 2131364967;
                android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131364967));
                if (v6_1 != null) {
                    v0_0 = 2131365595;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365595));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding v2_1 = p2.inflate(2131559554, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAnswerLabelCardBinding.bind(v2_1);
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
