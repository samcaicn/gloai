package com.yunke.aioutbound.view.main.model.script.widget;
public final class AiScriptOpeningStepView extends androidx.constraintlayout.widget.ConstraintLayout implements v9 {
    public static final synthetic int k;
    public final com.yunke.aioutbound.databinding.ViewAiScriptStepOpeningBinding a;
    public android.widget.PopupWindow b;
    public boolean c;
    public int d;
    public com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView e;
    public boolean f;
    public boolean g;
    public String h;
    public int i;
    public int j;

    public AiScriptOpeningStepView(android.content.Context p7)
    {
        p7.getClass();
        this(p7, 0, 0, 6, 0);
        return;
    }

    public AiScriptOpeningStepView(android.content.Context p7, android.util.AttributeSet p8)
    {
        p7.getClass();
        this(p7, p8, 0, 4, 0);
        return;
    }

    public AiScriptOpeningStepView(android.content.Context p1, android.util.AttributeSet p2, int p3)
    {
        p1.getClass();
        super(p1, p2, p3);
        String v1_4 = com.yunke.aioutbound.databinding.ViewAiScriptStepOpeningBinding.inflate(android.view.LayoutInflater.from(p1), super);
        v1_4.getClass();
        super.a = v1_4;
        super.d = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        super.h = "";
        return;
    }

