package com.yunke.helper.ui.databinding;
public final class ItemAiNumbericalEmployeesReplyBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clReplyAllContent;
    public final android.widget.ImageView ivChooseLogo;
    public final android.widget.ImageView ivChooseType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemAiNumbericalEmployeesReplyBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clReplyAllContent = p2;
        this.ivChooseLogo = p3;
        this.ivChooseType = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding bind(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding v0_0 = 2131363481;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131363481));
        if (v3_1 != null) {
            v0_0 = 2131363487;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131363487));
            if (v4_1 != null) {
                v0_0 = 2131365595;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, 2131365595));
                if (v5_1 != null) {
                    return new com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding(((androidx.constraintlayout.widget.ConstraintLayout) p6), ((androidx.constraintlayout.widget.ConstraintLayout) p6), v3_1, v4_1, v5_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding v2_1 = p2.inflate(2131559537, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiNumbericalEmployeesReplyBinding.bind(v2_1);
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
