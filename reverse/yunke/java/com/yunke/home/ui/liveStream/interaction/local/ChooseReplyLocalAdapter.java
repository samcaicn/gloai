package com.yunke.home.ui.liveStream.interaction.local;
public final class ChooseReplyLocalAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final java.util.List d;

    public ChooseReplyLocalAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ChooseReplyLocalAdapter(j4.l p4, j4.l p5)
    {
        super(0, 1, 0);
        super.b = p4;
        super.c = p5;
        super.d = kotlin.collections.o.m(new Integer[] {Integer.valueOf(android.graphics.Color.parseColor("#15DCA2")), Integer.valueOf(android.graphics.Color.parseColor("#FB725E")), Integer.valueOf(android.graphics.Color.parseColor("#FEA65D")), Integer.valueOf(android.graphics.Color.parseColor("#11ACFF")), Integer.valueOf(android.graphics.Color.parseColor("#15DCA2"))}));
        return;
    }

    public synthetic ChooseReplyLocalAdapter(j4.l p2, j4.l p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static final void A(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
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

    private final int B(int p2)
    {
        int v1_1 = this.d;
        return ((Number) v1_1.get((p2 % v1_1.size()))).intValue();
    }

    public static synthetic void u(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter.z(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void v(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter.y(p0, p1, p2, p3, p4);
        return;
    }

    public static synthetic void w(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter.A(p0, p1, p2, p3);
        return;
    }

    public static final void y(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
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

    public static final void z(com.yunke.home.model.vo.ChooseInteractionVO p0, com.yunke.home.databinding.ItemChooseReplyBinding p1, com.yunke.home.ui.liveStream.interaction.local.ChooseReplyLocalAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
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

    public com.yunke.home.databinding.ItemChooseReplyBinding C(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChooseReplyBinding v0_1 = com.yunke.home.databinding.ItemChooseReplyBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.home.model.vo.ChooseInteractionVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.C(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.vo.ChooseInteractionVO p9)
    {
        int v3_11;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        android.widget.FrameLayout v0_4 = ((com.yunke.home.databinding.ItemChooseReplyBinding) p8.a());
        v0_4.tvName.setText(p9.getName());
        v0_4.ivChoose.setSelected(p9.isChoose());
        v0_4.ivChoose.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.local.e(p9, v0_4, this, p8));
        com.yunke.home.ui.liveStream.interaction.local.g v1_7 = ((com.yunke.home.databinding.ItemChooseReplyBinding) p8.a()).tvLabel;
        com.yunke.home.ui.liveStream.interaction.local.f v2_13 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(p9.getInteractionAction().getPlatform()));
        int v3_8 = com.yunke.home.model.db.table.InteractionMaterialEntity.Companion.typeToString(p9.getType());
        int v4_4 = new StringBuilder();
        v4_4.append(v2_13);
        v4_4.append(v3_8);
        v1_7.setText(v4_4.toString());
        ((com.yunke.home.databinding.ItemChooseReplyBinding) p8.a()).tvLabel.setBackgroundTintList(android.content.res.ColorStateList.valueOf(this.B(p9.getType())));
        com.yunke.home.ui.liveStream.interaction.local.g v1_11 = v0_4.tvDuration;
        com.yunke.home.ui.liveStream.interaction.local.f v2_19 = new com.android.lib.base.utils.SpanUtils();
        int v3_10 = p9.getInteractionAction().getVoiceDetails();
        int v4_5 = 0;
        if (v3_10 == 0) {
            v3_11 = 0;
        } else {
            v3_11 = v3_10.size();
        }
        com.yunke.home.ui.liveStream.interaction.local.f v2_23 = v2_19.a(String.valueOf(v3_11)).h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条语音，").h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.base.R$color.text_black9, 0));
        int v3_21 = p9.getInteractionAction().getTextDetails();
        if (v3_21 != 0) {
            v4_5 = v3_21.size();
        }
        v1_11.setText(v2_23.a(String.valueOf(v4_5)).h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条文字回复").h(androidx.core.content.res.ResourcesCompat.getColor(v0_4.tvDuration.getResources(), com.yunke.base.R$color.text_black9, 0)).d());
        v0_4.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.interaction.local.f(p9, v0_4, this, p8));
        v0_4.flDetail.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.local.g(p9, this, p8));
        return;
    }
}
