package com.yunke.helper.ui.materialHome;
public final class HomeMaterialSearchActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter c;
    private String d;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener e;

    static HomeMaterialSearchActivity()
    {
        return;
    }

    public HomeMaterialSearchActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel), new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.e = new com.yunke.helper.ui.materialHome.o(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0)
    {
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.W(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.X(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.Z(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding M(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter N(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0)
    {
        return p0.c;
    }

    public static final synthetic String O(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel P(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0)
    {
        return p0.V();
    }

    public static final synthetic void Q(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0, String p1)
    {
        p0.d = p1;
        return;
    }

    private final com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel V()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel) this.b.getValue());
    }

    private static final void W(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p2.V().d(1, p2.d);
        return;
    }

    private static final void X(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void Z(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v3_1 = 0;
        switch (p3.getId()) {
            case 2131362329:
                com.yunke.common.net.entity.MaterialPageListEntity v2_9 = p1.c;
                if (v2_9 != null) {
                    v3_1 = v2_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p1.S(((com.yunke.common.net.entity.MaterialPageListEntity) v3_1.getData().get(p4)));
                return;
            case 2131362348:
                com.yunke.common.net.entity.MaterialPageListEntity v2_5 = p1.c;
                if (v2_5 != null) {
                    v3_1 = v2_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p1.Y(((com.yunke.common.net.entity.MaterialPageListEntity) v3_1.getData().get(p4)));
                return;
            case 2131362356:
            case 2131362620:
                com.yunke.common.net.entity.MaterialPageListEntity v2_1 = p1.c;
                if (v2_1 != null) {
                    v3_1 = v2_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p1.T(((com.yunke.common.net.entity.MaterialPageListEntity) v3_1.getData().get(p4)));
                return;
            default:
                return;
        }
    }

    private final void initLiveData()
    {
        this.V().b().observe(this, new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$initLiveData$1(this)));
        this.V().c().observeStatus(this, new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$initLiveData$2(this));
        this.V().c().observe(this, new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_1 = new com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_2 = this.c;
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_6 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        int[] v1_1 = androidx.core.content.ContextCompat.getDrawable(this, 2131232643);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
        v0_6.setDrawable(v1_1);
        int[] v1_2 = this.a;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        v1_2.rv.addItemDecoration(v0_6);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_8 = v0_7.rv;
        int[] v1_5 = this.c;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_5 = 0;
        }
        v0_8.setAdapter(v1_5);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.srl.setOnRefreshListener(new com.yunke.helper.ui.materialHome.n(this));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_11 = this.c;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_11 = 0;
        }
        v0_11.addChildClickViewIds(new int[] {2131362620, 2131362329, 2131362356, 2131362348, 2131362484}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_12 = this.c;
        if (v0_12 != null) {
            v3 = v0_12;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.setOnItemChildClickListener(this.e);
        return;
    }

    public final java.util.ArrayList R(com.yunke.common.net.entity.MaterialPageListEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "entity");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v6_1 = p6.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "entity.msgs");
        java.util.Iterator v6_2 = v6_1.iterator();
        while (v6_2.hasNext()) {
            java.util.Iterator v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v6_2.next());
            String v2_0 = v1_2.getType();
            if (v2_0 != null) {
                com.yunke.common.net.entity.DownloadModel v3_0 = v2_0.hashCode();
                if (v3_0 == 50) {
                    if ((v2_0.equals("2")) && ((v1_2.getPics() != null) && (v1_2.getPics().size() > 0))) {
                        java.util.Iterator v1_4 = v1_2.getPics().iterator();
                        while (v1_4.hasNext()) {
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(((String) v1_4.next()), "image"));
                        }
                    }
                } else {
                    if (v3_0 == 51) {
                        if (v2_0.equals("3")) {
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_2.getContent(), "video"));
                        } else {
                        }
                    } else {
                        if ((v3_0 == 53) && (v2_0.equals("5"))) {
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_2.getContent(), "file", v1_2.getFileName()));
                        } else {
                        }
                    }
                }
            }
        }
        return v0_2;
    }

    public final void S(com.yunke.common.net.entity.MaterialPageListEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "entity");
        String v1_1 = new java.util.ArrayList();
        if (p11.getType() != 1) {
            String v0_10 = p11.getDesc();
            if ((v0_10 != null) && (v0_10.length() != 0)) {
                v1_1.add(p11.getDesc());
            }
        } else {
            String v11_2 = p11.getMsgs();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "entity.msgs");
            String v11_3 = v11_2.iterator();
            while (v11_3.hasNext()) {
                String v0_8 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v11_3.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_8.getType(), "1")) {
                    int v2_4 = v0_8.getContent();
                    if ((v2_4 != 0) && (v2_4.length() != 0)) {
                        v1_1.add(v0_8.getContent());
                    }
                }
            }
        }
        if (!v1_1.isEmpty()) {
            ((android.content.ClipboardManager) this.getSystemService(android.content.ClipboardManager)).setPrimaryClip(android.content.ClipData.newPlainText("material", kotlin.collections.CollectionsKt.joinToString$default(v1_1, "\n", 0, 0, 0, 0, 0, 62, 0)));
            com.yunke.common.util.a.b(this, "已复制到剪切板");
            return;
        } else {
            com.yunke.common.util.a.b(this, "暂无可复制的文案");
            return;
        }
    }

    public final void T(com.yunke.common.net.entity.MaterialPageListEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        String v4_2 = this.R(p4);
        if (v4_2.size() != 0) {
            com.yunke.service.MarketingMaterialDownloadService.d.d(this, "话术库", v4_2, new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$downloadMaterial$1(this));
            return;
        } else {
            com.yunke.common.util.a.b(this, "暂无可下载的内容");
            return;
        }
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener U()
    {
        return this.e;
    }

    public final void Y(com.yunke.common.net.entity.MaterialPageListEntity p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "entity");
        new com.lxj.xpopup.XPopup$Builder(this).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(this, "是否删除", "是否删除当前内容", "删除").a0(new com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity$onDeleteDialog$1(p6, this))).P();
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_7;
        android.widget.TextView v0_0 = this.getIntent();
        com.yunke.helper.ui.materialHome.p v1_0 = 0;
        if (v0_0 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_0.getStringExtra("groupId");
        }
        android.widget.TextView v0_8 = String.valueOf(v0_7);
        if (android.text.TextUtils.isEmpty(v0_8)) {
            this.V().a();
        } else {
            this.d = v0_8;
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("mGroupId:");
            v3_1.append(v0_8);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
        }
        this.initRv();
        this.initLiveData();
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvSearch.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.tvCancel.setOnClickListener(new com.yunke.helper.ui.materialHome.p(this));
        return;
    }

    public void onClick(android.view.View p4)
    {
        com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel v4_3;
        String v0_0 = 0;
        if (p4 == null) {
            v4_3 = 0;
        } else {
            v4_3 = Integer.valueOf(p4.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.tvSearch.getId();
        if ((v4_3 != null) && (v4_3.intValue() == v1_2)) {
            com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel v4_2 = this.a;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            if (!android.text.TextUtils.isEmpty(v4_2.edit.getText().toString())) {
                com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel v4_8 = this.V();
                String v1_3 = this.a;
                if (v1_3 != null) {
                    v0_0 = v1_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v4_8.f(v0_0.edit.getText().toString(), this.d);
            }
        }
        return;
    }

    protected void onResume()
    {
        super.onResume();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityHomeMaterialSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…eMaterialSearchActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }
}
