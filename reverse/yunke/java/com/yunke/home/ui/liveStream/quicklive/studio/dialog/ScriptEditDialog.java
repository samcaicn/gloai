package com.yunke.home.ui.liveStream.quicklive.studio.dialog;
public final class ScriptEditDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final j4.a A;
    public final j4.a B;
    public final j4.a C;
    public final j4.a D;
    public final j4.a E;
    public com.yunke.home.databinding.DialogEditScriptBinding F;
    public final android.os.Handler G;
    public final com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter H;
    public java.util.List I;
    public int J;
    public int K;
    public final String w;
    public final com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine x;
    public final j4.l y;
    public final j4.l z;

    public ScriptEditDialog(android.content.Context p2, String p3, com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine p4, j4.l p5, j4.l p6, j4.a p7, j4.a p8, j4.a p9, j4.a p10, j4.a p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "scriptEngine");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onChooseScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "onPreviewScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "onStopPreview");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "onChooseVoice");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "toScriptList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "clearScript");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onComponentUpdated");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.y = p5;
        super.z = p6;
        super.A = p7;
        super.B = p8;
        super.C = p9;
        super.D = p10;
        super.E = p11;
        super.G = new android.os.Handler(android.os.Looper.getMainLooper());
        super.H = new com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter();
        super.I = kotlin.collections.o.j();
        super.J = -1;
        super.K = -1;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.j0(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.l0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.k0(p0, p1);
        return;
    }

    public static synthetic void Q(j4.a p0)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog.s0(p0);
        return;
    }

    public static final synthetic void R(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        p0.h0();
        return;
    }

    public static final synthetic com.yunke.home.databinding.DialogEditScriptBinding S(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.F;
    }

    public static final synthetic j4.a T(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.D;
    }

    public static final synthetic int U(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.J;
    }

    public static final synthetic j4.a V(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.E;
    }

    public static final synthetic j4.l W(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.z;
    }

    public static final synthetic j4.a X(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.A;
    }

    public static final synthetic int Y(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.K;
    }

    public static final synthetic String Z(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.w;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.view.ScriptEngine a0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.x;
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter b0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.H;
    }

    public static final synthetic j4.a c0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0)
    {
        return p0.C;
    }

    public static final synthetic void d0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, int p1)
    {
        p0.J = p1;
        return;
    }

    public static final synthetic void e0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, int p1)
    {
        p0.K = p1;
        return;
    }

    public static final synthetic void f0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, java.util.List p1)
    {
        p0.I = p1;
        return;
    }

    public static final synthetic void g0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, com.yunke.api.studio.model.ScriptComponent p1)
    {
        p0.t0(p1);
        return;
    }

    private final void i0()
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_0 = this.F;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$12 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.a1(this));
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_1 = this.F;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.vSheetHandle.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.b1(this));
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_9 = this.F;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        long v3_4 = v0_9.tvLoopLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "tvLoopLabel");
        x.c.n(v3_4, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$3(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_11 = this.F;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        long v3_5 = v0_11.tvAutoPolishLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "tvAutoPolishLabel");
        x.c.n(v3_5, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$4(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_13 = this.F;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        long v3_6 = v0_13.tvPlayOriginalLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "tvPlayOriginalLabel");
        x.c.n(v3_6, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$5(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_15 = this.F;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvChooseVoice.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.c1(this));
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_18 = this.F;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_19 = v0_18.rvScriptList;
        v0_19.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_19.getContext()));
        v0_19.setAdapter(this.H);
        long v4_5 = v0_19.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "getContext(...)");
        v0_19.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v4_5, 5)));
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_20 = this.F;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        long v3_16 = v0_20.tvScriptDetailLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "tvScriptDetailLabel");
        x.c.n(v3_16, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$8(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_2 = this.F;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        long v3_0 = v0_2.tvBtn;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "tvBtn");
        x.c.n(v3_0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$9(this), 1, 0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v0_4 = this.F;
        if (v0_4 != null) {
            v1_0 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v2_0 = v1_0.tvDeleteAll;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "tvDeleteAll");
        x.c.n(v2_0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$10(this), 1, 0);
        this.H.z(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$11(this));
        this.H.A(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$initViews$12(this));
        this.m0();
        this.p0();
        return;
    }

    public static final void j0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void k0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void l0(com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.x.s()) {
            p1.B.invoke();
            return;
        } else {
            j4.a v1_1 = p1.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, "请先选择剧本");
            return;
        }
    }

    public static final void s0(j4.a p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke();
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.databinding.DialogEditScriptBinding v0_1 = com.yunke.home.databinding.DialogEditScriptBinding.bind(this.getPopupImplView());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "bind(...)");
        this.F = v0_1;
        this.i0();
        this.n0();
        return;
    }

    public void E()
    {
        super.E();
        this.A.invoke();
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_edit_script;
    }

    public final void h0()
    {
        int v1_3 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getContext(...)");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_3, "提示", "确定清空剧本？");
        v0_1.S(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$a(this));
        new y1.a$a(this.getContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void m0()
    {
        android.widget.SeekBar v0_0 = this.F;
        com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$d v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.seekBarSpeechRate.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$b(this));
        android.widget.SeekBar v0_1 = this.F;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.seekBarSentencePause.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$c(this));
        android.widget.SeekBar v0_3 = this.F;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.seekBarParagraphPause.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$d(this));
        return;
    }

    public final void n0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$loadScriptList$1(new com.yunke.home.data.StudioRepository(), this, 0), 3, 0);
        return;
    }

    public final void o0()
    {
        this.r0(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$onPreviewPlaybackStarted$1(this));
        return;
    }

    public final void p0()
    {
        int v0_6 = this.x.q();
        if (v0_6 != 0) {
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_9;
            if (this.x.s()) {
                com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_22 = v0_6.getScriptVoiceName();
                if ((v1_22 != null) && (!kotlin.text.StringsKt__StringsKt.W(v1_22))) {
                    com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_7 = v0_6.getScriptVoiceName();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
                    v1_9 = kotlin.text.StringsKt__StringsKt.T0(v1_7).toString();
                } else {
                    v1_9 = "未设置音色";
                }
            } else {
                v1_9 = "—";
            }
            double v2_8 = this.F;
            com.yunke.home.databinding.DialogEditScriptBinding v3 = 0;
            if (v2_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_8 = 0;
            }
            v2_8.tvVoiceName.setText(v1_9);
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_10 = this.F;
            if (v1_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            v1_10.tvLoopLabel.setSelected(v0_6.isLoop());
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_12 = this.F;
            if (v1_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_12 = 0;
            }
            v1_12.tvAutoPolishLabel.setSelected(v0_6.getAutoPolishScript());
            this.t0(v0_6);
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_15 = this.F;
            if (v1_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_15 = 0;
            }
            v1_15.seekBarSpeechRate.setProgress((v0_6.getSpeechRate() + 50));
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_17 = this.F;
            if (v1_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_17 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_19 = v1_17.tvSpeechRateValue;
            double v2_18 = String.format("%.1fx", java.util.Arrays.copyOf(new Object[] {Double.valueOf(((((double) v0_6.getSpeechRate()) / 4636737291354636288) + 4607182418800017408))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_18, "format(...)");
            v1_19.setText(v2_18);
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_20 = this.F;
            if (v1_20 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_20 = 0;
            }
            v1_20.seekBarSentencePause.setProgress(((int) (v0_6.getSentencePauseMs() / ((long) 50))));
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_23 = this.F;
            if (v1_23 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_23 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_24 = v1_23.tvSentencePauseValue;
            double v2_3 = String.format("%.1f秒", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v0_6.getSentencePauseMs()) / 4652007308841189376))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "format(...)");
            v1_24.setText(v2_3);
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_0 = this.F;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            v1_0.seekBarParagraphPause.setProgress(((int) (v0_6.getParagraphPauseMs() / ((long) 50))));
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_3 = this.F;
            if (v1_3 != null) {
                v3 = v1_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.home.ui.liveStream.quicklive.studio.adapter.ScriptListAdapter v1_4 = v3.tvParagraphPauseValue;
            int v0_4 = String.format("%.1f秒", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) v0_6.getParagraphPauseMs()) / 4652007308841189376))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "format(...)");
            v1_4.setText(v0_4);
            int v0_5 = this.J;
            if ((v0_5 >= 0) || (this.K >= 0)) {
                this.H.B(this.K, v0_5);
                return;
            }
        }
        return;
    }

    public final void q0()
    {
        this.n0();
        return;
    }

    public final void r0(j4.a p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(android.os.Looper.myLooper(), android.os.Looper.getMainLooper())) {
            this.G.post(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.z0(p3));
            return;
        } else {
            p3.invoke();
            return;
        }
    }

    public final void t0(com.yunke.api.studio.model.ScriptComponent p5)
    {
        android.widget.TextView v0_0 = this.F;
        com.yunke.home.databinding.DialogEditScriptBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        android.widget.TextView v0_1 = v0_0.tvPlayOriginalLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvPlayOriginalLabel");
        x.c.s(v0_1, p5.getAutoPolishScript());
        android.widget.TextView v4_1 = this.F;
        if (v4_1 != null) {
            v1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvPlayOriginalLabel.setSelected(p5.getPlayOriginalScript());
        return;
    }

    public final void u0(boolean p2, String p3)
    {
        this.r0(new com.yunke.home.ui.liveStream.quicklive.studio.dialog.ScriptEditDialog$updatePreviewState$1(p2, this, p3));
        return;
    }
}
