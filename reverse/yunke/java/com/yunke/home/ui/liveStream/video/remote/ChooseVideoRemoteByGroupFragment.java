package com.yunke.home.ui.liveStream.video.remote;
public final class ChooseVideoRemoteByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;
    public String g;
    public int h;
    public final kotlin.c i;

    public ChooseVideoRemoteByGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_14 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$3(v0_14), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$4(0, v0_14), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$5(this, v0_14));
        kotlin.c v0_5 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$6(new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$chooseViewModel$2(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.ChooseViewModel), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$7(v0_5), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$8(0, v0_5), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$viewModels$default$9(this, v0_5));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$special$$inlined$activityViewModels$default$3(this));
        this.h = 1;
        this.i = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter J(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment p0)
    {
        return p0.N();
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.ChooseViewModel K(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment p0)
    {
        return p0.O();
    }

    public static final synthetic int L(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment p0)
    {
        return p0.h;
    }

    public static final synthetic void M(com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment p0, int p1)
    {
        p0.h = p1;
        return;
    }

    private final com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter N()
    {
        return ((com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter) this.i.getValue());
    }

    private final com.yunke.home.ui.liveStream.video.ChooseViewModel O()
    {
        return ((com.yunke.home.ui.liveStream.video.ChooseViewModel) this.e.getValue());
    }

    private final com.yunke.home.ui.liveStream.QuickLiveViewModel P()
    {
        return ((com.yunke.home.ui.liveStream.QuickLiveViewModel) this.f.getValue());
    }

    private final void R()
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
        androidx.lifecycle.LiveData v0_1 = this.Q().g();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$a v3_1 = new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$a;
        v3_1(new com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteByGroupFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        super.B();
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel v0 = this.Q();
        int v1_0 = this.g;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_0 = 0;
        }
        v0.h(v1_0, this.O().e(), this.h, this.P().f());
        return;
    }

    public void C()
    {
        super.C();
        this.h = 1;
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel v0_1 = this.Q();
        int v1_0 = this.g;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
            v1_0 = 0;
        }
        v0_1.h(v1_0, this.O().e(), this.h, this.P().f());
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter v1 = this.N();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 1, 0, 8, 0);
    }

    public final com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel Q()
    {
        return ((com.yunke.home.ui.liveStream.video.remote.ChooseVideoRemoteViewModel) this.d.getValue());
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
            this.g = v3_3;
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
        com.bumptech.glide.Glide.with(this).resumeRequests();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.R();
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
