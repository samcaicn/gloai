package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptBaseStepView extends androidx.constraintlayout.widget.ConstraintLayout implements v9 {
    public static final synthetic int c;
    public final com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding a;
    public a9 b;

    public AiScriptBaseStepView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptBaseStepView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptBaseStepView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding v1_2 = com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding.inflate(android.view.LayoutInflater.from(p1), super);
        v1_2.getClass();
        super.a = v1_2;
        return;
    }

    public synthetic AiScriptBaseStepView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void a(f9 p17, e9 p18, java.util.List p19, java.util.List p20)
    {
        android.widget.LinearLayout v3_5 = p17.a;
        p18.getClass();
        p19.getClass();
        p20.getClass();
        i v4_24 = this.b;
        com.yunke.aioutbound.databinding.ViewAiScriptStepBaseBinding v5 = this.a;
        if (v4_24 != null) {
            v5.etTemplateName.removeTextChangedListener(v4_24);
        }
        i v4_16;
        i v4_8 = v5.etTemplateName.getText();
        if (v4_8 == null) {
            v4_16 = 0;
        } else {
            v4_16 = v4_8.toString();
        }
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableItemView v7_0 = p17.c;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_16, v3_5)) {
            v5.etTemplateName.setText(v3_5);
        }
        android.widget.LinearLayout v3_4 = v5.etTemplateName;
        v3_4.getClass();
        i v4_21 = new a9(p18, 0);
        v3_4.addTextChangedListener(v4_21);
        this.b = v4_21;
        v5.tvScriptType.setText(p17.b);
        v5.layoutLeadSource.removeAllViews();
        android.widget.LinearLayout v3_10 = ((Iterable) p19).iterator();
        while (v3_10.hasNext()) {
            int v9_2;
            i v4_11 = ((s9) v3_10.next());
            y8 v11_0 = this.getContext();
            v11_0.getClass();
            int v10_2 = new com.yunke.aioutbound.view.main.model.script.widget.AiScriptRadioRowView(v11_0, 0, 6, 0);
            int v9_1 = kotlin.jvm.internal.Intrinsics.areEqual(v7_0, v4_11.a);
            y8 v11_2 = new l2(2, p18, v4_11);
            com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding v12_1 = v10_2.a;
            v12_1.tvLabel.setText(v4_11.b);
            if (v9_1 == 0) {
                v9_2 = ep3.ic_select_n;
            } else {
                v9_2 = ep3.ic_select_p;
            }
            v12_1.ivRadio.setImageResource(v9_2);
            v10_2.setOnClickListener(new i(v11_2, 5));
            v5.layoutLeadSource.addView(v10_2);
        }
        android.widget.LinearLayout v3_13;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_0, "custom")) {
            v3_13 = 8;
        } else {
            v3_13 = 0;
        }
        v5.tvVariableTitle.setVisibility(v3_13);
        v5.layoutVariables.setVisibility(v3_13);
        v5.layoutCreateVariable.setVisibility(v3_13);
        v5.layoutVariables.removeAllViews();
        z8 v1_3 = ((Iterable) p17.d).iterator();
        while (v1_3.hasNext()) {
            android.widget.LinearLayout v3_17 = ((z9) v1_3.next());
            int v10_3 = this.getContext();
            v10_3.getClass();
            com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableItemView v7_5 = new com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableItemView(v10_3, 0, 6, 0);
            int v10_5 = new y8(p18, v3_17, 0);
            y8 v11_4 = new y8(p18, v3_17, 1);
            v3_17.getClass();
            com.yunke.aioutbound.databinding.ItemAiScriptVariableBinding v12_3 = v7_5.a;
            int v15_0 = v3_17.c;
            v12_3.tvTitle.setText(v3_17.b);
            i v13_5 = v3_17.e;
            if ((v13_5 == null) || (v15_0.length() <= 0)) {
                if (v15_0.length() == 0) {
                    v15_0 = v3_17.d;
                }
                int v15_1;
                v12_3.tvValue.setText(v15_0);
                i v4_0 = v12_3.tvValue;
                int v14_0 = v7_5.getContext();
                if (v13_5 == null) {
                    v15_1 = un3.color_C1CEDF;
                } else {
                    v15_1 = un3.color_6c7b92;
                }
                v4_0.setTextColor(fn0.a(v14_0, v15_1));
            } else {
                v12_3.tvValue.setText(v15_0);
                v12_3.tvValue.setTextColor(fn0.a(v7_5.getContext(), un3.color_6c7b92));
            }
            if ((!v3_17.f) || (v13_5 == null)) {
                i v13_0 = 8;
            } else {
                v13_0 = 0;
            }
            android.widget.LinearLayout v3_1;
            v12_3.ivEdit.setVisibility(v13_0);
            v12_3.ivEdit.setOnClickListener(new i(v10_5, 6));
            if (!v3_17.g) {
                v3_1 = 8;
            } else {
                v3_1 = 0;
            }
            v12_3.ivDelete.setVisibility(v3_1);
            v12_3.ivDelete.setOnClickListener(new i(v11_4, 7));
            v5.layoutVariables.addView(v7_5);
        }
        v5.layoutCreateVariable.setOnClickListener(new z8(p18, 0));
        return;
    }
}
