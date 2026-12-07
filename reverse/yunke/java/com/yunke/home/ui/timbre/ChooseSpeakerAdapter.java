package com.yunke.home.ui.timbre;
public final class ChooseSpeakerAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public com.yunke.api.home.model.SpeakInfo b;
    public j4.l c;

    public ChooseSpeakerAdapter()
    {
        super(0, 1, 0);
        return;
    }

    private final String B(android.content.Context p1, String p2)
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

    private final int C(android.content.Context p1, String p2)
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

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.timbre.ChooseSpeakerAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.timbre.ChooseSpeakerAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.api.home.model.SpeakInfo v0_4 = p0.getBindingAdapterPosition();
        if (v0_4 != -1) {
            j4.l v2_3 = p1.c;
            if (v2_3 != null) {
                com.yunke.api.home.model.SpeakInfo v0_1 = p1.getItem(v0_4);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_3.invoke(((com.yunke.home.ui.timbre.l) v0_1).b());
            }
        }
        return;
    }

    public final void A(com.yunke.api.home.model.SpeakInfo p1)
    {
        this.b = p1;
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.ui.timbre.l) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.y(p1, p2);
    }

    public final void v(com.yunke.home.databinding.ItemTimbreBinding p1, String p2, int p3)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt__StringsKt.W(p2))) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(p1.ivHead).load(p2).placeholder(p3)).error(p3)).into(p1.ivHead);
            return;
        } else {
            p1.ivHead.setImageResource(p3);
            return;
        }
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.ui.timbre.l p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.timbre.a v0_2 = p7.b();
        com.yunke.home.databinding.ItemTimbreBinding v1_1 = ((com.yunke.home.databinding.ItemTimbreBinding) p6.a());
        v1_1.tvName.setText(v0_2.getName());
        int v2_0 = v1_1.ivMore;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "ivMore");
        x.c.e(v2_0);
        int v2_1 = v1_1.tvDownload;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvDownload");
        x.c.e(v2_1);
        int v2_2 = v1_1.recordLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "recordLayout");
        x.c.e(v2_2);
        if (p7.a() != com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE) {
            v1_1.tvContent.setMaxLines(1);
            v1_1.tvContent.setTextColor(androidx.core.content.ContextCompat.getColor(v1_1.getRoot().getContext(), com.yunke.home.R$color.color_99));
            com.yunke.home.ui.timbre.b0.a.b(v1_1, v0_2);
            this.v(v1_1, v0_2.getHeadUrl(), com.yunke.home.R$drawable.ic_default_voice_head);
        } else {
            com.yunke.home.ui.timbre.b0.a.f(v1_1);
            v1_1.tvContent.setMaxLines(1);
            androidx.constraintlayout.widget.ConstraintLayout v7_8 = v1_1.tvContent;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "tvContent");
            x.c.r(v7_8);
            androidx.constraintlayout.widget.ConstraintLayout v7_9 = v1_1.tvContent;
            int v2_10 = v1_1.getRoot().getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_10, "getContext(...)");
            v7_9.setText(this.B(v2_10, v0_2.getState()));
            androidx.constraintlayout.widget.ConstraintLayout v7_10 = v1_1.tvContent;
            int v2_13 = v1_1.getRoot().getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_13, "getContext(...)");
            v7_10.setTextColor(this.C(v2_13, v0_2.getState()));
            this.v(v1_1, v0_2.getHeadUrl(), com.yunke.home.R$drawable.ic_default_voice_head);
        }
        androidx.constraintlayout.widget.ConstraintLayout v7_13;
        androidx.constraintlayout.widget.ConstraintLayout v7_12 = this.b;
        if (v7_12 == null) {
            v7_13 = 0;
        } else {
            v7_13 = v7_12.getSpeakId();
        }
        androidx.constraintlayout.widget.ConstraintLayout v7_15;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v7_13, v0_2.getSpeakId())) {
            v7_15 = 8;
        } else {
            v7_15 = 0;
        }
        v1_1.ivCheck.setVisibility(v7_15);
        v1_1.getRoot().setOnClickListener(new com.yunke.home.ui.timbre.a(p6, this));
        return;
    }

    public com.yunke.home.databinding.ItemTimbreBinding y(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemTimbreBinding v0_1 = com.yunke.home.databinding.ItemTimbreBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void z(j4.l p1)
    {
        this.c = p1;
        return;
    }
}
