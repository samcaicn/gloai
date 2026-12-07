package com.yunke.home.view;
public final class AgentConfigView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.ViewAgentConfigBinding a;
    public com.yunke.home.view.AgentConfigView$a b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public String g;

    public AgentConfigView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public AgentConfigView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public AgentConfigView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public AgentConfigView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        com.kyleduo.switchbutton.SwitchButton v2_11 = com.yunke.home.databinding.ViewAgentConfigBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "inflate(...)");
        super.a = v2_11;
        super.c = -1;
        super.d = -1;
        super.e = -1;
        super.g = "中文";
        v2_11.layoutReply.setOnClickListener(new com.yunke.home.view.a(super));
        super.a.layoutWarmUp.setOnClickListener(new com.yunke.home.view.b(super));
        super.a.layoutLanguage.setOnClickListener(new com.yunke.home.view.c(super));
        super.a.layoutTimer.setOnClickListener(new com.yunke.home.view.d(super));
        super.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.view.e(super));
        return;
    }

    public synthetic AgentConfigView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic void a(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        com.yunke.home.view.AgentConfigView.h(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        com.yunke.home.view.AgentConfigView.i(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.home.view.AgentConfigView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.view.AgentConfigView.j(p0, p1, p2);
        return;
    }

    public static synthetic void d(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        com.yunke.home.view.AgentConfigView.g(p0, p1);
        return;
    }

    public static synthetic void e(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        com.yunke.home.view.AgentConfigView.f(p0, p1);
        return;
    }

    public static final void f(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.AgentConfigView$a v1_1 = p0.b;
        if (v1_1 != null) {
            v1_1.a(p0);
        }
        return;
    }

    public static final void g(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.AgentConfigView$a v1_1 = p0.b;
        if (v1_1 != null) {
            v1_1.d(p0);
        }
        return;
    }

    public static final void h(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.AgentConfigView$a v1_1 = p0.b;
        if (v1_1 != null) {
            v1_1.b(p0);
        }
        return;
    }

    public static final void i(com.yunke.home.view.AgentConfigView p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.view.AgentConfigView$a v1_1 = p0.b;
        if (v1_1 != null) {
            v1_1.c(p0);
        }
        return;
    }

    public static final void j(com.yunke.home.view.AgentConfigView p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.f = p3;
        return;
    }

    public final String getLocale()
    {
        return this.g;
    }

    public final int getReplyCoolingTimeValue()
    {
        return this.d;
    }

    public final int getTimerCoolingTimeValue()
    {
        return this.e;
    }

    public final int getWarmUpCoolingTimeValue()
    {
        return this.c;
    }

    public final boolean k()
    {
        return this.f;
    }

    public final void l(boolean p2, int p3, int p4, int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "locale");
        this.f = p2;
        this.a.btnSwitch.setCheckedNoEvent(p2);
        this.setWarmUp(p4);
        this.setReply(p3);
        this.setTimer(p5);
        this.setLanguage(p6);
        return;
    }

    public final void m(int p1, android.widget.TextView p2, String p3)
    {
        if (p1 != -1) {
            String v0_2 = new StringBuilder;
            v0_2();
            v0_2.append(p1);
            v0_2.append(p3);
            p2.setText(v0_2.toString());
            return;
        } else {
            p2.setText("关闭");
            return;
        }
    }

    public final void setLanguage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "locale");
        this.g = p2;
        this.a.tvLanguageValue.setText(p2);
        return;
    }

    public final void setLocale(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.g = p2;
        return;
    }

    public final void setOnCoolingTimeClick(com.yunke.home.view.AgentConfigView$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }

    public final void setOpen(boolean p1)
    {
        this.f = p1;
        return;
    }

    public final void setReply(int p3)
    {
        this.d = p3;
        androidx.appcompat.widget.AppCompatTextView v0_1 = this.a.etEventCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "etEventCount");
        this.m(p3, v0_1, "秒");
        return;
    }

    public final void setReplyCoolingTimeValue(int p1)
    {
        this.d = p1;
        return;
    }

    public final void setTimer(int p3)
    {
        this.e = p3;
        androidx.appcompat.widget.AppCompatTextView v0_1 = this.a.etTimerCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "etTimerCount");
        this.m(p3, v0_1, "分钟");
        return;
    }

    public final void setTimerCoolingTimeValue(int p1)
    {
        this.e = p1;
        return;
    }

    public final void setWarmUp(int p3)
    {
        this.c = p3;
        androidx.appcompat.widget.AppCompatTextView v0_1 = this.a.tvCoolingTimeValue;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvCoolingTimeValue");
        this.m(p3, v0_1, "秒");
        return;
    }

    public final void setWarmUpCoolingTimeValue(int p1)
    {
        this.c = p1;
        return;
    }
}
