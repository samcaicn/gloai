package com.yunke.home.ui.timbre;
public final class CombinedTimbreAdapter$ViewHolder extends androidx.recyclerview.widget.RecyclerView$ViewHolder {
    public final com.yunke.home.databinding.ItemTimbreBinding a;
    public final synthetic com.yunke.home.ui.timbre.CombinedTimbreAdapter b;

    public CombinedTimbreAdapter$ViewHolder(com.yunke.home.ui.timbre.CombinedTimbreAdapter p3, com.yunke.home.databinding.ItemTimbreBinding p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "binding");
        this.b = p3;
        super(p4.getRoot());
        super.a = p4;
        p4.getRoot().setOnClickListener(new com.yunke.home.ui.timbre.m(super, p3));
        p4.ibPlay.setOnClickListener(new com.yunke.home.ui.timbre.n(super, p3));
        p4.ivMore.setOnClickListener(new com.yunke.home.ui.timbre.o(super, p3));
        return;
    }

    public static synthetic void a(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.CombinedTimbreAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder.f(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.CombinedTimbreAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder.d(p0, p1, p2);
        return;
    }

    public static synthetic void c(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.CombinedTimbreAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder.e(p0, p1, p2);
        return;
    }

    public static final void d(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p1, com.yunke.home.ui.timbre.CombinedTimbreAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$1");
        Integer v1_2 = p1.getBindingAdapterPosition();
        if (v1_2 != -1) {
            j4.p v3_3 = p2.g();
            if (v3_3 != null) {
                com.yunke.home.ui.timbre.l v2_1 = com.yunke.home.ui.timbre.CombinedTimbreAdapter.e(p2, v1_2);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "access$getItem(...)");
                v3_3.invoke(v2_1, Integer.valueOf(v1_2));
            }
        }
        return;
    }

    public static final void e(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p0, com.yunke.home.ui.timbre.CombinedTimbreAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$1");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if (v0_2 != -1) {
            j4.p v2_3 = p1.i();
            if (v2_3 != null) {
                v2_3.invoke(com.yunke.home.ui.timbre.CombinedTimbreAdapter.e(p1, v0_2).b(), Integer.valueOf(v0_2));
            }
        }
        return;
    }

    public static final void f(com.yunke.home.ui.timbre.CombinedTimbreAdapter$ViewHolder p1, com.yunke.home.ui.timbre.CombinedTimbreAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$1");
        com.yunke.api.home.model.SpeakInfo v1_2 = p1.getBindingAdapterPosition();
        if (v1_2 != -1) {
            com.yunke.api.home.model.SpeakInfo v1_3 = com.yunke.home.ui.timbre.CombinedTimbreAdapter.e(p2, v1_2);
            if (v1_3.a() == com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE) {
                j4.l v2_1 = p2.h();
                if (v2_1 != null) {
                    v2_1.invoke(v1_3.b());
                }
            }
        }
        return;
    }

    public final void g(com.yunke.home.ui.timbre.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        com.yunke.api.home.model.SpeakInfo v0_1 = p4.b();
        this.a.tvName.setText(v0_1.getName());
        com.yunke.home.ui.timbre.ChooseSpeakerSource v1_0 = this.a.ivCheck;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "ivCheck");
        x.c.e(v1_0);
        com.yunke.home.ui.timbre.ChooseSpeakerSource v1_2 = this.a.tvDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "tvDownload");
        x.c.e(v1_2);
        com.yunke.home.ui.timbre.ChooseSpeakerSource v1_4 = this.a.recordLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "recordLayout");
        x.c.e(v1_4);
        if (p4.a() != com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE) {
            this.j(v0_1);
            return;
        } else {
            this.i(v0_1);
            return;
        }
    }

    public final void h(String p2, int p3)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt__StringsKt.W(p2))) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.a.ivHead).load(p2).placeholder(p3)).error(p3)).into(this.a.ivHead);
            return;
        } else {
            this.a.ivHead.setImageResource(p3);
            return;
        }
    }

    public final void i(com.yunke.api.home.model.SpeakInfo p5)
    {
        com.yunke.home.ui.timbre.b0.a.f(this.a);
        this.a.tvContent.setMaxLines(1);
        int v0_13 = this.a.tvContent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "tvContent");
        x.c.r(v0_13);
        int v0_1 = this.a;
        android.widget.TextView v1_1 = v0_1.tvContent;
        int v0_3 = v0_1.getRoot().getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getContext(...)");
        v1_1.setText(this.k(v0_3, p5.getState()));
        int v0_5 = this.a;
        android.widget.TextView v1_2 = v0_5.tvContent;
        int v0_8 = v0_5.getRoot().getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "getContext(...)");
        v1_2.setTextColor(this.l(v0_8, p5.getState()));
        this.h(p5.getHeadUrl(), com.yunke.home.R$drawable.ic_default_voice_head);
        android.widget.ImageView v4_2 = this.a.ivMore;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "ivMore");
        x.c.r(v4_2);
        return;
    }

    public final void j(com.yunke.api.home.model.SpeakInfo p5)
    {
        android.widget.SeekBar v2_7;
        this.a.tvContent.setMaxLines(1);
        String v0_10 = this.a;
        v0_10.tvContent.setTextColor(androidx.core.content.ContextCompat.getColor(v0_10.getRoot().getContext(), com.yunke.home.R$color.color_99));
        com.yunke.home.ui.timbre.b0.a.b(this.a, p5);
        this.h(p5.getHeadUrl(), com.yunke.home.R$drawable.ic_default_voice_head);
        String v0_7 = this.a.ivMore;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "ivMore");
        x.c.e(v0_7);
        String v0_9 = kotlin.jvm.internal.Intrinsics.areEqual(p5.getSpeakId(), this.b.m());
        android.widget.SeekBar v2_5 = p5.getDemoUrl();
        int v3_1 = 0;
        if ((v2_5 != null) && (!kotlin.text.StringsKt__StringsKt.W(v2_5))) {
            v2_7 = 0;
        } else {
            v2_7 = 1;
        }
        if ((v0_9 != null) && (v2_7 == null)) {
            String v5_4;
            String v0_12 = this.a.recordLayout;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "recordLayout");
            x.c.r(v0_12);
            if ((!this.b.n()) || (!kotlin.jvm.internal.Intrinsics.areEqual(this.b.l(), p5.getSpeakId()))) {
                v5_4 = 0;
            } else {
                v5_4 = 1;
            }
            String v5_5;
            if (v5_4 == null) {
                v5_5 = com.yunke.home.R$drawable.ic_item_record_start;
            } else {
                v5_5 = com.yunke.home.R$drawable.ic_item_record_stop;
            }
            String v0_22;
            this.a.ibPlay.setImageResource(v5_5);
            String v5_8 = kotlin.ranges.a.d(this.b.j(), 0);
            if (v5_8 <= null) {
                v0_22 = kotlin.ranges.a.d(this.b.k(), 0);
            } else {
                v0_22 = kotlin.ranges.a.l(this.b.k(), 0, v5_8);
            }
            this.a.progressBarCustom.setEnabled(0);
            this.a.progressBarCustom.setMax(kotlin.ranges.a.d(v5_8, 1));
            if (v5_8 > null) {
                v3_1 = v0_22;
            }
            this.a.progressBarCustom.setProgress(v3_1);
            this.a.tvStartTime.setText(com.yunke.home.ui.timbre.l0.a(v0_22));
            this.a.tvEndTime.setText(com.yunke.home.ui.timbre.l0.a(v5_8));
        }
        return;
    }

    public final String k(android.content.Context p1, String p2)
    {
        String v0_2;
        switch (p2.hashCode()) {
            case -1867169789:
                if (p2.equals("success")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_success;
                } else {
                    v0_2 = com.yunke.home.R$string.timbre_state_unknown;
                }
                break;
            case -1422950650:
                if (p2.equals("active")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_active;
                } else {
                }
                break;
            case -1309235419:
                if (p2.equals("expired")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_expired;
                } else {
                }
                break;
            case -284840886:
                if (!p2.equals("unknown")) {
                } else {
                    v0_2 = com.yunke.home.R$string.timbre_state_unknown;
                }
                break;
            case 892123208:
                if (p2.equals("reclaimed")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_reclaimed;
                } else {
                }
                break;
            case 1276119258:
                if (p2.equals("training")) {
                    v0_2 = com.yunke.home.R$string.timbre_state_training;
                } else {
                }
                break;
            default:
        }
        String v0_12 = p1.getString(v0_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "getString(...)");
        return v0_12;
    }

    public final int l(android.content.Context p1, String p2)
    {
        int v0_4;
        switch (p2.hashCode()) {
            case -1867169789:
                if (p2.equals("success")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_success;
                } else {
                    v0_4 = com.yunke.home.R$color.timbre_state_unknown;
                }
                break;
            case -1422950650:
                if (p2.equals("active")) {
                } else {
                }
                break;
            case -1309235419:
                if (p2.equals("expired")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_warning;
                } else {
                }
                break;
            case -284840886:
                if (p2.equals("unknown")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_unknown;
                } else {
                }
                break;
            case 892123208:
                if (p2.equals("reclaimed")) {
                } else {
                }
                break;
            case 1276119258:
                if (p2.equals("training")) {
                    v0_4 = com.yunke.home.R$color.timbre_state_training;
                } else {
                }
                break;
            default:
        }
        return androidx.core.content.ContextCompat.getColor(p1, v0_4);
    }
}
