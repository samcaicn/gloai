package com.yunke.home.ui.blocked;
public final class BlockedFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public final kotlin.c a;

    public BlockedFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.MainViewModel), new com.yunke.home.ui.blocked.BlockedFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.blocked.BlockedFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.blocked.BlockedFragment$special$$inlined$activityViewModels$default$3(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.blocked.BlockedFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.blocked.BlockedFragment.D(p0, p1);
        return;
    }

    private final com.yunke.home.ui.MainViewModel B()
    {
        return ((com.yunke.home.ui.MainViewModel) this.a.getValue());
    }

    public static final void C(com.yunke.home.ui.blocked.BlockedFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.B().F(1);
        return;
    }

    public static final void D(com.yunke.home.ui.blocked.BlockedFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.B().H();
        return;
    }

    public static synthetic void z(com.yunke.home.ui.blocked.BlockedFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.blocked.BlockedFragment.C(p0, p1);
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        com.yunke.home.ui.blocked.b v4_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        this.B().x().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.blocked.BlockedFragment$a(new com.yunke.home.ui.blocked.BlockedFragment$onViewCreated$1(this)));
        ((com.yunke.home.databinding.FragmentBlockedBinding) this.getVb()).slRetry.setOnClickListener(new com.yunke.home.ui.blocked.a(this));
        if (!com.yunke.base.data.d.a.s()) {
            v4_5 = 8;
        } else {
            v4_5 = 0;
        }
        ((com.yunke.home.databinding.FragmentBlockedBinding) this.getVb()).tvLogout.setVisibility(v4_5);
        ((com.yunke.home.databinding.FragmentBlockedBinding) this.getVb()).tvLogout.setOnClickListener(new com.yunke.home.ui.blocked.b(this));
        return;
    }
}
