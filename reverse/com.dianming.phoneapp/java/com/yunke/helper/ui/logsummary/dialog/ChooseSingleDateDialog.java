package com.yunke.helper.ui.logsummary.dialog;
public final class ChooseSingleDateDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final int K = 8;
    private java.util.List A;
    private java.util.List B;
    private String C;
    private String D;
    private String E;
    private com.contrarywind.view.WheelView F;
    private com.contrarywind.view.WheelView G;
    private com.contrarywind.view.WheelView H;
    private android.widget.TextView I;
    private android.widget.TextView J;
    private final String w;
    private final String x;
    private com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog$OnClickListener y;
    private java.util.List z;

    static ChooseSingleDateDialog()
    {
        return;
    }

    public ChooseSingleDateDialog(android.content.Context p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "initialDate");
        super(p2);
        super.w = p3;
        super.x = p4;
        super.z = new java.util.ArrayList();
        super.A = new java.util.ArrayList();
        super.B = new java.util.ArrayList();
        super.C = "";
        super.D = "";
        super.E = "";
        return;
    }

    public static synthetic void V(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, int p1)
    {
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog.k0(p0, p1);
        return;
    }

    public static synthetic void W(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog.f0(p0, p1);
        return;
    }

    public static synthetic void X(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, int p1)
    {
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog.m0(p0, p1);
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog.g0(p0, p1);
        return;
    }

    public static synthetic void Z(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, int p1)
    {
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog.l0(p0, p1);
        return;
    }

    public static synthetic void a0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog.e0(p0, p1);
        return;
    }

    private final void b0()
    {
        int v0_3 = java.util.Calendar.getInstance().get(1);
        java.util.List v2_4 = 2020;
        if (2020 <= v0_3) {
            while(true) {
                this.z.add(String.valueOf(v2_4));
                if (v2_4 == v0_3) {
                    break;
                }
                v2_4++;
            }
        }
        int v0_1 = 1;
        while (v0_1 < 13) {
            java.util.List v2_3 = this.A;
            String v4_1 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_1)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "format(format, *args)");
            v2_3.add(v4_1);
            v0_1++;
        }
        int v0_2 = 1;
        while (v0_2 < 32) {
            java.util.List v2_2 = this.B;
            String v5_3 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_2)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "format(format, *args)");
            v2_2.add(v5_3);
            v0_2++;
        }
        return;
    }

    private final int c0(int p3, int p4)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        v0.set(p3, (p4 - 1), 1);
        return v0.getActualMaximum(5);
    }

    private final boolean d0(int p4, int p5, int p6)
    {
        long v0_0 = java.util.Calendar.getInstance();
        java.util.Calendar v1 = java.util.Calendar.getInstance();
        v1.set(p4, (p5 - 1), p6);
        if (v1.getTimeInMillis() > v0_0.getTimeInMillis()) {
            return 0;
        } else {
            return 1;
        }
    }

    private static final void e0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void f0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.t();
        return;
    }

    private static final void g0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (!p3.d0(Integer.parseInt(p3.C), Integer.parseInt(p3.D), Integer.parseInt(p3.E))) {
            int v4_2 = p3.I;
            android.widget.TextView v0_0 = 0;
            if (v4_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                v4_2 = 0;
            }
            v4_2.setText("不能选择超过今天的日期");
            int v3_1 = p3.I;
            if (v3_1 != 0) {
                v0_0 = v3_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTip");
            }
            v0_0.setVisibility(0);
            return;
        } else {
            int v4_4 = p3.C;
            android.widget.TextView v0_2 = Integer.parseInt(p3.D);
            String v1_3 = Integer.parseInt(p3.E);
            String v2_2 = new StringBuilder();
            v2_2.append(v4_4);
            v2_2.append("年");
            v2_2.append(v0_2);
            v2_2.append("月");
            v2_2.append(v1_3);
            v2_2.append("日");
            int v4_9 = v2_2.toString();
            android.widget.TextView v0_3 = p3.y;
            if (v0_3 != null) {
                v0_3.a(v4_9);
            }
            p3.t();
            return;
        }
    }

    private final kotlin.Triple getCurrentDateTriple()
    {
        String v0_0 = java.util.Calendar.getInstance();
        String v3_1 = String.valueOf(v0_0.get(1));
        String v4_5 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((v0_0.get(2) + 1))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "format(format, *args)");
        String v0_5 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_0.get(5))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "format(format, *args)");
        return new kotlin.Triple(v3_1, v4_5, v0_5);
    }

    private final kotlin.Triple h0(String p7)
    {
        if ((!android.text.TextUtils.isEmpty(p7)) && (kotlin.text.StringsKt.trim(p7).toString().length() != 0)) {
            try {
                String v7_1 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d{4})年(\\d{1,2})月(\\d{1,2})日"), p7, 0, 2, 0);
            } catch (Exception) {
                return this.getCurrentDateTriple();
            }
            if (v7_1 == null) {
                return this.getCurrentDateTriple();
            } else {
                String v2_5 = ((String) v7_1.getGroupValues().get(1));
                String v4_8 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(Integer.parseInt(((String) v7_1.getGroupValues().get(2))))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "format(format, *args)");
                String v7_10 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(Integer.parseInt(((String) v7_1.getGroupValues().get(3))))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_10, "format(format, *args)");
                return new kotlin.Triple(v2_5, v4_8, v7_10);
            }
        } else {
            return this.getCurrentDateTriple();
        }
    }

    private final void j0()
    {
        String v0_19 = this.findViewById(2131366392);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "findViewById(R.id.wheel_view_year)");
        String v0_3 = ((com.contrarywind.view.WheelView) v0_19);
        this.F = v0_3;
        String v2_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_3 = 0;
        }
        v0_3.setCyclic(0);
        String v0_8 = this.F;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_8 = 0;
        }
        v0_8.setAdapter(new com.yunke.helper.dialog.adapter.a(this.z));
        String v0_23 = this.F;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_23 = 0;
        }
        com.contrarywind.view.WheelView$c v4_2 = com.contrarywind.view.WheelView$c.b;
        v0_23.setDividerType(v4_2);
        String v0_32 = this.F;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_32 = 0;
        }
        v0_32.setTextSize(1098907648);
        String v0_33 = this.F;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_33 = 0;
        }
        v0_33.setTextColorCenter(this.getResources().getColor(2131099982));
        String v0_34 = this.F;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_34 = 0;
        }
        v0_34.setTextColorOut(this.getResources().getColor(2131099986));
        String v0_35 = this.F;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_35 = 0;
        }
        v0_35.setDividerColor(this.getResources().getColor(2131100000));
        String v0_36 = this.F;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_36 = 0;
        }
        v0_36.setLineSpacingMultiplier(1075838976);
        String v0_37 = this.F;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_37 = 0;
        }
        v0_37.setCurrentItem(this.z.indexOf(this.C));
        String v0_38 = this.F;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("yearWheel");
            v0_38 = 0;
        }
        v0_38.setOnItemSelectedListener(new com.yunke.helper.ui.logsummary.dialog.a(this));
        String v0_40 = this.findViewById(2131366390);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_40, "findViewById(R.id.wheel_view_month)");
        String v0_41 = ((com.contrarywind.view.WheelView) v0_40);
        this.G = v0_41;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_41 = 0;
        }
        v0_41.setCyclic(0);
        String v0_1 = this.G;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_1 = 0;
        }
        v0_1.setAdapter(new com.yunke.helper.dialog.adapter.a(this.A));
        String v0_2 = this.G;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_2 = 0;
        }
        v0_2.setDividerType(v4_2);
        String v0_4 = this.G;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_4 = 0;
        }
        v0_4.setTextSize(1098907648);
        String v0_5 = this.G;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_5 = 0;
        }
        v0_5.setTextColorCenter(this.getResources().getColor(2131099982));
        String v0_6 = this.G;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_6 = 0;
        }
        v0_6.setTextColorOut(this.getResources().getColor(2131099986));
        String v0_7 = this.G;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_7 = 0;
        }
        v0_7.setDividerColor(this.getResources().getColor(2131100000));
        String v0_9 = this.G;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_9 = 0;
        }
        v0_9.setLineSpacingMultiplier(1075838976);
        String v0_10 = this.G;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_10 = 0;
        }
        v0_10.setCurrentItem(this.A.indexOf(this.D));
        String v0_11 = this.G;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v0_11 = 0;
        }
        v0_11.setOnItemSelectedListener(new com.yunke.helper.ui.logsummary.dialog.b(this));
        String v0_13 = this.findViewById(2131366388);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "findViewById(R.id.wheel_view_day)");
        String v0_14 = ((com.contrarywind.view.WheelView) v0_13);
        this.H = v0_14;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_14 = 0;
        }
        v0_14.setCyclic(0);
        String v0_15 = this.H;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_15 = 0;
        }
        v0_15.setDividerType(v4_2);
        String v0_16 = this.H;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_16 = 0;
        }
        v0_16.setTextSize(1098907648);
        String v0_17 = this.H;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_17 = 0;
        }
        v0_17.setTextColorCenter(this.getResources().getColor(2131099982));
        String v0_18 = this.H;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_18 = 0;
        }
        v0_18.setTextColorOut(this.getResources().getColor(2131099986));
        String v0_20 = this.H;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_20 = 0;
        }
        v0_20.setDividerColor(this.getResources().getColor(2131100000));
        String v0_21 = this.H;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_21 = 0;
        }
        v0_21.setLineSpacingMultiplier(1075838976);
        String v0_22 = this.H;
        if (v0_22 != null) {
            v2_0 = v0_22;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
        }
        v2_0.setOnItemSelectedListener(new com.yunke.helper.ui.logsummary.dialog.c(this));
        this.D = this.o0(Integer.parseInt(this.C), this.D);
        this.E = this.n0(Integer.parseInt(this.C), Integer.parseInt(this.D), this.E);
        return;
    }

    private static final void k0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        int v3_7 = ((String) p2.z.get(p3));
        p2.C = v3_7;
        p2.D = p2.o0(Integer.parseInt(v3_7), p2.D);
        p2.E = p2.n0(Integer.parseInt(p2.C), Integer.parseInt(p2.D), p2.E);
        int v2_1 = p2.I;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTip");
            v2_1 = 0;
        }
        v2_1.setVisibility(8);
        return;
    }

    private static final void l0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.D = ((String) p2.A.get(p3));
        p2.E = p2.n0(Integer.parseInt(p2.C), Integer.parseInt(p2.D), p2.E);
        int v2_1 = p2.I;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTip");
            v2_1 = 0;
        }
        v2_1.setVisibility(8);
        return;
    }

    private static final void m0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        v.a v0_1 = p2.H;
        String v1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v0_1 = 0;
        }
        p2.E = v0_1.getAdapter().getItem(p3).toString();
        int v2_1 = p2.I;
        if (v2_1 != 0) {
            v1 = v2_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTip");
        }
        v1.setVisibility(8);
        return;
    }

    private final String n0(int p8, int p9, String p10)
    {
        int v0_0 = java.util.Calendar.getInstance();
        int v2_2 = v0_0.get(1);
        com.contrarywind.view.WheelView v3_7 = (v0_0.get(2) + 1);
        int v0_1 = v0_0.get(5);
        String v4_0 = this.c0(p8, p9);
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if ((p8 != v2_2) || (p9 != v3_7)) {
            v0_1 = v4_0;
        }
        if (1 <= v0_1) {
            int v2_0 = 1;
            while(true) {
                com.contrarywind.view.WheelView v3_3 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v2_0)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "format(format, *args)");
                v5_1.add(v3_3);
                if (v2_0 == v0_1) {
                    break;
                }
                v2_0++;
            }
        }
        int v2_1 = this.H;
        com.contrarywind.view.WheelView v3_4 = 0;
        if (v2_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            v2_1 = 0;
        }
        v2_1.setAdapter(new com.yunke.helper.dialog.adapter.a(v5_1));
        if (Integer.parseInt(p10) > v0_1) {
            p10 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_1)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "format(format, *args)");
        }
        int v8_2 = v5_1.indexOf(p10);
        if (v8_2 >= 0) {
            com.contrarywind.view.WheelView v9_2 = this.H;
            if (v9_2 != null) {
                v3_4 = v9_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dayWheel");
            }
            v3_4.setCurrentItem(v8_2);
        }
        return p10;
    }

    private final String o0(int p9, String p10)
    {
        com.contrarywind.view.WheelView v0_0 = java.util.Calendar.getInstance();
        String v2_1 = v0_0.get(1);
        com.contrarywind.view.WheelView v0_1 = (v0_0.get(2) + 1);
        java.util.ArrayList v3_0 = new java.util.ArrayList();
        if (p9 != v2_1) {
            v0_1 = 12;
        }
        if (1 <= v0_1) {
            int v4_0 = 1;
            while(true) {
                com.contrarywind.view.WheelView v5_3 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v4_0)}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "format(format, *args)");
                v3_0.add(v5_3);
                if (v4_0 == v0_1) {
                    break;
                }
                v4_0++;
            }
        }
        int v4_1 = this.G;
        com.contrarywind.view.WheelView v5_4 = 0;
        if (v4_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            v4_1 = 0;
        }
        v4_1.setAdapter(new com.yunke.helper.dialog.adapter.a(v3_0));
        if (Integer.parseInt(p10) > v0_1) {
            p10 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v0_1)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p10, "format(format, *args)");
        }
        int v9_2 = v3_0.indexOf(p10);
        if (v9_2 >= 0) {
            com.contrarywind.view.WheelView v0_2 = this.G;
            if (v0_2 != null) {
                v5_4 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("monthWheel");
            }
            v5_4.setCurrentItem(v9_2);
        }
        return p10;
    }

    protected void J()
    {
        super.J();
        this.b0();
        com.lihang.ShadowLayout v0_10 = this.findViewById(2131366050);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(R.id.tv_title)");
        this.J = ((android.widget.TextView) v0_10);
        com.lihang.ShadowLayout v0_0 = this.findViewById(2131366046);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "findViewById(R.id.tv_tip)");
        this.I = ((android.widget.TextView) v0_0);
        com.lihang.ShadowLayout v0_2 = this.J;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            v0_2 = 0;
        }
        v0_2.setText(this.w);
        com.lihang.ShadowLayout v0_6 = this.h0(this.x);
        this.C = ((String) v0_6.getFirst());
        this.D = ((String) v0_6.getSecond());
        this.E = ((String) v0_6.getThird());
        ((com.lihang.ShadowLayout) this.findViewById(2131364584)).setOnClickListener(new com.yunke.helper.ui.logsummary.dialog.d(this));
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(2131362294)).setOnClickListener(new com.yunke.helper.ui.logsummary.dialog.e(this));
        ((com.lihang.ShadowLayout) this.findViewById(2131364624)).setOnClickListener(new com.yunke.helper.ui.logsummary.dialog.f(this));
        this.j0();
        return;
    }

    protected int getImplLayoutId()
    {
        return 2131559096;
    }

    protected int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.h.A(this.getContext())) * 1061997773));
    }

    protected int getMaxWidth()
    {
        return -1;
    }

    public final com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog i0(com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog$OnClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }
}
