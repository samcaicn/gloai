package com.yunke.helper.ui.materialHome.frag;
final class PlatformMaterialFragment$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment a;

    PlatformMaterialFragment$bindLiveData$2(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0)
    {
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$bindLiveData$2.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel v0_1 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.q(p2);
        int v2_3 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(p2);
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        v0_1.c(0, v2_3.getData().size());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p9)
    {
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_22 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.q(this.a).getPageNum();
        int v1_3 = new StringBuilder();
        v1_3.append(v0_22);
        v1_3.append("---");
        com.yunke.util.j.a("首页列表", v1_3.toString());
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v3 = 0;
        if ((p9 == null) || (p9.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.q(this.a).getPageNum() != 1) {
                com.yunke.helper.widget.EmptyRvView v4_13 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                if (v4_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_13 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_13.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.yunke.helper.widget.EmptyRvView v4_16 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                if (v4_16 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_16 = 0;
                }
                v4_16.getLoadMoreModule().setEnableLoadMore(0);
                if (!this.a.D()) {
                    com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_26 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v0_26 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_26 = 0;
                    }
                    v0_26.setNewInstance(0);
                    if (this.a.isAdded()) {
                        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_30 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                        if (v0_30 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_30 = 0;
                        }
                        v0_30.setEmptyView(new com.yunke.helper.widget.EmptyRvView(this.a.requireContext(), 2131233173, "暂无数据"));
                    }
                } else {
                    java.util.List v9_4 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v9_4 != null) {
                        v3 = v9_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v3.setNewInstance(this.a.v());
                    return;
                }
            }
        } else {
            if (com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.q(this.a).getPageNum() != 1) {
                if (p9.size() >= 10) {
                    com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_1 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    v0_1.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.yunke.helper.widget.EmptyRvView v4_1 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v4_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_1 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_1.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p9.size() >= com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.q(this.a).getPageSize()) {
                    com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_6 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v0_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_6 = 0;
                    }
                    v0_6.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.frag.o(this.a));
                    com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_9 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v0_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_9 = 0;
                    }
                    v0_9.getLoadMoreModule().setAutoLoadMore(1);
                    com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_13 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
                    if (v0_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_13 = 0;
                    }
                    v0_13.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.q(this.a).getPageNum() != 1) {
            com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_19 = com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.p(this.a);
            if (v0_19 != null) {
                v3 = v0_19;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MaterialPageListEntity>");
            v3.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        } else {
            com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_20 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p9, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MaterialPageListEntity>");
            com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.r(v0_20, kotlin.jvm.internal.TypeIntrinsics.asMutableList(p9));
            return;
        }
    }
}
