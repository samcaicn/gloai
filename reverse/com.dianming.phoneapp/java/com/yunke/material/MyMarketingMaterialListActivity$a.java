package com.yunke.material;
final class MyMarketingMaterialListActivity$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.material.MyMarketingMaterialListActivity a;

    MyMarketingMaterialListActivity$a(com.yunke.material.MyMarketingMaterialListActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.material.MyMarketingMaterialListActivity p0)
    {
        com.yunke.material.MyMarketingMaterialListActivity$a.b(p0);
        return;
    }

    private static final void b(com.yunke.material.MyMarketingMaterialListActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.material.MyMarketingMaterialListActivity.P(p1).f(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p8)
    {
        com.yunke.material.adapter.MarketingMaterialAdapter v3 = 0;
        if ((p8 == null) || (p8.isEmpty())) {
            if (com.yunke.material.MyMarketingMaterialListActivity.P(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_4 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                if (v4_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_4 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_4.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_7 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_7 = 0;
                }
                v4_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                if (v4_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_9 = 0;
                }
                com.yunke.material.p0 v5_3 = android.view.LayoutInflater.from(this.a).inflate(com.yunke.material.R$layout.material_empt_view, 0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "from(this@MyMarketingMat….material_empt_view,null)");
                v4_9.setEmptyView(v5_3);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_11 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                if (v4_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_11 = 0;
                }
                v4_11.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.material.MyMarketingMaterialListActivity.P(this.a).getPageNum() != 1) {
                if (p8.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_15 = 0;
                    }
                    v0_15.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_19 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                    if (v4_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_19 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_19.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p8.size() >= com.yunke.material.MyMarketingMaterialListActivity.P(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_19 = 0;
                    }
                    v0_19.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.material.p0(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_2 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                    if (v0_2 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_2 = 0;
                    }
                    v0_2.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_5 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
                    if (v0_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_5 = 0;
                    }
                    v0_5.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.material.MyMarketingMaterialListActivity.P(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
            if (v0_11 != null) {
                v3 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.material.MaterialEntity>");
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_13 = com.yunke.material.MyMarketingMaterialListActivity.O(this.a);
            if (v0_13 != null) {
                v3 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p8, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.material.MaterialEntity>");
            v3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        }
    }
}
