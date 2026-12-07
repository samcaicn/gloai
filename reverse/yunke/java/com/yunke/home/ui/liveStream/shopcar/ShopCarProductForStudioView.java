package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarProductForStudioView extends androidx.constraintlayout.widget.ConstraintLayout {
    public com.yunke.home.databinding.LayoutShopCarByProductStudioBinding a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public j4.l h;
    public Integer i;
    public com.yunke.api.studio.model.ShopCarProductComponent j;
    public com.yunke.api.studio.model.ShopCarProductComponent k;
    public com.yunke.api.studio.model.ShopCarProductComponent l;
    public com.yunke.api.studio.model.ShopCarProductComponent m;
    public final kotlin.c n;

    public ShopCarProductForStudioView(android.content.Context p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, 0, 0, 0, 14, 0);
        return;
    }

    public ShopCarProductForStudioView(android.content.Context p9, android.util.AttributeSet p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, 0, 0, 12, 0);
        return;
    }

    public ShopCarProductForStudioView(android.content.Context p9, android.util.AttributeSet p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "context");
        this(p9, p10, p11, 0, 8, 0);
        return;
    }

    public ShopCarProductForStudioView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2, p3, p4, p5);
        kotlin.c v2_4 = com.yunke.home.databinding.LayoutShopCarByProductStudioBinding.inflate(x.c.f(super), super, 1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "inflate(...)");
        super.a = v2_4;
        super.g = 1;
        super.n = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView$shopCarProductAdapter$2(super));
        super.f();
        return;
    }

    public synthetic ShopCarProductForStudioView(android.content.Context p2, android.util.AttributeSet p3, int p4, int p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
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

    public static synthetic void a(com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p0, android.widget.RadioGroup p1, int p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView.h(p0, p1, p2);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView.g(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter c(com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p0)
    {
        return p0.getShopCarProductAdapter();
    }

    public static final synthetic void d(com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p0, int p1)
    {
        p0.j(p1);
        return;
    }

    private final void e(int p3)
    {
        this.getShopCarProductAdapter().clear();
        if (p3 == 2) {
            if (this.c) {
                com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter v3_8 = this.getShopCarProductAdapter();
                java.util.List v0_1 = this.j;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
                java.util.List v0_2 = v0_1.getVo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                v3_8.a(v0_2);
            }
            this.a.rbAudio.setChecked(1);
            return;
        } else {
            if (p3 == 3) {
                if (this.d) {
                    com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter v3_2 = this.getShopCarProductAdapter();
                    java.util.List v0_4 = this.k;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
                    java.util.List v0_5 = v0_4.getVo();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                    v3_2.a(v0_5);
                }
                this.a.rbLayer1.setChecked(1);
                return;
            } else {
                if (p3 == 4) {
                    if (this.e) {
                        com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter v3_4 = this.getShopCarProductAdapter();
                        java.util.List v0_8 = this.l;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
                        java.util.List v0_9 = v0_8.getVo();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
                        v3_4.a(v0_9);
                    }
                    this.a.rbLayer2.setChecked(1);
                    return;
                } else {
                    if (p3 == 5) {
                        if (this.f) {
                            com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter v3_6 = this.getShopCarProductAdapter();
                            java.util.List v0_11 = this.m;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11);
                            java.util.List v0_12 = v0_11.getVo();
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_12);
                            v3_6.a(v0_12);
                        }
                        this.a.rbLayer3.setChecked(1);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    private final void f()
    {
        android.widget.RadioGroup v0_1 = this.a.rv;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(v0_1.getContext(), 1, 0));
        int v2_0 = v0_1.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "getContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 10)));
        v0_1.setAdapter(this.getShopCarProductAdapter());
        this.a.btnSwitch.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.o(this));
        this.a.rgProductType.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.shopcar.p(this));
        return;
    }

    public static final void g(com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        p2.performHapticFeedback(1);
        p1.b = p3;
        Boolean v2_7 = p1.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "rv");
        x.c.s(v2_7, p3);
        Boolean v2_2 = p1.a.rgProductType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "rgProductType");
        x.c.s(v2_2, p3);
        if (p3) {
            Boolean v2_4;
            Boolean v2_3 = p1.i;
            if (v2_3 == null) {
                v2_4 = 0;
            } else {
                v2_4 = v2_3.intValue();
            }
            p1 = p1.e(v2_4);
        }
        void v1_1 = p1.h;
        if (v1_1 != 0) {
            v1_1.invoke(Boolean.valueOf(p3));
        }
        return;
    }

    private final com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter getShopCarProductAdapter()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.ShopCarProductComponentAdapter) this.n.getValue());
    }

    public static final void h(com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p1, android.widget.RadioGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (p3 != com.yunke.home.R$id.rb_audio) {
            if (p3 != com.yunke.home.R$id.rb_layer1) {
                if (p3 != com.yunke.home.R$id.rb_layer2) {
                    if (p3 == com.yunke.home.R$id.rb_layer3) {
                        p1.i = Integer.valueOf(5);
                        p1.e(5);
                    }
                    return;
                } else {
                    p1.i = Integer.valueOf(4);
                    p1.e(4);
                    return;
                }
            } else {
                p1.i = Integer.valueOf(3);
                p1.e(3);
                return;
            }
        } else {
            p1.i = Integer.valueOf(2);
            p1.e(2);
            return;
        }
    }

    private final void j(int p9)
    {
        com.yunke.api.studio.model.ShopCarProductComponentVO v0_2 = ((com.yunke.api.studio.model.ShopCarProductComponentVO) this.getShopCarProductAdapter().getItem(p9));
        if (v0_2 != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView$a v2_2 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getContext(...)");
            com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog v1_0 = new com.yunke.home.ui.liveStream.shopcar.UpdateShopCarIndexDialog(v2_2, v0_2.getShowProductIndex(), "", 0, 8, 0);
            v1_0.S(new com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView$a(v0_2, this, p9));
            new y1.a$a(this.getContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getByAudioMaterials()
    {
        return this.j;
    }

    public final Integer getByMaterialType()
    {
        return this.i;
    }

    public final java.util.List getList()
    {
        return this.getShopCarProductAdapter().g();
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductComponent1()
    {
        return this.k;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductComponent2()
    {
        return this.l;
    }

    public final com.yunke.api.studio.model.ShopCarProductComponent getProductComponent3()
    {
        return this.m;
    }

    public final boolean i()
    {
        return this.a.btnSwitch.isChecked();
    }

    public final void setByAudioMaterials(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.j = p1;
        return;
    }

    public final void setByMaterialType(Integer p1)
    {
        this.i = p1;
        return;
    }

    public final void setChecked(boolean p3)
    {
        this.a.btnSwitch.setCheckedNoEvent(p3);
        this.b = p3;
        android.widget.RadioGroup v0_4 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "rv");
        x.c.s(v0_4, p3);
        android.widget.RadioGroup v0_2 = this.a.rgProductType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "rgProductType");
        x.c.s(v0_2, p3);
        if (p3 != 0) {
            int v3_2;
            int v3_1 = this.i;
            if (v3_1 == 0) {
                v3_2 = 0;
            } else {
                v3_2 = v3_1.intValue();
            }
            this.e(v3_2);
        }
        return;
    }

    public final void setData(com.yunke.api.studio.model.NewShopCarRuleVO p7)
    {
        com.yunke.api.studio.model.ShopCarProductComponent v5_0;
        Integer v0_15 = Integer.valueOf(3);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "shopCarRuleVO");
        this.i = p7.getByMaterialType();
        boolean v1_33 = p7.getProductAudioComponent();
        int v2_0 = 0;
        if (!v1_33) {
            v5_0 = 0;
        } else {
            boolean v1_24;
            int v3_0 = v1_33.getComponentId();
            int v4_0 = v1_33.getComponentName();
            if (v1_33.getVo() != null) {
                com.yunke.api.studio.model.ShopCarProductComponent v5_2 = v1_33.getVo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_2);
                v1_24 = v1_33.deepCopy(v5_2);
            } else {
                v1_24 = 0;
            }
            v5_0 = new com.yunke.api.studio.model.ShopCarProductComponent(v1_24, v3_0, v4_0);
        }
        com.yunke.api.studio.model.ShopCarProductComponent v5_4;
        this.j = v5_0;
        boolean v1_26 = p7.getProductComponent1();
        if (!v1_26) {
            v5_4 = 0;
        } else {
            boolean v1_27;
            int v3_2 = v1_26.getComponentId();
            int v4_1 = v1_26.getComponentName();
            if (v1_26.getVo() != null) {
                com.yunke.api.studio.model.ShopCarProductComponent v5_6 = v1_26.getVo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_6);
                v1_27 = v1_26.deepCopy(v5_6);
            } else {
                v1_27 = 0;
            }
            v5_4 = new com.yunke.api.studio.model.ShopCarProductComponent(v1_27, v3_2, v4_1);
        }
        com.yunke.api.studio.model.ShopCarProductComponent v5_8;
        this.k = v5_4;
        boolean v1_28 = p7.getProductComponent2();
        if (!v1_28) {
            v5_8 = 0;
        } else {
            boolean v1_30;
            int v3_3 = v1_28.getComponentId();
            int v4_2 = v1_28.getComponentName();
            if (v1_28.getVo() != null) {
                com.yunke.api.studio.model.ShopCarProductComponent v5_10 = v1_28.getVo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_10);
                v1_30 = v1_28.deepCopy(v5_10);
            } else {
                v1_30 = 0;
            }
            v5_8 = new com.yunke.api.studio.model.ShopCarProductComponent(v1_30, v3_3, v4_2);
        }
        com.yunke.api.studio.model.ShopCarProductComponent v5_12;
        this.l = v5_8;
        boolean v1_31 = p7.getProductComponent3();
        if (!v1_31) {
            v5_12 = 0;
        } else {
            boolean v1_32;
            int v3_4 = v1_31.getComponentId();
            int v4_3 = v1_31.getComponentName();
            if (v1_31.getVo() != null) {
                com.yunke.api.studio.model.ShopCarProductComponent v5_14 = v1_31.getVo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_14);
                v1_32 = v1_31.deepCopy(v5_14);
            } else {
                v1_32 = 0;
            }
            v5_12 = new com.yunke.api.studio.model.ShopCarProductComponent(v1_32, v3_4, v4_3);
        }
        boolean v1_35;
        this.m = v5_12;
        boolean v1_34 = p7.getProductAudioComponent();
        if (!v1_34) {
            v1_35 = 0;
        } else {
            v1_35 = v1_34.getVo();
        }
        boolean v1_0;
        int v3_1 = 0;
        if ((v1_35) && (!v1_35.isEmpty())) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        boolean v1_3;
        this.c = (v1_0 ^ 1);
        boolean v1_2 = p7.getProductComponent1();
        if (!v1_2) {
            v1_3 = 0;
        } else {
            v1_3 = v1_2.getVo();
        }
        if ((v1_3) && (!v1_3.isEmpty())) {
            boolean v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        boolean v1_8;
        this.d = (v1_5 ^ 1);
        boolean v1_7 = p7.getProductComponent2();
        if (!v1_7) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.getVo();
        }
        if ((v1_8) && (!v1_8.isEmpty())) {
            boolean v1_10 = 0;
        } else {
            v1_10 = 1;
        }
        this.e = (v1_10 ^ 1);
        boolean v1_12 = p7.getProductComponent3();
        if (v1_12) {
            v2_0 = v1_12.getVo();
        }
        if ((v2_0 == 0) || (v2_0.isEmpty())) {
            v3_1 = 1;
        }
        this.f = (v3_1 ^ 1);
        if (p7.getByMaterialType() != null) {
            boolean v1_16 = p7.getByMaterialType();
            if ((v1_16) && ((v1_16.intValue() == 2) && (!this.c))) {
                p7.setByMaterialType(v0_15);
            }
        } else {
            if (!this.c) {
                if (!this.d) {
                    if (!this.e) {
                        p7.setByMaterialType(Integer.valueOf(5));
                    } else {
                        p7.setByMaterialType(Integer.valueOf(4));
                    }
                } else {
                    p7.setByMaterialType(v0_15);
                }
            } else {
                p7.setByMaterialType(Integer.valueOf(2));
            }
        }
        this.i = p7.getByMaterialType();
        Integer v0_8 = p7.getByMaterialType();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
        this.e(v0_8.intValue());
        this.a.btnSwitch.setCheckedNoEvent(p7.getByMaterialsOpen());
        Integer v0_13 = this.a.rv;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "rv");
        x.c.s(v0_13, p7.getByMaterialsOpen());
        android.widget.RadioGroup v6_2 = this.a.rgProductType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "rgProductType");
        x.c.s(v6_2, p7.getByMaterialsOpen());
        return;
    }

    public final void setOnSwitchChangeListener(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.h = p2;
        return;
    }

    public final void setProductComponent1(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.k = p1;
        return;
    }

    public final void setProductComponent2(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.l = p1;
        return;
    }

    public final void setProductComponent3(com.yunke.api.studio.model.ShopCarProductComponent p1)
    {
        this.m = p1;
        return;
    }
}
