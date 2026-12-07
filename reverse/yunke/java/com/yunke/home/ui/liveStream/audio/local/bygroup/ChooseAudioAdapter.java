package com.yunke.home.ui.liveStream.audio.local.bygroup;
public final class ChooseAudioAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ChooseAudioAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public ChooseAudioAdapter(j4.l p3, j4.l p4)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public synthetic ChooseAudioAdapter(j4.l p2, j4.l p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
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

    public static final void A(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void C(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter.B(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter.C(p0, p1, p2);
        return;
    }

    public static final void z(com.yunke.home.ui.liveStream.audio.local.bygroup.ChooseAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public com.yunke.home.databinding.ItemChooseAudioBinding D(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChooseAudioBinding v0_1 = com.yunke.home.databinding.ItemChooseAudioBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.y(p1, ((com.yunke.home.model.vo.ChooseAudioLibraryVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.D(p1, p2);
    }

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p7, com.yunke.home.model.vo.ChooseAudioLibraryVO p8)
    {
        long v2_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "item");
        com.yunke.home.ui.liveStream.audio.local.bygroup.d v0_5 = ((com.yunke.home.databinding.ItemChooseAudioBinding) p7.a());
        v0_5.tvName.setText(p8.getVideo().getName());
        if (!p8.isChoose()) {
            v2_2 = com.yunke.home.R$drawable.icon_choose_no_item;
        } else {
            v2_2 = com.yunke.home.R$drawable.icon_choose_item;
        }
        v0_5.ivChoose.setImageResource(v2_2);
        v0_5.ivChoose.setOnClickListener(new com.yunke.home.ui.liveStream.audio.local.bygroup.a(this, p7));
        v0_5.tvDuration.setText(a3.k.a((p8.getVideo().getDuration() / ((long) 1000))));
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.liveStream.audio.local.bygroup.b(this, p7));
        v0_5.ivVideoPlay.setOnClickListener(new com.yunke.home.ui.liveStream.audio.local.bygroup.c(this, p7));
        v0_5.ivVideoPlay.setOnClickListener(new com.yunke.home.ui.liveStream.audio.local.bygroup.d(this, p7));
        return;
    }
}
