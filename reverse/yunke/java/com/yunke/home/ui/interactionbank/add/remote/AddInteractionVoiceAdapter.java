package com.yunke.home.ui.interactionbank.add.remote;
public final class AddInteractionVoiceAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.p c;

    public AddInteractionVoiceAdapter(j4.l p3, j4.p p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onPlayListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onRemoveListener");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter p0, com.yunke.api.live.model.InteractionReplyDetail p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter p0, com.yunke.api.live.model.InteractionReplyDetail p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static final void x(com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter p0, com.yunke.api.live.model.InteractionReplyDetail p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public static final void y(com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter p0, com.yunke.api.live.model.InteractionReplyDetail p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        p0.c.invoke(p1, Integer.valueOf(p2.getBindingAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.api.live.model.InteractionReplyDetail) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p5, com.yunke.api.live.model.InteractionReplyDetail p6)
    {
        com.yunke.home.ui.interactionbank.add.remote.g v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        android.widget.ImageView v0_4 = ((com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding) p5.a());
        v0_4.ivUpFileImg.setImageResource(com.yunke.home.R$drawable.icon_up_voice_icon);
        v0_4.tvUpFileName.setText(p6.getName());
        com.yunke.home.ui.interactionbank.add.remote.h v1_1 = v0_4.tvUpFileMsg;
        com.yunke.home.ui.interactionbank.add.remote.g v2_1 = p6.getDuration();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.intValue();
        }
        v1_1.setText(a3.k.b(((long) v2_2)));
        v0_4.tvPlay.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.g(this, p6));
        v0_4.ivDelete.setOnClickListener(new com.yunke.home.ui.interactionbank.add.remote.h(this, p6, p5));
        return;
    }

    public com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding v0_3 = com.yunke.home.databinding.LayoutAddInteractionVoiceItemBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
