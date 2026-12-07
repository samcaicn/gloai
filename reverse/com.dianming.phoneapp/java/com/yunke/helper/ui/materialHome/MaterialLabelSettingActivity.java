package com.yunke.helper.ui.materialHome;
public final class MaterialLabelSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter c;
    private Integer d;
    private boolean e;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener f;

    static MaterialLabelSettingActivity()
    {
        return;
    }

    public MaterialLabelSettingActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel), new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = Integer.valueOf(0);
        this.f = new com.yunke.helper.ui.materialHome.x(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.Q(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter K(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel L(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p0)
    {
        return p0.O();
    }

    private final com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel O()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel) this.b.getValue());
    }

    private final void P(String p4)
    {
        com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initTitle$1 v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, p4);
        com.yunke.view.TitlebarUI v4_2 = this.a;
        if (v4_2 != null) {
            v1 = v4_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.titleBar.setTitleClickListener(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initTitle$1(this));
        return;
    }

    private static final void Q(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (p3.getId() == 2131362500) {
            if (!p1.e) {
                String v2_2 = p1.c;
                if (v2_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v2_2 = 0;
                }
                String v2_6 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) v2_2.getData().get(p4));
                String v3_1 = v2_6.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.name");
                String v2_7 = v2_6.getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "entity.id");
                p1.R(v3_1, 1, v2_7);
            } else {
                new com.lxj.xpopup.XPopup$Builder(p1).j0(Boolean.FALSE).O(0).r(new com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog(p1, "确认删除分组内全部素材").a0(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$onItemChildClickListener$1$1(p1, p4))).P();
                return;
            }
        }
        return;
    }

    private final void initLiveData()
    {
        this.M();
        this.O().e().observe(this, new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$1(this)));
        this.O().d().observe(this, new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$2(this)));
        this.O().i().observe(this, new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$3(this)));
        this.O().h().observe(this, new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$4(this)));
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter(this.e);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v2 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232685);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        String v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.c;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.addChildClickViewIds(new int[] {2131362500}));
        androidx.recyclerview.widget.RecyclerView v0_6 = this.c;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setOnItemChildClickListener(this.f);
        androidx.recyclerview.widget.RecyclerView v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = v0_8.rv;
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_9.setAdapter(v2);
        return;
    }

    public final void M()
    {
        int v1_0 = this.d;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("---getData---");
        v2_1.append(v1_0);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel v0_1 = this.d;
        if ((v0_1 == null) || (v0_1.intValue() != 1)) {
            this.O().b(1);
            return;
        } else {
            this.O().f(1);
            return;
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener N()
    {
        return this.f;
    }

    public final void R(String p5, int p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        android.content.Intent v2_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.MaterialAddLabelActivity);
        v2_1.putExtra("name", p5);
        v2_1.putExtra("type", p6);
        v2_1.putExtra("id", p7);
        com.demon.core.DeMonActivityResult v5_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v5_1 != null) {
            v5_1.c(v2_1, 0, new com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$startForActivity$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_1;
        android.widget.TextView v0_0 = this.getIntent();
        int v1 = 0;
        com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding v2 = 0;
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_0.getIntExtra("identity_type", 0));
        }
        android.widget.TextView v0_3;
        this.d = v0_1;
        android.widget.TextView v0_2 = this.getIntent();
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getStringExtra("title");
        }
        android.widget.TextView v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        int v5_0 = this.d;
        if ((v5_0 == 0) || (v5_0.intValue() != 2)) {
            v1 = 8;
        }
        v3_1.tvAdd.setVisibility(v1);
        if (v0_3 == null) {
            v0_3 = "";
        }
        this.P(v0_3);
        this.initRv();
        this.initLiveData();
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvDelete.setOnClickListener(this);
        android.widget.TextView v0_6 = this.a;
        if (v0_6 != null) {
            v2 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.tvAdd.setOnClickListener(this);
        return;
    }

    public void onBackPressed()
    {
        com.yunke.util.LogUtils.a.c("----onBackPressed----");
        com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("resultCode", Integer.valueOf(1))}));
        super.onBackPressed();
        return;
    }

    public void onClick(android.view.View p6)
    {
        android.widget.TextView v6_2;
        String v0_0 = 0;
        if (p6 == null) {
            v6_2 = 0;
        } else {
            v6_2 = Integer.valueOf(p6.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.tvDelete.getId();
        if ((v6_2 == null) || (v6_2.intValue() != v1_2)) {
            String v1_4 = this.a;
            if (v1_4 != null) {
                v0_0 = v1_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v0_3 = v0_0.tvAdd.getId();
            if ((v6_2 != null) && (v6_2.intValue() == v0_3)) {
                this.R("", 2, "");
            }
            return;
        } else {
            android.widget.TextView v6_1 = this.a;
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_1 = 0;
            }
            android.widget.TextView v6_5 = v6_1.tvDelete.getText().toString();
            this.e = kotlin.jvm.internal.Intrinsics.areEqual(v6_5, "删除");
            int v3_2 = this.c;
            if (v3_2 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            v3_2.setIsEdit(this.e);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_5, "删除")) {
                android.widget.TextView v6_8 = this.a;
                if (v6_8 != null) {
                    v0_0 = v6_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvDelete.setText("删除");
                return;
            } else {
                android.widget.TextView v6_10 = this.a;
                if (v6_10 != null) {
                    v0_0 = v6_10;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvDelete.setText("确定");
                return;
            }
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ialLabelSettingActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }
}
