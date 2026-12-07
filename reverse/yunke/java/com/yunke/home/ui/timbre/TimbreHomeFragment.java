package com.yunke.home.ui.timbre;
public final class TimbreHomeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.timbre.TimbreHomeFragment$Companion Companion;
    public final kotlin.Pair[] a;

    static TimbreHomeFragment()
    {
        com.yunke.home.ui.timbre.TimbreHomeFragment.Companion = new com.yunke.home.ui.timbre.TimbreHomeFragment$Companion(0);
        return;
    }

    public TimbreHomeFragment()
    {
        this.a = new kotlin.Pair[] {kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.timbre_tab_my), Integer.valueOf(0)), kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.timbre_tab_public), Integer.valueOf(1))});
        return;
    }

    public static synthetic void A(com.yunke.home.ui.timbre.TimbreHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.TimbreHomeFragment.I(p0, p1);
        return;
    }

    public static final synthetic kotlin.Pair[] B(com.yunke.home.ui.timbre.TimbreHomeFragment p0)
    {
        return p0.a;
    }

    public static final synthetic void C(com.yunke.home.ui.timbre.TimbreHomeFragment p0)
    {
        p0.F();
        return;
    }

    private final void E()
    {
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        v0_1.setAdapter(new com.yunke.home.ui.timbre.TimbreHomeFragment$a(this));
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).magicIndicator.setNavigator(v0_1);
        return;
    }

    private final void F()
    {
        if (((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).vp.getCurrentItem() != 1) {
            android.widget.TextView v3_3 = ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).tvFilter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "tvFilter");
            x.c.e(v3_3);
            return;
        } else {
            android.widget.TextView v3_6 = ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).tvFilter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "tvFilter");
            x.c.r(v3_6);
            return;
        }
    }

    private final void G()
    {
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).ivBack.setOnClickListener(new com.yunke.home.ui.timbre.f0(this));
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).vp.setUserInputEnabled(0);
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.timbre.TimbreHomeFragment$setupViews$2(this));
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.timbre.TimbreHomeFragment$setupViews$3(this));
        ((com.yunke.home.databinding.FragmentTimbreHomeBinding) this.getVb()).tvFilter.setOnClickListener(new com.yunke.home.ui.timbre.g0(this));
        this.E();
        this.F();
        return;
    }

    public static final void H(com.yunke.home.ui.timbre.TimbreHomeFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public static final void I(com.yunke.home.ui.timbre.TimbreHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.ui.timbre.SystemSpeakListFragment v0_1 = p0.D();
        if (v0_1 != null) {
            v0_1.J();
        }
        return;
    }

    public static synthetic void z(com.yunke.home.ui.timbre.TimbreHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.TimbreHomeFragment.H(p0, p1);
        return;
    }

    public final com.yunke.home.ui.timbre.SystemSpeakListFragment D()
    {
        com.yunke.home.ui.timbre.SystemSpeakListFragment v3_4 = this.getChildFragmentManager().getFragments();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getFragments(...)");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.home.ui.timbre.SystemSpeakListFragment v3_5 = v3_4.iterator();
        while (v3_5.hasNext()) {
            Object v1_1 = v3_5.next();
            if ((v1_1 instanceof com.yunke.home.ui.timbre.SystemSpeakListFragment)) {
                v0_2.add(v1_1);
            }
        }
        return ((com.yunke.home.ui.timbre.SystemSpeakListFragment) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_2));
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
        this.G();
        return;
    }
}
