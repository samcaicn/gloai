package com.yunke.home.ui.videobank.add.home;
public final class VideoBankHomeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment$Companion Companion;
    public final kotlin.Pair[] a;

    static VideoBankHomeFragment()
    {
        com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment.Companion = new com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment$Companion(0);
        return;
    }

    public VideoBankHomeFragment()
    {
        this.a = new kotlin.Pair[] {kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.home_quick_live_local_video), Integer.valueOf(0)), kotlin.f.a(Integer.valueOf(com.yunke.home.R$string.text_cloud_video_library), Integer.valueOf(1))});
        return;
    }

    public static synthetic void A(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment.N(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment.O(p0, p1);
        return;
    }

    public static final synthetic kotlin.Pair[] C(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0)
    {
        return p0.a;
    }

    public static final synthetic void D(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0)
    {
        p0.L();
        return;
    }

    private final void H()
    {
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        v0_1.setAdapter(new com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment$a(this));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).magicIndicator.setNavigator(v0_1);
        return;
    }

    private final void I()
    {
        if (this.isVisible()) {
            int v0_1 = ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).vp.getCurrentItem();
            java.util.Iterator v4_1 = this.getChildFragmentManager().getFragments();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getFragments(...)");
            java.util.Iterator v4_2 = v4_1.iterator();
            while (v4_2.hasNext()) {
                boolean v6_2;
                com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v5_2 = v4_2.next();
                boolean v6_1 = ((androidx.fragment.app.Fragment) v5_2);
                if (v0_1 != 0) {
                    v6_2 = (v6_1 instanceof com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment);
                } else {
                    v6_2 = (v6_1 instanceof com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment);
                }
                if (v6_2) {
                }
                int v0_4;
                com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v5_3 = ((androidx.fragment.app.Fragment) v5_2);
                if (!(v5_3 instanceof com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment)) {
                    if (!(v5_3 instanceof com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment)) {
                        v0_4 = 0;
                    } else {
                        v0_4 = ((com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment) v5_3).n0();
                    }
                } else {
                    v0_4 = ((com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment) v5_3).N();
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

    private final void K()
    {
        if (((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).vp.getCurrentItem() != 0) {
            androidx.fragment.app.FragmentTransaction v0_7 = this.F();
            if (v0_7 != null) {
                v0_7.q0(1);
            }
            androidx.fragment.app.FragmentManager v9_1 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v0_3 = v9_1.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "beginTransaction(...)");
            androidx.fragment.app.FragmentManager v9_2 = v9_1.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v9_2, v0_3), 0, new com.yunke.home.ui.group.video.RemoteVideoManageGroupFragment(), 0, 0, 13, 0);
            v0_3.commit();
            return;
        } else {
            androidx.fragment.app.FragmentManager v9_3 = this.G();
            if (v9_3 != null) {
                v9_3.P();
            }
            return;
        }
    }

    private final void L()
    {
        androidx.appcompat.widget.AppCompatImageView v0_11 = ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivManageGroup;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "ivManageGroup");
        x.c.r(v0_11);
        androidx.appcompat.widget.AppCompatImageView v0_1 = ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).tvManageGroup;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "tvManageGroup");
        x.c.r(v0_1);
        if (((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).vp.getCurrentItem() == 0) {
            androidx.appcompat.widget.AppCompatImageView v0_7 = this.G();
            if ((v0_7 != null) && (v0_7.K() == 0)) {
                ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).tvManageGroup.setText("添加分组");
                ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).tvManageGroup.setTextColor(w.d.b(this, com.yunke.home.R$color.color_0375ff));
                ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivManageGroup.setImageTintMode(android.graphics.PorterDuff$Mode.SRC_IN);
                ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivManageGroup.setImageTintList(android.content.res.ColorStateList.valueOf(w.d.b(this, com.yunke.home.R$color.color_0375ff)));
                return;
            }
        }
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).tvManageGroup.setText(this.getString(com.yunke.home.R$string.paster_manage_group));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).tvManageGroup.setTextColor(w.d.b(this, com.yunke.base.R$color.text_black6));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivManageGroup.setImageTintMode(android.graphics.PorterDuff$Mode.SRC_IN);
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivManageGroup.setImageTintList(android.content.res.ColorStateList.valueOf(w.d.b(this, com.yunke.base.R$color.text_black6)));
        return;
    }

    private final void M()
    {
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivBack.setOnClickListener(new x2.a(this));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).tvManageGroup.setOnClickListener(new x2.b(this));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).ivManageGroup.setOnClickListener(new x2.c(this));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).vp.setUserInputEnabled(0);
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment$setupViews$4(this));
        ((com.yunke.home.databinding.FragmentVideoBankHomeBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment$setupViews$5(this));
        this.H();
        this.L();
        androidx.activity.OnBackPressedDispatcher v0_17 = this.requireActivity().getOnBackPressedDispatcher();
        androidx.lifecycle.LifecycleOwner v1_10 = this.getViewLifecycleOwner();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "getViewLifecycleOwner(...)");
        v0_17.addCallback(v1_10, new com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment$setupViews$6(this));
        return;
    }

    public static final void N(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.I();
        return;
    }

    public static final void O(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.K();
        return;
    }

    public static final void P(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.K();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.videobank.add.home.VideoBankHomeFragment.P(p0, p1);
        return;
    }

    public final com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment F()
    {
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v3_4 = this.getChildFragmentManager().getFragments();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getFragments(...)");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v3_5 = v3_4.iterator();
        while (v3_5.hasNext()) {
            Object v1_1 = v3_5.next();
            if ((v1_1 instanceof com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment)) {
                v0_2.add(v1_1);
            }
        }
        return ((com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_2));
    }

    public final com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment G()
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment v3_4 = this.getChildFragmentManager().getFragments();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getFragments(...)");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment v3_5 = v3_4.iterator();
        while (v3_5.hasNext()) {
            Object v1_1 = v3_5.next();
            if ((v1_1 instanceof com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment)) {
                v0_2.add(v1_1);
            }
        }
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoTabFragment) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_2));
    }

    public final void J()
    {
        this.L();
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
