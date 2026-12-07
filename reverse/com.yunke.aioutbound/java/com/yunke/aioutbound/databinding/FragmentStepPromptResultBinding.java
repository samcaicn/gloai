package com.yunke.aioutbound.databinding;
public final class FragmentStepPromptResultBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.LinearLayout btnContainer;
    public final android.widget.TextView btnRegenerate;
    public final android.widget.TextView btnRetry;
    public final android.widget.TextView btnSkipGuide;
    public final android.widget.TextView btnStop;
    public final android.widget.TextView btnUsePrompt;
    public final android.widget.LinearLayout errorLayout;
    private final android.widget.LinearLayout rootView;
    public final android.widget.ScrollView scrollView;
    public final android.widget.LinearLayout streamingContainer;
    public final android.widget.TextView tvPrompt;

    private FragmentStepPromptResultBinding(android.widget.LinearLayout p1, android.widget.LinearLayout p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.LinearLayout p8, android.widget.ScrollView p9, android.widget.LinearLayout p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.btnContainer = p2;
        this.btnRegenerate = p3;
        this.btnRetry = p4;
        this.btnSkipGuide = p5;
        this.btnStop = p6;
        this.btnUsePrompt = p7;
        this.errorLayout = p8;
        this.scrollView = p9;
        this.streamingContainer = p10;
        this.tvPrompt = p11;
        return;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding bind(android.view.View p14)
    {
        int v0_0 = jo3.btnContainer;
        android.widget.LinearLayout v4_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p14));
        if (v4_1 != null) {
            v0_0 = jo3.btnRegenerate;
            android.widget.TextView v5_0 = ((android.widget.TextView) ww4.a(v0_0, p14));
            if (v5_0 != null) {
                v0_0 = jo3.btnRetry;
                android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                if (v6_1 != null) {
                    v0_0 = jo3.btnSkipGuide;
                    android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                    if (v7_1 != null) {
                        v0_0 = jo3.btnStop;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                        if (v8_1 != null) {
                            v0_0 = jo3.btnUsePrompt;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                            if (v9_1 != null) {
                                v0_0 = jo3.errorLayout;
                                android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p14));
                                if (v10_1 != null) {
                                    v0_0 = jo3.scrollView;
                                    android.widget.ScrollView v11_1 = ((android.widget.ScrollView) ww4.a(v0_0, p14));
                                    if (v11_1 != null) {
                                        v0_0 = jo3.streamingContainer;
                                        android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) ww4.a(v0_0, p14));
                                        if (v12_1 != null) {
                                            v0_0 = jo3.tvPrompt;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) ww4.a(v0_0, p14));
                                            if (v13_1 != null) {
                                                return new com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding(((android.widget.LinearLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        mv4.b("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding v2_1 = p2.inflate(ap3.fragment_step_prompt_result, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.FragmentStepPromptResultBinding.bind(v2_1);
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
