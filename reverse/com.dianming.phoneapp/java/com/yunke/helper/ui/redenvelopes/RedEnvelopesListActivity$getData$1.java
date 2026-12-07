package com.yunke.helper.ui.redenvelopes;
public final class RedEnvelopesListActivity$getData$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity a;

    RedEnvelopesListActivity$getData$1(com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p6)
    {
        super.onError(p6);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v6_6 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.O(this.a);
        com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v0 = 0;
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        v6_6.srlRefresh.setRefreshing(0);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v6_3 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_3 = 0;
        }
        v6_3.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "加载失败,稍后重试"));
        com.chad.library.adapter.base.module.BaseLoadMoreModule v6_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_5 = 0;
        }
        v6_5.getLoadMoreModule().setEnableLoadMore(1);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v6_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
        if (v6_9 != null) {
            v0 = v6_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0.getLoadMoreModule().loadMoreFail();
        return;
    }

    public void netFail(retrofit2.Call p5, String p6)
    {
        super.netFail(p5, p6);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v5_7 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.O(this.a);
        com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v6_1 = 0;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        v5_7.srlRefresh.setRefreshing(0);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v5_3 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
        if (v5_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_3 = 0;
        }
        v5_3.getLoadMoreModule().setEnableLoadMore(1);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v5_6 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_6 = 0;
        }
        v5_6.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "网络异常,稍后重试"));
        com.chad.library.adapter.base.module.BaseLoadMoreModule v5_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
        if (v5_9 != null) {
            v6_1 = v5_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v6_1.getLoadMoreModule().loadMoreFail();
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p13)
    {
        int v0_10 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.O(this.a);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v2 = 0;
        if (v0_10 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        int v3 = 0;
        v0_10.srlRefresh.setRefreshing(0);
        if ((p13 == null) || ((!kotlin.jvm.internal.Intrinsics.areEqual(p13.getCode(), "10000")) || (p13.getData() == null))) {
            if (com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.R(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_33 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_33 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v13_33 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v13_33.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_36 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_36 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v13_36 = 0;
                }
                v13_36.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_38 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v13_38 = 0;
                }
                v13_38.getLoadMoreModule().setEnableLoadMore(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_41 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_41 != null) {
                    v2 = v13_41;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v2.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无消息"));
                return;
            }
        } else {
            String v6_7;
            if (((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) p13.getData()).getTotal() <= 0) {
                v6_7 = "共发出0个红包";
            } else {
                String v6_10 = ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) p13.getData()).getTotal();
                com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v7_4 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.Q(this.a, (((double) ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) p13.getData()).getAllAmount()) / 4636737291354636288));
                StringBuilder v8_6 = new StringBuilder();
                v8_6.append("共发出");
                v8_6.append(v6_10);
                v8_6.append("个红包，");
                v8_6.append(v7_4);
                v8_6.append("元");
                v6_7 = v8_6.toString();
            }
            com.yunke.helper.ui.redenvelopes.adapter.RedEnvelopesListAdapter v7_1 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.O(this.a);
            if (v7_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_1 = 0;
            }
            v7_1.tvMoneyAll.setText(v6_7);
            int v1_1 = p13.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
            if (((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) v1_1).getResult() != null) {
                int v1_4 = p13.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                if (((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) v1_4).getResult().size() > 0) {
                    if (com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.R(this.a) != 1) {
                        int v0_5 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                        if (v0_5 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_5 = 0;
                        }
                        int v1_9 = p13.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_9);
                        int v1_11 = ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) v1_9).getResult();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_11, "body.data!!.result");
                        v0_5.addData(v1_11);
                    } else {
                        int v0_7 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                        if (v0_7 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_7 = 0;
                        }
                        int v1_12 = p13.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_12);
                        v0_7.setNewInstance(((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) v1_12).getResult());
                    }
                    if (com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.R(this.a) <= 1) {
                        int v0_12 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                        if (v0_12 != 0) {
                            v2 = v0_12;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        int v0_13 = v2.getLoadMoreModule();
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v13_15 = p13.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_15);
                        if (((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) v13_15).getResult().size() >= com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.S(this.a)) {
                            v3 = 1;
                        }
                        v0_13.setEnableLoadMore(v3);
                    } else {
                        int v0_15 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                        if (v0_15 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_15 = 0;
                        }
                        v0_15.getLoadMoreModule().setEnableLoadMore(1);
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v13_19 = p13.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v13_19);
                        if (((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeListEntity) v13_19).getResult().size() >= com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.S(this.a)) {
                            com.chad.library.adapter.base.module.BaseLoadMoreModule v13_25 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                            if (v13_25 != null) {
                                v2 = v13_25;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            v2.getLoadMoreModule().loadMoreComplete();
                        } else {
                            com.chad.library.adapter.base.module.BaseLoadMoreModule v13_28 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                            if (v13_28 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v13_28 = 0;
                            }
                            com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v13_28.getLoadMoreModule(), 0, 1, 0);
                        }
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v13_31 = this.a;
                    com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.T(v13_31, (com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.R(v13_31) + 1));
                    return;
                }
            }
            if (com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.R(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_4 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v13_4 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v13_4.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_7 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v13_7 = 0;
                }
                v13_7.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_9 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_9 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v13_9 = 0;
                }
                v13_9.getLoadMoreModule().setEnableLoadMore(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v13_12 = com.yunke.helper.ui.redenvelopes.RedEnvelopesListActivity.P(this.a);
                if (v13_12 != null) {
                    v2 = v13_12;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v2.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无消息"));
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
