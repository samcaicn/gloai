package com.yunke.helper.ui.task;
public final class TaskDetailsActivity$getReadInfo$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.task.TaskDetailsActivity a;

    TaskDetailsActivity$getReadInfo$1(com.yunke.helper.ui.task.TaskDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.TaskReadInfoDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        super.onError(p4);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_1 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(this.a);
        com.yunke.helper.ui.task.adapter.TaskDetailsAdapter v0_1 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_1 = 0;
        }
        v4_1.getLoadMoreModule().setEnableLoadMore(1);
        com.chad.library.adapter.base.module.BaseLoadMoreModule v4_4 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(this.a);
        if (v4_4 != null) {
            v0_1 = v4_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_1.getLoadMoreModule().loadMoreFail();
        return;
    }

    public void b(com.yunke.common.net.entity.TaskReadInfoDataEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        if (p8.getData() != null) {
            p8.getData();
            int v0_3 = this.a;
            com.chad.library.adapter.base.listener.OnLoadMoreListener v1_1 = com.yunke.helper.ui.task.TaskDetailsActivity.P(v0_3);
            com.yunke.helper.ui.task.adapter.TaskDetailsAdapter v2 = 0;
            if (v1_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("header");
                v1_1 = 0;
            }
            v1_1.f(p8.getReadCount(), p8.getCount());
            if (com.yunke.helper.ui.task.TaskDetailsActivity.R(v0_3) != 1) {
                com.chad.library.adapter.base.listener.OnLoadMoreListener v1_3 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                if (v1_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v1_3 = 0;
                }
                java.util.List v6_0 = p8.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_0, "body.data");
                v1_3.addData(v6_0);
            } else {
                if ((p8.getData() == null) || (p8.getData().size() <= 0)) {
                    com.chad.library.adapter.base.listener.OnLoadMoreListener v1_7 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                    if (v1_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_7 = 0;
                    }
                    java.util.List v6_1 = p8.getData();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "body.data");
                    v1_7.addData(v6_1);
                } else {
                    com.chad.library.adapter.base.listener.OnLoadMoreListener v1_8 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                    if (v1_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_8 = 0;
                    }
                    v1_8.setNewInstance(p8.getData());
                }
            }
            if ((p8.getData() != null) && (p8.getData().size() >= com.yunke.helper.ui.task.TaskDetailsActivity.S(v0_3))) {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_6 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                if (v8_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_6 = 0;
                }
                v8_6.getLoadMoreModule().setOnLoadMoreListener(v0_3.a0());
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_8 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                if (v8_8 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_8 = 0;
                }
                v8_8.getLoadMoreModule().setAutoLoadMore(1);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_10 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                if (v8_10 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_10 = 0;
                }
                v8_10.getLoadMoreModule().setEnableLoadMore(1);
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_12 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                if (v8_12 != null) {
                    v2 = v8_12;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                v2.getLoadMoreModule().loadMoreComplete();
                return;
            } else {
                com.chad.library.adapter.base.module.BaseLoadMoreModule v8_2 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(v0_3);
                if (v8_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v8_2 = 0;
                }
                com.chad.library.adapter.base.module.BaseLoadMoreModule.loadMoreEnd$default(v8_2.getLoadMoreModule(), 0, 1, 0);
            }
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.common.net.entity.TaskReadInfoDataEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.common.net.entity.TaskReadInfoDataEntity) p1));
        return;
    }
}
