package com.yunke.aioutbound.databinding;
public final class ActivityPromptListBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.recyclerview.widget.RecyclerView recyclerView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvCurrPrompt;
    public final android.widget.TextView tvCustom;
    public final android.widget.TextView tvGuide;
    public final android.widget.TextView tvMismatch;

    private ActivityPromptListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.recyclerview.widget.RecyclerView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.recyclerView = p2;
        this.tvCurrPrompt = p3;
        this.tvCustom = p4;
        this.tvGuide = p5;
        this.tvMismatch = p6;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityPromptListBinding bind(android.view.View p9)
    {
        int v0_0 = jo3.recyclerView;
        androidx.recyclerview.widget.RecyclerView v4_1 = ((androidx.recyclerview.widget.RecyclerView) ww4.a(v0_0, p9));
        if (v4_1 != null) {
            v0_0 = jo3.tvCurrPrompt;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p9));
            if (v5_0 != null) {
                v0_0 = jo3.tvCustom;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                if (v6_1 != null) {
                    v0_0 = jo3.tvGuide;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvMismatch;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p9));
                        if (v8_1 != null) {
                            return new com.yunke.aioutbound.databinding.ActivityPromptListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityPromptListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityPromptListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityPromptListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityPromptListBinding v2_1 = p2.inflate(ap3.activity_prompt_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityPromptListBinding.bind(v2_1);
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
