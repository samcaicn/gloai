package com.yunke.helper.ui.task;
public final class TaskDetailsActivity$taskDetails$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.task.TaskDetailsActivity a;

    TaskDetailsActivity$taskDetails$1(com.yunke.helper.ui.task.TaskDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p5)
    {
        com.yunke.util.GsonUtils.a.d(p5);
        if ((p5 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(p5.getCode(), "10000"))) {
            com.yunke.helper.widget.EmptyOperationView v0_1 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
            String v2 = 0;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.ivTaskStatus.setImageResource(2131231805);
            com.yunke.helper.widget.EmptyOperationView v0_4 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.tvTaskStatus.setText("任务已删除～");
            com.yunke.helper.widget.EmptyOperationView v0_7 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(this.a);
            if (v0_7 != null) {
                v2 = v0_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v2.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "暂无任务"));
        }
        super.onError(p5);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p3, Throwable p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "t");
        super.onFailure(p3, p4);
        com.yunke.helper.widget.EmptyOperationView v3_1 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
        String v0_2 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.ivTaskStatus.setImageResource(2131231805);
        com.yunke.helper.widget.EmptyOperationView v3_4 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        v3_4.tvTaskStatus.setText("任务已删除～");
        com.yunke.helper.widget.EmptyOperationView v3_7 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(this.a);
        if (v3_7 != null) {
            v0_2 = v3_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_2.setEmptyView(new com.yunke.helper.widget.EmptyOperationView(this.a, "获取任务详情失败"));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "body");
        com.yunke.helper.ui.task.TaskDetailsActivity.V(this.a, ((com.yunke.common.net.entity.TaskEntity) p10.getData()));
        com.yunke.helper.ui.databinding.ActivityTaskDetailsBinding v1 = 0;
        if (com.yunke.helper.ui.task.TaskDetailsActivity.O(this.a) == null) {
            String v10_4 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
            if (v10_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_4 = 0;
            }
            v10_4.ivTaskStatus.setImageResource(2131231805);
            String v10_7 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
            if (v10_7 != null) {
                v1 = v10_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1.tvTaskStatus.setText("任务已删除～");
            return;
        } else {
            String v10_10 = com.yunke.helper.ui.task.TaskDetailsActivity.N(this.a);
            if (v10_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_10 = 0;
            }
            com.yunke.helper.ui.task.TaskDetailsActivity v0_7;
            String v10_11 = v10_10.clTaskStart;
            int v2_2 = com.yunke.helper.ui.task.TaskDetailsActivity.O(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            if (!com.yunke.helper.ui.task.TaskDataUtils.a.e(v2_2)) {
                v0_7 = 8;
            } else {
                v0_7 = 0;
            }
            v10_11.setVisibility(v0_7);
            String v10_15 = com.yunke.helper.ui.task.TaskDetailsActivity.P(this.a);
            if (v10_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("header");
                v10_15 = 0;
            }
            String v3_1 = com.yunke.helper.ui.task.TaskDetailsActivity.O(this.a);
            com.yunke.helper.ui.task.view.TaskDetailsHeaderView v4_1 = com.yunke.helper.ui.task.TaskDetailsActivity.U(this.a);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("task_key");
                v4_1 = 0;
            }
            String v3_2;
            v10_15.e(v3_1, v4_1);
            String v10_18 = com.yunke.helper.ui.task.TaskDetailsActivity.Q(this.a);
            if (v10_18 != null) {
                v3_2 = v10_18;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            com.yunke.helper.ui.task.view.TaskDetailsHeaderView v4_3;
            String v10_21 = com.yunke.helper.ui.task.TaskDetailsActivity.P(this.a);
            if (v10_21 != null) {
                v4_3 = v10_21;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("header");
                v4_3 = 0;
            }
            com.chad.library.adapter.base.BaseQuickAdapter.addHeaderView$default(v3_2, v4_3, 0, 0, 6, 0);
            String v10_24 = com.yunke.helper.ui.task.TaskDetailsActivity.O(this.a);
            if ((v10_24 != null) && (v10_24.getType() == 8)) {
                String v10_27 = com.yunke.helper.ui.task.TaskDetailsActivity.O(this.a);
                if (v10_27 != null) {
                    String v10_1 = v10_27.getExpandItem2();
                    if (v10_1 != null) {
                        com.yunke.helper.ui.task.TaskDetailsActivity.T(this.a, v10_1);
                    }
                }
            }
            com.yunke.helper.ui.task.TaskDetailsActivity.W(this.a);
            return;
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
