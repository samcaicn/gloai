package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarForStudioFragment$setupViews$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic boolean $hasDigital;
    final synthetic com.yunke.api.studio.model.NewShopCarRuleVO $shopCarRuleVO;
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment this$0;

    public ShopCarForStudioFragment$setupViews$5(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p1, boolean p2, com.yunke.api.studio.model.NewShopCarRuleVO p3)
    {
        this.this$0 = p1;
        this.$hasDigital = p2;
        this.$shopCarRuleVO = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "it");
        if (((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.i()) {
            int v6_19 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getList();
            if (!v6_19.isEmpty()) {
                int v6_22 = v6_19.iterator();
                while (v6_22.hasNext()) {
                    boolean v3_5 = v6_22.next();
                    int v4_2 = ((com.yunke.api.studio.model.ShopCarProductComponentVO) v3_5).getShowProductIndex();
                    if ((v4_2 != 0) && (v4_2.length() > 0)) {
                    }
                    if (v3_5) {
                        if (((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).keywordView.g()) {
                            int v6_49 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).keywordView.getList();
                            if (!v6_49.isEmpty()) {
                                int v6_50 = v6_49.iterator();
                                while (v6_50.hasNext()) {
                                    boolean v3_9 = v6_50.next();
                                    if (((com.yunke.api.studio.model.ShopCarKeywordVO) v3_9).getShowProductIndex().length() > 0) {
                                    }
                                    if (v3_9) {
                                        if ((!((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).timeView.j()) || (com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.E(this.this$0, ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).timeView.getList()))) {
                                            if ((!this.$hasDigital) || ((!((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.i()) || (!((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.getBindings().isEmpty()))) {
                                                String v0_41;
                                                this.$shopCarRuleVO.setByMaterialsOpen(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.i());
                                                this.$shopCarRuleVO.setByMaterialType(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getByMaterialType());
                                                this.$shopCarRuleVO.setProductAudioComponent(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getByAudioMaterials());
                                                this.$shopCarRuleVO.setProductComponent1(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getProductComponent1());
                                                this.$shopCarRuleVO.setProductComponent2(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getProductComponent2());
                                                this.$shopCarRuleVO.setProductComponent3(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getProductComponent3());
                                                int v6_17 = this.$shopCarRuleVO;
                                                String v0_35 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getByMaterialType();
                                                if ((v0_35 == null) || (v0_35.intValue() != 2)) {
                                                    if ((v0_35 == null) || (v0_35.intValue() != 3)) {
                                                        if ((v0_35 == null) || (v0_35.intValue() != 4)) {
                                                            if ((v0_35 == null) || (v0_35.intValue() != 5)) {
                                                                v0_41 = 0;
                                                            } else {
                                                                String v0_57 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getProductComponent3();
                                                                if (v0_57 == null) {
                                                                } else {
                                                                    v0_41 = v0_57.getComponentId();
                                                                }
                                                            }
                                                        } else {
                                                            String v0_51 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getProductComponent2();
                                                            if (v0_51 == null) {
                                                            } else {
                                                                v0_41 = v0_51.getComponentId();
                                                            }
                                                        }
                                                    } else {
                                                        String v0_46 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getProductComponent1();
                                                        if (v0_46 == null) {
                                                        } else {
                                                            v0_41 = v0_46.getComponentId();
                                                        }
                                                    }
                                                } else {
                                                    String v0_40 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).productView.getByAudioMaterials();
                                                    if (v0_40 == null) {
                                                    } else {
                                                        v0_41 = v0_40.getComponentId();
                                                    }
                                                }
                                                v6_17.setComponentId(v0_41);
                                                this.$shopCarRuleVO.setByKeywordOpen(0);
                                                this.$shopCarRuleVO.setByKeywords(0);
                                                this.$shopCarRuleVO.setByTimeOpen(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).timeView.j());
                                                this.$shopCarRuleVO.setByTime(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).timeView.getList());
                                                if (this.$hasDigital) {
                                                    this.$shopCarRuleVO.setByDigitalGoodsOpen(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.i());
                                                    int v1_20 = this.$shopCarRuleVO;
                                                    int v6_33 = kotlin.collections.CollectionsKt___CollectionsKt.H0(((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.this$0.getVb()).digitalGoodsView.getBindings());
                                                    if (v6_33.isEmpty()) {
                                                        v6_33 = 0;
                                                    }
                                                    v1_20.setDigitalGoodsBindings(v6_33);
                                                }
                                                com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                                                return;
                                            } else {
                                                com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment v5_3 = this.this$0.requireContext();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
                                                com.android.lib.base.utils.l.a.d(v5_3, "请关联数字人剧本商品");
                                                return;
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                v3_9 = 0;
                            }
                            com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment v5_5 = this.this$0.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v5_5, "请设置讲解的商品顺序");
                            return;
                        }
                    }
                }
                v3_5 = 0;
            }
            com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment v5_7 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v5_7, "请设置讲解的商品顺序");
            return;
        }
    }
}
