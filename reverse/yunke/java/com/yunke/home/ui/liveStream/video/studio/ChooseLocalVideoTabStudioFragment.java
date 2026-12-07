package com.yunke.home.ui.liveStream.video.studio;
public final class ChooseLocalVideoTabStudioFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public com.yunke.home.ui.videobank.add.local.GroupListAdapter a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final java.util.List d;
    public int e;
    public com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog f;
    public androidx.fragment.app.Fragment g;

    public ChooseLocalVideoTabStudioFragment()
    {
        kotlin.reflect.c v1_2 = kotlin.LazyThreadSafetyMode.NONE;
        java.util.ArrayList v0_9 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$1(this)));
        this.b = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$3(v0_9), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$4(0, v0_9), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$5(this, v0_9));
        java.util.ArrayList v0_5 = kotlin.d.b(v1_2, new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$7(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$6(this)));
        this.c = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.ChooseViewModel), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$8(v0_5), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$9(0, v0_5), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$special$$inlined$viewModels$default$10(this, v0_5));
        this.d = new java.util.ArrayList();
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.sequence.local.LocalVideoSettingDialog A(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0)
    {
        return p0.f;
    }

    public static final synthetic int B(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0)
    {
        return p0.e;
    }

    public static final synthetic java.util.List C(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.local.GroupListAdapter D(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0)
    {
        return p0.a;
    }

    public static final synthetic void E(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0)
    {
        p0.M();
        return;
    }

    public static final synthetic void F(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0, androidx.fragment.app.Fragment p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void G(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0, int p1, int p2)
    {
        p0.O(p1, p2);
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0, com.yunke.home.model.vo.GroupVO p1, int p2)
    {
        p0.P(p1, p2);
        return;
    }

    public static final synthetic void J(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0, int p1)
    {
        p0.R(p1);
        return;
    }

    private final com.yunke.home.ui.liveStream.video.ChooseViewModel K()
    {
        return ((com.yunke.home.ui.liveStream.video.ChooseViewModel) this.c.getValue());
    }

    private final com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel L()
    {
        return ((com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel) this.b.getValue());
    }

    private final void M()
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
            v0_1.a(this.d);
        } else {
            this.a = new com.yunke.home.ui.videobank.add.local.GroupListAdapter(this.d);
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
            v0_7.y(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$initGroupList$2(this));
        }
        if ((!this.d.isEmpty()) && (this.e == 0)) {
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

    private final void N()
    {
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvTitle.setText(this.getString(com.yunke.home.R$string.home_choose_local_video));
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.C(0);
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.x(0);
        ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$b(this));
        android.widget.ImageView v1_3 = ((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).tvConfirm;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvConfirm");
        x.c.n(v1_3, 0, new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$setupViews$2(this), 1, 0);
        this.O(0, 0);
        return;
    }

    private final void O(int p3, int p4)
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

    private final void P(com.yunke.home.model.vo.GroupVO p4, int p5)
    {
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment v0_1 = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment();
        int v1_6 = new android.os.Bundle();
        v1_6.putInt("group_id", Integer.parseInt(p4.getGroupId()));
        v0_1.setArguments(v1_6);
        androidx.fragment.app.FragmentTransaction v4_2 = this.getChildFragmentManager().beginTransaction();
        int v1_0 = this.g;
        if (v1_0 != 0) {
            v4_2.remove(v1_0);
        }
        v4_2.replace(((com.yunke.home.databinding.FragmentChooseLocalMediaTabBinding) this.getVb()).fragmentContainer.getId(), v0_1);
        v4_2.commit();
        this.g = v0_1;
        int v3_1 = this.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupListAdapter");
            v3_1 = 0;
        }
        v3_1.z(p5);
        return;
    }

    private final void Q()
    {
        this.K().b().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$a(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$subscribe$1(this)));
        this.L().n().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$a(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$subscribe$2(this)));
        this.L().k().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$a(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$subscribe$3(this)));
        androidx.lifecycle.LiveData v0_7 = this.L().i();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$a v4_1 = new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$a;
        v4_1(new com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment$subscribe$4(this));
        v0_7.observe(v1_2, v4_1);
        return;
    }

    private final void R(int p1)
    {
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.ChooseViewModel z(com.yunke.home.ui.liveStream.video.studio.ChooseLocalVideoTabStudioFragment p0)
    {
        return p0.K();
    }

    public void onCreate(android.os.Bundle p2)
    {
        super.onCreate(p2);
        this.setEnterTransition(androidx.transition.TransitionInflater.from(this.requireContext()).inflateTransition(com.yunke.home.R$transition.slide_right));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.N();
        this.Q();
        this.L().j();
        return;
    }
}
