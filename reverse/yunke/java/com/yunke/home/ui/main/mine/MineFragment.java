package com.yunke.home.ui.main.mine;
public final class MineFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final kotlin.c b;
    public com.yunke.api.home.model.HBXBindInfo c;
    public androidx.activity.result.ActivityResultLauncher d;
    public j4.l e;
    public String f;
    public boolean g;
    public boolean h;

    public MineFragment()
    {
        String v0_7 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.main.mine.MineViewModel), new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$viewModels$default$3(v0_7), new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$viewModels$default$4(0, v0_7), new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$viewModels$default$5(this, v0_7));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.MainViewModel), new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.main.mine.MineFragment$special$$inlined$activityViewModels$default$3(this));
        this.f = "";
        return;
    }

    public static synthetic void A(com.yunke.home.ui.main.mine.MineFragment p0)
    {
        com.yunke.home.ui.main.mine.MineFragment.W(p0);
        return;
    }

    public static synthetic void B(android.widget.CompoundButton p0, boolean p1)
    {
        com.yunke.home.ui.main.mine.MineFragment.X(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.main.mine.MineFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.mine.MineFragment.Y(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.main.mine.MineFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.main.mine.MineFragment.V(p0, p1);
        return;
    }

    public static synthetic void E(android.view.View p0)
    {
        com.yunke.home.ui.main.mine.MineFragment.a0(p0);
        return;
    }

    public static final synthetic com.yunke.api.home.model.HBXBindInfo F(com.yunke.home.ui.main.mine.MineFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.MainViewModel G(com.yunke.home.ui.main.mine.MineFragment p0)
    {
        return p0.R();
    }

    public static final synthetic com.yunke.home.ui.main.mine.MineViewModel H(com.yunke.home.ui.main.mine.MineFragment p0)
    {
        return p0.S();
    }

    public static final synthetic void I(com.yunke.home.ui.main.mine.MineFragment p0, boolean p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.main.mine.MineFragment p0, com.yunke.api.home.model.HBXBindInfo p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.main.mine.MineFragment p0, boolean p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.main.mine.MineFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.main.mine.MineFragment p0)
    {
        p0.b0();
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.main.mine.MineFragment p0, j4.l p1)
    {
        p0.e0(p1);
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.main.mine.MineFragment p0, boolean p1)
    {
        p0.g0(p1);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.main.mine.MineFragment p0)
    {
        p0.h0();
        return;
    }

    private final void U()
    {
        this.d = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.main.mine.f(this));
        return;
    }

    public static final void V(com.yunke.home.ui.main.mine.MineFragment p3, androidx.activity.result.ActivityResult p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if (p4.getResultCode() == -1) {
            com.android.lib.base.utils.l v4_1;
            com.android.lib.base.utils.l v4_3 = p4.getData();
            if (v4_3 == null) {
                v4_1 = 0;
            } else {
                v4_1 = v4_3.getStringExtra("scan_result");
            }
            if ((v4_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v4_1))) {
                j4.l v0_3 = p3.e;
                if (v0_3 != null) {
                    v0_3.invoke(v4_1);
                }
            } else {
                j4.l v0_4 = p3.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_4, "扫描失败");
            }
        }
        p3.e = 0;
        return;
    }

    public static final void W(com.yunke.home.ui.main.mine.MineFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.S().h();
        return;
    }

    public static final void X(android.widget.CompoundButton p1, boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        p1.performHapticFeedback(1);
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().showDebugWindow(p2);
        return;
    }

    public static final void Y(com.yunke.home.ui.main.mine.MineFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.requireContext().startActivity(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.task.LiveTaskActivity));
        return;
    }

    public static final void Z(com.yunke.home.ui.main.mine.MineFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (com.yunke.api.home.DigitalPersonConfigManager.a.h()) {
            if (!p1.h) {
                p1.c0();
                return;
            } else {
                p1.d0();
                return;
            }
        } else {
            void v1_1 = p1.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v1_1, "您暂未开启数字人，请联系管理员");
            return;
        }
    }

    public static final void a0(android.view.View p0)
    {
        return;
    }

    private final void c0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineFragment$showDigitalPersonConfigDialog$1(this, 0), 3, 0);
        return;
    }

    private final void f0()
    {
        this.S().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.mine.MineFragment$a(new com.yunke.home.ui.main.mine.MineFragment$subscribeData$1(this)));
        this.S().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.mine.MineFragment$a(new com.yunke.home.ui.main.mine.MineFragment$subscribeData$2(this)));
        this.R().C().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.mine.MineFragment$a(new com.yunke.home.ui.main.mine.MineFragment$subscribeData$3(this)));
        this.R().E().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.main.mine.MineFragment$a(new com.yunke.home.ui.main.mine.MineFragment$subscribeData$4(this)));
        androidx.lifecycle.LiveData v0_9 = this.S().i();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.main.mine.MineFragment$a v4_1 = new com.yunke.home.ui.main.mine.MineFragment$a;
        v4_1(new com.yunke.home.ui.main.mine.MineFragment$subscribeData$5(this));
        v0_9.observe(v1_3, v4_1);
        return;
    }

    private final void initView()
    {
        androidx.appcompat.widget.AppCompatTextView v1_9;
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).srlRefresh.setOnRefreshListener(new com.yunke.home.ui.main.mine.a(this));
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).switchFloatWindow.setOnCheckedChangeListener(new com.yunke.home.ui.main.mine.b());
        androidx.appcompat.widget.AppCompatTextView v1_17 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvFloatWindow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_17, "tvFloatWindow");
        x.c.n(v1_17, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$3(this), 1, 0);
        androidx.appcompat.widget.AppCompatTextView v1_25 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).rowFloatWindow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_25, "rowFloatWindow");
        String v3_6 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).switchFloatWindow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "switchFloatWindow");
        x.c.c(v1_25, v3_6);
        androidx.appcompat.widget.AppCompatTextView v1_29 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).rowFloatWindow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_29, "rowFloatWindow");
        long v2_11 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvFloatWindow;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "tvFloatWindow");
        x.c.c(v1_29, v2_11);
        this.T();
        androidx.appcompat.widget.AppCompatTextView v1_31 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvCheckUpgrade;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_31, "tvCheckUpgrade");
        x.c.n(v1_31, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$4(this), 1, 0);
        androidx.appcompat.widget.AppCompatTextView v1_32 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvDeviceInfo;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_32, "tvDeviceInfo");
        x.c.n(v1_32, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$5(this), 1, 0);
        androidx.appcompat.widget.AppCompatTextView v1_33 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvLiveDigitalPerson;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_33, "tvLiveDigitalPerson");
        x.c.n(v1_33, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$6(this), 1, 0);
        androidx.appcompat.widget.AppCompatTextView v1_34 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).ivMinePhoto;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_34, "ivMinePhoto");
        x.c.n(v1_34, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$7(this), 1, 0);
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvMineLive.setOnClickListener(new com.yunke.home.ui.main.mine.c(this));
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvDigitalPerson.setOnClickListener(new com.yunke.home.ui.main.mine.d(this));
        androidx.appcompat.widget.AppCompatTextView v1_1 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvClearCache;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvClearCache");
        x.c.n(v1_1, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$10(this), 1, 0);
        String v0_5 = com.yunke.base.YKAppContext.Companion;
        if (v0_5.getContext().getEnvironmentProvider().a().getEnv() != 99) {
            String v3_1 = new Object[0];
            timber.log.Timber.a.k("当前非正式环境", v3_1);
            v1_9 = "-test";
        } else {
            String v3_2 = new Object[0];
            timber.log.Timber.a.k("当前是正式环境", v3_2);
            v1_9 = "";
        }
        String v0_11;
        long v2_5 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvVersion;
        String v3_3 = com.blankj.utilcode.util.d.e();
        com.yunke.home.ui.main.mine.MineFragment$initView$14 v4_2 = com.blankj.utilcode.util.d.c();
        int v5_1 = new StringBuilder();
        v5_1.append("V");
        v5_1.append(v3_3);
        v5_1.append(v1_9);
        v5_1.append("(");
        v5_1.append(v4_2);
        v5_1.append(")");
        v2_5.setText(v5_1.toString());
        this.Q();
        if (!v0_5.getContext().getLiveService().isPlayOnline()) {
            v0_11 = "本地播放";
        } else {
            v0_11 = "在线播放";
        }
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvPushTypeValue.setText(v0_11);
        androidx.appcompat.widget.AppCompatTextView v1_18 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvDatasetManage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_18, "tvDatasetManage");
        x.c.n(v1_18, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$11(this), 1, 0);
        androidx.appcompat.widget.AppCompatTextView v1_19 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvPushType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_19, "tvPushType");
        x.c.n(v1_19, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$12(this), 1, 0);
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).ivUserHeader.setOnClickListener(new com.yunke.home.ui.main.mine.e());
        androidx.appcompat.widget.AppCompatTextView v1_22 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvSettings;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_22, "tvSettings");
        x.c.n(v1_22, 0, new com.yunke.home.ui.main.mine.MineFragment$initView$14(this), 1, 0);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.main.mine.MineFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.main.mine.MineFragment.Z(p0, p1);
        return;
    }

    public final void Q()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1(this, 0), 3, 0);
        return;
    }

    public final com.yunke.home.ui.MainViewModel R()
    {
        return ((com.yunke.home.ui.MainViewModel) this.b.getValue());
    }

    public final com.yunke.home.ui.main.mine.MineViewModel S()
    {
        return ((com.yunke.home.ui.main.mine.MineViewModel) this.a.getValue());
    }

    public final void T()
    {
        String v0_4 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvBackOldVersion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "tvBackOldVersion");
        x.c.s(v0_4, 0);
        y.d v2_2 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).switchBackOldVersion;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
        x.c.s(v2_2, 0);
        v2_2.setOnCheckedChangeListener(0);
        v2_2.setChecked(0);
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("home_use_old_version_quick_broadcast", 0);
        return;
    }

    public final void b0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineFragment$showDeviceInfoDialog$1(this, 0), 3, 0);
        return;
    }

    public final void d0()
    {
        y1.a$a v0_3 = new y1.a$a(this.requireContext()).n(1).j(Boolean.TRUE);
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
        v0_3.d(new com.yunke.home.ui.dialog.CommonDialog(v2, "解绑确认", "确定要解除数字人配置绑定吗？", 0, "取消", "确定", com.yunke.home.ui.main.mine.MineFragment$showUnbindConfirmDialog$1.INSTANCE, new com.yunke.home.ui.main.mine.MineFragment$showUnbindConfirmDialog$2(this), 0, 264, 0)).J();
        return;
    }

    public final void e0(j4.l p3)
    {
        this.e = p3;
        android.content.Intent v3_2 = new android.content.Intent(this.requireContext(), com.yunke.home.ui.qr.QRScanActivity);
        androidx.activity.result.ActivityResultLauncher v2_1 = this.d;
        if (v2_1 != null) {
            v2_1.launch(v3_2);
        }
        return;
    }

    public final void g0(boolean p10)
    {
        if ((p10 == null) || (android.text.TextUtils.isEmpty(this.f))) {
            android.content.Context v0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0, "requireContext(...)");
            com.yunke.home.model.vo.ChooseRobotVO v2_1 = new com.yunke.home.model.vo.ChooseRobotVO(0, 0, 0, 0, 15, 0);
            v2_1.setRobotId(this.f);
            v2_1.setFromOnly(this.g);
            com.yunke.home.ui.newai.agents.AgentsChooseActivity.Companion.start(v0, v2_1);
            return;
        } else {
            return;
        }
    }

    public final void h0()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineFragment$unbindHBXConfig$1(this, 0), 3, 0);
        return;
    }

    public void onResume()
    {
        super.onResume();
        this.S().l();
        this.R().B();
        this.S().f();
        this.S().h();
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.mine.MineFragment$onResume$1(this, 0), 3, 0);
        androidx.appcompat.widget.AppCompatTextView v0_5 = ((com.yunke.home.databinding.FragmentMainMineBinding) this.getVb()).tvDigitalPerson;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "tvDigitalPerson");
        x.c.s(v0_5, com.yunke.api.home.DigitalPersonConfigManager.a.h());
        this.T();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.U();
        this.initView();
        this.f0();
        return;
    }
}
