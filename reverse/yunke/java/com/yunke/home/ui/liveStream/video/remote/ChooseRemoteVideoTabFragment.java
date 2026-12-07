package com.yunke.home.ui.liveStream.video.remote;
public final class ChooseRemoteVideoTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$Companion Companion;
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final java.util.List e;
    public int f;
    public boolean g;

    static ChooseRemoteVideoTabFragment()
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment.Companion = new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$Companion(0);
        return;
    }

    public ChooseRemoteVideoTabFragment()
    {
        com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$activityViewModels$default$1 v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_13 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$3(v0_13), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$4(0, v0_13), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$5(this, v0_13));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.ChooseViewModel), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$special$$inlined$activityViewModels$default$3(this));
        this.e = new java.util.ArrayList();
        this.g = 1;
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel B(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0)
    {
        return p0.I();
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0)
    {
        p0.L();
        return;
    }

    public static final synthetic boolean E(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0, int p1, int p2)
    {
        p0.N(p1, p2);
        return;
    }

    private final com.yunke.home.ui.liveStream.video.ChooseViewModel H()
    {
        return ((com.yunke.home.ui.liveStream.video.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel I()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.d.getValue());
    }

    private final com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel J()
    {
        return ((com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel) this.b.getValue());
    }

    private final void K()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.a = v0_1;
        v0_1.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdapter(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_8 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_8.setNavigator(v1_2);
        return;
    }

    private final void L()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$initViewPager$2(this));
        return;
    }

    private final void M()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvTitle.setText(this.getString(com.yunke.home.R$string.home_choose_remote_video));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.C("设置顺序");
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$c(this));
        android.widget.ImageView v1_3 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvConfirm");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$setupViews$2(this), 1, 0);
        this.N(0, 0);
        return;
    }

    private final void N(int p3, int p4)
    {
        String v4_1 = (p4 / 60);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("共计<font color=\'#0375FF\'>");
        v0_1.append(p3);
        v0_1.append("</font>个视频\n可播放<font color=\'#0375FF\'>");
        v0_1.append(v4_1);
        v0_1.append("</font>分钟");
        android.text.Spanned v3_2 = android.text.Html.fromHtml(v0_1.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "fromHtml(...)");
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvBottomMsg.setText(v3_2);
        return;
    }

    private final void P()
    {
        this.H().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$b(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.J().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$b v4_1 = new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$b;
        v4_1(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.ChooseViewModel z(com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment p0)
    {
        return p0.H();
    }

    public final void O()
    {
        int v0_7 = this.H().e();
        boolean v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2 v1_1 = new com.yunke.home.ui.liveStream.video.sequence.ChooseVideoSequenceSettingDialogFragment2(v2_2);
        v1_1.X(v0_7, this.H().a());
        v1_1.Y(new com.yunke.home.ui.liveStream.video.remote.ChooseRemoteVideoTabFragment$d(this));
        com.lxj.xpopup.core.BasePopupView v4_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v4_2).p(v4_2).h(0).o(0).k(0).d(v1_1).J();
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.transition.Transition v3_5;
        super.onCreate(p3);
        androidx.transition.Transition v3_4 = this.getArguments();
        if (v3_4 == null) {
            v3_5 = this.g;
        } else {
            v3_5 = v3_4.getBoolean("background_video", 1);
        }
        this.g = v3_5;
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.H().f(this.I().L(1, this.g));
        this.M();
        this.P();
        this.J().d();
        return;
    }
}
