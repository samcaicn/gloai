package com.yunke.helper.ui.databinding;
public final class ActivityChooseIdentityBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView circleImageView;
    public final androidx.constraintlayout.widget.ConstraintLayout clAll;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rvChoooseIdentity;
    public final com.yunke.view.TitlebarUI titlebar;
    public final android.widget.TextView tvCompany;
    public final android.widget.TextView tvConfirm;
    public final android.widget.TextView tvCurrentCompany;
    public final android.widget.TextView tvDescribe;
    public final android.widget.TextView tvText2;
    public final android.widget.TextView tvTitle;

    private ActivityChooseIdentityBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, androidx.recyclerview.widget.RecyclerView p4, com.yunke.view.TitlebarUI p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.circleImageView = p2;
        this.clAll = p3;
        this.rvChoooseIdentity = p4;
        this.titlebar = p5;
        this.tvCompany = p6;
        this.tvConfirm = p7;
        this.tvCurrentCompany = p8;
        this.tvDescribe = p9;
        this.tvText2 = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding bind(android.view.View p14)
    {
        int v0_0 = 2131362175;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131362175));
        if (v4_1 != null) {
            v0_0 = 2131364398;
            androidx.recyclerview.widget.RecyclerView v6_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364398));
            if (v6_1 != null) {
                v0_0 = 2131364893;
                com.yunke.view.TitlebarUI v7_1 = ((com.yunke.view.TitlebarUI) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131364893));
                if (v7_1 != null) {
                    v0_0 = 2131365188;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365188));
                    if (v8_1 != null) {
                        v0_0 = 2131365199;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365199));
                        if (v9_1 != null) {
                            v0_0 = 2131365254;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365254));
                            if (v10_1 != null) {
                                v0_0 = 2131365281;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365281));
                                if (v11_1 != null) {
                                    v0_0 = 2131365999;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131365999));
                                    if (v12_1 != null) {
                                        v0_0 = 2131366050;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, 2131366050));
                                        if (v13_1 != null) {
                                            return new com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding v2_1 = p2.inflate(2131558532, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding.bind(v2_1);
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
