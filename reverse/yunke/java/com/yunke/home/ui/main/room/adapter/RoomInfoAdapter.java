package com.yunke.home.ui.main.room.adapter;
public final class RoomInfoAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public j4.p b;
    public j4.p c;
    public j4.p d;
    public j4.p e;
    public boolean f;

    public RoomInfoAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public static final void B(com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p0, com.yunke.home.model.request.RoomInfo p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        j4.p v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(p1, Integer.valueOf(0));
        }
        return;
    }

    public static final void C(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        Integer v0_2 = p0.getBindingAdapterPosition();
        if ((v0_2 >= null) && (v0_2 < p1.f())) {
            com.yunke.home.model.request.RoomInfo v2_2 = ((com.yunke.home.model.request.RoomInfo) p1.getItem(v0_2));
            if (v2_2 != null) {
                j4.p v1_1 = p1.b;
                if (v1_1 != null) {
                    v1_1.invoke(v2_2, Integer.valueOf(v0_2));
                }
            }
        }
        return;
    }

    public static final void D(com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p3.setClickable(1);
        p3.setFocusable(1);
        int v1_1 = p1.getBindingAdapterPosition();
        if ((v1_1 >= 0) && (v1_1 < p2.f())) {
            com.yunke.home.model.request.RoomInfo v0_3 = ((com.yunke.home.model.request.RoomInfo) p2.getItem(v1_1));
            if (v0_3 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
                p2.J(p3, v0_3, v1_1);
            }
        }
        return;
    }

    public static synthetic void u(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.main.room.adapter.RoomInfoAdapter.C(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.android.lib.base.adapter.recycler.BindingViewHolder p0, com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.main.room.adapter.RoomInfoAdapter.D(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p0, com.yunke.home.model.request.RoomInfo p1, android.view.View p2)
    {
        com.yunke.home.ui.main.room.adapter.RoomInfoAdapter.B(p0, p1, p2);
        return;
    }

    public static final synthetic j4.p x(com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p0)
    {
        return p0.c;
    }

    public static final synthetic j4.p y(com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p0)
    {
        return p0.d;
    }

    public static final synthetic j4.p z(com.yunke.home.ui.main.room.adapter.RoomInfoAdapter p0)
    {
        return p0.e;
    }

    public void A(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.request.RoomInfo p9, int p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.databinding.ItemStudioLiveConfigBinding v0_3 = ((com.yunke.home.databinding.ItemStudioLiveConfigBinding) p8.a());
        if (p10 != 0) {
            int v10_6 = v0_3.tvAdd;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "tvAdd");
            x.c.e(v10_6);
            int v10_9 = v0_3.tvName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_9, "tvName");
            x.c.r(v10_9);
            int v10_10 = v0_3.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_10, "ivMore");
            x.c.r(v10_10);
            int v10_11 = v0_3.tvPlatform;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_11, "tvPlatform");
            x.c.r(v10_11);
            int v10_12 = v0_3.ivCoverMask;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_12, "ivCoverMask");
            x.c.r(v10_12);
            v0_3.tvName.setText(p9.getName());
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v0_3.getRoot().getContext()).load(p9.getThumbnail()).placeholder(com.yunke.base.R$drawable.bg_studio_live_default)).error(com.yunke.base.R$drawable.bg_studio_live_default)).format(com.bumptech.glide.load.DecodeFormat.PREFER_RGB_565)).into(v0_3.ivCover);
            int v10_25 = com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(p9.getPlatform());
            v0_3.tvPlatform.setText(com.yunke.api.live.model.LivePlatformKt.getLivePlatformDisplayName(v10_25));
            v0_3.tvPlatform.setCompoundDrawablesWithIntrinsicBounds(a3.a.a.c(v10_25), 0, 0, 0);
            v0_3.getRoot().setOnClickListener(new com.yunke.home.ui.main.room.adapter.b(p8, this));
            v0_3.ivMore.setOnClickListener(new com.yunke.home.ui.main.room.adapter.c(p8, this));
            v0_3.ivMore.setClickable(1);
            v0_3.ivMore.setFocusable(1);
            if ((p9.getStatus() != 2) || (!this.f)) {
                androidx.appcompat.widget.AppCompatTextView v7_2 = v0_3.tvLiveCorner;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "tvLiveCorner");
                x.c.e(v7_2);
                return;
            } else {
                androidx.appcompat.widget.AppCompatTextView v7_3 = v0_3.tvLiveCorner;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "tvLiveCorner");
                x.c.r(v7_3);
                return;
            }
        } else {
            int v8_18 = v0_3.tvAdd;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_18, "tvAdd");
            x.c.r(v8_18);
            int v8_1 = v0_3.tvName;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "tvName");
            x.c.e(v8_1);
            int v8_2 = v0_3.ivMore;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "ivMore");
            x.c.e(v8_2);
            int v8_3 = v0_3.tvPlatform;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "tvPlatform");
            x.c.e(v8_3);
            int v8_4 = v0_3.tvLiveCorner;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "tvLiveCorner");
            x.c.e(v8_4);
            int v8_5 = v0_3.ivCoverMask;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "ivCoverMask");
            x.c.e(v8_5);
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v0_3.getRoot().getContext()).load(Integer.valueOf(com.yunke.home.R$drawable.bg_room_add)).placeholder(com.yunke.home.R$drawable.bg_room_add)).error(com.yunke.home.R$drawable.bg_room_add)).into(v0_3.ivCover);
            v0_3.getRoot().setOnClickListener(new com.yunke.home.ui.main.room.adapter.a(this, p9));
            return;
        }
    }

    public com.yunke.home.databinding.ItemStudioLiveConfigBinding E(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemStudioLiveConfigBinding v0_3 = com.yunke.home.databinding.ItemStudioLiveConfigBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void F(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return;
    }

    public final void G(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }

    public final void H(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.d = p2;
        return;
    }

    public final void I(j4.p p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.e = p2;
        return;
    }

    public final void J(android.view.View p10, com.yunke.home.model.request.RoomInfo p11, int p12)
    {
        if ((p11.getStatus() != 2) || (!this.f)) {
            int v5 = 0;
        } else {
            v5 = 1;
        }
        y1.a$a v0_6 = new y1.a$a(p10.getContext()).n(1).l(Boolean.FALSE).r(com.lxj.xpopup.enums.PopupPosition.Left).g(p10);
        android.content.Context v4 = p10.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "getContext(...)");
        v0_6.d(new com.yunke.home.ui.dialog.RoomMoreMenuPopup(v4, v5, new com.yunke.home.ui.main.room.adapter.RoomInfoAdapter$showMoreMenu$1(this, p11, p12), new com.yunke.home.ui.main.room.adapter.RoomInfoAdapter$showMoreMenu$2(this, p11, p12), new com.yunke.home.ui.main.room.adapter.RoomInfoAdapter$showMoreMenu$3(this, p11, p12))).J();
        return;
    }

    public final void K(boolean p2)
    {
        if (this.f != p2) {
            this.f = p2;
            this.notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }

    public int getItemCount()
    {
        return super.getItemCount();
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.A(p1, ((com.yunke.home.model.request.RoomInfo) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.E(p1, p2);
    }
}
