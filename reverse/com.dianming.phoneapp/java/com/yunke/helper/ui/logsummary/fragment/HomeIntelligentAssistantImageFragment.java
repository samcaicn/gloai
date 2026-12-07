package com.yunke.helper.ui.logsummary.fragment;
public final class HomeIntelligentAssistantImageFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$Companion n = None;
    public static final int o = 0;
    private static final int p = 90;
    private com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding b;
    private final kotlin.Lazy c;
    private com.yunke.helper.ui.logsummary.adapter.DataGroupAdapter d;
    private int e;
    private com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView f;
    private boolean g;
    private boolean h;
    private String i;
    private String j;
    private int k;
    private String l;
    private String m;

    static HomeIntelligentAssistantImageFragment()
    {
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.n = new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$Companion(0);
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.o = 8;
        return;
    }

    public HomeIntelligentAssistantImageFragment()
    {
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel), new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$special$$inlined$activityViewModels$default$2(this));
        this.g = 1;
        this.i = "";
        this.j = "";
        this.l = "";
        this.m = "";
        return;
    }

    public static final synthetic void A(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, String p1)
    {
        p0.i = p1;
        return;
    }

    private final int B(kotlin.Triple p7, kotlin.Triple p8)
    {
        int v0_2 = Integer.parseInt(((String) p7.getFirst()));
        int v1_2 = Integer.parseInt(((String) p7.getSecond()));
        int v7_3 = Integer.parseInt(((String) p7.getThird()));
        int v2_2 = Integer.parseInt(((String) p8.getFirst()));
        int v3_2 = Integer.parseInt(((String) p8.getSecond()));
        int v8_3 = Integer.parseInt(((String) p8.getThird()));
        if (v0_2 <= v2_2) {
            if (v0_2 >= v2_2) {
                if (v1_2 <= v3_2) {
                    if (v1_2 >= v3_2) {
                        if (v7_3 <= v8_3) {
                            if (v7_3 >= v8_3) {
                                return 0;
                            } else {
                                return -1;
                            }
                        } else {
                            return 1;
                        }
                    } else {
                        return -1;
                    }
                } else {
                    return 1;
                }
            } else {
                return -1;
            }
        } else {
            return 1;
        }
    }

    private final String C(String p5)
    {
        try {
            String v5_2 = this.W(p5);
        } catch (Exception) {
            return 0;
        }
        if (v5_2 == null) {
            return 0;
        } else {
            Object v1 = v5_2.getFirst();
            Object v2 = v5_2.getSecond();
            String v5_1 = v5_2.getThird();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append(v1);
            v3_1.append("-");
            v3_1.append(v2);
            v3_1.append("-");
            v3_1.append(v5_1);
            return v3_1.toString();
        }
    }

    private final String D()
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy年MM月dd日", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "dateFormat.format(Date())");
        return v0_2;
    }

    private final kotlin.Pair E()
    {
        java.util.Calendar v3_1;
        String v0_0 = java.util.Calendar.getInstance();
        kotlin.Pair v1_3 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
        v0_0.setFirstDayOfWeek(2);
        java.util.Calendar v3_0 = v0_0.get(7);
        if (v3_0 != 1) {
            v3_1 = (v3_0 - 2);
        } else {
            v3_1 = 6;
        }
        String v0_2;
        v0_0.add(5, (- v3_1));
        String v2_2 = v1_3.format(v0_0.getTime());
        v0_0.add(5, 6);
        java.util.Calendar v3_3 = java.util.Calendar.getInstance();
        if (!v0_0.after(v3_3)) {
            v0_2 = v1_3.format(v0_0.getTime());
        } else {
            v0_2 = v1_3.format(v3_3.getTime());
        }
        return new kotlin.Pair(v2_2, v0_2);
    }

    private final int F(kotlin.Triple p4, kotlin.Triple p5)
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.set(Integer.parseInt(((String) p4.getFirst())), (Integer.parseInt(((String) p4.getSecond())) - 1), Integer.parseInt(((String) p4.getThird())));
        int v4_4 = java.util.Calendar.getInstance();
        v4_4.set(Integer.parseInt(((String) p5.getFirst())), (Integer.parseInt(((String) p5.getSecond())) - 1), Integer.parseInt(((String) p5.getThird())));
        return ((int) (Math.abs((v4_4.getTimeInMillis() - v0_0.getTimeInMillis())) / ((long) 86400000)));
    }

    private final com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel G()
    {
        return ((com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel) this.c.getValue());
    }

    private final void H()
    {
        this.K();
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.logsummary.fragment.d v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvLogChooseLeftTime.setOnClickListener(new com.yunke.helper.ui.logsummary.fragment.c(this));
        android.widget.TextView v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvLogChooseRightTime.setOnClickListener(new com.yunke.helper.ui.logsummary.fragment.d(this));
        return;
    }

    private static final void I(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e0();
        return;
    }

    private static final void J(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0();
        return;
    }

    private final void K()
    {
        if ((this.l.length() == 0) || (this.m.length() == 0)) {
            android.widget.TextView v0_10 = java.util.Calendar.getInstance();
            String v1_1 = new java.text.SimpleDateFormat("yyyy年MM月dd日", java.util.Locale.getDefault());
            String v2_2 = v1_1.format(v0_10.getTime());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "dateFormat.format(calendar.time)");
            this.m = v2_2;
            v0_10.add(5, -1);
            android.widget.TextView v0_3 = v1_1.format(v0_10.getTime());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "dateFormat.format(calendar.time)");
            this.l = v0_3;
            android.widget.TextView v0_4 = this.b;
            String v1_2 = 0;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.tvLogChooseLeftTime.setText(this.l);
            android.widget.TextView v0_7 = this.b;
            if (v0_7 != null) {
                v1_2 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_2.tvLogChooseRightTime.setText(this.m);
        }
        return;
    }

    private final void L()
    {
        this.G().e().observe(this.getViewLifecycleOwner(), new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$initObservers$1(this)));
        return;
    }

    private final void M()
    {
        this.h0(this.e);
        return;
    }

    private final void N()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.timeTypeSelector.setOnTimeTypeSelectedListener(new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$initTimeTypeSelector$1(this));
        this.c0(0);
        return;
    }

    private final void O()
    {
        android.widget.TextView v0_0 = this.b;
        com.yunke.helper.ui.logsummary.fragment.b v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTopChooseOne.setOnClickListener(new com.yunke.helper.ui.logsummary.fragment.a(this));
        android.widget.TextView v0_1 = this.b;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvTopChooseTwo.setOnClickListener(new com.yunke.helper.ui.logsummary.fragment.b(this));
        this.g0();
        return;
    }

    private static final void P(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (!p0.g) {
            p0.g0();
        }
        return;
    }

    private static final void Q(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        if (p0.g) {
            p0.f0();
        }
        return;
    }

    private final void R()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.logsummary.adapter.DataGroupAdapter();
        this.d = v0_1;
        v0_1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.requireActivity(), "暂无统计内容"));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        String v1_0 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_4 = v0_3.recyclerViewData;
        v0_4.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        String v2_2 = this.d;
        if (v2_2 != null) {
            v1_0 = v2_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("dataGroupAdapter");
        }
        v0_4.setAdapter(v1_0);
        this.N();
        this.M();
        this.O();
        this.H();
        return;
    }

    private final void S(int p5)
    {
        StringBuilder v0_0 = java.util.Calendar.getInstance();
        String v1_8 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
        if (p5 == null) {
            String v5_2 = v1_8.format(v0_0.getTime());
            StringBuilder v0_1 = this.G();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "today");
            v0_1.n(v5_2, v5_2);
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("加载今天数据: ");
            v0_3.append(v5_2);
            com.yunke.util.j.a("日志面板", v0_3.toString());
            return;
        } else {
            if (p5 == 1) {
                String v5_4 = this.E();
                this.G().n(((String) v5_4.getFirst()), ((String) v5_4.getSecond()));
                StringBuilder v0_5 = v5_4.getFirst();
                String v5_5 = v5_4.getSecond();
                String v1_7 = new StringBuilder();
                v1_7.append("加载当前周数据: ");
                v1_7.append(v0_5);
                v1_7.append(" 至 ");
                v1_7.append(v5_5);
                com.yunke.util.j.a("日志面板", v1_7.toString());
                return;
            } else {
                if (p5 == 2) {
                    String v5_7 = v0_0.get(1);
                    StringBuilder v0_8 = (v0_0.get(2) + 1);
                    this.G().s(v5_7, v0_8);
                    String v1_11 = new StringBuilder();
                    v1_11.append("加载当前月数据: ");
                    v1_11.append(v5_7);
                    v1_11.append("-");
                    v1_11.append(v0_8);
                    com.yunke.util.j.a("日志面板", v1_11.toString());
                    return;
                } else {
                    if (p5 == 3) {
                        String v5_10 = v0_0.get(1);
                        this.G().r(v5_10);
                        StringBuilder v0_11 = new StringBuilder();
                        v0_11.append("加载当前年数据: ");
                        v0_11.append(v5_10);
                        com.yunke.util.j.a("日志面板", v0_11.toString());
                        return;
                    } else {
                        if (p5 == 4) {
                            this.G().g();
                            com.yunke.util.j.a("日志面板", "加载总计数据");
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    private final void T(String p3)
    {
        this.m = p3;
        android.content.Context v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvLogChooseRightTime.setText(this.m);
        if (this.l.length() > 0) {
            String v3_1 = this.j0(this.l, p3);
            if (v3_1 == null) {
                this.a0();
            } else {
                com.yunke.common.util.a.b(this.requireContext(), v3_1);
                return;
            }
        }
        return;
    }

    private final void U(String p3)
    {
        this.l = p3;
        android.content.Context v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvLogChooseLeftTime.setText(this.l);
        if (this.m.length() > 0) {
            String v3_1 = this.j0(p3, this.m);
            if (v3_1 == null) {
                this.a0();
            } else {
                com.yunke.common.util.a.b(this.requireContext(), v3_1);
                return;
            }
        }
        return;
    }

    private final void V(String p3, String p4, int p5)
    {
        boolean v0_1 = new StringBuilder();
        v0_1.append(p3);
        v0_1.append("---");
        v0_1.append(p4);
        v0_1.append("---");
        v0_1.append(p5);
        com.yunke.util.j.a("日志面板", v0_1.toString());
        this.G().q(p5);
        this.G().p(p3);
        if (this.g) {
            this.i = p4;
            this.j = p3;
            this.k = p5;
        }
        this.b0(p4, p5);
        this.h = 1;
        return;
    }

    private final kotlin.Triple W(String p8)
    {
        try {
            String v8_9 = kotlin.text.Regex.find$default(new kotlin.text.Regex("(\\d{4})年(\\d{1,2})月(\\d{1,2})日"), p8, 0, 2, 0);
        } catch (Exception) {
            return 0;
        }
        if (v8_9 == null) {
            return 0;
        } else {
            String v3_2 = ((String) v8_9.getGroupValues().get(1));
            String v5_6 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(Integer.parseInt(((String) v8_9.getGroupValues().get(2))))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "format(format, *args)");
            String v8_8 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(Integer.parseInt(((String) v8_9.getGroupValues().get(3))))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "format(format, *args)");
            return new kotlin.Triple(v3_2, v5_6, v8_8);
        }
    }

    private final kotlin.Pair X(String p8, int p9)
    {
        if (p9 == null) {
            return new kotlin.Pair(p8, p8);
        } else {
            try {
                if (p9 == 1) {
                    String v8_1 = kotlin.text.StringsKt.split$default(p8, new String[] {","}), 0, 0, 6, 0);
                    if (v8_1.size() == 2) {
                        return new kotlin.Pair(kotlin.text.StringsKt.trim(((String) v8_1.get(0))).toString(), kotlin.text.StringsKt.trim(((String) v8_1.get(1))).toString());
                    }
                }
            } catch (Exception) {
            }
            return 0;
        }
    }

    private final Integer Y(String p1)
    {
        try {
            return Integer.valueOf(Integer.parseInt(p1));
        } catch (Exception) {
            return 0;
        }
    }

    private final kotlin.Pair Z(String p8)
    {
        try {
            Integer v8_6 = kotlin.text.StringsKt.split$default(p8, new String[] {"-"}), 0, 0, 6, 0);
        } catch (Exception) {
            return 0;
        }
        if (v8_6.size() != 2) {
            return 0;
        } else {
            return new kotlin.Pair(Integer.valueOf(Integer.parseInt(((String) v8_6.get(0)))), Integer.valueOf(Integer.parseInt(((String) v8_6.get(1)))));
        }
    }

    private final void a0()
    {
        String v0_0 = this.l;
        String v1_0 = this.m;
        com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel v2_3 = new StringBuilder();
        v2_3.append("开始时间: ");
        v2_3.append(v0_0);
        v2_3.append(", 结束时间: ");
        v2_3.append(v1_0);
        com.yunke.util.j.a("自定义日期", v2_3.toString());
        String v0_3 = this.C(this.l);
        String v1_3 = this.C(this.m);
        if ((v0_3 != null) && (v1_3 != null)) {
            this.G().q(1);
            this.G().n(v0_3, v1_3);
        }
        return;
    }

    private final void b0(String p2, int p3)
    {
        if ((p3 == null) || (p3 == 1)) {
            int v2_8 = this.X(p2, p3);
            if (v2_8 != 0) {
                this.G().n(((String) v2_8.getFirst()), ((String) v2_8.getSecond()));
            }
        } else {
            if (p3 == 2) {
                int v2_3 = this.Z(p2);
                if (v2_3 != 0) {
                    this.G().s(((Number) v2_3.getFirst()).intValue(), ((Number) v2_3.getSecond()).intValue());
                    return;
                }
            } else {
                if (p3 == 3) {
                    int v2_7 = this.Y(p2);
                    if (v2_7 != 0) {
                        this.G().r(v2_7.intValue());
                        return;
                    }
                } else {
                    if (p3 == 4) {
                        this.G().g();
                        return;
                    }
                }
            }
        }
        return;
    }

    private final void c0(int p3)
    {
        String v0_0 = this.e;
        this.e = p3;
        this.h0(p3);
        this.G().q(p3);
        if ((v0_0 != p3) || ((!this.h) && (p3 == 0))) {
            this.S(p3);
            this.h = 1;
            if (v0_0 != p3) {
                this.i = "";
                this.j = "";
                this.k = p3;
            }
        }
        return;
    }

    private final void d0()
    {
        com.lxj.xpopup.core.BasePopupView v0_6;
        if (this.m.length() <= 0) {
            v0_6 = this.D();
        } else {
            v0_6 = this.m;
        }
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog v2_0 = Boolean.FALSE;
        com.lxj.xpopup.XPopup$Builder v1_2 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).M(v2_0).N(v2_0);
        android.content.Context v3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "requireContext()");
        v1_2.r(new com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog(v3, "终止时间", v0_6).i0(new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$showEndDatePicker$1(this))).P();
        return;
    }

    private final void e0()
    {
        com.lxj.xpopup.core.BasePopupView v0_6;
        if (this.l.length() <= 0) {
            v0_6 = this.D();
        } else {
            v0_6 = this.l;
        }
        com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog v2_0 = Boolean.FALSE;
        com.lxj.xpopup.XPopup$Builder v1_2 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).M(v2_0).N(v2_0);
        android.content.Context v3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "requireContext()");
        v1_2.r(new com.yunke.helper.ui.logsummary.dialog.ChooseSingleDateDialog(v3, "起始时间", v0_6).i0(new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$showStartDatePicker$1(this))).P();
        return;
    }

    private final void f0()
    {
        if ((this.g) && (this.i.length() == 0)) {
            String v0_29 = this.e;
            this.k = v0_29;
            if (v0_29 == null) {
                String v0_15 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "today");
                this.i = v0_15;
                String v0_20 = ((String) this.G().i().getValue());
                if (v0_20 == null) {
                    v0_20 = "今天";
                }
                this.j = v0_20;
            } else {
                if (v0_29 == 1) {
                    String v0_21 = this.E();
                    androidx.constraintlayout.widget.ConstraintLayout v1_16 = v0_21.getFirst();
                    String v0_22 = v0_21.getSecond();
                    String v2_3 = new StringBuilder();
                    v2_3.append(v1_16);
                    v2_3.append(",");
                    v2_3.append(v0_22);
                    this.i = v2_3.toString();
                    String v0_28 = ((String) this.G().i().getValue());
                    if (v0_28 == null) {
                        v0_28 = "本周";
                    }
                    this.j = v0_28;
                } else {
                    if (v0_29 == 2) {
                        String v0_30 = java.util.Calendar.getInstance();
                        int v3_1 = v0_30.get(1);
                        String v0_36 = String.format("%02d", java.util.Arrays.copyOf(new Object[] {Integer.valueOf((v0_30.get(2) + 1))}), 1));
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_36, "format(format, *args)");
                        androidx.constraintlayout.widget.ConstraintLayout v1_21 = new StringBuilder();
                        v1_21.append(v3_1);
                        v1_21.append("-");
                        v1_21.append(v0_36);
                        this.i = v1_21.toString();
                        String v0_42 = ((String) this.G().i().getValue());
                        if (v0_42 == null) {
                            v0_42 = "本月";
                        }
                        this.j = v0_42;
                    } else {
                        if (v0_29 == 3) {
                            this.i = String.valueOf(java.util.Calendar.getInstance().get(1));
                            String v0_7 = ((String) this.G().i().getValue());
                            if (v0_7 == null) {
                                v0_7 = "今年";
                            }
                            this.j = v0_7;
                        } else {
                            if (v0_29 == 4) {
                                this.i = "total";
                                String v0_12 = ((String) this.G().i().getValue());
                                if (v0_12 == null) {
                                    v0_12 = "总计";
                                }
                                this.j = v0_12;
                            }
                        }
                    }
                }
            }
        }
        this.g = 0;
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = this.b;
        int v3_0 = 0;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.tvTopChooseTwo;
        v1_3.setBackgroundResource(2131233246);
        v1_3.setTextColor(v1_3.getResources().getColor(2131100601));
        androidx.constraintlayout.widget.ConstraintLayout v1_5 = this.b;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_7 = v1_5.tvTopChooseOne;
        v1_7.setBackground(0);
        v1_7.setTextColor(v1_7.getResources().getColor(2131100620));
        androidx.constraintlayout.widget.ConstraintLayout v1_8 = this.b;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        v1_8.timeTypeSelector.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v1_10 = this.b;
        if (v1_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        v1_10.flTimeSelector.setVisibility(8);
        androidx.constraintlayout.widget.ConstraintLayout v1_12 = this.b;
        if (v1_12 != null) {
            v3_0 = v1_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_0.clZdyBaseView.setVisibility(0);
        this.a0();
        return;
    }

    private final void g0()
    {
        int v0_0 = this.g;
        this.g = 1;
        int v2_4 = this.b;
        StringBuilder v4_0 = 0;
        if (v2_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_4 = 0;
        }
        v2_4.clZdyBaseView.setVisibility(8);
        int v2_0 = this.b;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_1 = v2_0.tvTopChooseOne;
        v2_1.setBackgroundResource(2131233246);
        v2_1.setTextColor(v2_1.getResources().getColor(2131100601));
        int v2_2 = this.b;
        if (v2_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        int v2_3 = v2_2.tvTopChooseTwo;
        v2_3.setBackground(0);
        v2_3.setTextColor(v2_3.getResources().getColor(2131100620));
        int v2_5 = this.b;
        if (v2_5 != 0) {
            v4_0 = v2_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v4_0.timeTypeSelector.setVisibility(0);
        this.i0();
        if (v0_0 != 0) {
            if (!this.h) {
                this.S(this.e);
                this.h = 1;
            }
            return;
        } else {
            if (this.i.length() <= 0) {
                this.S(this.e);
            } else {
                int v0_6 = this.j;
                int v2_7 = this.i;
                int v3_2 = this.k;
                StringBuilder v4_2 = new StringBuilder();
                v4_2.append("从自定义模式切换回来，使用保存的按系统模式参数: ");
                v4_2.append(v0_6);
                v4_2.append(", ");
                v4_2.append(v2_7);
                v4_2.append(", type: ");
                v4_2.append(v3_2);
                com.yunke.util.j.a("日志面板", v4_2.toString());
                this.e = this.k;
                this.G().q(this.k);
                this.G().p(this.j);
                this.b0(this.i, this.k);
            }
            this.h = 1;
            return;
        }
    }

    private final void h0(int p18)
    {
        com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView v2_1 = this.b;
        com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding v3 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        com.yunke.helper.ui.logsummary.view.TotalTimeSelectorView v6_0;
        v2_1.flTimeSelector.removeAllViews();
        if (p18 == 0) {
            int v12_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_0, "requireContext()");
            v6_0 = new com.yunke.helper.ui.logsummary.view.DayTimeSelectorView(v12_0, 0, 0, 6, 0);
        } else {
            if (p18 == 1) {
                int v11_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "requireContext()");
                int v10_1 = new com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView(v11_2, 0, 0, 6, 0);
                v10_1.setMultiSelectMode(1);
                v10_1.setOnMultiWeekSelectedListener(new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$updateTimeSelector$1(this));
                v6_0 = v10_1;
            } else {
                if (p18 == 2) {
                    int v10_2 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "requireContext()");
                    v6_0 = new com.yunke.helper.ui.logsummary.view.MonthTimeSelectorView(v10_2, 0, 0, 6, 0);
                } else {
                    if (p18 == 3) {
                        int v9_2 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "requireContext()");
                        v6_0 = new com.yunke.helper.ui.logsummary.view.YearTimeSelectorView(v9_2, 0, 0, 6, 0);
                    } else {
                        if (p18 == 4) {
                            android.content.Context v8_2 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "requireContext()");
                            v6_0 = new com.yunke.helper.ui.logsummary.view.TotalTimeSelectorView(v8_2, 0, 0, 6, 0);
                        } else {
                            com.yunke.helper.ui.logsummary.view.TotalTimeSelectorView v7_2 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "requireContext()");
                            v6_0 = new com.yunke.helper.ui.logsummary.view.DayTimeSelectorView(v7_2, 0, 0, 6, 0);
                        }
                    }
                }
            }
        }
        this.f = v6_0;
        v6_0.setOnTimeSelectedListener(new com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment$updateTimeSelector$2(this));
        android.widget.FrameLayout v1_5 = this.b;
        if (v1_5 != null) {
            v3 = v1_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.flTimeSelector.addView(this.f);
        this.i0();
        return;
    }

    private final void i0()
    {
        int v1 = 8;
        int v2_0 = 0;
        if (!this.g) {
            android.widget.FrameLayout v0_3 = this.b;
            if (v0_3 != null) {
                v2_0 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_0.flTimeSelector.setVisibility(8);
            return;
        } else {
            android.widget.FrameLayout v0_1 = this.b;
            if (v0_1 != null) {
                v2_0 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (this.e != 4) {
                v1 = 0;
            }
            v2_0.flTimeSelector.setVisibility(v1);
            return;
        }
    }

    private final String j0(String p6, String p7)
    {
        int v6_1 = this.W(p6);
        int v7_1 = this.W(p7);
        if ((v6_1 != 0) && (v7_1 != 0)) {
            int v0_2 = java.util.Calendar.getInstance();
            long v1_1 = java.util.Calendar.getInstance();
            v1_1.set(Integer.parseInt(((String) v7_1.getFirst())), (Integer.parseInt(((String) v7_1.getSecond())) - 1), Integer.parseInt(((String) v7_1.getThird())));
            if (v1_1.getTimeInMillis() <= v0_2.getTimeInMillis()) {
                if (this.B(v6_1, v7_1) <= 0) {
                    if (this.F(v6_1, v7_1) <= 90) {
                        return 0;
                    } else {
                        return "时间间隔不能超过90天";
                    }
                } else {
                    return "开始日期不能大于结束日期";
                }
            } else {
                return "不能选择超过今天的日期";
            }
        } else {
            return "日期格式错误";
        }
    }

    public static synthetic void m(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.J(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.I(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.P(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.Q(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.logsummary.adapter.DataGroupAdapter q(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.logsummary.viewmodel.LogSummeryViewModel r(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0)
    {
        return p0.G();
    }

    public static final synthetic boolean s(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void t(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, String p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic void u(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, String p1)
    {
        p0.U(p1);
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, String p1, String p2, int p3)
    {
        p0.V(p1, p2, p3);
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, int p1)
    {
        p0.c0(p1);
        return;
    }

    public static final synthetic void x(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void y(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, String p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void z(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p0, int p1)
    {
        p0.k = p1;
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.core.widget.NestedScrollView v1_1 = com.yunke.helper.ui.databinding.FragmentHomeIntelligentAssistantImageBinding.inflate(p1, p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "inflate(inflater, container, false)");
        this.b = v1_1;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        androidx.core.widget.NestedScrollView v1_2 = v1_1.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.root");
        return v1_2;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.R();
        this.L();
        return;
    }
}
