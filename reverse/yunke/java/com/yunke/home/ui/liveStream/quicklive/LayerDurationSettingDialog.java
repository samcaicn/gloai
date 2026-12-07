package com.yunke.home.ui.liveStream.quicklive;
public final class LayerDurationSettingDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog$Companion Companion;
    public int A;
    public String B;
    public Integer C;
    public android.widget.CheckedTextView D;
    public android.widget.CheckedTextView E;
    public android.view.ViewGroup F;
    public android.widget.TextView G;
    public android.widget.TextView H;
    public com.yunke.home.databinding.DialogLayerDurationSettingBinding I;
    public com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog$a w;
    public int x;
    public java.util.List y;
    public String z;

    static LayerDurationSettingDialog()
    {
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog.Companion = new com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog$Companion(0);
        return;
    }

    public LayerDurationSettingDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = kotlin.collections.o.j();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog.Z(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog.Y(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog.X(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, com.shawnlin.numberpicker.NumberPicker p1, int p2, int p3)
    {
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog.V(p0, p1, p2, p3);
        return;
    }

    public static synthetic void R(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog.W(p0, p1);
        return;
    }

    public static final synthetic void S(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0)
    {
        p0.c0();
        return;
    }

    public static final synthetic void T(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, String p1)
    {
        p0.B = p1;
        return;
    }

    private final void U()
    {
        com.yunke.home.ui.liveStream.quicklive.r0 v1_1;
        com.shawnlin.numberpicker.NumberPicker v0_0 = this.C;
        if (v0_0 == null) {
            v1_1 = this.x;
        } else {
            v1_1 = Math.min(this.x, v0_0.intValue());
        }
        int v2_0 = 47;
        if (v0_0 != null) {
            v2_0 = kotlin.ranges.a.l((v0_0.intValue() / 3600), 0, 47);
        }
        com.shawnlin.numberpicker.NumberPicker v0_4 = new java.util.ArrayList();
        if (v2_0 >= 0) {
            com.shawnlin.numberpicker.NumberPicker v4_0 = 0;
            while(true) {
                com.yunke.home.databinding.DialogLayerDurationSettingBinding v5_1 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v4_0)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "format(...)");
                v0_4.add(v5_1);
                if (v4_0 == v2_0) {
                    break;
                }
                v4_0++;
            }
        }
        com.shawnlin.numberpicker.NumberPicker v4_1 = new String[0];
        com.shawnlin.numberpicker.NumberPicker v0_6 = ((String[]) v0_4.toArray(v4_1));
        com.shawnlin.numberpicker.NumberPicker v4_2 = this.I;
        com.yunke.home.databinding.DialogLayerDurationSettingBinding v5_2 = 0;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        v4_2.npStartHour.setMinValue(0);
        com.shawnlin.numberpicker.NumberPicker v4_4 = this.I;
        if (v4_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_4 = 0;
        }
        v4_4.npStartHour.setMaxValue(v2_0);
        com.shawnlin.numberpicker.NumberPicker v4_6 = this.I;
        if (v4_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        v4_6.npStartHour.setDisplayedValues(v0_6);
        com.shawnlin.numberpicker.NumberPicker v0_7 = (v1_1 / 3600);
        com.yunke.home.ui.liveStream.quicklive.r0 v1_4 = ((v1_1 % 3600) / 60);
        com.shawnlin.numberpicker.NumberPicker v4_8 = this.I;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        v4_8.npStartHour.setValue(kotlin.ranges.a.l(v0_7, 0, v2_0));
        com.shawnlin.numberpicker.NumberPicker v0_9 = this.I;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        this.e0(v0_9.npStartHour.getValue());
        com.shawnlin.numberpicker.NumberPicker v0_12 = this.I;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        com.shawnlin.numberpicker.NumberPicker v0_13 = v0_12.npStartMinute;
        int v2_2 = this.I;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        v0_13.setValue(kotlin.ranges.a.l(v1_4, 0, v2_2.npStartMinute.getMaxValue()));
        com.shawnlin.numberpicker.NumberPicker v0_14 = this.I;
        if (v0_14 != null) {
            v5_2 = v0_14;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5_2.npStartHour.setOnValueChangedListener(new com.yunke.home.ui.liveStream.quicklive.r0(this));
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p1, com.shawnlin.numberpicker.NumberPicker p2, int p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.e0(p4);
        int v2_2 = p1.I;
        p3 = 0;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        int v2_1 = v2_2.npStartMinute.getMaxValue();
        int v0_0 = p1.I;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        if (v0_0.npStartMinute.getValue() > v2_1) {
            com.shawnlin.numberpicker.NumberPicker v1_1 = p1.I;
            if (v1_1 != null) {
                p3 = v1_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            p3.npStartMinute.setValue(v2_1);
        }
        return;
    }

    public static final void W(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        boolean v2_1 = p1.D;
        if (!v2_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByCustom");
            v2_1 = 0;
        }
        if (!v2_1.isChecked()) {
            p1.B = 0;
            p1.c0();
            return;
        } else {
            return;
        }
    }

    public static final void X(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        boolean v1_1 = p0.E;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByLayer");
            v1_1 = 0;
        }
        if (!v1_1.isChecked()) {
            p0.d0();
            return;
        } else {
            p0.d0();
            return;
        }
    }

    public static final void Y(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        com.android.lib.base.utils.l v6_1 = p5.C;
        if (v6_1 != null) {
            int v3_1;
            if (p5.B != null) {
                int v3_0 = p5.getSelectedMaterialDurationSec();
                if (v3_0 == 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = v3_0.intValue();
                }
            } else {
                int v3_2 = p5.I;
                if (v3_2 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_2 = 0;
                }
                int v3_5 = (v3_2.npStartHour.getValue() * 3600);
                int v4_0 = p5.I;
                if (v4_0 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_0 = 0;
                }
                v3_1 = (v3_5 + (v4_0.npStartMinute.getValue() * 60));
            }
            if (v3_1 > v6_1.intValue()) {
                android.content.Context v5_1 = p5.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v5_1, "剧本直播时长最长为4小时，请缩短素材或改用自定义时长");
                return;
            }
        }
        com.android.lib.base.utils.l v6_3 = p5.B;
        if (v6_3 != null) {
            com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog$a v1_0 = p5.w;
            if (v1_0 != null) {
                v1_0.a(v6_3, 0);
            }
        } else {
            com.android.lib.base.utils.l v6_4 = p5.I;
            if (v6_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_4 = 0;
            }
            com.android.lib.base.utils.l v6_7 = (v6_4.npStartHour.getValue() * 3600);
            String v0_1 = p5.I;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            String v0_4 = (v0_1.npStartMinute.getValue() * 60);
            String v0_5 = p5.w;
            if (v0_5 != null) {
                v0_5.a(0, (v6_7 + v0_4));
            }
        }
        p5.p();
        return;
    }

    public static final void Z(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    private final void c0()
    {
        String v7 = 0;
        if (this.B != null) {
            int v0_1 = this.D;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByCustom");
                v0_1 = 0;
            }
            v0_1.setChecked(0);
            int v0_2 = this.E;
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByLayer");
                v0_2 = 0;
            }
            v0_2.setChecked(1);
            int v0_3 = this.F;
            if (v0_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("llPlayDuration");
                v0_3 = 0;
            }
            x.c.e(v0_3);
            int v0_4 = this.H;
            if (v0_4 != 0) {
                v7 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSelectedMaterial");
            }
            x.c.r(v7);
            this.f0();
            return;
        } else {
            int v0_5 = this.D;
            if (v0_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByCustom");
                v0_5 = 0;
            }
            v0_5.setChecked(1);
            int v0_6 = this.E;
            if (v0_6 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByLayer");
                v0_6 = 0;
            }
            v0_6.setChecked(0);
            int v0_7 = this.F;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("llPlayDuration");
                v0_7 = 0;
            }
            x.c.r(v0_7);
            int v0_8 = this.H;
            if (v0_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSelectedMaterial");
                v0_8 = 0;
            }
            x.c.e(v0_8);
            int v0_9 = this.G;
            if (v0_9 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                v0_9 = 0;
            }
            v0_9.setText("");
            int v0_11 = this.I;
            if (v0_11 != 0) {
                v7 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            this.e0(v7.npStartHour.getValue());
            return;
        }
    }

    private final Integer getSelectedMaterialDurationSec()
    {
        boolean v0_0 = this.B;
        if (v0_0) {
            String v2_2 = this.y.iterator();
            while (v2_2.hasNext()) {
                com.yunke.home.ui.liveStream.quicklive.x0 v3_0 = v2_2.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.x0) v3_0).a(), v0_0)) {
                }
                com.yunke.home.ui.liveStream.quicklive.x0 v3_1 = ((com.yunke.home.ui.liveStream.quicklive.x0) v3_0);
                if (v3_1 == null) {
                    String v2_0 = this.z;
                    if ((v2_0 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, v2_0))) {
                        return 0;
                    } else {
                        return Integer.valueOf(this.A);
                    }
                } else {
                    return Integer.valueOf(v3_1.b());
                }
            }
            v3_0 = 0;
        } else {
            return 0;
        }
    }

    public void D()
    {
        super.D();
        android.widget.CheckedTextView v0_22 = com.yunke.home.databinding.DialogLayerDurationSettingBinding.bind(this.findViewById(com.yunke.home.R$id.bottomSheet));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_22, "bind(...)");
        this.I = v0_22;
        android.widget.CheckedTextView v0_2 = this.findViewById(com.yunke.home.R$id.ctv_play_by_custom);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "findViewById(...)");
        this.D = ((android.widget.CheckedTextView) v0_2);
        android.widget.CheckedTextView v0_8 = this.findViewById(com.yunke.home.R$id.ctv_play_by_layer);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "findViewById(...)");
        this.E = ((android.widget.CheckedTextView) v0_8);
        android.widget.CheckedTextView v0_11 = this.findViewById(com.yunke.home.R$id.ll_play_duration);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "findViewById(...)");
        this.F = ((android.view.ViewGroup) v0_11);
        android.widget.CheckedTextView v0_15 = this.findViewById(com.yunke.home.R$id.tv_play_duration);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "findViewById(...)");
        this.G = ((android.widget.TextView) v0_15);
        android.widget.CheckedTextView v0_18 = this.findViewById(com.yunke.home.R$id.tv_selected_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "findViewById(...)");
        this.H = ((android.widget.TextView) v0_18);
        android.widget.CheckedTextView v0_20 = this.D;
        android.widget.CheckedTextView v2 = 0;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByCustom");
            v0_20 = 0;
        }
        v0_20.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.n0(this));
        android.widget.CheckedTextView v0_21 = this.E;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByLayer");
            v0_21 = 0;
        }
        android.widget.CheckedTextView v0_33;
        v0_21.setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.o0(this));
        ((android.widget.Button) this.findViewById(com.yunke.home.R$id.btn_commit)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.p0(this));
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.liveStream.quicklive.q0(this));
        this.U();
        if ((this.y.isEmpty()) && ((this.A <= 0) || (this.z == null))) {
            v0_33 = 0;
        } else {
            v0_33 = 1;
        }
        String v5_5 = this.E;
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByLayer");
            v5_5 = 0;
        }
        v5_5.setEnabled(v0_33);
        if (this.B != null) {
            android.widget.CheckedTextView v0_36 = this.y;
            if ((v0_36 == null) || (!v0_36.isEmpty())) {
                android.widget.CheckedTextView v0_37 = v0_36.iterator();
                while (v0_37.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.x0) v0_37.next()).a(), this.B)) {
                    }
                }
                android.widget.CheckedTextView v0_1 = this.z;
                if ((v0_1 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.B, v0_1))) {
                    android.widget.CheckedTextView v0_4 = this.D;
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByCustom");
                        v0_4 = 0;
                    }
                    v0_4.setChecked(1);
                    this.B = 0;
                    return;
                }
            }
            android.widget.CheckedTextView v0_5 = this.E;
            if (v0_5 != null) {
                v2 = v0_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByLayer");
            }
            v2.setChecked(1);
            this.f0();
            return;
        } else {
            android.widget.CheckedTextView v7_1 = this.D;
            if (v7_1 != null) {
                v2 = v7_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ctvPlayByCustom");
            }
            v2.performClick();
            return;
        }
    }

    public final void a0(int p2, java.util.List p3, String p4, int p5, String p6, Integer p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "videoLayers");
        this.x = p2;
        this.y = p3;
        this.z = p4;
        this.A = p5;
        this.B = p6;
        this.C = p7;
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog b0(com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final void d0()
    {
        int v3_0;
        y1.a$a v1_3 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseMaterialDurationDialog(v1_3);
        y1.a$a v1_5 = this.y;
        String v2_1 = this.z;
        int v3_1 = this.A;
        if (v3_1 <= 0) {
            v3_0 = 0;
        } else {
            v3_0 = Integer.valueOf(v3_1);
        }
        v0_1.S(v1_5, v2_1, v3_0, this.B);
        v0_1.T(new com.yunke.home.ui.liveStream.quicklive.LayerDurationSettingDialog$b(this));
        new y1.a$a(this.getContext()).d(v0_1).J();
        return;
    }

    public final void e0(int p8)
    {
        String[] v0_0 = this.C;
        int v1 = 59;
        if (v0_0 != null) {
            v1 = kotlin.ranges.a.l(((v0_0.intValue() - (p8 * 3600)) / 60), 0, 59);
        }
        com.shawnlin.numberpicker.NumberPicker v8_1 = (v1 + 1);
        String[] v0_1 = new String[v8_1];
        com.yunke.home.databinding.DialogLayerDurationSettingBinding v3_0 = 0;
        while (v3_0 < v8_1) {
            String v4_2 = String.format(java.util.Locale.ROOT, "%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v3_0)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "format(...)");
            v0_1[v3_0] = v4_2;
            v3_0++;
        }
        com.shawnlin.numberpicker.NumberPicker v8_2 = this.I;
        com.yunke.home.databinding.DialogLayerDurationSettingBinding v3_1 = 0;
        if (v8_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_2 = 0;
        }
        v8_2.npStartMinute.setMinValue(0);
        com.shawnlin.numberpicker.NumberPicker v8_4 = this.I;
        if (v8_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_4 = 0;
        }
        v8_4.npStartMinute.setMaxValue(v1);
        com.shawnlin.numberpicker.NumberPicker v7_1 = this.I;
        if (v7_1 != null) {
            v3_1 = v7_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_1.npStartMinute.setDisplayedValues(v0_1);
        return;
    }

    public final void f0()
    {
        android.widget.TextView v4 = 0;
        if (this.B != null) {
            long v0_9 = this.y.iterator();
            while (v0_9.hasNext()) {
                String v5_1 = v0_9.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.ui.liveStream.quicklive.x0) v5_1).a(), this.B)) {
                }
                String v5_2 = ((com.yunke.home.ui.liveStream.quicklive.x0) v5_1);
                if (v5_2 == null) {
                    long v0_1 = this.z;
                    if ((v0_1 == 0) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.B, v0_1))) {
                        long v0_3 = this.H;
                        if (v0_3 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSelectedMaterial");
                            v0_3 = 0;
                        }
                        v0_3.setText("");
                        String v8_2 = this.G;
                        if (v8_2 != null) {
                            v4 = v8_2;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                        }
                        v4.setText("");
                        return;
                    } else {
                        long v0_4 = this.H;
                        if (v0_4 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSelectedMaterial");
                            v0_4 = 0;
                        }
                        String v2_2 = this.getContext().getString(com.yunke.home.R$string.home_time_setting_by_audio);
                        StringBuilder v3_3 = new StringBuilder();
                        v3_3.append(v2_2);
                        v3_3.append("：");
                        v0_4.setText(v3_3.toString());
                        long v0_5 = this.G;
                        if (v0_5 != 0) {
                            v4 = v0_5;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                        }
                        v4.setText(a3.k.a(((long) this.A)));
                        return;
                    }
                } else {
                    long v0_8 = this.H;
                    if (v0_8 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSelectedMaterial");
                        v0_8 = 0;
                    }
                    String v2_5 = v5_2.c();
                    StringBuilder v3_5 = new StringBuilder();
                    v3_5.append("跟随");
                    v3_5.append(v2_5);
                    v3_5.append("时长：");
                    v0_8.setText(v3_5.toString());
                    String v8_5 = this.G;
                    if (v8_5 != null) {
                        v4 = v8_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
                    }
                    v4.setText(a3.k.a(((long) v5_2.b())));
                    return;
                }
            }
            v5_1 = 0;
        } else {
            long v0_11 = this.H;
            if (v0_11 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvSelectedMaterial");
                v0_11 = 0;
            }
            v0_11.setText("");
            String v8_1 = this.G;
            if (v8_1 != null) {
                v4 = v8_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPlayDuration");
            }
            v4.setText("");
            return;
        }
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_layer_duration_setting;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
