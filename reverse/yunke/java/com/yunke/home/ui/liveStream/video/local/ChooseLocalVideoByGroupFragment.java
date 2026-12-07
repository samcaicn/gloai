package com.yunke.home.ui.liveStream.video.local;
public final class ChooseLocalVideoByGroupFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public int d;
    public int e;
    public final kotlin.c f;
    public final kotlin.c g;
    public final kotlin.c h;

    public ChooseLocalVideoByGroupFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_10 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$1(this)));
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$5(this, v0_10));
        kotlin.c v0_5 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$6(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$chooseViewModel$2(this)));
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.video.ChooseViewModel), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$7(v0_5), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$8(0, v0_5), new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$special$$inlined$viewModels$default$9(this, v0_5));
        this.h = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$adapter$2(this));
        return;
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter J(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment p0)
    {
        return p0.N();
    }

    public static final synthetic com.yunke.home.ui.liveStream.video.ChooseViewModel K(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment p0)
    {
        return p0.O();
    }

    public static final synthetic int L(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void M(com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    private final void Q()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        v0_2.setItemAnimator(0);
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 10)));
        return;
    }

    private final void R()
    {
        androidx.lifecycle.LiveData v0_1 = this.P().o();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$a v3_1 = new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$a;
        v3_1(new com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoByGroupFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void C()
    {
        super.C();
        this.d = 0;
        this.P().p(this.e, this.O().e());
        return;
    }

    public s.b F(android.view.View p8, android.os.Bundle p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter v1 = this.N();
        androidx.recyclerview.widget.RecyclerView v2 = ((com.yunke.home.databinding.FragmentChooseMediaBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "baseListLayout");
        return com.android.lib.base.fragment.list.BaseListFragment.I(this, v1, v2, 0, 0, 8, 0);
    }

    public final com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter N()
    {
        return ((com.yunke.home.ui.liveStream.video.remote.ChooseVideoAdapter) this.h.getValue());
    }

    public final com.yunke.home.ui.liveStream.video.ChooseViewModel O()
    {
        return ((com.yunke.home.ui.liveStream.video.ChooseViewModel) this.g.getValue());
    }

    public final com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel P()
    {
        return ((com.yunke.home.ui.liveStream.video.local.ChooseLocalVideoViewModel) this.f.getValue());
    }

    public void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        int v3_2 = this.getArguments();
        if (v3_2 == 0) {
            com.android.lib.base.fragment.tools.b.c(this, 0, 1, 0);
            return;
        } else {
            this.e = v3_2.getInt("group_id");
            return;
        }
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.Q();
        this.R();
        this.c();
        return;
    }
}
