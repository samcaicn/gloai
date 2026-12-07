package com.yunke.home.ui.voicebank.add.remote;
public final class RemoteAudioTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final kotlin.c b;
    public final java.util.List c;
    public int d;

    public RemoteAudioTabFragment()
    {
        java.util.ArrayList v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel), new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.c = new java.util.ArrayList();
        return;
    }

    public static final synthetic void A(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment p0)
    {
        p0.F();
        return;
    }

    public static final synthetic void B(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment p0)
    {
        p0.G();
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment p0)
    {
        p0.J();
        return;
    }

    private final com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel E()
    {
        return ((com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabViewModel) this.b.getValue());
    }

    private final void F()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.a = v0_1;
        v0_1.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdapter(new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_8 = ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_8.setNavigator(v1_2);
        return;
    }

    private final void G()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).vp.setUserInputEnabled(0);
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$initViewPager$2(this));
        return;
    }

    private final void H()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.home_quick_live_remote_audio));
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).titleBar.getRightView().setVisibility(8);
        ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$c(this));
        return;
    }

    private final void I()
    {
        androidx.lifecycle.LiveData v0_1 = this.E().g();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$b v3_1 = new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$b;
        v3_1(new com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void J()
    {
        String v2_1;
        android.widget.TextView v0_3 = ((com.yunke.home.databinding.FragmentShowMediaTabBinding) this.getVb()).titleBar.getRightView();
        if (this.c.size() != 1) {
            v2_1 = "管理分组";
        } else {
            v2_1 = "添加分组";
        }
        v0_3.setText(v2_1);
        return;
    }

    public static final synthetic java.util.List z(com.yunke.home.ui.voicebank.add.remote.RemoteAudioTabFragment p0)
    {
        return p0.c;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onResume()
    {
        super.onResume();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.H();
        this.I();
        this.E().f();
        return;
    }
}
