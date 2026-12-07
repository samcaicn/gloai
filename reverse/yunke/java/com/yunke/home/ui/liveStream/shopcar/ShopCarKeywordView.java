package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarKeywordView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.LayoutShopCarByKeywordBinding a;
    public boolean b;
    public com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$a c;
    public j4.l d;
    public final kotlin.c e;

    public ShopCarKeywordView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public ShopCarKeywordView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public ShopCarKeywordView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public ShopCarKeywordView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        kotlin.c v2_4 = com.yunke.home.databinding.LayoutShopCarByKeywordBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "inflate(...)");
        super.a = v2_4;
        super.e = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$shopCarKeywordAdapter$2(super));
        super.e();
        return;
    }

    public synthetic ShopCarKeywordView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView.f(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$a b(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter c(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p0)
    {
        return p0.getShopCarKeywordAdapter();
    }

    public static final synthetic void d(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p0, int p1)
    {
        p0.j(p1);
        return;
    }

    private final void e()
    {
        String v0_1 = this.a.rv;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_1.getContext(), 1, 0));
        long v2_0 = v0_1.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        v0_1.setAdapter(this.getShopCarKeywordAdapter());
        this.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.l(this));
        android.widget.FrameLayout v1_5 = this.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "clAdd");
        x.c.n(v1_5, 0, new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$initViews$3(this), 1, 0);
        return;
    }

    public static final void f(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.b = p3;
        Boolean v2_5 = p1.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "rv");
        x.c.s(v2_5, p3);
        Boolean v2_2 = p1.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "clAdd");
        x.c.s(v2_2, p3);
        j4.l v1_1 = p1.d;
        if (v1_1 != null) {
            v1_1.invoke(Boolean.valueOf(p3));
        }
        return;
    }

    private final com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter getShopCarKeywordAdapter()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter) this.e.getValue());
    }

    public final boolean g()
    {
        return this.a.btnSwitch.isChecked();
    }

    public final java.util.List getList()
    {
        return this.getShopCarKeywordAdapter().g();
    }

    public final void h(com.yunke.api.studio.model.ShopCarKeywordVO p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "shopCarKeywordVO");
        this.getShopCarKeywordAdapter().i(p2);
        return;
    }

    public final void i(boolean p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        this.a.btnSwitch.setCheckedNoEvent(p3);
        android.widget.FrameLayout v0_6 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "rv");
        x.c.s(v0_6, p3);
        android.widget.FrameLayout v0_2 = this.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "clAdd");
        x.c.s(v0_2, p3);
        this.getShopCarKeywordAdapter().clear();
        if (!p4.isEmpty()) {
            this.getShopCarKeywordAdapter().a(p4);
        }
        return;
    }

    public final void j(int p9)
    {
        com.yunke.api.studio.model.ShopCarKeywordVO v0_2 = ((com.yunke.api.studio.model.ShopCarKeywordVO) this.getShopCarKeywordAdapter().getItem(p9));
        if (v0_2 != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$b v2_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getContext(...)");
            com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog v1_0 = new com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog(v2_2, v0_2.getShowProductIndex(), "", 0, 8, 0);
            v1_0.S(new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$b(v0_2, this, p9));
            new y1.a$a(this.getContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public final void setAddKeywordListener(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "addKeywordListener");
        this.c = p2;
        return;
    }

    public final void setChecked(boolean p3)
    {
        this.a.btnSwitch.setCheckedNoEvent(p3);
        this.b = p3;
        String v0_4 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "rv");
        x.c.s(v0_4, p3);
        android.widget.FrameLayout v2_1 = this.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "clAdd");
        x.c.s(v2_1, p3);
        return;
    }

    public final void setOnSwitchChangeListener(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.d = p2;
        return;
    }
}
