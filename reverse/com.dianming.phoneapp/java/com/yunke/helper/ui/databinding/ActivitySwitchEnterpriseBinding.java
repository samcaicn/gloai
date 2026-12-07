package com.yunke.helper.ui.databinding;
public final class ActivitySwitchEnterpriseBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final com.yunke.common.widget.CircleImageView circleImageView;
    public final androidx.constraintlayout.widget.ConstraintLayout clCurrent;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final com.yunke.view.TitlebarUI titleBar;
    public final android.widget.TextView tvCurrent;
    public final android.widget.TextView tvEnterprise;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvTitle;

    private ActivitySwitchEnterpriseBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, com.yunke.common.widget.CircleImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, com.yunke.view.TitlebarUI p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.circleImageView = p3;
        this.clCurrent = p4;
        this.rv = p5;
        this.titleBar = p6;
        this.tvCurrent = p7;
        this.tvEnterprise = p8;
        this.tvName = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding bind(android.view.View p13)
    {
        int v0_0 = 2131362078;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362078));
        if (v4_1 != null) {
            v0_0 = 2131362175;
            com.yunke.common.widget.CircleImageView v5_0 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362175));
            if (v5_0 != null) {
                v0_0 = 2131362339;
                androidx.constraintlayout.widget.ConstraintLayout v6_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131362339));
                if (v6_1 != null) {
                    v0_0 = 2131364389;
                    androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364389));
                    if (v7_1 != null) {
                        v0_0 = 2131364887;
                        com.yunke.view.TitlebarUI v8_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131364887));
                        if (v8_1 != null) {
                            v0_0 = 2131365253;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365253));
                            if (v9_1 != null) {
                                v0_0 = 2131365314;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365314));
                                if (v10_1 != null) {
                                    v0_0 = 2131365595;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131365595));
                                    if (v11_1 != null) {
                                        v0_0 = 2131366050;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, 2131366050));
                                        if (v12_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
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

    public static com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding v2_1 = p2.inflate(2131558668, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding.bind(v2_1);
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
