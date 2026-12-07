package com.yunke.helper.ui.databinding;
public final class ItemAiNumericalEmployeesFileBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout item;
    public final android.widget.ImageView ivDelete;
    public final android.widget.ImageView ivFile;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvError;
    public final android.widget.TextView tvFileSize;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvNameShow;
    public final android.widget.TextView tvToLookDetails;

    private ItemAiNumericalEmployeesFileBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9)
    {
        this.rootView = p1;
        this.item = p2;
        this.ivDelete = p3;
        this.ivFile = p4;
        this.tvError = p5;
        this.tvFileSize = p6;
        this.tvName = p7;
        this.tvNameShow = p8;
        this.tvToLookDetails = p9;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding bind(android.view.View p10)
    {
        com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding v0_0 = 2131363534;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363534));
        if (v3_1 != null) {
            v0_0 = 2131363549;
            android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131363549));
            if (v4_1 != null) {
                v0_0 = 2131365318;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365318));
                if (v5_1 != null) {
                    v0_0 = 2131365329;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365329));
                    if (v6_1 != null) {
                        v0_0 = 2131365595;
                        android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365595));
                        if (v7_1 != null) {
                            v0_0 = 2131365601;
                            android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131365601));
                            if (v8_1 != null) {
                                v0_0 = 2131366069;
                                android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, 2131366069));
                                if (v9_1 != null) {
                                    return new com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), ((androidx.constraintlayout.widget.ConstraintLayout) p10), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding v2_1 = p2.inflate(2131559541, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemAiNumericalEmployeesFileBinding.bind(v2_1);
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
