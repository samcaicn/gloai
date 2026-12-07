package com.yunke.home.ui.liveStream.checker;
public final class RemoteLiveCheckSuccessFragment extends com.android.lib.base.fragment.BaseUIDialogFragment {
    public static final com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$Companion Companion;
    public android.os.CountDownTimer g;
    public final kotlin.c h;
    public com.yunke.api.live.model.LiveInfo i;

    static RemoteLiveCheckSuccessFragment()
    {
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.Companion = new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$Companion(0);
        return;
    }

    public RemoteLiveCheckSuccessFragment()
    {
        kotlin.c v0_3 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$special$$inlined$viewModels$default$1(this)));
        this.h = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel), new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$special$$inlined$viewModels$default$3(v0_3), new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$special$$inlined$viewModels$default$4(0, v0_3), new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$special$$inlined$viewModels$default$5(this, v0_3));
        return;
    }

    public static synthetic void B(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment.J(p0, p1);
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo C(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.home.databinding.FragmentLiveCheckSuccessBinding D(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        return ((com.yunke.home.databinding.FragmentLiveCheckSuccessBinding) p0.getVb());
    }

    public static final synthetic com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel E(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        return p0.G();
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p0)
    {
        p0.H();
        return;
    }

    private final com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel G()
    {
        return ((com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel) this.h.getValue());
    }

    private final void H()
    {
        com.yunke.api.live.model.LivePlatform v2 = com.yunke.api.live.model.LivePlatform.XHS;
        com.yunke.api.live.model.LivePlatform v4 = com.yunke.api.live.model.LivePlatform.TB;
        String v7_1 = kotlin.collections.o.m(new com.yunke.api.live.model.LivePlatform[] {com.yunke.api.live.model.LivePlatform.DY, com.yunke.api.live.model.LivePlatform.FACEBOOK})).iterator();
        while (v7_1.hasNext()) {
            String v0_4 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(((com.yunke.api.live.model.LivePlatform) v7_1.next()));
            if (v0_4.length() != 0) {
                com.yunke.base.utils.RootUtils.o(v0_4);
            } else {
                return;
            }
        }
        com.yunke.base.utils.RootUtils.o("com.zhiliaoapp.musically");
        com.yunke.base.utils.RootUtils.o("com.ss.android.ugc.trill");
        com.yunke.base.utils.RootUtils.o("com.shopee.id");
        return;
    }

    private final void I()
    {
        ((com.yunke.home.databinding.FragmentLiveCheckSuccessBinding) this.getVb()).ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.checker.n(this));
        ((com.yunke.home.databinding.FragmentLiveCheckSuccessBinding) this.getVb()).tvTime.setText("5s");
        com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$a v0_3 = new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$a(this);
        if (com.yunke.base.utils.DeviceBrandUtil.a.h()) {
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment$setupViews$2(this, 0), 3, 0);
        }
        v0_3.start();
        this.g = v0_3;
        return;
    }

    public static final void J(com.yunke.home.ui.liveStream.checker.RemoteLiveCheckSuccessFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.G().s();
        com.yunke.api.live.LiveService v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v0_0 = p1.i;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v0_0 = 0;
        }
        v2_4.stopTask(v0_0);
        p1.dismiss();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_3;
        super.onCreate(p2);
        this.setStyle(1, com.yunke.home.R$style.TransparentDialog);
        int v2_5 = this.getArguments();
        if (v2_5 == 0) {
            v2_3 = 0;
        } else {
            v2_3 = ((com.yunke.api.live.model.LiveInfo) v2_5.getParcelable("live_info"));
        }
        if (v2_3 != 0) {
            this.i = v2_3;
            v2_3.setComponents(v2_3.syncContentToComponents());
            this.setCancelable(0);
            return;
        } else {
            this.dismiss();
            return;
        }
    }

    public android.app.Dialog onCreateDialog(android.os.Bundle p6)
    {
        android.app.Dialog v6_1 = super.onCreateDialog(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "onCreateDialog(...)");
        android.view.Window v0_4 = new android.view.WindowManager$LayoutParams();
        int v5_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
        int v5_2 = ((int) (((double) com.android.lib.base.utils.c.a.b(v5_3)) * 4605380978949069210));
        v0_4.width = v5_2;
        v0_4.height = -2;
        v0_4.flags = 24;
        v6_1.setCanceledOnTouchOutside(0);
        android.view.Window v0_2 = v6_1.getWindow();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        v0_2.setLayout(v5_2, -2);
        return v6_1;
    }

    public void onDestroyView()
    {
        android.os.CountDownTimer v0 = this.g;
        if (v0 != null) {
            v0.cancel();
        }
        super.onDestroyView();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.I();
        return;
    }
}
