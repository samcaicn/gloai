package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionDetailAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public RemoteInteractionDetailAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public RemoteInteractionDetailAdapter(j4.l p3, j4.l p4)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public synthetic RemoteInteractionDetailAdapter(j4.l p2, j4.l p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static final void A(com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.api.live.model.InteractionAction p0, com.yunke.home.databinding.ItemRemoteInteractionBinding p1, com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter.z(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter.A(p0, p1, p2);
        return;
    }

    public static final void z(com.yunke.api.live.model.InteractionAction p0, com.yunke.home.databinding.ItemRemoteInteractionBinding p1, com.yunke.home.ui.interactionbank.remote.RemoteInteractionDetailAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        boolean v4_7 = p0.getTextDetails();
        if ((!v4_7) || (v4_7.isEmpty())) {
            boolean v4_2 = p0.getVoiceDetails();
            if ((!v4_2) || (v4_2.isEmpty())) {
                Integer v1_6 = p1.getRoot().getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v1_6, "该素材没有回复内容");
                return;
            }
        }
        Integer v1_1 = p0.getTextDetails();
        if ((v1_1 != null) && (!v1_1.isEmpty())) {
            boolean v0_3 = p2.b;
            if (v0_3) {
                v0_3.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
            }
        } else {
            boolean v0_1 = p0.getVoiceDetails();
            if ((v0_1) && (!v0_1.isEmpty())) {
            }
        }
        return;
    }

    public com.yunke.home.databinding.ItemRemoteInteractionBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemRemoteInteractionBinding v0_1 = com.yunke.home.databinding.ItemRemoteInteractionBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.y(p1, ((com.yunke.api.live.model.InteractionAction) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public final int w(String p2)
    {
        switch (p2.hashCode()) {
            case -224019169:
                if (p2.equals("incre_follow")) {
                    return android.graphics.Color.parseColor("#FEA65D");
                } else {
                }
            case 95351033:
                if (p2.equals("danmu")) {
                    return android.graphics.Color.parseColor("#11ACFF");
                } else {
                }
            case 1058659366:
                if (p2.equals("incre_before_close")) {
                    return android.graphics.Color.parseColor("#15DCA2");
                } else {
                }
            case 1407610398:
                if (p2.equals("incre_gift")) {
                    return android.graphics.Color.parseColor("#15DCA2");
                } else {
                }
            case 1407759493:
                if (p2.equals("incre_like")) {
                    return android.graphics.Color.parseColor("#FB725E");
                } else {
                }
            case 1408037049:
                if (p2.equals("incre_user")) {
                    return android.graphics.Color.parseColor("#15DCA2");
                } else {
                }
            case 1467100034:
                if (p2.equals("incre_duration")) {
                    return android.graphics.Color.parseColor("#15DCA2");
                } else {
                }
            default:
        }
        return android.graphics.Color.parseColor("#15DCA2");
    }

    public final String x(String p1)
    {
        switch (p1.hashCode()) {
            case -224019169:
                if (p1.equals("incre_follow")) {
                    return "关注";
                } else {
                }
            case 95351033:
                if (p1.equals("danmu")) {
                    return "评论";
                } else {
                }
            case 1058659366:
                if (p1.equals("incre_before_close")) {
                    return "关播前互动";
                } else {
                }
            case 1407610398:
                if (p1.equals("incre_gift")) {
                    return "送礼";
                } else {
                }
            case 1407759493:
                if (p1.equals("incre_like")) {
                    return "点赞";
                } else {
                }
            case 1408037049:
                if (p1.equals("incre_user")) {
                    return "入场";
                } else {
                }
            case 1467100034:
                if (p1.equals("incre_duration")) {
                    return "定时互动";
                } else {
                }
            default:
        }
        return "未知";
    }

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.api.live.model.InteractionAction p9)
    {
        int v3_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.ui.interactionbank.remote.b v0_5 = ((com.yunke.home.databinding.ItemRemoteInteractionBinding) p8.a());
        v0_5.tvName.setText(p9.getName());
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = ((com.yunke.home.databinding.ItemRemoteInteractionBinding) p8.a()).tvLabel;
        com.yunke.home.ui.interactionbank.remote.a v2_6 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(p9.getPlatform()));
        int v3_2 = this.x(p9.getAction());
        int v4_2 = new StringBuilder();
        v4_2.append(v2_6);
        v4_2.append(v3_2);
        v1_3.setText(v4_2.toString());
        ((com.yunke.home.databinding.ItemRemoteInteractionBinding) p8.a()).tvLabel.setBackgroundTintList(android.content.res.ColorStateList.valueOf(this.w(p9.getAction())));
        androidx.constraintlayout.widget.ConstraintLayout v1_7 = v0_5.tvDuration;
        com.yunke.home.ui.interactionbank.remote.a v2_12 = new com.android.lib.base.utils.SpanUtils();
        int v3_3 = p9.getVoiceDetails();
        int v4_3 = 0;
        if (v3_3 == 0) {
            v3_4 = 0;
        } else {
            v3_4 = v3_3.size();
        }
        com.yunke.home.ui.interactionbank.remote.a v2_16 = v2_12.a(String.valueOf(v3_4)).h(androidx.core.content.res.ResourcesCompat.getColor(v0_5.tvDuration.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条语音，").h(androidx.core.content.res.ResourcesCompat.getColor(v0_5.tvDuration.getResources(), com.yunke.base.R$color.text_black9, 0));
        int v3_13 = p9.getTextDetails();
        if (v3_13 != 0) {
            v4_3 = v3_13.size();
        }
        v1_7.setText(v2_16.a(String.valueOf(v4_3)).h(androidx.core.content.res.ResourcesCompat.getColor(v0_5.tvDuration.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条文字回复").h(androidx.core.content.res.ResourcesCompat.getColor(v0_5.tvDuration.getResources(), com.yunke.base.R$color.text_black9, 0)).d());
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.interactionbank.remote.a(p9, v0_5, this, p8));
        v0_5.flDetail.setOnClickListener(new com.yunke.home.ui.interactionbank.remote.b(this, p8));
        return;
    }
}
