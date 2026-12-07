package com.yunke.home.ui.main.router;
public final class HomeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public boolean a;
    public final kotlin.c b;
    public final kotlin.c c;
    public boolean d;

    public HomeFragment()
    {
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.MainViewModel), new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$activityViewModels$default$3(this));
        kotlin.c v0_4 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$viewModels$default$1(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.main.router.HomeVideoModel), new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$viewModels$default$3(v0_4), new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$viewModels$default$4(0, v0_4), new com.yunke.home.ui.main.router.HomeFragment$special$$inlined$viewModels$default$5(this, v0_4));
        return;
    }

    private final com.yunke.home.ui.MainViewModel G()
    {
        return ((com.yunke.home.ui.MainViewModel) this.b.getValue());
    }

    private final void K()
    {
        androidx.lifecycle.LiveData v0_1 = this.F().c();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.main.router.HomeFragment$a v3_1 = new com.yunke.home.ui.main.router.HomeFragment$a;
        v3_1(new com.yunke.home.ui.main.router.HomeFragment$subscribeData$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static final synthetic void z(com.yunke.home.ui.main.router.HomeFragment p0)
    {
        p0.J();
        return;
    }

    public final void A()
    {
        int v0_0 = com.yunke.base.YKAppContext.Companion;
        if (!com.android.lib.base.utils.a.g(v0_0.getContext(), i2.a.a.a(v0_0.getContext()))) {
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.router.HomeFragment$checkAccessibilityService$1(this, 0), 3, 0);
        }
        return;
    }

    public final void B()
    {
        if ((this.requireContext().checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) && (this.requireContext().checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0)) {
            return;
        } else {
            com.yunke.base.utils.WorkPhonePermissionsUtil.a.f(com.yunke.base.YKAppContext.Companion.getContext());
            return;
        }
    }

    public final void C()
    {
        this.F().b();
        return;
    }

    public final void D()
    {
        if (com.yunke.base.utils.DeviceBrandUtil.a.k()) {
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.router.HomeFragment$checkLiveProcessRoot$1(this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void E()
    {
        y1.a$a v0_7 = this.requireContext().getSystemService("alarm");
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7, "null cannot be cast to non-null type android.app.AlarmManager");
        if (!androidx.core.app.AlarmManagerCompat.canScheduleExactAlarms(((android.app.AlarmManager) v0_7))) {
            int v2_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
            com.lxj.xpopup.core.BasePopupView v13_2 = Boolean.FALSE;
            new y1.a$a(this.requireContext()).i(v13_2).p(v13_2).h(0).n(1).o(0).k(0).j(v13_2).d(new com.yunke.home.ui.dialog.CommonDialog(v2_0, "提示", "云端任务需要精准闹钟权限，请开启闹钟权限", 1, 0, 0, 0, new com.yunke.home.ui.main.router.HomeFragment$checkPermissions$dialogView$1(this), 0, 368, 0)).J();
        }
        return;
    }

    public final com.yunke.home.ui.main.router.HomeVideoModel F()
    {
        return ((com.yunke.home.ui.main.router.HomeVideoModel) this.c.getValue());
    }

    public final void H()
    {
        if (!this.a) {
            androidx.fragment.app.FragmentTransaction v0_4 = this.getChildFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "beginTransaction(...)");
            androidx.fragment.app.FragmentManager v9_1 = this.getChildFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "getChildFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_1, v0_4), new com.yunke.home.ui.main.room.RoomFragment(), 0, 0, 2, 0);
            v0_4.commit();
            return;
        } else {
            androidx.fragment.app.FragmentTransaction v0_2 = this.getChildFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "beginTransaction(...)");
            androidx.fragment.app.FragmentManager v9_2 = this.getChildFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getChildFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.h(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_2, v0_2), new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment(), 0, 0, 2, 0);
            v0_2.commit();
            return;
        }
    }

    public final void I()
    {
        if (!this.d) {
            this.d = 1;
            if (android.os.Build$VERSION.SDK_INT >= 31) {
                this.E();
            }
            this.B();
            this.A();
            this.C();
            this.D();
            com.yunke.base.utils.r.a.b();
            return;
        } else {
            return;
        }
    }

    public final void J()
    {
        Boolean v1_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        Boolean v1_3 = Boolean.FALSE;
        int v2_0 = 0;
        new y1.a$a(this.requireContext()).i(Boolean.TRUE).p(v1_3).h(0).n(1).o(v2_0).k(v2_0).j(v1_3).d(new com.yunke.home.ui.dialog.CommonDialog(v1_2, "权限提示", "检测到未获取 su 权限，部分功能可能无法正常使用。请配置权限。", 0, 0, "我知道了", 0, 0, 0, 464, 0)).J();
        return;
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
        v2_1.append("HomeFragment onCreate - hashCode: ");
        v2_1.append(v4_3);
        v2_1.append(", savedInstanceState: ");
        v2_1.append(v5_2);
        Object[] v5_1 = new Object[0];
        timber.log.Timber.a.a(v2_1.toString(), v5_1);
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.api.home.UserConfigSyncManager.a.r();
        this.G().t(0);
        boolean v0_3 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().getBoolean("home_use_old_version_quick_broadcast", 0);
        if ((this.getView() != null) && (this.a != v0_3)) {
            Object[] v1_0 = new Object[0];
            timber.log.Timber.a.a("navigateToTargetFragment", v1_0);
            this.a = v0_3;
            this.H();
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        if (p3 == null) {
            com.yunke.api.home.UserConfigSyncManager.a.q();
            this.I();
            this.H();
        }
        this.K();
        return;
    }
}
