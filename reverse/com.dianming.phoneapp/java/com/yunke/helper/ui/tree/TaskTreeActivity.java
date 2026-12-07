package com.yunke.helper.ui.tree;
public final class TaskTreeActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskTreeBinding a;
    private androidx.fragment.app.FragmentManager b;
    private boolean c;
    private final kotlin.Lazy d;

    static TaskTreeActivity()
    {
        return;
    }

    public TaskTreeActivity()
    {
        this.d = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel), new com.yunke.helper.ui.tree.TaskTreeActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.tree.TaskTreeActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.tree.TaskTreeActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static final synthetic boolean J(com.yunke.helper.ui.tree.TaskTreeActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel K(com.yunke.helper.ui.tree.TaskTreeActivity p0)
    {
        return p0.N();
    }

    private final com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel N()
    {
        return ((com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel) this.d.getValue());
    }

    private final void initLiveData()
    {
        this.N().g().observe(this, new com.yunke.helper.ui.tree.TaskTreeActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tree.TaskTreeActivity$initLiveData$1(this)));
        return;
    }

    public final void L(String p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dataKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.getSupportFragmentManager().beginTransaction().replace(2131362831, com.yunke.helper.ui.tree.TaskTreeFragment.i.a(p2, p3, p4)).addToBackStack(0).commit();
        return;
    }

    public final void M()
    {
        com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().showUser(this.c).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.TaskTreeActivity$getTree$1(this));
        return;
    }

    public final void O()
    {
        if (this.N().d().size() != 0) {
            com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("data", com.yunke.util.GsonUtils.a.d(this.N().d()))}));
            return;
        } else {
            com.yunke.common.util.a.b(this, "请至少选择一个分组");
            return;
        }
    }

    public final void P(int p6)
    {
        com.yunke.util.LogUtils.a.c("----popBack---");
        int v0_3 = this.b;
        int v1_1 = 0;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFragmentManager");
            v0_3 = 0;
        }
        if (v0_3.getBackStackEntryCount() < p6) {
            this.exit();
            return;
        } else {
            int v0_2 = this.b;
            if (v0_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFragmentManager");
                v0_2 = 0;
            }
            int v3 = this.b;
            if (v3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFragmentManager");
                v3 = 0;
            }
            androidx.fragment.app.FragmentManager v4 = this.b;
            if (v4 != null) {
                v1_1 = v4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFragmentManager");
            }
            v0_2.popBackStack(v3.getBackStackEntryAt((v1_1.getBackStackEntryCount() - p6)).getId(), 1);
            return;
        }
    }

    public final void Q()
    {
        com.yunke.helper.ui.tree.TaskTreeFragment v0_1 = this.getSupportFragmentManager().findFragmentById(2131362831);
        if ((v0_1 instanceof com.yunke.helper.ui.tree.TaskTreeFragment)) {
            ((com.yunke.helper.ui.tree.TaskTreeFragment) v0_1).E();
        }
        return;
    }

    public final void R()
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.N().d().values()));
        v0_1.setClass(this, com.yunke.helper.ui.tree.TaskTreeSearchActivity);
        com.demon.core.DeMonActivityResult v1_2 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_2 != null) {
            v1_2.c(v0_1, 0, new com.yunke.helper.ui.tree.TaskTreeActivity$startSearchActivity$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    public final void exit()
    {
        this.finish();
        return;
    }

    protected void initView()
    {
        java.util.Iterator v0_0 = this.getIntent();
        String v1 = 0;
        if (v0_0 != null) {
            this.c = v0_0.getBooleanExtra("showUser", 0);
            java.util.Iterator v0_1 = v0_0.getStringExtra("data");
            if (v0_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it");
                if (v0_1.length() <= 0) {
                    v0_1 = 0;
                }
                if (v0_1 != null) {
                    java.util.Iterator v0_2 = new com.google.gson.Gson().fromJson(v0_1, new com.yunke.helper.ui.tree.TaskTreeActivity$initView$1$2$type$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "Gson().fromJson(json, type)");
                    java.util.Iterator v0_4 = ((java.util.List) v0_2).iterator();
                    while (v0_4.hasNext()) {
                        this.N().l(1, ((com.yunke.common.net.entity.WxzTreeEntity) v0_4.next()));
                    }
                }
            }
        }
        this.initLiveData();
        java.util.Iterator v0_5 = this.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "supportFragmentManager");
        this.b = v0_5;
        this.M();
        java.util.Iterator v0_6 = this.a;
        if (v0_6 != null) {
            v1 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.slBtn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v3_3;
        int v0_0 = 0;
        if (p3 == null) {
            v3_3 = 0;
        } else {
            v3_3 = Integer.valueOf(p3.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.slBtn.getId();
        if ((v3_3 != null) && (v3_3.intValue() == v1_2)) {
            com.yunke.helper.ui.tree.viewModel.TaskTreeViewModel v3_2 = this.b;
            if (v3_2 != null) {
                v0_0 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFragmentManager");
            }
            if (v0_0.getBackStackEntryCount() < 1) {
                this.O();
            } else {
                this.N().j();
                return;
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskTreeBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…m(this@TaskTreeActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
