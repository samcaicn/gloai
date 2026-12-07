package com.yunke.home.ui.liveStream.quicklive.studio.adapter;
public final class ImagePlaylistAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final boolean b;
    public int c;
    public boolean d;
    public j4.p e;
    public j4.p f;
    public j4.l g;
    public j4.l h;

    public ImagePlaylistAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public ImagePlaylistAdapter(boolean p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic ImagePlaylistAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0 p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0 p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter.x(p0, p1, p2, p3);
        return;
    }

    public static synthetic boolean w(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2, android.view.MotionEvent p3)
    {
        return com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter.z(p0, p1, p2, p3);
    }

    public static final void x(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0 p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.p v0_1 = p0.e;
        if (v0_1 != null) {
            v0_1.invoke(p1, Integer.valueOf(p2));
        }
        return;
    }

    public static final void y(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p0, com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0 p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.p v0_1 = p0.f;
        if (v0_1 != null) {
            v0_1.invoke(p1, Integer.valueOf(p2));
        }
        return;
    }

    public static final boolean z(com.yunke.home.ui.liveStream.quicklive.studio.adapter.ImagePlaylistAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2, android.view.MotionEvent p3)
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
                    this.D((v1_1 + 1));
                }
            } else {
                this.D((v1_1 - 1));
            }
        } else {
            this.D(p7);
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

    public com.yunke.home.databinding.ItemImagePlaylistBinding C(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemImagePlaylistBinding v0_3 = com.yunke.home.databinding.ItemImagePlaylistBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void D(int p3)
    {
        int v0 = this.c;
        this.c = p3;
        if ((!this.d) && (v0 != p3)) {
            this.notifyItemChanged(v0);
            this.notifyItemChanged(p3);
        }
        return;
    }

    public final void E(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.e = p2;
        return;
    }

    public final void F(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.f = p2;
        return;
    }

    public final void G(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.h = p2;
        return;
    }

    public final void H(j4.l p2)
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

    public void q(com.android.lib.base.adapter.recycler.BindingViewHolder p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        r2.f v0_3 = ((com.yunke.home.ui.liveStream.quicklive.studio.dialog.u0) this.getItem(p6));
        if (v0_3 != null) {
            r2.e v3_6;
            com.yunke.home.databinding.ItemImagePlaylistBinding v1_1 = ((com.yunke.home.databinding.ItemImagePlaylistBinding) p5.a());
            v1_1.tvIndex.setText(String.valueOf((p6 + 1)));
            v1_1.tvImageName.setText(v0_3.a());
            android.widget.ImageView v2_1 = v1_1.ivDelete;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "ivDelete");
            x.c.s(v2_1, this.b);
            if (p6 != this.c) {
                v3_6 = 8;
            } else {
                v3_6 = 0;
            }
            v1_1.viewPlayingIndicator.setVisibility(v3_6);
            v1_1.getRoot().setOnClickListener(new r2.d(this, v0_3, p6));
            v1_1.ivDelete.setOnClickListener(new r2.e(this, v0_3, p6));
            v1_1.ivDrag.setOnTouchListener(new r2.f(this, p5));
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
