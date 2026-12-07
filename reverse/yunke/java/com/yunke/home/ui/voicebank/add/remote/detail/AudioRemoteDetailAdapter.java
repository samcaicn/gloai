package com.yunke.home.ui.voicebank.add.remote.detail;
public final class AudioRemoteDetailAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final com.yunke.home.ui.voicebank.player.SimpleAudioPlayer b;
    public final j4.p c;
    public int d;

    public AudioRemoteDetailAdapter(java.util.List p2, com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p3, j4.p p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "simpleAudioPlayer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onSeekChanged");
        super(p2);
        super.b = p3;
        super.c = p4;
        super.d = -1;
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter p1, com.yunke.home.model.vo.AudioVO p2, android.view.View p3)
    {
        com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static final synthetic j4.p v(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer w(com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter p0)
    {
        return p0.b;
    }

    public static final void y(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter p1, com.yunke.home.model.vo.AudioVO p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$item");
        int v3_4 = p0.getBindingAdapterPosition();
        String v0_2 = ((com.yunke.home.model.vo.AudioVO) p1.getItem(p0.getBindingAdapterPosition()));
        if (v0_2 != null) {
            p1.A(v3_4);
            if (!p2.isPlaying()) {
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.l(p1.b, v0_2.getAudio().getUrl(), 0, 2, 0);
                return;
            } else {
                p1.b.n();
                return;
            }
        } else {
            return;
        }
    }

    public final void A(int p3)
    {
        int v0_0 = this.d;
        if ((v0_0 != p3) && ((v0_0 >= 0) && (v0_0 < this.getItemCount()))) {
            int v0_7 = this.getItem(this.d);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7);
            ((com.yunke.home.model.vo.AudioVO) v0_7).setPlayDuration(0);
            int v0_3 = this.getItem(this.d);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            ((com.yunke.home.model.vo.AudioVO) v0_3).setPlaying(0);
            this.notifyItemChanged(this.d);
        }
        this.d = p3;
        return;
    }

    public final void B(boolean p3)
    {
        com.yunke.home.model.vo.AudioVO v0_0 = this.getItemCount();
        int v1 = this.d;
        if ((v1 >= 0) && (v1 < v0_0)) {
            com.yunke.home.model.vo.AudioVO v0_1 = this.getItem(v1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            ((com.yunke.home.model.vo.AudioVO) v0_1).setPlaying(p3);
            this.notifyItemChanged(this.d);
        }
        return;
    }

    public final void C(int p3)
    {
        com.yunke.home.model.vo.AudioVO v0_0 = this.getItemCount();
        int v1 = this.d;
        if ((v1 >= 0) && (v1 < v0_0)) {
            com.yunke.home.model.vo.AudioVO v0_1 = this.getItem(v1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
            ((com.yunke.home.model.vo.AudioVO) v0_1).setPlayDuration(p3);
            this.notifyItemChanged(this.d);
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.home.model.vo.AudioVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.vo.AudioVO p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        android.widget.ImageView v0_3 = ((com.yunke.home.databinding.ItemAddVoiceShiftBinding) p7.a());
        v0_3.tvName.setText(p8.getAudio().getName());
        com.yunke.home.ui.voicebank.add.remote.detail.a v1_0 = v0_3.ivUp;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "ivUp");
        x.c.e(v1_0);
        com.yunke.home.ui.voicebank.add.remote.detail.a v1_1 = v0_3.ivShowChange;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ivShowChange");
        x.c.e(v1_1);
        com.yunke.home.ui.voicebank.add.remote.detail.a v1_2 = v0_3.vLine02;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "vLine02");
        x.c.e(v1_2);
        com.yunke.home.ui.voicebank.add.remote.detail.a v1_3 = v0_3.vLine;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "vLine");
        x.c.e(v1_3);
        com.yunke.home.ui.voicebank.add.remote.detail.a v1_4 = v0_3.ivDown;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "ivDown");
        x.c.e(v1_4);
        v0_3.tvChildTime.setText(a3.k.b((p8.getAudio().getDuration() / ((long) 1000))));
        v0_3.linearProgress.setOnSeekBarChangeListener(new com.yunke.home.ui.voicebank.add.remote.detail.AudioRemoteDetailAdapter$a(this, p7));
        if (this.d != p7.getBindingAdapterPosition()) {
            v0_3.linearProgress.setProgress(0);
            v0_3.ivPlayType.setImageResource(com.yunke.home.R$drawable.icon_play);
        } else {
            int v2_17;
            v0_3.linearProgress.setProgress(p8.getPlayDuration());
            if (!p8.isPlaying()) {
                v2_17 = com.yunke.home.R$drawable.icon_play;
            } else {
                v2_17 = com.yunke.home.R$drawable.icon_no_play;
            }
            v0_3.ivPlayType.setImageResource(v2_17);
        }
        v0_3.ivPlayType.setOnClickListener(new com.yunke.home.ui.voicebank.add.remote.detail.a(p7, this, p8));
        return;
    }

    public com.yunke.home.databinding.ItemAddVoiceShiftBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemAddVoiceShiftBinding v0_1 = com.yunke.home.databinding.ItemAddVoiceShiftBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
