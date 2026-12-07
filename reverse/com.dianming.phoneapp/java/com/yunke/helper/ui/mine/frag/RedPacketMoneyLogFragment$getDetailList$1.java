package com.yunke.helper.ui.mine.frag;
public final class RedPacketMoneyLogFragment$getDetailList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment a;

    RedPacketMoneyLogFragment$getDetailList$1(com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        super.onError(p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.s(this.a);
        com.yunke.helper.ui.mine.adapter.RedPacketMoneyLogAdapter v0 = 0;
        if (v4_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_9 = 0;
        }
        v4_9.srlMoney.setRefreshing(0);
        if (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_5 = 0;
            }
            v4_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_8 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v4_8 != null) {
                v0 = v4_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v4_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_12 = 0;
            }
            v4_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_14 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v4_14 != null) {
                v0 = v4_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireContext(), "获取提现记录失败"));
            return;
        }
    }

    public void netFail(retrofit2.Call p3, String p4)
    {
        super.netFail(p3, p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_9 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.s(this.a);
        com.yunke.helper.ui.mine.adapter.RedPacketMoneyLogAdapter v4_1 = 0;
        if (v3_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_9 = 0;
        }
        v3_9.srlMoney.setRefreshing(0);
        if (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_5 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_5 = 0;
            }
            v3_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v3_8 != null) {
                v4_1 = v3_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_12 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v3_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_12 = 0;
            }
            v3_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_14 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
            if (v3_14 != null) {
                v4_1 = v3_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireContext(), "网络错误"));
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
        int v0_24 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.s(this.a);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_0 = 0;
        if (v0_24 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        android.content.Context v2 = 0;
        v0_24.srlMoney.setRefreshing(0);
        if (p8.getData() == null) {
            if (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_23 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                if (v8_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_23 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_23.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_26 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                if (v8_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_26 = 0;
                }
                v8_26.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_28 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                if (v8_28 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_28 = 0;
                }
                v8_28.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireContext(), "暂无提现记录"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_30 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                if (v8_30 != null) {
                    v1_0 = v8_30;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.getLoadMoreModule().setEnableLoadMore(0);
                return;
            }
        } else {
            if ((((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyListEntity) p8.getData()).getResult() == null) || (((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyListEntity) p8.getData()).getResult().size() <= 0)) {
                if (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(this.a) != 1) {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_35 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v8_35 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_35 = 0;
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_35.getLoadMoreModule(), 0, 1, 0);
                    return;
                } else {
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_38 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v8_38 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_38 = 0;
                    }
                    v8_38.setNewInstance(0);
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_1 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v8_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v8_1 = 0;
                    }
                    v8_1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireContext(), "暂无提现记录"));
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_3 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v8_3 != null) {
                        v1_0 = v8_3;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v1_0.getLoadMoreModule().setEnableLoadMore(0);
                    return;
                }
            } else {
                if (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(this.a) != 1) {
                    int v0_7 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v0_7 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_7 = 0;
                    }
                    java.util.List v3_2 = ((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyListEntity) p8.getData()).getResult();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "body.data.result");
                    v0_7.addData(v3_2);
                } else {
                    int v0_9 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v0_9 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_9 = 0;
                    }
                    v0_9.setNewInstance(((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyListEntity) p8.getData()).getResult());
                }
                if (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(this.a) <= 1) {
                    int v0_14 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v0_14 != 0) {
                        v1_0 = v0_14;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    int v0_15 = v1_0.getLoadMoreModule();
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_5 = p8.getData();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_5);
                    if (((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyListEntity) v8_5).getResult().size() >= com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.w(this.a)) {
                        v2 = 1;
                    }
                    v0_15.setEnableLoadMore(v2);
                } else {
                    int v0_17 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                    if (v0_17 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_17 = 0;
                    }
                    v0_17.getLoadMoreModule().setEnableLoadMore(1);
                    if (((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyListEntity) p8.getData()).getResult().size() >= com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.w(this.a)) {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_15 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                        if (v8_15 != null) {
                            v1_0 = v8_15;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v1_0.getLoadMoreModule().loadMoreComplete();
                    } else {
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_18 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.t(this.a);
                        if (v8_18 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v8_18 = 0;
                        }
                        com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_18.getLoadMoreModule(), 0, 1, 0);
                    }
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_21 = this.a;
                com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.x(v8_21, (com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.v(v8_21) + 1));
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
