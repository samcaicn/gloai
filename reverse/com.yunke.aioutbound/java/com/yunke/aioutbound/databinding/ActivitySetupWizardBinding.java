package com.yunke.aioutbound.databinding;
public final class ActivitySetupWizardBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout bottomBar;
    public final android.widget.TextView btnNext;
    public final android.widget.TextView btnSkip;
    public final android.widget.LinearLayout dotsContainer;
    private final android.widget.FrameLayout rootView;
    public final android.widget.TextView tvStepInfo;
    public final androidx.viewpager2.widget.ViewPager2 viewPager;

    private ActivitySetupWizardBinding(android.widget.FrameLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.LinearLayout p5, android.widget.TextView p6, androidx.viewpager2.widget.ViewPager2 p7)
    {
        this.rootView = p1;
        this.bottomBar = p2;
        this.btnNext = p3;
        this.btnSkip = p4;
        this.dotsContainer = p5;
        this.tvStepInfo = p6;
        this.viewPager = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivitySetupWizardBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.bottomBar;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.btnNext;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.btnSkip;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.dotsContainer;
                    android.widget.LinearLayout v7_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvStepInfo;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.viewPager;
                            androidx.viewpager2.widget.ViewPager2 v9_1 = ((androidx.viewpager2.widget.ViewPager2) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ActivitySetupWizardBinding(((android.widget.FrameLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivitySetupWizardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivitySetupWizardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivitySetupWizardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivitySetupWizardBinding v2_1 = p2.inflate(ap3.activity_setup_wizard, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivitySetupWizardBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.FrameLayout getRoot()
    {
        return this.rootView;
    }
}
