package com.yunke.home.ui.liveStream.bgmusic.local.bygroup;
public final class ChooseLocalBGMusicTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$Companion Companion;
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final java.util.List e;
    public int f;
    public boolean g;
    public androidx.fragment.app.Fragment h;

    static ChooseLocalBGMusicTabFragment()
    {
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment.Companion = new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$Companion(0);
        return;
    }

    public ChooseLocalBGMusicTabFragment()
    {
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$activityViewModels$default$1 v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        java.util.ArrayList v0_12 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$3(v0_12), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$4(0, v0_12), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$5(this, v0_12));
        java.util.ArrayList v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.bgmusic.ChooseViewModel), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$special$$inlined$activityViewModels$default$3(this));
        this.e = new java.util.ArrayList();
        return;
    }

    public static final synthetic int A(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        return p0.f;
    }

    public static final synthetic java.util.List B(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter C(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel D(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        return p0.L();
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        p0.N();
        return;
    }

    public static final synthetic boolean F(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0, androidx.fragment.app.Fragment p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0, int p1, int p2)
    {
        p0.P(p1, p2);
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.Q(p1, p2);
        return;
    }

    private final com.yunke.home.ui.liveStream.bgmusic.ChooseViewModel K()
    {
        return ((com.yunke.home.ui.liveStream.bgmusic.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel L()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.d.getValue());
    }

    private final com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel M()
    {
        return ((com.yunke.home.ui.liveStream.bgmusic.local.ChooseLocalBGMusicViewModel) this.b.getValue());
    }

    private final void N()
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
            v0_1.a(this.e);
        } else {
            this.a = new com.yunke.home.ui.videobank.add.local.GroupListAdapter(this.e);
            int v0_6 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).rvGroupList;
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
            v0_7.y(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$initGroupList$2(this));
        }
        if ((!this.e.isEmpty()) && (this.f == 0)) {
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

    private final void O()
    {
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvTitle.setText(this.getString(com.yunke.home.R$string.home_choose_local_bg_music));
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.C("设置顺序");
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$b(this));
        android.widget.ImageView v1_3 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvConfirm");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$setupViews$2(this), 1, 0);
        this.P(0, 0);
        return;
    }

    private final void P(int p3, int p4)
    {
        String v4_1 = (p4 / 60);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("共计<font color=\'#0375FF\'>");
        v0_1.append(p3);
        v0_1.append("</font>首 可播放<font color=\'#0375FF\'>");
        v0_1.append(v4_1);
        v0_1.append("</font>分钟");
        android.text.Spanned v3_2 = android.text.Html.fromHtml(v0_1.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "fromHtml(...)");
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvBottomMsg.setText(v3_2);
        return;
    }

    private final void Q(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment v0_1 = new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseBGMusicLocalByGroupFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putString("group_id", p4.getGroupId());
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_2 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.h;
        if (v1_0 != 0) {
            v4_2.remove(v1_0);
        }
        v4_2.replace(((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_2.commit();
        this.h = v0_1;
        int v3_1 = this.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void S()
    {
        this.K().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$a(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$subscribe$1(this)));
        androidx.lifecycle.LiveData v0_2 = this.M().h();
        androidx.lifecycle.LifecycleOwner v1_0 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$a v4_1 = new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$subscribe$2(this));
        v0_2.observe(v1_0, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.bgmusic.ChooseViewModel z(com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment p0)
    {
        return p0.K();
    }

    public final void R()
    {
        int v0_7 = this.K().c();
        boolean v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        com.yunke.home.ui.liveStream.audio.sequence.ChooseAudioSequenceSettingDialogFragment2 v1_1 = new com.yunke.home.ui.liveStream.audio.sequence.ChooseAudioSequenceSettingDialogFragment2(v2_2);
        v1_1.a0(v0_7, this.K().a());
        v1_1.b0(new com.yunke.home.ui.liveStream.bgmusic.local.bygroup.ChooseLocalBGMusicTabFragment$c(this));
        com.lxj.xpopup.core.BasePopupView v4_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v4_2).p(v4_2).h(0).o(0).k(0).d(v1_1).J();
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
            v3_2 = v3_1.getBoolean("background_audio", 0);
        }
        this.g = v3_2;
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.K().d(this.L().I(0, this.g));
        this.O();
        this.S();
        this.M().f();
        return;
    }
}
