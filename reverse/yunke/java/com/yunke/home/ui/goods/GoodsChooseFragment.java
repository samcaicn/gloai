package com.yunke.home.ui.goods;
public final class GoodsChooseFragment extends com.android.lib.base.fragment.list.BaseListFragment {
    public final kotlin.c d;
    public com.yunke.home.model.response.GoodsBean e;
    public int f;
    public final kotlin.c g;

    public GoodsChooseFragment()
    {
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.goods.GoodsChooseViewModel), new com.yunke.home.ui.goods.GoodsChooseFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.goods.GoodsChooseFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.goods.GoodsChooseFragment$special$$inlined$activityViewModels$default$3(this));
        this.f = 1;
        this.g = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.goods.GoodsChooseFragment$goodsAdapter$2(this));
        return;
    }

    public static synthetic void J(com.yunke.home.ui.goods.GoodsChooseFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.goods.GoodsChooseFragment.S(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.goods.GoodsChooseAdapter K(com.yunke.home.ui.goods.GoodsChooseFragment p0)
    {
        return p0.P();
    }

    public static final synthetic int L(com.yunke.home.ui.goods.GoodsChooseFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void M(com.yunke.home.ui.goods.GoodsChooseFragment p0)
    {
        p0.R();
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.goods.GoodsChooseFragment p0, int p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.goods.GoodsChooseFragment p0, com.yunke.home.model.response.GoodsBean p1)
    {
        p0.e = p1;
        return;
    }

    public static final void S(com.yunke.home.ui.goods.GoodsChooseFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        androidx.fragment.app.FragmentActivity v3_2 = p2.e;
        if (v3_2 != null) {
            android.content.Intent v0_3 = new android.content.Intent();
            v0_3.putExtra("result_goods", v3_2);
            p2.requireActivity().setResult(-1, v0_3);
            p2.requireActivity().finish();
            return;
        } else {
            androidx.fragment.app.FragmentActivity v2_2 = p2.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
            com.yunke.base.utils.s.a.a(v2_2, "请选择商品");
            return;
        }
    }

    private final void T()
    {
        androidx.lifecycle.LiveData v0_1 = this.Q().d();
        androidx.lifecycle.LifecycleOwner v1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.goods.GoodsChooseFragment$b v3_1 = new com.yunke.home.ui.goods.GoodsChooseFragment$b;
        v3_1(new com.yunke.home.ui.goods.GoodsChooseFragment$subscribe$1(this));
        v0_1.observe(v1, v3_1);
        return;
    }

    private final void initView()
    {
        ((com.yunke.home.databinding.FragmentGoodsChooseBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.goods.GoodsChooseFragment$a(this));
        com.lihang.ShadowLayout v0_1 = ((com.yunke.home.databinding.FragmentGoodsChooseBinding) this.getVb()).baseListLayout;
        v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        int v2_1 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
        v0_1.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_1, 8)));
        ((com.yunke.home.databinding.FragmentGoodsChooseBinding) this.getVb()).tvBtn.setOnClickListener(new com.yunke.home.ui.goods.f(this));
        return;
    }

    public void B()
    {
        this.Q().e(this.f);
        return;
    }

    public void C()
    {
        super.C();
        this.f = 1;
        this.Q().e(this.f);
        return;
    }

    public s.b F(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        com.yunke.home.ui.goods.GoodsChooseAdapter v2_1 = this.P();
        androidx.recyclerview.widget.RecyclerView v3_3 = ((com.yunke.home.databinding.FragmentGoodsChooseBinding) this.getVb()).baseListLayout;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "baseListLayout");
        return this.H(v2_1, v3_3, 1, 1);
    }

    public final com.yunke.home.ui.goods.GoodsChooseAdapter P()
    {
        return ((com.yunke.home.ui.goods.GoodsChooseAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.goods.GoodsChooseViewModel Q()
    {
        return ((com.yunke.home.ui.goods.GoodsChooseViewModel) this.d.getValue());
    }

    public final void R()
    {
        if (this.e == null) {
            Long v0_4 = this.requireActivity().getIntent().getLongExtra("preselected_goods_id", -1);
            if (v0_4 > 0) {
                int v2_3 = this.P().f();
                int v3 = 0;
                while (v3 < v2_3) {
                    com.yunke.home.model.response.GoodsBean v4_2 = ((com.yunke.home.model.response.GoodsBean) this.P().getItem(v3));
                    if ((v4_2 == null) || (v4_2.getId() != v0_4)) {
                        v3++;
                    } else {
                        this.e = v4_2;
                        this.P().y(Long.valueOf(v0_4));
                        return;
                    }
                }
            }
        }
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.initView();
        this.T();
        this.c();
        return;
    }
}
