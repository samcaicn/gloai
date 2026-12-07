package com.yunke.home.ui.liveStream.interaction.local;
public final class ChooseLocalInteractionTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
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
    public androidx.activity.result.ActivityResultLauncher l;
    public androidx.fragment.app.Fragment m;

    public ChooseLocalInteractionTabFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_22 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$3(v0_22), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$4(0, v0_22), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$5(this, v0_22));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.ChooseViewModel), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$liveType$2(this));
        this.e = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$roomType$2(this));
        this.f = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$argumentLivePlatform$2(this));
        this.g = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$quickLiveViewModel$2(this));
        this.h = new java.util.ArrayList();
        this.j = 1;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.U(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.X(p0, p1, p2);
        return;
    }

    public static final synthetic int C(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0)
    {
        return p0.i;
    }

    public static final synthetic java.util.List D(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter E(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.api.live.model.LiveType F(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0)
    {
        return p0.P();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher G(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0)
    {
        return p0.l;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0)
    {
        p0.T();
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, boolean p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, androidx.fragment.app.Fragment p1)
    {
        p0.m = p1;
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, int p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, int p1)
    {
        p0.Z(p1);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.b0(p1, p2);
        return;
    }

    private final com.yunke.api.live.model.LivePlatform N()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.f.getValue());
    }

    private final com.yunke.home.ui.liveStream.interaction.ChooseViewModel O()
    {
        return ((com.yunke.home.ui.liveStream.interaction.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.api.live.model.LiveType P()
    {
        return ((com.yunke.api.live.model.LiveType) this.d.getValue());
    }

    private final com.yunke.home.ui.liveStream.BaseLiveViewModel Q()
    {
        return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) this.g.getValue());
    }

    private final com.yunke.api.live.model.RoomType R()
    {
        return ((com.yunke.api.live.model.RoomType) this.e.getValue());
    }

    private final com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel S()
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel) this.b.getValue());
    }

    private final void T()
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
            v0_7.y(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$initGroupList$2(this));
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

    public static final void U(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p1, androidx.activity.result.ActivityResult p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p2.getResultCode() == -1) {
            p1.S().d();
        }
        return;
    }

    private final com.yunke.api.live.model.LivePlatform V()
    {
        com.yunke.api.live.model.LivePlatform v0 = this.N();
        if (v0 != null) {
            return v0;
        } else {
            return this.Q().f();
        }
    }

    private final void W()
    {
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).titleBar.H("选择本地回复");
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).titleBar.C("本地素材库");
        com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.a0(this, 0, 1, 0);
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).cbAll.setOnCheckedChangeListener(new com.yunke.home.ui.liveStream.interaction.local.b(this));
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$b(this));
        ((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).tvConfirm.setOnClickListener(new com.yunke.home.ui.liveStream.interaction.local.c(this));
        return;
    }

    public static final void X(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p1, android.widget.CompoundButton p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "buttonView");
        if (!p1.k) {
            p1.O().l(p3);
        }
        p1.k = 0;
        return;
    }

    public static final void Y(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p8, android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        p8.Q().m(p8.O().d(), 0);
        if ((p8.R() != com.yunke.api.live.model.RoomType.CAMERA_SCENE) && (!com.yunke.base.YKAppContext.Companion.getContext().getLiveService().useNewInteractionService())) {
            com.yunke.api.live.model.LivePlatform v9_7 = p8.getChildFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "beginTransaction(...)");
            com.yunke.api.live.model.LivePlatform v0_2 = p8.getChildFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getChildFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v1_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_2, v9_7);
            com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment v2_2 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment();
            com.yunke.api.live.model.LivePlatform v0_4 = new android.os.Bundle();
            v0_4.putSerializable("live_type", p8.P());
            v0_4.putSerializable("live_platform", p8.V());
            v2_2.setArguments(v0_4);
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v1_1, v2_2, com.yunke.home.R$id.root, 0, 0, 12, 0);
            v9_7.commit();
            return;
        } else {
            if ((!com.yunke.api.live.d.a.a()) || (p8.V() != com.yunke.api.live.model.LivePlatform.KS)) {
                p8.e0();
                return;
            } else {
                p8.d0();
                return;
            }
        }
    }

    public static synthetic void a0(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.Z(p1);
        return;
    }

    private final void b0(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTypeFragment v0_1 = new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTypeFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putParcelable("group_vo", p4);
        v1_6.putSerializable("room_type", this.R());
        v1_6.putSerializable("live_platform", this.V());
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_3 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.m;
        if (v1_0 != 0) {
            v4_3.remove(v1_0);
        }
        v4_3.replace(((com.yunke.home.databinding.FragmentShowInteractionTabLocalBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_3.commit();
        this.m = v0_1;
        int v3_1 = this.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void c0()
    {
        this.S().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$a(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$subscribe$1(this)));
        this.O().a().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$a(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.O().c();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$a v4_1 = new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    private final void e0()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment v3_1 = new com.yunke.home.ui.liveStream.interactivestrategy.InteractionReplyRatioFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.P());
        v1_1.putSerializable("live_platform", this.V());
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.Y(p0, p1);
        return;
    }

    public final void Z(int p3)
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

    public final void d0()
    {
        androidx.fragment.app.FragmentTransaction v0_1 = this.getChildFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "beginTransaction(...)");
        android.os.Bundle v1_3 = this.getChildFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getChildFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v2_0 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v1_3, v0_1);
        com.yunke.home.ui.liveStream.interaction.BindRoomFragment v3_1 = new com.yunke.home.ui.liveStream.interaction.BindRoomFragment();
        android.os.Bundle v1_1 = new android.os.Bundle();
        v1_1.putSerializable("live_type", this.P());
        v1_1.putSerializable("live_platform", this.V());
        v1_1.putBoolean("to_interaction_reply_ratio", 1);
        v3_1.setArguments(v1_1);
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.g(v2_0, v3_1, com.yunke.home.R$id.root, 0, 0, 12, 0);
        v0_1.commit();
        return;
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        androidx.activity.result.ActivityResultLauncher v2_2 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.liveStream.interaction.local.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "registerForActivityResult(...)");
        this.l = v2_2;
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (this.j) {
            this.S().d();
            this.j = 0;
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.O().f(this.Q().b(0));
        this.W();
        this.c0();
        return;
    }
}
