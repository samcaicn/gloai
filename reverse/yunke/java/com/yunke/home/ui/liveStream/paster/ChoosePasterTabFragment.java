package com.yunke.home.ui.liveStream.paster;
public final class ChoosePasterTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final java.util.List b;
    public final java.util.List c;
    public int d;

    public ChoosePasterTabFragment()
    {
        this.b = kotlin.collections.o.m(new String[] {"云端库", "我的贴片"}));
        java.util.List v0_6 = new com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment();
        com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment v1_1 = new com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment();
        com.android.lib.base.fragment.list.BaseListFragment[] v2_1 = new com.android.lib.base.fragment.list.BaseListFragment[2];
        v2_1[0] = v0_6;
        v2_1[1] = v1_1;
        this.c = kotlin.collections.o.m(v2_1);
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p0)
    {
        return p0.b;
    }

    public static final synthetic void B(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void C(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p0)
    {
        p0.F();
        return;
    }

    private final void D()
    {
        ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.a = v0_1;
        v0_1.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdapter(new com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_8 = ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_8.setNavigator(v1_2);
        return;
    }

    private final void E()
    {
        ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment$initViewPager$2(this));
        return;
    }

    public static final synthetic java.util.List z(com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment p0)
    {
        return p0.c;
    }

    public final void F()
    {
        String v0_5 = ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).vp.getCurrentItem();
        if (v0_5 != 1) {
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment v2_1 = this.c.get(v0_5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1, "null cannot be cast to non-null type com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment");
            ((com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment) v2_1).k0();
            return;
        } else {
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment v2_4 = this.c.get(v0_5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_4, "null cannot be cast to non-null type com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment");
            ((com.yunke.home.ui.liveStream.paster.local.ChooseLocalPasterFragment) v2_4).k0();
            return;
        }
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
        this.D();
        this.E();
        ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.to_choose_paster));
        ((com.yunke.home.databinding.FragmentChooseVoiceBankBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.paster.ChoosePasterTabFragment$b(this));
        return;
    }
}
