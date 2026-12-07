package com.yunke.home.ui.pasterbank.add.remote;
public final class RemotePasterTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final kotlin.c b;
    public final java.util.List c;
    public int d;
    public java.util.List e;

    public RemotePasterTabFragment()
    {
        java.util.List v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel), new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.c = new java.util.ArrayList();
        this.e = kotlin.collections.o.j();
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.List B(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0)
    {
        return p0.e;
    }

    public static final synthetic void C(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0)
    {
        p0.H();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0, java.util.List p1)
    {
        p0.e = p1;
        return;
    }

    private final com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel G()
    {
        return ((com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabViewModel) this.b.getValue());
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
        v0_2.setAdapter(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$a(this));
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
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.setUserInputEnabled(1);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$initViewPager$2(this));
        return;
    }

    private final void J()
    {
        com.hjq.bar.TitleBar v0_3 = ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "clBottom");
        x.c.e(v0_3);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).titleBar.setVisibility(8);
        ((com.yunke.home.databinding.FragmentChooseMediaTabBinding) this.getVb()).tvTitle.setVisibility(8);
        return;
    }

    private final void K()
    {
        androidx.lifecycle.LiveData v0_1 = this.G().e();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$b v3_1 = new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$b;
        v3_1(new com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static final synthetic int z(com.yunke.home.ui.pasterbank.add.remote.RemotePasterTabFragment p0)
    {
        return p0.d;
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
        this.G().d();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.J();
        this.K();
        return;
    }
}
