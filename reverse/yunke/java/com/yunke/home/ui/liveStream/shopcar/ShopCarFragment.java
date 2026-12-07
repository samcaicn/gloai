package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final kotlin.c b;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog c;
    public kotlin.Pair d;
    public com.yunke.api.studio.model.ShopCarKeywordVO e;

    public ShopCarFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$activityViewModels$default$3(this));
        kotlin.c v0_4 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$viewModels$default$3(v0_4), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$viewModels$default$4(0, v0_4), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$special$$inlined$viewModels$default$5(this, v0_4));
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog A(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel B(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0)
    {
        return p0.H();
    }

    public static final synthetic boolean C(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0, java.util.List p1)
    {
        return p0.I(p1);
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0, com.yunke.api.studio.model.ShopCarKeywordVO p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0, kotlin.Pair p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0)
    {
        p0.K();
        return;
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel G()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.a.getValue());
    }

    private final com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel H()
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel) this.b.getValue());
    }

    private final boolean I(java.util.List p17)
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

    private final void J()
    {
        ((com.yunke.home.databinding.FragmentShopCarBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$b(this));
        com.yunke.home.model.vo.ShopCarRuleVO v0_1 = this.G().b0();
        ((com.yunke.home.databinding.FragmentShopCarBinding) this.getVb()).productView.setData(v0_1);
        String v1_5 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.getVb()).keywordView;
        androidx.constraintlayout.widget.ConstraintLayout v2_0 = v0_1.getByKeywordOpen();
        long v3_0 = v0_1.getByKeywords();
        if (v3_0 == 0) {
            v3_0 = kotlin.collections.o.j();
        }
        v1_5.i(v2_0, v3_0);
        String v1_8 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.getVb()).timeView;
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = v0_1.getByTimeOpen();
        long v3_1 = v0_1.getByTime();
        if (v3_1 == 0) {
            v3_1 = kotlin.collections.o.j();
        }
        v1_8.l(v2_1, v3_1);
        ((com.yunke.home.databinding.FragmentShopCarBinding) this.getVb()).keywordView.setAddKeywordListener(new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$c(this));
        androidx.constraintlayout.widget.ConstraintLayout v2_4 = ((com.yunke.home.databinding.FragmentShopCarBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "clBottom");
        x.c.n(v2_4, 0, new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$setupViews$3(this, v0_1), 1, 0);
        return;
    }

    private final void K()
    {
        if (this.e != null) {
            int v1_6 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "requireContext(...)");
            y1.a$a v0_9 = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog(v1_6);
            v0_9.W(new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$d(this));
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

    private final void L()
    {
        this.H().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$a(new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.H().m();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$a v4_1 = new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.shopcar.ShopCarFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.api.studio.model.ShopCarKeywordVO z(com.yunke.home.ui.liveStream.shopcar.ShopCarFragment p0)
    {
        return p0.e;
    }

    public boolean enableEnterTransition()
    {
        return 0;
    }

    public void onCreate(android.os.Bundle p1)
    {
        super.onCreate(p1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.J();
        this.L();
        return;
    }
}
