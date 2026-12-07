package com.yunke.home.ui.task;
public final class LiveTaskBaseFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final java.util.List b;
    public final java.util.List c;
    public int d;

    public LiveTaskBaseFragment()
    {
        this.b = kotlin.collections.o.m(new String[] {"全部", "待执行", "执行中", "已结束", "已作废"}));
        this.c = kotlin.collections.o.m(new Integer[] {Integer.valueOf(-1), Integer.valueOf(0), Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(4)}));
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.task.LiveTaskBaseFragment p0)
    {
        return p0.b;
    }

    public static final synthetic void B(com.yunke.home.ui.task.LiveTaskBaseFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    private final void C()
    {
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.a = v0_1;
        v0_1.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdapter(new com.yunke.home.ui.task.LiveTaskBaseFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_8 = ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_8.setNavigator(v1_2);
        return;
    }

    private final void D()
    {
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.task.LiveTaskBaseFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.task.LiveTaskBaseFragment$initViewPager$2(this));
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).vp.setOffscreenPageLimit(1);
        return;
    }

    public static final synthetic java.util.List z(com.yunke.home.ui.task.LiveTaskBaseFragment p0)
    {
        return p0.c;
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
        this.C();
        this.D();
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).titleBar.getRightView().setVisibility(8);
        ((com.yunke.home.databinding.FragmentLiveTaskBaseBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.task.LiveTaskBaseFragment$b(this));
        return;
    }
}
