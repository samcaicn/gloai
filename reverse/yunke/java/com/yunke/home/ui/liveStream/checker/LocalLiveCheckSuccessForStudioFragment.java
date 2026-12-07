package com.yunke.home.ui.liveStream.checker;
public final class LocalLiveCheckSuccessForStudioFragment extends com.android.lib.base.fragment.BaseUIDialogFragment {
    public static final com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$Companion Companion;
    public final kotlin.c g;
    public android.os.CountDownTimer h;
    public com.yunke.api.live.model.LiveInfo i;

    static LocalLiveCheckSuccessForStudioFragment()
    {
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment.Companion = new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$Companion(0);
        return;
    }

    public LocalLiveCheckSuccessForStudioFragment()
    {
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel), new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static synthetic void B(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment.L(p0, p1);
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p0)
    {
        p0.H();
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveInfo D(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.home.databinding.FragmentLiveCheckSuccessBinding E(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p0)
    {
        return ((com.yunke.home.databinding.FragmentLiveCheckSuccessBinding) p0.getVb());
    }

    public static final synthetic com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel F(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p0)
    {
        return p0.I();
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p0)
    {
        p0.J();
        return;
    }

    private final com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel I()
    {
        return ((com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel) this.g.getValue());
    }

    private final void K()
    {
        ((com.yunke.home.databinding.FragmentLiveCheckSuccessBinding) this.getVb()).ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.checker.d(this));
        ((com.yunke.home.databinding.FragmentLiveCheckSuccessBinding) this.getVb()).tvTime.setText("5s");
        com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$a v0_3 = new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$a(this);
        if (com.yunke.base.utils.DeviceBrandUtil.a.h()) {
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment$setupViews$2(this, 0), 3, 0);
        }
        v0_3.start();
        this.h = v0_3;
        return;
    }

    public static final void L(com.yunke.home.ui.liveStream.checker.LocalLiveCheckSuccessForStudioFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel v2_4 = com.yunke.base.YKAppContext.Companion.getContext().getLiveService();
        int v0_0 = p1.i;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
            v0_0 = 0;
        }
        v2_4.stopTask(v0_0);
        p1.I().M();
        p1.H();
        return;
    }

    public final void H()
    {
        androidx.fragment.app.FragmentManager v0 = this.getParentFragmentManager();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putBoolean("result_key_exit_studio", 1);
        v0.setFragmentResult("request_key_exit_studio", v1_1);
        this.dismiss();
        return;
    }

    public final void J()
    {
        com.yunke.api.live.model.LivePlatform v2 = com.yunke.api.live.model.LivePlatform.XHS;
        com.yunke.api.live.model.LivePlatform v4 = com.yunke.api.live.model.LivePlatform.TB;
        com.yunke.api.live.model.LivePlatform v6 = com.yunke.api.live.model.LivePlatform.PDD;
        String v8_1 = kotlin.collections.o.m(new com.yunke.api.live.model.LivePlatform[] {com.yunke.api.live.model.LivePlatform.DY, com.yunke.api.live.model.LivePlatform.FACEBOOK})).iterator();
        while (v8_1.hasNext()) {
            String v0_4 = com.yunke.api.live.model.LivePlatformKt.getLivePlatformPackage(((com.yunke.api.live.model.LivePlatform) v8_1.next()));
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
        int v0_0 = this.h;
        if (v0_0 != 0) {
            v0_0.cancel();
        }
        this.h = 0;
        super.onDestroyView();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.home.YKHomeUIService.Companion.getInstance().h(1);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.K();
        return;
    }
}
