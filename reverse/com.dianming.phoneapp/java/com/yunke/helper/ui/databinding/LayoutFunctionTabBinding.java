package com.yunke.helper.ui.databinding;
public final class LayoutFunctionTabBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clCenter;
    public final androidx.constraintlayout.widget.ConstraintLayout clLeft;
    public final androidx.constraintlayout.widget.ConstraintLayout clRight;
    public final androidx.constraintlayout.widget.ConstraintLayout clTab;
    public final androidx.constraintlayout.widget.ConstraintLayout clTable;
    public final android.widget.ImageView ivCenter;
    public final android.widget.ImageView ivLeft;
    public final android.widget.ImageView ivRight;
    public final android.widget.ImageView ivTable;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCenter;
    public final android.widget.TextView tvLeft;
    public final android.widget.TextView tvRight;
    public final android.widget.TextView tvTabCount;
    public final android.widget.TextView tvTabTitle;

    private LayoutFunctionTabBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, androidx.constraintlayout.widget.ConstraintLayout p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.ImageView p9, android.widget.ImageView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15)
    {
        this.rootView = p1;
        this.clCenter = p2;
        this.clLeft = p3;
        this.clRight = p4;
        this.clTab = p5;
        this.clTable = p6;
        this.ivCenter = p7;
        this.ivLeft = p8;
        this.ivRight = p9;
        this.ivTable = p10;
        this.tvCenter = p11;
        this.tvLeft = p12;
        this.tvRight = p13;
        this.tvTabCount = p14;
        this.tvTabTitle = p15;
        return;
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionTabBinding bind(android.view.View p19)
    {
        int v1_0 = 2131362283;
        androidx.constraintlayout.widget.ConstraintLayout v5_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362283));
        if (v5_1 != null) {
            v1_0 = 2131362460;
            androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362460));
            if (v6_1 != null) {
                v1_0 = 2131362594;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362594));
                if (v7_1 != null) {
                    v1_0 = 2131362661;
                    androidx.constraintlayout.widget.ConstraintLayout v8_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131362661));
                    if (v8_1 != null) {
                        v1_0 = 2131363476;
                        android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363476));
                        if (v10_1 != null) {
                            v1_0 = 2131363612;
                            android.widget.ImageView v11_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363612));
                            if (v11_1 != null) {
                                v1_0 = 2131363727;
                                android.widget.ImageView v12_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363727));
                                if (v12_1 != null) {
                                    v1_0 = 2131363778;
                                    android.widget.ImageView v13_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131363778));
                                    if (v13_1 != null) {
                                        v1_0 = 2131365118;
                                        android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365118));
                                        if (v14_1 != null) {
                                            v1_0 = 2131365468;
                                            android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365468));
                                            if (v15_1 != null) {
                                                v1_0 = 2131365801;
                                                android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365801));
                                                if (v16_1 != null) {
                                                    v1_0 = 2131365960;
                                                    android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365960));
                                                    if (v17_1 != null) {
                                                        v1_0 = 2131365963;
                                                        android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, 2131365963));
                                                        if (v18_1 != null) {
                                                            return new com.yunke.helper.ui.databinding.LayoutFunctionTabBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), v5_1, v6_1, v7_1, v8_1, ((androidx.constraintlayout.widget.ConstraintLayout) p19), v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v1_0)));
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionTabBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.LayoutFunctionTabBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.LayoutFunctionTabBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionTabBinding v2_1 = p2.inflate(2131559769, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.LayoutFunctionTabBinding.bind(v2_1);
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
