package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptVariablePanelView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final synthetic int f;
    public final com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding a;
    public String b;
    public kotlin.jvm.functions.Function1 c;
    public kotlin.jvm.functions.Function1 d;
    public java.util.List e;

    public AiScriptVariablePanelView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptVariablePanelView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptVariablePanelView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        java.util.List v1_3 = com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding.inflate(android.view.LayoutInflater.from(p1), super);
        v1_3.getClass();
        super.a = v1_3;
        super.b = "";
        super.e = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public synthetic AiScriptVariablePanelView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void c(java.util.List p2, String p3, String p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function1 p6)
    {
        p2.getClass();
        p3.getClass();
        this.e = p2;
        this.b = p3;
        this.c = p5;
        this.d = p6;
        if ((p4 != null) && (p4.length() != 0)) {
            this.a.tvVariableRemark.setText(p4);
        }
        java.util.Iterator v4_3 = ((Iterable) p2).iterator();
        do {
            aa v5_4;
            String v6_1 = 0;
            if (!v4_3.hasNext()) {
                v5_4 = 0;
                break;
            } else {
                v5_4 = v4_3.next();
            }
        } while(!kotlin.jvm.internal.Intrinsics.areEqual(((aa) v5_4).a, p3));
        aa v5_5 = ((aa) v5_4);
        if (v5_5 == null) {
            v5_5 = ((aa) kotlin.collections.CollectionsKt.firstOrNull(p2));
        }
        if (v5_5 != null) {
            v6_1 = v5_5.a;
        }
        if (v6_1 == null) {
            v6_1 = "";
        }
        this.b = v6_1;
        this.e();
        this.d(v5_5);
        return;
    }

    public final void d(aa p9)
    {
        com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding v0 = this.a;
        v0.gridChips.removeAllViews();
        if (p9 != null) {
            java.util.Iterator v9_3 = ((Iterable) p9.c).iterator();
            while (v9_3.hasNext()) {
                android.widget.GridLayout v1_2 = ((String) v9_3.next());
                android.widget.TextView v2_2 = android.view.LayoutInflater.from(this.getContext()).inflate(ap3.item_ai_script_variable_chip, v0.gridChips, 0);
                v2_2.getClass();
                android.widget.TextView v2_3 = ((android.widget.TextView) v2_2);
                v2_3.setText(v1_2);
                m9 v3_2 = new android.widget.GridLayout$LayoutParams();
                v3_2.width = 0;
                v3_2.columnSpec = android.widget.GridLayout.spec(-2147483648, 1065353216);
                v3_2.setMargins(0, 0, this.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10), this.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10));
                v2_3.setLayoutParams(v3_2);
                v2_3.setOnClickListener(new m9(3, this, v1_2));
                v0.gridChips.addView(v2_3);
            }
        }
        return;
    }

    public final void e()
    {
        com.yunke.aioutbound.databinding.ViewAiScriptVariablePanelBinding v0 = this.a;
        v0.layoutVariableType.removeAllViews();
        java.util.Iterator v1_3 = ((Iterable) this.e).iterator();
        while (v1_3.hasNext()) {
            android.widget.LinearLayout v2_1 = ((aa) v1_3.next());
            android.widget.TextView v3_2 = android.view.LayoutInflater.from(this.getContext()).inflate(ap3.item_ai_script_variable_segment, v0.layoutVariableType, 0);
            v3_2.getClass();
            android.widget.TextView v3_3 = ((android.widget.TextView) v3_2);
            v3_3.setText(v2_1.b);
            v3_3.setSelected(kotlin.jvm.internal.Intrinsics.areEqual(v2_1.a, this.b));
            v3_3.setOnClickListener(new m9(2, v2_1, this));
            v0.layoutVariableType.addView(v3_3);
        }
        return;
    }
}
