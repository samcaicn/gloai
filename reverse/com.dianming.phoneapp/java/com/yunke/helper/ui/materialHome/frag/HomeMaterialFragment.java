package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment extends com.yunke.helper.ui.base.BaseFragment implements android.view.View$OnClickListener {
    public static final com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$Companion l;
    public static final int m;
    private static boolean n;
    private com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding b;
    private net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator c;
    private final kotlin.Lazy d;
    private com.yunke.helper.dialog.HomeMaterialLabelDialog e;
    private final kotlin.Lazy f;
    private com.yunke.helper.ui.materialHome.adapter.HomeFunctionCardAdapter g;
    private com.yunke.helper.ui.materialHome.adapter.HomeYxzToolAdapter h;
    private long i;
    private com.chad.library.adapter.base.listener.OnItemClickListener j;
    private com.chad.library.adapter.base.listener.OnItemClickListener k;

    static HomeMaterialFragment()
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.l = new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$Companion(0);
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.m = 8;
        return;
    }

    public HomeMaterialFragment()
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onYxzItemChildClickListener$1 v0_4 = new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel), new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.home.viewmodel.MainShareViewModel), new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$special$$inlined$activityViewModels$default$2(this));
        this.j = new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onItemChildClickListener$1(this);
        this.k = new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onYxzItemChildClickListener$1(this);
        return;
    }

    public static final synthetic void A(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        p0.Y();
        return;
    }

    public static final synthetic boolean B()
    {
        return com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.n;
    }

    public static final synthetic boolean C(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.Z();
    }

    public static final synthetic void D(boolean p0)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.n = p0;
        return;
    }

    public static final synthetic boolean E(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.k0();
    }

    private final void F(com.yunke.repository.model.AppADSettingModel p5)
    {
        com.youth.banner.Banner v0_0 = 0;
        if ((p5 != 0) && (!p5.getBanner().isEmpty())) {
            java.util.List v2_0 = this.b;
            if (v2_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_0 = 0;
            }
            v2_0.bannerView.setVisibility(0);
            java.util.List v2_2 = this.b;
            if (v2_2 != null) {
                v0_0 = v2_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            com.youth.banner.Banner v0_1 = v0_0.banner;
            v0_1.setAdapter(new com.yunke.helper.ui.materialHome.adapter.RoundedBannerAdapter(p5.getBanner()));
            v0_1.addBannerLifecycleObserver(this.requireActivity());
            v0_1.setOnBannerListener(new com.yunke.helper.ui.materialHome.frag.d(p5, this));
            v0_1.setIndicator(new com.youth.banner.indicator.CircleIndicator(this.requireActivity()));
            v0_1.setIndicatorSpace(16);
            v0_1.setIndicatorNormalColor(-1);
            v0_1.setIndicatorSelectedColor(-16776961);
            v0_1.start();
            return;
        } else {
            int v5_6 = this.b;
            if (v5_6 != 0) {
                v0_0 = v5_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.bannerView.setVisibility(8);
            return;
        }
    }

    private static final void G(com.yunke.repository.model.AppADSettingModel p0, com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, Object p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if ((p0 != null) && ((!p0.getBanner().isEmpty()) && (p0.getBanner().size() >= p3))) {
            String v0_3 = ((com.yunke.repository.model.AppADSettingItemModel) p0.getBanner().get(p3));
            com.yunke.common.module.web.WebActivity.P(p1.requireContext(), v0_3.getContent(), v0_3.getName());
        }
        return;
    }

    private final boolean H(kotlin.jvm.functions.Function0 p7, int p8, boolean p9)
    {
        int v1 = 0;
        while ((p9) || (v1 < p8)) {
            boolean v2_6 = Thread.currentThread().getId();
            StringBuilder v4_0 = new StringBuilder();
            v4_0.append("xxxxxxxxxxxxxxxxxxxxxxxx currentThread Id=");
            v4_0.append(v2_6);
            com.yunke.util.j.a("oooooooo", v4_0.toString());
            Thread.sleep(500);
            if (!((Boolean) p7.invoke()).booleanValue()) {
                v1++;
            } else {
                return 1;
            }
        }
        return 0;
    }

    static synthetic boolean I(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0, kotlin.jvm.functions.Function0 p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.H(p1, p2, p3);
    }

    private final void J()
    {
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$checkQx$1(this, 0), 3, 0);
        return;
    }

    private final void K(int p8)
    {
        com.yunke.helper.ui.home.viewmodel.MainShareViewModel v0_0 = com.yunke.helper.appwidget.WidgetActivity.a;
        if (!v0_0.a()) {
            if ((System.currentTimeMillis() - this.i) >= 10000) {
                String v1_2;
                if ((System.currentTimeMillis() - this.i) >= 3000) {
                    v1_2 = 0;
                } else {
                    v1_2 = 1;
                }
                long v3_3 = new StringBuilder();
                v3_3.append("ad====");
                v3_3.append(v1_2);
                com.yunke.util.j.a("LogIntercepto", v3_3.toString());
                this.i = System.currentTimeMillis();
                v0_0.b(0);
                this.N().f(p8);
                return;
            } else {
                return;
            }
        } else {
            v0_0.b(0);
            return;
        }
    }

    private final com.yunke.helper.ui.home.viewmodel.MainShareViewModel N()
    {
        return ((com.yunke.helper.ui.home.viewmodel.MainShareViewModel) this.f.getValue());
    }

    private final com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel O()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel) this.d.getValue());
    }

    private final void P()
    {
        this.g = new com.yunke.helper.ui.materialHome.adapter.HomeFunctionCardAdapter();
        com.chad.library.adapter.base.listener.OnItemClickListener v0_5 = this.b;
        com.yunke.helper.ui.materialHome.adapter.HomeFunctionCardAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvTool.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 4));
        com.chad.library.adapter.base.listener.OnItemClickListener v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_3 = v0_2.rvTool;
        int v1_0 = this.g;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemClickListener v0_4 = this.g;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemClickListener(this.j);
        return;
    }

    private final void Q()
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initDialog$1 v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext()");
        String v2_1 = ((String) this.N().O().getValue());
        if (v2_1 == null) {
            v2_1 = "0";
        }
        com.yunke.helper.dialog.HomeMaterialLabelDialog v0_1 = new com.yunke.helper.dialog.HomeMaterialLabelDialog(v1_2, v2_1);
        this.e = v0_1;
        v0_1.o0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initDialog$1(this));
        return;
    }

    private final void R(java.util.List p6)
    {
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_0 = this.b;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tlArticleCategory.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_2 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.requireActivity());
        this.c = v0_2;
        v0_2.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_3 = 0;
        }
        v0_3.setAdapter(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initIndicator$1(p6, this));
        net.lucode.hackware.magicindicator.MagicIndicator v6_1 = this.c;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v6_1 = 0;
        }
        v6_1.o();
        net.lucode.hackware.magicindicator.MagicIndicator v6_2 = this.b;
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        net.lucode.hackware.magicindicator.MagicIndicator v6_3 = v6_2.tlArticleCategory;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_4 = this.c;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v6_3.setNavigator(v2);
        return;
    }

    private final void S()
    {
        this.N().y().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$1(this)));
        this.O().e().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$2(this)));
        this.O().f().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$3(this)));
        this.O().c().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$4(this)));
        this.N().N().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$5(this)));
        this.N().R().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$6(this)));
        this.O().d().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initLiveData$7(this)));
        return;
    }

    private final void T()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.b;
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initView$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clSearch.setOnClickListener(this);
        this.P();
        this.W();
        this.S();
        this.Q();
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivHead.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_17 = this.b;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.ivSwitch.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_19 = this.b;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.slTool.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_21 = this.b;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.ivCardTool.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_23 = this.b;
        if (v0_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_23 = 0;
        }
        v0_23.ivCardTeam.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_25 = this.b;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.slTeam.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_27 = this.b;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.slFaq.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_29 = this.b;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.ivAdd.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_32 = this.b;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.ivMsg.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_34 = this.b;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.clT1.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_36 = this.b;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_36 = 0;
        }
        v0_36.clT2.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_38 = this.b;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.clT3.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_40 = this.b;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.clT4.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_42 = this.b;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.slAddTask.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_44 = this.b;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.ivTopYxz.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvBtnQxTo.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.ivMore.setOnClickListener(new com.yunke.helper.ui.materialHome.frag.e(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        int v3_4;
        if (!com.yunke.common.net.PrivateDomainAddress.a.a()) {
            v3_4 = 8;
        } else {
            v3_4 = 0;
        }
        v0_6.clYxz.setVisibility(v3_4);
        if (com.yunke.helper.ui.materialHome.utils.AiNumericalEmployeesTwoUtils.a.a()) {
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = this.b;
            if (v0_11 != null) {
                v1_0 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.clYxz.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_13 = com.yunke.helper.ui.home.MainActivity.p;
        if (v0_13.a()) {
            com.yunke.util.j.a("MainActivity onCreate", "--------fragment");
            v0_13.b(0);
            this.K(0);
            this.N().x().observe(this, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initView$2(this)));
        }
        return;
    }

    private static final void U(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.lxj.xpopup.XPopup$Builder v2_5 = p1.e;
        if (v2_5 != null) {
            v2_5.n0();
        }
        int v0_2 = Boolean.FALSE;
        com.lxj.xpopup.XPopup$Builder v2_4 = new com.lxj.xpopup.XPopup$Builder(p1.requireActivity()).M(v0_2).j0(v0_2).H(0).d0(0);
        com.lxj.xpopup.core.BasePopupView v1_1 = p1.e;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        v2_4.r(v1_1).P();
        return;
    }

    private final void V(java.util.List p5)
    {
        androidx.viewpager2.widget.ViewPager2 v0_0 = this.b;
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initViewPager$2 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.vpArticle.setAdapter(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initViewPager$1(this, p5));
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.vpArticle.setOffscreenPageLimit(p5.size());
        androidx.viewpager2.widget.ViewPager2 v0_3 = this.b;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.vpArticle.registerOnPageChangeCallback(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$initViewPager$2(this, p5));
        return;
    }

    private final void W()
    {
        this.h = new com.yunke.helper.ui.materialHome.adapter.HomeYxzToolAdapter();
        com.chad.library.adapter.base.listener.OnItemClickListener v0_5 = this.b;
        com.yunke.helper.ui.materialHome.adapter.HomeYxzToolAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rvYxzTool.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 4));
        com.chad.library.adapter.base.listener.OnItemClickListener v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemClickListener v0_3 = v0_2.rvYxzTool;
        int v1_0 = this.h;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mYxzToolAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.chad.library.adapter.base.listener.OnItemClickListener v0_4 = this.h;
        if (v0_4 != null) {
            v2 = v0_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mYxzToolAdapter");
        }
        v2.setOnItemClickListener(this.k);
        this.d0();
        return;
    }

    private final void X(com.yunke.repository.model.AppADSettingModel p4)
    {
        if ((p4 != null) && (!p4.getPopup().isEmpty())) {
            android.content.Intent v0_3 = new android.content.Intent();
            v0_3.putExtra("data", com.yunke.util.GsonUtils.a.d(p4.getPopup().get(0)));
            v0_3.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.HomeADDialogSettingActivity);
            this.startActivity(v0_3);
            return;
        } else {
            return;
        }
    }

    private final void Y()
    {
        if (!com.yunke.helper.u0.a(0)) {
            String v2_0 = Boolean.TRUE;
            com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v4 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), v2_0)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().I().getValue(), v2_0)) {
                    androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.b;
                    if (v0_1 != null) {
                        v4 = v0_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.clTiktok.setVisibility(8);
                    return;
                } else {
                    androidx.constraintlayout.widget.ConstraintLayout v1_6 = this.b;
                    if (v1_6 != null) {
                        v4 = v1_6;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.clTiktok.setVisibility(0);
                    this.h0();
                    return;
                }
            } else {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.N().q().getValue())) && (!android.text.TextUtils.isEmpty(((CharSequence) this.N().q().getValue())))) {
                    androidx.constraintlayout.widget.ConstraintLayout v1_18 = this.b;
                    if (v1_18 != null) {
                        v4 = v1_18;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.clTiktok.setVisibility(0);
                    this.h0();
                    return;
                } else {
                    androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.b;
                    if (v0_3 != null) {
                        v4 = v0_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v4.clTiktok.setVisibility(8);
                    return;
                }
            }
        } else {
            return;
        }
    }

    private final boolean Z()
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) || (!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.N().q().getValue()))) {
            return 1;
        } else {
            return 0;
        }
    }

    private final boolean a0()
    {
        int v0_0 = com.blankj.utilcode.util.k.i();
        int v1_3 = com.blankj.utilcode.util.g1.c();
        int v2 = com.blankj.utilcode.util.g1.g();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("sendMsgWework navBarHeight");
        v3_1.append(v0_0);
        v3_1.append(" appScreenHeight=");
        v3_1.append(v1_3);
        v3_1.append(" screenHeight=");
        v3_1.append(v2);
        v3_1.append(" ");
        com.yunke.util.j.a("xxxxxxxx", v3_1.toString());
        if ((com.blankj.utilcode.util.g1.g() - com.blankj.utilcode.util.g1.c()) < com.blankj.utilcode.util.k.i()) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void b0()
    {
        new Thread(new com.yunke.helper.ui.materialHome.frag.c(this)).start();
        return;
    }

    private static final void c0(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p18)
    {
        long v12_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "this$0");
        int v1_26 = Thread.currentThread().getId();
        String v3_11 = new StringBuilder();
        v3_11.append("sendMsg ThreadId=");
        v3_11.append(v1_26);
        com.yunke.util.j.a("oooooooo", v3_11.toString());
        long v0_15 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.I(p18, new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$sendMsgWechat$1$xxx$1(p18), 10, 0, 4, 0);
        Thread.sleep(1000);
        String v3_2 = new StringBuilder();
        v3_2.append("sendMsg    xxx=");
        v3_2.append(v0_15);
        com.yunke.util.j.a("oooooooo", v3_2.toString());
        com.yunke.rpa.api.By v7 = com.yunke.rpa.api.By.a;
        int v5_0 = 1;
        String v3_5 = com.yunke.rpa.uni.BySelector.Q(v7.q("ImageButton").v("更多功能按钮，已折叠"), 0, 1, 0);
        if (v3_5 == null) {
            v12_2 = 0;
        } else {
            v12_2 = 1;
        }
        String v13_1 = new StringBuilder();
        v13_1.append("sendMsg moreNode!=null ");
        v13_1.append(v12_2);
        com.yunke.util.j.a("oooooooo", v13_1.toString());
        if (v3_5 != null) {
            int v14_2;
            String v3_6 = v3_5.s();
            long v12_5 = new StringBuilder();
            v12_5.append("sendMsg moreNode click ");
            v12_5.append(v3_6);
            com.yunke.util.j.a("oooooooo", v12_5.toString());
            Thread.sleep(2000);
            com.yunke.util.j.a("oooooooo", "sendMsg mo11111111");
            long v12_0 = com.yunke.rpa.uni.BySelector.Q(v7.q("TextView").n0("相册"), 0, 1, 0);
            com.yunke.util.j.a("oooooooo", "sendMsg mo22222222");
            if (v12_0 == 0) {
                v14_2 = 0;
            } else {
                v14_2 = 1;
            }
            int v15_0;
            if (v12_0 == 0) {
                v15_0 = 0;
            } else {
                v15_0 = Boolean.valueOf(v12_0.R0());
            }
            int v1_28 = new StringBuilder();
            v1_28.append("sendMsg albumNode!=null ");
            v1_28.append(v14_2);
            v1_28.append(" visibleToUser=");
            v1_28.append(v15_0);
            com.yunke.util.j.a("oooooooo", v1_28.toString());
            if (v12_0 == 0) {
                int v1_2;
                long v0_3 = com.yunke.rpa.uni.BySelector.Q(v7.q("ImageButton").v("更多功能按钮，已折叠"), 0, 1, 0);
                if (v0_3 == 0) {
                    v1_2 = 0;
                } else {
                    v1_2 = 1;
                }
                int v2_1 = new StringBuilder();
                v2_1.append("sendMsg moreNode!=null2 ");
                v2_1.append(v1_2);
                com.yunke.util.j.a("oooooooo", v2_1.toString());
                if (v0_3 != 0) {
                    long v0_4 = v0_3.s();
                    int v1_5 = new StringBuilder();
                    v1_5.append("sendMsg moreNode click2 ");
                    v1_5.append(v0_4);
                    com.yunke.util.j.a("oooooooo", v1_5.toString());
                    Thread.sleep(1000);
                    v12_0 = com.yunke.rpa.uni.BySelector.Q(v7.q("TextView").n0("相册"), 0, 1, 0);
                } else {
                    return;
                }
            }
            if (v12_0 != 0) {
                long v0_10 = com.yunke.rpa.uni.BySelector.Q(v7.q("GridView"), 0, 1, 0);
                if (v0_10 == 0) {
                    v5_0 = 0;
                }
                int v1_8 = new StringBuilder();
                v1_8.append("sendMsg gridViewNode   ");
                v1_8.append(v5_0);
                com.yunke.util.j.a("oooooooo", v1_8.toString());
                if ((v0_10 != 0) && ((v0_10.l().left >= 0) || (v0_10.l().height() >= 0))) {
                    v7.G0((v0_10.l().right - 100), (v0_10.l().top + (v0_10.l().height() / 2)), (v0_10.l().left + 100), (v0_10.l().top + (v0_10.l().height() / 2)), 300);
                    Thread.sleep(500);
                    return;
                }
            }
        }
        return;
    }

    private final void h0()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = com.yunke.helper.utils.j.b(185);
        boolean v1_1 = com.yunke.helper.utils.j.b(168);
        boolean v2_1 = com.yunke.helper.utils.j.b(169);
        androidx.constraintlayout.widget.ConstraintLayout v3_0 = this.b;
        com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v4 = 0;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        int v8_0;
        int v6 = 0;
        if (v0_1 == null) {
            v8_0 = 8;
        } else {
            v8_0 = 0;
        }
        v3_0.clT1.setVisibility(v8_0);
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        int v8_1;
        if (!v1_1) {
            v8_1 = 8;
        } else {
            v8_1 = 0;
        }
        v3_2.clT2.setVisibility(v8_1);
        androidx.constraintlayout.widget.ConstraintLayout v3_4 = this.b;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        if (!v2_1) {
            v6 = 8;
        }
        v3_4.clT4.setVisibility(v6);
        if ((v0_1 == null) && ((!v1_1) && (!v2_1))) {
            androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.b;
            if (v0_2 != null) {
                v4 = v0_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4.clTiktok.setVisibility(8);
        }
        return;
    }

    private final boolean k0()
    {
        int v0_0 = com.yunke.rpa.api.By.a;
        com.yunke.rpa.uni.UiObject v2_0 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.ImageButton").v("切换到按住说话"), 0, 1, 0);
        if (v2_0 == null) {
            v2_0 = com.yunke.rpa.uni.BySelector.Q(v0_0.q("android.widget.ImageButton").v("切换到键盘"), 0, 1, 0);
        }
        String v1_2;
        if (v2_0 == null) {
            v1_2 = 0;
        } else {
            v1_2 = 1;
        }
        String v3_1 = new StringBuilder();
        v3_1.append("xxxxxxxxxxxxxxxxxxxxxxxx");
        v3_1.append(v1_2);
        com.yunke.util.j.a("oooooooo", v3_1.toString());
        if (v2_0 == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.c0(p0);
        return;
    }

    public static synthetic void n(com.yunke.repository.model.AppADSettingModel p0, com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1, Object p2, int p3)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.G(p0, p1, p2, p3);
        return;
    }

    public static synthetic void o(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.U(p0, p1);
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0, com.yunke.repository.model.AppADSettingModel p1)
    {
        p0.F(p1);
        return;
    }

    public static final synthetic void q(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        p0.J();
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding r(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.dialog.HomeMaterialLabelDialog s(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeFunctionCardAdapter t(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeYxzToolAdapter u(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.helper.ui.home.viewmodel.MainShareViewModel v(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.N();
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeViewModel w(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0)
    {
        return p0.O();
    }

    public static final synthetic void x(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0, java.util.List p1)
    {
        p0.R(p1);
        return;
    }

    public static final synthetic void y(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0, java.util.List p1)
    {
        p0.V(p1);
        return;
    }

    public static final synthetic void z(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p0, com.yunke.repository.model.AppADSettingModel p1)
    {
        p0.X(p1);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener L()
    {
        return this.j;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener M()
    {
        return this.k;
    }

    public final void d0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        int v1_6 = new com.yunke.common.net.entity.YxzHomeToolEntity();
        v1_6.setName("销售话术");
        v1_6.setId("a7c38987d18e4b40b3d743c081ad5f87");
        v0_1.add(v1_6);
        int v1_0 = new com.yunke.common.net.entity.YxzHomeToolEntity();
        v1_0.setName("朋友圈创作");
        v1_0.setId("82553b418a0d4477b5246ef2f1aae5c2");
        v0_1.add(v1_0);
        int v1_2 = new com.yunke.common.net.entity.YxzHomeToolEntity();
        v1_2.setName("营销文案");
        v1_2.setId("4a5aab46a4d64ff8abf8cd01069c5567");
        v0_1.add(v1_2);
        int v1_5 = new com.yunke.common.net.entity.YxzHomeToolEntity();
        v1_5.setName("小红书助手");
        v1_5.setId("f6c84d1486c4423fbac775caa950d7d2");
        v0_1.add(v1_5);
        int v1_7 = this.h;
        if (v1_7 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mYxzToolAdapter");
            v1_7 = 0;
        }
        v1_7.setNewInstance(v0_1);
        return;
    }

    public final void e0(android.app.Activity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "activity");
        this.f0(p2, 6);
        return;
    }

    public final void f0(android.app.Activity p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "activity");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.AiPointReminderDialog(p3, p4).a0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$showAiDialog$1(p3))).P();
        return;
    }

    public final void g0(android.content.Context p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.EnterpriseVipDialog(p3, p4)).P();
        return;
    }

    public final void i0(String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "title");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        android.content.Intent v2_1 = new android.content.Intent(this.requireContext(), com.yunke.helper.ui.web.WebActivity);
        v2_1.putExtra("title", p6);
        v2_1.putExtra("url", p7);
        v2_1.putExtra("finish", 1);
        this.startActivity(v2_1);
        return;
    }

    public final boolean j0()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) {
            if (kotlin.jvm.internal.Intrinsics.areEqual(this.N().I().getValue(), Boolean.FALSE)) {
                androidx.fragment.app.FragmentActivity v0_5 = this.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireActivity()");
                this.e0(v0_5);
                return 1;
            }
        } else {
            if (com.yunke.helper.ui.home.viewmodel.MainShareViewModel.D.a(((String) this.N().q().getValue()))) {
                androidx.fragment.app.FragmentActivity v0_10 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "requireContext()");
                this.g0(v0_10, 7);
                return 1;
            }
        }
        return 0;
    }

    public void onClick(android.view.View p17)
    {
        com.yunke.helper.dialog.PermissionDialog v2_33;
        com.lxj.xpopup.core.BasePopupView v1_0 = 0;
        if (p17 == null) {
            v2_33 = 0;
        } else {
            v2_33 = Integer.valueOf(p17.getId());
        }
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_3 = this.b;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_12 = v3_3.clSearch.getId();
        if ((v2_33 == null) || (v2_33.intValue() != v3_12)) {
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_68 = this.b;
            if (v3_68 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_68 = 0;
            }
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_73 = v3_68.ivHead.getId();
            if ((v2_33 == null) || (v2_33.intValue() != v3_73)) {
                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_81 = this.b;
                if (v3_81 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_81 = 0;
                }
                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_86 = v3_81.ivSwitch.getId();
                if ((v2_33 == null) || (v2_33.intValue() != v3_86)) {
                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_4 = this.b;
                    if (v3_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_4 = 0;
                    }
                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_6 = v3_4.slTool.getId();
                    if ((v2_33 == null) || (v2_33.intValue() != v3_6)) {
                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_8 = this.b;
                        if (v3_8 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_8 = 0;
                        }
                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_10 = v3_8.ivCardTool.getId();
                        if ((v2_33 == null) || (v2_33.intValue() != v3_10)) {
                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_13 = this.b;
                            if (v3_13 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_13 = 0;
                            }
                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_15 = v3_13.ivAdd.getId();
                            if ((v2_33 == null) || (v2_33.intValue() != v3_15)) {
                                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_26 = this.b;
                                if (v3_26 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_26 = 0;
                                }
                                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_28 = v3_26.ivMsg.getId();
                                if ((v2_33 == null) || (v2_33.intValue() != v3_28)) {
                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_30 = this.b;
                                    if (v3_30 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_30 = 0;
                                    }
                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_32 = v3_30.slTeam.getId();
                                    if ((v2_33 == null) || (v2_33.intValue() != v3_32)) {
                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_33 = this.b;
                                        if (v3_33 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_33 = 0;
                                        }
                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_35 = v3_33.ivCardTeam.getId();
                                        if ((v2_33 == null) || (v2_33.intValue() != v3_35)) {
                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_40 = this.b;
                                            if (v3_40 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v3_40 = 0;
                                            }
                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_42 = v3_40.clT3.getId();
                                            if ((v2_33 != null) && (v2_33.intValue() == v3_42)) {
                                                return;
                                            } else {
                                                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_43 = this.b;
                                                if (v3_43 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v3_43 = 0;
                                                }
                                                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_45 = v3_43.clT4.getId();
                                                if ((v2_33 == null) || (v2_33.intValue() != v3_45)) {
                                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_56 = this.b;
                                                    if (v3_56 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v3_56 = 0;
                                                    }
                                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_58 = v3_56.clT2.getId();
                                                    if ((v2_33 == null) || (v2_33.intValue() != v3_58)) {
                                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_65 = this.b;
                                                        if (v3_65 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v3_65 = 0;
                                                        }
                                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_67 = v3_65.slFaq.getId();
                                                        if ((v2_33 == null) || (v2_33.intValue() != v3_67)) {
                                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_76 = this.b;
                                                            if (v3_76 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v3_76 = 0;
                                                            }
                                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_78 = v3_76.clT1.getId();
                                                            if ((v2_33 == null) || (v2_33.intValue() != v3_78)) {
                                                                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_87 = this.b;
                                                                if (v3_87 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v3_87 = 0;
                                                                }
                                                                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_89 = v3_87.slAddTask.getId();
                                                                if ((v2_33 == null) || (v2_33.intValue() != v3_89)) {
                                                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_95 = this.b;
                                                                    if (v3_95 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v3_95 = 0;
                                                                    }
                                                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_97 = v3_95.ivTopYxz.getId();
                                                                    if ((v2_33 == null) || (v2_33.intValue() != v3_97)) {
                                                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_100 = this.b;
                                                                        if (v3_100 != null) {
                                                                            v1_0 = v3_100;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        }
                                                                        com.lxj.xpopup.core.BasePopupView v1_98 = v1_0.tvBtnQxTo.getId();
                                                                        if ((v2_33 == null) || (v2_33.intValue() != v1_98)) {
                                                                            return;
                                                                        } else {
                                                                            com.yunke.helper.dialog.PermissionDialog v2_161 = Boolean.FALSE;
                                                                            com.lxj.xpopup.core.BasePopupView v1_103 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).M(v2_161).N(v2_161).Z(1);
                                                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_101 = this.requireContext();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_101, "requireContext()");
                                                                            v1_103.r(new com.yunke.helper.dialog.PermissionDialog(v3_101).q0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9(this))).P();
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        if (this.j0()) {
                                                                            return;
                                                                        } else {
                                                                            com.lxj.xpopup.core.BasePopupView v1_90 = com.yunke.common.net.d.n();
                                                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_99 = com.yunke.login.m1.a().getToken();
                                                                            StringBuilder v4_9 = new StringBuilder();
                                                                            v4_9.append(v1_90);
                                                                            v4_9.append("?userId=");
                                                                            v4_9.append(com.yunke.login.m1.a().userId);
                                                                            v4_9.append("&token=");
                                                                            v4_9.append(v3_99);
                                                                            v4_9.append("&source=WXZ");
                                                                            this.i0("AI问答", v4_9.toString());
                                                                            return;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (!com.yunke.helper.u0.a(1)) {
                                                                        com.yunke.helper.dialog.PermissionDialog v2_149 = Boolean.FALSE;
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().I().getValue(), v2_149)) {
                                                                            com.lxj.xpopup.core.BasePopupView v1_83 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity()).M(v2_149);
                                                                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_91 = this.requireContext();
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_91, "requireContext()");
                                                                            v1_83.r(new com.yunke.helper.dialog.AddTaskDialog(v3_91).X(1).W(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$8(this))).P();
                                                                            return;
                                                                        } else {
                                                                            com.yunke.common.util.a.b(this.requireContext(), "该功能仅限SVIP会员使用");
                                                                            com.lxj.xpopup.core.BasePopupView v1_87 = new android.content.Intent();
                                                                            v1_87.putExtra("type", "2");
                                                                            v1_87.setClass(this.requireActivity(), com.yunke.helper.ui.web.PayVipWebView);
                                                                            this.startActivity(v1_87);
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) {
                                                                    com.yunke.helper.dialog.PermissionDialog v2_130;
                                                                    com.yunke.helper.dialog.PermissionDialog v2_129 = ((com.yunke.common.net.entity.VipInfoEntity) this.N().P().getValue());
                                                                    if (v2_129 == null) {
                                                                        v2_130 = 0;
                                                                    } else {
                                                                        v2_130 = v2_129.getIsVip();
                                                                    }
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_130, "1")) {
                                                                        com.yunke.helper.dialog.PermissionDialog v2_132 = p17.getId();
                                                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_80 = this.b;
                                                                        if (v3_80 != null) {
                                                                            v1_0 = v3_80;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        }
                                                                        if (v2_132 != v1_0.slFaq.getId()) {
                                                                            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerRecordActivity));
                                                                            return;
                                                                        } else {
                                                                            this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        com.lxj.xpopup.core.BasePopupView v1_69 = this.requireActivity();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_69, "requireActivity()");
                                                                        this.f0(v1_69, 7);
                                                                        return;
                                                                    }
                                                                } else {
                                                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.N().q().getValue())) && (!android.text.TextUtils.isEmpty(((CharSequence) this.N().q().getValue())))) {
                                                                        com.yunke.helper.dialog.PermissionDialog v2_145 = p17.getId();
                                                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_84 = this.b;
                                                                        if (v3_84 != null) {
                                                                            v1_0 = v3_84;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        }
                                                                        if (v2_145 != v1_0.slFaq.getId()) {
                                                                            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerRecordActivity));
                                                                            return;
                                                                        } else {
                                                                            this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        com.lxj.xpopup.core.BasePopupView v1_75 = this.requireContext();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_75, "requireContext()");
                                                                        this.g0(v1_75, 7);
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            if (!com.yunke.helper.u0.a(1)) {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) {
                                                                    com.yunke.helper.dialog.PermissionDialog v2_112;
                                                                    com.yunke.helper.dialog.PermissionDialog v2_111 = ((com.yunke.common.net.entity.VipInfoEntity) this.N().P().getValue());
                                                                    if (v2_111 == null) {
                                                                        v2_112 = 0;
                                                                    } else {
                                                                        v2_112 = v2_111.getIsVip();
                                                                    }
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v2_112, "1")) {
                                                                        com.yunke.helper.dialog.PermissionDialog v2_114 = p17.getId();
                                                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_70 = this.b;
                                                                        if (v3_70 != null) {
                                                                            v1_0 = v3_70;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        }
                                                                        if (v2_114 != v1_0.slFaq.getId()) {
                                                                            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerRecordActivity));
                                                                            return;
                                                                        } else {
                                                                            this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        com.lxj.xpopup.core.BasePopupView v1_58 = this.requireActivity();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_58, "requireActivity()");
                                                                        this.f0(v1_58, 7);
                                                                        return;
                                                                    }
                                                                } else {
                                                                    com.yunke.helper.dialog.PermissionDialog v2_118 = p17.getId();
                                                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_74 = this.b;
                                                                    if (v3_74 != null) {
                                                                        v1_0 = v3_74;
                                                                    } else {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    }
                                                                    if (v2_118 != v1_0.slFaq.getId()) {
                                                                        this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerRecordActivity));
                                                                        return;
                                                                    } else {
                                                                        this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().I().getValue(), Boolean.FALSE)) {
                                                                com.yunke.helper.dialog.PermissionDialog v2_86 = p17.getId();
                                                                com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v5_11 = this.b;
                                                                if (v5_11 != null) {
                                                                    v1_0 = v5_11;
                                                                } else {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                }
                                                                if (v2_86 != v1_0.slFaq.getId()) {
                                                                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerRecordCityActivity));
                                                                    return;
                                                                } else {
                                                                    this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                    return;
                                                                }
                                                            } else {
                                                                com.lxj.xpopup.core.BasePopupView v1_45 = this.requireActivity();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_45, "requireActivity()");
                                                                this.e0(v1_45);
                                                                return;
                                                            }
                                                        } else {
                                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.N().q().getValue())) && (!android.text.TextUtils.isEmpty(((CharSequence) this.N().q().getValue())))) {
                                                                com.yunke.helper.dialog.PermissionDialog v2_99 = p17.getId();
                                                                com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v5_12 = this.b;
                                                                if (v5_12 != null) {
                                                                    v1_0 = v5_12;
                                                                } else {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                }
                                                                if (v2_99 != v1_0.slFaq.getId()) {
                                                                    this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerRecordCityActivity));
                                                                    return;
                                                                } else {
                                                                    this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                    return;
                                                                }
                                                            } else {
                                                                com.lxj.xpopup.core.BasePopupView v1_52 = this.requireContext();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_52, "requireContext()");
                                                                this.g0(v1_52, 7);
                                                                return;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().I().getValue(), Boolean.FALSE)) {
                                                            com.yunke.helper.dialog.PermissionDialog v2_60 = p17.getId();
                                                            com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v5_8 = this.b;
                                                            if (v5_8 != null) {
                                                                v1_0 = v5_8;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            if (v2_60 != v1_0.slFaq.getId()) {
                                                                this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity));
                                                                return;
                                                            } else {
                                                                this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                return;
                                                            }
                                                        } else {
                                                            com.lxj.xpopup.core.BasePopupView v1_33 = this.requireActivity();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_33, "requireActivity()");
                                                            this.e0(v1_33);
                                                            return;
                                                        }
                                                    } else {
                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.N().q().getValue())) && (!android.text.TextUtils.isEmpty(((CharSequence) this.N().q().getValue())))) {
                                                            com.yunke.helper.dialog.PermissionDialog v2_73 = p17.getId();
                                                            com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v5_9 = this.b;
                                                            if (v5_9 != null) {
                                                                v1_0 = v5_9;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            if (v2_73 != v1_0.slFaq.getId()) {
                                                                this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.xhs.XiaoHongShuRecordActivity));
                                                                return;
                                                            } else {
                                                                this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                                return;
                                                            }
                                                        } else {
                                                            com.lxj.xpopup.core.BasePopupView v1_39 = this.requireContext();
                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_39, "requireContext()");
                                                            this.g0(v1_39, 7);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (!com.yunke.helper.u0.a(1)) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().N().getValue(), Boolean.TRUE)) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().I().getValue(), Boolean.FALSE)) {
                                                com.yunke.helper.dialog.PermissionDialog v2_35 = p17.getId();
                                                com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v5_5 = this.b;
                                                if (v5_5 != null) {
                                                    v1_0 = v5_5;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                if (v2_35 != v1_0.slFaq.getId()) {
                                                    com.lxj.xpopup.core.BasePopupView v1_19 = new android.content.Intent();
                                                    v1_19.putExtra("type", "2");
                                                    v1_19.setClass(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerHistoryActivity);
                                                    this.startActivity(v1_19);
                                                    return;
                                                } else {
                                                    this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                    return;
                                                }
                                            } else {
                                                com.lxj.xpopup.core.BasePopupView v1_21 = this.requireActivity();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_21, "requireActivity()");
                                                this.e0(v1_21);
                                                return;
                                            }
                                        } else {
                                            if ((!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.N().q().getValue())) && (!android.text.TextUtils.isEmpty(((CharSequence) this.N().q().getValue())))) {
                                                com.yunke.helper.dialog.PermissionDialog v2_48 = p17.getId();
                                                com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v5_6 = this.b;
                                                if (v5_6 != null) {
                                                    v1_0 = v5_6;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                if (v2_48 != v1_0.slFaq.getId()) {
                                                    com.lxj.xpopup.core.BasePopupView v1_25 = new android.content.Intent();
                                                    v1_25.putExtra("type", "2");
                                                    v1_25.setClass(this.requireActivity(), com.yunke.helper.ui.tiktok.TokerHistoryActivity);
                                                    this.startActivity(v1_25);
                                                    return;
                                                } else {
                                                    this.requireActivity().startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryHomeActivity));
                                                    return;
                                                }
                                            } else {
                                                com.lxj.xpopup.core.BasePopupView v1_27 = this.requireContext();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_27, "requireContext()");
                                                this.g0(v1_27, 7);
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    this.startActivity(new android.content.Intent(this.requireContext(), com.yunke.helper.ui.materialHome.HomeMsgActivity));
                                    return;
                                }
                            } else {
                                com.yunke.helper.dialog.PermissionDialog v2_9 = ((java.util.List) this.O().e().getValue());
                                if (v2_9 != null) {
                                    com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_16 = this.b;
                                    if (v3_16 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_16 = 0;
                                    }
                                    com.yunke.helper.dialog.PermissionDialog v2_11 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v2_9.get(v3_16.vpArticle.getCurrentItem()));
                                    if (v2_11 != null) {
                                        v1_0 = v2_11.getName();
                                    }
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "朋友圈")) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_0, "对话消息")) {
                                        com.lxj.xpopup.core.BasePopupView v1_8 = new com.lxj.xpopup.XPopup$Builder(this.requireActivity()).M(Boolean.FALSE);
                                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_20 = this.requireContext();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_20, "requireContext()");
                                        v1_8.r(new com.yunke.helper.dialog.MaterialAddDialog(v3_20).d0(new com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$4(this))).P();
                                        return;
                                    } else {
                                        com.lxj.xpopup.core.BasePopupView v1_11 = new android.content.Intent();
                                        v1_11.putExtra("id", "");
                                        v1_11.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.NewMaterialGroupActivity);
                                        this.startActivity(v1_11);
                                        return;
                                    }
                                } else {
                                    com.lxj.xpopup.core.BasePopupView v1_13 = new android.content.Intent();
                                    v1_13.putExtra("id", "");
                                    v1_13.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.NewSnsMaterialActivity);
                                    this.startActivity(v1_13);
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    if (!com.yunke.helper.u0.a(1)) {
                        this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.home.HomeFunctionActivity));
                        return;
                    }
                } else {
                    if ((!com.yunke.helper.u0.a(0)) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.N().R().getValue(), Boolean.TRUE))) {
                        com.lxj.xpopup.core.BasePopupView v1_1 = new android.content.Intent();
                        v1_1.setClass(this.requireActivity(), com.yunke.helper.ui.login.SwitchEnterpriseActivity);
                        v1_1.putExtra("userId", com.yunke.common.i.d().getUserId());
                        v1_1.putExtra("phone", com.yunke.common.i.d().getPhone());
                        v1_1.putExtra("type", 1);
                        this.startActivity(v1_1);
                        return;
                    }
                }
            }
            return;
        } else {
            StringBuilder v4_7;
            com.yunke.helper.dialog.PermissionDialog v2_22 = new android.content.Intent();
            StringBuilder v4_4 = ((java.util.List) this.O().e().getValue());
            if (v4_4 == null) {
                v4_7 = 0;
            } else {
                StringBuilder v4_6 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v4_4.get(0));
                if (v4_6 == null) {
                } else {
                    v4_7 = v4_6.getId();
                }
            }
            com.yunke.util.LogUtils.a.c(v4_7);
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_52 = ((java.util.List) this.O().e().getValue());
            if (v3_52 != null) {
                com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment$onClick$9 v3_55 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v3_52.get(0));
                if (v3_55 != null) {
                    v1_0 = v3_55.getId();
                }
            }
            v2_22.putExtra("groupId", v1_0);
            v2_22.setClass(this.requireContext(), com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity);
            this.startActivity(v2_22);
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_10 = this.requireActivity().getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "requireActivity().window.decorView");
        v1_10.setSystemUiVisibility(1280);
        this.requireActivity().getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        androidx.constraintlayout.widget.ConstraintLayout v1_5 = com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "inflate(LayoutInflater.from(requireActivity()))");
        this.b = v1_5;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_8 = v1_5.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "binding.root");
        return v1_8;
    }

    public void onResume()
    {
        super.onResume();
        if (!com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.n) {
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.n = 0;
            this.O().b(1);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.O();
        String v4_0 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_0, "requireActivity()");
        v0_1.a(com.yunke.repository.db.AppDB.Companion.get(v4_0).getRpaFunctionDao().getOpenRpaFunctionId());
        this.O().g();
        if ((com.yunke.helper.utils.k.f()) && (!com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0()))) {
            com.yunke.util.j.c("wxz", "---权限失效，重新获取---");
            androidx.constraintlayout.widget.ConstraintLayout v0_7 = com.yunke.util.WorkPhonePermissionsUtil.a;
            int v3_5 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext()");
            v0_7.d(v3_5);
            int v3_6 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "requireContext()");
            v0_7.b(v3_6);
            int v3_7 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_7, "requireContext()");
            v0_7.c(v3_7);
            int v3_8 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "requireContext()");
            v0_7.e(v3_8);
        }
        this.Y();
        this.K(1);
        if (com.yunke.helper.u0.a(0)) {
            androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.b;
            com.yunke.helper.ui.databinding.FragmentHomeMaterialBinding v1_1 = 0;
            if (v0_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_9 = 0;
            }
            v0_9.clTiktok.setVisibility(8);
            androidx.constraintlayout.widget.ConstraintLayout v0_11 = this.b;
            if (v0_11 != null) {
                v1_1 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.clFunction.setVisibility(8);
        }
        this.J();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.T();
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.j = p2;
        return;
    }

    public final void setOnYxzItemChildClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.k = p2;
        return;
    }
}
