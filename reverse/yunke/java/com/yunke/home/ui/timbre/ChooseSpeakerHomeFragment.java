package com.yunke.home.ui.timbre;
public final class ChooseSpeakerHomeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$Companion Companion;
    public final kotlin.c a;
    public final kotlin.Pair[] b;

    static ChooseSpeakerHomeFragment()
    {
        com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment.Companion = new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$Companion(0);
        return;
    }

    public ChooseSpeakerHomeFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.timbre.ChooseSpeakerViewModel), new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$special$$inlined$activityViewModels$default$3(this));
        this.b = new kotlin.Pair[] {kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.timbre_tab_my), Integer.valueOf(0)), kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.timbre_tab_public), Integer.valueOf(1))});
        return;
    }

    public static synthetic void A(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment.L(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment.K(p0, p1);
        return;
    }

    public static final synthetic kotlin.Pair[] C(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.timbre.ChooseSpeakerViewModel D(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0)
    {
        return p0.F();
    }

    public static final synthetic void E(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0)
    {
        p0.I();
        return;
    }

    private final com.yunke.home.ui.timbre.ChooseSpeakerViewModel F()
    {
        return ((com.yunke.home.ui.timbre.ChooseSpeakerViewModel) this.a.getValue());
    }

    private final void G()
    {
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        v0_1.setAdapter(new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$a(this));
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).magicIndicator.setNavigator(v0_1);
        return;
    }

    private final void J()
    {
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).ivBack.setOnClickListener(new com.yunke.home.ui.timbre.h(this));
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).vp.setUserInputEnabled(0);
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$setupViews$2(this));
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$setupViews$3(this));
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).tvFilter.setOnClickListener(new com.yunke.home.ui.timbre.i(this));
        ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).btnConfirm.setOnClickListener(new com.yunke.home.ui.timbre.j(this));
        this.G();
        this.I();
        return;
    }

    public static final void K(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.requireActivity().setResult(0);
        p1.requireActivity().finish();
        return;
    }

    public static final void L(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.N();
        return;
    }

    public static final void M(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.H();
        return;
    }

    private final void N()
    {
        com.yunke.home.ui.timbre.f v0_1;
        com.yunke.home.ui.timbre.f v0_8 = this.F().k().getValue();
        com.yunke.api.home.model.PublicVoiceSearchFields v2_1 = 0;
        if (!(v0_8 instanceof p.a)) {
            v0_1 = 0;
        } else {
            v0_1 = ((p.a) v0_8);
        }
        if (v0_1 != null) {
            v2_1 = ((com.yunke.api.home.model.PublicVoiceSearchFields) v0_1.c());
        }
        com.yunke.home.ui.timbre.f v0_6 = ((com.yunke.home.ui.timbre.f) this.F().i().getValue());
        if (v0_6 == null) {
            v0_6 = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
        }
        y1.a$a v1_2 = new y1.a$a(this.requireContext()).n(1);
        android.content.Context v4_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
        v1_2.d(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog(v4_1, v2_1, v0_6, new com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment$showFilterDialog$1(this))).J();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerHomeFragment.M(p0, p1);
        return;
    }

    public final void H()
    {
        android.content.Intent v0_2 = this.F().m();
        if (v0_2 != null) {
            this.requireActivity().setResult(-1, com.yunke.home.ui.timbre.ChooseSpeakerActivity.Companion.createResultIntent(v0_2));
            this.requireActivity().finish();
            return;
        } else {
            androidx.fragment.app.FragmentActivity v1_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
            androidx.fragment.app.FragmentActivity v3_2 = this.getString(com.yunke.home.R$string.please_select_timbre);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getString(...)");
            com.android.lib.base.utils.l.a.d(v1_0, v3_2);
            return;
        }
    }

    public final void I()
    {
        if (((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).vp.getCurrentItem() != 1) {
            android.widget.TextView v3_3 = ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).tvFilter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "tvFilter");
            x.c.e(v3_3);
            return;
        } else {
            android.widget.TextView v3_6 = ((com.yunke.home.databinding.FragmentChooseSpeakerHomeBinding) this.getVb()).tvFilter;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "tvFilter");
            x.c.r(v3_6);
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.J();
        this.F().r();
        return;
    }
}
