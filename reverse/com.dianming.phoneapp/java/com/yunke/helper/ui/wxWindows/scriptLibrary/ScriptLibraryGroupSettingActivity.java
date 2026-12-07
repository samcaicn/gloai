package com.yunke.helper.ui.wxWindows.scriptLibrary;
public final class ScriptLibraryGroupSettingActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding a;
    private final kotlin.Lazy b;
    private Integer c;
    private com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter d;
    private boolean e;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener f;

    static ScriptLibraryGroupSettingActivity()
    {
        return;
    }

    public ScriptLibraryGroupSettingActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = Integer.valueOf(0);
        this.f = new com.yunke.helper.ui.wxWindows.scriptLibrary.a(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity.P(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter K(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel L(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p0)
    {
        return p0.N();
    }

    private final com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel N()
    {
        return ((com.yunke.helper.ui.wxWindows.scriptLibrary.viewModel.ScriptLibraryGroupViewModel) this.b.getValue());
    }

    private final void O(String p4)
    {
        com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initTitle$1 v0_0 = this.a;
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
        v1.titleBar.setTitleClickListener(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initTitle$1(this));
        return;
    }

    private static final void P(com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        if (p3.getId() == 2131362500) {
            com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog v3_1 = 0;
            if (!p1.e) {
                com.lxj.xpopup.XPopup$Builder v2_2 = p1.d;
                if (v2_2 != null) {
                    v3_1 = v2_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                com.lxj.xpopup.XPopup$Builder v2_5 = ((com.yunke.common.net.entity.ScriptGroupNameEntity) v3_1.getData().get(p4));
                com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog v3_2 = v2_5.getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "entity.name");
                p1.Q(v3_2, 1, String.valueOf(v2_5.getId()));
            } else {
                com.lxj.xpopup.XPopup$Builder v2_8 = p1.d;
                if (v2_8 != null) {
                    v3_1 = v2_8;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                if (((com.yunke.common.net.entity.ScriptGroupNameEntity) v3_1.getData().get(p4)).getTotal() <= 0) {
                    new com.lxj.xpopup.XPopup$Builder(p1).j0(Boolean.FALSE).O(0).r(new com.yunke.helper.dialog.HomeMaterialLabelDeleteDialog(p1, "确认删除话术库分组").a0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$onItemChildClickListener$1$1(p1, p4))).P();
                    return;
                } else {
                    com.yunke.common.util.a.b(p1, "分组下还有内容，无法删除");
                    return;
                }
            }
        }
        return;
    }

    private final void initLiveData()
    {
        this.N().c(1);
        this.N().e().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initLiveData$1(this)));
        this.N().b().observe(this, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$initLiveData$2(this)));
        return;
    }

    private final void initRv()
    {
        this.d = new com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter(this.e);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v2 = 0;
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
        androidx.recyclerview.widget.RecyclerView v0_5 = this.d;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_5 = 0;
        }
        v0_5.addChildClickViewIds(new int[] {2131362500}));
        androidx.recyclerview.widget.RecyclerView v0_6 = this.d;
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
        com.yunke.helper.ui.wxWindows.scriptLibrary.adapter.ScriptLibraryGroupAdapter v1_1 = this.d;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_9.setAdapter(v2);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener M()
    {
        return this.f;
    }

    public final void Q(String p5, int p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "id");
        android.content.Intent v2_1 = new android.content.Intent(this, com.yunke.helper.ui.materialHome.MaterialAddLabelActivity);
        v2_1.putExtra("name", p5);
        v2_1.putExtra("type", p6);
        v2_1.putExtra("id", p7);
        com.demon.core.DeMonActivityResult v5_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v5_1 != null) {
            v5_1.c(v2_1, 0, new com.yunke.helper.ui.wxWindows.scriptLibrary.ScriptLibraryGroupSettingActivity$startForActivity$$inlined$forActivityResult$default$1(this));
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
        this.c = v0_1;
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
        int v5_0 = this.c;
        if ((v5_0 == 0) || (v5_0.intValue() != 2)) {
            v1 = 8;
        }
        v3_1.tvAdd.setVisibility(v1);
        if (v0_3 == null) {
            v0_3 = "";
        }
        this.O(v0_3);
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
        android.widget.TextView v6_3;
        String v0_0 = 0;
        if (p6 == null) {
            v6_3 = 0;
        } else {
            v6_3 = Integer.valueOf(p6.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.tvDelete.getId();
        if ((v6_3 != null) && (v6_3.intValue() == v1_2)) {
            android.widget.TextView v6_2 = this.a;
            if (v6_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_2 = 0;
            }
            android.widget.TextView v6_6 = v6_2.tvDelete.getText().toString();
            this.e = kotlin.jvm.internal.Intrinsics.areEqual(v6_6, "删除");
            int v3_1 = this.d;
            if (v3_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_1 = 0;
            }
            v3_1.setIsEdit(this.e);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_6, "删除")) {
                android.widget.TextView v6_9 = this.a;
                if (v6_9 != null) {
                    v0_0 = v6_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvDelete.setText("删除");
            } else {
                android.widget.TextView v6_11 = this.a;
                if (v6_11 != null) {
                    v0_0 = v6_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvDelete.setText("确定");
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
        int v0_1 = com.yunke.helper.ui.databinding.ActivityMaterialLabelSettingBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…aryGroupSettingActivity))");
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
