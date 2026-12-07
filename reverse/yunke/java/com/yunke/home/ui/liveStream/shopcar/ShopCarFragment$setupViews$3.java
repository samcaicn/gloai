package com.yunke.home.ui.liveStream.shopcar;
final class ShopCarFragment$setupViews$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.vo.ShopCarRuleVO $shopCarRuleVO;
    final synthetic com.yunke.home.ui.liveStream.shopcar.ShopCarFragment this$0;

    public ShopCarFragment$setupViews$3(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p1, com.yunke.home.model.vo.ShopCarRuleVO p2)
    {
        this.this$0 = p1;
        this.$shopCarRuleVO = p2;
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
        if (((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.i()) {
            int v6_16 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.getList();
            if (!v6_16.isEmpty()) {
                int v6_18 = v6_16.iterator();
                while (v6_18.hasNext()) {
                    int v3_2 = v6_18.next();
                    int v4_2 = ((com.yunke.home.model.vo.ShopCarProductVO) v3_2).getShowProductIndex();
                    if ((v4_2 != 0) && (v4_2.length() > 0)) {
                    }
                    if (v3_2 != 0) {
                        if (((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).keywordView.g()) {
                            int v6_30 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).keywordView.getList();
                            if (!v6_30.isEmpty()) {
                                int v6_31 = v6_30.iterator();
                                while (v6_31.hasNext()) {
                                    int v3_5 = v6_31.next();
                                    if (((com.yunke.api.studio.model.ShopCarKeywordVO) v3_5).getShowProductIndex().length() > 0) {
                                    }
                                    if (v3_5 != 0) {
                                        if ((!((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).timeView.j()) || (com.yunke.home.ui.liveStream.shopcar.ShopCarFragment.C(this.this$0, ((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).timeView.getList()))) {
                                            this.$shopCarRuleVO.setByMaterialsOpen(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.i());
                                            this.$shopCarRuleVO.setByMaterialType(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.getByMaterialType());
                                            this.$shopCarRuleVO.setByAudioMaterials(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.getByAudioMaterials());
                                            this.$shopCarRuleVO.setByFrontMaterials(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.getByFrontMaterials());
                                            this.$shopCarRuleVO.setByBackMaterials(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).productView.getByBackMaterials());
                                            this.$shopCarRuleVO.setByKeywordOpen(0);
                                            this.$shopCarRuleVO.setByKeywords(0);
                                            this.$shopCarRuleVO.setByTimeOpen(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).timeView.j());
                                            this.$shopCarRuleVO.setByTime(((com.yunke.home.databinding.FragmentShopCarBinding) this.this$0.getVb()).timeView.getList());
                                            com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                v3_5 = 0;
                            }
                            com.yunke.home.ui.liveStream.shopcar.ShopCarFragment v5_3 = this.this$0.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v5_3, "请设置讲解的商品顺序");
                            return;
                        }
                    }
                }
                v3_2 = 0;
            }
            com.yunke.home.ui.liveStream.shopcar.ShopCarFragment v5_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v5_5, "请设置讲解的商品顺序");
            return;
        }
    }
}
