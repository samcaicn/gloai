package com.yunke.aioutbound.databinding;
public final class ActivityChangeIdentityBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.CheckBox checkbox;
    public final com.yunke.lib_common.view.CircleImageView circleImageView;
    public final androidx.constraintlayout.widget.ConstraintLayout clAll;
    public final androidx.constraintlayout.widget.ConstraintLayout clCurrent;
    public final android.widget.ImageButton ibBack;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvCurrent;
    public final android.widget.TextView tvEnterprise;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvTitle;

    private ActivityChangeIdentityBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.CheckBox p2, com.yunke.lib_common.view.CircleImageView p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.constraintlayout.widget.ConstraintLayout p5, android.widget.ImageButton p6, androidx.recyclerview.widget.RecyclerView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.checkbox = p2;
        this.circleImageView = p3;
        this.clAll = p4;
        this.clCurrent = p5;
        this.ibBack = p6;
        this.rv = p7;
        this.tvCurrent = p8;
        this.tvEnterprise = p9;
        this.tvName = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.checkbox;
        android.widget.CheckBox v4_1 = ((android.widget.CheckBox) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.circleImageView;
            com.yunke.lib_common.view.CircleImageView v5_0 = ((com.yunke.lib_common.view.CircleImageView) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.cl_current;
                androidx.constraintlayout.widget.ConstraintLayout v7_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p14));
                if (v7_1 != null) {
                    v0_0 = jo3.ibBack;
                    android.widget.ImageButton v8_1 = ((android.widget.ImageButton) ww4.a(v0_0, p14));
                    if (v8_1 != null) {
                        v0_0 = jo3.rv;
                        androidx.recyclerview.widget.RecyclerView v9_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p14));
                        if (v9_1 != null) {
                            v0_0 = jo3.tv_current;
                            android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v10_1 != null) {
                                v0_0 = jo3.tv_enterprise;
                                android.widget.TextView v11_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                if (v11_1 != null) {
                                    v0_0 = jo3.tv_name;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                    if (v12_1 != null) {
                                        v0_0 = jo3.tv_title;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                        if (v13_1 != null) {
                                            return new com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding v2_1 = p2.inflate(ap3.activity_change_identity, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityChangeIdentityBinding.bind(v2_1);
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
