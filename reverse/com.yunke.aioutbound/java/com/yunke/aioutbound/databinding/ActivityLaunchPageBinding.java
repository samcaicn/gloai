package com.yunke.aioutbound.databinding;
public final class ActivityLaunchPageBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.Button btnGoLogin;
    public final android.widget.Button btnRetry;
    public final android.widget.ImageView ivLogo;
    public final android.widget.ProgressBar progressBar;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvErrorMessage;
    public final android.widget.TextView tvWaitingHint;
    public final android.widget.TextView tvWaitingTitle;

    private ActivityLaunchPageBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.Button p2, android.widget.Button p3, android.widget.ImageView p4, android.widget.ProgressBar p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btnGoLogin = p2;
        this.btnRetry = p3;
        this.ivLogo = p4;
        this.progressBar = p5;
        this.tvErrorMessage = p6;
        this.tvWaitingHint = p7;
        this.tvWaitingTitle = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityLaunchPageBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.btnGoLogin;
        android.widget.Button v4_1 = ((android.widget.Button) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.btnRetry;
            android.widget.Button v5_0 = ((android.widget.Button) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.ivLogo;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.progressBar;
                    android.widget.ProgressBar v7_1 = ((android.widget.ProgressBar) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvErrorMessage;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvWaitingHint;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.tvWaitingTitle;
                                android.widget.TextView v10_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ActivityLaunchPageBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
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

    public static com.yunke.aioutbound.databinding.ActivityLaunchPageBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityLaunchPageBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityLaunchPageBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityLaunchPageBinding v2_1 = p2.inflate(ap3.activity_launch_page, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityLaunchPageBinding.bind(v2_1);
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
