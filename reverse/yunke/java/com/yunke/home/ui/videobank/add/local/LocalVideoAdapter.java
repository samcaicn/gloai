package com.yunke.home.ui.videobank.add.local;
public final class LocalVideoAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;
    public final j4.l d;
    public final j4.l e;
    public final j4.p f;

    public LocalVideoAdapter()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public LocalVideoAdapter(j4.l p3, j4.l p4, j4.l p5, j4.l p6, j4.p p7)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        super.d = p5;
        super.e = p6;
        super.f = p7;
        return;
    }

    public synthetic LocalVideoAdapter(j4.l p2, j4.l p3, j4.l p4, j4.l p5, j4.p p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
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

    public static final void A(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void B(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void C(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.d;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void D(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e.invoke(Integer.valueOf(p1));
        return;
    }

    public static final void E(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoAdapter.D(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoAdapter.A(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoAdapter.E(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoAdapter.C(p0, p1, p2);
        return;
    }

    public static synthetic void y(com.yunke.home.ui.videobank.add.local.LocalVideoAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoAdapter.B(p0, p1, p2);
        return;
    }

    public com.yunke.home.databinding.ItemVideoBinding F(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemVideoBinding v0_1 = com.yunke.home.databinding.ItemVideoBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.z(p1, ((com.yunke.home.model.vo.ChooseVideoLibraryVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.F(p1, p2);
    }

    public void z(com.android.lib.base.adapter.recycler.BindingViewHolder p9, com.yunke.home.model.vo.ChooseVideoLibraryVO p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        com.yunke.home.ui.videobank.add.local.h v0_5 = p9.getAbsoluteAdapterPosition();
        com.yunke.home.ui.videobank.add.local.g v1_3 = ((com.yunke.home.databinding.ItemVideoBinding) p9.a());
        v1_3.tvName.setText(p10.getVideo().getName());
        com.yunke.home.ui.videobank.add.local.f v2_3 = com.bumptech.glide.Glide.with(v1_3.getRoot().getContext()).load(p10.getVideo().getUrl());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "load(...)");
        ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) a3.e.a(v2_3).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(v1_3.ivVideoCover);
        com.yunke.home.ui.videobank.add.local.f v2_9 = v1_3.ivRename;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "ivRename");
        x.c.e(v2_9);
        v1_3.tvDuration.setText(a3.k.a((p10.getVideo().getDuration() / ((long) 1000))));
        v1_3.getRoot().setOnClickListener(new com.yunke.home.ui.videobank.add.local.d(this, p9));
        v1_3.ivVideoCover.setOnClickListener(new com.yunke.home.ui.videobank.add.local.e(this, p9));
        v1_3.ivVideoPlay.setOnClickListener(new com.yunke.home.ui.videobank.add.local.f(this, p9));
        if (this.e != null) {
            androidx.appcompat.widget.AppCompatImageView v10_14 = v1_3.ivRename;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_14, "ivRename");
            x.c.r(v10_14);
            v1_3.ivRename.setOnClickListener(new com.yunke.home.ui.videobank.add.local.g(this, v0_5));
        }
        if (this.f != null) {
            androidx.appcompat.widget.AppCompatImageView v10_19 = ((com.yunke.home.databinding.ItemVideoBinding) p9.a()).ivShowChange;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_19, "ivShowChange");
            x.c.r(v10_19);
            androidx.appcompat.widget.AppCompatImageView v10_22 = ((com.yunke.home.databinding.ItemVideoBinding) p9.a()).ivUp;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_22, "ivUp");
            x.c.e(v10_22);
            androidx.appcompat.widget.AppCompatImageView v10_25 = ((com.yunke.home.databinding.ItemVideoBinding) p9.a()).vLine;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_25, "vLine");
            x.c.e(v10_25);
            androidx.appcompat.widget.AppCompatImageView v10_3 = ((com.yunke.home.databinding.ItemVideoBinding) p9.a()).ivDown;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "ivDown");
            x.c.e(v10_3);
            ((com.yunke.home.databinding.ItemVideoBinding) p9.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.videobank.add.local.h(this, p9));
        }
        return;
    }
}
