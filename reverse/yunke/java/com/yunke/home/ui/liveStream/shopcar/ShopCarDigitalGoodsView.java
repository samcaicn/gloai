package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarDigitalGoodsView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding a;
    public j4.a b;
    public j4.l c;
    public final kotlin.c d;

    public ShopCarDigitalGoodsView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public ShopCarDigitalGoodsView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public ShopCarDigitalGoodsView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public ShopCarDigitalGoodsView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        kotlin.c v2_4 = com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "inflate(...)");
        super.a = v2_4;
        super.d = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$adapter$2(super));
        super.g();
        return;
    }

    public synthetic ShopCarDigitalGoodsView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView.h(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter b(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p0)
    {
        return p0.getAdapter();
    }

    public static final synthetic j4.a c(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p0)
    {
        return p0.b;
    }

    public static final synthetic void d(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p0, com.yunke.api.rpa.model.DigitalGoodsBinding p1)
    {
        p0.n(p1);
        return;
    }

    private final void g()
    {
        String v0_1 = this.a.rv;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_1.getContext(), 1, 0));
        long v2_0 = v0_1.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        v0_1.setAdapter(this.getAdapter());
        this.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.f(this));
        android.widget.FrameLayout v1_5 = this.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "clAdd");
        x.c.n(v1_5, 0, new com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$initViews$3(this), 1, 0);
        return;
    }

    private final com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter getAdapter()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter) this.d.getValue());
    }

    public static final void h(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.f(p3);
        j4.l v1_1 = p1.c;
        if (v1_1 != null) {
            v1_1.invoke(Boolean.valueOf(p3));
        }
        return;
    }

    public final void e(com.yunke.api.rpa.model.DigitalGoodsBinding p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "binding");
        String v0_3 = this.getBindings();
        if ((v0_3 == null) || (!v0_3.isEmpty())) {
            String v0_1 = v0_3.iterator();
            while (v0_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.rpa.model.DigitalGoodsBinding) v0_1.next()).getGoodsId(), p5.getGoodsId())) {
                    android.content.Context v4_1 = this.getContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getContext(...)");
                    com.android.lib.base.utils.l.a.d(v4_1, "该商品已绑定");
                    return;
                }
            }
        }
        if (p5.getProductIndex().length() > 0) {
            String v0_6 = this.getBindings();
            if ((v0_6 == null) || (!v0_6.isEmpty())) {
                String v0_7 = v0_6.iterator();
                while (v0_7.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.rpa.model.DigitalGoodsBinding) v0_7.next()).getProductIndex(), p5.getProductIndex())) {
                        android.content.Context v4_2 = this.getContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "getContext(...)");
                        com.android.lib.base.utils.l.a.d(v4_2, "该商品序号已被使用");
                        return;
                    }
                }
            }
        }
        this.getAdapter().add(p5);
        return;
    }

    public final void f(boolean p3)
    {
        String v0_1 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "rv");
        x.c.s(v0_1, p3);
        android.widget.FrameLayout v2_2 = this.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "clAdd");
        x.c.s(v2_2, p3);
        return;
    }

    public final java.util.List getBindings()
    {
        return this.getAdapter().g();
    }

    public final boolean i()
    {
        return this.a.btnSwitch.isChecked();
    }

    public final void j()
    {
        this.getAdapter().notifyDataSetChanged();
        return;
    }

    public final void k(boolean p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        this.a.btnSwitch.setCheckedNoEvent(p2);
        this.f(p2);
        this.getAdapter().l(p3);
        return;
    }

    public final void l(j4.l p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "onSave");
        String v0_3 = this.getBindings();
        com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$showIndexDialogForNewItem$1 v1_3 = new java.util.ArrayList(kotlin.collections.p.t(v0_3, 10));
        String v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            v1_3.add(((com.yunke.api.rpa.model.DigitalGoodsBinding) v0_1.next()).getProductIndex());
        }
        this.m("", kotlin.collections.CollectionsKt___CollectionsKt.k0(v1_3, "，", 0, 0, 0, 0, 0, 62, 0), new com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$showIndexDialogForNewItem$1(p11));
        return;
    }

    public final void m(String p4, String p5, j4.l p6)
    {
        android.content.Context v1 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "getContext(...)");
        com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog v0_1 = new com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog(v1, p4, p5, 0);
        v0_1.S(new com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$a(this, p6));
        new y1.a$a(this.getContext()).p(Boolean.TRUE).h(int v2_1).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void n(com.yunke.api.rpa.model.DigitalGoodsBinding p14)
    {
        String v0_0 = this.getBindings();
        String v1_2 = new java.util.ArrayList();
        String v0_5 = v0_0.iterator();
        while (v0_5.hasNext()) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$showUpdateIndexDialog$1 v2_3 = v0_5.next();
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.rpa.model.DigitalGoodsBinding) v2_3).getGoodsId(), p14.getGoodsId())) {
                v1_2.add(v2_3);
            }
        }
        java.util.ArrayList v4_0 = new java.util.ArrayList(kotlin.collections.p.t(v1_2, 10));
        String v0_3 = v1_2.size();
        com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$showUpdateIndexDialog$1 v2_0 = 0;
        while (v2_0 < v0_3) {
            String v3_0 = v1_2.get(v2_0);
            v2_0++;
            v4_0.add(((com.yunke.api.rpa.model.DigitalGoodsBinding) v3_0).getProductIndex());
        }
        this.m(p14.getProductIndex(), kotlin.collections.CollectionsKt___CollectionsKt.k0(v4_0, "，", 0, 0, 0, 0, 0, 62, 0), new com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView$showUpdateIndexDialog$1(p14, this));
        return;
    }

    public final void setChecked(boolean p2)
    {
        this.a.btnSwitch.setCheckedNoEvent(p2);
        this.f(p2);
        return;
    }

    public final void setOnAddClickListener(j4.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.b = p2;
        return;
    }

    public final void setOnSwitchChangeListener(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.c = p2;
        return;
    }
}
