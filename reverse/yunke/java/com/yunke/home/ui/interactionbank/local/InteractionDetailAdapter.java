package com.yunke.home.ui.interactionbank.local;
public final class InteractionDetailAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.l e;
    public final j4.p f;
    public final java.util.List g;

    public InteractionDetailAdapter()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public InteractionDetailAdapter(j4.l p3, j4.l p4, j4.l p5, j4.l p6, j4.p p7)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        super.f = p7;
        super.g = kotlin.collections.o.m(new Integer[] {Integer.valueOf(android.graphics.Color.parseColor("#15DCA2")), Integer.valueOf(android.graphics.Color.parseColor("#FB725E")), Integer.valueOf(android.graphics.Color.parseColor("#FEA65D")), Integer.valueOf(android.graphics.Color.parseColor("#11ACFF")), Integer.valueOf(android.graphics.Color.parseColor("#15DCA2"))}));
        return;
    }

    public synthetic InteractionDetailAdapter(j4.l p2, j4.l p3, j4.l p4, j4.l p5, j4.p p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = 0;
        }
        if ((p7 & 2) != 0) {
            p3 = 0;
        }
        if ((p7 & 4) != 0) {
            p4 = 0;
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = 0;
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static final void A(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p0, com.yunke.home.model.vo.InteractionDetailVO p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(p1);
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p0, com.yunke.home.model.vo.InteractionDetailVO p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter.y(p0, p1, p2);
        return;
    }

    public static final void y(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d.invoke(Integer.valueOf(p1));
        return;
    }

    public static final void z(com.yunke.home.ui.interactionbank.local.InteractionDetailAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public final int B(int p2)
    {
        int v1_1 = this.g;
        return ((Number) v1_1.get((p2 % v1_1.size()))).intValue();
    }

    public com.yunke.home.databinding.ItemInteractionBinding C(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemInteractionBinding v0_1 = com.yunke.home.databinding.ItemInteractionBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final String D(int p1)
    {
        switch (p1) {
            case 0:
                return "入场";
            case 1:
                return "点赞";
            case 2:
                return "关注";
            case 3:
                return "评论";
            case 4:
                return "定时互动";
            case 5:
                return "关播前互动";
            case 6:
                return "送礼";
            default:
                return "未知";
        }
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.home.model.vo.InteractionDetailVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.C(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p9, com.yunke.home.model.vo.InteractionDetailVO p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        com.yunke.home.ui.interactionbank.local.c v0_29 = p9.getAbsoluteAdapterPosition();
        ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvName.setText(p10.getInteractionMaterialEntity().getName());
        com.yunke.home.ui.interactionbank.local.b v1_5 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvLabel;
        androidx.appcompat.widget.AppCompatTextView v2_5 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(com.yunke.api.live.model.LivePlatformKt.intToLivePlatform(p10.getInteractionMaterialEntity().getLivePlatform()));
        android.content.res.Resources v3_16 = this.D(p10.getInteractionMaterialEntity().getType());
        int v4_17 = new StringBuilder();
        v4_17.append(v2_5);
        v4_17.append(v3_16);
        v1_5.setText(v4_17.toString());
        ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvLabel.setBackgroundTintList(android.content.res.ColorStateList.valueOf(this.B(p10.getInteractionMaterialEntity().getType())));
        if (this.d != null) {
            com.yunke.home.ui.interactionbank.local.b v1_17 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).ivRename;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "ivRename");
            x.c.r(v1_17);
            ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).ivRename.setOnClickListener(new com.yunke.home.ui.interactionbank.local.a(this, v0_29));
        }
        com.yunke.home.ui.interactionbank.local.c v0_35;
        com.yunke.home.ui.interactionbank.local.c v0_31 = p10.getInteractionMaterialEntity().getReply();
        if ((v0_31 != null) && (v0_31.length() != 0)) {
            androidx.appcompat.widget.AppCompatTextView v2_14 = p10.getInteractionMaterialEntity().getReply();
            if (v2_14 == null) {
                v0_35 = 0;
            } else {
                v0_35 = kotlin.text.StringsKt__StringsKt.z0(v2_14, new String[] {"###"}), 0, 0, 6, 0);
            }
        }
        com.yunke.home.ui.interactionbank.local.c v0_1;
        androidx.appcompat.widget.AppCompatTextView v2_17 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvDetail;
        android.content.res.Resources v3_3 = new com.android.lib.base.utils.SpanUtils().a(String.valueOf(p10.getVoiceEntities().size())).h(androidx.core.content.res.ResourcesCompat.getColor(((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvDetail.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条语音，").h(androidx.core.content.res.ResourcesCompat.getColor(((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvDetail.getResources(), com.yunke.base.R$color.text_black9, 0));
        if (v0_35 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_35.size();
        }
        v2_17.setText(v3_3.a(String.valueOf(v0_1)).h(androidx.core.content.res.ResourcesCompat.getColor(((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvDetail.getResources(), com.yunke.home.R$color.color_0276ff, 0)).a("条文字回复").h(androidx.core.content.res.ResourcesCompat.getColor(((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).tvDetail.getResources(), com.yunke.base.R$color.text_black9, 0)).d());
        com.yunke.home.ui.interactionbank.local.c v0_10 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).ivUp;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "ivUp");
        x.c.e(v0_10);
        com.yunke.home.ui.interactionbank.local.c v0_13 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).vLine;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "vLine");
        x.c.e(v0_13);
        com.yunke.home.ui.interactionbank.local.c v0_16 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).ivDown;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "ivDown");
        x.c.e(v0_16);
        com.yunke.home.ui.interactionbank.local.c v0_19 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).vLine02;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "vLine02");
        x.c.e(v0_19);
        com.yunke.home.ui.interactionbank.local.c v0_22 = ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).ivShowChange;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_22, "ivShowChange");
        x.c.r(v0_22);
        ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.interactionbank.local.b(this, p9));
        ((com.yunke.home.databinding.ItemInteractionBinding) p9.a()).getRoot().setOnClickListener(new com.yunke.home.ui.interactionbank.local.c(this, p10));
        return;
    }
}
