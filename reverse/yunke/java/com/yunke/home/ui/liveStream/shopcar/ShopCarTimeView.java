package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarTimeView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.LayoutShopCarByKeywordBinding a;
    public boolean b;
    public j4.l c;
    public final kotlin.c d;

    public ShopCarTimeView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public ShopCarTimeView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public ShopCarTimeView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public ShopCarTimeView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        kotlin.c v2_4 = com.yunke.home.databinding.LayoutShopCarByKeywordBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "inflate(...)");
        super.a = v2_4;
        super.d = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$shopCarTimeAdapter$2(super));
        super.g();
        return;
    }

    public synthetic ShopCarTimeView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView.h(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView.i(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter c(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p0)
    {
        return p0.getShopCarTimeAdapter();
    }

    public static final synthetic boolean d(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p0, long p1, long p3, int p5)
    {
        return p0.k(p1, p3, p5);
    }

    public static final synthetic void e(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p0, int p1)
    {
        p0.m(p1);
        return;
    }

    public static final synthetic void f(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p0, int p1)
    {
        p0.n(p1);
        return;
    }

    private final void g()
    {
        this.a.tvTitle.setText(w.d.d(com.yunke.home.R$string.home_shop_car_rule_3));
        this.a.tvDesc.setText(w.d.d(com.yunke.home.R$string.home_shop_car_rule_3_tip));
        android.widget.FrameLayout v0_3 = this.a.rv;
        v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_3.getContext(), 1, 0));
        int v2_1 = v0_3.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getContext(...)");
        v0_3.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_1, 10)));
        v0_3.setAdapter(this.getShopCarTimeAdapter());
        this.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.v(this));
        this.a.clAdd.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.w(this));
        return;
    }

    private final com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter getShopCarTimeAdapter()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter) this.d.getValue());
    }

    public static final void h(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p1, android.widget.CompoundButton p2, boolean p3)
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
        j4.l v1_1 = p1.c;
        if (v1_1 != null) {
            v1_1.invoke(Boolean.valueOf(p3));
        }
        return;
    }

    public static final void i(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p8, android.view.View p9)
    {
        long v0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        com.yunke.api.studio.model.ShopCarTimeVO v9_4 = ((com.yunke.api.studio.model.ShopCarTimeVO) kotlin.collections.CollectionsKt___CollectionsKt.n0(p8.getShopCarTimeAdapter().g()));
        if (v9_4 == null) {
            v0 = 0;
        } else {
            v0 = v9_4.getEndTime();
        }
        p8.getShopCarTimeAdapter().add(new com.yunke.api.studio.model.ShopCarTimeVO("", v0, 0));
        return;
    }

    private final void n(int p9)
    {
        com.yunke.api.studio.model.ShopCarTimeVO v0_2 = ((com.yunke.api.studio.model.ShopCarTimeVO) this.getShopCarTimeAdapter().getItem(p9));
        if (v0_2 != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$b v2_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getContext(...)");
            com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog v1_0 = new com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog(v2_2, v0_2.getShowIndex(), "", 0, 8, 0);
            v1_0.S(new com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$b(v0_2, this, p9));
            new y1.a$a(this.getContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public final java.util.List getList()
    {
        return this.getShopCarTimeAdapter().g();
    }

    public final boolean j()
    {
        return this.a.btnSwitch.isChecked();
    }

    public final boolean k(long p10, long p12, int p14)
    {
        if (p10 < p12) {
            if ((p12 - p10) >= 15) {
                int v0_1 = this.getShopCarTimeAdapter().g();
                int v3_1 = new java.util.ArrayList();
                int v0_2 = v0_1.iterator();
                long v4_0 = 0;
                while (v0_2.hasNext()) {
                    long v5_9 = v0_2.next();
                    Long v6_2 = (v4_0 + 1);
                    if (v4_0 < 0) {
                        kotlin.collections.o.s();
                    }
                    if (v4_0 != p14) {
                        v3_1.add(v5_9);
                    }
                    v4_0 = v6_2;
                }
                java.util.ArrayList v14_2 = new java.util.ArrayList(kotlin.collections.p.t(v3_1, 10));
                int v0_5 = v3_1.size();
                long v4_1 = 0;
                while (v4_1 < v0_5) {
                    long v5_5 = v3_1.get(v4_1);
                    v4_1++;
                    long v5_6 = ((com.yunke.api.studio.model.ShopCarTimeVO) v5_5);
                    v14_2.add(kotlin.f.a(Long.valueOf(v5_6.getStartTime()), Long.valueOf(v5_6.getEndTime())));
                }
                if (!v14_2.isEmpty()) {
                    int v0_7 = v14_2.size();
                    int v3_2 = 0;
                    while (v3_2 < v0_7) {
                        long v4_2 = v14_2.get(v3_2);
                        v3_2++;
                        long v4_3 = ((kotlin.Pair) v4_2);
                        long v5_3 = ((Number) v4_3.component1()).longValue();
                        if ((p10 < ((Number) v4_3.component2()).longValue()) && (v5_3 < p12)) {
                            android.content.Context v9_1 = this.getContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getContext(...)");
                            com.android.lib.base.utils.l.a.d(v9_1, "该时段与已存在的时段重叠，请重新选择");
                            return 0;
                        }
                    }
                }
                return 1;
            } else {
                android.content.Context v9_3 = this.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "getContext(...)");
                com.android.lib.base.utils.l.a.d(v9_3, "起始和结束时间至少相差15秒");
                return 0;
            }
        } else {
            android.content.Context v9_4 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v9_4, "结束时间需大于开始时间");
            return 0;
        }
    }

    public final void l(boolean p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "list");
        this.a.btnSwitch.setCheckedNoEvent(p3);
        android.widget.FrameLayout v0_6 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "rv");
        x.c.s(v0_6, p3);
        android.widget.FrameLayout v0_2 = this.a.clAdd;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "clAdd");
        x.c.s(v0_2, p3);
        this.getShopCarTimeAdapter().clear();
        if (!p4.isEmpty()) {
            this.getShopCarTimeAdapter().a(p4);
        }
        return;
    }

    public final void m(int p11)
    {
        com.yunke.api.studio.model.ShopCarTimeVO v0_2 = ((com.yunke.api.studio.model.ShopCarTimeVO) this.getShopCarTimeAdapter().getItem(p11));
        if (v0_2 != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$a v1_6 = this.getShopCarTimeAdapter().g();
            int v2_1 = new java.util.ArrayList();
            com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$a v1_0 = v1_6.iterator();
            int v3 = 0;
            Long v4_0 = 0;
            while (v1_0.hasNext()) {
                int v5_2 = v1_0.next();
                com.yunke.home.ui.liveStream.shopcar.SetTimeDialog v6_8 = (v4_0 + 1);
                if (v4_0 < null) {
                    kotlin.collections.o.s();
                }
                if (v4_0 != p11) {
                    v2_1.add(v5_2);
                }
                v4_0 = v6_8;
            }
            com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$a v1_2 = new java.util.ArrayList(kotlin.collections.p.t(v2_1, 10));
            Long v4_3 = v2_1.size();
            int v5_1 = 0;
            while (v5_1 < v4_3) {
                com.yunke.home.ui.liveStream.shopcar.SetTimeDialog v6_4 = v2_1.get(v5_1);
                v5_1++;
                com.yunke.home.ui.liveStream.shopcar.SetTimeDialog v6_5 = ((com.yunke.api.studio.model.ShopCarTimeVO) v6_4);
                v1_2.add(kotlin.f.a(Long.valueOf(v6_5.getStartTime()), Long.valueOf(v6_5.getEndTime())));
            }
            int v2_3;
            Long v4_4 = v0_2.getStartTime();
            if (v0_2.getEndTime() <= 0) {
                v2_3 = 0;
            } else {
                v2_3 = Long.valueOf(v0_2.getEndTime());
            }
            android.content.Context v7_0 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "getContext(...)");
            com.yunke.home.ui.liveStream.shopcar.SetTimeDialog v6_3 = new com.yunke.home.ui.liveStream.shopcar.SetTimeDialog(v7_0, v1_2, Long.valueOf(v4_4), v2_3);
            v6_3.U(new com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView$a(this, p11, v0_2));
            new y1.a$a(this.getContext()).p(Boolean.TRUE).h(v3).o(v3).k(v3).d(v6_3).J();
            return;
        } else {
            return;
        }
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
        this.c = p2;
        return;
    }
}
