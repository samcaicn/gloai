package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptKnowledgeStepView extends androidx.constraintlayout.widget.ConstraintLayout implements v9 {
    public static final synthetic int d;
    public final com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding a;
    public boolean b;
    public boolean c;

    public AiScriptKnowledgeStepView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptKnowledgeStepView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptKnowledgeStepView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding v1_2 = com.yunke.aioutbound.databinding.ViewAiScriptStepKnowledgeBinding.inflate(android.view.LayoutInflater.from(p1), super);
        v1_2.getClass();
        super.a = v1_2;
        return;
    }

    public synthetic AiScriptKnowledgeStepView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void a(f9 p4, e9 p5, java.util.List p6, java.util.List p7)
    {
        p5.getClass();
        p6.getClass();
        p7.getClass();
        h9 v6_3 = p4.o;
        this.b = v6_3;
        this.c = p4.p;
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView v4_3 = this.a;
        v4_3.switchPersonalKnowledge.c("使用个人知识库", v6_3, new g9(this, p5, 0));
        h9 v6_1 = v4_3.linkPersonalKnowledge;
        String v7_2 = new h9(p5, 0);
        v6_1.a.tvLink.setText("查看个人知识库");
        v6_1.setOnClickListener(new c9(v7_2, 1));
        v4_3.switchCompanyKnowledge.c("使用企业知识库", this.c, new g9(this, p5, 1));
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView v4_1 = v4_3.linkCompanyKnowledge;
        h9 v6_5 = new h9(p5, 1);
        v4_1.a.tvLink.setText("查看企业知识库");
        v4_1.setOnClickListener(new c9(v6_5, 1));
        this.c();
        return;
    }

    public final void c()
    {
        int v2_1;
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptLinkRowView v0_0 = this.a;
        v0_0.switchPersonalKnowledge.a.mSwitch.setChecked(this.b);
        v0_0.switchCompanyKnowledge.a.mSwitch.setChecked(this.c);
        int v3 = 8;
        if (!this.b) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v0_0.linkPersonalKnowledge.setVisibility(v2_1);
        if (this.c) {
            v3 = 0;
        }
        v0_0.linkCompanyKnowledge.setVisibility(v3);
        return;
    }
}
