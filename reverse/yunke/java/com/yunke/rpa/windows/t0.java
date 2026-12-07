package com.yunke.rpa.windows;
public final class t0 {
    public static final com.yunke.rpa.windows.t0 a;
    public static e1.g b;
    public static com.yunke.live.databinding.FloatWindowBinding c;
    public static kotlinx.coroutines.u1 d;
    public static kotlinx.coroutines.u1 e;
    public static kotlinx.coroutines.u1 f;
    public static kotlinx.coroutines.u1 g;
    public static kotlinx.coroutines.u1 h;
    public static kotlinx.coroutines.u1 i;
    public static int j;
    public static int k;
    public static boolean l;
    public static Boolean m;
    public static final android.icu.text.SimpleDateFormat n;
    public static long o;

    static t0()
    {
        com.yunke.rpa.windows.t0.a = new com.yunke.rpa.windows.t0();
        com.yunke.rpa.windows.t0.n = new android.icu.text.SimpleDateFormat("HH:mm:ss", java.util.Locale.ROOT);
        return;
    }

    public t0()
    {
        return;
    }

    public static void A(com.yunke.live.databinding.FloatWindowBinding p3)
    {
        if (com.yunke.api.home.g.a.a()) {
            int v0_2;
            int v0_7 = p3.tvVoicePause;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "tvVoicePause");
            x.c.r(v0_7);
            android.widget.CheckBox v3_2 = p3.tvVoicePause;
            if (!v3_2.isChecked()) {
                v0_2 = com.yunke.live.R$string.window_voice_pause;
            } else {
                v0_2 = com.yunke.live.R$string.window_voice_resume;
            }
            v3_2.setText(v0_2);
            return;
        } else {
            if (p3.tvVoicePause.isChecked()) {
                p3.tvVoicePause.setChecked(0);
            }
            android.widget.CheckBox v3_1 = p3.tvVoicePause;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "tvVoicePause");
            x.c.e(v3_1);
            return;
        }
    }

    public static final void B(com.yunke.live.databinding.FloatWindowBinding p8, android.view.View p9)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$binding");
        int v9_1 = com.yunke.live.YKLiveService.Companion;
        int v0_5 = v9_1.getInstance().getLivingInfo();
        if (v0_5 == 0) {
            v0_1 = 0;
        } else {
            int v0_0 = v0_5.getTaskInfo();
            if (v0_0 == 0) {
            } else {
                v0_1 = Long.valueOf(v0_0.getTaskId());
            }
        }
        int v9_4;
        kotlinx.coroutines.m0 v2_2 = com.yunke.rpa.YKRpaService.Companion.getInstance();
        int v9_3 = v9_1.getInstance().getLivingInfo();
        if (v9_3 == 0) {
            v9_4 = "";
        } else {
            v9_4 = v9_3.getLiveTaskId();
            if (v9_4 == 0) {
            }
        }
        v2_2.stopLive(v0_1, v9_4);
        int v9_5 = p8.clLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "clLive");
        x.c.s(v9_5, 0);
        androidx.constraintlayout.widget.ConstraintLayout v8_1 = p8.clLiving;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "clLiving");
        x.c.s(v8_1, 1);
        kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$setupViews$5$1(0), 3, 0);
        return;
    }

    public static final void C(com.yunke.live.databinding.FloatWindowBinding p8, android.widget.CompoundButton p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "<anonymous parameter 0>");
        com.yunke.api.live.LiveConfig.a.x0(p10);
        if (p10 == null) {
            kotlinx.coroutines.u1 v10_1 = p8.scrollView;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "scrollView");
            x.c.e(v10_1);
            p8.tvDanmu.setText(com.yunke.live.R$string.window_show_danmu);
            kotlinx.coroutines.u1 v10_3 = com.yunke.rpa.windows.t0.d;
            if (v10_3 != null) {
                kotlinx.coroutines.u1$a.b(v10_3, 0, 1, 0);
            }
        } else {
            kotlinx.coroutines.u1 v10_4 = p8.scrollView;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "scrollView");
            x.c.r(v10_4);
            p8.tvDanmu.setText(com.yunke.live.R$string.window_hide_danmu);
            kotlinx.coroutines.u1 v10_6 = com.yunke.rpa.windows.t0.d;
            if (v10_6 != null) {
                kotlinx.coroutines.u1$a.b(v10_6, 0, 1, 0);
            }
            com.yunke.rpa.windows.t0.d = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$startReceiveMsg$1(p8, 0), 3, 0);
        }
        com.yunke.rpa.windows.t0.D(p8);
        return;
    }

    public static void D(com.yunke.live.databinding.FloatWindowBinding p2)
    {
        int v0_1 = p2.ivExpand.getContext();
        if ((!com.yunke.rpa.windows.t0.l) || ((p2.scrollView.getVisibility() != 0) && ((p2.llPostDanmu.getVisibility() != 0) && ((p2.llContrast.getVisibility() != 0) && ((p2.llMicVolume.getVisibility() != 0) && (p2.llSpeakerDelay.getVisibility() != 0)))))) {
            int v2_3 = com.yunke.rpa.windows.t0.b;
            if (v2_3 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_3.T(com.android.lib.base.utils.j.b(v0_1, 83));
            }
            int v2_4 = com.yunke.rpa.windows.t0.b;
            if (v2_4 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_4.W((com.android.lib.base.utils.c.a.b(v0_1) / 2));
            }
        } else {
            int v2_5 = com.yunke.rpa.windows.t0.b;
            if (v2_5 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_5.T(com.android.lib.base.utils.c.a.b(v0_1));
                return;
            }
        }
        return;
    }

    public static final Object a(com.yunke.rpa.windows.t0 p4, String p5, String p6, com.yunke.api.live.model.LiveInfo p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        com.yunke.rpa.windows.LiveFloatWindow$sendDanmuTestRequest$1 v0_1;
        p4.getClass();
        if (!(p8 instanceof com.yunke.rpa.windows.LiveFloatWindow$sendDanmuTestRequest$1)) {
            v0_1 = new com.yunke.rpa.windows.LiveFloatWindow$sendDanmuTestRequest$1(p4, p8);
        } else {
            v0_1 = ((com.yunke.rpa.windows.LiveFloatWindow$sendDanmuTestRequest$1) p8);
            int v1_2 = ((com.yunke.rpa.windows.LiveFloatWindow$sendDanmuTestRequest$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.rpa.windows.LiveFloatWindow$sendDanmuTestRequest$1) p8).label = (v1_2 - -2147483648);
            }
        }
        Object v4_1 = v0_1.result;
        Object v8_1 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = v0_1.label;
        try {
            if (v1_1 == 0) {
                kotlin.e.b(v4_1);
                Object v4_4;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getHumanType(), "baidu")) {
                    v4_4 = 0;
                } else {
                    v4_4 = new com.yunke.rpa.data.b();
                }
                if (v4_4 != null) {
                    int v5_1 = Integer.parseInt(p5);
                    v0_1.label = 1;
                    if (v4_4.c(v5_1, p6, v0_1) == v8_1) {
                        return v8_1;
                    }
                }
            } else {
                if (v1_1 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.e.b(v4_1);
                }
            }
        } catch (Object v4_9) {
            timber.log.Timber.a.s(v4_9);
        }
        return kotlin.l.a;
    }

    public static void b()
    {
        kotlinx.coroutines.u1 v0_0 = com.yunke.rpa.windows.t0.d;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        com.yunke.rpa.windows.t0.d = 0;
        kotlinx.coroutines.u1 v0_4 = com.yunke.rpa.windows.t0.g;
        if (v0_4 != null) {
            kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
        }
        com.yunke.rpa.windows.t0.g = 0;
        kotlinx.coroutines.u1 v0_1 = com.yunke.rpa.windows.t0.b;
        if (v0_1 != null) {
            v0_1.h();
        }
        kotlinx.coroutines.u1 v0_2 = com.yunke.rpa.windows.t0.e;
        if (v0_2 != null) {
            kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
        }
        com.yunke.rpa.windows.t0.e = 0;
        kotlinx.coroutines.u1 v0_3 = com.yunke.rpa.windows.t0.f;
        if (v0_3 != null) {
            kotlinx.coroutines.u1$a.b(v0_3, 0, 1, 0);
        }
        com.yunke.rpa.windows.t0.f = 0;
        return;
    }

    public static final void c(int p8)
    {
        com.yunke.live.business.DirectorController v0_0 = com.yunke.rpa.windows.t0.h;
        if (v0_0 != null) {
            kotlinx.coroutines.u1$a.b(v0_0, 0, 1, 0);
        }
        if (com.yunke.rpa.windows.t0.k == 0) {
            com.yunke.rpa.windows.t0.j = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().i();
        }
        kotlinx.coroutines.u1 v8_2 = kotlin.ranges.a.l((com.yunke.rpa.windows.t0.k + p8), -10, 10);
        com.yunke.rpa.windows.t0.k = v8_2;
        com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().B(kotlin.ranges.a.l(((v8_2 * 10) + com.yunke.rpa.windows.t0.j), 0, 1000));
        com.yunke.rpa.windows.t0.o();
        com.yunke.rpa.windows.t0.h = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$adjustFineOffset$1(0), 3, 0);
        return;
    }

    public static void d(android.content.Context p14, com.yunke.live.databinding.FloatWindowBinding p15)
    {
        p15.ivExpand.setOnClickListener(new com.yunke.rpa.windows.b0(p15));
        p15.tvOpenLive.setOnClickListener(new com.yunke.rpa.windows.r0());
        p15.tvClose.setOnClickListener(new com.yunke.rpa.windows.s0());
        p15.tvCloseLive.setOnClickListener(new com.yunke.rpa.windows.c0());
        p15.tvStopLive.setOnClickListener(new com.yunke.rpa.windows.d0(p15));
        p15.tvDanmu.setOnCheckedChangeListener(new com.yunke.rpa.windows.e0(p15));
        p15.tvTestDanmu.setOnCheckedChangeListener(new com.yunke.rpa.windows.f0(p15));
        p15.etInputDanmu.setOnClickListener(new com.yunke.rpa.windows.g0(p15));
        p15.etInputDanmu.setOnFocusChangeListener(new com.yunke.rpa.windows.h0(p15));
        boolean v2_32 = p15.tvReCreatePlayer;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_32, "tvReCreatePlayer");
        x.c.n(v2_32, 0, new com.yunke.rpa.windows.LiveFloatWindow$setupViews$10(p14), 1, 0);
        android.widget.TextView v8_0 = p15.tvScriptTtsControl;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "tvScriptTtsControl");
        x.c.n(v8_0, 0, new com.yunke.rpa.windows.LiveFloatWindow$setupViews$11(p14), 1, 0);
        p15.tvPauseDigitalPerson.setOnCheckedChangeListener(new com.yunke.rpa.windows.i0(p15, p14));
        p15.tvVoicePause.setOnCheckedChangeListener(new com.yunke.rpa.windows.k0(p14, p15));
        p15.tvMic.setOnCheckedChangeListener(new com.yunke.rpa.windows.l0(p15));
        p15.tvContrast.setOnCheckedChangeListener(new com.yunke.rpa.windows.m0(p15));
        p15.tvContrastRestore.setOnClickListener(new com.yunke.rpa.windows.n0());
        p15.seekBarContrast.setOnSeekBarChangeListener(new com.yunke.rpa.windows.w(p15));
        p15.tvContrastRestore.setOnClickListener(new com.yunke.rpa.windows.o0(p15));
        p15.seekBarVolume.setOnSeekBarChangeListener(new com.yunke.rpa.windows.x(p15));
        p15.tvSpeakerDelay.setOnCheckedChangeListener(new com.yunke.rpa.windows.p0(p15, p14));
        boolean v2_33 = p15.btnAudioSlower;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_33, "btnAudioSlower");
        x.c.n(v2_33, 0, com.yunke.rpa.windows.LiveFloatWindow$setupViews$21.INSTANCE, 1, 0);
        android.widget.TextView v8_1 = p15.btnAudioFaster;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "btnAudioFaster");
        x.c.n(v8_1, 0, com.yunke.rpa.windows.LiveFloatWindow$setupViews$22.INSTANCE, 1, 0);
        String v0_1 = p15.tvSaveBaselineK;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvSaveBaselineK");
        x.c.n(v0_1, 0, new com.yunke.rpa.windows.LiveFloatWindow$setupViews$23(p14), 1, 0);
        p15.tvSaveBaselineK.setOnLongClickListener(new com.yunke.rpa.windows.q0(p14));
        boolean v2_0 = p15.btnPostDanmu;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "btnPostDanmu");
        x.c.n(v2_0, 0, new com.yunke.rpa.windows.LiveFloatWindow$setupViews$25(p14, p15), 1, 0);
        android.widget.CheckBox v14_3 = com.yunke.live.YKLiveService.Companion.getInstance().getLivingInfo();
        String v0_5 = 0;
        if ((v14_3 == null) || (v14_3.isNewInfo() != 1)) {
            android.widget.CheckBox v14_6;
            boolean v2_2 = p15.tvMic;
            if (com.yunke.api.live.LiveConfig.a.K()) {
                v14_6 = 1;
            } else {
                if (v14_3 != null) {
                    android.widget.CheckBox v14_4 = v14_3.getTaskInfo();
                    if ((v14_4 != null) && (v14_4.getLiveRadio() == 1)) {
                    }
                }
                v14_6 = 0;
            }
            v2_2.setChecked(v14_6);
        } else {
            android.widget.CheckBox v14_9;
            if (v14_3.getTaskInfo().getLiveRadio() != 1) {
                v14_9 = 0;
            } else {
                v14_9 = 1;
            }
            p15.tvMic.setChecked(v14_9);
        }
        boolean v2_13;
        boolean v2_4 = com.yunke.api.live.LiveConfig.a;
        p15.tvDanmu.setChecked(v2_4.A());
        p15.seekBarContrast.setProgress(((int) ((v2_4.j() * ((float) 100)) - ((float) 50))));
        android.widget.CheckBox v14_12 = p15.llMicVolume;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_12, "llMicVolume");
        if ((!com.yunke.rpa.windows.t0.l) || (!p15.tvMic.isChecked())) {
            v2_13 = 0;
        } else {
            v2_13 = 1;
        }
        boolean v2_22;
        x.c.s(v14_12, v2_13);
        android.widget.CheckBox v14_13 = p15.layoutContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_13, "layoutContent");
        x.c.s(v14_13, com.yunke.rpa.windows.t0.l);
        android.widget.CheckBox v14_14 = p15.layoutContentLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_14, "layoutContentLive");
        x.c.s(v14_14, com.yunke.rpa.windows.t0.l);
        android.widget.CheckBox v14_15 = p15.scrollView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_15, "scrollView");
        if ((!com.yunke.rpa.windows.t0.l) || (!p15.tvDanmu.isChecked())) {
            v2_22 = 0;
        } else {
            v2_22 = 1;
        }
        boolean v2_27;
        x.c.s(v14_15, v2_22);
        android.widget.CheckBox v14_16 = p15.llContrast;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_16, "llContrast");
        if ((!com.yunke.rpa.windows.t0.l) || (!p15.tvContrast.isChecked())) {
            v2_27 = 0;
        } else {
            v2_27 = 1;
        }
        x.c.s(v14_16, v2_27);
        android.widget.CheckBox v14_17 = p15.llSpeakerDelay;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_17, "llSpeakerDelay");
        if ((com.yunke.rpa.windows.t0.l) && (p15.tvSpeakerDelay.isChecked())) {
            v0_5 = 1;
        }
        x.c.s(v14_17, v0_5);
        com.yunke.rpa.windows.t0.m(p15, ((com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState) com.yunke.live.business.director.studio.engine.script.LiveScriptTtsBridge.a.b().getValue()));
        if (!com.yunke.api.home.a.a.a()) {
            android.widget.CheckBox v14_24 = p15.tvPauseDigitalPerson;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_24, "tvPauseDigitalPerson");
            x.c.s(v14_24, 1);
        }
        com.yunke.rpa.windows.t0.A(p15);
        return;
    }

    public static final void e(android.content.Context p1, com.yunke.live.databinding.FloatWindowBinding p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "buttonView");
        com.yunke.live.business.DirectorController v0_1 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController();
        if (!p4) {
            v0_1.y();
            p2.tvVoicePause.setText(com.yunke.live.R$string.window_voice_pause);
            return;
        } else {
            if (v0_1.k()) {
                v0_1.v();
                p2.tvVoicePause.setText(com.yunke.live.R$string.window_voice_resume);
                return;
            } else {
                p3.setChecked(0);
                com.android.lib.base.utils.l.a.d(p1, "当前没有可暂停的语音");
                return;
            }
        }
    }

    public static final void f(android.view.View p2)
    {
        int v2_0 = com.yunke.api.live.LiveConfig.a;
        v2_0.e0(1065353216);
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putInt("app_contrast_factor", ((int) (v2_0.j() * ((float) 10))));
        return;
    }

    public static void g(com.yunke.base.YKAppContext p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        com.yunke.rpa.windows.t0.l = 0;
        if (com.yunke.rpa.windows.t0.b == null) {
            int v1_14 = p10.getApplicationContext();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_14, "null cannot be cast to non-null type android.app.Application");
            int v1_3 = e1.g.a0(((android.app.Application) v1_14));
            boolean v4_5 = com.yunke.live.databinding.FloatWindowBinding.inflate(android.view.LayoutInflater.from(p10), 0, 0);
            com.yunke.rpa.windows.t0.c = v4_5;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_5);
            v1_3.I(v4_5.getRoot());
            boolean v4_7 = com.yunke.rpa.windows.t0.c;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_7);
            com.yunke.rpa.windows.t0.d(p10, v4_7);
            v1_3.S("task_setting");
            v1_3.J();
            v1_3.N(1);
            v1_3.W((com.android.lib.base.utils.c.a.b(p10) / 2));
            com.yunke.rpa.windows.t0.b = v1_3;
        }
        android.widget.CheckBox v10_17 = com.yunke.rpa.windows.t0.b;
        if ((v10_17 == null) || (v10_17.t() != 1)) {
            android.widget.CheckBox v10_19 = com.yunke.rpa.windows.t0.b;
            if (v10_19 != null) {
                int v1_7 = v10_19.m();
                if (v1_7 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
                    android.widget.CheckBox v10_20 = v10_19.k();
                    if (v10_20 != null) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_20);
                        android.widget.CheckBox v10_21 = com.yunke.live.YKLiveService.Companion;
                        int v1_9 = v10_21.getInstance().isLiving();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.rpa.windows.t0.m, Boolean.valueOf(v1_9))) {
                            boolean v4_12 = com.yunke.rpa.windows.t0.c;
                            if (v4_12) {
                                boolean v4_13 = v4_12.clLive;
                                if (v4_13) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_13);
                                    x.c.s(v4_13, (v1_9 ^ 1));
                                }
                            }
                            boolean v4_14 = com.yunke.rpa.windows.t0.c;
                            if (v4_14) {
                                boolean v4_15 = v4_14.clLiving;
                                if (v4_15) {
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v4_15);
                                    x.c.s(v4_15, v1_9);
                                }
                            }
                            com.yunke.rpa.windows.t0.m = Boolean.valueOf(v1_9);
                            android.widget.CheckBox v10_23 = v10_21.getInstance().getLivingInfo();
                            if ((v10_23 == null) || (v10_23.isNewInfo() != 1)) {
                                int v1_13;
                                int v1_12 = com.yunke.rpa.windows.t0.c;
                                if (v1_12 == 0) {
                                    v1_13 = 0;
                                } else {
                                    v1_13 = v1_12.tvMic;
                                }
                                if (v1_13 != 0) {
                                    android.widget.CheckBox v10_2;
                                    if (com.yunke.api.live.LiveConfig.a.K()) {
                                        v10_2 = 1;
                                    } else {
                                        if (v10_23 != null) {
                                            android.widget.CheckBox v10_24 = v10_23.getTaskInfo();
                                            if ((v10_24 != null) && (v10_24.getLiveRadio() == 1)) {
                                            }
                                        }
                                        v10_2 = 0;
                                    }
                                    v1_13.setChecked(v10_2);
                                }
                            } else {
                                int v1_1;
                                int v1_0 = com.yunke.rpa.windows.t0.c;
                                if (v1_0 == 0) {
                                    v1_1 = 0;
                                } else {
                                    v1_1 = v1_0.tvMic;
                                }
                                if (v1_1 != 0) {
                                    android.widget.CheckBox v10_5;
                                    if (v10_23.getTaskInfo().getLiveRadio() != 1) {
                                        v10_5 = 0;
                                    } else {
                                        v10_5 = 1;
                                    }
                                    v1_1.setChecked(v10_5);
                                }
                            }
                            android.widget.CheckBox v10_7;
                            android.widget.CheckBox v10_6 = com.yunke.rpa.windows.t0.c;
                            if (v10_6 == null) {
                                v10_7 = 0;
                            } else {
                                v10_7 = v10_6.tvVoicePause;
                            }
                            if (v10_7 != null) {
                                v10_7.setChecked(0);
                            }
                            android.widget.CheckBox v10_8 = com.yunke.rpa.windows.t0.c;
                            if (v10_8 != null) {
                                android.widget.CheckBox v10_9 = v10_8.tvVoicePause;
                                if (v10_9 != null) {
                                    v10_9.setText(com.yunke.live.R$string.window_voice_pause);
                                }
                            }
                        }
                    }
                }
            }
            android.widget.CheckBox v10_10 = com.yunke.rpa.windows.t0.g;
            if (v10_10 != null) {
                kotlinx.coroutines.u1$a.b(v10_10, 0, 1, 0);
            }
            com.yunke.rpa.windows.t0.g = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.a(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$startLiveStateObserve$1(0), 3, 0);
            android.widget.CheckBox v10_12 = com.yunke.rpa.windows.t0.c;
            if (v10_12 != null) {
                int v0_2 = com.yunke.rpa.windows.t0.e;
                if (v0_2 != 0) {
                    kotlinx.coroutines.u1$a.b(v0_2, 0, 1, 0);
                }
                com.yunke.rpa.windows.t0.e = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$startReceivePlayState$1(v10_12, 0), 3, 0);
                int v0_4 = com.yunke.rpa.windows.t0.f;
                if (v0_4 != 0) {
                    kotlinx.coroutines.u1$a.b(v0_4, 0, 1, 0);
                }
                com.yunke.rpa.windows.t0.f = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$startObserveScriptTtsControl$1(v10_12, 0), 3, 0);
                if (!com.yunke.api.home.a.a.a()) {
                    int v0_8 = v10_12.tvPauseDigitalPerson;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "tvPauseDigitalPerson");
                    x.c.s(v0_8, 1);
                }
                com.yunke.rpa.windows.t0.A(v10_12);
            }
            android.widget.CheckBox v10_13 = com.yunke.rpa.windows.t0.b;
            if (v10_13 != null) {
                v10_13.Y();
            }
            return;
        } else {
            int v0_9 = new Object[0];
            timber.log.Timber.a.r("悬浮窗已经显示", v0_9);
            return;
        }
    }

    public static void h(com.yunke.live.databinding.FloatWindowBinding p2)
    {
        android.widget.EditText v0_0 = com.yunke.rpa.windows.t0.b;
        if (v0_0 != null) {
            v0_0.N(0);
        }
        android.widget.EditText v0_4 = com.yunke.rpa.windows.t0.b;
        if (v0_4 != null) {
            v0_4.g(32);
        }
        android.widget.EditText v0_5 = com.yunke.rpa.windows.t0.b;
        if (v0_5 != null) {
            v0_5.R(32);
        }
        p2.etInputDanmu.setFocusable(1);
        p2.etInputDanmu.setFocusableInTouchMode(1);
        p2.etInputDanmu.post(new com.yunke.rpa.windows.j0(p2));
        return;
    }

    public static final void i(com.yunke.live.databinding.FloatWindowBinding p1, android.content.Context p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "buttonView");
        com.yunke.live.business.DirectorController v0_1 = com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController();
        if (!p4) {
            v0_1.z();
            p1.tvPauseDigitalPerson.setText("暂停数字人");
            return;
        } else {
            if (!v0_1.w()) {
                p3.setChecked(0);
                com.android.lib.base.utils.l.a.d(p2, "暂停数字人失败，请稍后再试");
                return;
            } else {
                p1.tvPauseDigitalPerson.setText("恢复数字人");
                return;
            }
        }
    }

    public static final void j(com.yunke.live.databinding.FloatWindowBinding p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$binding");
        com.yunke.rpa.windows.t0.h(p0);
        return;
    }

    public static final void k(com.yunke.live.databinding.FloatWindowBinding p0, android.view.View p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$binding");
        if (p2) {
            com.yunke.rpa.windows.t0.h(p0);
        }
        return;
    }

    public static final void l(com.yunke.live.databinding.FloatWindowBinding p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        if (p5 == null) {
            String v5_3;
            String v5_2 = p3.etInputDanmu.getContext().getSystemService("input_method");
            if (!(v5_2 instanceof android.view.inputmethod.InputMethodManager)) {
                v5_3 = 0;
            } else {
                v5_3 = ((android.view.inputmethod.InputMethodManager) v5_2);
            }
            if (v5_3 != null) {
                v5_3.hideSoftInputFromWindow(p3.etInputDanmu.getWindowToken(), 0);
            }
            p3.etInputDanmu.clearFocus();
            e1.g v4_2 = p3.llPostDanmu;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "llPostDanmu");
            x.c.e(v4_2);
            p3.tvTestDanmu.setText("开启播报");
            e1.g v4_4 = com.yunke.rpa.windows.t0.b;
            if (v4_4 != null) {
                v4_4.N(1);
            }
        } else {
            String v5_5 = p3.llPostDanmu;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "llPostDanmu");
            x.c.r(v5_5);
            p3.tvTestDanmu.setText("关闭播报");
            String v5_7 = com.yunke.rpa.windows.t0.b;
            if (v5_7 != null) {
                v5_7.N(0);
            }
            e1.g v4_6 = com.yunke.rpa.windows.t0.b;
            if (v4_6 != null) {
                v4_6.g(32);
            }
            e1.g v4_7 = com.yunke.rpa.windows.t0.b;
            if (v4_7 != null) {
                v4_7.R(32);
            }
            p3.etInputDanmu.setFocusable(1);
            p3.etInputDanmu.setFocusableInTouchMode(1);
        }
        com.yunke.rpa.windows.t0.D(p3);
        return;
    }

    public static void m(com.yunke.live.databinding.FloatWindowBinding p5, com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState p6)
    {
        String v1_15;
        android.widget.TextView v0_0 = p5.tvScriptTtsControl;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "tvScriptTtsControl");
        int v2 = 0;
        if (p6 == com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.UNAVAILABLE) {
            v1_15 = 0;
        } else {
            v1_15 = 1;
        }
        String v1_5;
        x.c.s(v0_0, v1_15);
        android.widget.TextView v0_1 = p5.tvScriptTtsControl;
        String v1_2 = com.yunke.rpa.windows.s.a[p6.ordinal()];
        if ((v1_2 == 1) || (v1_2 == 2)) {
            v1_5 = p5.tvScriptTtsControl.getContext().getString(com.yunke.live.R$string.window_script_tts_pause);
        } else {
            if (v1_2 == 3) {
                v1_5 = p5.tvScriptTtsControl.getContext().getString(com.yunke.live.R$string.window_script_tts_pause_pending);
            } else {
                if (v1_2 == 4) {
                    v1_5 = p5.tvScriptTtsControl.getContext().getString(com.yunke.live.R$string.window_script_tts_resume);
                } else {
                    if (v1_2 != 5) {
                        throw new kotlin.NoWhenBranchMatchedException();
                    } else {
                        v1_5 = p5.tvScriptTtsControl.getContext().getString(com.yunke.live.R$string.window_script_tts_resuming);
                    }
                }
            }
        }
        v0_1.setText(v1_5);
        if ((p6 == com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PLAYING) || (p6 == com.yunke.live.business.director.studio.engine.script.ScriptTtsControlState.PAUSED)) {
            v2 = 1;
        }
        int v6_2;
        p5.tvScriptTtsControl.setEnabled(v2);
        kotlin.NoWhenBranchMatchedException v5_3 = p5.tvScriptTtsControl;
        if (!v5_3.isEnabled()) {
            v6_2 = 1060320051;
        } else {
            v6_2 = 1065353216;
        }
        v5_3.setAlpha(v6_2);
        return;
    }

    public static final boolean n(android.content.Context p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "$context");
        String v9_4 = com.yunke.rpa.windows.t0.h;
        if (v9_4 != null) {
            kotlinx.coroutines.u1$a.b(v9_4, 0, 1, 0);
        }
        String v9_10 = com.yunke.api.live.LiveConfig.a;
        v9_10.d();
        com.yunke.live.business.avsync.AvSyncLog.a.n("CAL", new kotlin.Pair[] {kotlin.f.a("k", Integer.valueOf(v9_10.g())), kotlin.f.a("action", "clear"), kotlin.f.a("model", android.os.Build.MODEL)}));
        com.android.lib.base.utils.l.a.d(p8, "已恢复默认对齐值");
        com.yunke.rpa.windows.t0.k = 0;
        kotlinx.coroutines.u1 v8_2 = com.yunke.rpa.windows.t0.c;
        if (v8_2 != null) {
            v8_2.tvFineStatus.setText("已对齐");
            v8_2.tvFineHint.setText("调整后停 1 秒自动保存");
        }
        kotlinx.coroutines.u1 v8_4 = com.yunke.rpa.windows.t0.c;
        if (v8_4 != null) {
            kotlinx.coroutines.u1 v8_5 = v8_4.tvSaveBaselineK;
            if (v8_5 != null) {
                v8_5.setText("已重置");
                kotlinx.coroutines.u1 v8_6 = com.yunke.rpa.windows.t0.i;
                if (v8_6 != null) {
                    kotlinx.coroutines.u1$a.b(v8_6, 0, 1, 0);
                }
                com.yunke.rpa.windows.t0.i = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$flashBaselineKText$1(0), 3, 0);
            }
        }
        return 1;
    }

    public static void o()
    {
        android.widget.TextView v0_0 = com.yunke.rpa.windows.t0.c;
        if (v0_0 != null) {
            String v1_3 = com.yunke.rpa.windows.t0.k;
            if (v1_3 != null) {
                String v1_0;
                StringBuilder v2_2 = (v1_3 * 10);
                android.widget.TextView v3 = v0_0.tvFineStatus;
                if (v1_3 <= null) {
                    String v1_8 = (- v2_2);
                    StringBuilder v2_0 = new StringBuilder();
                    v2_0.append("声音提前 ");
                    v2_0.append(v1_8);
                    v2_0.append(" 毫秒");
                    v1_0 = v2_0.toString();
                } else {
                    String v1_2 = new StringBuilder();
                    v1_2.append("声音延后 ");
                    v1_2.append(v2_2);
                    v1_2.append(" 毫秒");
                    v1_0 = v1_2.toString();
                }
                String v1_5;
                v3.setText(v1_0);
                if (com.yunke.rpa.windows.t0.k <= 0) {
                    v1_5 = "正在补偿：声音太慢";
                } else {
                    v1_5 = "正在补偿：声音太快";
                }
                v0_0.tvFineHint.setText(v1_5);
                return;
            } else {
                v0_0.tvFineStatus.setText("已对齐");
                v0_0.tvFineHint.setText("调整后停 1 秒自动保存");
                return;
            }
        } else {
            return;
        }
    }

    public static void p(int p18)
    {
        kotlinx.coroutines.u1 v0_0 = (p18 * 10);
        int v1_0 = com.yunke.live.YKLiveService.Companion;
        int v2_12 = v1_0.getInstance().getDirectorController().f();
        if (v2_12 >= 0) {
            int v4_1;
            int v8_0 = com.yunke.api.live.LiveConfig.a;
            int v9_2 = kotlin.ranges.a.l((v8_0.g() + v0_0), 0, 1000);
            v8_0.N(v9_2);
            int v1_13 = v1_0.getInstance().getDirectorController().i();
            kotlin.Pair v12 = kotlin.f.a("k", Integer.valueOf(v9_2));
            kotlin.f.a("d_cur", Integer.valueOf(v1_13));
            kotlin.f.a("ema_l", Integer.valueOf(v2_12));
            kotlin.f.a("model", android.os.Build.MODEL);
            kotlin.f.a("source", "fine_merge");
            com.yunke.live.business.avsync.AvSyncLog.a.n("CAL", new kotlin.Pair[] {v12, kotlin.f.a("offset", Integer.valueOf(v0_0))}));
            int v2_11 = com.yunke.base.YKAppContext.Companion.getContext();
            if (v0_0 <= null) {
                v4_1 = "";
            } else {
                v4_1 = "+";
            }
            int v5_3 = new StringBuilder();
            v5_3.append("已微调");
            v5_3.append(v4_1);
            v5_3.append(v0_0);
            v5_3.append("ms 并入基线（K=");
            v5_3.append(v9_2);
            v5_3.append("）");
            com.android.lib.base.utils.l.a.d(v2_11, v5_3.toString());
        } else {
            v1_0.getInstance().getDirectorController().B(com.yunke.rpa.windows.t0.j);
            com.yunke.live.business.avsync.AvSyncLog.a.n("CAL_FAIL", new kotlin.Pair[] {kotlin.f.a("reason", "ema_not_ready"), kotlin.f.a("d_cur", Integer.valueOf(com.yunke.rpa.windows.t0.j)), kotlin.f.a("ema_l", Integer.valueOf(v2_12)), kotlin.f.a("source", "fine_merge")}));
            com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "开播几秒系统就绪后再微调");
        }
        com.yunke.rpa.windows.t0.k = 0;
        kotlinx.coroutines.u1 v0_2 = com.yunke.rpa.windows.t0.c;
        if (v0_2 != null) {
            v0_2.tvFineStatus.setText("已对齐");
            v0_2.tvFineHint.setText("调整后停 1 秒自动保存");
        }
        kotlinx.coroutines.u1 v0_5 = com.yunke.api.live.LiveConfig.a.g();
        int v1_7 = new StringBuilder();
        v1_7.append("K=");
        v1_7.append(v0_5);
        kotlinx.coroutines.u1 v0_6 = v1_7.toString();
        int v1_8 = com.yunke.rpa.windows.t0.c;
        if (v1_8 != 0) {
            int v1_9 = v1_8.tvSaveBaselineK;
            if (v1_9 != 0) {
                v1_9.setText(v0_6);
                kotlinx.coroutines.u1 v0_7 = com.yunke.rpa.windows.t0.i;
                if (v0_7 != null) {
                    kotlinx.coroutines.u1$a.b(v0_7, 0, 1, 0);
                }
                com.yunke.rpa.windows.t0.i = kotlinx.coroutines.g.b(com.yunke.base.app.AppScopeKt.c(), 0, 0, new com.yunke.rpa.windows.LiveFloatWindow$flashBaselineKText$1(0), 3, 0);
            }
        }
        return;
    }

    public static final void q(android.view.View p0)
    {
        k3.a v0_2 = com.yunke.live.YKLiveService.Companion.getInstance().getMHomeUICallback();
        if (v0_2 != null) {
            v0_2.r();
        }
        return;
    }

    public static final void r(com.yunke.live.databinding.FloatWindowBinding p2)
    {
        int v0_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$binding");
        p2.etInputDanmu.requestFocus();
        int v0_5 = p2.etInputDanmu.getContext().getSystemService("input_method");
        if (!(v0_5 instanceof android.view.inputmethod.InputMethodManager)) {
            v0_1 = 0;
        } else {
            v0_1 = ((android.view.inputmethod.InputMethodManager) v0_5);
        }
        if (v0_1 != 0) {
            v0_1.showSoftInput(p2.etInputDanmu, 1);
            return;
        } else {
            return;
        }
    }

    public static final void s(com.yunke.live.databinding.FloatWindowBinding p1, android.content.Context p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "<anonymous parameter 0>");
        if (p4) {
            com.yunke.rpa.windows.t0.w(p1);
            if (!com.yunke.live.YKLiveService.Companion.getInstance().getDirectorController().l()) {
                com.android.lib.base.utils.l.a.d(p2, "当前没有可调节的视频/数字人");
            }
        }
        int v3_7;
        androidx.appcompat.widget.LinearLayoutCompat v2_1 = p1.llSpeakerDelay;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "llSpeakerDelay");
        if ((!com.yunke.rpa.windows.t0.l) || (!p4)) {
            v3_7 = 0;
        } else {
            v3_7 = 1;
        }
        x.c.s(v2_1, v3_7);
        com.yunke.rpa.windows.t0.D(p1);
        return;
    }

    public static final void t(com.yunke.live.databinding.FloatWindowBinding p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        p1.seekBarContrast.setProgress(50);
        int v1_5 = com.yunke.api.live.LiveConfig.a;
        v1_5.e0(1065353216);
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putInt("app_contrast_factor", ((int) (v1_5.j() * ((float) 10))));
        return;
    }

    public static final void u(com.yunke.live.databinding.FloatWindowBinding p6, android.widget.CompoundButton p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "<anonymous parameter 0>");
        androidx.appcompat.widget.LinearLayoutCompat v7_1 = com.yunke.live.YKLiveService.Companion;
        String v0_10 = v7_1.getInstance().getLivingInfo();
        String v2 = 1;
        if ((v0_10 == null) || (v0_10.isNewInfo() != 1)) {
            String v3_1 = com.yunke.api.live.LiveConfig.a;
            p6.seekBarVolume.setProgress(((int) (v3_1.x() * ((float) 100))));
            p6.tvVolume.setText(String.valueOf(((int) (v3_1.x() * ((float) 100)))));
        } else {
            int v4_5;
            String v3_4 = p6.seekBarVolume;
            int v4_4 = v0_10.getTaskInfo().getMicVolume();
            float v5_0 = 0;
            if (v4_4 == 0) {
                v4_5 = 0;
            } else {
                v4_5 = v4_4.floatValue();
            }
            v3_4.setProgress(((int) (v4_5 * ((float) 100))));
            String v3_5 = p6.tvVolume;
            String v0_5 = v0_10.getTaskInfo().getMicVolume();
            if (v0_5 != null) {
                v5_0 = v0_5.floatValue();
            }
            v3_5.setText(String.valueOf(((int) (v5_0 * ((float) 100)))));
        }
        if (!p8) {
            p6.tvMic.setText(com.yunke.live.R$string.window_mic_enable);
            v7_1.getInstance().changePickUp(0);
        } else {
            p6.tvMic.setText(com.yunke.live.R$string.window_mic_disable);
            v7_1.getInstance().changePickUp(1);
            if (com.yunke.live.business.HeadsetDetectionManager.a.e()) {
                com.android.lib.base.utils.l.a.d(com.yunke.base.YKAppContext.Companion.getContext(), "使用内录器无法收音");
            }
        }
        androidx.appcompat.widget.LinearLayoutCompat v7_7 = p6.llMicVolume;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "llMicVolume");
        if ((!com.yunke.rpa.windows.t0.l) || (!p8)) {
            v2 = 0;
        }
        x.c.s(v7_7, v2);
        com.yunke.rpa.windows.t0.D(p6);
        return;
    }

    public static final void v(android.view.View p1)
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().showDebugWindow(0);
        return;
    }

    public static void w(com.yunke.live.databinding.FloatWindowBinding p3)
    {
        com.yunke.rpa.windows.t0.k = 0;
        p3.tvFineStatus.setText("已对齐");
        p3.tvFineHint.setText("调整后停 1 秒自动保存");
        android.widget.TextView v3_1 = p3.tvSaveBaselineK;
        String v0_1 = com.yunke.api.live.LiveConfig.a.g();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("对齐基准 K=");
        v1_1.append(v0_1);
        v1_1.append(" · 长按恢复默认");
        v3_1.setText(v1_1.toString());
        return;
    }

    public static final void x(com.yunke.live.databinding.FloatWindowBinding p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$binding");
        android.widget.CheckBox v4_12 = com.yunke.live.YKLiveService.Companion.getInstance().isLiving();
        String v0_4 = p3.clLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "clLive");
        x.c.s(v0_4, (v4_12 ^ 1));
        String v0_1 = p3.clLiving;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "clLiving");
        x.c.s(v0_1, v4_12);
        android.widget.CheckBox v4_3 = com.yunke.rpa.windows.t0.l;
        com.yunke.rpa.windows.t0.l = (v4_3 ^ 1);
        String v0_3 = 0;
        if ((v4_3 != null) && (p3.tvTestDanmu.isChecked())) {
            p3.tvTestDanmu.setChecked(0);
        }
        boolean v1_6;
        android.widget.CheckBox v4_8 = p3.scrollView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "scrollView");
        if ((!com.yunke.rpa.windows.t0.l) || (!p3.tvDanmu.isChecked())) {
            v1_6 = 0;
        } else {
            v1_6 = 1;
        }
        boolean v1_11;
        x.c.s(v4_8, v1_6);
        android.widget.CheckBox v4_10 = p3.llContrast;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_10, "llContrast");
        if ((!com.yunke.rpa.windows.t0.l) || (!p3.tvContrast.isChecked())) {
            v1_11 = 0;
        } else {
            v1_11 = 1;
        }
        boolean v1_16;
        x.c.s(v4_10, v1_11);
        android.widget.CheckBox v4_11 = p3.llMicVolume;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "llMicVolume");
        if ((!com.yunke.rpa.windows.t0.l) || (!p3.tvMic.isChecked())) {
            v1_16 = 0;
        } else {
            v1_16 = 1;
        }
        boolean v1_21;
        x.c.s(v4_11, v1_16);
        android.widget.CheckBox v4_13 = p3.llSpeakerDelay;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "llSpeakerDelay");
        if ((!com.yunke.rpa.windows.t0.l) || (!p3.tvSpeakerDelay.isChecked())) {
            v1_21 = 0;
        } else {
            v1_21 = 1;
        }
        x.c.s(v4_13, v1_21);
        android.widget.CheckBox v4_14 = p3.layoutContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_14, "layoutContent");
        x.c.s(v4_14, com.yunke.rpa.windows.t0.l);
        android.widget.CheckBox v4_15 = p3.layoutContentLive;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "layoutContentLive");
        x.c.s(v4_15, com.yunke.rpa.windows.t0.l);
        android.widget.CheckBox v4_16 = p3.llPostDanmu;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_16, "llPostDanmu");
        if ((com.yunke.rpa.windows.t0.l) && (p3.tvTestDanmu.isChecked())) {
            v0_3 = 1;
        }
        x.c.s(v4_16, v0_3);
        com.yunke.rpa.windows.t0.D(p3);
        if (!com.yunke.api.home.a.a.a()) {
            android.widget.CheckBox v4_2 = p3.tvPauseDigitalPerson;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "tvPauseDigitalPerson");
            x.c.s(v4_2, 1);
        }
        com.yunke.rpa.windows.t0.A(p3);
        com.yunke.rpa.windows.t0.w(p3);
        return;
    }

    public static final void y(com.yunke.live.databinding.FloatWindowBinding p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$binding");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (p3 == null) {
            androidx.constraintlayout.widget.ConstraintLayout v3_1 = p1.llContrast;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "llContrast");
            x.c.e(v3_1);
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v3_2 = p1.llContrast;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "llContrast");
            x.c.r(v3_2);
        }
        com.yunke.rpa.windows.t0.D(p1);
        return;
    }

    public static final void z(android.view.View p1)
    {
        com.yunke.rpa.YKRpaService.Companion.getInstance().showDebugWindow(0);
        return;
    }
}
