package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionTypeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public int b;
    public final kotlin.c c;
    public final java.util.List d;
    public androidx.activity.result.ActivityResultLauncher e;
    public com.yunke.home.model.vo.GroupVO f;

    public LocalInteractionTypeFragment()
    {
        java.util.ArrayList v0_5 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$special$$inlined$viewModels$default$1(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel), new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$special$$inlined$viewModels$default$3(v0_5), new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$special$$inlined$viewModels$default$4(0, v0_5), new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$special$$inlined$viewModels$default$5(this, v0_5));
        this.d = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.model.vo.GroupVO B(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p0)
    {
        return p0.f;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher C(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p0)
    {
        return p0.e;
    }

    public static final synthetic void D(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p0)
    {
        p0.H();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel G()
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel) this.c.getValue());
    }

    private final void H()
    {
        net.lucode.hackware.magicindicator.MagicIndicator v0_6 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.a = v0_6;
        v0_6.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_1 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_1 = 0;
        }
        v0_1.setAdapter(new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_5 = ((com.yunke.home.databinding.FragmentInteractionTypeBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_5.setNavigator(v1_1);
        return;
    }

    public static final void J(androidx.activity.result.ActivityResult p2)
    {
        if (p2.getResultCode() == -1) {
            String v2_3 = p2.getData();
            if (v2_3 != null) {
                String v2_1 = ((com.yunke.home.model.vo.InteractionDetailVO) v2_3.getParcelableExtra("RETURN_DATA"));
                if (v2_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v2_1);
                    Object[] v1_1 = new Object[0];
                    timber.log.Timber.a.a(v2_1.toString(), v1_1);
                }
            }
        }
        return;
    }

    private final void K()
    {
        androidx.lifecycle.LiveData v0_1 = this.G().h();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$b v3_1 = new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$b;
        v3_1(new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static synthetic void z(androidx.activity.result.ActivityResult p0)
    {
        com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment.J(p0);
        return;
    }

    public final void I()
    {
        ((com.yunke.home.databinding.FragmentInteractionTypeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentInteractionTypeBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$initViewPager$2(this));
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        androidx.activity.result.ActivityResultLauncher v2_5;
        super.onCreate(p2);
        androidx.activity.result.ActivityResultLauncher v2_4 = this.getArguments();
        if (v2_4 == null) {
            v2_5 = 0;
        } else {
            v2_5 = ((com.yunke.home.model.vo.GroupVO) v2_4.getParcelable("group_vo"));
        }
        if (v2_5 != null) {
            this.f = v2_5;
            androidx.activity.result.ActivityResultLauncher v2_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.interactionbank.local.e());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "registerForActivityResult(...)");
            this.e = v2_3;
            return;
        } else {
            return;
        }
    }

    public void onViewCreated(android.view.View p7, android.os.Bundle p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        super.onViewCreated(p7, p8);
        this.K();
        String v7_4 = this.G();
        String v8_1 = this.f;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v8_1 = 0;
        }
        com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel.f(v7_4, v8_1.getGroupId(), 0, 2, 0);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = ((com.yunke.home.databinding.FragmentInteractionTypeBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "clBottom");
        x.c.n(v0_1, 0, new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment$onViewCreated$1(this), 1, 0);
        return;
    }
}
