package com.yunke.helper.ui.databinding;
public final class ViewFollowersChooseFromGrowBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cl01;
    public final androidx.constraintlayout.widget.ConstraintLayout cl02;
    public final androidx.constraintlayout.widget.ConstraintLayout cl03;
    public final androidx.constraintlayout.widget.ConstraintLayout clWomanOrManNumber;
    public final android.widget.ImageView iv01;
    public final android.widget.ImageView iv02;
    public final android.widget.ImageView iv03;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tv01;
    public final android.widget.TextView tv02;
    public final android.widget.TextView tv03;
    public final android.widget.TextView tvTitle;

    private ViewFollowersChooseFromGrowBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.ImageView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12)
    {
        this.rootView = p1;
        this.cl01 = p2;
        this.cl02 = p3;
        this.cl03 = p4;
        this.clWomanOrManNumber = p5;
        this.iv01 = p6;
        this.iv02 = p7;
        this.iv03 = p8;
        this.tv01 = p9;
        this.tv02 = p10;
        this.tv03 = p11;
        this.tvTitle = p12;
        return;
    }

    public static com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding bind(android.view.View p15)
    {
        int v0_0 = 2131362193;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362193));
        if (v4_1 != null) {
            v0_0 = 2131362194;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362194));
            if (v5_0 != null) {
                v0_0 = 2131362195;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362195));
                if (v6_1 != null) {
                    v0_0 = 2131362761;
                    androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131362761));
                    if (v7_1 != null) {
                        v0_0 = 2131363409;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363409));
                        if (v8_1 != null) {
                            v0_0 = 2131363410;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363410));
                            if (v9_1 != null) {
                                v0_0 = 2131363411;
                                android.widget.ImageView v10_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131363411));
                                if (v10_1 != null) {
                                    v0_0 = 2131364944;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364944));
                                    if (v11_1 != null) {
                                        v0_0 = 2131364945;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364945));
                                        if (v12_1 != null) {
                                            v0_0 = 2131364946;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131364946));
                                            if (v13_1 != null) {
                                                v0_0 = 2131366050;
                                                android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p15, 2131366050));
                                                if (v14_1 != null) {
                                                    return new com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding(((androidx.constraintlayout.widget.ConstraintLayout) p15), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p15.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding v2_1 = p2.inflate(2131560465, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ViewFollowersChooseFromGrowBinding.bind(v2_1);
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
