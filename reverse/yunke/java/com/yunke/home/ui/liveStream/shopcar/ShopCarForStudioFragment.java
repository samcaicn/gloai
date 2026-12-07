package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarForStudioFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog c;
    public kotlin.Pair d;
    public com.yunke.api.studio.model.ShopCarKeywordVO e;
    public androidx.activity.result.ActivityResultLauncher f;

    static ShopCarForStudioFragment()
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.Companion = new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$Companion(0);
        return;
    }

    public ShopCarForStudioFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$activityViewModels$default$3(this));
        kotlin.c v0_4 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$viewModels$default$3(v0_4), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$viewModels$default$4(0, v0_4), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$special$$inlined$viewModels$default$5(this, v0_4));
        return;
    }

    public static final synthetic com.yunke.api.studio.model.ShopCarKeywordVO A(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0)
    {
        return p0.e;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher B(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog C(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel D(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0)
    {
        return p0.J();
    }

    public static final synthetic boolean E(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0, java.util.List p1)
    {
        return p0.L(p1);
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0, com.yunke.api.studio.model.ShopCarKeywordVO p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0, kotlin.Pair p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0)
    {
        p0.P();
        return;
    }

    private final com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel J()
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel) this.b.getValue());
    }

    public static final void M(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            com.yunke.home.model.response.HBOpenGoodsItem v3_1 = com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseActivity.Companion.getResultGoods(p3.getData());
            if (v3_1 != null) {
                p2.K(v3_1);
            }
        }
        return;
    }

    private final void O()
    {
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$b(this));
        com.yunke.api.studio.model.NewShopCarRuleVO v0_1 = this.I().K();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1);
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).productView.setData(v0_1);
        int v1_5 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).keywordView;
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView v2_15 = v0_1.getByKeywordOpen();
        androidx.constraintlayout.widget.ConstraintLayout v3_3 = v0_1.getByKeywords();
        if (v3_3 == null) {
            v3_3 = kotlin.collections.o.j();
        }
        v1_5.i(v2_15, v3_3);
        int v1_8 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).timeView;
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView v2_16 = v0_1.getByTimeOpen();
        androidx.constraintlayout.widget.ConstraintLayout v3_4 = v0_1.getByTime();
        if (v3_4 == null) {
            v3_4 = kotlin.collections.o.j();
        }
        int v1_13;
        v1_8.l(v2_16, v3_4);
        int v1_10 = this.getArguments();
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView v2_17 = 1;
        if ((v1_10 == 0) || (v1_10.getBoolean("has_digital_person") != 1)) {
            v1_13 = 0;
        } else {
            v1_13 = 1;
        }
        com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView v4_4 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).digitalGoodsView;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "digitalGoodsView");
        x.c.s(v4_4, v1_13);
        if (v1_13 != 0) {
            if (!v0_1.getByDigitalGoodsOpen()) {
                com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView v4_6 = v0_1.getDigitalGoodsBindings();
                if ((v4_6 == null) || (v4_6.isEmpty())) {
                    v2_17 = 0;
                }
            }
            java.util.List v5_3;
            com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView v4_10 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).digitalGoodsView;
            java.util.List v5_1 = v0_1.getDigitalGoodsBindings();
            if (v5_1 == null) {
                v5_3 = new java.util.ArrayList();
            } else {
                java.util.ArrayList v6_3 = new java.util.ArrayList(kotlin.collections.p.t(v5_1, 10));
                java.util.List v5_2 = v5_1.iterator();
                while (v5_2.hasNext()) {
                    v6_3.add(com.yunke.api.rpa.model.DigitalGoodsBinding.copy$default(((com.yunke.api.rpa.model.DigitalGoodsBinding) v5_2.next()), 0, 0, 0, 0, 15, 0));
                }
                v5_3 = kotlin.collections.CollectionsKt___CollectionsKt.H0(v6_3);
                if (v5_3 == null) {
                }
            }
            v4_10.k(v2_17, v5_3);
            ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).digitalGoodsView.setOnAddClickListener(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$setupViews$3(this));
            this.N();
            if (v2_17 != null) {
                ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).productView.setChecked(0);
                ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).keywordView.setChecked(0);
                ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).timeView.setChecked(0);
            }
        }
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).keywordView.setAddKeywordListener(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$c(this));
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "clBottom");
        x.c.n(v3_2, 0, new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$setupViews$5(this, v1_13, v0_1), 1, 0);
        return;
    }

    private final void P()
    {
        if (this.e != null) {
            int v1_6 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "requireContext(...)");
            y1.a$a v0_9 = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog(v1_6);
            v0_9.W(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$d(this));
            int v1_0 = this.d;
            if (v1_0 != 0) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
                int v1_2 = ((java.util.List) v1_0.getFirst());
                java.util.List v2_0 = this.d;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0);
                v0_9.V(v1_2, ((java.util.List) v2_0.getSecond()));
            }
            this.c = v0_9;
            int v1_4 = Boolean.FALSE;
            new y1.a$a(this.getContext()).i(v1_4).p(v1_4).h(0).k(0).o(0).d(this.c).J();
            return;
        } else {
            return;
        }
    }

    private final void Q()
    {
        this.J().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$a(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.J().m();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$a v4_1 = new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment.M(p0, p1);
        return;
    }

    public final com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel I()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel) this.a.getValue());
    }

    public final void K(com.yunke.home.model.response.HBOpenGoodsItem p4)
    {
        String v0_0 = p4.resolvedId();
        if (v0_0 != null) {
            com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView v1_7 = ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).digitalGoodsView.getBindings();
            if ((v1_7 == null) || (!v1_7.isEmpty())) {
                com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView v1_0 = v1_7.iterator();
                while (v1_0.hasNext()) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.rpa.model.DigitalGoodsBinding) v1_0.next()).getGoodsId(), v0_0)) {
                        android.content.Context v3_1 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v3_1, "该商品已绑定");
                        return;
                    }
                }
            }
            ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).digitalGoodsView.l(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$handleDigitalGoodsResult$2(v0_0, p4, this));
            return;
        } else {
            return;
        }
    }

    public final boolean L(java.util.List p17)
    {
        android.content.Context v1_2 = p17.iterator();
        String v3_7 = 0;
        while (v1_2.hasNext()) {
            String v4_6 = v1_2.next();
            int v7_1 = (v3_7 + 1);
            if (v3_7 < null) {
                kotlin.collections.o.s();
            }
            String v4_7 = ((com.yunke.api.studio.model.ShopCarTimeVO) v4_6);
            int v8_1 = v4_7.getStartTime();
            long v10_3 = v4_7.getEndTime();
            if (v8_1 < v10_3) {
                if ((v10_3 - v8_1) >= 15) {
                    String v3_13 = v4_7.getShowIndex();
                    if ((v3_13 != null) && (v3_13.length() != 0)) {
                        v3_7 = v7_1;
                    } else {
                        android.content.Context v1_4 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
                        String v3_16 = new StringBuilder();
                        v3_16.append("第");
                        v3_16.append(v7_1);
                        v3_16.append("个时段未设置弹第几个商品");
                        com.android.lib.base.utils.l.a.d(v1_4, v3_16.toString());
                        return 0;
                    }
                } else {
                    android.content.Context v1_5 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
                    String v3_1 = new StringBuilder();
                    v3_1.append("第");
                    v3_1.append(v7_1);
                    v3_1.append("个时段的起始和结束时间至少相差15秒");
                    com.android.lib.base.utils.l.a.d(v1_5, v3_1.toString());
                    return 0;
                }
            } else {
                android.content.Context v1_1 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                String v3_4 = new StringBuilder();
                v3_4.append("第");
                v3_4.append(v7_1);
                v3_4.append("个时段的结束时间需大于开始时间");
                com.android.lib.base.utils.l.a.d(v1_1, v3_4.toString());
                return 0;
            }
        }
        android.content.Context v1_0 = p17.size();
        String v3_5 = 0;
        while (v3_5 < v1_0) {
            int v7_0 = (v3_5 + 1);
            int v8_0 = p17.size();
            int v9_0 = v7_0;
            while (v9_0 < v8_0) {
                long v10_1 = ((com.yunke.api.studio.model.ShopCarTimeVO) p17.get(v3_5));
                long v11_1 = ((com.yunke.api.studio.model.ShopCarTimeVO) p17.get(v9_0));
                if ((v10_1.getStartTime() >= v11_1.getEndTime()) || (v11_1.getStartTime() >= v10_1.getEndTime())) {
                    v9_0++;
                } else {
                    android.content.Context v1_3 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
                    int v9_1 = (v9_0 + 1);
                    String v3_9 = new StringBuilder();
                    v3_9.append("第");
                    v3_9.append(v7_0);
                    v3_9.append("个时段与第");
                    v3_9.append(v9_1);
                    v3_9.append("个时段重叠，请重新设置");
                    com.android.lib.base.utils.l.a.d(v1_3, v3_9.toString());
                    return 0;
                }
            }
            v3_5 = v7_0;
        }
        return 1;
    }

    public final void N()
    {
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).digitalGoodsView.setOnSwitchChangeListener(new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$setupExclusiveSwitches$1(this));
        com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$setupExclusiveSwitches$turnOffDigital$1 v0_4 = new com.yunke.home.ui.liveStream.shopcar.ShopCarForStudioFragment$setupExclusiveSwitches$turnOffDigital$1(this);
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).productView.setOnSwitchChangeListener(v0_4);
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).keywordView.setOnSwitchChangeListener(v0_4);
        ((com.yunke.home.databinding.FragmentShopCarStudioBinding) this.getVb()).timeView.setOnSwitchChangeListener(v0_4);
        return;
    }

    public boolean enableEnterTransition()
    {
        return 0;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        androidx.activity.result.ActivityResultLauncher v2_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.shopcar.g(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "registerForActivityResult(...)");
        this.f = v2_3;
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.O();
        this.Q();
        return;
    }
}
