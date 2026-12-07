package com.yunke.aioutbound.databinding;
public final class ViewCreateTaskPersonalizedBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout enablePersonalizedLayout;
    public final android.widget.LinearLayout personalizedContentLayout;
    private final android.widget.LinearLayout rootView;
    public final android.widget.Switch switchPersonalized;
    public final android.widget.TextView tvEnablePersonalizedTitle;
    public final android.widget.TextView tvFieldTemplate;
    public final android.widget.TextView tvIntentionTemplate;

    private ViewCreateTaskPersonalizedBinding(android.widget.LinearLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, android.widget.Switch p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.enablePersonalizedLayout = p2;
        this.personalizedContentLayout = p3;
        this.switchPersonalized = p4;
        this.tvEnablePersonalizedTitle = p5;
        this.tvFieldTemplate = p6;
        this.tvIntentionTemplate = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.enablePersonalizedLayout;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.personalizedContentLayout;
            android.widget.LinearLayout v5_0 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.switchPersonalized;
                android.widget.Switch v6_1 = ((android.widget.Switch) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.tvEnablePersonalizedTitle;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvFieldTemplate;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvIntentionTemplate;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding v2_1 = p2.inflate(ap3.view_create_task_personalized, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ViewCreateTaskPersonalizedBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public android.widget.LinearLayout getRoot()
    {
        return this.rootView;
    }
}
