package com.yunke.helper.ui.databinding;
public final class FragmentAiNumericalEmployeesItemBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clEnterprise;
    public final androidx.constraintlayout.widget.ConstraintLayout clMy;
    public final androidx.constraintlayout.widget.ConstraintLayout clMyTitle;
    public final androidx.constraintlayout.widget.ConstraintLayout clTable;
    public final android.widget.ImageView ivChooseEnterprise;
    public final android.widget.ImageView ivChooseMyTitle;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvEnterprise;
    public final android.widget.TextView tvMyTitle;
    public final androidx.viewpager2.widget.ViewPager2 vp;

    private FragmentAiNumericalEmployeesItemBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.TextView p8, android.widget.TextView p9, androidx.viewpager2.widget.ViewPager2 p10)
    {
        this.rootView = p1;
        this.clEnterprise = p2;
        this.clMy = p3;
        this.clMyTitle = p4;
        this.clTable = p5;
        this.ivChooseEnterprise = p6;
        this.ivChooseMyTitle = p7;
        this.tvEnterprise = p8;
        this.tvMyTitle = p9;
        this.vp = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362373;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362373));
        if (v4_1 != null) {
            v0_0 = 2131362505;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362505));
            if (v5_0 != null) {
                v0_0 = 2131362506;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362506));
                if (v6_1 != null) {
                    v0_0 = 2131362664;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362664));
                    if (v7_1 != null) {
                        v0_0 = 2131363480;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363480));
                        if (v8_1 != null) {
                            v0_0 = 2131363484;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131363484));
                            if (v9_1 != null) {
                                v0_0 = 2131365314;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365314));
                                if (v10_1 != null) {
                                    v0_0 = 2131365593;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365593));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366362;
                                        androidx.viewpager2.widget.ViewPager2 v12_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366362));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                        }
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

    public static com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding v2_1 = p2.inflate(2131559172, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.FragmentAiNumericalEmployeesItemBinding.bind(v2_1);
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
