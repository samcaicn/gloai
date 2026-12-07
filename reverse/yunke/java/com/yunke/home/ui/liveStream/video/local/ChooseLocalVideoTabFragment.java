package com.yunke.home.ui.liveStream.video.local;
public final class ChooseLocalVideoTabFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$Companion Companion;
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final java.util.List e;
    public int f;
    public boolean g;
    public com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog h;
    public androidx.fragment.app.Fragment i;

    static ChooseLocalVideoTabFragment()
    {
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment.Companion = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$Companion(0);
        return;
    }

    public ChooseLocalVideoTabFragment()
    {
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$activityViewModels$default$1 v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        int v0_13 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$3(v0_13), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$4(0, v0_13), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$5(this, v0_13));
        int v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.ChooseViewModel), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$special$$inlined$activityViewModels$default$3(this));
        this.e = new java.util.ArrayList();
        this.g = 1;
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog A(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.h;
    }

    public static final synthetic int B(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.f;
    }

    public static final synthetic java.util.List C(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter D(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.home.ui.liveStream.QuickLiveViewModel E(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.O();
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel F(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.P();
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        p0.Q();
        return;
    }

    public static final synthetic boolean H(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0, androidx.fragment.app.Fragment p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0, int p1, int p2)
    {
        p0.T(p1, p2);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.U(p1, p2);
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0, int p1)
    {
        p0.X(p1);
        return;
    }

    private final com.yunke.home.ui.liveStream.video.ChooseViewModel N()
    {
        return ((com.yunke.home.ui.liveStream.video.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel O()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.d.getValue());
    }

    private final com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel P()
    {
        return ((com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel) this.b.getValue());
    }

    private final void Q()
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
            v0_7.y(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$initGroupList$2(this));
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

    private final void R()
    {
        this.N().g(this.O().L(0, this.g), this.O().K(), this.O().Y());
        return;
    }

    private final void S()
    {
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvTitle.setText(this.getString(com.yunke.home.R$string.home_choose_local_video));
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.C("设置顺序");
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.y(3);
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.w(com.yunke.home.R$drawable.icon_set_sequece);
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$b(this));
        android.widget.ImageView v1_5 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "tvConfirm");
        x.c.n(v1_5, 0, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$setupViews$2(this), 1, 0);
        this.T(0, 0);
        this.R();
        return;
    }

    private final void T(int p3, int p4)
    {
        String v4_1 = (p4 / 60);
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("共计<font color=\'#0375FF\'>");
        v0_1.append(p3);
        v0_1.append("</font>个视频 可播放<font color=\'#0375FF\'>");
        v0_1.append(v4_1);
        v0_1.append("</font>分钟");
        android.text.Spanned v3_2 = android.text.Html.fromHtml(v0_1.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "fromHtml(...)");
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvBottomMsg.setText(v3_2);
        return;
    }

    private final void U(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment v0_1 = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putInt("group_id", Integer.parseInt(p4.getGroupId()));
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_2 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.i;
        if (v1_0 != 0) {
            v4_2.remove(v1_0);
        }
        v4_2.replace(((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_2.commit();
        this.i = v0_1;
        int v3_1 = this.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void W()
    {
        this.N().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$a(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$subscribe$1(this)));
        this.P().n().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$a(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$subscribe$2(this)));
        this.P().k().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$a(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$subscribe$3(this)));
        androidx.lifecycle.LiveData v0_7 = this.P().i();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$a v4_1 = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$subscribe$4(this));
        v0_7.observe(v1_2, v4_1);
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.ChooseViewModel z(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment p0)
    {
        return p0.N();
    }

    public final void V()
    {
        int v5_2;
        Boolean v1_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireContext(...)");
        java.util.List v2_2 = this.N().e();
        java.util.HashMap v3_1 = this.N().c();
        int v4_1 = this.N().d();
        if (this.O().a0() != com.yunke.api.live.model.LiveType.LIVE_MIX) {
            v5_2 = 0;
        } else {
            v5_2 = 1;
        }
        this.h = new com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog(v1_0, v2_2, v3_1, v4_1, v5_2, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoTabFragment$c(this));
        Boolean v1_2 = Boolean.FALSE;
        new y1.a$a(this.requireContext()).i(v1_2).p(v1_2).h(0).o(0).k(0).d(this.h).J();
        return;
    }

    public final void X(int p3)
    {
        int v1_1;
        int v0_3 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvCount;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "tvCount");
        if (p3 <= null) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        String v3_1;
        x.c.s(v0_3, v1_1);
        android.widget.TextView v2_3 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvCount;
        if (p3 <= 99) {
            v3_1 = String.valueOf(p3);
        } else {
            v3_1 = "99+";
        }
        v2_3.setText(v3_1);
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        androidx.transition.Transition v3_5;
        super.onCreate(p3);
        androidx.transition.Transition v3_4 = this.getArguments();
        if (v3_4 == null) {
            v3_5 = this.g;
        } else {
            v3_5 = v3_4.getBoolean("background_video", 1);
        }
        this.g = v3_5;
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.N().f(this.O().L(0, this.g));
        this.S();
        this.W();
        this.P().j();
        return;
    }
}
