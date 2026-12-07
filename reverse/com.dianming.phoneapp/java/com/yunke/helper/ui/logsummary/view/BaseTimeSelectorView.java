package com.yunke.helper.ui.logsummary.view;
public abstract class BaseTimeSelectorView extends android.widget.FrameLayout {
    public static final int k = 8;
    protected com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding a;
    protected android.widget.TextView b;
    protected android.widget.LinearLayout c;
    protected android.widget.TextView d;
    protected android.widget.FrameLayout e;
    protected android.widget.TextView f;
    private boolean g;
    private com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView$OnTimeSelectedListener h;
    private java.util.Calendar i;
    private String j;

    static BaseTimeSelectorView()
    {
        return;
    }

    public BaseTimeSelectorView(android.content.Context p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, 0, 0, 6, 0);
        return;
    }

    public BaseTimeSelectorView(android.content.Context p8, android.util.AttributeSet p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        this(p8, p9, 0, 4, 0);
        return;
    }

    public BaseTimeSelectorView(android.content.Context p2, android.util.AttributeSet p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4);
        String v2_1 = java.util.Calendar.getInstance();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getInstance()");
        super.i = v2_1;
        super.j = "";
        super.t();
        return;
    }

    public synthetic BaseTimeSelectorView(android.content.Context p1, android.util.AttributeSet p2, int p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    private final void J()
    {
        if (!this.N()) {
            this.getBinding().flTimeContent.setVisibility(8);
            this.getBinding().llBottomCollapse.setVisibility(8);
            return;
        } else {
            this.g = 0;
            this.getBinding().flTimeContent.setVisibility(8);
            this.getBinding().llBottomCollapse.setVisibility(8);
            return;
        }
    }

    private final void P()
    {
        String v0_0 = this.m();
        android.widget.TextView v1 = this.getTvStatisticsDeadline();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("统计数据截止至");
        v2_1.append(v0_0);
        v1.setText(v2_1.toString());
        return;
    }

    public static synthetic void d(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.r(p0, p1);
        return;
    }

    public static synthetic void f(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, kotlin.jvm.functions.Function0 p1, android.view.View p2)
    {
        com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.p(p0, p1, p2);
        return;
    }

    public static synthetic void h(kotlin.jvm.functions.Function0 p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.o(p0, p1);
        return;
    }

    public static synthetic void j(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, android.view.View p1)
    {
        com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView.q(p0, p1);
        return;
    }

    public static final synthetic boolean k(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0)
    {
        return p0.g;
    }

    public static final synthetic void l(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    private final void n()
    {
        this.M();
        android.widget.TextView v0_1 = new com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView$initCommonSelector$toggleExpand$1(this);
        if (!this.N()) {
            this.getBinding().clTopShowTime.setClickable(0);
        } else {
            this.getBinding().clTopShowTime.setOnClickListener(new com.yunke.helper.ui.logsummary.view.a(v0_1));
            this.getBinding().clTopShowTime.setClickable(1);
        }
        this.getBinding().llBottomCollapse.setOnClickListener(new com.yunke.helper.ui.logsummary.view.b(this, v0_1));
        this.getBinding().tvPrev.setOnClickListener(new com.yunke.helper.ui.logsummary.view.c(this));
        this.getBinding().tvNext.setOnClickListener(new com.yunke.helper.ui.logsummary.view.d(this));
        this.J();
        return;
    }

    private static final void o(kotlin.jvm.functions.Function0 p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$toggleExpand");
        p0.invoke();
        return;
    }

    private static final void p(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, kotlin.jvm.functions.Function0 p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$toggleExpand");
        if (p0.g) {
            p1.invoke();
        }
        return;
    }

    private static final void q(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.z();
        return;
    }

    private static final void r(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.y();
        return;
    }

    private final void t()
    {
        android.widget.TextView v0_12 = com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "inflate(LayoutInflater.from(context), this, true)");
        this.setBinding(v0_12);
        android.widget.TextView v0_2 = this.getBinding().tvPrev;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.tvPrev");
        this.setTvPrev(v0_2);
        android.widget.TextView v0_4 = this.getBinding().tvNext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "binding.tvNext");
        this.setTvNext(v0_4);
        android.widget.TextView v0_6 = this.getBinding().clTotalAllBg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "binding.clTotalAllBg");
        this.setClTotalAllBg(v0_6);
        android.widget.TextView v0_9 = this.getBinding().flTimeContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "binding.flTimeContent");
        this.setFlTimeContent(v0_9);
        android.widget.TextView v0_11 = this.getBinding().tvStatisticsDeadline;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "binding.tvStatisticsDeadline");
        this.setTvStatisticsDeadline(v0_11);
        this.n();
        this.s();
        this.u();
        return;
    }

    private final void u()
    {
        this.j = this.getInitialTimeText();
        this.getBinding().tvCurrentTime.setText(this.j);
        this.P();
        this.C();
        return;
    }

    private final boolean v(java.util.Calendar p6, java.util.Calendar p7)
    {
        int v0_0 = this.getTimeType();
        if (v0_0 == 0) {
            if ((p6.get(1) <= p7.get(1)) && ((p6.get(1) != p7.get(1)) || (p6.get(6) <= p7.get(6)))) {
                return 0;
            } else {
                return 1;
            }
        } else {
            if (v0_0 == 1) {
                if ((p6.get(1) <= p7.get(1)) && ((p6.get(1) != p7.get(1)) || (p6.get(3) <= p7.get(3)))) {
                    return 0;
                } else {
                    return 1;
                }
            } else {
                if (v0_0 == 2) {
                    if ((p6.get(1) <= p7.get(1)) && ((p6.get(1) != p7.get(1)) || (p6.get(2) <= p7.get(2)))) {
                        return 0;
                    } else {
                        return 1;
                    }
                } else {
                    if (v0_0 == 3) {
                        if (p6.get(1) <= p7.get(1)) {
                            return 0;
                        } else {
                            return 1;
                        }
                    } else {
                        return 0;
                    }
                }
            }
        }
    }

    protected final void A(int p3)
    {
        this.i.add(3, p3);
        this.F();
        return;
    }

    protected final void B(int p3)
    {
        this.i.add(1, p3);
        this.G();
        return;
    }

    protected final void C()
    {
        com.yunke.util.j.a("BaseTimeSelector", "notifyTimeSelected called");
        this.getBinding().tvCurrentTime.setText(this.j);
        String v0_6 = this.j;
        String v2_0 = new StringBuilder();
        v2_0.append("Updated tvCurrentTime to: ");
        v2_0.append(v0_6);
        com.yunke.util.j.a("BaseTimeSelector", v2_0.toString());
        String v0_2 = this.h;
        if (v0_2 != null) {
            v0_2.a(this.j, this.getCurrentTimeValue(), this.getTimeType());
        }
        com.yunke.util.j.a("BaseTimeSelector", "Called timeSelectedListener");
        return;
    }

    protected void D()
    {
        return;
    }

    protected void E()
    {
        return;
    }

    protected void F()
    {
        return;
    }

    protected void G()
    {
        return;
    }

    protected final void H(int p8, java.util.List p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "buttons");
        String v0_5 = p9.size();
        String v1_2 = new StringBuilder();
        v1_2.append("selectButton called with index: ");
        v1_2.append(p8);
        v1_2.append(", buttons count: ");
        v1_2.append(v0_5);
        com.yunke.util.j.a("BaseTimeSelector", v1_2.toString());
        String v0_2 = p9.iterator();
        int v2_0 = 0;
        while (v0_2.hasNext()) {
            StringBuilder v3_1 = v0_2.next();
            int v4 = (v2_0 + 1);
            if (v2_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            StringBuilder v3_2 = ((android.widget.TextView) v3_1);
            v3_2.setBackgroundResource(2131100677);
            v3_2.setTextColor(this.getContext().getResources().getColor(2131099727));
            StringBuilder v3_4 = new StringBuilder();
            v3_4.append("Reset button ");
            v3_4.append(v2_0);
            v3_4.append(" style");
            com.yunke.util.j.a("BaseTimeSelector", v3_4.toString());
            v2_0 = v4;
        }
        if ((p8 < null) || (p8 >= p9.size())) {
            StringBuilder v9_2 = new StringBuilder();
            v9_2.append("Invalid selectedIndex: ");
            v9_2.append(p8);
            com.yunke.util.j.a("BaseTimeSelector", v9_2.toString());
            return;
        } else {
            ((android.widget.TextView) p9.get(p8)).setBackgroundResource(2131230852);
            ((android.widget.TextView) p9.get(p8)).setTextColor(this.getContext().getResources().getColor(17170443));
            StringBuilder v9_6 = new StringBuilder();
            v9_6.append("Set selected style for button ");
            v9_6.append(p8);
            com.yunke.util.j.a("BaseTimeSelector", v9_6.toString());
            return;
        }
    }

    protected final void I(int p2, int p3, int p4)
    {
        this.i.set(p2, (p3 - 1), p4);
        this.D();
        return;
    }

    protected final void K(int p3, int p4)
    {
        this.i.set(p3, (p4 - 1), 1);
        this.E();
        return;
    }

    protected final void L(int p3, int p4)
    {
        this.i.set(1, p3);
        this.i.set(3, p4);
        this.F();
        return;
    }

    protected abstract void M();

    protected abstract boolean N();

    protected final void O(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "timeText");
        String v0_2 = new StringBuilder();
        v0_2.append("updateCurrentTime called with: ");
        v0_2.append(p3);
        com.yunke.util.j.a("BaseTimeSelector", v0_2.toString());
        this.j = p3;
        this.P();
        this.C();
        return;
    }

    protected final com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding getBinding()
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected final android.widget.LinearLayout getClTotalAllBg()
    {
        int v0_0 = this.c;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("clTotalAllBg");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected final java.util.Calendar getCurrentCalendar()
    {
        return this.i;
    }

    protected abstract String getCurrentTimeValue();

    protected final android.widget.FrameLayout getFlTimeContent()
    {
        int v0_0 = this.e;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("flTimeContent");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected abstract String getInitialTimeText();

    public final String getStatisticsDeadlineText()
    {
        String v0_0 = this.m();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("统计数据截止至");
        v1_1.append(v0_0);
        return v1_1.toString();
    }

    protected abstract int getTimeType();

    protected final android.widget.TextView getTvNext()
    {
        int v0_0 = this.d;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvNext");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected final android.widget.TextView getTvPrev()
    {
        int v0_0 = this.b;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvPrev");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected final android.widget.TextView getTvStatisticsDeadline()
    {
        int v0_0 = this.f;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvStatisticsDeadline");
            return 0;
        } else {
            return v0_0;
        }
    }

    protected String m()
    {
        String v0_0 = java.util.Calendar.getInstance();
        int v1_13 = java.util.Calendar.getInstance();
        v1_13.setTime(this.i.getTime());
        int v2_19 = this.getTimeType();
        if (v2_19 == 0) {
            String v0_13 = this.i.get(1);
            int v1_12 = (this.i.get(2) + 1);
            int v2_10 = this.i.get(5);
            StringBuilder v6_10 = new StringBuilder();
            v6_10.append(v0_13);
            v6_10.append("年");
            v6_10.append(v1_12);
            v6_10.append("月");
            v6_10.append(v2_10);
            v6_10.append("日23:59:59");
            return v6_10.toString();
        } else {
            if (v2_19 == 1) {
                v1_13.set(7, 1);
                if ((v1_13.get(1) != v0_0.get(1)) || ((v1_13.get(3) != v0_0.get(3)) || (v0_0.get(7) == 1))) {
                    String v0_18 = v1_13.get(1);
                    int v2_15 = (v1_13.get(2) + 1);
                    int v1_14 = v1_13.get(5);
                    StringBuilder v6_12 = new StringBuilder();
                    v6_12.append(v0_18);
                    v6_12.append("年");
                    v6_12.append(v2_15);
                    v6_12.append("月");
                    v6_12.append(v1_14);
                    v6_12.append("日23:59:59");
                    return v6_12.toString();
                } else {
                    int v1_15 = v0_0.get(1);
                    int v2_18 = (v0_0.get(2) + 1);
                    String v0_20 = v0_0.get(5);
                    StringBuilder v6_14 = new StringBuilder();
                    v6_14.append(v1_15);
                    v6_14.append("年");
                    v6_14.append(v2_18);
                    v6_14.append("月");
                    v6_14.append(v0_20);
                    v6_14.append("日23:59:59");
                    return v6_14.toString();
                }
            } else {
                if (v2_19 == 2) {
                    int v2_21 = this.i.get(1);
                    int v9_3 = this.i.get(2);
                    int v10_2 = (v9_3 + 1);
                    if ((v2_21 != v0_0.get(1)) || (v10_2 != (v0_0.get(2) + 1))) {
                        v1_13.set(1, v2_21);
                        v1_13.set(2, v9_3);
                        v1_13.set(5, v1_13.getActualMaximum(5));
                        String v0_2 = v1_13.get(5);
                        int v1_1 = new StringBuilder();
                        v1_1.append(v2_21);
                        v1_1.append("年");
                        v1_1.append(v10_2);
                        v1_1.append("月");
                        v1_1.append(v0_2);
                        v1_1.append("日23:59:59");
                        return v1_1.toString();
                    } else {
                        int v1_2 = v0_0.get(1);
                        int v2_1 = (v0_0.get(2) + 1);
                        String v0_4 = v0_0.get(5);
                        StringBuilder v6_2 = new StringBuilder();
                        v6_2.append(v1_2);
                        v6_2.append("年");
                        v6_2.append(v2_1);
                        v6_2.append("月");
                        v6_2.append(v0_4);
                        v6_2.append("日23:59:59");
                        return v6_2.toString();
                    }
                } else {
                    if (v2_19 == 3) {
                        int v1_4 = this.i.get(1);
                        if (v1_4 != v0_0.get(1)) {
                            String v0_7 = new StringBuilder();
                            v0_7.append(v1_4);
                            v0_7.append("年12月31日23:59:59");
                            return v0_7.toString();
                        } else {
                            int v1_6 = v0_0.get(1);
                            int v2_4 = (v0_0.get(2) + 1);
                            String v0_9 = v0_0.get(5);
                            StringBuilder v6_4 = new StringBuilder();
                            v6_4.append(v1_6);
                            v6_4.append("年");
                            v6_4.append(v2_4);
                            v6_4.append("月");
                            v6_4.append(v0_9);
                            v6_4.append("日23:59:59");
                            return v6_4.toString();
                        }
                    } else {
                        if (v2_19 == 4) {
                            int v1_8 = v0_0.get(1);
                            int v2_6 = (v0_0.get(2) + 1);
                            String v0_12 = v0_0.get(5);
                            StringBuilder v6_6 = new StringBuilder();
                            v6_6.append(v1_8);
                            v6_6.append("年");
                            v6_6.append(v2_6);
                            v6_6.append("月");
                            v6_6.append(v0_12);
                            v6_6.append("日23:59:59");
                            return v6_6.toString();
                        } else {
                            int v1_9 = v0_0.get(1);
                            int v2_8 = (v0_0.get(2) + 1);
                            String v0_15 = v0_0.get(5);
                            StringBuilder v6_8 = new StringBuilder();
                            v6_8.append(v1_9);
                            v6_8.append("年");
                            v6_8.append(v2_8);
                            v6_8.append("月");
                            v6_8.append(v0_15);
                            v6_8.append("日23:59:59");
                            return v6_8.toString();
                        }
                    }
                }
            }
        }
    }

    protected abstract void s();

    protected final void setBinding(com.yunke.helper.ui.databinding.ItemCommonTimeSelectorBinding p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    protected final void setClTotalAllBg(android.widget.LinearLayout p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    protected final void setCurrentCalendar(java.util.Calendar p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }

    protected final void setFlTimeContent(android.widget.FrameLayout p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void setOnTimeSelectedListener(com.yunke.helper.ui.logsummary.view.BaseTimeSelectorView$OnTimeSelectedListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.h = p2;
        return;
    }

    protected final void setTvNext(android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    protected final void setTvPrev(android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    protected final void setTvStatisticsDeadline(android.widget.TextView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    protected final void setYear(int p4)
    {
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("setYear called with: ");
        v0_1.append(p4);
        com.yunke.util.j.a("BaseTimeSelector", v0_1.toString());
        this.i.set(1, p4);
        String v4_2 = this.i.get(1);
        StringBuilder v0_3 = new StringBuilder();
        v0_3.append("Calendar year set to: ");
        v0_3.append(v4_2);
        com.yunke.util.j.a("BaseTimeSelector", v0_3.toString());
        this.G();
        com.yunke.util.j.a("BaseTimeSelector", "onYearChanged called");
        return;
    }

    protected final void w(int p3)
    {
        this.i.add(5, p3);
        this.D();
        return;
    }

    protected final void x(int p3)
    {
        this.i.add(2, p3);
        this.E();
        return;
    }

    public void y()
    {
        int v0_0 = java.util.Calendar.getInstance();
        v0_0.setTime(this.i.getTime());
        java.util.Calendar v1_4 = this.getTimeType();
        if (v1_4 == null) {
            v0_0.add(5, 1);
            java.util.Calendar v1_2 = java.util.Calendar.getInstance();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "tempCalendar");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "now");
            if (!this.v(v0_0, v1_2)) {
                int v0_2 = this.getTimeType();
                if (v0_2 == 0) {
                    this.w(1);
                } else {
                    if (v0_2 == 1) {
                        this.A(1);
                        return;
                    } else {
                        if (v0_2 == 2) {
                            this.x(1);
                            return;
                        } else {
                            if (v0_2 == 3) {
                                this.B(1);
                                return;
                            }
                        }
                    }
                }
            }
        } else {
            if (v1_4 == 1) {
                v0_0.add(3, 1);
            } else {
                if (v1_4 == 2) {
                    v0_0.add(2, 1);
                } else {
                    if (v1_4 == 3) {
                        v0_0.add(1, 1);
                    } else {
                        if (v1_4 != 4) {
                        }
                    }
                }
            }
        }
        return;
    }

    public void z()
    {
        int v0 = this.getTimeType();
        if (v0 == 0) {
            this.w(-1);
            return;
        } else {
            if (v0 == 1) {
                this.A(-1);
                return;
            } else {
                if (v0 == 2) {
                    this.x(-1);
                    return;
                } else {
                    if (v0 == 3) {
                        this.B(-1);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
