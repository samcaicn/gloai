package com.yunke.aioutbound.databinding;
public final class FragmentStepPromptLoadingBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnRetry;
    public final android.widget.TextView btnSkipGuide;
    public final android.widget.LinearLayout errorLayout;
    public final com.yunke.aioutbound.view.setup.PulseAnimationView pulseView;
    private final android.widget.LinearLayout rootView;
    public final android.widget.TextView tvConfigSummary;
    public final android.widget.TextView tvLoadingText;

    private FragmentStepPromptLoadingBinding(android.widget.LinearLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.LinearLayout p4, com.yunke.aioutbound.view.setup.PulseAnimationView p5, android.widget.TextView p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.btnRetry = p2;
        this.btnSkipGuide = p3;
        this.errorLayout = p4;
        this.pulseView = p5;
        this.tvConfigSummary = p6;
        this.tvLoadingText = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.btnRetry;
        android.widget.TextView v4_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.btnSkipGuide;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p10));
            if (v5_0 != null) {
                v0_0 = jo3.errorLayout;
                android.widget.LinearLayout v6_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.pulseView;
                    com.yunke.aioutbound.view.setup.PulseAnimationView v7_1 = ((com.yunke.aioutbound.view.setup.PulseAnimationView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvConfigSummary;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvLoadingText;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding(((android.widget.LinearLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding v2_1 = p2.inflate(ap3.fragment_step_prompt_loading, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentStepPromptLoadingBinding.bind(v2_1);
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
