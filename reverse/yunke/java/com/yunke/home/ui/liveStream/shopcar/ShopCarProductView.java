package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarProductView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.LayoutShopCarByProductBinding a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer g;
    public java.util.List h;
    public java.util.List i;
    public java.util.List j;
    public final kotlin.c k;

    public ShopCarProductView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public ShopCarProductView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public ShopCarProductView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public ShopCarProductView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        kotlin.c v2_4 = com.yunke.home.databinding.LayoutShopCarByProductBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "inflate(...)");
        super.a = v2_4;
        super.f = 1;
        super.k = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarProductView$shopCarProductAdapter$2(super));
        super.f();
        return;
    }

    public synthetic ShopCarProductView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductView.g(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductView.h(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarProductAdapter c(com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p0)
    {
        return p0.getShopCarProductAdapter();
    }

    public static final synthetic void d(com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p0, int p1)
    {
        p0.j(p1);
        return;
    }

    private final void e(int p3)
    {
        this.getShopCarProductAdapter().clear();
        if (p3 == null) {
            if (this.e) {
                android.widget.RadioButton v3_18 = this.getShopCarProductAdapter();
                java.util.List v1_2 = this.j;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
                v3_18.a(v1_2);
                this.a.rbBack.setChecked(1);
            }
        } else {
            if (p3 == 1) {
                if (this.d) {
                    android.widget.RadioButton v3_4 = this.getShopCarProductAdapter();
                    java.util.List v1_0 = this.i;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                    v3_4.a(v1_0);
                    this.a.rbFront.setChecked(1);
                }
            } else {
                if (this.c) {
                    android.widget.RadioButton v3_8 = this.getShopCarProductAdapter();
                    java.util.List v1_1 = this.h;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                    v3_8.a(v1_1);
                    this.a.rbAudio.setChecked(1);
                }
            }
        }
        android.widget.RadioButton v3_12 = this.a.rbAudio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_12, "rbAudio");
        x.c.s(v3_12, this.c);
        android.widget.RadioButton v3_14 = this.a.rbBack;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "rbBack");
        x.c.s(v3_14, this.e);
        android.widget.RadioButton v3_16 = this.a.rbFront;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "rbFront");
        x.c.s(v3_16, this.d);
        return;
    }

    private final void f()
    {
        android.widget.RadioGroup v0_1 = this.a.rv;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_1.getContext(), 1, 0));
        int v2_0 = v0_1.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        v0_1.setAdapter(this.getShopCarProductAdapter());
        this.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.q(this));
        this.a.rgProductType.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.r(this));
        return;
    }

    public static final void g(com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p3, android.widget.CompoundButton p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        int v0_2 = 1;
        p4.performHapticFeedback(1);
        p3.b = p5;
        Integer v4_5 = p3.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "rv");
        x.c.s(v4_5, p5);
        Integer v4_2 = p3.a.rgProductType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "rgProductType");
        int v1_1 = 0;
        if ((!p5) || (p3.f)) {
            v0_2 = 0;
        }
        x.c.s(v4_2, v0_2);
        if (p5) {
            Integer v4_3 = p3.g;
            if (v4_3 != null) {
                v1_1 = v4_3.intValue();
            }
            p3.e(v1_1);
        }
        return;
    }

    private final com.yunke.home.ui.liveStream.shopcar.ShopCarProductAdapter getShopCarProductAdapter()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.ShopCarProductAdapter) this.k.getValue());
    }

    public static final void h(com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p1, android.widget.RadioGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (p3 != com.yunke.home.R$id.rb_audio) {
            if (p3 != com.yunke.home.R$id.rb_front) {
                if (p3 == com.yunke.home.R$id.rb_back) {
                    p1.g = Integer.valueOf(0);
                    p1.e(0);
                }
                return;
            } else {
                p1.g = Integer.valueOf(1);
                p1.e(1);
                return;
            }
        } else {
            p1.g = Integer.valueOf(2);
            p1.e(2);
            return;
        }
    }

    private final void j(int p9)
    {
        com.yunke.home.model.vo.ShopCarProductVO v0_2 = ((com.yunke.home.model.vo.ShopCarProductVO) this.getShopCarProductAdapter().getItem(p9));
        if (v0_2 != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarProductView$a v2_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getContext(...)");
            com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog v1_0 = new com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog(v2_2, v0_2.getShowProductIndex(), "", 0, 8, 0);
            v1_0.S(new com.yunke.home.ui.liveStream.shopcar.ShopCarProductView$a(v0_2, this, p9));
            new y1.a$a(this.getContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public final java.util.List getByAudioMaterials()
    {
        return this.h;
    }

    public final java.util.List getByBackMaterials()
    {
        return this.j;
    }

    public final java.util.List getByFrontMaterials()
    {
        return this.i;
    }

    public final Integer getByMaterialType()
    {
        return this.g;
    }

    public final java.util.List getList()
    {
        return this.getShopCarProductAdapter().g();
    }

    public final boolean i()
    {
        return this.a.btnSwitch.isChecked();
    }

    public final void setByAudioMaterials(java.util.List p1)
    {
        this.h = p1;
        return;
    }

    public final void setByBackMaterials(java.util.List p1)
    {
        this.j = p1;
        return;
    }

    public final void setByFrontMaterials(java.util.List p1)
    {
        this.i = p1;
        return;
    }

    public final void setByMaterialType(Integer p1)
    {
        this.g = p1;
        return;
    }

    public final void setData(com.yunke.home.model.vo.ShopCarRuleVO p7)
    {
        boolean v4_7;
        int v0 = 0;
        android.widget.RadioGroup v1_15 = Integer.valueOf(0);
        String v3_8 = Integer.valueOf(1);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "shopCarRuleVO");
        this.g = p7.getByMaterialType();
        boolean v4_2 = p7.getByAudioMaterials();
        int v5_0 = 0;
        if (!v4_2) {
            v4_7 = 0;
        } else {
            v4_7 = p7.deepCopy(v4_2);
        }
        boolean v4_9;
        this.h = v4_7;
        boolean v4_8 = p7.getByBackMaterials();
        if (!v4_8) {
            v4_9 = 0;
        } else {
            v4_9 = p7.deepCopy(v4_8);
        }
        this.j = v4_9;
        boolean v4_10 = p7.getByFrontMaterials();
        if (v4_10) {
            v5_0 = p7.deepCopy(v4_10);
        }
        boolean v4_13;
        this.i = v5_0;
        boolean v4_11 = p7.getByAudioMaterials();
        if ((v4_11) && (!v4_11.isEmpty())) {
            v4_13 = 0;
        } else {
            v4_13 = 1;
        }
        boolean v4_17;
        this.c = (v4_13 ^ 1);
        boolean v4_15 = p7.getByFrontMaterials();
        if ((v4_15) && (!v4_15.isEmpty())) {
            v4_17 = 0;
        } else {
            v4_17 = 1;
        }
        boolean v4_21;
        this.d = (v4_17 ^ 1);
        boolean v4_19 = p7.getByBackMaterials();
        if ((v4_19) && (!v4_19.isEmpty())) {
            v4_21 = 0;
        } else {
            v4_21 = 1;
        }
        this.e = (v4_21 ^ 1);
        if (p7.getByMaterialType() != null) {
            boolean v4_25 = p7.getByMaterialType();
            if ((v4_25) && ((v4_25.intValue() == 2) && (!this.c))) {
                p7.setByMaterialType(v3_8);
            }
            String v3_9 = p7.getByMaterialType();
            if ((v3_9 != null) && ((v3_9.intValue() == 1) && (!this.d))) {
                p7.setByMaterialType(v1_15);
            }
        } else {
            if (!this.c) {
                if (!this.d) {
                    p7.setByMaterialType(v1_15);
                } else {
                    p7.setByMaterialType(v3_8);
                }
            } else {
                p7.setByMaterialType(Integer.valueOf(2));
            }
        }
        if (p7.getLiveType() == com.yunke.api.live.model.LiveType.LIVE_MIX) {
            this.a.rbBack.setText("视频");
        }
        String v3_3;
        this.g = p7.getByMaterialType();
        android.widget.RadioGroup v1_4 = kotlin.collections.o.m(new Boolean[] {Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e)}));
        if ((v1_4 == null) || (!v1_4.isEmpty())) {
            android.widget.RadioGroup v1_5 = v1_4.iterator();
            v3_3 = 0;
            while (v1_5.hasNext()) {
                if (((Boolean) v1_5.next()).booleanValue()) {
                    v3_3++;
                    if (v3_3 < null) {
                        kotlin.collections.o.r();
                    }
                }
            }
        } else {
            v3_3 = 0;
        }
        android.widget.RadioGroup v1_6;
        if (v3_3 != 1) {
            v1_6 = 0;
        } else {
            v1_6 = 1;
        }
        this.f = v1_6;
        android.widget.RadioGroup v1_7 = p7.getByMaterialType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
        this.e(v1_7.intValue());
        this.a.btnSwitch.setCheckedNoEvent(p7.getByMaterialsOpen());
        android.widget.RadioGroup v1_12 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_12, "rv");
        x.c.s(v1_12, p7.getByMaterialsOpen());
        android.widget.RadioGroup v1_14 = this.a.rgProductType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "rgProductType");
        if ((p7.getByMaterialsOpen()) && (!this.f)) {
            v0 = 1;
        }
        x.c.s(v1_14, v0);
        return;
    }
}
