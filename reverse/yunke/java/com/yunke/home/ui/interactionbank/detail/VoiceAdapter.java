package com.yunke.home.ui.interactionbank.detail;
public final class VoiceAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer b;
    public final j4.l c;
    public final j4.l d;
    public final j4.p e;
    public int f;

    public VoiceAdapter(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p3, j4.l p4, j4.l p5, j4.p p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "simpleAudioPlayer");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        super.f = -1;
        return;
    }

    public static final void A(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.detail.VoiceAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.interactionbank.detail.VoiceAdapter.z(p0, p1, p2);
        return;
    }

    public static final synthetic j4.p w(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer x(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p0)
    {
        return p0.b;
    }

    public static final void z(com.yunke.home.ui.interactionbank.detail.VoiceAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public com.yunke.home.databinding.ItemInteractionVoiceBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemInteractionVoiceBinding v0_1 = com.yunke.home.databinding.ItemInteractionVoiceBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void C(int p3)
    {
        int v0_0 = this.f;
        if ((v0_0 != p3) && ((v0_0 >= 0) && (v0_0 < this.getItemCount()))) {
            int v0_4 = ((com.yunke.home.model.vo.InteractionVO) this.getItem(this.f));
            if (v0_4 != 0) {
                v0_4.setPlayProgress(0);
                v0_4.setPlay(0);
            }
            this.notifyItemChanged(this.f);
        }
        this.f = p3;
        return;
    }

    public final void D(boolean p3)
    {
        com.yunke.home.model.vo.InteractionVO v0_0 = this.getItemCount();
        int v1 = this.f;
        if ((v1 >= 0) && (v1 < v0_0)) {
            com.yunke.home.model.vo.InteractionVO v0_2 = ((com.yunke.home.model.vo.InteractionVO) this.getItem(v1));
            if (v0_2 != null) {
                v0_2.setPlay(p3);
            }
            this.notifyItemChanged(this.f);
        }
        return;
    }

    public final void E(int p3)
    {
        com.yunke.home.model.vo.InteractionVO v0_0 = this.getItemCount();
        int v1 = this.f;
        if ((v1 >= 0) && (v1 < v0_0)) {
            com.yunke.home.model.vo.InteractionVO v0_2 = ((com.yunke.home.model.vo.InteractionVO) this.getItem(v1));
            if (v0_2 != null) {
                v0_2.setPlayProgress(p3);
            }
            this.notifyItemChanged(this.f);
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.y(p1, ((com.yunke.home.model.vo.InteractionVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.model.vo.InteractionVO p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).tvName.setText(p7.getAudioInfo().getName());
        ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).tvChildTime.setText(a3.k.b((p7.getAudioInfo().getDuration() / 1000)));
        ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).linearProgress.setOnSeekBarChangeListener(new com.yunke.home.ui.interactionbank.detail.VoiceAdapter$a(this, p6));
        if (this.f != p6.getBindingAdapterPosition()) {
            ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).linearProgress.setProgress(0);
            ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).ivPlayType.setImageResource(com.yunke.home.R$drawable.icon_play);
        } else {
            android.widget.ImageView v7_8;
            ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).linearProgress.setProgress(p7.getPlayProgress());
            com.yunke.home.ui.interactionbank.detail.d v0_15 = p6.a();
            if (!p7.isPlay()) {
                v7_8 = com.yunke.home.R$drawable.icon_play;
            } else {
                v7_8 = com.yunke.home.R$drawable.icon_no_play;
            }
            ((com.yunke.home.databinding.ItemInteractionVoiceBinding) v0_15).ivPlayType.setImageResource(v7_8);
        }
        ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).ivPlayType.setOnClickListener(new com.yunke.home.ui.interactionbank.detail.c(this, p6));
        ((com.yunke.home.databinding.ItemInteractionVoiceBinding) p6.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.interactionbank.detail.d(this, p6));
        return;
    }
}
