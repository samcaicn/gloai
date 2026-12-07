package com.yunke.home.ui.liveStream.quicklive;
public final class DurationSettingDialog extends com.lxj.xpopup.core.BottomPopupView {
    public int A;
    public int B;
    public boolean C;
    public android.widget.CheckedTextView D;
    public android.widget.CheckedTextView E;
    public android.widget.CheckedTextView F;
    public android.widget.CheckedTextView G;
    public android.view.ViewGroup H;
    public android.widget.TextView I;
    public com.yunke.home.databinding.DialogDurationSettingBinding J;
    public com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$a w;
    public com.yunke.api.live.model.DurationUseType x;
    public int y;
    public int z;

    public DurationSettingDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.x = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.X(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.Z(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.Y(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.W(p0, p1);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.U(p0, p1);
        return;
    }

    public static synthetic void S(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog.V(p0, p1);
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.api.live.model.DurationUseType v1_2 = p0.D;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.x = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
            p0.d0();
            return;
        } else {
            return;
        }
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.api.live.model.DurationUseType v1_2 = p0.F;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.x = com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION;
            p0.d0();
            return;
        } else {
            return;
        }
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.api.live.model.DurationUseType v1_2 = p0.E;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.x = com.yunke.api.live.model.DurationUseType.CUSTOM;
            p0.d0();
            return;
        } else {
            return;
        }
    }

    public static final void X(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.api.live.model.DurationUseType v1_2 = p0.G;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
            v1_2 = 0;
        }
        if (!v1_2.isChecked()) {
            p0.x = com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION;
            p0.d0();
            return;
        } else {
            return;
        }
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$b.a[p3.x.ordinal()] != 1) {
            int v4_9 = p3.w;
            if (v4_9 != 0) {
                v4_9.a(p3.x, 0);
            }
        } else {
            int v4_1 = p3.J;
            com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$a v0_1 = 0;
            if (v4_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            int v4_5 = (v4_1.npStartHour.getValue() * 3600);
            com.yunke.home.databinding.DialogDurationSettingBinding v2 = p3.J;
            if (v2 != null) {
                v0_1 = v2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$a v0_5 = (v0_1.npStartMinute.getValue() * 60);
            com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$a v0_6 = p3.w;
            if (v0_6 != null) {
                v0_6.a(p3.x, (v4_5 + v0_5));
            }
        }
        p3.p();
        return;
    }

    public static final void Z(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static synthetic void b0(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog p9, com.yunke.api.live.model.DurationUseType p10, int p11, int p12, int p13, Integer p14, boolean p15, int p16, Object p17)
    {
        if ((p16 & 16) != 0) {
            p14 = Integer.valueOf(0);
        }
        boolean v8;
        if ((p16 & 32) == 0) {
            v8 = p15;
        } else {
            v8 = 0;
        }
        p9.a0(p10, p11, p12, p13, p14, v8);
        return;
    }

    public void D()
    {
        super.D();
        android.widget.CheckedTextView v0_37 = com.yunke.home.databinding.DialogDurationSettingBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_37, "bind(...)");
        this.J = v0_37;
        android.widget.CheckedTextView v0_2 = this.findViewById(com.yunke.home.R$id.ctv_play_by_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "findViewById(...)");
        this.D = ((android.widget.CheckedTextView) v0_2);
        android.widget.CheckedTextView v0_20 = this.findViewById(com.yunke.home.R$id.ctv_play_by_user);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "findViewById(...)");
        this.E = ((android.widget.CheckedTextView) v0_20);
        android.widget.CheckedTextView v0_24 = this.findViewById(com.yunke.home.R$id.ctv_play_by_audio);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_24, "findViewById(...)");
        this.F = ((android.widget.CheckedTextView) v0_24);
        android.widget.CheckedTextView v0_28 = this.findViewById(com.yunke.home.R$id.ctv_play_by_front_video);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_28, "findViewById(...)");
        this.G = ((android.widget.CheckedTextView) v0_28);
        android.widget.CheckedTextView v0_31 = this.findViewById(com.yunke.home.R$id.ll_play_duration);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_31, "findViewById(...)");
        this.H = ((android.view.ViewGroup) v0_31);
        android.widget.CheckedTextView v0_34 = this.findViewById(com.yunke.home.R$id.tv_play_duration);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_34, "findViewById(...)");
        this.I = ((android.widget.TextView) v0_34);
        android.widget.CheckedTextView v0_36 = this.D;
        android.widget.CheckedTextView v2 = 0;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
            v0_36 = 0;
        }
        v0_36.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.h0(this));
        android.widget.CheckedTextView v0_38 = this.F;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
            v0_38 = 0;
        }
        v0_38.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.i0(this));
        android.widget.CheckedTextView v0_39 = this.E;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
            v0_39 = 0;
        }
        v0_39.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.j0(this));
        android.widget.CheckedTextView v0_40 = this.G;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
            v0_40 = 0;
        }
        v0_40.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.k0(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.l0(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.m0(this));
        this.T();
        android.widget.CheckedTextView v0_48 = this.D;
        if (v0_48 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
            v0_48 = 0;
        }
        int[] v6_0;
        int v7 = 0;
        if (this.z <= 0) {
            v6_0 = 0;
        } else {
            v6_0 = 1;
        }
        v0_48.setEnabled(v6_0);
        android.widget.CheckedTextView v0_1 = this.F;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
            v0_1 = 0;
        }
        int[] v6_2;
        if (this.B <= 0) {
            v6_2 = 0;
        } else {
            v6_2 = 1;
        }
        v0_1.setEnabled(v6_2);
        android.widget.CheckedTextView v0_3 = this.G;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
            v0_3 = 0;
        }
        if (this.A > 0) {
            v7 = 1;
        }
        x.c.s(v0_3, v7);
        android.widget.CheckedTextView v0_6 = com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$b.a[this.x.ordinal()];
        if (v0_6 == 1) {
            android.widget.CheckedTextView v0_7 = this.E;
            if (v0_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
                v0_7 = 0;
            }
            v0_7.performClick();
        } else {
            if (v0_6 == 2) {
                android.widget.CheckedTextView v0_8 = this.D;
                if (v0_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                    v0_8 = 0;
                }
                if (v0_8.isEnabled()) {
                    android.widget.CheckedTextView v0_11 = this.D;
                    if (v0_11 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                        v0_11 = 0;
                    }
                    v0_11.performClick();
                }
            } else {
                if (v0_6 == 3) {
                    android.widget.CheckedTextView v0_12 = this.G;
                    if (v0_12 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
                        v0_12 = 0;
                    }
                    if (v0_12.isEnabled()) {
                        android.widget.CheckedTextView v0_14 = this.G;
                        if (v0_14 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
                            v0_14 = 0;
                        }
                        v0_14.performClick();
                    }
                } else {
                    if (v0_6 == 4) {
                        android.widget.CheckedTextView v0_16 = this.F;
                        if (v0_16 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
                            v0_16 = 0;
                        }
                        if (v0_16.isEnabled()) {
                            android.widget.CheckedTextView v0_18 = this.F;
                            if (v0_18 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
                                v0_18 = 0;
                            }
                            v0_18.performClick();
                        }
                    }
                }
            }
        }
        if (!this.C) {
            android.widget.CheckedTextView v9_1 = this.G;
            if (v9_1 != null) {
                v2 = v9_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
            }
            x.c.e(v2);
            return;
        } else {
            android.widget.CheckedTextView v0_21 = this.D;
            if (v0_21 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                v0_21 = 0;
            }
            v0_21.setText("跟随背景视频时长");
            android.widget.CheckedTextView v9_2 = this.G;
            if (v9_2 != null) {
                v2 = v9_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
            }
            x.c.r(v2);
            return;
        }
    }

    public final void T()
    {
        int v0_1 = new java.util.ArrayList();
        int v2_3 = 0;
        while (v2_3 < 48) {
            com.shawnlin.numberpicker.NumberPicker v3_9 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_3)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "format(...)");
            v0_1.add(v3_9);
            v2_3++;
        }
        int v2_0 = new java.util.ArrayList();
        com.shawnlin.numberpicker.NumberPicker v3_0 = 0;
        while (v3_0 < 60) {
            String v7_2 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_0)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "format(...)");
            v2_0.add(v7_2);
            v3_0++;
        }
        com.shawnlin.numberpicker.NumberPicker v3_1 = new String[0];
        int v0_3 = ((String[]) v0_1.toArray(v3_1));
        com.shawnlin.numberpicker.NumberPicker v3_2 = new String[0];
        int v2_2 = ((String[]) v2_0.toArray(v3_2));
        com.shawnlin.numberpicker.NumberPicker v3_3 = this.J;
        com.yunke.home.databinding.DialogDurationSettingBinding v4_0 = 0;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.npStartHour.setDisplayedValues(v0_3);
        int v0_4 = this.J;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.npStartMinute.setDisplayedValues(v2_2);
        int v0_6 = this.y;
        int v2_4 = (v0_6 / 3600);
        int v0_8 = ((v0_6 % 3600) / 60);
        com.shawnlin.numberpicker.NumberPicker v3_6 = this.J;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        v3_6.npStartHour.setValue(kotlin.ranges.a.l(v2_4, 0, 47));
        com.shawnlin.numberpicker.NumberPicker v9_1 = this.J;
        if (v9_1 != null) {
            v4_0 = v9_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_0.npStartMinute.setValue(kotlin.ranges.a.l(v0_8, 0, 59));
        return;
    }

    public final void a0(com.yunke.api.live.model.DurationUseType p2, int p3, int p4, int p5, Integer p6, boolean p7)
    {
        int v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "durationUseType");
        this.x = p2;
        this.y = p5;
        this.z = p3;
        this.A = p4;
        if (p6 == null) {
            v2_1 = 0;
        } else {
            v2_1 = p6.intValue();
        }
        this.B = v2_1;
        this.C = p7;
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog c0(com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final void d0()
    {
        android.view.ViewGroup v0_14 = com.yunke.home.ui.liveStream.quicklive.DurationSettingDialog$b.a[this.x.ordinal()];
        android.view.ViewGroup v10 = 0;
        if (v0_14 == 2) {
            android.view.ViewGroup v0_8 = this.D;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                v0_8 = 0;
            }
            v0_8.setChecked(1);
            android.view.ViewGroup v0_9 = this.E;
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
                v0_9 = 0;
            }
            v0_9.setChecked(0);
            android.view.ViewGroup v0_10 = this.F;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
                v0_10 = 0;
            }
            v0_10.setChecked(0);
            android.view.ViewGroup v0_12 = this.G;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
                v0_12 = 0;
            }
            v0_12.setChecked(0);
            android.view.ViewGroup v0_13 = this.I;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                v0_13 = 0;
            }
            v0_13.setText(a3.k.a(((long) this.z)));
            android.view.ViewGroup v11_3 = this.H;
            if (v11_3 != null) {
                v10 = v11_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("llPlayDuration");
            }
            x.c.e(v10);
            return;
        } else {
            if (v0_14 == 3) {
                android.view.ViewGroup v0_15 = this.G;
                if (v0_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
                    v0_15 = 0;
                }
                v0_15.setChecked(1);
                android.view.ViewGroup v0_16 = this.D;
                if (v0_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                    v0_16 = 0;
                }
                v0_16.setChecked(0);
                android.view.ViewGroup v0_17 = this.E;
                if (v0_17 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
                    v0_17 = 0;
                }
                v0_17.setChecked(0);
                android.view.ViewGroup v0_18 = this.F;
                if (v0_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
                    v0_18 = 0;
                }
                v0_18.setChecked(0);
                android.view.ViewGroup v0_19 = this.I;
                if (v0_19 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                    v0_19 = 0;
                }
                v0_19.setText(a3.k.a(((long) this.A)));
                android.view.ViewGroup v11_4 = this.H;
                if (v11_4 != null) {
                    v10 = v11_4;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("llPlayDuration");
                }
                x.c.e(v10);
                return;
            } else {
                if (v0_14 == 4) {
                    android.view.ViewGroup v0_20 = this.D;
                    if (v0_20 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                        v0_20 = 0;
                    }
                    v0_20.setChecked(0);
                    android.view.ViewGroup v0_21 = this.E;
                    if (v0_21 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
                        v0_21 = 0;
                    }
                    v0_21.setChecked(0);
                    android.view.ViewGroup v0_1 = this.F;
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
                        v0_1 = 0;
                    }
                    v0_1.setChecked(1);
                    android.view.ViewGroup v0_2 = this.G;
                    if (v0_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
                        v0_2 = 0;
                    }
                    v0_2.setChecked(0);
                    android.view.ViewGroup v0_3 = this.I;
                    if (v0_3 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                        v0_3 = 0;
                    }
                    v0_3.setText(a3.k.a(((long) this.B)));
                    android.view.ViewGroup v11_1 = this.H;
                    if (v11_1 != null) {
                        v10 = v11_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("llPlayDuration");
                    }
                    x.c.e(v10);
                    return;
                } else {
                    android.view.ViewGroup v0_4 = this.E;
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByUser");
                        v0_4 = 0;
                    }
                    v0_4.setChecked(1);
                    android.view.ViewGroup v0_5 = this.D;
                    if (v0_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByBackgroundVideo");
                        v0_5 = 0;
                    }
                    v0_5.setChecked(0);
                    android.view.ViewGroup v0_6 = this.F;
                    if (v0_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByAudio");
                        v0_6 = 0;
                    }
                    v0_6.setChecked(0);
                    android.view.ViewGroup v0_7 = this.G;
                    if (v0_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByFrontVideo");
                        v0_7 = 0;
                    }
                    v0_7.setChecked(0);
                    android.view.ViewGroup v11_2 = this.H;
                    if (v11_2 != null) {
                        v10 = v11_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("llPlayDuration");
                    }
                    x.c.r(v10);
                    return;
                }
            }
        }
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_duration_setting;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
