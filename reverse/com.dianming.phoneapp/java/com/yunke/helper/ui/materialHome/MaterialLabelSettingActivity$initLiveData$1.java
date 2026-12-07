package com.yunke.helper.ui.materialHome;
final class MaterialLabelSettingActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity a;

    MaterialLabelSettingActivity$initLiveData$1(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p0)
    {
        com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity$initLiveData$1.b(p0);
        return;
    }

    private static final void b(com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(p1).f(0);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        int v1_3 = com.yunke.util.GsonUtils.a.d(p7);
        String v2_2 = new StringBuilder();
        v2_2.append("----materialLabelList---");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        com.yunke.helper.ui.materialHome.adapter.MaterialLabelSettingAdapter v3_0 = 0;
        if ((p7 == null) || (p7.isEmpty())) {
            if (com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a).getPageNum() != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_6 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_6 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_6.getLoadMoreModule(), 0, 1, 0);
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                if (v4_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_9 = 0;
                }
                v4_9.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v4_11 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                if (v4_11 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_11 = 0;
                }
                v4_11.getLoadMoreModule().setEnableLoadMore(0);
            }
        } else {
            if (com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a).getPageNum() != 1) {
                if (p7.size() >= 10) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_15 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                    if (v0_15 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_15 = 0;
                    }
                    v0_15.getLoadMoreModule().loadMoreComplete();
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v4_18 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                    if (v4_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_18 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v4_18.getLoadMoreModule(), 0, 1, 0);
                }
            } else {
                if (p7.size() >= com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a).getPageSize()) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_19 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                    if (v0_19 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_19 = 0;
                    }
                    v0_19.getLoadMoreModule().setOnLoadMoreListener(new com.yunke.helper.ui.materialHome.y(this.a));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_1 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                    if (v0_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_1 = 0;
                    }
                    v0_1.getLoadMoreModule().setAutoLoadMore(1);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v0_4 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
                    if (v0_4 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_4 = 0;
                    }
                    v0_4.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
                }
            }
        }
        if (com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.L(this.a).getPageNum() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_11 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
            if (v0_11 != null) {
                v3_0 = v0_11;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MaterialGroupNameEntity>");
            v3_0.addData(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v0_13 = com.yunke.helper.ui.materialHome.MaterialLabelSettingActivity.K(this.a);
            if (v0_13 != null) {
                v3_0 = v0_13;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.MaterialGroupNameEntity>");
            v3_0.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p7));
            return;
        }
    }
}
