package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterTabNewFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final java.util.List d;
    public int e;
    public boolean f;
    public boolean g;

    public LocalPasterTabNewFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_10 = kotlin.d.b(v1_2, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$5(this, v0_10));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.paster.PasterLayerGroupViewModel), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = new java.util.ArrayList();
        this.g = 1;
        return;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel A(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0)
    {
        return p0.G();
    }

    public static final synthetic com.yunke.home.ui.group.paster.PasterLayerGroupViewModel B(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0)
    {
        return p0.H();
    }

    public static final synthetic void C(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0)
    {
        p0.I();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0)
    {
        p0.J();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0)
    {
        p0.L();
        return;
    }

    private final com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel G()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewViewModel) this.b.getValue());
    }

    private final void I()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).magicIndicator.setBackgroundColor(android.graphics.Color.parseColor("#00000000"));
        net.lucode.hackware.magicindicator.MagicIndicator v0_1 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.a = v0_1;
        v0_1.setScrollPivotX(1051931443);
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.setAdapter(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_4 = 0;
        }
        v0_4.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_8 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_8.setNavigator(v1_2);
        return;
    }

    private final void J()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).vp.setUserInputEnabled(1);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$initViewPager$2(this));
        return;
    }

    private final void K()
    {
        this.G().f().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$b(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.H().d();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$b v4_1 = new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$b;
        v4_1(new com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    private final void L()
    {
        if (!this.d.isEmpty()) {
            androidx.appcompat.widget.AppCompatImageView v0_10 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).ivAddGroupArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "ivAddGroupArrow");
            x.c.e(v0_10);
            android.widget.TextView v3_3 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).tvAddGroupTips;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "tvAddGroupTips");
            x.c.e(v3_3);
            return;
        } else {
            androidx.appcompat.widget.AppCompatImageView v0_4 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).ivAddGroupArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "ivAddGroupArrow");
            x.c.s(v0_4, this.g);
            androidx.appcompat.widget.AppCompatImageView v0_7 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBinding) this.getVb()).tvAddGroupTips;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "tvAddGroupTips");
            x.c.s(v0_7, this.g);
            return;
        }
    }

    public static final synthetic java.util.List z(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterTabNewFragment p0)
    {
        return p0.d;
    }

    public final com.yunke.home.ui.group.paster.PasterLayerGroupViewModel H()
    {
        return ((com.yunke.home.ui.group.paster.PasterLayerGroupViewModel) this.c.getValue());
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
        if (this.f) {
            this.G().e();
            this.f = 0;
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.K();
        this.G().e();
        return;
    }
}
