package com.yunke.helper.ui.databinding;
public final class ItemAiNumericalEmployeesBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clOpenOrClosedType;
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivAllBg;
    public final android.widget.ImageView ivChoose;
    public final com.yunke.common.widget.CircleImageView ivHead;
    public final android.widget.ImageView ivHeadBg;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView slSetting;
    public final android.widget.TextView tvContent;
    public final android.widget.TextView tvName;

    private ItemAiNumericalEmployeesBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, com.yunke.common.widget.CircleImageView p6, android.widget.ImageView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.clOpenOrClosedType = p2;
        this.item = p3;
        this.ivAllBg = p4;
        this.ivChoose = p5;
        this.ivHead = p6;
        this.ivHeadBg = p7;
        this.slSetting = p8;
        this.tvContent = p9;
        this.tvName = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362531;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362531));
        if (v4_1 != null) {
            v0_0 = 2131363443;
            android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363443));
            if (v6_1 != null) {
                v0_0 = 2131363479;
                android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363479));
                if (v7_1 != null) {
                    v0_0 = 2131363571;
                    com.yunke.common.widget.CircleImageView v8_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363571));
                    if (v8_1 != null) {
                        v0_0 = 2131363572;
                        android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363572));
                        if (v9_1 != null) {
                            v0_0 = 2131364642;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364642));
                            if (v10_1 != null) {
                                v0_0 = 2131365207;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365207));
                                if (v11_1 != null) {
                                    v0_0 = 2131365595;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365595));
                                    if (v12_1 != null) {
                                        return new com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p13), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding v2_1 = p2.inflate(2131559540, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesBinding.bind(v2_1);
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
