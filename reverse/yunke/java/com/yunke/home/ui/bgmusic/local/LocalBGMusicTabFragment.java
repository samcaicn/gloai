package com.yunke.home.ui.bgmusic.local;
public final class LocalBGMusicTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;
    public final kotlin.c b;
    public final java.util.List c;
    public int d;
    public boolean e;
    public boolean f;
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter g;
    public com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment h;

    public LocalBGMusicTabFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_10 = kotlin.d.b(v1_2, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$5(this, v0_10));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$6(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.c = new java.util.ArrayList();
        this.f = 1;
        return;
    }

    public static final synthetic java.util.List A(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter B(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel C(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        return p0.L();
    }

    public static final synthetic com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel D(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        return p0.M();
    }

    public static final synthetic void E(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        p0.N();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0, com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0, boolean p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.Q(p1, p2);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        p0.S();
        return;
    }

    private final com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel L()
    {
        return ((com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel) this.a.getValue());
    }

    private final void O()
    {
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.home_quick_live_local_bg_music));
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.getRightView().setVisibility(0);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.getRightView().setText("管理分组");
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.y(3);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.w(com.yunke.home.R$drawable.icon_menu_manage_group);
        ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$b(this));
        return;
    }

    private final void R()
    {
        this.L().k().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$a(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.M().d();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$a v4_1 = new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$a;
        v4_1(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic int z(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment p0)
    {
        return p0.d;
    }

    public final com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel M()
    {
        return ((com.yunke.home.ui.group.bgmusic.BGMusicManageGroupViewModel) this.b.getValue());
    }

    public final void N()
    {
        int v0_0 = this.g;
        com.yunke.home.ui.videobank.add.local.GroupListAdapter v1 = 0;
        if (v0_0 != 0) {
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_0 = 0;
            }
            v0_0.clear();
            int v0_1 = this.g;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_1 = 0;
            }
            v0_1.a(this.c);
        } else {
            this.g = new com.yunke.home.ui.videobank.add.local.GroupListAdapter(this.c);
            int v0_6 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).rvGroupList;
            v0_6.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
            java.util.List v3_4 = this.g;
            if (v3_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v3_4 = 0;
            }
            v0_6.setAdapter(v3_4);
            int v0_7 = this.g;
            if (v0_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
                v0_7 = 0;
            }
            v0_7.y(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$initGroupList$2(this));
        }
        if ((!this.c.isEmpty()) && (this.d == 0)) {
            int v5_1 = this.g;
            if (v5_1 != 0) {
                v1 = v5_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            }
            v1.z(0);
        }
        return;
    }

    public final void P()
    {
        int v1_3 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
        com.yunke.home.ui.dialog.AddGroupDialog v0_1 = new com.yunke.home.ui.dialog.AddGroupDialog(v1_3, "添加分组");
        v0_1.T(new com.yunke.home.ui.bgmusic.local.LocalBGMusicTabFragment$showAddGroupDialog$1(this, v0_1));
        new y1.a$a(this.requireContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public final void Q(com.yunke.home.model.vo.GroupVO p3, int p4)
    {
        com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment v4_1 = new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment();
        int v0_6 = new android.os.Bundle();
        v0_6.putString("group_id", p3.getGroupId());
        v4_1.setArguments(v0_6);
        androidx.fragment.app.FragmentTransaction v3_2 = this.getChildFragmentManager().beginTransaction();
        int v0_0 = this.h;
        if (v0_0 != 0) {
            v3_2.remove(v0_0);
        }
        v3_2.replace(((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).fragmentContainer.getId(), v4_1);
        v3_2.commit();
        this.h = v4_1;
        return;
    }

    public final void S()
    {
        if (!this.c.isEmpty()) {
            ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.getRightView().setText("管理分组");
            ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.B(w.d.b(this, com.yunke.base.R$color.text_black6));
            ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.getRightView().setTextColor(w.d.b(this, com.yunke.base.R$color.text_black6));
            androidx.appcompat.widget.AppCompatImageView v0_12 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).ivAddGroupArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "ivAddGroupArrow");
            x.c.e(v0_12);
            android.widget.TextView v4_3 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).tvAddGroupTips;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "tvAddGroupTips");
            x.c.e(v4_3);
            return;
        } else {
            ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.getRightView().setText("添加分组");
            ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.B(w.d.b(this, com.yunke.home.R$color.color_0375ff));
            ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).titleBar.getRightView().setTextColor(w.d.b(this, com.yunke.home.R$color.color_0375ff));
            androidx.appcompat.widget.AppCompatImageView v0_27 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).ivAddGroupArrow;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_27, "ivAddGroupArrow");
            x.c.s(v0_27, this.f);
            androidx.appcompat.widget.AppCompatImageView v0_31 = ((com.yunke.home.databinding.FragmentShowMediaTabLocalBgmusicLandBinding) this.getVb()).tvAddGroupTips;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_31, "tvAddGroupTips");
            x.c.s(v0_31, this.f);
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
        if (this.e) {
            this.L().i();
            this.e = 0;
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.O();
        this.R();
        this.L().i();
        return;
    }
}
