package com.yunke.helper.ui.task;
public final class TaskRewardActivity$getRewardList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.task.TaskRewardActivity a;

    TaskRewardActivity$getRewardList$1(com.yunke.helper.ui.task.TaskRewardActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p4)
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_17;
        super.onError(p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_9 = com.yunke.helper.ui.task.TaskRewardActivity.J(this.a);
        com.yunke.helper.ui.task.adapter.TaskRewardAdapter v0 = 0;
        if (v4_9 == null) {
            v4_17 = 0;
        } else {
            v4_17 = v4_9.srlTaskReward;
        }
        if (v4_17 != null) {
            v4_17.setRefreshing(0);
        }
        if (this.a.L() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_5 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_5 = 0;
            }
            v4_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_8 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v4_8 != null) {
                v0 = v4_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_12 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v4_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v4_12 = 0;
            }
            v4_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v4_14 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v4_14 != null) {
                v0 = v4_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "获取收益明细失败"));
            return;
        }
    }

    public void netFail(retrofit2.Call p3, String p4)
    {
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_17;
        super.netFail(p3, p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v3_9 = com.yunke.helper.ui.task.TaskRewardActivity.J(this.a);
        com.yunke.helper.ui.task.adapter.TaskRewardAdapter v4_1 = 0;
        if (v3_9 == null) {
            v3_17 = 0;
        } else {
            v3_17 = v3_9.srlTaskReward;
        }
        if (v3_17 != null) {
            v3_17.setRefreshing(0);
        }
        if (this.a.L() != 1) {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_5 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v3_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_5 = 0;
            }
            v3_5.getLoadMoreModule().setEnableLoadMore(1);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_8 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v3_8 != null) {
                v4_1 = v3_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v4_1.getLoadMoreModule().loadMoreFail();
            return;
        } else {
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_12 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
            if (v3_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_12 = 0;
            }
            v3_12.setNewInstance(0);
            com.chad.library.adapter.base.module.BaseLoadMoreModule v3_14 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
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
        int v0_21;
        int v0_18 = com.yunke.helper.ui.task.TaskRewardActivity.J(this.a);
        int v1_0 = 0;
        if (v0_18 == 0) {
            v0_21 = 0;
        } else {
            v0_21 = v0_18.srlTaskReward;
        }
        int v2_1 = 0;
        if (v0_21 != 0) {
            v0_21.setRefreshing(0);
        }
        if ((p8 == null) || (p8.getData() == null)) {
            if (this.a.L() != 1) {
                com.yunke.helper.ui.task.TaskRewardActivity v8_24 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_24 = 0;
                }
                v8_24.getLoadMoreModule().setEnableLoadMore(1);
                com.yunke.helper.ui.task.TaskRewardActivity v8_27 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_27 != null) {
                    v1_0 = v8_27;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.getLoadMoreModule().loadMoreFail();
                return;
            } else {
                com.yunke.helper.ui.task.TaskRewardActivity v8_30 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_30 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_30 = 0;
                }
                v8_30.setNewInstance(0);
                com.yunke.helper.ui.task.TaskRewardActivity v8_32 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_32 != null) {
                    v1_0 = v8_32;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无更多数据"));
                return;
            }
        } else {
            java.util.ArrayList v5_7 = p8.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v5_7);
            if (((com.yunke.entity.YunKeNewPageListEntity) v5_7).getPageList() != null) {
                java.util.ArrayList v5_10 = p8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_10);
                if (((com.yunke.entity.YunKeNewPageListEntity) v5_10).getPageList().size() > 0) {
                    if (this.a.L() != 1) {
                        int v0_5 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                        if (v0_5 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_5 = 0;
                        }
                        java.util.ArrayList v5_0 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_0);
                        java.util.ArrayList v5_2 = ((com.yunke.entity.YunKeNewPageListEntity) v5_0).getPageList();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "body.data!!.pageList");
                        v0_5.addData(v5_2);
                    } else {
                        int v0_7 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                        if (v0_7 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_7 = 0;
                        }
                        java.util.ArrayList v5_3 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                        v0_7.setNewInstance(((com.yunke.entity.YunKeNewPageListEntity) v5_3).getPageList());
                    }
                    if (this.a.L() <= 1) {
                        int v0_11 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                        if (v0_11 != 0) {
                            v1_0 = v0_11;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        int v0_12 = v1_0.getLoadMoreModule();
                        com.yunke.helper.ui.task.TaskRewardActivity v8_6 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_6);
                        if (((com.yunke.entity.YunKeNewPageListEntity) v8_6).getPageList().size() >= this.a.M()) {
                            v2_1 = 1;
                        }
                        v0_12.setEnableLoadMore(v2_1);
                    } else {
                        int v0_14 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                        if (v0_14 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v0_14 = 0;
                        }
                        v0_14.getLoadMoreModule().setEnableLoadMore(1);
                        com.yunke.helper.ui.task.TaskRewardActivity v8_11 = p8.getData();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_11);
                        if (((com.yunke.entity.YunKeNewPageListEntity) v8_11).getPageList().size() >= this.a.M()) {
                            com.yunke.helper.ui.task.TaskRewardActivity v8_17 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                            if (v8_17 != null) {
                                v1_0 = v8_17;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            v1_0.getLoadMoreModule().loadMoreComplete();
                        } else {
                            com.yunke.helper.ui.task.TaskRewardActivity v8_20 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                            if (v8_20 != null) {
                                v1_0 = v8_20;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            v1_0.getLoadMoreModule().loadMoreEnd(1);
                        }
                    }
                    com.yunke.helper.ui.task.TaskRewardActivity v8_23 = this.a;
                    v8_23.P((v8_23.L() + 1));
                    return;
                }
            }
            if (this.a.L() != 1) {
                com.yunke.helper.ui.task.TaskRewardActivity v8_38 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_38 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_38 = 0;
                }
                v8_38.getLoadMoreModule().setEnableLoadMore(1);
                com.yunke.helper.ui.task.TaskRewardActivity v8_41 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_41 != null) {
                    v1_0 = v8_41;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.getLoadMoreModule().loadMoreFail();
                return;
            } else {
                com.yunke.helper.ui.task.TaskRewardActivity v8_1 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_1 = 0;
                }
                v8_1.setNewInstance(0);
                com.yunke.helper.ui.task.TaskRewardActivity v8_3 = com.yunke.helper.ui.task.TaskRewardActivity.K(this.a);
                if (v8_3 != null) {
                    v1_0 = v8_3;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v1_0.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无更多数据"));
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
