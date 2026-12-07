package com.yunke.material;
public final class MyMarketingMaterialListActivity extends com.yunke.view.YunkeBaseActivity {
    private com.yunke.material.databinding.ActivityMyMaterialListBinding a;
    private final kotlin.Lazy b;
    private com.yunke.material.adapter.MarketingMaterialAdapter c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    public MyMarketingMaterialListActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.MyMarketingMaterialViewModel), new com.yunke.material.MyMarketingMaterialListActivity$special$$inlined$viewModels$default$2(this), new com.yunke.material.MyMarketingMaterialListActivity$special$$inlined$viewModels$default$1(this));
        this.d = new com.yunke.material.l0(this);
        return;
    }

    public static synthetic void J(com.yunke.material.MyMarketingMaterialListActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.MyMarketingMaterialListActivity.Y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void K(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.MyMarketingMaterialListActivity.T(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.material.MyMarketingMaterialListActivity p0)
    {
        com.yunke.material.MyMarketingMaterialListActivity.X(p0);
        return;
    }

    public static synthetic void M(com.yunke.material.MyMarketingMaterialListActivity p0, com.yunke.material.MaterialLiveDataStatus p1)
    {
        com.yunke.material.MyMarketingMaterialListActivity.R(p0, p1);
        return;
    }

    public static synthetic void N(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.MyMarketingMaterialListActivity.S(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.adapter.MarketingMaterialAdapter O(com.yunke.material.MyMarketingMaterialListActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.material.vm.MyMarketingMaterialViewModel P(com.yunke.material.MyMarketingMaterialListActivity p0)
    {
        return p0.W();
    }

    private final void Q()
    {
        this.W().d().observeStatus(this, new com.yunke.material.m0(this));
        this.W().d().observe(this, new com.yunke.material.n0(new com.yunke.material.MyMarketingMaterialListActivity$a(this)));
        this.W().c().observe(this, new com.yunke.material.o0(new com.yunke.material.MyMarketingMaterialListActivity$b(this)));
        return;
    }

    private static final void R(com.yunke.material.MyMarketingMaterialListActivity p4, com.yunke.material.MaterialLiveDataStatus p5)
    {
        String v5_7;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5 != null) {
            v5_7 = com.yunke.material.MyMarketingMaterialListActivity$WhenMappings.a[p5.ordinal()];
        } else {
            v5_7 = -1;
        }
        String v1 = 0;
        if (v5_7 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            com.yunke.material.vm.MyMarketingMaterialViewModel.g(p4.W(), 0, 1, 0);
            return;
        } else {
            if (v5_7 == 2) {
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v5_7 == 3) {
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v5_7 == 4) {
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v5_7 == 5) {
                            com.yunke.util.LogUtils v4_5 = p4.a;
                            if (v4_5 != null) {
                                v1 = v4_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v1.srlArticle.setRefreshing(0);
                            com.yunke.util.LogUtils.a.c("-----数据状态 COMPLETE");
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    private static final void S(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private static final void T(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private final void U(android.app.Activity p6, String p7)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            if ((!kotlin.text.StringsKt.startsWith$default(p7, "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(p7, "https://", 0, 2, 0))) {
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("http://");
                v1_2.append(p7);
                p7 = v1_2.toString();
            }
            com.yunke.common.module.web.WebActivity.N(p6, p7);
            return;
        } else {
            return;
        }
    }

    private final com.yunke.material.vm.MyMarketingMaterialViewModel W()
    {
        return ((com.yunke.material.vm.MyMarketingMaterialViewModel) this.b.getValue());
    }

    private static final void X(com.yunke.material.MyMarketingMaterialListActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.W().f(1);
        return;
    }

    private static final void Y(com.yunke.material.MyMarketingMaterialListActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        java.util.ArrayList v3_14 = p4.getId();
        int v0_8 = 0;
        if (v3_14 != com.yunke.material.R$id.video_container) {
            if (v3_14 != com.yunke.material.R$id.btn_share) {
                if (v3_14 != com.yunke.material.R$id.ll_link_container) {
                    if (v3_14 != com.yunke.material.R$id.tv_delete) {
                        if (v3_14 == com.yunke.material.R$id.btn_group) {
                            java.util.ArrayList v3_12 = new java.util.ArrayList();
                            String v4_18 = p2.c;
                            if (v4_18 != null) {
                                v0_8 = v4_18;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            String v4_21 = ((com.yunke.common.net.entity.material.MaterialEntity) v0_8.getData().get(p5));
                            int v5_7 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK;
                            if ((v5_7 != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(v4_21.getType())) && (!android.text.TextUtils.isEmpty(v4_21.getContent()))) {
                                int v0_15 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                                v0_15.setContent(v4_21.getContent());
                                v0_15.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_TEXT.getType());
                                v3_12.add(v0_15);
                            }
                            int v0_16 = com.yunke.common.net.entity.MaterialTypeEnum.TYPE_VIDEO;
                            if ((v0_16 != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(v4_21.getType())) || (android.text.TextUtils.isEmpty(v4_21.getVideoUrl()))) {
                                if ((com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC != com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(v4_21.getType())) || (v4_21.getPics() == null)) {
                                    if (v5_7 == com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(v4_21.getType())) {
                                        int v0_22 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                                        v0_22.setImagePath(v4_21.getImagePath());
                                        v0_22.setContent(v4_21.getLinkUrl());
                                        v0_22.setTitle(v4_21.getTitle());
                                        v0_22.setRemark(v4_21.getRemark());
                                        v0_22.setType(v5_7.getType());
                                        v3_12.add(v0_22);
                                    }
                                } else {
                                    int v5_10 = v4_21.getPics().iterator();
                                    while (v5_10.hasNext()) {
                                        int v0_3 = ((String) v5_10.next());
                                        com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean v1_2 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                                        v1_2.setContent(v0_3);
                                        v1_2.setType(com.yunke.common.net.entity.MaterialTypeEnum.TYPE_PIC.getType());
                                        v3_12.add(v1_2);
                                    }
                                }
                            } else {
                                int v5_2 = new com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean();
                                v5_2.setContent(v4_21.getVideoUrl());
                                v5_2.setType(v0_16.getType());
                                v3_12.add(v5_2);
                            }
                            new com.yunke.material.a1(p2, v3_12, 0, v4_21.getId()).show();
                        }
                        return;
                    } else {
                        java.util.ArrayList v3_1 = p2.W();
                        String v2_1 = p2.c;
                        if (v2_1 != null) {
                            v0_8 = v2_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        String v2_5 = ((com.yunke.common.net.entity.material.MaterialEntity) v0_8.getData().get(p5)).getId();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "mAdapter.data[position].id");
                        v3_1.b(v2_5);
                        return;
                    }
                } else {
                    java.util.ArrayList v3_2 = p2.c;
                    if (v3_2 != null) {
                        v0_8 = v3_2;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    java.util.ArrayList v3_6 = ((com.yunke.common.net.entity.material.MaterialEntity) v0_8.getData().get(p5)).getLinkUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "mAdapter.data[position].linkUrl");
                    p2.U(p2, v3_6);
                    return;
                }
            } else {
                String v4_7 = p2.c;
                if (v4_7 != null) {
                    v0_8 = v4_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                new com.yunke.material.d1(p2, ((com.yunke.common.net.entity.material.MaterialEntity) v0_8.getData().get(p5)), 1).show();
                return;
            }
        } else {
            java.util.ArrayList v3_10 = new android.content.Intent();
            String v4_11 = p2.c;
            if (v4_11 != null) {
                v0_8 = v4_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3_10.putExtra("url", ((com.yunke.common.net.entity.material.MaterialEntity) v0_8.getData().get(p5)).getVideoUrl());
            v3_10.setClass(p2, com.yunke.material.PlayVideoActivity);
            p2.startActivity(v3_10);
            return;
        }
    }

    private final void initRv()
    {
        com.yunke.material.adapter.MarketingMaterialAdapter v4 = 0;
        androidx.recyclerview.widget.RecyclerView v0_8 = new com.yunke.material.adapter.MarketingMaterialAdapter(1, 0, 2, 0);
        this.c = v0_8;
        v0_8.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_1 = this.c;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.c;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.addChildClickViewIds(new int[] {com.yunke.material.R$id.video_container, com.yunke.material.R$id.btn_share, com.yunke.material.R$id.btn_group, com.yunke.material.R$id.ll_link_container, com.yunke.material.R$id.tv_delete}));
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.material.adapter.MarketingMaterialAdapter v1_2 = androidx.core.content.ContextCompat.getDrawable(this, com.yunke.material.R$drawable.material_card_line);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_7.setDrawable(v1_2);
        com.yunke.material.adapter.MarketingMaterialAdapter v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.srlArticle.setOnRefreshListener(new com.yunke.material.k0(this));
        com.yunke.material.adapter.MarketingMaterialAdapter v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.rvMaterial.addItemDecoration(v0_7);
        androidx.recyclerview.widget.RecyclerView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.rvMaterial;
        com.yunke.material.adapter.MarketingMaterialAdapter v1_7 = this.c;
        if (v1_7 != null) {
            v4 = v1_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_10.setAdapter(v4);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener V()
    {
        return this.d;
    }

    protected void initView()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.material.MyMarketingMaterialListActivity$initView$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "我的素材列表");
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.setRightIvResId(com.yunke.material.R$drawable.icon_add_material);
        this.initRv();
        this.Q();
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setTitleClickListener(new com.yunke.material.MyMarketingMaterialListActivity$initView$1(this));
        return;
    }

    protected void onResume()
    {
        super.onResume();
        this.W().f(1);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityMyMaterialListBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…ingMaterialListActivity))");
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
        this.d = p2;
        return;
    }
}
