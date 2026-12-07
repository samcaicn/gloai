package com.yunke.home.ui.liveStream.quicklive.studio.adapter;
public final class LiveLayerListAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public String b;
    public com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a c;

    public LiveLayerListAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public static final void B(com.yunke.api.studio.model.BaseComponent p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p1, com.yunke.home.databinding.ItemLiveLayerBinding p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$binding");
        p0.setLocked((p0.isLocked() ^ 1));
        p1.J(p2, p0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a v1_1 = p1.c;
        if (v1_1 != null) {
            v1_1.b(p0);
        }
        return;
    }

    public static final void C(com.yunke.api.studio.model.BaseComponent p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p1, com.yunke.home.databinding.ItemLiveLayerBinding p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$binding");
        p0.setVisible((p0.isVisible() ^ 1));
        p1.L(p2, p0);
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a v1_1 = p1.c;
        if (v1_1 != null) {
            v1_1.e(p0);
        }
        return;
    }

    public static final void D(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.a(p1, p2);
        }
        return;
    }

    public static final void E(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, int p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.f(p1, p2);
        }
        return;
    }

    public static final void F(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.d(p1);
        }
        return;
    }

    public static final void G(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.I(p1.getId());
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.c(p1);
        }
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter.D(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, int p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter.E(p0, p1, p2, p3);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter.F(p0, p1, p2);
        return;
    }

    public static synthetic void x(com.yunke.api.studio.model.BaseComponent p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p1, com.yunke.home.databinding.ItemLiveLayerBinding p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter.C(p0, p1, p2, p3);
        return;
    }

    public static synthetic void y(com.yunke.api.studio.model.BaseComponent p0, com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p1, com.yunke.home.databinding.ItemLiveLayerBinding p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter.B(p0, p1, p2, p3);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter p0, com.yunke.api.studio.model.BaseComponent p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter.G(p0, p1, p2);
        return;
    }

    public void A(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.api.studio.model.BaseComponent p7, int p8)
    {
        int v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        android.widget.ImageView v6_2 = ((com.yunke.home.databinding.ItemLiveLayerBinding) p6.a());
        v6_2.tvLayerName.setText(p7.getName());
        this.J(v6_2, p7);
        v6_2.ivLock.setOnClickListener(new r2.g(p7, this, v6_2));
        this.L(v6_2, p7);
        v6_2.ivVisibility.setOnClickListener(new r2.h(p7, this, v6_2));
        v6_2.ivMoveUp.setOnClickListener(new r2.i(this, p7, p8));
        v6_2.ivMoveDown.setOnClickListener(new r2.j(this, p7, p8));
        v6_2.ivSetting.setOnClickListener(new r2.k(this, p7));
        this.K(v6_2, p7);
        v6_2.getRoot().setOnClickListener(new r2.l(this, p7));
        int v0_8 = 0;
        if (p8 <= 0) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        int v4_0;
        v6_2.ivMoveUp.setEnabled(v2_0);
        int v2_1 = 1050253722;
        if (p8 <= 0) {
            v4_0 = 1050253722;
        } else {
            v4_0 = 1065353216;
        }
        v6_2.ivMoveUp.setAlpha(v4_0);
        if (p8 < (this.getItemCount() - 1)) {
            v0_8 = 1;
        }
        v6_2.ivMoveDown.setEnabled(v0_8);
        if (p8 < (this.getItemCount() - 1)) {
            v2_1 = 1065353216;
        }
        v6_2.ivMoveDown.setAlpha(v2_1);
        return;
    }

    public com.yunke.home.databinding.ItemLiveLayerBinding H(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemLiveLayerBinding v0_3 = com.yunke.home.databinding.ItemLiveLayerBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void I(String p1)
    {
        this.b = p1;
        this.notifyDataSetChanged();
        return;
    }

    public final void J(com.yunke.home.databinding.ItemLiveLayerBinding p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        if (!p2.isLocked()) {
            p1.ivLock.setImageResource(com.yunke.home.R$drawable.icon_live_layer_unlock);
            return;
        } else {
            p1.ivLock.setImageResource(com.yunke.home.R$drawable.icon_live_layer_lock);
            return;
        }
    }

    public final void K(com.yunke.home.databinding.ItemLiveLayerBinding p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2.getId(), this.b)) {
            p1.getRoot().setBackgroundResource(com.yunke.home.R$color.color_live_layer_bg);
            return;
        } else {
            p1.getRoot().setBackgroundResource(com.yunke.home.R$color.color_live_layer_selected);
            return;
        }
    }

    public final void L(com.yunke.home.databinding.ItemLiveLayerBinding p1, com.yunke.api.studio.model.BaseComponent p2)
    {
        if (!p2.isVisible()) {
            p1.ivVisibility.setImageResource(com.yunke.home.R$drawable.icon_eye_close);
            return;
        } else {
            p1.ivVisibility.setImageResource(com.yunke.home.R$drawable.icon_eye_open);
            return;
        }
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.A(p1, ((com.yunke.api.studio.model.BaseComponent) p2), p3);
        return;
    }

    public final void setOnLayerActionListener(com.yunke.home.ui.liveStream.quicklive.studio.adapter.LiveLayerListAdapter$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.H(p1, p2);
    }
}
