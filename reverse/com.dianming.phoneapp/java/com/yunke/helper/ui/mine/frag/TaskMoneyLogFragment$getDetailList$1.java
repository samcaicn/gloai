package com.yunke.helper.ui.mine.frag;
public final class TaskMoneyLogFragment$getDetailList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment a;

    TaskMoneyLogFragment$getDetailList$1(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_17;
        super.onError(p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.s(this.a);
        com.yunke.helper.ui.mine.adapter.TaskMoneyLogAdapter v0 = 0;
        if (v4_9 == null) {
            v4_17 = 0;
        } else {
            v4_17 = v4_9.srlMoney;
        }
        if (v4_17 != null) {
            v4_17.setRefreshing(0);
        }
        if (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_5 = 0;
            }
            v4_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_8 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
            if (v4_8 != null) {
                v0 = v4_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
            if (v4_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_12 = 0;
            }
            v4_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_14 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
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
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_17;
        super.netFail(p3, p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_9 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.s(this.a);
        com.yunke.helper.ui.mine.adapter.TaskMoneyLogAdapter v4_1 = 0;
        if (v3_9 == null) {
            v3_17 = 0;
        } else {
            v3_17 = v3_9.srlMoney;
        }
        if (v3_17 != null) {
            v3_17.setRefreshing(0);
        }
        if (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(this.a) != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_5 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_5 = 0;
            }
            v3_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
            if (v3_8 != null) {
                v4_1 = v3_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_12 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
            if (v3_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_12 = 0;
            }
            v3_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_14 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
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
        int v0_30;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        int v0_23 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.s(this.a);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v1_0 = 0;
        if (v0_23 == 0) {
            v0_30 = 0;
        } else {
            v0_30 = v0_23.srlMoney;
        }
        android.content.Context v2 = 0;
        if (v0_30 != 0) {
            v0_30.setRefreshing(0);
        }
        if (p8.getData() == null) {
            if (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_23 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_23 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_23.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_26 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_26 = 0;
                }
                v8_26.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_28 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_28 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_28 = 0;
                }
                v8_28.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireContext(), "暂无提现记录"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_30 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_30 != null) {
                    v1_0 = v8_30;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.getLoadMoreModule().setEnableLoadMore(0);
                return;
            }
        } else {
            int v0_26 = p8.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_26);
            if (((com.yunke.entity.YunKeNewPageListEntity) v0_26).getPageList() != null) {
                int v0_29 = p8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_29);
                if (((com.yunke.entity.YunKeNewPageListEntity) v0_29).getPageList().size() > 0) {
                    if (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(this.a) != 1) {
                        int v0_6 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                        if (v0_6 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_6 = 0;
                        }
                        java.util.ArrayList v3_0 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_0);
                        java.util.ArrayList v3_2 = ((com.yunke.entity.YunKeNewPageListEntity) v3_0).getPageList();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "body.data!!.pageList");
                        v0_6.addData(v3_2);
                    } else {
                        int v0_9 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                        if (v0_9 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_9 = 0;
                        }
                        java.util.ArrayList v3_4 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
                        v0_9.setNewInstance(((com.yunke.entity.YunKeNewPageListEntity) v3_4).getPageList());
                    }
                    if (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(this.a) <= 1) {
                        int v0_13 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                        if (v0_13 != 0) {
                            v1_0 = v0_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        int v0_14 = v1_0.getLoadMoreModule();
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_5 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_5);
                        if (((com.yunke.entity.YunKeNewPageListEntity) v8_5).getPageList().size() >= com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.w(this.a)) {
                            v2 = 1;
                        }
                        v0_14.setEnableLoadMore(v2);
                    } else {
                        int v0_16 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                        if (v0_16 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_16 = 0;
                        }
                        v0_16.getLoadMoreModule().setEnableLoadMore(1);
                        com.chad.library.adapter.base.module.BaseLoadMoreModule v8_10 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_10);
                        if (((com.yunke.entity.YunKeNewPageListEntity) v8_10).getPageList().size() >= com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.w(this.a)) {
                            com.chad.library.adapter.base.module.BaseLoadMoreModule v8_16 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                            if (v8_16 != null) {
                                v1_0 = v8_16;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            v1_0.getLoadMoreModule().loadMoreComplete();
                        } else {
                            com.chad.library.adapter.base.module.BaseLoadMoreModule v8_19 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                            if (v8_19 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v8_19 = 0;
                            }
                            com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_19.getLoadMoreModule(), 0, 1, 0);
                        }
                    }
                    com.chad.library.adapter.base.module.BaseLoadMoreModule v8_21 = this.a;
                    com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.x(v8_21, (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(v8_21) + 1));
                    return;
                }
            }
            if (com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.v(this.a) != 1) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_35 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_35 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_35 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_35.getLoadMoreModule(), 0, 1, 0);
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_38 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_38 = 0;
                }
                v8_38.setNewInstance(0);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_1 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_1 = 0;
                }
                v8_1.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a.requireContext(), "暂无提现记录"));
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_3 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.t(this.a);
                if (v8_3 != null) {
                    v1_0 = v8_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.getLoadMoreModule().setEnableLoadMore(0);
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
