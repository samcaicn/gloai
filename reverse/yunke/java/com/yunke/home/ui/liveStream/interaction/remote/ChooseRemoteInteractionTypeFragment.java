package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTypeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator a;
    public int b;
    public final kotlin.c c;
    public final java.util.List d;
    public com.yunke.home.model.vo.GroupVO e;
    public final kotlin.c f;
    public final kotlin.c g;

    public ChooseRemoteInteractionTypeFragment()
    {
        kotlin.c v0_11 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$special$$inlined$viewModels$default$1(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$special$$inlined$viewModels$default$3(v0_11), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$special$$inlined$viewModels$default$4(0, v0_11), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$special$$inlined$viewModels$default$5(this, v0_11));
        this.d = new java.util.ArrayList();
        this.f = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$livePlatform$2(this));
        this.g = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$roomType$2(this));
        return;
    }

    public static final synthetic com.yunke.home.model.vo.GroupVO A(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.api.live.model.LivePlatform B(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0)
    {
        return p0.H();
    }

    public static final synthetic com.yunke.api.live.model.RoomType C(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0)
    {
        return p0.I();
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0)
    {
        p0.J();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0, int p1)
    {
        p0.b = p1;
        return;
    }

    private final com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel G()
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel) this.c.getValue());
    }

    private final com.yunke.api.live.model.LivePlatform H()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.f.getValue());
    }

    private final com.yunke.api.live.model.RoomType I()
    {
        return ((com.yunke.api.live.model.RoomType) this.g.getValue());
    }

    private final void J()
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
        v0_1.setAdapter(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$a(this));
        net.lucode.hackware.magicindicator.MagicIndicator v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_2 = 0;
        }
        v0_2.l();
        net.lucode.hackware.magicindicator.MagicIndicator v0_5 = ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) this.getVb()).magicIndicator;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v4_1 = this.a;
        if (v4_1 != null) {
            v1_1 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_5.setNavigator(v1_1);
        return;
    }

    private final void K()
    {
        ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) this.getVb()).vp.setAdapter(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$initViewPager$1(this));
        ((com.yunke.home.databinding.FragmentChooseInteractionTypeBinding) this.getVb()).vp.registerOnPageChangeCallback(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$initViewPager$2(this));
        return;
    }

    private final void L()
    {
        androidx.lifecycle.LiveData v0_1 = this.G().l();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$b v3_1 = new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$b;
        v3_1(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static final synthetic java.util.List z(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p0)
    {
        return p0.d;
    }

    public void onCreate(android.os.Bundle p2)
    {
        int v2_2;
        super.onCreate(p2);
        int v2_1 = this.getArguments();
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = ((com.yunke.home.model.vo.GroupVO) v2_1.getParcelable("group_vo"));
        }
        if (v2_2 != 0) {
            this.e = v2_2;
            return;
        } else {
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.L();
        com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel v2_1 = this.G();
        String v3_1 = this.e;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v3_1 = 0;
        }
        v2_1.f(v3_1.getGroupId(), this.I());
        return;
    }
}
