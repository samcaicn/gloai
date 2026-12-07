package com.yunke.home.ui.script;
public final class ScriptComposeFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.script.ScriptComposeFragment$Companion Companion;
    public final kotlin.c a;
    public com.yunke.home.ui.script.ScriptComposeGoodsAdapter b;
    public com.yunke.home.ui.script.ScriptComposeScriptAdapter c;
    public final androidx.activity.result.ActivityResultLauncher d;
    public final androidx.activity.result.ActivityResultLauncher e;
    public final androidx.activity.result.ActivityResultLauncher f;
    public final androidx.activity.result.ActivityResultLauncher g;

    static ScriptComposeFragment()
    {
        com.yunke.home.ui.script.ScriptComposeFragment.Companion = new com.yunke.home.ui.script.ScriptComposeFragment$Companion(0);
        return;
    }

    public ScriptComposeFragment()
    {
        androidx.activity.result.ActivityResultLauncher v0_15 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.script.ScriptComposeFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.script.ScriptComposeFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.script.ScriptComposeViewModel), new com.yunke.home.ui.script.ScriptComposeFragment$special$$inlined$viewModels$default$3(v0_15), new com.yunke.home.ui.script.ScriptComposeFragment$special$$inlined$viewModels$default$4(0, v0_15), new com.yunke.home.ui.script.ScriptComposeFragment$special$$inlined$viewModels$default$5(this, v0_15));
        androidx.activity.result.ActivityResultLauncher v0_5 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.h(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "registerForActivityResult(...)");
        this.d = v0_5;
        androidx.activity.result.ActivityResultLauncher v0_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.i(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "registerForActivityResult(...)");
        this.e = v0_8;
        androidx.activity.result.ActivityResultLauncher v0_11 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.j(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "registerForActivityResult(...)");
        this.f = v0_11;
        androidx.activity.result.ActivityResultLauncher v0_14 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.k(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "registerForActivityResult(...)");
        this.g = v0_14;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.script.ScriptComposeFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.L(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.script.ScriptComposeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.T(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.script.ScriptComposeFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.R(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.script.ScriptComposeFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.O(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.script.ScriptComposeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.V(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.script.ScriptComposeFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.W(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.script.ScriptComposeGoodsAdapter G(com.yunke.home.ui.script.ScriptComposeFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.home.ui.script.ScriptComposeScriptAdapter H(com.yunke.home.ui.script.ScriptComposeFragment p0)
    {
        return p0.c;
    }

    public static final synthetic androidx.activity.result.ActivityResultLauncher I(com.yunke.home.ui.script.ScriptComposeFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.script.ScriptComposeViewModel J(com.yunke.home.ui.script.ScriptComposeFragment p0)
    {
        return p0.N();
    }

    public static final synthetic void K(com.yunke.home.ui.script.ScriptComposeFragment p0, int p1)
    {
        p0.Y(p1);
        return;
    }

    public static final void L(com.yunke.home.ui.script.ScriptComposeFragment p5, androidx.activity.result.ActivityResult p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        if (p6.getResultCode() == -1) {
            String v0_3 = p6.getData();
            if (v0_3 != null) {
                String v0_1 = v0_3.getStringExtra("script_content");
                if (v0_1 != null) {
                    long v6_1 = p6.getData();
                    long v1_0 = -1;
                    if (v6_1 != 0) {
                        v1_0 = v6_1.getLongExtra("goods_id", -1);
                    }
                    if (v1_0 >= 0) {
                        p5.N().p(v1_0, v0_1);
                    }
                }
            }
        }
        return;
    }

    public static final void O(com.yunke.home.ui.script.ScriptComposeFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            com.yunke.home.model.response.GoodsBean v3_1 = com.yunke.home.ui.goods.GoodsChooseActivity.Companion.getResultGoods(p3.getData());
            if (v3_1 != null) {
                p2.N().o(v3_1);
                return;
            }
        }
        return;
    }

    public static final void P(com.yunke.home.ui.script.ScriptComposeFragment p5, androidx.activity.result.ActivityResult p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        if (p6.getResultCode() == -1) {
            String v0_3 = p6.getData();
            if (v0_3 != null) {
                String v0_1 = v0_3.getStringExtra("script_content");
                if (v0_1 != null) {
                    long v6_1 = p6.getData();
                    long v1_0 = -1;
                    if (v6_1 != 0) {
                        v1_0 = v6_1.getLongExtra("goods_id", -1);
                    }
                    if (v1_0 >= 0) {
                        p5.N().p(v1_0, v0_1);
                    }
                }
            }
        }
        return;
    }

    private final void Q()
    {
        this.N().u().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.script.ScriptComposeFragment$a(new com.yunke.home.ui.script.ScriptComposeFragment$observeViewModel$1(this)));
        this.N().w().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.script.ScriptComposeFragment$a(new com.yunke.home.ui.script.ScriptComposeFragment$observeViewModel$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.N().r();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.script.ScriptComposeFragment$a v4_1 = new com.yunke.home.ui.script.ScriptComposeFragment$a;
        v4_1(new com.yunke.home.ui.script.ScriptComposeFragment$observeViewModel$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public static final void R(com.yunke.home.ui.script.ScriptComposeFragment p11, androidx.activity.result.ActivityResult p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "this$0");
        if (p12.getResultCode() == -1) {
            long v6;
            long v0_5 = p12.getData();
            long v1_0 = -1;
            if (v0_5 == 0) {
                v6 = -1;
            } else {
                v6 = v0_5.getLongExtra("script_id", -1);
            }
            long v0_1 = p12.getData();
            if (v0_1 != 0) {
                v1_0 = v0_1.getLongExtra("goods_id", -1);
            }
            long v8 = v1_0;
            long v12_1 = p12.getData();
            if (v12_1 != 0) {
                String v10 = v12_1.getStringExtra("updated_content");
                if ((v10 != null) && ((v6 >= 0) && (v8 >= 0))) {
                    p11.N().G(v6, v8, v10);
                }
            }
        }
        return;
    }

    public static final void T(com.yunke.home.ui.script.ScriptComposeFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.d.launch(new android.content.Intent(p2.requireContext(), com.yunke.home.ui.goods.GoodsChooseActivity));
        return;
    }

    public static final void V(com.yunke.home.ui.script.ScriptComposeFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.android.lib.base.utils.l v4_3 = p3.N().v();
        if (v4_3 != null) {
            androidx.activity.result.ActivityResultLauncher v1 = p3.e;
            android.content.Intent v3_1 = p3.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            v1.launch(com.yunke.home.ui.script.create.CreateScriptActivity.Companion.intentForResult(v3_1, v4_3));
            return;
        } else {
            android.content.Intent v3_3 = p3.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_3, "请先选择左侧商品");
            return;
        }
    }

    public static final void W(com.yunke.home.ui.script.ScriptComposeFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.android.lib.base.utils.l v4_3 = p3.N().v();
        if (v4_3 != null) {
            androidx.activity.result.ActivityResultLauncher v1 = p3.g;
            android.content.Intent v3_1 = p3.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            v1.launch(com.yunke.home.ui.script.ManualInputScriptActivity.Companion.newIntent(v3_1, v4_3));
            return;
        } else {
            android.content.Intent v3_3 = p3.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v3_3, "请先选择左侧商品");
            return;
        }
    }

    private final void X()
    {
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.script.ScriptComposeFragment$b(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.script.ScriptComposeFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.ScriptComposeFragment.P(p0, p1);
        return;
    }

    public final Long M()
    {
        Long v5_1 = this.getArguments();
        if (v5_1 != null) {
            Long v5_2 = Long.valueOf(v5_1.getLong("room_script_id", -1));
            if (v5_2.longValue() >= 0) {
                return v5_2;
            }
        }
        return 0;
    }

    public final com.yunke.home.ui.script.ScriptComposeViewModel N()
    {
        return ((com.yunke.home.ui.script.ScriptComposeViewModel) this.a.getValue());
    }

    public final void S()
    {
        this.b = new com.yunke.home.ui.script.ScriptComposeGoodsAdapter(new com.yunke.home.ui.script.ScriptComposeFragment$setupGoodsList$1(this), new com.yunke.home.ui.script.ScriptComposeFragment$setupGoodsList$2(this));
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvGoods.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        android.widget.TextView v0_4 = ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvGoods;
        com.yunke.home.ui.script.l v1_4 = this.b;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("goodsAdapter");
            v1_4 = 0;
        }
        v0_4.setAdapter(v1_4);
        android.widget.TextView v0_7 = ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvGoods;
        com.yunke.home.ui.script.ScriptComposeFragment$setupGoodsList$3 v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        v0_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_2, 6)));
        new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.home.ui.script.ScriptComposeGoodsItemTouchHelperCallback(new com.yunke.home.ui.script.ScriptComposeFragment$setupGoodsList$3(this))).attachToRecyclerView(((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvGoods);
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).btnAddGoods.setOnClickListener(new com.yunke.home.ui.script.l(this));
        return;
    }

    public final void U()
    {
        this.c = new com.yunke.home.ui.script.ScriptComposeScriptAdapter(new com.yunke.home.ui.script.ScriptComposeFragment$setupScriptList$1(this), new com.yunke.home.ui.script.ScriptComposeFragment$setupScriptList$2(this));
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvScripts.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        android.widget.TextView v0_4 = ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvScripts;
        com.yunke.home.ui.script.g v1_4 = this.c;
        if (v1_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("scriptAdapter");
            v1_4 = 0;
        }
        v0_4.setAdapter(v1_4);
        android.widget.TextView v0_7 = ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvScripts;
        int v2_2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        v0_7.addItemDecoration(new com.yunke.home.util.SpaceItemDecoration(0, com.android.lib.base.utils.j.b(v2_2, 6)));
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).rvScripts.addOnScrollListener(new com.yunke.home.ui.script.ScriptComposeFragment$setupScriptList$3(this));
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).btnAddScriptAi.setOnClickListener(new com.yunke.home.ui.script.f(this));
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) this.getVb()).btnAddScriptManual.setOnClickListener(new com.yunke.home.ui.script.g(this));
        return;
    }

    public final void Y(int p5)
    {
        int v5_1;
        int v0 = 0;
        if (p5 < 0) {
            v5_1 = 0;
        } else {
            v5_1 = 1;
        }
        int v3_0;
        androidx.recyclerview.widget.RecyclerView v1_3 = this.getVb();
        if (v5_1 == 0) {
            v3_0 = 0;
        } else {
            v3_0 = 8;
        }
        int v3_1;
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) v1_3).tvScriptPlaceholder.setVisibility(v3_0);
        androidx.recyclerview.widget.RecyclerView v1_0 = this.getVb();
        if (v5_1 == 0) {
            v3_1 = 8;
        } else {
            v3_1 = 0;
        }
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) v1_0).rvScripts.setVisibility(v3_1);
        android.widget.LinearLayout v4_1 = this.getVb();
        if (v5_1 == 0) {
            v0 = 8;
        }
        ((com.yunke.home.databinding.FragmentScriptComposeBinding) v4_1).btnScriptActions.setVisibility(v0);
        return;
    }

    public void onViewPrepared(android.view.View p1, android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        this.N().D(this.M());
        this.X();
        this.S();
        this.U();
        this.Q();
        return;
    }
}
