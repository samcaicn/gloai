package com.yunke.home.ui.liveStream.interactivestrategy;
public final class InteractionReplyRatioFragment$a {
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding a;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding b;
    public final com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding c;
    public final com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode i;
    public int j;

    public InteractionReplyRatioFragment$a(com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p2, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p3, com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p4, com.yunke.home.databinding.ItemInteractionReplyModeRatioBinding p5, int p6, int p7, int p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "optionScreenOnly");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "optionVoiceOnly");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "optionBoth");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "optionRatio");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = p6;
        this.f = p7;
        this.g = p8;
        this.h = p9;
        this.i = com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO;
        this.j = 50;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.p(p0, p1);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.o(p0, p1);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.r(p0, p1);
        return;
    }

    public static synthetic void d(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.q(p0, p1);
        return;
    }

    public static final synthetic void e(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, int p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void f(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, int p1, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p2)
    {
        p0.t(p1, p2);
        return;
    }

    public static final void o(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.l(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.SCREEN_ONLY);
        return;
    }

    public static final void p(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.l(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.VOICE_ONLY);
        return;
    }

    public static final void q(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.l(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BOTH);
        return;
    }

    public static final void r(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.l(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a p0, int p1, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.t(p1, p2);
        return;
    }

    public final void g()
    {
        int v4_0;
        int v0_1 = this.a.clOption;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "clOption");
        int v2_7 = this.a.ivCheck;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "ivCheck");
        int v6 = 1;
        int v7 = 0;
        if (this.i != com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.SCREEN_ONLY) {
            v4_0 = 0;
        } else {
            v4_0 = 1;
        }
        int v4_2;
        this.m(v0_1, v2_7, v4_0);
        int v0_3 = this.b.clOption;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "clOption");
        int v2_1 = this.b.ivCheck;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ivCheck");
        if (this.i != com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.VOICE_ONLY) {
            v4_2 = 0;
        } else {
            v4_2 = 1;
        }
        int v4_4;
        this.m(v0_3, v2_1, v4_2);
        int v0_5 = this.c.clOption;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "clOption");
        int v2_3 = this.c.ivCheck;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "ivCheck");
        if (this.i != com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BOTH) {
            v4_4 = 0;
        } else {
            v4_4 = 1;
        }
        int v2_6;
        this.m(v0_5, v2_3, v4_4);
        int v0_7 = this.d.clOption;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "clOption");
        int v1_2 = this.d.ivCheck;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "ivCheck");
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode v3_0 = com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode.BY_RATIO;
        if (this.i != v3_0) {
            v2_6 = 0;
        } else {
            v2_6 = 1;
        }
        this.m(v0_7, v1_2, v2_6);
        if (this.i != v3_0) {
            v6 = 0;
        }
        int v0_10 = this.d.layoutRatioSlider;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "layoutRatioSlider");
        if (v6 == 0) {
            v7 = 8;
        }
        v0_10.setVisibility(v7);
        if (v6 != 0) {
            this.d.seekBarRatio.setProgress(this.j);
            com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a.u(this, this.j, 0, 2, 0);
        }
        return;
    }

    public final void h(com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding p1, int p2, int p3, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p4)
    {
        p1.tvTitle.setText(p2);
        p1.tvDesc.setText(p3);
        return;
    }

    public final void i(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p3, int p4, int p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "fragment");
        this.h(this.a, p4, this.e, p3);
        this.h(this.b, p5, this.f, p3);
        this.h(this.c, p6, this.g, p3);
        this.d.tvTitle.setText(com.yunke.home.R$string.interaction_reply_mode_by_ratio);
        this.d.tvDesc.setText(this.h);
        this.n();
        this.s(p3);
        return;
    }

    public final int j()
    {
        return com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper.a.a(this.i, this.j);
    }

    public final void k(int p3)
    {
        int v3_1;
        int v0_2 = com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper.a.b(p3);
        this.i = v0_2;
        if (com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a$a.a[v0_2.ordinal()] != 1) {
            v3_1 = 50;
        } else {
            v3_1 = kotlin.ranges.a.l(p3, 1, 99);
        }
        this.j = v3_1;
        this.g();
        return;
    }

    public final void l(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyModeHelper$ReplyMode p2)
    {
        if (this.i != p2) {
            this.i = p2;
            this.g();
            return;
        } else {
            return;
        }
    }

    public final void m(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, boolean p3)
    {
        p1.setSelected(p3);
        p2.setSelected(p3);
        return;
    }

    public final void n()
    {
        this.a.clOption.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.d(this));
        this.b.clOption.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.e(this));
        this.c.clOption.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.f(this));
        this.d.clOption.setOnClickListener(new com.yunke.home.ui.liveStream.interactivestrategy.g(this));
        return;
    }

    public final void s(com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p3)
    {
        this.d.seekBarRatio.setOnSeekBarChangeListener(new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment$a$b(this, p3));
        return;
    }

    public final void t(int p5, com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment p6)
    {
        Object[] v2_0;
        androidx.appcompat.widget.AppCompatTextView v0_0 = (100 - p5);
        int v1_1 = this.d.tvScreenPercent;
        if (p6 == null) {
            v2_0 = this.d.tvScreenPercent.getContext().getString(com.yunke.home.R$string.interaction_reply_screen_percent, new Object[] {Integer.valueOf(v0_0)}));
        } else {
            v2_0 = p6.getString(com.yunke.home.R$string.interaction_reply_screen_percent, new Object[] {Integer.valueOf(v0_0)}));
            if (v2_0 == null) {
            }
        }
        String v6_1;
        v1_1.setText(v2_0);
        androidx.appcompat.widget.AppCompatTextView v0_4 = this.d.tvVoicePercent;
        if (p6 == null) {
            v6_1 = this.d.tvVoicePercent.getContext().getString(com.yunke.home.R$string.interaction_reply_voice_percent, new Object[] {Integer.valueOf(p5)}));
        } else {
            v6_1 = p6.getString(com.yunke.home.R$string.interaction_reply_voice_percent, new Object[] {Integer.valueOf(p5)}));
            if (v6_1 == null) {
            }
        }
        v0_4.setText(v6_1);
        return;
    }
}
