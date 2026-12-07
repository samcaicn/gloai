package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptSwitchRowView extends androidx.constraintlayout.widget.ConstraintLayout {
    public final com.yunke.aioutbound.databinding.ViewAiScriptSwitchRowBinding a;

    public AiScriptSwitchRowView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptSwitchRowView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptSwitchRowView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        com.yunke.aioutbound.databinding.ViewAiScriptSwitchRowBinding v1_2 = com.yunke.aioutbound.databinding.ViewAiScriptSwitchRowBinding.inflate(android.view.LayoutInflater.from(p1), super);
        v1_2.getClass();
        super.a = v1_2;
        return;
    }

    public synthetic AiScriptSwitchRowView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void c(String p3, boolean p4, kotlin.jvm.functions.Function1 p5)
    {
        p3.getClass();
        int v0_0 = this.a;
        v0_0.tvTitle.setText(p3);
        v0_0.mSwitch.setChecked(p4);
        v0_0.mSwitch.setOnClickListener(new m9(1, p5, this));
        return;
    }
}
