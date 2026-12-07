package com.yunke.home.ui.liveStream.quicklive.studio.adapter;
public final class VideoPlaylistAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final boolean b;
    public int c;
    public boolean d;
    public j4.p e;
    public j4.p f;
    public j4.l g;
    public j4.l h;

    public VideoPlaylistAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public VideoPlaylistAdapter(boolean p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic VideoPlaylistAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic boolean v(com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter.z(p0, p1, p2, p3);
    }

    public static synthetic void w(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.f())) {
            com.yunke.api.live.model.VideoInfo v2_2 = ((com.yunke.api.live.model.VideoInfo) p1.getItem(v0_2));
            if (v2_2 != null) {
                j4.p v1_1 = p1.e;
                if (v1_1 != null) {
                    v1_1.invoke(v2_2, Integer.valueOf(v0_2));
                }
            }
        }
        return;
    }

    public static final void y(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.f())) {
            com.yunke.api.live.model.VideoInfo v2_2 = ((com.yunke.api.live.model.VideoInfo) p1.getItem(v0_2));
            if (v2_2 != null) {
                j4.p v1_1 = p1.f;
                if (v1_1 != null) {
                    v1_1.invoke(v2_2, Integer.valueOf(v0_2));
                }
            }
        }
        return;
    }

    public static final boolean z(com.yunke.home.ui.liveStream.quicklive.studio.adapter.VideoPlaylistAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2, android.view.MotionEvent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        if (p3.getAction() == 0) {
            int v0_2 = p0.g;
            if (v0_2 != 0) {
                v0_2.invoke(p1);
            }
        }
        return 0;
    }

    public final boolean A(int p6, int p7)
    {
        this.d = 1;
        if (p6 >= p7) {
            int v1_4 = (p7 + 1);
            if (v1_4 <= p6) {
                int v2_0 = p6;
                while(true) {
                    java.util.Collections.swap(this.g(), v2_0, (v2_0 - 1));
                    if (v2_0 == v1_4) {
                        break;
                    }
                    v2_0--;
                }
            }
        } else {
            int v1_0 = p6;
            while (v1_0 < p7) {
                java.util.List v3_0 = (v1_0 + 1);
                java.util.Collections.swap(this.g(), v1_0, v3_0);
                v1_0 = v3_0;
            }
        }
        this.notifyItemMoved(p6, p7);
        int v1_1 = this.c;
        if (p6 != v1_1) {
            if ((p6 >= v1_1) || (p7 < v1_1)) {
                if ((p6 > v1_1) && (p7 <= v1_1)) {
                    this.E((v1_1 + 1));
                }
            } else {
                this.E((v1_1 - 1));
            }
        } else {
            this.E(p7);
        }
        return 1;
    }

    public final void B()
    {
        this.d = 0;
        this.notifyDataSetChanged();
        j4.l v0_1 = this.h;
        if (v0_1 != null) {
            v0_1.invoke(this.g());
        }
        return;
    }

    public com.yunke.home.databinding.ItemVideoPlaylistBinding C(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemVideoPlaylistBinding v0_3 = com.yunke.home.databinding.ItemVideoPlaylistBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void D(int p2)
    {
        if ((p2 >= 0) && (p2 < this.getItemCount())) {
            this.removeAt(p2);
            int v0_2 = this.c;
            if (p2 >= v0_2) {
                if ((p2 == v0_2) && (v0_2 >= this.getItemCount())) {
                    this.E((this.getItemCount() - 1));
                }
            } else {
                this.E((v0_2 - 1));
                return;
            }
        }
        return;
    }

    public final void E(int p3)
    {
        int v0 = this.c;
        this.c = p3;
        if ((!this.d) && (v0 != p3)) {
            this.notifyItemChanged(v0);
            this.notifyItemChanged(p3);
        }
        return;
    }

    public final void F(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.e = p2;
        return;
    }

    public final void G(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.f = p2;
        return;
    }

    public final void H(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.h = p2;
        return;
    }

    public final void I(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.g = p2;
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2)
    {
        this.q(((com.android.lib.base.adapter.recycler.BindingViewHolder) p1), p2);
        return;
    }

    public void q(com.android.lib.base.adapter.recycler.BindingViewHolder p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "viewHolder");
        r2.q v0_6 = ((com.yunke.api.live.model.VideoInfo) this.getItem(p8));
        if (v0_6 != null) {
            android.widget.ImageView v8_1;
            com.yunke.home.databinding.ItemVideoPlaylistBinding v1_1 = ((com.yunke.home.databinding.ItemVideoPlaylistBinding) p7.a());
            v1_1.tvIndex.setText(String.valueOf((p8 + 1)));
            v1_1.tvVideoName.setText(v0_6.getName());
            v1_1.tvVideoDuration.setText(a3.k.b((v0_6.getDuration() / ((long) 1000))));
            r2.q v0_3 = v1_1.ivDelete;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "ivDelete");
            x.c.s(v0_3, this.b);
            if (p8 != this.c) {
                v8_1 = 8;
            } else {
                v8_1 = 0;
            }
            v1_1.viewPlayingIndicator.setVisibility(v8_1);
            v1_1.getRoot().setOnClickListener(new r2.o(p7, this));
            v1_1.ivDelete.setOnClickListener(new r2.p(p7, this));
            v1_1.ivDrag.setOnTouchListener(new r2.q(this, p7));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.C(p1, p2);
    }
}
