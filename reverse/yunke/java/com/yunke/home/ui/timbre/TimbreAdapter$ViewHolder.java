package com.yunke.home.ui.timbre;
public final class TimbreAdapter$ViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemTimbreBinding a;
    public final synthetic com.yunke.home.ui.timbre.TimbreAdapter b;

    public TimbreAdapter$ViewHolder(com.yunke.home.ui.timbre.TimbreAdapter p3, com.yunke.home.databinding.ItemTimbreBinding p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "binding");
        this.b = p3;
        super(p4.getRoot());
        super.a = p4;
        p4.getRoot().setOnClickListener(new com.yunke.home.ui.timbre.c0(super, p3));
        p4.ibPlay.setOnClickListener(new com.yunke.home.ui.timbre.d0(super, p3));
        p4.ivMore.setOnClickListener(new com.yunke.home.ui.timbre.e0(super, p3));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.TimbreAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder.e(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.TimbreAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder.f(p0, p1, p2);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.TimbreAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder.d(p0, p1, p2);
        return;
    }

    public static final void d(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p1, com.yunke.home.ui.timbre.TimbreAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$1");
        Integer v1_2 = p1.getBindingAdapterPosition();
        if (v1_2 != -1) {
            j4.p v3_3 = p2.j();
            if (v3_3 != null) {
                com.yunke.api.home.model.SpeakInfo v2_1 = com.yunke.home.ui.timbre.TimbreAdapter.e(p2, v1_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "access$getItem(...)");
                v3_3.invoke(v2_1, Integer.valueOf(v1_2));
            }
        }
        return;
    }

    public static final void e(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p1, com.yunke.home.ui.timbre.TimbreAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$1");
        Integer v1_2 = p1.getBindingAdapterPosition();
        if (v1_2 != -1) {
            j4.p v3_3 = p2.l();
            if (v3_3 != null) {
                com.yunke.api.home.model.SpeakInfo v2_1 = com.yunke.home.ui.timbre.TimbreAdapter.e(p2, v1_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "access$getItem(...)");
                v3_3.invoke(v2_1, Integer.valueOf(v1_2));
            }
        }
        return;
    }

    public static final void f(com.yunke.home.ui.timbre.TimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.TimbreAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$1");
        com.yunke.api.home.model.SpeakInfo v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 != -1) && (com.yunke.home.ui.timbre.TimbreAdapter.f(p1))) {
            j4.l v2_1 = p1.k();
            if (v2_1 != null) {
                com.yunke.api.home.model.SpeakInfo v0_1 = com.yunke.home.ui.timbre.TimbreAdapter.e(p1, v0_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "access$getItem(...)");
                v2_1.invoke(v0_1);
            }
        }
        return;
    }

    private final void h(String p2, int p3)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt__StringsKt.W(p2))) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.a.ivHead).load(p2).placeholder(p3)).error(p3)).into(this.a.ivHead);
            return;
        } else {
            this.a.ivHead.setImageResource(p3);
            return;
        }
    }

    private final void i(com.yunke.api.home.model.SpeakInfo p5)
    {
        android.widget.SeekBar v2_5;
        this.a.tvContent.setMaxLines(1);
        com.yunke.home.ui.timbre.b0.a.b(this.a, p5);
        this.h(p5.getHeadUrl(), com.yunke.home.R$drawable.ic_default_voice_head);
        String v0_3 = this.a.ivMore;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "ivMore");
        x.c.e(v0_3);
        String v0_5 = kotlin.jvm.internal.Intrinsics.areEqual(p5.getSpeakId(), this.b.p());
        android.widget.SeekBar v2_3 = p5.getDemoUrl();
        int v3 = 0;
        if ((v2_3 != null) && (!kotlin.text.StringsKt__StringsKt.W(v2_3))) {
            v2_5 = 0;
        } else {
            v2_5 = 1;
        }
        if ((v0_5 != null) && (v2_5 == null)) {
            String v5_3;
            String v0_7 = this.a.recordLayout;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "recordLayout");
            x.c.r(v0_7);
            if ((!this.b.q()) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.o(), p5.getSpeakId()))) {
                v5_3 = 0;
            } else {
                v5_3 = 1;
            }
            String v5_4;
            if (v5_3 == null) {
                v5_4 = com.yunke.home.R$drawable.ic_item_record_start;
            } else {
                v5_4 = com.yunke.home.R$drawable.ic_item_record_stop;
            }
            String v0_17;
            this.a.ibPlay.setImageResource(v5_4);
            String v5_7 = kotlin.ranges.a.d(this.b.m(), 0);
            if (v5_7 <= null) {
                v0_17 = kotlin.ranges.a.d(this.b.n(), 0);
            } else {
                v0_17 = kotlin.ranges.a.l(this.b.n(), 0, v5_7);
            }
            this.a.progressBarCustom.setEnabled(0);
            this.a.progressBarCustom.setMax(kotlin.ranges.a.d(v5_7, 1));
            if (v5_7 > null) {
                v3 = v0_17;
            }
            this.a.progressBarCustom.setProgress(v3);
            this.a.tvStartTime.setText(com.yunke.home.ui.timbre.l0.a(v0_17));
            this.a.tvEndTime.setText(com.yunke.home.ui.timbre.l0.a(v5_7));
        }
        return;
    }

    public final void g(com.yunke.api.home.model.SpeakInfo p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        this.a.tvName.setText(p5.getName());
        int v6_24 = this.a.ivCheck;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_24, "ivCheck");
        x.c.e(v6_24);
        int v6_2 = this.a.tvDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "tvDownload");
        x.c.e(v6_2);
        int v6_4 = this.a.recordLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "recordLayout");
        x.c.e(v6_4);
        if (!com.yunke.home.ui.timbre.TimbreAdapter.f(this.b)) {
            this.i(p5);
            return;
        } else {
            com.yunke.home.ui.timbre.b0.a.f(this.a);
            this.a.tvContent.setMaxLines(1);
            int v6_13 = this.a.tvContent;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_13, "tvContent");
            x.c.r(v6_13);
            int v6_14 = this.a;
            android.widget.TextView v0_5 = v6_14.tvContent;
            com.yunke.home.ui.timbre.TimbreAdapter v1_0 = this.b;
            int v6_16 = v6_14.getRoot().getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_16, "getContext(...)");
            v0_5.setText(com.yunke.home.ui.timbre.TimbreAdapter.g(v1_0, v6_16, p5.getState()));
            int v6_18 = this.a;
            android.widget.TextView v0_7 = v6_18.tvContent;
            com.yunke.home.ui.timbre.TimbreAdapter v1_1 = this.b;
            int v6_20 = v6_18.getRoot().getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_20, "getContext(...)");
            v0_7.setTextColor(com.yunke.home.ui.timbre.TimbreAdapter.h(v1_1, v6_20, p5.getState()));
            this.h(p5.getHeadUrl(), com.yunke.home.R$drawable.ic_default_voice_head);
            android.widget.ImageView v4_2 = this.a.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "ivMore");
            x.c.r(v4_2);
            return;
        }
    }
}
