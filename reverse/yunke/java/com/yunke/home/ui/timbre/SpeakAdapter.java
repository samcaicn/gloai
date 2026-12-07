package com.yunke.home.ui.timbre;
public final class SpeakAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final boolean b;
    public j4.l c;
    public j4.l d;

    public SpeakAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public SpeakAdapter(boolean p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic SpeakAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    private final String C(android.content.Context p1, String p2)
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

    private final int D(android.content.Context p1, String p2)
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

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.timbre.SpeakAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.SpeakAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.timbre.SpeakAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.timbre.SpeakAdapter.y(p0, p1, p2);
        return;
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.timbre.SpeakAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Object v0_2 = p0.getBindingAdapterPosition();
        if (v0_2 != -1) {
            j4.l v2_3 = p1.c;
            if (v2_3 != null) {
                Object v0_1 = p1.getItem(v0_2);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_3.invoke(v0_1);
            }
        }
        return;
    }

    public static final void y(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.timbre.SpeakAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Object v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 != -1) && (p1.b)) {
            j4.l v2_1 = p1.d;
            if (v2_1 != null) {
                Object v0_1 = p1.getItem(v0_2);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                v2_1.invoke(v0_1);
            }
        }
        return;
    }

    public final void A(j4.l p1)
    {
        this.c = p1;
        return;
    }

    public final void B(j4.l p1)
    {
        this.d = p1;
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.api.home.model.SpeakInfo) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.api.home.model.SpeakInfo p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.timbre.a0 v0_5 = ((com.yunke.home.databinding.ItemTimbreBinding) p6.a());
        v0_5.tvName.setText(p7.getName());
        com.yunke.home.ui.timbre.z v1_0 = v0_5.tvContent;
        int v2_1 = v0_5.getRoot().getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getContext(...)");
        v1_0.setText(this.C(v2_1, p7.getState()));
        com.yunke.home.ui.timbre.z v1_1 = v0_5.tvContent;
        int v2_4 = v0_5.getRoot().getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "getContext(...)");
        v1_1.setTextColor(this.D(v2_4, p7.getState()));
        v0_5.ivCheck.setVisibility(8);
        if (!this.b) {
            v0_5.ivHead.setImageResource(com.yunke.home.R$drawable.ic_default_voice_head);
            android.widget.ImageView v7_6 = v0_5.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "ivMore");
            x.c.e(v7_6);
        } else {
            v0_5.ivHead.setImageResource(com.yunke.home.R$drawable.ic_default_voice_head);
            android.widget.ImageView v7_8 = v0_5.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "ivMore");
            x.c.r(v7_8);
        }
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.timbre.z(p6, this));
        v0_5.ivMore.setOnClickListener(new com.yunke.home.ui.timbre.a0(p6, this));
        return;
    }

    public com.yunke.home.databinding.ItemTimbreBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemTimbreBinding v0_1 = com.yunke.home.databinding.ItemTimbreBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
