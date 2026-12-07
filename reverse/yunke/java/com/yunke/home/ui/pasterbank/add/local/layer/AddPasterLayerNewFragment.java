package com.yunke.home.ui.pasterbank.add.local.layer;
public final class AddPasterLayerNewFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$Companion Companion;
    public final kotlin.c a;
    public com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper b;
    public int c;
    public com.yunke.home.model.db.table.PasterLayerConfigEntity d;
    public long e;
    public com.yunke.api.live.model.RatioType f;
    public final kotlin.c g;

    static AddPasterLayerNewFragment()
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.Companion = new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$Companion(0);
        return;
    }

    public AddPasterLayerNewFragment()
    {
        kotlin.LazyThreadSafetyMode v1 = kotlin.LazyThreadSafetyMode.NONE;
        kotlin.c v0_7 = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel), new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$special$$inlined$viewModels$default$3(v0_7), new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$special$$inlined$viewModels$default$4(0, v0_7), new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$special$$inlined$viewModels$default$5(this, v0_7));
        this.f = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
        this.g = kotlin.d.b(v1, new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$layerListAdapter$2(this));
        return;
    }

    public static synthetic void A(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.X(p0, p1);
        return;
    }

    public static synthetic androidx.core.view.WindowInsetsCompat B(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1, androidx.core.view.WindowInsetsCompat p2)
    {
        return com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.c0(p0, p1, p2);
    }

    public static synthetic void C(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.Z(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.W(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.Y(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.V(p0, p1);
        return;
    }

    public static synthetic void G(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.T(p0, p1);
        return;
    }

    public static synthetic void H(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.U(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity I(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0)
    {
        return p0.d;
    }

    public static final synthetic long J(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p2)
    {
        return p2.e;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper K(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.api.live.model.RatioType L(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel M(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0)
    {
        return p0.Q();
    }

    public static final synthetic void N(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a p1)
    {
        p0.R(p1);
        return;
    }

    public static final synthetic void O(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, com.yunke.home.model.db.table.PasterLayerConfigEntity p1)
    {
        p0.b0(p1);
        return;
    }

    private final void S()
    {
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$initViews$1(this, 0), 3, 0);
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).tvSure.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.b(this));
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).showTips.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.c(this));
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).ivClose.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.d(this));
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).ivLayerIndicator.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.e(this));
        android.widget.TextView v0_15 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).rvLayerList;
        v0_15.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 1, 1));
        v0_15.setAdapter(this.P());
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).llChangeCamera.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.f(this));
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).clAddPaster.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.g(this));
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).clAddBackground.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.h(this));
        ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.getVb()).tvSave.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.layer.i(this));
        return;
    }

    public static final void T(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        y.d v1_7 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p1.getVb()).llTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "llTips");
        x.c.s(v1_7, 0);
        com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().putBoolean("home_show_paster_tips", 0);
        return;
    }

    public static final void U(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        androidx.appcompat.widget.LinearLayoutCompat v2_3 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p1.getVb()).llTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "llTips");
        boolean v1_2 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p1.getVb()).llTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "llTips");
        x.c.s(v2_3, x.c.h(v1_2));
        return;
    }

    public static final void V(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.android.lib.base.fragment.tools.b.c(p2, 0, 1, 0);
        return;
    }

    public static final void W(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p2.setSelected((p2.isSelected() ^ 1));
        androidx.recyclerview.widget.RecyclerView v1_3 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p1.getVb()).rvLayerList;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "rvLayerList");
        x.c.s(v1_3, p2.isSelected());
        return;
    }

    public static final void X(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.r();
        }
        return;
    }

    public static final void Y(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        j1.f.c(p2).e(k1.d.c()).h(1).c(0).a(0).b(1).d(1).g(l2.a.g()).forResult(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$a(p2));
        return;
    }

    public static final void Z(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        j1.f.c(p2).e(k1.d.c()).h(1).c(0).a(0).b(1).d(1).g(l2.a.g()).forResult(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$b(p2));
        return;
    }

    public static final void a0(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0();
        return;
    }

    public static final androidx.core.view.WindowInsetsCompat c0(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p3, android.view.View p4, androidx.core.view.WindowInsetsCompat p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "insets");
        androidx.constraintlayout.widget.ConstraintLayout v4_7 = p5.getInsets(androidx.core.view.WindowInsetsCompat$Type.systemBars());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "getInsets(...)");
        p3.c = v4_7.top;
        androidx.constraintlayout.widget.ConstraintLayout v4_4 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) p3.getVb()).root;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "root");
        v4_4.setPadding(v4_4.getPaddingLeft(), p3.c, v4_4.getPaddingRight(), v4_4.getPaddingBottom());
        return p5;
    }

    private final void e0()
    {
        this.Q().m().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$c(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$subscribe$1(this)));
        this.Q().o().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$c(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$subscribe$2(this)));
        androidx.lifecycle.LiveData v0_4 = this.Q().j();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$c v4_1 = new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$c;
        v4_1(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$subscribe$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    public static synthetic void z(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.a0(p0, p1);
        return;
    }

    public final com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter P()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter) this.g.getValue());
    }

    public final com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel Q()
    {
        return ((com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel) this.a.getValue());
    }

    public final void R(com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a p2)
    {
        if (!(p2 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$e)) {
            if (!(p2 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$c)) {
                if (!(p2 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$b)) {
                    if (!(p2 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$a)) {
                        if ((p2 instanceof com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$d)) {
                            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v1_1 = this.b;
                            if (v1_1 != null) {
                                v1_1.E(((com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$d) p2).a());
                            }
                        }
                    } else {
                        this.P().removeAt(((com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$a) p2).a());
                        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v1_2 = this.b;
                        if (v1_2 != null) {
                            v1_2.s();
                            return;
                        }
                    }
                } else {
                    com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v1_3 = this.b;
                    if (v1_3 != null) {
                        v1_3.B();
                        return;
                    }
                }
            } else {
                com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v1_4 = this.b;
                if (v1_4 != null) {
                    v1_4.C();
                    return;
                }
            }
        } else {
            com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v1_5 = this.b;
            if (v1_5 != null) {
                v1_5.I(((com.yunke.home.ui.pasterbank.add.local.layer.LayerListAdapter$a$e) p2).a());
                return;
            }
        }
        return;
    }

    public final void b0(com.yunke.home.model.db.table.PasterLayerConfigEntity p9)
    {
        String v0_5 = this.Q().p(p9.getConfigJson());
        if (!v0_5.isEmpty()) {
            androidx.lifecycle.LifecycleCoroutineScope v2_0 = this.b;
            if (v2_0 != null) {
                v2_0.H(p9.getCanvasWidth());
                v2_0.F(p9.getCanvasHeight());
            }
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$loadExistingConfig$2(this, v0_5, p9, 0), 3, 0);
            return;
        } else {
            androidx.lifecycle.LifecycleCoroutineScope v2_2 = new Object[0];
            timber.log.Timber.a.r("配置JSON为空或解析失败", v2_2);
            return;
        }
    }

    public final void d0()
    {
        y1.a$a v0_2 = this.P().g();
        if (!v0_2.isEmpty()) {
            int v4;
            com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$d v1_5 = this.d;
            int v3 = 0;
            if (v1_5 == null) {
                v4 = 0;
            } else {
                v4 = 1;
            }
            com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$d v1_0;
            if (v1_5 == null) {
                v1_0 = "";
            } else {
                v1_0 = v1_5.getPasterName();
                if (v1_0 == null) {
                }
            }
            String v5;
            if (v4 == 0) {
                v5 = "请输入贴片名称";
            } else {
                v5 = "编辑贴片名称";
            }
            android.content.Context v7 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "requireContext(...)");
            com.yunke.home.ui.dialog.ChangeNameDialog v6_1 = new com.yunke.home.ui.dialog.ChangeNameDialog(v7, v1_0, v5);
            v6_1.T(new com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$d(this, v4, v0_2));
            new y1.a$a(this.requireContext()).p(Boolean.FALSE).h(v3).o(v3).k(v3).d(v6_1).J();
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v8_8 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_8, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v8_8, "请先添加图层");
            return;
        }
    }

    public void onCreate(android.os.Bundle p4)
    {
        com.yunke.api.live.model.RatioType v4_8;
        super.onCreate(p4);
        com.yunke.api.live.model.RatioType v4_2 = this.getArguments();
        Integer v0_1 = 0;
        if (v4_2 == null) {
            v4_8 = 0;
        } else {
            v4_8 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) v4_2.getParcelable("DATA"));
        }
        int v1_0;
        this.d = v4_8;
        com.yunke.api.live.model.RatioType v4_1 = this.getArguments();
        if (v4_1 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v4_1.getLong("group_id");
        }
        this.e = v1_0;
        com.yunke.api.live.model.RatioType v4_3 = this.getArguments();
        if (v4_3 != null) {
            v0_1 = Integer.valueOf(v4_3.getInt("ratio_type", 0));
        }
        if ((v0_1 == null) || (v0_1.intValue() != 0)) {
            this.f = com.yunke.api.live.model.RatioType.RATIO_4_3;
            return;
        } else {
            this.f = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
            return;
        }
    }

    public void onDestroy()
    {
        int v0_0 = this.b;
        if (v0_0 != 0) {
            v0_0.t();
        }
        this.b = 0;
        super.onDestroy();
        return;
    }

    public void onDestroyView()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a("onDestroyView called", v1_1);
        com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v0_1 = this.b;
        if (v0_1 != null) {
            v0_1.D();
        }
        super.onDestroyView();
        return;
    }

    public void onPause()
    {
        super.onPause();
        return;
    }

    public void onResume()
    {
        super.onResume();
        return;
    }

    public void onViewCreated(android.view.View p9, android.os.Bundle p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "view");
        super.onViewCreated(p9, p10);
        int v1 = 0;
        com.gyf.immersionbar.i.o0(this).f0(0, 1056964608).e0(-16777216).E();
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(p9, new com.yunke.home.ui.pasterbank.add.local.layer.a(this));
        androidx.core.view.ViewCompat.requestApplyInsets(p9);
        int v9_1 = this.d;
        if (v9_1 == 0) {
            v1 = 1;
        }
        int v6;
        int v4 = v1;
        com.yunke.api.live.model.RatioType v5 = this.f;
        Integer v10_4 = 0;
        if (v9_1 == 0) {
            v6 = 0;
        } else {
            v6 = Integer.valueOf(v9_1.getCanvasWidth());
        }
        int v9_4 = this.d;
        if (v9_4 != 0) {
            v10_4 = Integer.valueOf(v9_4.getCanvasHeight());
        }
        this.b = new com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper(this, v4, v5, v6, v10_4);
        this.S().e0().Q().h();
        return;
    }
}
