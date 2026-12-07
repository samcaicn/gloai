package com.yunke.home.ui.liveStream.audio.studio;
public final class ChooseRemoteAudioTabForStudioFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final java.util.List d;
    public int e;

    public ChooseRemoteAudioTabForStudioFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        java.util.ArrayList v0_9 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$3(v0_9), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$4(0, v0_9), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$5(this, v0_9));
        java.util.ArrayList v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.audio.ChooseViewModel), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void B(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0)
    {
        p0.H();
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0, int p1, int p2)
    {
        p0.K(p1, p2);
        return;
    }

    private final com.yunke.home.ui.liveStream.audio.ChooseViewModel F()
    {
        return ((com.yunke.home.ui.liveStream.audio.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel G()
    {
        return ((com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel) this.b.getValue());
    }

    private final void H()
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
        v0_2.setAdapter(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$a(this));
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

    private final void I()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$initViewPager$2(this));
        return;
    }

    private final void J()
    {
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvTitle.setText(this.getString(com.yunke.home.R$string.home_choose_remote_audio));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.C(0);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.x(0);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$c(this));
        android.widget.ImageView v1_3 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvConfirm");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$setupViews$2(this), 1, 0);
        this.K(0, 0);
        return;
    }

    private final void K(int p3, int p4)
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

    private final void L()
    {
        this.F().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$b(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.G().h();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$b v4_1 = new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$b;
        v4_1(new com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.audio.ChooseViewModel z(com.yunke.home.ui.liveStream.audio.studio.ChooseRemoteAudioTabForStudioFragment p0)
    {
        return p0.F();
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.F().d(kotlin.collections.o.j());
        this.J();
        this.L();
        this.G().f();
        return;
    }
}
