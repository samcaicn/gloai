package com.yunke.aioutbound.databinding;
public final class ViewAiScriptStepKnowledgeBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cardKnowledge;
    public final android.view.View dividerPersonal;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView linkCompanyKnowledge;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView linkPersonalKnowledge;
    private final android.view.View rootView;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView switchCompanyKnowledge;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView switchPersonalKnowledge;

    private ViewAiScriptStepKnowledgeBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.view.View p3, com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView p4, com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView p5, com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView p6, com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView p7)
    {
        this.rootView = p1;
        this.cardKnowledge = p2;
        this.dividerPersonal = p3;
        this.linkCompanyKnowledge = p4;
        this.linkPersonalKnowledge = p5;
        this.switchCompanyKnowledge = p6;
        this.switchPersonalKnowledge = p7;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding bind(android.view.View p10)
    {
        int v0_0 = jo3.cardKnowledge;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p10));
        if (v4_1 != null) {
            v0_0 = jo3.dividerPersonal;
            android.view.View v5 = ww4.a(v0_0, p10);
            if (v5 != null) {
                v0_0 = jo3.linkCompanyKnowledge;
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView v6_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView) ww4.a(v0_0, p10));
                if (v6_1 != null) {
                    v0_0 = jo3.linkPersonalKnowledge;
                    com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView v7_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView) ww4.a(v0_0, p10));
                    if (v7_1 != null) {
                        v0_0 = jo3.switchCompanyKnowledge;
                        com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView v8_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView) ww4.a(v0_0, p10));
                        if (v8_1 != null) {
                            v0_0 = jo3.switchPersonalKnowledge;
                            com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView v9_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView) ww4.a(v0_0, p10));
                            if (v9_1 != null) {
                                return new com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding(p10, v4_1, v5, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        mv4.b("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
        return 0;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.view_ai_script_step_knowledge, p2);
            return com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
