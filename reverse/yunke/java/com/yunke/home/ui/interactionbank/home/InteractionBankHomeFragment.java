package com.yunke.home.ui.interactionbank.home;
public final class InteractionBankHomeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$Companion Companion;
    public final kotlin.Pair[] a;

    static InteractionBankHomeFragment()
    {
        com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.Companion = new com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$Companion(0);
        return;
    }

    public InteractionBankHomeFragment()
    {
        this.a = new kotlin.Pair[] {kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.home_quick_live_local_inter), Integer.valueOf(0)), kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.home_quick_live_remote_inter), Integer.valueOf(1))});
        return;
    }

    public static synthetic void A(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.N(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.O(p0, p1);
        return;
    }

    public static final synthetic kotlin.Pair[] C(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0)
    {
        return p0.a;
    }

    public static final synthetic void D(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0)
    {
        p0.L();
        return;
    }

    private final void K()
    {
        if (((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).vp.getCurrentItem() != 0) {
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v1_2 = this.F();
            if (v1_2 != null) {
                v1_2.L();
            }
        } else {
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v1_1 = this.G();
            if (v1_1 != null) {
                v1_1.Q();
                return;
            }
        }
        return;
    }

    private final void M()
    {
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivBack.setOnClickListener(new p2.a(this));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).tvManageGroup.setOnClickListener(new p2.b(this));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivManageGroup.setOnClickListener(new p2.c(this));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).vp.setUserInputEnabled(0);
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$setupViews$4(this));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$setupViews$5(this));
        this.H();
        this.L();
        androidx.activity.OnBackPressedDispatcher v0_17 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v1_10 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "getViewLifecycleOwner(...)");
        v0_17.addCallback(v1_10, new com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$setupViews$6(this));
        return;
    }

    public static final void N(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.I();
        return;
    }

    public static final void O(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.K();
        return;
    }

    public static final void P(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.K();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment.P(p0, p1);
        return;
    }

    public final com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment F()
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v3_4 = this.getChildFragmentManager().getFragments();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getFragments(...)");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v3_5 = v3_4.iterator();
        while (v3_5.hasNext()) {
            Object v1_1 = v3_5.next();
            if ((v1_1 instanceof com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment)) {
                v0_2.add(v1_1);
            }
        }
        return ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_2));
    }

    public final com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment G()
    {
        com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment v3_4 = this.getChildFragmentManager().getFragments();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getFragments(...)");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment v3_5 = v3_4.iterator();
        while (v3_5.hasNext()) {
            Object v1_1 = v3_5.next();
            if ((v1_1 instanceof com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment)) {
                v0_2.add(v1_1);
            }
        }
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_2));
    }

    public final void H()
    {
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        v0_1.setAdapter(new com.yunke.home.ui.interactionbank.home.InteractionBankHomeFragment$a(this));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).magicIndicator.setNavigator(v0_1);
        return;
    }

    public final void I()
    {
        if (this.isVisible()) {
            int v0_1 = ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).vp.getCurrentItem();
            java.util.Iterator v4_1 = this.getChildFragmentManager().getFragments();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getFragments(...)");
            java.util.Iterator v4_2 = v4_1.iterator();
            while (v4_2.hasNext()) {
                boolean v6_2;
                com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v5_2 = v4_2.next();
                boolean v6_1 = ((androidx.fragment.app.Fragment) v5_2);
                if (v0_1 != 0) {
                    v6_2 = (v6_1 instanceof com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment);
                } else {
                    v6_2 = (v6_1 instanceof com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment);
                }
                if (v6_2) {
                }
                int v0_4;
                com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment v5_3 = ((androidx.fragment.app.Fragment) v5_2);
                if (!(v5_3 instanceof com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment)) {
                    if (!(v5_3 instanceof com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment)) {
                        v0_4 = 0;
                    } else {
                        v0_4 = ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment) v5_3).J();
                    }
                } else {
                    v0_4 = ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment) v5_3).O();
                }
                if (v0_4 == 0) {
                    com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
                }
                return;
            }
            v5_2 = 0;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
    }

    public final void J()
    {
        this.L();
        return;
    }

    public final void L()
    {
        androidx.appcompat.widget.AppCompatImageView v0_11 = ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivManageGroup;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "ivManageGroup");
        x.c.r(v0_11);
        androidx.appcompat.widget.AppCompatImageView v0_1 = ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).tvManageGroup;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvManageGroup");
        x.c.r(v0_1);
        if (((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).vp.getCurrentItem() == 0) {
            androidx.appcompat.widget.AppCompatImageView v0_7 = this.G();
            if ((v0_7 != null) && (v0_7.L() == 0)) {
                ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).tvManageGroup.setText("添加分组");
                ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).tvManageGroup.setTextColor(w.d.b(this, com.yunke.home.R$color.color_0375ff));
                ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivManageGroup.setImageTintMode(android.graphics.PorterDuff$Mode.SRC_IN);
                ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivManageGroup.setImageTintList(android.content.res.ColorStateList.valueOf(w.d.b(this, com.yunke.home.R$color.color_0375ff)));
                return;
            }
        }
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).tvManageGroup.setText(this.getString(com.yunke.home.R$string.paster_manage_group));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).tvManageGroup.setTextColor(w.d.b(this, com.yunke.base.R$color.text_black6));
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivManageGroup.setImageTintMode(android.graphics.PorterDuff$Mode.SRC_IN);
        ((com.yunke.home.databinding.FragmentInteractionBankHomeBinding) this.getVb()).ivManageGroup.setImageTintList(android.content.res.ColorStateList.valueOf(w.d.b(this, com.yunke.base.R$color.text_black6)));
        return;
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
        this.M();
        return;
    }
}
