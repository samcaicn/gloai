package com.yunke.aioutbound.databinding;
public final class ViewAiScriptStepPromptBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout cardMemory;
    public final androidx.constraintlayout.widget.ConstraintLayout cardPrompt;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView editPrompt;
    private final android.view.View rootView;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView switchHistoryMemory;
    public final android.widget.TextView tvMemoryDesc;
    public final android.widget.TextView tvPromptTitle;
    public final com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView variablePanel;

    private ViewAiScriptStepPromptBinding(android.view.View p1, androidx.constraintlayout.widget.ConstraintLayout p2, androidx.constraintlayout.widget.ConstraintLayout p3, com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView p4, com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView p5, android.widget.TextView p6, android.widget.TextView p7, com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView p8)
    {
        this.rootView = p1;
        this.cardMemory = p2;
        this.cardPrompt = p3;
        this.editPrompt = p4;
        this.switchHistoryMemory = p5;
        this.tvMemoryDesc = p6;
        this.tvPromptTitle = p7;
        this.variablePanel = p8;
        return;
    }

    public static com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding bind(android.view.View p11)
    {
        int v0_0 = jo3.cardMemory;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p11));
        if (v4_1 != null) {
            v0_0 = jo3.cardPrompt;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) ww4.a(v0_0, p11));
            if (v5_0 != null) {
                v0_0 = jo3.editPrompt;
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView v6_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView) ww4.a(v0_0, p11));
                if (v6_1 != null) {
                    v0_0 = jo3.switchHistoryMemory;
                    com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView v7_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView) ww4.a(v0_0, p11));
                    if (v7_1 != null) {
                        v0_0 = jo3.tvMemoryDesc;
                        android.widget.TextView v8_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                        if (v8_1 != null) {
                            v0_0 = jo3.tvPromptTitle;
                            android.widget.TextView v9_1 = ((android.widget.TextView) ww4.a(v0_0, p11));
                            if (v9_1 != null) {
                                v0_0 = jo3.variablePanel;
                                com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v10_1 = ((com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView) ww4.a(v0_0, p11));
                                if (v10_1 != null) {
                                    return new com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding(p11, v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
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

    public static com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding inflate(android.view.LayoutInflater p1, android.view.ViewGroup p2)
    {
        if (p2 == null) {
            mv4.b("parent");
            return 0;
        } else {
            p1.inflate(ap3.view_ai_script_step_prompt, p2);
            return com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding.bind(p2);
        }
    }

    public android.view.View getRoot()
    {
        return this.rootView;
    }
}
