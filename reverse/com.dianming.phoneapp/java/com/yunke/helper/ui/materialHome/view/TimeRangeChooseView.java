package com.yunke.helper.ui.materialHome.view;
public final class TimeRangeChooseView extends androidx.constraintlayout.widget.ConstraintLayout implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding a;
    private String b;
    private String c;
    private com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener d;
    private String e;
    private String f;

    static TimeRangeChooseView()
    {
        return;
    }

    public TimeRangeChooseView(android.content.Context p2, android.util.AttributeSet p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3);
        super.b = "";
        super.c = "";
        super.e = "开始时间";
        super.f = "结束时间";
        super.initView();
        return;
    }

    public synthetic TimeRangeChooseView(android.content.Context p1, android.util.AttributeSet p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.view.TimeRangeChooseView p0, android.widget.TextView p1, boolean p2, java.util.Date p3, android.view.View p4)
    {
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView.k(p0, p1, p2, p3, p4);
        return;
    }

    private final String e(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final void g()
    {
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener v0_0 = java.util.Calendar.getInstance();
        String v1_2 = java.util.Calendar.getInstance();
        v1_2.add(5, 7);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener v0_5 = v0_0.getTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "currentTime.time");
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener v0_1 = this.e(v0_5);
        String v1_0 = v1_2.getTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "endTimeCalendar.time");
        String v1_1 = this.e(v1_0);
        this.b = v0_1;
        this.c = v1_1;
        String v2_1 = this.a;
        com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding v3_0 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.tvStartTime.setText(v0_1);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener v0_2 = this.a;
        if (v0_2 != null) {
            v3_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3_0.tvEndTime.setText(v1_1);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener v0_4 = this.d;
        if (v0_4 != null) {
            v0_4.a(this.b, this.c);
        }
        return;
    }

    private final void initView()
    {
        android.widget.TextView v0_1 = com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding.inflate(android.view.LayoutInflater.from(this.getContext()), this, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(context), this, true)");
        this.a = v0_1;
        String v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvStartTime.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvEndTime.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvStartTimeTitle.setText(this.e);
        android.widget.TextView v0_8 = this.a;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvEndTimeTitle.setText(this.f);
        this.g();
        return;
    }

    private final void j(android.widget.TextView p8, boolean p9)
    {
        java.util.Calendar v0 = java.util.Calendar.getInstance();
        java.util.Calendar v1 = java.util.Calendar.getInstance();
        java.util.Calendar v2 = java.util.Calendar.getInstance();
        v1.set(2030, 0, 1);
        try {
            if (p9 == 0) {
                if (android.text.TextUtils.isEmpty(this.c)) {
                    if (!android.text.TextUtils.isEmpty(this.b)) {
                        java.util.Date v3_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(this.b);
                        if (v3_2 != null) {
                            v2.setTime(v3_2);
                            v0.setTime(v3_2);
                        }
                    }
                } else {
                    java.util.Date v3_4 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(this.c);
                    if (v3_4 != null) {
                        v2.setTime(v3_4);
                    }
                }
            } else {
                if (!android.text.TextUtils.isEmpty(this.b)) {
                    java.util.Date v3_6 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(this.b);
                    if (v3_6 != null) {
                        v2.setTime(v3_6);
                    }
                }
            }
        } catch (Exception) {
        }
        if (p9 != 0) {
            v0.set(v0.get(1), v0.get(2), v0.get(5));
        }
        java.util.Date v3_9 = new boolean[6];
        v3_9 = {0, 0, 1, 1, 1, 1};
        new m.b(this.getContext(), new com.yunke.helper.ui.materialHome.view.n(this, p8, p9)).G("请选择时间").E(-16777216).x(this.getContext().getResources().getColor(2131099999)).h(this.getContext().getResources().getColor(2131100620)).H(v3_9).k(v2).v(v0, v1).b().x();
        return;
    }

    private static final void k(com.yunke.helper.ui.materialHome.view.TimeRangeChooseView p0, android.widget.TextView p1, boolean p2, java.util.Date p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "date");
        String v3_1 = p0.e(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            p1.setText(v3_1);
            if (p2 == null) {
                if ((android.text.TextUtils.isEmpty(p0.b)) || (v3_1.compareTo(p0.b) > 0)) {
                    p0.c = v3_1;
                } else {
                    com.yunke.helper.util.f.a("结束时间必须晚于开始时间");
                    return;
                }
            } else {
                p0.b = v3_1;
                if ((!android.text.TextUtils.isEmpty(p0.c)) && (p0.c.compareTo(p0.b) <= 0)) {
                    android.widget.TextView v1_9 = p0.a;
                    if (v1_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_9 = 0;
                    }
                    v1_9.tvEndTime.setText("");
                    p0.c = "";
                }
            }
            android.widget.TextView v1_12 = p0.d;
            if (v1_12 != null) {
                v1_12.a(p0.b, p0.c);
            }
        }
        return;
    }

    public final void c()
    {
        this.g();
        return;
    }

    public final void d()
    {
        this.b = "";
        this.c = "";
        String v1_3 = this.a;
        String v2_0 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.tvStartTime.setText("");
        String v1_0 = this.a;
        if (v1_0 != null) {
            v2_0 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2_0.tvEndTime.setText("");
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener v0_1 = this.d;
        if (v0_1 != null) {
            v0_1.a(this.b, this.c);
        }
        return;
    }

    public final boolean f()
    {
        if ((android.text.TextUtils.isEmpty(this.b)) || ((android.text.TextUtils.isEmpty(this.c)) || (this.c.compareTo(this.b) <= 0))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final String getEndTime()
    {
        return this.c;
    }

    public final String getStartTime()
    {
        return this.b;
    }

    public final void h(String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "startTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "endTime");
        com.yunke.helper.ui.databinding.ViewTimeRangeChooseItemBinding v1 = 0;
        if (!android.text.TextUtils.isEmpty(p4)) {
            this.b = p4;
            android.widget.TextView v0_1 = this.a;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.tvStartTime.setText(p4);
        }
        if (!android.text.TextUtils.isEmpty(p5)) {
            this.c = p5;
            android.widget.TextView v4_2 = this.a;
            if (v4_2 != null) {
                v1 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.tvEndTime.setText(p5);
        }
        return;
    }

    public final void i(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "startTitle");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "endTitle");
        this.setStartTimeTitle(p2);
        this.setEndTimeTitle(p3);
        return;
    }

    public void onClick(android.view.View p5)
    {
        android.widget.TextView v5_2;
        int v0_0 = 0;
        if (p5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = Integer.valueOf(p5.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.tvStartTime.getId();
        if ((v5_2 == null) || (v5_2.intValue() != v1_2)) {
            int v1_3 = this.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_5 = v1_3.tvEndTime.getId();
            if ((v5_2 != null) && (v5_2.intValue() == v1_5)) {
                android.widget.TextView v5_6 = this.a;
                if (v5_6 != null) {
                    v0_0 = v5_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.widget.TextView v5_7 = v0_0.tvEndTime;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "binding.tvEndTime");
                this.j(v5_7, 0);
            }
            return;
        } else {
            android.widget.TextView v5_1 = this.a;
            if (v5_1 != null) {
                v0_0 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.TextView v5_3 = v0_0.tvStartTime;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "binding.tvStartTime");
            this.j(v5_3, 1);
            return;
        }
    }

    public final void setEndTimeLineVisible(boolean p2)
    {
        android.view.View v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v2_1;
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v0_0.viewEndTimeLine.setVisibility(v2_1);
        return;
    }

    public final void setEndTimeTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        this.f = p2;
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvEndTimeTitle.setText(p2);
        return;
    }

    public final void setOnTimeRangeChangeListener(com.yunke.helper.ui.materialHome.view.TimeRangeChooseView$OnTimeRangeChangeListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.d = p2;
        return;
    }

    public final void setStartTimeTitle(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "title");
        this.e = p2;
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvStartTimeTitle.setText(p2);
        return;
    }
}
