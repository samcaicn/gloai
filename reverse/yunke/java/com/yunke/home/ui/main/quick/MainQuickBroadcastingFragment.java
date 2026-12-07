package com.yunke.home.ui.main.quick;
public final class MainQuickBroadcastingFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public android.os.CountDownTimer b;
    public com.yunke.home.ui.main.quick.LivePlatformAdapter c;

    public MainQuickBroadcastingFragment()
    {
        kotlin.c v0_3 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$special$$inlined$viewModels$default$3(v0_3), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$special$$inlined$viewModels$default$4(0, v0_3), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$special$$inlined$viewModels$default$5(this, v0_3));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.K(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.M(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.main.quick.LivePlatformAdapter C(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.main.quick.QuickBroadcastingViewModel D(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0)
    {
        return p0.J();
    }

    public static final synthetic void E(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0)
    {
        p0.N();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0)
    {
        p0.O();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0, long p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0, com.yunke.api.live.model.LivePlatform p1)
    {
        p0.R(p1);
        return;
    }

    private final com.yunke.home.ui.main.quick.QuickBroadcastingViewModel J()
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel) this.a.getValue());
    }

    public static final void K(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.home.ui.videobank.play.VideoPlayFragment v4_2 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
        String v0_2 = new android.os.Bundle();
        v0_2.putString("uri", "https://yk-livem-cdn.yunkecn.com/livevideo/20241115/%E6%89%8B%E6%9C%BA%E7%AB%AF%E5%BC%80%E6%92%AD%E6%93%8D%E4%BD%9C.mp4");
        v4_2.setArguments(v0_2);
        v4_2.show(p3.getChildFragmentManager(), "VideoPlayFragment");
        return;
    }

    public static final void L(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Context v3_4 = ((com.yunke.home.databinding.FragmentMainHomeBinding) p2.getVb()).ivPreArrow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "ivPreArrow");
        if (!x.c.h(v3_4)) {
            p2.requireContext().startActivity(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.task.LiveTaskActivity));
            return;
        } else {
            return;
        }
    }

    public static final void M(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.requireContext().startActivity(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.task.LiveTaskActivity));
        return;
    }

    private final void P(long p3)
    {
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$f v0_0 = this.b;
        if (v0_0 != null) {
            v0_0.cancel();
        }
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$f v0_3 = new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$f(this, (p3 - System.currentTimeMillis()));
        v0_3.start();
        this.b = v0_3;
        return;
    }

    private final void Q()
    {
        this.J().l().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$c(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$subscribeData$1(this)));
        this.J().q().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$c(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$subscribeData$2(this)));
        this.J().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$c(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$subscribeData$3(this)));
        androidx.lifecycle.LiveData v0_7 = this.J().n();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$c v4_1 = new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$c;
        v4_1(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$subscribeData$4(this));
        v0_7.observe(v1_2, v4_1);
        return;
    }

    private final void initView()
    {
        com.luck.picture.lib.decoration.GridSpacingItemDecoration v1_4 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.getVb()).tvLiveStop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "tvLiveStop");
        x.c.n(v1_4, 0, new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$initView$1(this), 1, 0);
        ((com.yunke.home.databinding.FragmentMainHomeBinding) this.getVb()).tvDesc.setOnClickListener(new com.yunke.home.ui.main.quick.c(this));
        ((com.yunke.home.databinding.FragmentMainHomeBinding) this.getVb()).tvLiveTitle.setOnClickListener(new com.yunke.home.ui.main.quick.d(this));
        ((com.yunke.home.databinding.FragmentMainHomeBinding) this.getVb()).layoutPreLiveTask.setOnClickListener(new com.yunke.home.ui.main.quick.e(this));
        this.c = new com.yunke.home.ui.main.quick.LivePlatformAdapter(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$initView$5(this), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$initView$6(this));
        androidx.recyclerview.widget.RecyclerView v0_16 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.getVb()).rv;
        com.luck.picture.lib.decoration.GridSpacingItemDecoration v1_9 = this.c;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_9);
        v0_16.setAdapter(v1_9);
        androidx.recyclerview.widget.RecyclerView v0_19 = ((com.yunke.home.databinding.FragmentMainHomeBinding) this.getVb()).rv;
        int v7_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "requireContext(...)");
        v0_19.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(2, com.android.lib.base.utils.j.b(v7_1, 10), 0));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.L(p0, p1);
        return;
    }

    public final void I(com.yunke.api.live.model.LivePlatform p6, com.yunke.api.live.model.LiveType p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "liveType");
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$b v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog v0_1 = new com.yunke.home.ui.liveStream.quicklive.ChooseTwoOptionDialog(v1_3, "选择画面比例", "原始比例", "横屏4:3");
        v0_1.setData(0);
        v0_1.V(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$b(this, p6, p7));
        Boolean v7_1 = Boolean.FALSE;
        com.lxj.xpopup.core.BasePopupView v5_5 = new y1.a$a(this.requireContext()).m(1).j(v7_1).n(1).l(v7_1).d(v0_1);
        if (v5_5 != null) {
            v5_5.J();
        }
        return;
    }

    public final void N()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseShopeePlatformDialog(v1_3);
        v0_1.T(com.yunke.home.data.HomeRepository.Companion.getShopeeVersionList(), this.J().i());
        v0_1.U(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$d(this));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }

    public final void O()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseShopeePlatformDialog(v1_3);
        v0_1.T(com.yunke.home.data.HomeRepository.Companion.getTiktokVersionList(), this.J().j());
        v0_1.U(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$e(this));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }

    public final void R(com.yunke.api.live.model.LivePlatform p5)
    {
        com.yunke.home.ui.dialog.ChooseLiveTypeDialog v0_1;
        com.yunke.home.ui.dialog.ChooseLiveTypeDialog v0_7 = com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$a.a[p5.ordinal()];
        if (v0_7 == 1) {
            v0_1 = new com.yunke.home.data.HomeRepository().s().getPackageName();
        } else {
            if (v0_7 == 2) {
                v0_1 = new com.yunke.home.data.HomeRepository().t().getPackageName();
            } else {
                v0_1 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(p5);
            }
        }
        if ((v0_1.length() <= 0) || (com.android.lib.base.utils.a.i(v0_1))) {
            if (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isLiving()) {
                if ((p5 == com.yunke.api.live.model.LivePlatform.TIKTOK) || (p5 == com.yunke.api.live.model.LivePlatform.SHOPEE)) {
                    com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$g v1_4 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v1_4, "该平台语言需设置为英文，若已设置请忽略");
                }
                com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$g v1_5 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "requireContext(...)");
                com.yunke.home.ui.dialog.ChooseLiveTypeDialog v0_15 = new com.yunke.home.ui.dialog.ChooseLiveTypeDialog(v1_5);
                v0_15.Y(new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$g(p5, this));
                v0_15.setData(p5);
                com.lxj.xpopup.core.BasePopupView v4_2 = Boolean.TRUE;
                new y1.a$a(this.requireContext()).j(v4_2).i(v4_2).p(Boolean.FALSE).h(0).o(0).d(v0_15).J();
                return;
            } else {
                com.lxj.xpopup.core.BasePopupView v4_8 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v4_8, "正在直播中，请先关闭直播");
                return;
            }
        } else {
            com.lxj.xpopup.core.BasePopupView v4_9 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "requireContext(...)");
            int v5_7 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformAppDisplayName(p5);
            com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$g v1_9 = new StringBuilder();
            v1_9.append("请先安装");
            v1_9.append(v5_7);
            v1_9.append("后再直播");
            com.android.lib.base.utils.l.a.d(v4_9, v1_9.toString());
            return;
        }
    }

    public void onCreate(android.os.Bundle p5)
    {
        Object[] v5_2;
        super.onCreate(p5);
        String v4_3 = this.hashCode();
        if (p5 == null) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("MainQuickBroadcastingFragment onCreate - hashCode: ");
        v2_1.append(v4_3);
        v2_1.append(", savedInstanceState: ");
        v2_1.append(v5_2);
        Object[] v5_1 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v5_1);
        return;
    }

    public void onDestroyView()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.b = 0;
        this.c = 0;
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        this.J().h();
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.J().v();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        androidx.activity.OnBackPressedDispatcher v2_2 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v3_1 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getViewLifecycleOwner(...)");
        v2_2.addCallback(v3_1, new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$onViewCreated$1(this));
        this.initView();
        this.Q();
        this.J().m();
        return;
    }
}
