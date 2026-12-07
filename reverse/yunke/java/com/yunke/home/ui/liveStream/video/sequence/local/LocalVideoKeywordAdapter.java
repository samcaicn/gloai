package com.yunke.home.ui.liveStream.video.sequence.local;
public final class LocalVideoKeywordAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public LocalVideoKeywordAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onAddKeywordClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter.y(p0, p1, p2);
        return;
    }

    public static final synthetic j4.l w(com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p0)
    {
        return p0.b;
    }

    public static final void y(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0_1 = p0.getBindingAdapterPosition();
        if (v0_1 > 0) {
            int v2_2 = (v0_1 - 1);
            p1.m(v0_1, v2_2);
            p1.notifyItemChanged(v0_1);
            p1.notifyItemChanged(v2_2);
        }
        return;
    }

    public static final void z(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        int v0_1 = p0.getBindingAdapterPosition();
        if (v0_1 <= p1.getItemCount()) {
            int v2_3 = (v0_1 + 1);
            p1.m(v0_1, v2_3);
            p1.notifyItemChanged(v0_1);
            p1.notifyItemChanged(v2_3);
        }
        return;
    }

    public com.yunke.home.databinding.ItemPipKeywordBinding A(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemPipKeywordBinding v0_3 = com.yunke.home.databinding.ItemPipKeywordBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.x(p1, ((com.yunke.home.model.vo.LocalVideoKeywordVO) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.A(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p10, com.yunke.home.model.vo.LocalVideoKeywordVO p11, int p12)
    {
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        com.yunke.home.databinding.ItemPipKeywordBinding v2_1 = ((com.yunke.home.databinding.ItemPipKeywordBinding) p10.a());
        v2_1.tvName.setText(p11.getVideoLibrary().getVideo().getName());
        com.yunke.home.ui.liveStream.video.sequence.local.b v0_1 = v2_1.tvDuration;
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter$bindItem$1$4 v1_6 = a3.k.a((p11.getVideoLibrary().getVideo().getDuration() / ((long) 1000)));
        com.android.lib.base.adapter.recycler.BindingViewHolder v3_3 = new StringBuilder();
        v3_3.append("可播放");
        v3_3.append(v1_6);
        v0_1.setText(v3_3.toString());
        com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter$bindItem$1$4 v1_8 = 8;
        com.android.lib.base.adapter.recycler.BindingViewHolder v3_4 = 0;
        if (p12 != null) {
            v4_1 = 0;
        } else {
            v4_1 = 8;
        }
        v2_1.ivUp.setVisibility(v4_1);
        if ((p12 != null) && (p12 != (this.getItemCount() - 1))) {
            v1_8 = 0;
        }
        v2_1.vLine.setVisibility(v1_8);
        com.yunke.home.ui.liveStream.video.sequence.local.b v0_6 = v2_1.ivDown;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "ivDown");
        if (p12 != (this.getItemCount() - 1)) {
            v3_4 = 1;
        }
        x.c.s(v0_6, v3_4);
        v2_1.ivUp.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.a(p10, this));
        v2_1.ivDown.setOnClickListener(new com.yunke.home.ui.liveStream.video.sequence.local.b(p10, this));
        com.android.lib.base.adapter.recycler.BindingViewHolder v3_5 = v2_1.ivDel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "ivDel");
        x.c.n(v3_5, 0, new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter$bindItem$1$3(p10, this), 1, 0);
        v2_1.tvCommentWords.setAdapter(new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoKeywordAdapter$bindItem$1$4(v2_1, p10, this, p11, p11.getKeywords()));
        return;
    }
}
