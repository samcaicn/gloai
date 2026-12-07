package com.yunke.home.ui.interactionbank.local;
public final class LocalInteractionTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public final java.util.List c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter h;
    public com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment i;

    static LocalInteractionTabFragment()
    {
        com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment.Companion = new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$Companion(0);
        return;
    }

    public LocalInteractionTabFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_10 = kotlin.d.b(v1_2, new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$5(this, v0_10));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$6(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.c = new java.util.ArrayList();
        this.e = 1;
        this.f = 1;
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter B(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        return p0.h;
    }

    public static final synthetic boolean C(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel D(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        return p0.M();
    }

    public static final synthetic com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel E(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        return p0.N();
    }

    public static final synthetic void F(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        p0.P();
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0, com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.T(p1, p2);
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        p0.V();
        return;
    }

    private final boolean K()
    {
        boolean v2_1 = this.getArguments();
        if (!v2_1) {
            return 0;
        } else {
            return v2_1.getBoolean("embedded", 0);
        }
    }

    private final void P()
    {
        int v0_0 = this.h;
        com.yunke.home.ui.videobank.add.local.GroupListAdapter v1 = 0;
        if (v0_0 != 0) {
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_0 = 0;
            }
            v0_0.clear();
            int v0_1 = this.h;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_1 = 0;
            }
            v0_1.a(this.c);
        } else {
            this.h = new com.yunke.home.ui.videobank.add.local.GroupListAdapter(this.c);
            int v0_6 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).rvGroupList;
            v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
            java.util.List v3_4 = this.h;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v3_4 = 0;
            }
            v0_6.setAdapter(v3_4);
            int v0_7 = this.h;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_7 = 0;
            }
            v0_7.y(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$initGroupList$2(this));
        }
        if ((!this.c.isEmpty()) && (this.d == 0)) {
            int v5_1 = this.h;
            if (v5_1 != 0) {
                v1 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            }
            v1.z(0);
        }
        return;
    }

    private final void R()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.home_quick_live_local_inter));
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setVisibility(0);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setText("管理分组");
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.y(3);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.w(com.yunke.home.R$drawable.icon_menu_manage_group);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$b(this));
        return;
    }

    private final void T(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment v0_1 = new com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putParcelable("group_vo", p4);
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_1 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.i;
        if (v1_0 != 0) {
            v4_1.remove(v1_0);
        }
        v4_1.replace(((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_1.commit();
        this.i = v0_1;
        int v3_1 = this.h;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void U()
    {
        this.M().g().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$a(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.N().d();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$a v4_1 = new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$a;
        v4_1(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    private final void V()
    {
        if (!this.K()) {
            if (!this.c.isEmpty()) {
                ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setText("管理分组");
                ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.B(w.d.b(this, com.yunke.base.R$color.text_black6));
                ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setTextColor(w.d.b(this, com.yunke.base.R$color.text_black6));
                androidx.appcompat.widget.AppCompatImageView v0_15 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).ivAddGroupArrow;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "ivAddGroupArrow");
                x.c.e(v0_15);
                android.widget.TextView v4_3 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).tvAddGroupTips;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "tvAddGroupTips");
                x.c.e(v4_3);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setText("添加分组");
                ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.B(w.d.b(this, com.yunke.home.R$color.color_0375ff));
                ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar.getRightView().setTextColor(w.d.b(this, com.yunke.home.R$color.color_0375ff));
                androidx.appcompat.widget.AppCompatImageView v0_30 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).ivAddGroupArrow;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_30, "ivAddGroupArrow");
                x.c.s(v0_30, this.e);
                androidx.appcompat.widget.AppCompatImageView v0_33 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).tvAddGroupTips;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_33, "tvAddGroupTips");
                x.c.s(v0_33, this.e);
                return;
            }
        } else {
            return;
        }
    }

    public static final synthetic int z(com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment p0)
    {
        return p0.d;
    }

    public final int L()
    {
        return this.c.size();
    }

    public final com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel M()
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionTabViewModel) this.a.getValue());
    }

    public final com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel N()
    {
        return ((com.yunke.home.ui.group.interaction.InteractionManageGroupViewModel) this.b.getValue());
    }

    public final boolean O()
    {
        return 0;
    }

    public final void Q()
    {
        if (!this.c.isEmpty()) {
            int v0_5 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireActivity(...)");
            androidx.fragment.app.FragmentTransaction v1_0 = v0_5.getSupportFragmentManager().beginTransaction();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "beginTransaction(...)");
            int v0_1 = v0_5.getSupportFragmentManager();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v1_0);
            this.f = 1;
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_1, 0, new com.yunke.home.ui.group.interaction.InteractionManageGroupFragment(), 0, 0, 13, 0);
            v1_0.commit();
            return;
        } else {
            this.S();
            this.e = 0;
            this.V();
            return;
        }
    }

    public final void S()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.AddGroupDialog v0_1 = new com.yunke.home.ui.dialog.AddGroupDialog(v1_3, "添加分组");
        v0_1.T(new com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment$showAddGroupDialog$1(this, v0_1));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        boolean v3_2;
        super.onCreate(p3);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        boolean v3_1 = this.getArguments();
        if (!v3_1) {
            v3_2 = this.g;
        } else {
            v3_2 = v3_1.getBoolean("needCallback", 0);
        }
        this.g = v3_2;
        return;
    }

    public void onResume()
    {
        super.onResume();
        if (this.f) {
            this.M().d();
            this.f = 0;
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.R();
        this.U();
        if (this.K()) {
            String v2_2 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).titleBar;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "titleBar");
            x.c.e(v2_2);
            String v2_5 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).dividerV;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "dividerV");
            x.c.e(v2_5);
            String v2_8 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).ivAddGroupArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "ivAddGroupArrow");
            x.c.e(v2_8);
            android.widget.TextView v1_3 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalAudioLandBinding) this.getVb()).tvAddGroupTips;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvAddGroupTips");
            x.c.e(v1_3);
        }
        return;
    }
}
