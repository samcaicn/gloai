package com.yunke.material;
public final class MarketingMaterialSearchActivity extends com.yunke.view.YunkeBaseActivity {
    private com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding a;
    private com.yunke.material.adapter.MarketingMaterialAdapter b;
    private final kotlin.Lazy c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    public MarketingMaterialSearchActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.MarketingMaterialSearchViewModel), new com.yunke.material.MarketingMaterialSearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.material.MarketingMaterialSearchActivity$special$$inlined$viewModels$default$1(this));
        this.d = new com.yunke.material.y(this);
        return;
    }

    public static synthetic void J(com.yunke.material.MarketingMaterialSearchActivity p0)
    {
        com.yunke.material.MarketingMaterialSearchActivity.X(p0);
        return;
    }

    public static synthetic void K(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.MarketingMaterialSearchActivity.T(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.material.MarketingMaterialSearchActivity p0, android.view.View p1)
    {
        com.yunke.material.MarketingMaterialSearchActivity.Z(p0, p1);
        return;
    }

    public static synthetic void M(com.yunke.material.MarketingMaterialSearchActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.MarketingMaterialSearchActivity.a0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void N(com.yunke.material.MarketingMaterialSearchActivity p0, com.yunke.material.MaterialLiveDataStatus p1)
    {
        com.yunke.material.MarketingMaterialSearchActivity.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.material.MarketingMaterialSearchActivity p0, android.view.View p1)
    {
        com.yunke.material.MarketingMaterialSearchActivity.Y(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.adapter.MarketingMaterialAdapter P(com.yunke.material.MarketingMaterialSearchActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.material.vm.MarketingMaterialSearchViewModel Q(com.yunke.material.MarketingMaterialSearchActivity p0)
    {
        return p0.W();
    }

    private final void R()
    {
        this.W().b().observeStatus(this, new com.yunke.material.c0(this));
        this.W().b().observe(this, new com.yunke.material.d0(new com.yunke.material.MarketingMaterialSearchActivity$a(this)));
        return;
    }

    private static final void S(com.yunke.material.MarketingMaterialSearchActivity p5, com.yunke.material.MaterialLiveDataStatus p6)
    {
        String v6_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        if (p6 != null) {
            v6_6 = com.yunke.material.MarketingMaterialSearchActivity$WhenMappings.a[p6.ordinal()];
        } else {
            v6_6 = -1;
        }
        com.yunke.util.LogUtils v2 = 0;
        if (v6_6 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            com.yunke.material.vm.MarketingMaterialSearchViewModel.e(p5.W(), 0, 1, 0);
            return;
        } else {
            if (v6_6 == 2) {
                com.yunke.util.LogUtils v5_2 = p5.a;
                if (v5_2 != null) {
                    v2 = v5_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlArticle.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v6_6 == 3) {
                    com.yunke.util.LogUtils v5_5 = p5.a;
                    if (v5_5 != null) {
                        v2 = v5_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlArticle.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v6_6 == 4) {
                        com.yunke.util.LogUtils v5_8 = p5.a;
                        if (v5_8 != null) {
                            v2 = v5_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlArticle.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v6_6 == 5) {
                            com.yunke.util.LogUtils v5_11 = p5.a;
                            if (v5_11 != null) {
                                v2 = v5_11;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.srlArticle.setRefreshing(0);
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

    private final com.yunke.material.vm.MarketingMaterialSearchViewModel W()
    {
        return ((com.yunke.material.vm.MarketingMaterialSearchViewModel) this.c.getValue());
    }

    private static final void X(com.yunke.material.MarketingMaterialSearchActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.refresh();
        return;
    }

    private static final void Y(com.yunke.material.MarketingMaterialSearchActivity p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.material.vm.MarketingMaterialSearchViewModel v3_5 = p2.a;
        com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding v0 = 0;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v3_5.etSearch.getText().toString())) {
            com.yunke.material.vm.MarketingMaterialSearchViewModel v3_4 = p2.W();
            String v2_1 = p2.a;
            if (v2_1 != null) {
                v0 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v3_4.g(v0.etSearch.getText().toString());
        }
        return;
    }

    private static final void Z(com.yunke.material.MarketingMaterialSearchActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.finish();
        return;
    }

    private static final void a0(com.yunke.material.MarketingMaterialSearchActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.common.net.entity.material.MaterialEntity v3_17 = p4.getId();
        String v0_2 = 0;
        if (v3_17 != com.yunke.material.R$id.video_container) {
            if (v3_17 != com.yunke.material.R$id.btn_share) {
                if (v3_17 != com.yunke.material.R$id.ll_link_container) {
                    if (v3_17 == com.yunke.material.R$id.btn_group) {
                        com.yunke.common.net.entity.material.MaterialEntity v3_1 = p2.b;
                        if (v3_1 != null) {
                            v0_2 = v3_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        p2.b0(1, ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)));
                    }
                    return;
                } else {
                    com.yunke.common.net.entity.material.MaterialEntity v3_5 = p2.b;
                    if (v3_5 != null) {
                        v0_2 = v3_5;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    com.yunke.common.net.entity.material.MaterialEntity v3_10 = ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)).getLinkUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "mAdapter.data[position].linkUrl");
                    p2.U(p2, v3_10);
                    return;
                }
            } else {
                com.yunke.common.net.entity.material.MaterialEntity v3_11 = p2.b;
                if (v3_11 != null) {
                    v0_2 = v3_11;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p2.b0(0, ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)));
                return;
            }
        } else {
            com.yunke.common.net.entity.material.MaterialEntity v3_16 = new android.content.Intent();
            int v4_7 = p2.b;
            if (v4_7 != 0) {
                v0_2 = v4_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3_16.putExtra("url", ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)).getVideoUrl());
            v3_16.setClass(p2, com.yunke.material.PlayVideoActivity);
            p2.startActivity(v3_16);
            return;
        }
    }

    private final void b0(int p5, com.yunke.common.net.entity.material.MaterialEntity p6)
    {
        retrofit2.Call v0_0 = com.yunke.common.net.d.with();
        com.yunke.material.MarketingMaterialSearchActivity$verifyDeletion$1 v1_4 = new com.yunke.common.net.request.MaterialInfoBody();
        int v2_0 = p6.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "entity.id");
        v0_0.m(v1_4.setId(Integer.parseInt(v2_0))).enqueue(new com.yunke.material.MarketingMaterialSearchActivity$verifyDeletion$1(p5, this, p6));
        return;
    }

    private final void initRv()
    {
        com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding v3 = 0;
        android.widget.TextView v0_6 = new com.yunke.material.adapter.MarketingMaterialAdapter(0, 0, 3, 0);
        this.b = v0_6;
        v0_6.setAnimationEnable(1);
        android.widget.TextView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        android.widget.TextView v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.d);
        android.widget.TextView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.addChildClickViewIds(new int[] {com.yunke.material.R$id.video_container, com.yunke.material.R$id.btn_share, com.yunke.material.R$id.btn_group, com.yunke.material.R$id.ll_link_container}));
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        android.widget.TextView v0_8 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.material.b0 v1_2 = androidx.core.content.ContextCompat.getDrawable(this, com.yunke.material.R$drawable.material_card_line);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_8.setDrawable(v1_2);
        com.yunke.material.b0 v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.srlArticle.setOnRefreshListener(new com.yunke.material.a0(this));
        com.yunke.material.b0 v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        v1_5.rvMaterial.addItemDecoration(v0_8);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        android.widget.TextView v0_10 = v0_9.rvMaterial;
        com.yunke.material.b0 v1_8 = this.b;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_8 = 0;
        }
        v0_10.setAdapter(v1_8);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 != null) {
            v3 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.tvSearch.setOnClickListener(new com.yunke.material.b0(this));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener V()
    {
        return this.d;
    }

    protected void initView()
    {
        this.initRv();
        this.R();
        android.widget.ImageView v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.ivLeft.setOnClickListener(new com.yunke.material.z(this));
        return;
    }

    protected void refresh()
    {
        this.W().d(1);
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityMarketingMaterialSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…gMaterialSearchActivity))");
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
