package com.yunke.home.ui.goods;
public final class GoodsListFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public int d;
    public final kotlin.c e;
    public final kotlin.c f;
    public final androidx.activity.result.ActivityResultLauncher g;

    public GoodsListFragment()
    {
        this.d = 1;
        String v1_3 = kotlin.LazyThreadSafetyMode.NONE;
        androidx.activity.result.ActivityResultLauncher v0_10 = kotlin.d.b(v1_3, new com.yunke.home.ui.goods.GoodsListFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.goods.GoodsListFragment$special$$inlined$viewModels$default$1(this)));
        this.e = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.goods.GoodsViewModel), new com.yunke.home.ui.goods.GoodsListFragment$special$$inlined$viewModels$default$3(v0_10), new com.yunke.home.ui.goods.GoodsListFragment$special$$inlined$viewModels$default$4(0, v0_10), new com.yunke.home.ui.goods.GoodsListFragment$special$$inlined$viewModels$default$5(this, v0_10));
        this.f = kotlin.d.b(v1_3, new com.yunke.home.ui.goods.GoodsListFragment$adapter$2(this));
        androidx.activity.result.ActivityResultLauncher v0_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.goods.g(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "registerForActivityResult(...)");
        this.g = v0_8;
        return;
    }

    public static synthetic void J(com.yunke.home.ui.goods.GoodsListFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.goods.GoodsListFragment.Q(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.goods.GoodsListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.goods.GoodsListFragment.W(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.home.ui.goods.GoodsListFragment p0, String p1, android.os.Bundle p2)
    {
        com.yunke.home.ui.goods.GoodsListFragment.U(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.ui.goods.GoodsAdapter M(com.yunke.home.ui.goods.GoodsListFragment p0)
    {
        return p0.R();
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher N(com.yunke.home.ui.goods.GoodsListFragment p0)
    {
        return p0.g;
    }

    public static final synthetic int O(com.yunke.home.ui.goods.GoodsListFragment p0)
    {
        return p0.d;
    }

    public static final synthetic void P(com.yunke.home.ui.goods.GoodsListFragment p0, int p1)
    {
        p0.d = p1;
        return;
    }

    public static final void Q(com.yunke.home.ui.goods.GoodsListFragment p1, androidx.activity.result.ActivityResult p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p2.getResultCode() == -1) {
            p1.C();
        }
        return;
    }

    public static final void U(com.yunke.home.ui.goods.GoodsListFragment p3, String p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "bundle");
        Long v4_6 = p5.getInt("position", -1);
        if ((v4_6 >= null) && (v4_6 < p3.R().f())) {
            Long v4_2 = ((com.yunke.home.model.response.Goods) p3.R().getItem(v4_6));
            if (v4_2 != null) {
                androidx.activity.result.ActivityResultLauncher v5_4 = p3.g;
                android.content.Intent v3_1 = p3.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
                v5_4.launch(com.yunke.home.ui.goods.add.AddGoodsActivity.Companion.newIntent(v3_1, Long.valueOf(v4_2.getId())));
            }
        }
        return;
    }

    public static final void W(com.yunke.home.ui.goods.GoodsListFragment p3, String p4, android.os.Bundle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "bundle");
        int v4_3 = p5.getInt("position", -1);
        if ((v4_3 >= 0) && (v4_3 < p3.R().f())) {
            com.yunke.home.model.response.Goods v5_5 = ((com.yunke.home.model.response.Goods) p3.R().getItem(v4_3));
            if (v5_5 != null) {
                p3.S().d(v5_5.getId());
                p3.R().removeAt(v4_3);
            }
        }
        return;
    }

    private final void Z()
    {
        androidx.lifecycle.LiveData v0_1 = this.S().e();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.goods.GoodsListFragment$a v3_1 = new com.yunke.home.ui.goods.GoodsListFragment$a;
        v3_1(new com.yunke.home.ui.goods.GoodsListFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    public void B()
    {
        this.S().f(this.d);
        return;
    }

    public void C()
    {
        super.C();
        this.d = 1;
        this.S().f(this.d);
        return;
    }

    public s.b F(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        com.yunke.home.ui.goods.GoodsAdapter v2_1 = this.R();
        androidx.recyclerview.widget.RecyclerView v3_3 = ((com.yunke.home.databinding.FragmentGoodsListBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "baseListLayout");
        return this.H(v2_1, v3_3, 1, 1);
    }

    public final com.yunke.home.ui.goods.GoodsAdapter R()
    {
        return ((com.yunke.home.ui.goods.GoodsAdapter) this.f.getValue());
    }

    public final com.yunke.home.ui.goods.GoodsViewModel S()
    {
        return ((com.yunke.home.ui.goods.GoodsViewModel) this.e.getValue());
    }

    public final void T()
    {
        this.getChildFragmentManager().setFragmentResultListener("goods_option_request_edit", this.getViewLifecycleOwner(), new com.yunke.home.ui.goods.i(this));
        return;
    }

    public final void V()
    {
        this.getChildFragmentManager().setFragmentResultListener("goods_option_request_delete", this.getViewLifecycleOwner(), new com.yunke.home.ui.goods.h(this));
        return;
    }

    public final void X()
    {
        androidx.recyclerview.widget.RecyclerView v0_2 = ((com.yunke.home.databinding.FragmentGoodsListBinding) this.getVb()).baseListLayout;
        v0_2.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v3_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
        v0_2.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v3_1, 10)));
        return;
    }

    public final void Y()
    {
        ((com.yunke.home.databinding.FragmentGoodsListBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.goods.GoodsListFragment$b(this));
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.X();
        this.Y();
        this.V();
        this.T();
        this.Z();
        this.c();
        return;
    }
}
