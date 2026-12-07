package com.yunke.home.ui.bgmusic.local;
public final class LocalBGMusicByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public String e;
    public com.lxj.xpopup.core.BasePopupView f;
    public androidx.activity.result.ActivityResultLauncher g;
    public final kotlin.c h;

    public LocalBGMusicByGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_6 = kotlin.d.b(v1, new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel), new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.h = kotlin.d.b(v1, new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$adapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment.W(p0, p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0, int p1)
    {
        p0.S(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0, int p1)
    {
        p0.T(p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.bgmusic.local.LocalBGMusicAdapter M(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0)
    {
        return p0.U();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher N(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView O(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel P(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0)
    {
        return p0.V();
    }

    public static final synthetic void Q(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0, com.lxj.xpopup.core.BasePopupView p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void R(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p0, int p1)
    {
        p0.Y(p1);
        return;
    }

    public static final void W(com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment p19, androidx.activity.result.ActivityResult p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "this$0");
        int v1_1 = timber.log.Timber.a;
        com.yunke.home.model.db.table.VoiceMaterialEntity v2_7 = new StringBuilder();
        v2_7.append("mLauncher result=");
        v2_7.append(p20);
        v2_7.append(" ");
        long v6_0 = new Object[0];
        v1_1.a(v2_7.toString(), v6_0);
        if (p20.getResultCode() == -1) {
            com.yunke.home.model.db.table.VoiceMaterialEntity v2_2 = p20.getData();
            if (v2_2 != null) {
                com.yunke.home.model.db.table.VoiceMaterialEntity v2_4;
                if (android.os.Build$VERSION.SDK_INT < 33) {
                    v2_4 = ((com.yunke.home.model.db.table.VoiceMaterialEntity) v2_2.getParcelableExtra("voiceMaterial"));
                } else {
                    v2_4 = ((com.yunke.home.model.db.table.VoiceMaterialEntity) com.yunke.home.ui.bgmusic.local.e.a(v2_2, "voiceMaterial", com.yunke.home.model.db.table.VoiceMaterialEntity));
                }
                int v3_3 = new StringBuilder();
                v3_3.append("mLauncher audioMaterial=");
                v3_3.append(v2_4);
                v3_3.append(" ");
                Object[] v4_1 = new Object[0];
                v1_1.a(v3_3.toString(), v4_1);
                if (v2_4 != null) {
                    com.yunke.home.model.db.table.BGMusicMaterialEntity v5_2 = new com.yunke.home.model.db.table.BGMusicMaterialEntity(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
                    int v1_2 = p19.e;
                    if (v1_2 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
                        v1_2 = 0;
                    }
                    v5_2.setGroupId(Long.parseLong(v1_2));
                    v5_2.setCreateTime(new java.util.Date());
                    v5_2.setUpdateTime(new java.util.Date());
                    v5_2.setOrder(p19.U().getItemCount());
                    v5_2.setFileName(v2_4.getFileName());
                    v5_2.setFilePath(v2_4.getFilePath());
                    v5_2.setVoiceDuration(v2_4.getVoiceDuration());
                    com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel.g(p19.V(), v5_2, 0, 2, 0);
                }
            }
        }
        return;
    }

    private final void X()
    {
        String v0_5 = ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).baseListLayout;
        v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        long v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_5.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_0, 5)));
        String v0_2 = this.e;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v0_2 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_2, "-1")) {
            ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).clBottom.setVisibility(0);
        } else {
            ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).clBottom.setVisibility(8);
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).clBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "clBottom");
        x.c.n(v1_4, 0, new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$setupViews$2(this), 1, 0);
        return;
    }

    private final void Z()
    {
        this.V().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$c(new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.V().j();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$c v4_1 = new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$c;
        v4_1(new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public void C()
    {
        super.C();
        com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel v0 = this.V();
        int v3_1 = this.e;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v3_1 = 0;
        }
        v0.n(Long.parseLong(v3_1));
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.bgmusic.local.LocalBGMusicAdapter v1 = this.U();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentShowMediaVideoBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final void S(int p8)
    {
        com.yunke.home.model.vo.ChooseAudioLibraryVO v0_2 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) this.U().getItem(p8));
        if (v0_2 != null) {
            com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$a v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v1_0 = new com.yunke.home.ui.dialog.ChangeNameDialog(v2_2, v0_2.getVideo().getName(), 0, 4, 0);
            v1_0.T(new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$a(v0_2, this, p8));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public final void T(int p7)
    {
        com.yunke.home.model.vo.ChooseAudioLibraryVO v0_2 = ((com.yunke.home.model.vo.ChooseAudioLibraryVO) this.U().getItem(p7));
        if (v0_2 != null) {
            com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$b v2_2 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            String v3_1 = this.getString(com.yunke.home.R$string.dialog_del_material);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getString(...)");
            String v5_1 = this.getString(com.yunke.home.R$string.dialog_title_delete_msg);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getString(...)");
            com.yunke.home.ui.dialog.DelDialog v1_0 = new com.yunke.home.ui.dialog.DelDialog(v2_2, v3_1, v5_1);
            v1_0.S(new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$b(this, p7, v0_2));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v1_0).J();
            return;
        } else {
            return;
        }
    }

    public final com.yunke.home.ui.bgmusic.local.LocalBGMusicAdapter U()
    {
        return ((com.yunke.home.ui.bgmusic.local.LocalBGMusicAdapter) this.h.getValue());
    }

    public final com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel V()
    {
        return ((com.yunke.home.ui.bgmusic.local.LocalBGMusicTabViewModel) this.d.getValue());
    }

    public final void Y(int p4)
    {
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v0_1 = new com.yunke.home.ui.dialog.ShowChangeDialogFragment(v1_1);
        com.yunke.home.ui.dialog.ShowChangeDialogFragment v1_3 = this.getString(com.yunke.home.R$string.del_material);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getString(...)");
        v0_1.T(v1_3).U(new com.yunke.home.ui.bgmusic.local.LocalBGMusicByGroupFragment$d(this, p4));
        new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(0).o(0).k(0).d(v0_1).J();
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.activity.result.ActivityResultLauncher v3_6;
        super.onCreate(p3);
        androidx.activity.result.ActivityResultLauncher v3_4 = this.getArguments();
        if (v3_4 == null) {
            v3_6 = 0;
        } else {
            v3_6 = v3_4.getString("group_id");
        }
        if (v3_6 != null) {
            this.e = v3_6;
            androidx.activity.result.ActivityResultLauncher v3_3 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.bgmusic.local.f(this));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "registerForActivityResult(...)");
            this.g = v3_3;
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
        this.X();
        this.Z();
        return;
    }
}