    public synthetic AiScriptOpeningStepView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v3_7;
        j9 v8_2 = Integer.valueOf(500);
        p18.getClass();
        p19.getClass();
        p20.getClass();
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_0 = p17.k;
        java.util.List v5_0 = p17.e;
        boolean v11 = p17.j;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p17.b, this.getContext().getString(com.yunke.lib_common.R$string.in_script))) {
            v3_7 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        } else {
            v3_7 = com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType();
        }
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v3_14;
        this.d = v3_7;
        int v13 = 0;
        if ((!com.yunke.module_api.bean.WorkModelEnum.Companion.isDouDouFamily(tm2.F(v3_7))) || (tm2.a0(this.d))) {
            v3_14 = 0;
        } else {
            v3_14 = 1;
        }
        this.c = v3_14;
        if (v3_14 == null) {
            v5_0 = vp1.b(v5_0);
        }
        String v6_11 = v5_0;
        if (!this.c) {
            v4_0 = vp1.b(v4_0);
        }
        int v7_15;
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v3_16 = v4_0;
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_9 = kotlin.jvm.internal.Intrinsics.areEqual(p17.f, "record");
        com.yunke.aioutbound.databinding.ViewAiScriptStepOpeningBinding v14 = this.a;
        int v7_14 = (v4_9 ^ 1);
        v14.tabTextOpening.setSelected(v7_14);
        v14.tabRecordOpening.setSelected(v4_9);
        v14.tabTextOpening.getPaint().setFakeBoldText(v7_14);
        v14.tabRecordOpening.getPaint().setFakeBoldText(v4_9);
        if (v4_9 == null) {
            v7_15 = 0;
        } else {
            v7_15 = 8;
        }
        int v7_16;
        v14.editOpening.setVisibility(v7_15);
        if (v4_9 == null) {
            v7_16 = 8;
        } else {
            v7_16 = 0;
        }
        j9 v10_6;
        v14.layoutRecordOpening.setVisibility(v7_16);
        v14.tabTextOpening.setOnClickListener(new l9(p17, this, p18, 0));
        v14.tabRecordOpening.setOnClickListener(new l9(p17, this, p18, 1));
        java.util.List v5_23 = p17.g;
        int v7_21 = kotlin.text.StringsKt.isBlank(v5_23);
        if (v7_21 != 0) {
            v10_6 = 0;
        } else {
            v10_6 = 8;
        }
        j9 v10_0;
        v14.layoutRecordEmpty.setVisibility(v10_6);
        if (v7_21 != 0) {
            v10_0 = 8;
        } else {
            v10_0 = 0;
        }
        v14.layoutOpeningAudioPreview.setVisibility(v10_0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_23, this.h)) {
            this.f();
            this.h = v5_23;
            this.j = 0;
            this.i = 0;
            if (v7_21 == 0) {
                oz4.b(v5_23, new u(v5_23, this));
            }
        }
        if (v7_21 == 0) {
            int v7_0 = p17.h;
            if (kotlin.text.StringsKt.isBlank(v7_0)) {
                v7_0 = kotlin.text.StringsKt.e0(v5_23, 47);
            }
            v14.tvOpeningAudioName.setText(kotlin.text.StringsKt.j0(v7_0, v7_0));
            this.d();
        }
        v14.btnUploadOpeningAudio.setOnClickListener(new z8(p18, 1));
        v14.ibOpeningAudioPlay.setOnClickListener(new m9(0, this, v5_23));
        v14.btnDeleteOpeningAudio.setOnClickListener(new n9(v5_23, this, p18, 0));
        if (v4_9 == null) {
            this.f();
        }
        java.util.List v5_5;
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_1 = v14.editOpening;
        java.util.List v5_2 = this.getContext().getString(com.yunke.lib_common.R$string.please_enter_s, new Object[] {this.getContext().getString(com.yunke.lib_common.R$string.default_opening_greeting)}));
        v5_2.getClass();
        v4_1.g(v5_2, v6_11, 150, v8_2, this.c, new j9(p18, 0));
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_2 = v14.editOpening;
        v4_2.getClass();
        this.c(v4_2);
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_3 = v14.switchPersonalized;
        java.util.List v5_4 = this.getContext().getString(com.yunke.lib_common.R$string.personalized_opening_remarks);
        v5_4.getClass();
        v4_3.c(v5_4, v11, new j9(p18, 1));
        if (!v11) {
            v5_5 = 8;
        } else {
            v5_5 = 0;
        }
        v14.editPersonalOpening.setVisibility(v5_5);
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_5 = v14.editPersonalOpening;
        if (!v11) {
            v4_5.c(0, new t(23), new h2(13));
            if (this.e == v14.editPersonalOpening) {
                this.e();
            }
        } else {
            java.util.List v5_10 = this.getContext().getString(com.yunke.lib_common.R$string.please_enter_s, new Object[] {this.getContext().getString(com.yunke.lib_common.R$string.personalized_opening_remarks)}));
            v5_10.getClass();
            v4_5.g(v5_10, v3_16, 150, v8_2, this.c, new j9(p18, 2));
            com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v3_5 = v14.editPersonalOpening;
            v3_5.getClass();
            this.c(v3_5);
        }
        if (!v11) {
            v13 = 8;
        }
        v14.variablePanel.setVisibility(v13);
        if (v11) {
            com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariablePanelView v4_7 = v14.variablePanel;
            v4_7.getClass();
            v4_7.c(p20, p17.l, 0, new j9(p18, 3), new p9(this, 1));
        }
        if (!this.c) {
            android.widget.PopupWindow v1_3 = this.b;
            if (v1_3 != null) {
                v1_3.dismiss();
            }
            this.e();
        }
        return;
    }

    public final void c(com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView p5)
    {
        int v0_1;
        p5.c(this.c, new u(3, this, p5), new l2(3, this, p5));
        int v1_1 = 0;
        if (this.e != p5) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        if ((v0_1 == 0) || (!l53.c.get())) {
            int v3_2 = 0;
        } else {
            v3_2 = 1;
        }
        if ((v0_1 != 0) && ((this.f) && (!l53.c.get()))) {
            v1_1 = 1;
        }
        p5.e(v3_2, v1_1);
        return;
    }

    public final void d()
    {
        android.widget.SeekBar v0_0 = this.a;
        if (v0_0.layoutOpeningAudioPreview.getVisibility() == 0) {
            int v2_4;
            if (!this.g) {
                v2_4 = ep3.ic_item_record_start;
            } else {
                v2_4 = ep3.ic_item_record_stop;
            }
            v0_0.ibOpeningAudioPlay.setImageResource(v2_4);
            int v2_0 = com.yunke.lib_common.util.DateUtil.INSTANCE;
            v0_0.tvOpeningAudioStart.setText(v2_0.timestampToString(((long) this.i)));
            v0_0.tvOpeningAudioEnd.setText(v2_0.timestampToString(((long) this.j)));
            v0_0.sbOpeningAudioProgress.setEnabled(0);
            v0_0.sbOpeningAudioProgress.setMax(kotlin.ranges.RangesKt.coerceAtLeast(this.j, 0));
            android.widget.SeekBar v0_1 = v0_0.sbOpeningAudioProgress;
            v0_1.setProgress(kotlin.ranges.RangesKt.coerceIn(this.i, 0, v0_1.getMax()));
            return;
        } else {
            return;
        }
    }

    public final void e()
    {
        l53.a();
        this.f = 0;
        int v1_2 = this.e;
        if (v1_2 != 0) {
            v1_2.e(0, 0);
        }
        this.e = 0;
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptCountEditView v2_2 = this.a;
        v2_2.editOpening.e(0, 0);
        if (v2_2.editPersonalOpening.getVisibility() == 0) {
            v2_2.editPersonalOpening.e(0, 0);
        }
        return;
    }

    public final void f()
    {
        qc3.a();
        if (this.g) {
            oz4.j();
        }
        this.g = 0;
        this.i = 0;
        this.d();
        return;
    }

    public final void onDetachedFromWindow()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_0.dismiss();
        }
        l53.a();
        this.f();
        this.e = 0;
        this.f = 0;
        super.onDetachedFromWindow();
        return;
    }
}
