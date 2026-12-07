package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseReplyRemoteAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ChooseReplyRemoteAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ChooseReplyRemoteAdapter(j4.l p3, j4.l p4)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public synthetic ChooseReplyRemoteAdapter(j4.l p2, j4.l p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static final void A(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        boolean v4_1 = p0.getInteractionAction().getTextDetails();
        if ((!v4_1) || (v4_1.isEmpty())) {
            com.android.lib.base.utils.l v0_2 = p0.getInteractionAction().getVoiceDetails();
            if ((v0_2 == null) || (v0_2.isEmpty())) {
                Integer v1_4 = p1.ivChoose.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v1_4, "该素材没有回复内容，请先去添加");
                return;
            }
        }
        com.android.lib.base.utils.l v0_4 = p2.b;
        if (v0_4 != null) {
            v0_4.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$this_with");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        boolean v4_1 = p0.getInteractionAction().getTextDetails();
        if ((!v4_1) || (v4_1.isEmpty())) {
            boolean v4_4 = p0.getInteractionAction().getVoiceDetails();
            if ((!v4_4) || (v4_4.isEmpty())) {
                Integer v1_6 = p1.getRoot().getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v1_6, "该素材没有回复内容，请先去添加");
                return;
            }
        }
        p0.setChoose((p0.isChoose() ^ 1));
        p2.notifyItemChanged(p3.getBindingAdapterPosition());
        com.android.lib.base.utils.l v0_2 = p2.b;
        if (v0_2 != null) {
            v0_2.invoke(Integer.valueOf(p3.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void C(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        boolean v3_5 = p0.getInteractionAction().getTextDetails();
        if ((v3_5) && (!v3_5.isEmpty())) {
            boolean v0_4 = p1.c;
            if (v0_4) {
                v0_4.invoke(Integer.valueOf(p2.getBindingAdapterPosition()));
            }
        } else {
            boolean v0_2 = p0.getInteractionAction().getVoiceDetails();
            if ((v0_2) && (!v0_2.isEmpty())) {
            }
        }
        return;
    }

    public static synthetic void u(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter.A(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void v(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter.B(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void w(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter.C(p0, p1, p2, p3);
        return;
    }

    private final int x(String p2)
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

    private final String y(String p1)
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

    public com.yunke.home.databinding.ItemChooseReplyBinding D(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChooseReplyBinding v0_1 = com.yunke.home.databinding.ItemChooseReplyBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.z(p1, ((com.yunke.home.model.vo.ChooseInteractionVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.D(p1, p2);
    }

    public void z(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.vo.ChooseInteractionVO p9)
    {
        int v3_13;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        android.widget.FrameLayout v0_4 = ((com.yunke.home.databinding.ItemChooseReplyBinding) p8.a());
        v0_4.tvName.setText(p9.getName());
        v0_4.ivChoose.setSelected(p9.isChoose());
        v0_4.ivChoose.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.remote.d(p9, v0_4, this, p8));
        com.yunke.home.ui.liveStream.interaction.remote.f v1_7 = ((com.yunke.home.databinding.ItemChooseReplyBinding) p8.a()).tvLabel;
        com.yunke.home.ui.liveStream.interaction.remote.e v2_13 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(p9.getInteractionAction().getPlatform()));
        int v3_10 = this.y(p9.getInteractionAction().getAction());
        int v4_3 = new StringBuilder();
        v4_3.append(v2_13);
        v4_3.append(v3_10);
        v1_7.setText(v4_3.toString());
        ((com.yunke.home.databinding.ItemChooseReplyBinding) p8.a()).tvLabel.setBackgroundTintList(android.content.res.ColorStateList.valueOf(this.x(p9.getInteractionAction().getAction())));
        com.yunke.home.ui.liveStream.interaction.remote.f v1_11 = v0_4.tvDuration;
        com.yunke.home.ui.liveStream.interaction.remote.e v2_20 = new com.android.lib.base.utils.SpanUtils();
        int v3_12 = p9.getInteractionAction().getVoiceDetails();
        int v4_4 = 0;
        if (v3_12 == 0) {
            v3_13 = 0;
        } else {
            v3_13 = v3_12.size();
        }
        com.yunke.home.ui.liveStream.interaction.remote.e v2_25 = v2_20.a(String.valueOf(v3_13)).h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条语音，").h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.base.R$color.text_black9, 0));
        int v3_23 = p9.getInteractionAction().getTextDetails();
        if (v3_23 != 0) {
            v4_4 = v3_23.size();
        }
        v1_11.setText(v2_25.a(String.valueOf(v4_4)).h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条文字回复").h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.base.R$color.text_black9, 0)).d());
        v0_4.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.interaction.remote.e(p9, v0_4, this, p8));
        v0_4.flDetail.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.remote.f(p9, this, p8));
        return;
    }
}
