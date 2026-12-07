package com.yunke.aioutbound.databinding;
public final class ActivityAboutUsBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView ivLogo;
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLogout;
    public final android.widget.TextView tvName;
    public final android.widget.TextView tvPrivacyPolicy;
    public final android.widget.TextView tvUserAgreement;
    public final android.widget.TextView tvVersion;

    private ActivityAboutUsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, androidx.recyclerview.widget.RecyclerView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.ivLogo = p2;
        this.recyclerView = p3;
        this.tvLogout = p4;
        this.tvName = p5;
        this.tvPrivacyPolicy = p6;
        this.tvUserAgreement = p7;
        this.tvVersion = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityAboutUsBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.ivLogo;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.recyclerView;
            androidx.recyclerview.widget.RecyclerView v5_0 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.tvLogout;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.tvName;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvPrivacyPolicy;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvUserAgreement;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvVersion;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ActivityAboutUsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityAboutUsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityAboutUsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityAboutUsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityAboutUsBinding v2_1 = p2.inflate(ap3.activity_about_us, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityAboutUsBinding.bind(v2_1);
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
