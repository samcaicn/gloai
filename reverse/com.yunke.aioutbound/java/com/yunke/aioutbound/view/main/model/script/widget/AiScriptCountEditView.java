package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptCountEditView extends androidx.constraintlayout.widget.ConstraintLayout {
    public static final synthetic int f;
    public final com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding a;
    public Integer b;
    public d9 c;
    public boolean d;
    public boolean e;

    public AiScriptCountEditView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptCountEditView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptCountEditView(android.content.Context p4, android.util.AttributeSet p5, int p6)
    {
        p4.getClass();
        super(p4, p5, p6);
        i v5_4 = com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding.inflate(android.view.LayoutInflater.from(p4), super);
        v5_4.getClass();
        super.a = v5_4;
        super.setPadding(super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10), super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10), super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10), super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_8));
        super.setBackground(en0.b(p4, co3.shape_ai_script_input));
        android.widget.EditText v4_3 = new sk0(-1, -2);
        v4_3.topMargin = super.getResources().getDimensionPixelSize(com.yunke.lib_common.R$dimen.dp_10);
        super.setLayoutParams(v4_3);
        v5_4.etInput.setOnKeyListener(new b9(super, 0));
        v5_4.etInput.setOnClickListener(new i(super, 3));
        return;
    }

    public synthetic AiScriptCountEditView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public final void c(boolean p4, kotlin.jvm.functions.Function1 p5, kotlin.jvm.functions.Function0 p6)
    {
        int v2_1;
        android.widget.TextView v3_1 = this.a;
        if (p4 == null) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v3_1.pauseChipToolbar.setVisibility(v2_1);
        if (p4 != null) {
            v3_1.btnPauseEntry.setOnClickListener(new i(p5, 4));
            v3_1.btnPauseAudition.setOnClickListener(new c9(p6, 0));
            return;
        } else {
            return;
        }
    }

    public final void d(String p5)
    {
        p5.getClass();
        boolean v0_0 = this.a;
        int v1_3 = kotlin.ranges.RangesKt.coerceAtLeast(v0_0.etInput.getSelectionStart(), 0);
        int v2_0 = kotlin.ranges.RangesKt.coerceAtLeast(v0_0.etInput.getSelectionEnd(), 0);
        boolean v0_2 = v0_0.etInput.getText();
        if (v0_2) {
            v0_2.replace(Math.min(v1_3, v2_0), Math.max(v1_3, v2_0), p5);
        }
        if ((this.d) && (vp1.a(p5))) {
            this.f();
        }
        return;
    }

    public final void e(boolean p2, boolean p3)
    {
        android.widget.TextView v0_1 = this.a.btnPauseAudition;
        v0_1.getClass();
        if (p3 == 0) {
            if (p2 == 0) {
                v0_1.setEnabled(1);
                v0_1.setText(this.getContext().getString(com.yunke.lib_common.R$string.opening_greeting_pause_audition));
                return;
            } else {
                v0_1.setEnabled(1);
                v0_1.setText(this.getContext().getString(com.yunke.lib_common.R$string.opening_greeting_pause_audition_stop));
                return;
            }
        } else {
            v0_1.setEnabled(0);
            v0_1.setText(this.getContext().getString(com.yunke.lib_common.R$string.opening_greeting_pause_audition_loading));
            return;
        }
    }

    public final void f()
    {
        this.e = 1;
        try {
            Throwable v1_3 = this.a.etInput.getText();
            android.content.Context v2 = this.getContext();
            v2.getClass();
            n93.a(v1_3, v2);
            this.e = 0;
            return;
        } catch (Throwable v1_0) {
            this.e = 0;
            throw v1_0;
        }
    }

    public final void g(String p4, String p5, int p6, Integer p7, boolean p8, kotlin.jvm.functions.Function1 p9)
    {
        p4.getClass();
        p5.getClass();
        this.b = p7;
        this.d = p8;
        android.content.Context v0_0 = this.c;
        com.yunke.aioutbound.databinding.ViewAiScriptCountEditBinding v1 = this.a;
        if (v0_0 != null) {
            v1.etInput.removeTextChangedListener(v0_0);
        }
        d9 v4_3;
        v1.etInput.setHint(p4);
        d9 v4_2 = v1.etInput.getText();
        if (v4_2 == null) {
            v4_3 = 0;
        } else {
            v4_3 = v4_2.toString();
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_3, p5)) {
            v1.etInput.setText(p5);
        }
        if (p8 != null) {
            this.f();
        }
        v1.etInput.setMinHeight(((int) ((((float) p6) * this.getResources().getDisplayMetrics().density) + 1056964608)));
        v1.tvCounter.setVisibility(0);
        d9 v4_8 = p5.length();
        int v5_1 = this.b;
        if (v5_1 != 0) {
            int v5_2 = v5_1.intValue();
            android.widget.TextView v6_6 = v1.tvCounter;
            android.content.Context v0_1 = this.getContext();
            v0_1.getClass();
            v6_6.setText(com.yunke.lib_common.util.AiScriptUiHelper.INSTANCE.buildCharCounter(v4_8, v5_2, v0_1));
        }
        d9 v4_11 = new d9(p7, p9, this);
        this.c = v4_11;
        v1.etInput.addTextChangedListener(v4_11);
        return;
    }

    public final android.widget.EditText getEditText()
    {
        android.widget.EditText v0_2 = this.a.etInput;
        v0_2.getClass();
        return v0_2;
    }

    public final void setText(String p2)
    {
        p2.getClass();
        this.a.etInput.setText(p2);
        if (this.d) {
            this.f();
        }
        return;
    }
}
