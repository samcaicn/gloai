package com.yunke.home.ui.main.room;
public final class RoomFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public static final com.yunke.home.ui.main.room.RoomFragment$Companion Companion;
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;
    public final com.yunke.home.ui.main.room.adapter.RoomInfoAdapter g;
    public android.os.CountDownTimer h;
    public boolean i;
    public androidx.activity.result.ActivityResultLauncher j;
    public com.yunke.home.ui.main.room.RoomFragment$a k;
    public int l;
    public final int m;
    public com.yunke.api.live.model.LivePlatform n;
    public com.yunke.api.live.model.RoomType o;

    static RoomFragment()
    {
        com.yunke.home.ui.main.room.RoomFragment.Companion = new com.yunke.home.ui.main.room.RoomFragment$Companion(0);
        return;
    }

    public RoomFragment()
    {
        kotlin.reflect.c v1_0 = kotlin.LazyThreadSafetyMode.NONE;
        com.yunke.api.live.model.RoomType v0_17 = kotlin.d.b(v1_0, new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.main.room.RoomViewModel), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$3(v0_17), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$4(0, v0_17), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$5(this, v0_17));
        com.yunke.api.live.model.RoomType v0_5 = kotlin.d.b(v1_0, new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$6(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$10(this, v0_5));
        com.yunke.api.live.model.RoomType v0_9 = kotlin.d.b(v1_0, new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$12(new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$11(this)));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$13(v0_9), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$14(0, v0_9), new com.yunke.home.ui.main.room.RoomFragment$special$$inlined$viewModels$default$15(this, v0_9));
        this.g = new com.yunke.home.ui.main.room.adapter.RoomInfoAdapter();
        this.l = 1;
        this.m = 10;
        this.n = com.yunke.api.live.model.LivePlatform.CUSTOM;
        this.o = com.yunke.api.live.model.RoomType.NORMAL;
        return;
    }

    public static synthetic void J(com.yunke.home.ui.main.room.RoomFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.main.room.RoomFragment.r0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.main.room.RoomFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.RoomFragment.t0(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.main.room.RoomFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.RoomFragment.s0(p0, p1);
        return;
    }

    private final void L0()
    {
        this.n0().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.room.RoomFragment$d(new com.yunke.home.ui.main.room.RoomFragment$subscribeData$1(this)));
        this.p0().l().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.room.RoomFragment$d(new com.yunke.home.ui.main.room.RoomFragment$subscribeData$2(this)));
        this.p0().q().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.room.RoomFragment$d(new com.yunke.home.ui.main.room.RoomFragment$subscribeData$3(this)));
        this.p0().p().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.room.RoomFragment$d(new com.yunke.home.ui.main.room.RoomFragment$subscribeData$4(this)));
        androidx.lifecycle.LiveData v0_9 = this.o0().B();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.main.room.RoomFragment$d v4_1 = new com.yunke.home.ui.main.room.RoomFragment$d;
        v4_1(new com.yunke.home.ui.main.room.RoomFragment$subscribeData$5(this));
        v0_9.observe(v1_3, v4_1);
        return;
    }

    public static synthetic void M(com.yunke.home.ui.main.room.RoomFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.RoomFragment.u0(p0, p1);
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.model.request.RoomInfo p1, int p2)
    {
        p0.k0(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.main.room.adapter.RoomInfoAdapter O(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        return p0.g;
    }

    public static final synthetic int P(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        return p0.m;
    }

    public static final synthetic com.yunke.home.ui.main.room.RoomViewModel Q(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        return p0.n0();
    }

    public static final synthetic com.yunke.api.live.model.LivePlatform R(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        return p0.n;
    }

    public static final synthetic com.yunke.home.ui.main.quick.QuickBroadcastingViewModel S(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        return p0.p0();
    }

    public static final synthetic boolean T(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        return p0.i;
    }

    public static final synthetic void U(com.yunke.home.ui.main.room.RoomFragment p0, String p1, com.yunke.api.live.model.LivePlatform p2)
    {
        p0.w0(p1, p2);
        return;
    }

    public static final synthetic void V(com.yunke.home.ui.main.room.RoomFragment p0, boolean p1)
    {
        p0.A0(p1);
        return;
    }

    public static final synthetic void W(com.yunke.home.ui.main.room.RoomFragment p0, boolean p1, java.util.List p2)
    {
        p0.B0(p1, p2);
        return;
    }

    public static final synthetic void X(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.api.live.model.LivePlatform p1)
    {
        p0.C0(p1);
        return;
    }

    public static final synthetic void Y(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p1)
    {
        p0.D0(p1);
        return;
    }

    public static final synthetic void Z(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.model.request.RoomInfo p1, int p2)
    {
        p0.E0(p1, p2);
        return;
    }

    public static final synthetic void a0(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.model.request.RoomInfo p1, int p2)
    {
        p0.F0(p1, p2);
        return;
    }

    public static final synthetic void b0(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.model.request.RoomInfo p1, int p2)
    {
        p0.G0(p1, p2);
        return;
    }

    public static final synthetic void c0(com.yunke.home.ui.main.room.RoomFragment p0, long p1)
    {
        p0.H0(p1);
        return;
    }

    public static final synthetic void d0(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.api.live.model.LivePlatform p1, com.yunke.home.ui.main.room.RoomFragment$CanvasRatio p2)
    {
        p0.I0(p1, p2);
        return;
    }

    public static final synthetic void e0(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.model.request.RoomInfo p1, int p2)
    {
        p0.J0(p1, p2);
        return;
    }

    public static final synthetic void f0(com.yunke.home.ui.main.room.RoomFragment p0)
    {
        p0.K0();
        return;
    }

    public static final synthetic void g0(com.yunke.home.ui.main.room.RoomFragment p0, boolean p1)
    {
        p0.M0(p1);
        return;
    }

    public static final synthetic void h0(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.home.model.request.RoomInfo p1, String p2, int p3)
    {
        p0.N0(p1, p2, p3);
        return;
    }

    private final void initView()
    {
        com.yunke.home.ui.main.room.h v1_4 = ((com.yunke.home.databinding.FragmentMainRoomBinding) this.getVb()).tvLiveStop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "tvLiveStop");
        x.c.n(v1_4, 0, new com.yunke.home.ui.main.room.RoomFragment$initView$1(this), 1, 0);
        ((com.yunke.home.databinding.FragmentMainRoomBinding) this.getVb()).tvDesc.setOnClickListener(new com.yunke.home.ui.main.room.f(this));
        ((com.yunke.home.databinding.FragmentMainRoomBinding) this.getVb()).tvLiveTitle.setOnClickListener(new com.yunke.home.ui.main.room.g(this));
        ((com.yunke.home.databinding.FragmentMainRoomBinding) this.getVb()).layoutPreLiveTask.setOnClickListener(new com.yunke.home.ui.main.room.h(this));
        return;
    }

    public static synthetic void j0(com.yunke.home.ui.main.room.RoomFragment p0, com.yunke.api.live.model.LivePlatform p1, com.yunke.api.live.model.RoomType p2, com.yunke.home.ui.main.room.RoomFragment$CanvasRatio p3, com.yunke.home.ui.main.room.RoomFragment$b p4, int p5, Object p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 0;
        }
        p0.i0(p1, p2, p3, p4);
        return;
    }

    private final com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel o0()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel) this.e.getValue());
    }

    public static final void r0(com.yunke.home.ui.main.room.RoomFragment p4, androidx.activity.result.ActivityResult p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        com.yunke.home.ui.main.room.RoomFragment$CanvasRatio v0_1 = p4.k;
        com.yunke.home.ui.main.room.RoomFragment$b v1_1 = 0;
        p4.k = 0;
        if ((v0_1 != null) && (p5.getResultCode() == -1)) {
            com.yunke.api.live.model.LivePlatform v5_1 = p5.getData();
            if (v5_1 != null) {
                v1_1 = v5_1.getStringExtra("scan_result");
            }
            if ((v1_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v1_1))) {
                com.yunke.home.ui.main.room.RoomFragment$b v1_2 = p4.x0(v1_1);
                if (v1_2 != null) {
                    p4.i0(v0_1.b(), com.yunke.api.live.model.RoomType.SPORT_GAME, v0_1.a(), v1_2);
                    return;
                } else {
                    android.content.Context v4_1 = p4.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v4_1, "二维码内容格式错误");
                    return;
                }
            } else {
                android.content.Context v4_2 = p4.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v4_2, "扫码结果为空");
                return;
            }
        } else {
            return;
        }
    }

    public static final void s0(com.yunke.home.ui.main.room.RoomFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.home.ui.videobank.play.VideoPlayFragment v4_2 = new com.yunke.home.ui.videobank.play.VideoPlayFragment();
        String v0_2 = new android.os.Bundle();
        v0_2.putString("uri", "https://yk-livem-cdn.yunkecn.com/livevideo/20241115/%E6%89%8B%E6%9C%BA%E7%AB%AF%E5%BC%80%E6%92%AD%E6%93%8D%E4%BD%9C.mp4");
        v4_2.setArguments(v0_2);
        v4_2.show(p3.getChildFragmentManager(), "VideoPlayFragment");
        return;
    }

    public static final void t0(com.yunke.home.ui.main.room.RoomFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Context v3_4 = ((com.yunke.home.databinding.FragmentMainRoomBinding) p2.getVb()).ivPreArrow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "ivPreArrow");
        if (!x.c.h(v3_4)) {
            p2.requireContext().startActivity(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.task.LiveTaskActivity));
            return;
        } else {
            return;
        }
    }

    public static final void u0(com.yunke.home.ui.main.room.RoomFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.requireContext().startActivity(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.task.LiveTaskActivity));
        return;
    }

    public final void A0(boolean p9)
    {
        int v0_0 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_0), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$showChoosePlatform$1(this, p9, 0), 3, 0);
        return;
    }

    public void B()
    {
        super.B();
        this.l = (this.l + 1);
        this.n0().h(this.l, this.m);
        return;
    }

    public final void B0(boolean p4, java.util.List p5)
    {
        android.content.Context v1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseRoomPlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseRoomPlatformDialog(v1, new com.yunke.home.ui.main.room.RoomFragment$showChoosePlatformDialog$chooseRoomPlatformDialog$1(this));
        v0_1.setData(p5);
        v0_1.R(new com.yunke.home.ui.main.room.RoomFragment$e(this, p4));
        com.lxj.xpopup.core.BasePopupView v3_2 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).i(v3_2).p(Boolean.FALSE).h(0).j(v3_2).k(0).o(0).d(v0_1).J();
        return;
    }

    public void C()
    {
        super.C();
        this.l = 1;
        this.p0().o();
        this.n0().i();
        return;
    }

    public final void C0(com.yunke.api.live.model.LivePlatform p4)
    {
        com.yunke.home.ui.main.room.RoomFragment$f v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog v0_1 = new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog(v1_0);
        v0_1.e0(new com.yunke.home.ui.main.room.RoomFragment$f(this, p4));
        com.lxj.xpopup.core.BasePopupView v3_2 = Boolean.TRUE;
        new y1.a$a(this.requireContext()).j(v3_2).i(v3_2).p(Boolean.FALSE).h(0).o(0).d(v0_1).J();
        return;
    }

    public final void D0(com.yunke.home.ui.dialog.ChooseRoomPlatformDialog p4)
    {
        com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1 v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog v0_1 = new com.yunke.home.ui.dialog.ChooseShopeePlatformDialog(v1_2);
        v0_1.T(com.yunke.home.data.HomeRepository.Companion.getTiktokVersionList(), this.p0().j());
        v0_1.U(new com.yunke.home.ui.main.room.RoomFragment$showChooseTiktokPlatform$chooseLabelPopView$1$1(this, p4));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).k(0).o(0).d(v0_1).J();
        return;
    }

    public final void E0(com.yunke.home.model.request.RoomInfo p6, int p7)
    {
        com.yunke.home.ui.main.room.RoomFragment$g v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_3 = p6.getName();
        String v3_2 = new StringBuilder();
        v3_2.append("确定要删除 \"");
        v3_2.append(v2_3);
        v3_2.append("\" 吗？");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, "删除直播间", v3_2.toString());
        v0_1.S(new com.yunke.home.ui.main.room.RoomFragment$g(this, p6, p7));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public s.b F(android.view.View p10, android.os.Bundle p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "view");
        String v11_1 = com.android.lib.base.ui.a.c;
        androidx.recyclerview.widget.RecyclerView v10_6 = ((androidx.recyclerview.widget.RecyclerView) p10.findViewById(v11_1));
        if (v10_6 != null) {
            v10_6.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 2));
        }
        if (v10_6 != null) {
            com.yunke.home.ui.main.room.RoomFragment v2_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            v10_6.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(2, com.android.lib.base.utils.j.b(v2_1, 10), 0));
        }
        this.g.G(new com.yunke.home.ui.main.room.RoomFragment$provideListImplementation$1(this));
        this.g.F(new com.yunke.home.ui.main.room.RoomFragment$provideListImplementation$2(this));
        this.g.H(new com.yunke.home.ui.main.room.RoomFragment$provideListImplementation$3(this));
        this.g.I(new com.yunke.home.ui.main.room.RoomFragment$provideListImplementation$4(this));
        com.yunke.home.ui.main.room.adapter.RoomInfoAdapter v3_3 = this.g;
        if (v10_6 == null) {
            androidx.recyclerview.widget.RecyclerView v10_5 = ((com.yunke.home.databinding.FragmentMainRoomBinding) this.getVb()).getRoot().findViewById(v11_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_5, "findViewById(...)");
            v10_6 = ((androidx.recyclerview.widget.RecyclerView) v10_5);
        }
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v3_3, v10_6, 1, 0, 8, 0);
    }

    public final void F0(com.yunke.home.model.request.RoomInfo p5, int p6)
    {
        com.yunke.home.ui.main.room.RoomFragment$h v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ChangeNameDialog v0_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v1_1, p5.getName(), "修改直播间名称");
        v0_1.T(new com.yunke.home.ui.main.room.RoomFragment$h(this, p5, p6));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).k(0).n(1).d(v0_1).J();
        return;
    }

    public final void G0(com.yunke.home.model.request.RoomInfo p6, int p7)
    {
        com.yunke.home.ui.main.room.RoomFragment$i v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        String v2_3 = p6.getName();
        String v3_2 = new StringBuilder();
        v3_2.append("确定要关闭 \"");
        v3_2.append(v2_3);
        v3_2.append("\" 的直播吗？");
        com.yunke.home.ui.dialog.DelDialog v0_1 = new com.yunke.home.ui.dialog.DelDialog(v1_2, "关播确认", v3_2.toString());
        v0_1.S(new com.yunke.home.ui.main.room.RoomFragment$i(this, p6, p7));
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void H0(long p3)
    {
        com.yunke.home.ui.main.room.RoomFragment$j v0_0 = this.h;
        if (v0_0 != null) {
            v0_0.cancel();
        }
        com.yunke.home.ui.main.room.RoomFragment$j v0_3 = new com.yunke.home.ui.main.room.RoomFragment$j(this, (p3 - System.currentTimeMillis()));
        v0_3.start();
        this.h = v0_3;
        return;
    }

    public final void I0(com.yunke.api.live.model.LivePlatform p2, com.yunke.home.ui.main.room.RoomFragment$CanvasRatio p3)
    {
        this.k = new com.yunke.home.ui.main.room.RoomFragment$a(p2, p3);
        androidx.activity.result.ActivityResultLauncher v2_1 = this.j;
        if (v2_1 != null) {
            v2_1.launch(new android.content.Intent(this.requireContext(), com.yunke.home.ui.qr.QRScanActivity));
        }
        return;
    }

    public final void J0(com.yunke.home.model.request.RoomInfo p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$stopLive$1(this, p7, p8, 0), 3, 0);
        return;
    }

    public final void K0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$stopTask$1(this, 0), 3, 0);
        return;
    }

    public final void M0(boolean p1)
    {
        this.i = p1;
        this.g.K(p1);
        return;
    }

    public final void N0(com.yunke.home.model.request.RoomInfo p8, String p9, int p10)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$updateRoomName$1(this, p8, p9, p10, 0), 3, 0);
        return;
    }

    public final void i0(com.yunke.api.live.model.LivePlatform p23, com.yunke.api.live.model.RoomType p24, com.yunke.home.ui.main.room.RoomFragment$CanvasRatio p25, com.yunke.home.ui.main.room.RoomFragment$b p26)
    {
        int v1_3;
        this.o = p24;
        int v1_11 = this.m0(p25);
        this.o0().O(((Number) v1_11.getFirst()).intValue(), ((Number) v1_11.getSecond()).intValue());
        int v2_21 = this.o;
        String v6_0 = 1;
        if (v2_21 != com.yunke.api.live.model.RoomType.CAMERA_SCENE) {
            if ((v2_21 != com.yunke.api.live.model.RoomType.SPORT_GAME) || (p26 == null)) {
                v1_3 = kotlin.collections.o.j();
            } else {
                com.yunke.api.studio.model.VideoComponent v8_3 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "toString(...)");
                int v7_5 = new com.yunke.api.live.model.VideoInfo(kotlin.text.t.B(v8_3, "-", "", 0, 4, 0), p26.b(), 0, p26.c(), 0, ((Number) v1_11.getFirst()).intValue(), ((Number) v1_11.getSecond()).intValue(), 4, 0);
                int v9_5 = java.util.UUID.randomUUID().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_5, "toString(...)");
                com.yunke.api.studio.model.VideoComponent v8_6 = new com.yunke.api.studio.model.VideoComponent(kotlin.text.t.B(v9_5, "-", "", 0, 4, 0), "视频图层1", kotlin.collections.o.o(new com.yunke.api.live.model.VideoInfo[] {v7_5})), 0, 0, 0, 0, 0, 0, 0, 0, 2040, 0);
                v8_6.setWidth(((float) ((Number) v1_11.getFirst()).intValue()));
                v8_6.setHeight(((float) ((Number) v1_11.getSecond()).intValue()));
                v8_6.setCanvasWidth(((Number) v1_11.getFirst()).intValue());
                v8_6.setCanvasHeight(((Number) v1_11.getSecond()).intValue());
                v8_6.setFullScreen(1);
                v8_6.setZIndex(1);
                v1_3 = kotlin.collections.n.e(v8_6);
            }
        } else {
            com.yunke.api.studio.model.VideoComponent v8_0 = java.util.UUID.randomUUID().toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_0, "toString(...)");
            int v7_1 = new com.yunke.api.studio.model.CameraComponent(kotlin.text.t.B(v8_0, "-", "", 0, 4, 0), "摄像头图层1", 0, 4, 0);
            v7_1.setWidth(((float) ((Number) v1_11.getFirst()).intValue()));
            v7_1.setHeight(((float) ((Number) v1_11.getSecond()).intValue()));
            v7_1.setCanvasWidth(((Number) v1_11.getFirst()).intValue());
            v7_1.setCanvasHeight(((Number) v1_11.getSecond()).intValue());
            v7_1.setFullScreen(1);
            v7_1.setZIndex(1);
            v1_3 = kotlin.collections.n.e(v7_1);
        }
        int v5_4;
        com.yunke.api.studio.model.VideoComponent v8_2 = v1_3;
        this.n = p23;
        int v1_7 = this.o0();
        int v2_18 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_18, "toString(...)");
        int v2_19 = kotlin.text.v.d1(v2_18, 4);
        com.yunke.api.live.model.RoomType v4_5 = new StringBuilder();
        v4_5.append("我的直播间-");
        v4_5.append(v2_19);
        int v2_20 = v4_5.toString();
        com.yunke.api.live.model.RoomType v4_6 = this.o;
        java.util.List v0_1 = 0;
        if (p26 == null) {
            v5_4 = 0;
        } else {
            v5_4 = p26.a();
        }
        if (p26 != null) {
            v0_1 = p26.b();
        }
        if (p23 != com.yunke.api.live.model.LivePlatform.XHS) {
            v6_0 = 0;
        }
        com.yunke.home.ui.liveStream.quicklive.studio.StudioViewModel.L(v1_7, 0, v2_20, p23, v4_6, v5_4, v0_1, v6_0, v8_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, "", 0, 392960, 0);
        return;
    }

    public final void k0(com.yunke.home.model.request.RoomInfo p7, int p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$deleteConfig$1(this, p7, p8, 0), 3, 0);
        return;
    }

    public final int l0(int p1)
    {
        return kotlin.ranges.a.d(((p1 / 4) * 4), 4);
    }

    public final kotlin.Pair m0(com.yunke.home.ui.main.room.RoomFragment$CanvasRatio p5)
    {
        int v5_4;
        int v0_2 = this.l0(com.android.lib.base.utils.i.b(this.requireContext()));
        int v5_13 = com.yunke.home.ui.main.room.RoomFragment$c.a[p5.ordinal()];
        if (v5_13 == 1) {
            v5_4 = k4.b.b(((((float) v0_2) / 1091567616) * 1098907648));
        } else {
            if (v5_13 == 2) {
                v5_4 = k4.b.b(((((float) v0_2) / 1098907648) * 1091567616));
            } else {
                if (v5_13 != 3) {
                    kotlin.NoWhenBranchMatchedException v4_1 = new kotlin.NoWhenBranchMatchedException;
                    v4_1();
                    throw v4_1;
                } else {
                    v5_4 = k4.b.b(((((float) v0_2) / 1082130432) * 1077936128));
                }
            }
        }
        return kotlin.f.a(Integer.valueOf(v0_2), Integer.valueOf(this.z0(v5_4)));
    }

    public final com.yunke.home.ui.main.room.RoomViewModel n0()
    {
        return ((com.yunke.home.ui.main.room.RoomViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p6)
    {
        String v6_2;
        super.onCreate(p6);
        Object[] v1_2 = this.hashCode();
        if (p6 == null) {
            v6_2 = 0;
        } else {
            v6_2 = 1;
        }
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("RoomFragment onCreate - hashCode: ");
        v3_1.append(v1_2);
        v3_1.append(", savedInstanceState: ");
        v3_1.append(v6_2);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v3_1.toString(), v1_1);
        this.q0();
        return;
    }

    public void onDestroyView()
    {
        int v0_0 = this.h;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.h = 0;
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        this.p0().h();
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.p0().m();
        this.p0().v();
        this.y0();
        this.c();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        androidx.activity.OnBackPressedDispatcher v2_2 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v3_1 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getViewLifecycleOwner(...)");
        v2_2.addCallback(v3_1, new com.yunke.home.ui.main.room.RoomFragment$onViewCreated$1(this));
        this.initView();
        this.L0();
        return;
    }

    public final com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p0()
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel) this.f.getValue());
    }

    public final void q0()
    {
        this.j = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.main.room.i(this));
        return;
    }

    public final boolean v0(String p4)
    {
        if ((!kotlin.text.t.F(p4, "rtmp://", 0, 2, 0)) && ((!kotlin.text.t.F(p4, "rtmps://", 0, 2, 0)) && ((!kotlin.text.t.F(p4, "http://", 0, 2, 0)) && (!kotlin.text.t.F(p4, "https://", 0, 2, 0))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void w0(String p7, com.yunke.api.live.model.LivePlatform p8)
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$loadAndOpenConfig$1(this, p7, p8, 0), 3, 0);
        return;
    }

    public final com.yunke.home.ui.main.room.RoomFragment$b x0(String p5)
    {
        com.yunke.home.ui.main.room.RoomFragment$b v2_2 = new org.json.JSONObject(p5);
        timber.log.Timber$a v5_4 = v2_2.optString("url");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "optString(...)");
        timber.log.Timber$a v5_1 = kotlin.text.StringsKt__StringsKt.T0(v5_4).toString();
        if (this.v0(v5_1)) {
            String v4_3 = v2_2.optString("title");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "optString(...)");
            String v4_5 = kotlin.text.StringsKt__StringsKt.T0(v4_3).toString();
            if (v4_5.length() == 0) {
                v4_5 = "赛事直播";
            }
            com.yunke.home.ui.main.room.RoomFragment$b v2_1 = v2_2.optString("cover");
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "optString(...)");
            return new com.yunke.home.ui.main.room.RoomFragment$b(v5_1, v4_5, kotlin.text.StringsKt__StringsKt.T0(v2_1).toString());
        } else {
            return 0;
        }
    }

    public final void y0()
    {
        int v0_0 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_0), 0, 0, new com.yunke.home.ui.main.room.RoomFragment$refreshLivingState$1(this, 0), 3, 0);
        return;
    }

    public final int z0(int p1)
    {
        return kotlin.ranges.a.d((((p1 + 2) / 4) * int v0_0), 4);
    }
}
