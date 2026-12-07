package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptVariableItemView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final synthetic int b;
    public final com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding a;

    public AiScriptVariableItemView(android.content.Context p4)
    {
        p4.getClass();
        this(p4, 0, 6, 0);
        return;
    }

    public AiScriptVariableItemView(android.content.Context p3, android.util.AttributeSet p4)
    {
        p3.getClass();
        this(p3, p4, 4, 0);
        return;
    }

    public AiScriptVariableItemView(android.content.Context p3, android.util.AttributeSet p4, int p5)
    {
        p3.getClass();
        super(p3, p4, p5);
        int v4_7 = com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding.inflate(android.view.LayoutInflater.from(p3), super);
        v4_7.getClass();
        super.a = v4_7;
        super.setPadding(super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_15), super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10), super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10), super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10));
        super.setBackground(en0.b(p3, co3.shape_ai_script_input));
        android.widget.LinearLayout$LayoutParams v3_3 = new android.widget.LinearLayout$LayoutParams(-1, -2);
        v3_3.topMargin = super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10);
        super.setLayoutParams(v3_3);
        return;
    }

    public synthetic AiScriptVariableItemView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2, 0);
        return;
    }
}
