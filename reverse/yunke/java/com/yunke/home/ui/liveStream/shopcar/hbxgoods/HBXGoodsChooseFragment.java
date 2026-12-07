package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
public final class HBXGoodsChooseFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;

    public HBXGoodsChooseFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_9 = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$special$$inlined$viewModels$default$1(this)));
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel), new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$special$$inlined$viewModels$default$3(v0_9), new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$special$$inlined$viewModels$default$4(0, v0_9), new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$special$$inlined$viewModels$default$5(this, v0_9));
        this.e = kotlin.d.a(new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$excludeIds$2(this));
        this.f = kotlin.d.b(v1, new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$adapter$2(this));
        return;
    }

    public static final synthetic java.util.HashSet J(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment p0)
    {
        return p0.M();
    }

    public static final synthetic com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel K(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment p0)
    {
        return p0.N();
    }

    private final void O()
    {
        ((com.yunke.home.databinding.FragmentHbxGoodsChooseBinding) this.getVb()).titleBar.H(this.getString(com.yunke.home.R$string.home_shop_car_choose_digital_goods));
        ((com.yunke.home.databinding.FragmentHbxGoodsChooseBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$b(this));
        androidx.recyclerview.widget.RecyclerView v0_5 = ((com.yunke.home.databinding.FragmentHbxGoodsChooseBinding) this.getVb()).baseListLayout;
        v0_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        v0_5.setItemAnimator(0);
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_5.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 12)));
        return;
    }

    private final void P()
    {
        androidx.lifecycle.LiveData v0_1 = this.N().j();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$a v3_1 = new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$a;
        v3_1(new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        super.B();
        this.N().l();
        return;
    }

    public void C()
    {
        super.C();
        this.N().m();
        return;
    }

    public s.b F(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter v2_1 = this.L();
        androidx.recyclerview.widget.RecyclerView v3_3 = ((com.yunke.home.databinding.FragmentHbxGoodsChooseBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "baseListLayout");
        return this.H(v2_1, v3_3, 1, 1);
    }

    public final com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter L()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter) this.f.getValue());
    }

    public final java.util.HashSet M()
    {
        return ((java.util.HashSet) this.e.getValue());
    }

    public final com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel N()
    {
        return ((com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseViewModel) this.d.getValue());
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.O();
        this.P();
        this.c();
        return;
    }
}
