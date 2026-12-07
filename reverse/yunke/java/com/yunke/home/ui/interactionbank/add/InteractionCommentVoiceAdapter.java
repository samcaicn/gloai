package com.yunke.home.ui.interactionbank.add;
public final class InteractionCommentVoiceAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public InteractionCommentVoiceAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onPlayListener");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.add.InteractionCommentVoiceAdapter p0, com.yunke.api.live.model.InteractionReplyDetail p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.add.InteractionCommentVoiceAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.interactionbank.add.InteractionCommentVoiceAdapter p0, com.yunke.api.live.model.InteractionReplyDetail p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.api.live.model.InteractionReplyDetail) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.api.live.model.InteractionReplyDetail p5)
    {
        com.yunke.home.ui.interactionbank.add.l v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        String v4_3 = ((com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding) p4.a());
        v4_3.ivUpFileImg.setImageResource(com.yunke.home.R$drawable.icon_up_voice_icon);
        android.widget.TextView v0_1 = v4_3.tvUpFileName;
        com.yunke.home.ui.interactionbank.add.l v1_0 = p5.getDuration();
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.intValue();
        }
        v0_1.setText(a3.k.b(((long) v1_1)));
        android.widget.TextView v0_3 = v4_3.tvUpFileMsg;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "tvUpFileMsg");
        x.c.e(v0_3);
        v4_3.tvPlay.setOnClickListener(new com.yunke.home.ui.interactionbank.add.l(this, p5));
        android.widget.ImageView v3_1 = v4_3.ivDelete;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "ivDelete");
        x.c.e(v3_1);
        return;
    }

    public com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding v0_3 = com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
