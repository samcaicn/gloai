package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptPromptStepView extends androidx.constraintlayout.widget.ConstraintLayout implements v9 {
    public static final synthetic int b;
    public final com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding a;

    public AiScriptPromptStepView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptPromptStepView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptPromptStepView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding v1_2 = com.yunke.aioutbound.databinding.ViewAiScriptStepPromptBinding.inflate(android.view.LayoutInflater.from(p1), super);
        v1_2.getClass();
        super.a = v1_2;
        return;
    }

    public synthetic AiScriptPromptStepView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    public final void a(f9 p18, e9 p19, java.util.List p20, java.util.List p21)
    {
        p19.getClass();
        p20.getClass();
        p21.getClass();
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView v3_1 = this.a;
        j9 v4_5 = v3_1.editPrompt;
        v4_5.getClass();
        v4_5.g("", p18.m, 420, Integer.valueOf(11000), 0, new j9(p19, 4));
        v3_1.variablePanel.c(p21, p18.l, this.getContext().getString(com.yunke.lib_common.R$string.insert_script_prompt_variable_remark), new j9(p19, 5), new j0(this, 5));
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptSwitchRowView v3_0 = v3_1.switchHistoryMemory;
        String v0_2 = this.getContext().getString(com.yunke.lib_common.R$string.open_call_history_memory);
        v0_2.getClass();
        v3_0.c(v0_2, p18.n, new j9(p19, 6));
        return;
    }

    public final void setPrompt(String p1)
    {
        p1.getClass();
        this.a.editPrompt.setText(p1);
        return;
    }
}
