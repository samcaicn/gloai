package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesCoverActivity$getData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity a;

    RedEnvelopesCoverActivity$getData$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        super.onError(p7);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v7_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.N(this.a);
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v0_1 = 0;
        if (v7_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_1 = 0;
        }
        v7_1.srlCover.setRefreshing(0);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v7_4 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
        if (v7_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v7_4 = 0;
        }
        v7_4.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无红包封面\n快去添加一个红包封面"));
        com.chad.library.adapter.base.module.BaseLoadMoreModule v7_6 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v7_6 = 0;
        }
        v7_6.getLoadMoreModule().setEnableLoadMore(0);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v7_10 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
        if (v7_10 != null) {
            v0_1 = v7_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_1.getLoadMoreModule().loadMoreFail();
        return;
    }

    public void netFail(retrofit2.Call p3, String p4)
    {
        super.netFail(p3, p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.N(this.a);
        com.yunke.helper.ui.redenvelopes.adapter.ReadPacketCoverAdapter v4_1 = 0;
        if (v3_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_9 = 0;
        }
        v3_9.srlCover.setRefreshing(0);
        if (com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.Q(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_5 = 0;
            }
            v3_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
            if (v3_8 != null) {
                v4_1 = v3_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_12 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
            if (v3_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_12 = 0;
            }
            v3_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_14 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
            if (v3_14 != null) {
                v4_1 = v3_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "网络错误"));
            return;
        }
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        int v0_24 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.N(this.a);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_0 = 0;
        if (v0_24 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity v2 = 0;
        v0_24.srlCover.setRefreshing(0);
        if (p8.getData() == null) {
            if (com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.Q(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_23 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                if (v8_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_23 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_23.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_26 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                if (v8_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_26 = 0;
                }
                v8_26.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_28 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                if (v8_28 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_28 = 0;
                }
                v8_28.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无红包封面\n快去添加一个红包封面"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_30 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                if (v8_30 != null) {
                    v1_0 = v8_30;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.getLoadMoreModule().setEnableLoadMore(0);
                return;
            }
        } else {
            if ((((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverDataEntity) p8.getData()).getPageList() == null) || (((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverDataEntity) p8.getData()).getPageList().size() <= 0)) {
                if (com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.Q(this.a) != 1) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_35 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v8_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_35 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_35.getLoadMoreModule(), 0, 1, 0);
                    return;
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_38 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v8_38 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_38 = 0;
                    }
                    v8_38.setNewInstance(0);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v8_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_1 = 0;
                    }
                    v8_1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无红包封面\n快去添加一个红包封面"));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_3 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v8_3 != null) {
                        v1_0 = v8_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v1_0.getLoadMoreModule().setEnableLoadMore(0);
                    return;
                }
            } else {
                if (com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.Q(this.a) != 1) {
                    int v0_7 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v0_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_7 = 0;
                    }
                    java.util.List v3_2 = ((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverDataEntity) p8.getData()).getPageList();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "body.data.pageList");
                    v0_7.addData(v3_2);
                } else {
                    int v0_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v0_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_9 = 0;
                    }
                    v0_9.setNewInstance(((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverDataEntity) p8.getData()).getPageList());
                }
                if (com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.Q(this.a) <= 1) {
                    int v0_14 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v0_14 != 0) {
                        v1_0 = v0_14;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    int v0_15 = v1_0.getLoadMoreModule();
                    if (((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverDataEntity) p8.getData()).getPageList().size() >= com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.R(this.a)) {
                        v2 = 1;
                    }
                    v0_15.setEnableLoadMore(v2);
                } else {
                    int v0_17 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                    if (v0_17 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_17 = 0;
                    }
                    v0_17.getLoadMoreModule().setEnableLoadMore(1);
                    if (((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverDataEntity) p8.getData()).getPageList().size() >= com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.R(this.a)) {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_15 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                        if (v8_15 != null) {
                            v1_0 = v8_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v1_0.getLoadMoreModule().loadMoreComplete();
                    } else {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_18 = com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.P(this.a);
                        if (v8_18 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v8_18 = 0;
                        }
                        com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_18.getLoadMoreModule(), 0, 1, 0);
                    }
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_20 = this.a;
                com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.U(v8_20, (com.yunke.helper.ui.redenvelopes.RedEnvelopesCoverActivity.Q(v8_20) + 1));
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
