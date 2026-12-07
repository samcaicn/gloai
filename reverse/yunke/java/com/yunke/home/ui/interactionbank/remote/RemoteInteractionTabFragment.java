package com.yunke.home.ui.interactionbank.remote;
public final class RemoteInteractionTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$Companion Companion;
    public final kotlin.c a;
    public final java.util.List b;
    public int c;
    public boolean d;
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter e;
    public com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment f;

    static RemoteInteractionTabFragment()
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment.Companion = new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$Companion(0);
        return;
    }

    public RemoteInteractionTabFragment()
    {
        int v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.b = new java.util.ArrayList();
        this.d = 1;
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter B(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0)
    {
        return p0.e;
    }

    public static final synthetic void C(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0)
    {
        p0.K();
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0, com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0, int p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.N(p1, p2);
        return;
    }

    private final boolean G()
    {
        boolean v2_1 = this.getArguments();
        if (!v2_1) {
            return 0;
        } else {
            return v2_1.getBoolean("embedded", 0);
        }
    }

    private final com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel I()
    {
        return ((com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabViewModel) this.a.getValue());
    }

    private final void K()
    {
        int v0_0 = this.e;
        com.yunke.home.ui.videobank.add.local.GroupListAdapter v1 = 0;
        if (v0_0 != 0) {
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_0 = 0;
            }
            v0_0.clear();
            int v0_1 = this.e;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_1 = 0;
            }
            v0_1.a(this.b);
        } else {
            this.e = new com.yunke.home.ui.videobank.add.local.GroupListAdapter(this.b);
            int v0_6 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).rvGroupList;
            v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
            java.util.List v3_4 = this.e;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v3_4 = 0;
            }
            v0_6.setAdapter(v3_4);
            int v0_7 = this.e;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_7 = 0;
            }
            v0_7.y(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$initGroupList$2(this));
        }
        if ((!this.b.isEmpty()) && (this.c == 0)) {
            int v5_1 = this.e;
            if (v5_1 != 0) {
                v1 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            }
            v1.z(0);
        }
        return;
    }

    private final void M()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.home_quick_live_remote_inter));
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setVisibility(0);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setText("管理分组");
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.y(3);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.w(com.yunke.home.R$drawable.icon_menu_manage_group);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$b(this));
        return;
    }

    private final void N(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment v0_1 = new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTypeFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putParcelable("group_vo", p4);
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_1 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.f;
        if (v1_0 != 0) {
            v4_1.remove(v1_0);
        }
        v4_1.replace(((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_1.commit();
        this.f = v0_1;
        int v3_1 = this.e;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void O()
    {
        androidx.lifecycle.LiveData v0_1 = this.I().n();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$a v3_1 = new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$a;
        v3_1(new com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public static final synthetic int z(com.yunke.home.ui.interactionbank.remote.RemoteInteractionTabFragment p0)
    {
        return p0.c;
    }

    public final int H()
    {
        return this.b.size();
    }

    public final boolean J()
    {
        return 0;
    }

    public final void L()
    {
        if (!this.b.isEmpty()) {
            int v0_4 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v1_0 = v0_4.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "beginTransaction(...)");
            int v0_1 = v0_4.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v1_0);
            this.d = 1;
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_1, 0, new com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment(), 0, 0, 13, 0);
            v1_0.commit();
            return;
        } else {
            return;
        }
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
        if (this.d) {
            this.I().j();
            this.d = 0;
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.M();
        this.O();
        if (this.G()) {
            String v2_2 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "titleBar");
            x.c.e(v2_2);
            android.view.View v1_3 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).dividerV;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "dividerV");
            x.c.e(v1_3);
        }
        return;
    }
}
