package com.yunke.home.ui.voicebank.add.local;
public final class LocalAudioAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.l e;
    public final j4.p f;

    public LocalAudioAdapter()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public LocalAudioAdapter(j4.l p3, j4.l p4, j4.l p5, j4.l p6, j4.p p7)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        super.f = p7;
        return;
    }

    public synthetic LocalAudioAdapter(j4.l p2, j4.l p3, j4.l p4, j4.l p5, j4.p p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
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

    public static final void A(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e.invoke(Integer.valueOf(p1));
        return;
    }

    public static final void C(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter.B(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter.C(p0, p1, p2);
        return;
    }

    public static final void z(com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public com.yunke.home.databinding.ItemAudioBinding D(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemAudioBinding v0_1 = com.yunke.home.databinding.ItemAudioBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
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

    public void y(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.vo.ChooseAudioLibraryVO p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.ui.voicebank.add.local.d v0_2 = p8.getAbsoluteAdapterPosition();
        com.yunke.home.ui.voicebank.add.local.c v1_3 = ((com.yunke.home.databinding.ItemAudioBinding) p8.a());
        v1_3.tvName.setText(p9.getVideo().getName());
        v1_3.tvDuration.setText(a3.k.a((p9.getVideo().getDuration() / ((long) 1000))));
        v1_3.getRoot().setOnClickListener(new com.yunke.home.ui.voicebank.add.local.a(this, p8));
        v1_3.ivVideoCover.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.b(this, p8));
        if (this.e != null) {
            androidx.appcompat.widget.AppCompatImageView v9_7 = v1_3.ivRename;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "ivRename");
            x.c.r(v9_7);
            v1_3.ivRename.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.c(this, v0_2));
        }
        if (this.f != null) {
            androidx.appcompat.widget.AppCompatImageView v9_12 = ((com.yunke.home.databinding.ItemAudioBinding) p8.a()).ivShowChange;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_12, "ivShowChange");
            x.c.r(v9_12);
            androidx.appcompat.widget.AppCompatImageView v9_15 = ((com.yunke.home.databinding.ItemAudioBinding) p8.a()).ivUp;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_15, "ivUp");
            x.c.e(v9_15);
            androidx.appcompat.widget.AppCompatImageView v9_18 = ((com.yunke.home.databinding.ItemAudioBinding) p8.a()).vLine;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_18, "vLine");
            x.c.e(v9_18);
            androidx.appcompat.widget.AppCompatImageView v9_21 = ((com.yunke.home.databinding.ItemAudioBinding) p8.a()).ivDown;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_21, "ivDown");
            x.c.e(v9_21);
            ((com.yunke.home.databinding.ItemAudioBinding) p8.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.voicebank.add.local.d(this, p8));
        }
        return;
    }
}
