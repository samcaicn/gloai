package com.yunke.home.ui.liveStream.audio.remote.bygroup;
public final class ChooseRemoteAudioTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final java.util.List e;
    public int f;

    public ChooseRemoteAudioTabFragment()
    {
        com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$activityViewModels$default$1 v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        java.util.ArrayList v0_12 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$3(v0_12), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$4(0, v0_12), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$5(this, v0_12));
        java.util.ArrayList v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.audio.ChooseViewModel), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$special$$inlined$activityViewModels$default$3(this));
        this.e = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel B(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0)
    {
        return p0.H();
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0)
    {
        p0.J();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0, int p1, int p2)
    {
        p0.M(p1, p2);
        return;
    }

    private final com.yunke.home.ui.liveStream.audio.ChooseViewModel G()
    {
        return ((com.yunke.home.ui.liveStream.audio.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel H()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.d.getValue());
    }

    private final com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel I()
    {
        return ((com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel) this.b.getValue());
    }

    private final void J()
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
        v0_2.setAdapter(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$a(this));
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

    private final void K()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$initViewPager$2(this));
        return;
    }

    private final void L()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvTitle.setText(this.getString(com.yunke.home.R$string.home_choose_remote_audio));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.C("设置顺序");
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.y(3);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.w(com.yunke.home.R$drawable.icon_set_sequece);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$c(this));
        android.widget.ImageView v1_5 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "tvConfirm");
        x.c.n(v1_5, 0, new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$setupViews$2(this), 1, 0);
        this.M(0, 0);
        return;
    }

    private final void M(int p3, int p4)
    {
        String v4_1 = (p4 / 60);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("共计<font color=\'#0375FF\'>");
        v0_1.append(p3);
        v0_1.append("</font>个语音 可播放<font color=\'#0375FF\'>");
        v0_1.append(v4_1);
        v0_1.append("</font>分钟");
        android.text.Spanned v3_2 = android.text.Html.fromHtml(v0_1.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "fromHtml(...)");
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvBottomMsg.setText(v3_2);
        return;
    }

    private final void O()
    {
        this.G().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$b(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.I().h();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$b v4_1 = new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$b;
        v4_1(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.audio.ChooseViewModel z(com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment p0)
    {
        return p0.G();
    }

    public final void N()
    {
        int v0_7 = this.G().c();
        boolean v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        com.yunke.home.ui.liveStream.audio.sequence.ChooseAudioSequenceSettingDialogFragment2 v1_1 = new com.yunke.home.ui.liveStream.audio.sequence.ChooseAudioSequenceSettingDialogFragment2(v2_2);
        v1_1.a0(v0_7, this.G().a());
        v1_1.b0(new com.yunke.home.ui.liveStream.audio.remote.bygroup.ChooseRemoteAudioTabFragment$d(this));
        com.lxj.xpopup.core.BasePopupView v4_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v4_2).p(v4_2).h(0).o(0).k(0).d(v1_1).J();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p5, android.os.Bundle p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        super.onViewCreated(p5, p6);
        this.G().d(com.yunke.home.ui.liveStream.QuickLiveViewModel.J(this.H(), 1, 0, 2, 0));
        this.L();
        this.O();
        this.I().f();
        return;
    }
}
