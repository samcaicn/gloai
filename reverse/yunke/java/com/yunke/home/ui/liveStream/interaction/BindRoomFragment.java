package com.yunke.home.ui.liveStream.interaction;
public final class BindRoomFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;
    public String f;
    public com.lxj.xpopup.core.BasePopupView g;

    public BindRoomFragment()
    {
        this.a = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$liveType$2(this));
        this.b = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$argumentLivePlatform$2(this));
        this.c = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$toInteractionReplyRatioAfterBind$2(this));
        this.d = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$quickLiveViewModel$2(this));
        kotlin.c v0_10 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.BindRoomViewModel), new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$special$$inlined$viewModels$default$5(this, v0_10));
        return;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView A(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.home.ui.liveStream.BaseLiveViewModel B(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0)
    {
        return p0.L();
    }

    public static final synthetic String C(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void D(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0)
    {
        p0.O();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0, String p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic com.yunke.api.live.model.LivePlatform F(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0)
    {
        return p0.Q();
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    private final com.yunke.api.live.model.LiveType K()
    {
        return ((com.yunke.api.live.model.LiveType) this.a.getValue());
    }

    private final void N()
    {
        ((com.yunke.home.databinding.FragmentBindRoomBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$b(this));
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$initViews$2(this, 0), 3, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_0 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.getVb()).tvSync;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "tvSync");
        x.c.n(v1_0, 0, new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$initViews$3(this), 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = ((com.yunke.home.databinding.FragmentBindRoomBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "clBottom");
        x.c.n(v1_1, 0, new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$initViews$4(this), 1, 0);
        return;
    }

    private final void R()
    {
        this.J().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$c(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.J().e();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.interaction.BindRoomFragment$c v4_1 = new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$c;
        v4_1(new com.yunke.home.ui.liveStream.interaction.BindRoomFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.api.live.model.LiveType z(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p0)
    {
        return p0.K();
    }

    public final com.yunke.api.live.model.LivePlatform I()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.b.getValue());
    }

    public final com.yunke.home.ui.liveStream.interaction.BindRoomViewModel J()
    {
        return ((com.yunke.home.ui.liveStream.interaction.BindRoomViewModel) this.e.getValue());
    }

    public final com.yunke.home.ui.liveStream.BaseLiveViewModel L()
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) this.d.getValue());
    }

    public final boolean M()
    {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final void O()
    {
        if (!this.M()) {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        } else {
            this.S();
            return;
        }
    }

    public final void P(String p4)
    {
        int v0_0 = this.Q();
        int v1_1 = com.yunke.home.ui.liveStream.interaction.BindRoomFragment$a.a[v0_0.ordinal()];
        if (v1_1 == 1) {
            this.J().d(v0_0, p4);
            return;
        } else {
            if (v1_1 == 2) {
                this.J().h(p4);
                return;
            } else {
                return;
            }
        }
    }

    public final com.yunke.api.live.model.LivePlatform Q()
    {
        com.yunke.api.live.model.LivePlatform v0 = this.I();
        if (v0 != null) {
            return v0;
        } else {
            return this.L().f();
        }
    }

    public final void S()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment v3_1 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.K());
        v1_1.putSerializable("live_platform", this.Q());
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.N();
        this.R();
        return;
    }
}
