package com.yunke.home.ui.videobank.add.remote;
public final class RemoteVideoByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final kotlin.c e;
    public String f;
    public int g;
    public final kotlin.c h;

    public RemoteVideoByGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_10 = kotlin.d.b(v1, new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.remote.RemoteVideoTabViewModel), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$viewModels$default$5(this, v0_10));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$special$$inlined$activityViewModels$default$3(this));
        this.g = 1;
        this.h = kotlin.d.b(v1, new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter J(com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment p0)
    {
        return p0.N();
    }

    public static final synthetic int K(com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void L(com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment p0, int p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment p0, com.yunke.home.model.vo.ChooseVideoLibraryVO p1)
    {
        p0.R(p1);
        return;
    }

    private final void Q()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_2.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 5)));
        return;
    }

    private final void S()
    {
        this.P().j().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$a(new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$subscribe$1(this)));
        this.O().e().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$a(new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.O().f();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$a v4_1 = new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$a;
        v4_1(new com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.videobank.add.remote.RemoteVideoTabViewModel v0 = this.P();
        int v1_0 = this.f;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_0 = 0;
        }
        v0.k(v1_0, this.g);
        return;
    }

    public void C()
    {
        super.C();
        this.g = 1;
        com.yunke.home.ui.videobank.add.remote.RemoteVideoTabViewModel v0_1 = this.P();
        int v1_0 = this.f;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_0 = 0;
        }
        v0_1.k(v1_0, this.g);
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter v1 = this.N();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter N()
    {
        return ((com.yunke.home.ui.videobank.add.remote.RemoteVideoAdapter) this.h.getValue());
    }

    public final com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel O()
    {
        return ((com.yunke.home.ui.videobank.add.remote.RemoteVideoViewModel) this.e.getValue());
    }

    public final com.yunke.home.ui.videobank.add.remote.RemoteVideoTabViewModel P()
    {
        return ((com.yunke.home.ui.videobank.add.remote.RemoteVideoTabViewModel) this.d.getValue());
    }

    public final void R(com.yunke.home.model.vo.ChooseVideoLibraryVO p3)
    {
        this.O().g(p3, com.yunke.api.live.model.LivePlatform.CUSTOM);
        android.content.Context v2_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
        com.android.lib.base.utils.l.a.d(v2_1, "已开始下载");
        return;
    }

    public void onCreate(android.os.Bundle p3)
    {
        int v3_3;
        super.onCreate(p3);
        int v3_2 = this.getArguments();
        if (v3_2 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = v3_2.getString("group_id");
        }
        if (v3_3 != 0) {
            this.f = v3_3;
            return;
        } else {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        }
    }

    public void onPause()
    {
        super.onPause();
        com.bumptech.glide.Glide.with(this).pauseRequests();
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.bumptech.glide.Glide.with(this).pauseRequests();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.Q();
        this.S();
        this.c();
        return;
    }

    public void q()
    {
        super.q();
        this.A().getStateLayoutConfig().b(4, this.getString(com.android.lib.base.R$string.base_error_no_data), "去企业后台添加视频");
        return;
    }
}
