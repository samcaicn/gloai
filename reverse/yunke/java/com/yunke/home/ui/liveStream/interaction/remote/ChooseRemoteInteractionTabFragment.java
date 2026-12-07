package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;
    public final kotlin.c g;
    public final java.util.List h;
    public int i;
    public boolean j;
    public boolean k;
    public androidx.fragment.app.Fragment l;

    public ChooseRemoteInteractionTabFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_22 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$3(v0_22), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$4(0, v0_22), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$5(this, v0_22));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.ChooseViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$liveType$2(this));
        this.e = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$roomType$2(this));
        this.f = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$argumentLivePlatform$2(this));
        this.g = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2(this));
        this.h = new java.util.ArrayList();
        this.j = 1;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.V(p0, p1);
        return;
    }

    public static final synthetic int B(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0)
    {
        return p0.i;
    }

    public static final synthetic java.util.List C(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter D(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.api.live.model.LiveType E(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0)
    {
        return p0.O();
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0)
    {
        p0.R();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, androidx.fragment.app.Fragment p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, int p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, int p1)
    {
        p0.W(p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.Y(p1, p2);
        return;
    }

    private final com.yunke.api.live.model.LivePlatform L()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.f.getValue());
    }

    private final com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel M()
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel) this.b.getValue());
    }

    private final com.yunke.home.ui.liveStream.interaction.ChooseViewModel N()
    {
        return ((com.yunke.home.ui.liveStream.interaction.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.api.live.model.LiveType O()
    {
        return ((com.yunke.api.live.model.LiveType) this.d.getValue());
    }

    private final com.yunke.home.ui.liveStream.BaseLiveViewModel P()
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) this.g.getValue());
    }

    private final com.yunke.api.live.model.RoomType Q()
    {
        return ((com.yunke.api.live.model.RoomType) this.e.getValue());
    }

    private final void R()
    {
        int v0_0 = this.a;
        com.yunke.home.ui.videobank.add.local.GroupListAdapter v1 = 0;
        if (v0_0 != 0) {
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_0 = 0;
            }
            v0_0.clear();
            int v0_1 = this.a;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_1 = 0;
            }
            v0_1.a(this.h);
        } else {
            this.a = new com.yunke.home.ui.videobank.add.local.GroupListAdapter(this.h);
            int v0_6 = ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).rvGroupList;
            v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
            java.util.List v3_4 = this.a;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v3_4 = 0;
            }
            v0_6.setAdapter(v3_4);
            int v0_7 = this.a;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_7 = 0;
            }
            v0_7.y(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$initGroupList$2(this));
        }
        if ((!this.h.isEmpty()) && (this.i == 0)) {
            int v5_1 = this.a;
            if (v5_1 != 0) {
                v1 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            }
            v1.z(0);
        }
        return;
    }

    private final com.yunke.api.live.model.LivePlatform S()
    {
        com.yunke.api.live.model.LivePlatform v0 = this.L();
        if (v0 != null) {
            return v0;
        } else {
            return this.P().f();
        }
    }

    private final void T()
    {
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).titleBar.H("选择云端回复");
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.X(this, 0, 1, 0);
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).cbAll.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.interaction.remote.a(this));
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$b(this));
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).tvConfirm.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.remote.b(this));
        return;
    }

    public static final void U(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 0>");
        if (!p1.k) {
            p1.N().l(p3);
        }
        p1.k = 0;
        return;
    }

    public static final void V(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        p8.P().m(p8.N().d(), 1);
        if ((p8.Q() != com.yunke.api.live.model.RoomType.CAMERA_SCENE) && (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService())) {
            com.yunke.api.live.model.LivePlatform v9_7 = p8.getChildFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "beginTransaction(...)");
            com.yunke.api.live.model.LivePlatform v0_2 = p8.getChildFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getChildFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_2, v9_7);
            com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment v2_2 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment();
            com.yunke.api.live.model.LivePlatform v0_4 = new android.os.Bundle();
            v0_4.putSerializable("live_type", p8.O());
            v0_4.putSerializable("live_platform", p8.S());
            v2_2.setArguments(v0_4);
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v1_1, v2_2, com.yunke.home.R$id.root, 0, 0, 12, 0);
            v9_7.commit();
            return;
        } else {
            if ((!com.yunke.api.live.d.a.a()) || (p8.S() != com.yunke.api.live.model.LivePlatform.KS)) {
                p8.b0();
                return;
            } else {
                p8.a0();
                return;
            }
        }
    }

    private final void W(int p3)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("已选中<font color=\'#0375FF\'>");
        v0_1.append(p3);
        v0_1.append("</font>素材");
        android.text.Spanned v3_1 = android.text.Html.fromHtml(v0_1.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "fromHtml(...)");
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).tvBottomMsg.setText(v3_1);
        return;
    }

    public static synthetic void X(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.W(p1);
        return;
    }

    private final void Y(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment v0_1 = new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putParcelable("group_vo", p4);
        v1_6.putSerializable("room_type", this.Q());
        v1_6.putSerializable("live_platform", this.S());
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_3 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.l;
        if (v1_0 != 0) {
            v4_3.remove(v1_0);
        }
        v4_3.replace(((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_3.commit();
        this.l = v0_1;
        int v3_1 = this.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void Z()
    {
        this.M().h().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$subscribe$1(this)));
        this.N().a().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.N().c();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$a v4_1 = new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    private final void a0()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interaction.BindRoomFragment v3_1 = new com.yunke.home.ui.liveStream.interaction.BindRoomFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.O());
        v1_1.putSerializable("live_platform", this.S());
        v1_1.putBoolean("to_interaction_reply_ratio", 1);
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    private final void b0()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment v3_1 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.O());
        v1_1.putSerializable("live_platform", this.S());
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.U(p0, p1, p2);
        return;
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
        if (this.j) {
            this.M().e();
            this.j = 0;
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.N().f(this.P().b(1));
        this.T();
        this.Z();
        return;
    }
}
