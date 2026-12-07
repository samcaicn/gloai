package com.yunke.aioutbound.databinding;
public final class ActivityNewAiScriptBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.TextView btnFinish;
    public final android.widget.TextView headerBase;
    public final android.widget.TextView headerKnowledge;
    public final android.widget.TextView headerOpening;
    public final android.widget.TextView headerPrompt;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.core.widget.NestedScrollView scrollView;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptBaseStepView stepBase;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptKnowledgeStepView stepKnowledge;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptOpeningStepView stepOpening;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptPromptStepView stepPrompt;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView tabBar;
    public final android.widget.TextView tvGeneratePrompt;

    private ActivityNewAiScriptBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.TextView p2, android.widget.TextView p3, android.widget.TextView p4, android.widget.TextView p5, android.widget.TextView p6, androidx.core.widget.NestedScrollView p7, com.yunke.aioutbound.view.main.model.script.widget.AiScriptBaseStepView p8, com.yunke.aioutbound.view.main.model.script.widget.AiScriptKnowledgeStepView p9, com.yunke.aioutbound.view.main.model.script.widget.AiScriptOpeningStepView p10, com.yunke.aioutbound.view.main.model.script.widget.AiScriptPromptStepView p11, com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView p12, android.widget.TextView p13)
    {
        this.rootView = p1;
        this.btnFinish = p2;
        this.headerBase = p3;
        this.headerKnowledge = p4;
        this.headerOpening = p5;
        this.headerPrompt = p6;
        this.scrollView = p7;
        this.stepBase = p8;
        this.stepKnowledge = p9;
        this.stepOpening = p10;
        this.stepPrompt = p11;
        this.tabBar = p12;
        this.tvGeneratePrompt = p13;
        return;
    }

    public static com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding bind(android.view.View p17)
    {
        int v1_0 = jo3.btnFinish;
        android.widget.TextView v5_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
        if (v5_1 != null) {
            v1_0 = jo3.headerBase;
            android.widget.TextView v6_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
            if (v6_1 != null) {
                v1_0 = jo3.headerKnowledge;
                android.widget.TextView v7_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                if (v7_1 != null) {
                    v1_0 = jo3.headerOpening;
                    android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                    if (v8_1 != null) {
                        v1_0 = jo3.headerPrompt;
                        android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                        if (v9_1 != null) {
                            v1_0 = jo3.scrollView;
                            androidx.core.widget.NestedScrollView v10_1 = ((androidx.core.widget.NestedScrollView) ww4.a(v1_0, p17));
                            if (v10_1 != null) {
                                v1_0 = jo3.stepBase;
                                com.yunke.aioutbound.view.main.model.script.widget.AiScriptBaseStepView v11_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptBaseStepView) ww4.a(v1_0, p17));
                                if (v11_1 != null) {
                                    v1_0 = jo3.stepKnowledge;
                                    com.yunke.aioutbound.view.main.model.script.widget.AiScriptKnowledgeStepView v12_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptKnowledgeStepView) ww4.a(v1_0, p17));
                                    if (v12_1 != null) {
                                        v1_0 = jo3.stepOpening;
                                        com.yunke.aioutbound.view.main.model.script.widget.AiScriptOpeningStepView v13_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptOpeningStepView) ww4.a(v1_0, p17));
                                        if (v13_1 != null) {
                                            v1_0 = jo3.stepPrompt;
                                            com.yunke.aioutbound.view.main.model.script.widget.AiScriptPromptStepView v14_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptPromptStepView) ww4.a(v1_0, p17));
                                            if (v14_1 != null) {
                                                v1_0 = jo3.tabBar;
                                                com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView v15_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView) ww4.a(v1_0, p17));
                                                if (v15_1 != null) {
                                                    v1_0 = jo3.tvGeneratePrompt;
                                                    android.widget.TextView v16_1 = ((android.widget.TextView) ww4.a(v1_0, p17));
                                                    if (v16_1 != null) {
                                                        return new com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding(((androidx.constraintlayout.widget.ConstraintLayout) p17), v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1);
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
            }
        }
        mv4.b("Missing required view with ID: ".concat(p17.getResources().getResourceName(v1_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding v2_1 = p2.inflate(ap3.activity_new_ai_script, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding.bind(v2_1);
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
