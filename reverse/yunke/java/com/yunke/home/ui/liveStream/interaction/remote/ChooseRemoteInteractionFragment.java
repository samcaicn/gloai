package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final kotlin.c e;
    public int f;
    public int g;
    public com.yunke.home.model.vo.GroupVO h;
    public final kotlin.c i;
    public final kotlin.c j;
    public final kotlin.c k;

    public ChooseRemoteInteractionFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_18 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$3(v0_18), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$4(0, v0_18), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$5(this, v0_18));
        kotlin.c v0_5 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$6(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$chooseViewModel$2(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.interaction.ChooseViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$7(v0_5), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$8(0, v0_5), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$special$$inlined$viewModels$default$9(this, v0_5));
        this.f = 1;
        this.g = -1;
        this.i = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$livePlatform$2(this));
        this.j = kotlin.d.a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$roomType$2(this));
        this.k = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter J(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment p0)
    {
        return p0.N();
    }

    public static final synthetic com.yunke.home.ui.liveStream.interaction.ChooseViewModel K(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment p0)
    {
        return p0.P();
    }

    public static final synthetic int L(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void M(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    private final com.yunke.home.ui.liveStream.interaction.ChooseViewModel P()
    {
        return ((com.yunke.home.ui.liveStream.interaction.ChooseViewModel) this.e.getValue());
    }

    private final com.yunke.api.live.model.LivePlatform Q()
    {
        return ((com.yunke.api.live.model.LivePlatform) this.i.getValue());
    }

    private final com.yunke.api.live.model.RoomType R()
    {
        return ((com.yunke.api.live.model.RoomType) this.j.getValue());
    }

    private final void S()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentInteractionBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 12)));
        return;
    }

    private final void T()
    {
        this.O().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$a(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$subscribeData$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.P().b();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$a v4_1 = new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionFragment$subscribeData$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void B()
    {
        super.B();
        String v0_2 = this.Q();
        if (v0_2 == com.yunke.api.live.model.LivePlatform.CUSTOM) {
            v0_2 = com.yunke.api.live.model.LivePlatform.DY;
        }
        com.yunke.api.live.model.LivePlatform v3 = v0_2;
        com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel v1_1 = this.O();
        java.util.List v2 = this.P().d();
        int v4 = this.f;
        String v0_1 = this.h;
        int v5_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v0_1 = 0;
        }
        String v0_3 = v0_1.getGroupId();
        int v7_0 = this.h;
        if (v7_0 != 0) {
            v5_0 = v7_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
        }
        com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.k(v1_1, v2, v3, v4, 0, v0_3, v5_0.getType(), this.R(), 8, 0);
        return;
    }

    public void C()
    {
        super.C();
        this.f = 1;
        String v0_4 = this.Q();
        if (v0_4 == com.yunke.api.live.model.LivePlatform.CUSTOM) {
            v0_4 = com.yunke.api.live.model.LivePlatform.DY;
        }
        com.yunke.api.live.model.LivePlatform v3 = v0_4;
        com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel v1_0 = this.O();
        java.util.List v2 = this.P().d();
        int v4 = this.f;
        String v0_2 = this.h;
        int v5_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
            v0_2 = 0;
        }
        String v0_3 = v0_2.getGroupId();
        int v7_0 = this.h;
        if (v7_0 != 0) {
            v5_0 = v7_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
        }
        com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel.k(v1_0, v2, v3, v4, 0, v0_3, v5_0.getType(), this.R(), 8, 0);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter v1 = this.N();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentInteractionBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter N()
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseReplyRemoteAdapter) this.k.getValue());
    }

    public final com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel O()
    {
        return ((com.yunke.home.ui.liveStream.interaction.remote.ChooseCommentRemoteViewModel) this.d.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v3_2;
        super.onCreate(p3);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        int v3_1 = this.getArguments();
        if (v3_1 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = ((com.yunke.home.model.vo.GroupVO) v3_1.getParcelable("group_vo"));
        }
        if (v3_2 != 0) {
            this.h = v3_2;
            this.g = v3_2.getType();
            return;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
    }

    public void onResume()
    {
        super.onResume();
        this.c();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.S();
        this.T();
        return;
    }
}
